package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.subjects.CompletableSubject;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/OkHttpWebSocketWrapper.class */
class OkHttpWebSocketWrapper extends WebSocketWrapper {
    private WebSocket websocketClient;
    private String url;
    private Map<String, String> headers;
    private OkHttpClient client;
    private OnReceiveCallBack onReceive;
    private WebSocketOnClosedCallback onClose;
    private CompletableSubject startSubject = CompletableSubject.create();
    private CompletableSubject closeSubject = CompletableSubject.create();
    private final ReentrantLock stateLock = new ReentrantLock();
    private final Logger logger = LoggerFactory.getLogger(OkHttpWebSocketWrapper.class);

    public OkHttpWebSocketWrapper(String url, Map<String, String> headers, OkHttpClient client) {
        this.url = url;
        this.headers = headers;
        this.client = client;
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public Completable start() {
        Headers.Builder headerBuilder = new Headers.Builder();
        for (String key : this.headers.keySet()) {
            headerBuilder.add(key, this.headers.get(key));
        }
        Request request = new Request.Builder().url(this.url).headers(headerBuilder.build()).build();
        this.websocketClient = this.client.newWebSocket(request, new SignalRWebSocketListener());
        return this.startSubject;
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public Completable stop() {
        this.websocketClient.close(1000, "HubConnection stopped.");
        return this.closeSubject;
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public Completable send(ByteBuffer message) {
        ByteString bs = ByteString.of(message);
        this.websocketClient.send(bs);
        return Completable.complete();
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public void setOnReceive(OnReceiveCallBack onReceive) {
        this.onReceive = onReceive;
    }

    @Override // com.microsoft.signalr.WebSocketWrapper
    public void setOnClose(WebSocketOnClosedCallback onClose) {
        this.onClose = onClose;
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/OkHttpWebSocketWrapper$SignalRWebSocketListener.class */
    private class SignalRWebSocketListener extends WebSocketListener {
        private SignalRWebSocketListener() {
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            OkHttpWebSocketWrapper.this.stateLock.lock();
            try {
                OkHttpWebSocketWrapper.this.startSubject.onComplete();
            } finally {
                OkHttpWebSocketWrapper.this.stateLock.unlock();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String message) {
            OkHttpWebSocketWrapper.this.onReceive.invoke(ByteBuffer.wrap(message.getBytes(StandardCharsets.UTF_8)));
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString bytes) {
            OkHttpWebSocketWrapper.this.onReceive.invoke(bytes.asByteBuffer());
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int code, String reason) {
            OkHttpWebSocketWrapper.this.stateLock.lock();
            try {
                boolean isOpen = OkHttpWebSocketWrapper.this.startSubject.hasComplete();
                OkHttpWebSocketWrapper.this.stateLock.unlock();
                OkHttpWebSocketWrapper.this.logger.info("WebSocket closing with status code '{}' and reason '{}'.", Integer.valueOf(code), reason);
                if (isOpen) {
                    OkHttpWebSocketWrapper.this.onClose.invoke(Integer.valueOf(code), reason);
                }
                try {
                    OkHttpWebSocketWrapper.this.stateLock.lock();
                    OkHttpWebSocketWrapper.this.closeSubject.onComplete();
                    OkHttpWebSocketWrapper.this.stateLock.unlock();
                    checkStartFailure(null);
                    webSocket.close(1000, HttpUrl.FRAGMENT_ENCODE_SET);
                } catch (Throwable th) {
                    OkHttpWebSocketWrapper.this.stateLock.unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                OkHttpWebSocketWrapper.this.stateLock.unlock();
                throw th2;
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable t, Response response) {
            OkHttpWebSocketWrapper.this.logger.error("WebSocket closed from an error.", t);
            try {
                OkHttpWebSocketWrapper.this.stateLock.lock();
                if (!OkHttpWebSocketWrapper.this.closeSubject.hasComplete()) {
                    OkHttpWebSocketWrapper.this.closeSubject.onError(new RuntimeException(t));
                }
                boolean isOpen = OkHttpWebSocketWrapper.this.startSubject.hasComplete();
                OkHttpWebSocketWrapper.this.stateLock.unlock();
                if (isOpen) {
                    OkHttpWebSocketWrapper.this.onClose.invoke(null, t.getMessage());
                }
                checkStartFailure(t);
            } catch (Throwable th) {
                OkHttpWebSocketWrapper.this.stateLock.unlock();
                throw th;
            }
        }

        private void checkStartFailure(Throwable t) {
            OkHttpWebSocketWrapper.this.stateLock.lock();
            try {
                if (!OkHttpWebSocketWrapper.this.startSubject.hasComplete()) {
                    OkHttpWebSocketWrapper.this.startSubject.onError(new RuntimeException("There was an error starting the WebSocket transport.", t));
                }
            } finally {
                OkHttpWebSocketWrapper.this.stateLock.unlock();
            }
        }
    }
}
