package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Completable;
import java.nio.ByteBuffer;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/WebSocketTransport.class */
class WebSocketTransport implements Transport {
    private WebSocketWrapper webSocketClient;
    private OnReceiveCallBack onReceiveCallBack;
    private TransportOnClosedCallback onClose;
    private String url;
    private HttpClient client;
    private Map<String, String> headers;
    private final Logger logger = LoggerFactory.getLogger(WebSocketTransport.class);
    private static final String HTTP = "http";
    private static final String HTTPS = "https";
    private static final String WS = "ws";
    private static final String WSS = "wss";

    public WebSocketTransport(Map<String, String> headers, HttpClient client) {
        this.client = client;
        this.headers = headers;
    }

    String getUrl() {
        return this.url;
    }

    private String formatUrl(String url) {
        if (url.startsWith(HTTPS)) {
            url = WSS + url.substring(HTTPS.length());
        } else if (url.startsWith(HTTP)) {
            url = WS + url.substring(HTTP.length());
        }
        return url;
    }

    @Override // com.microsoft.signalr.Transport
    public Completable start(String url) {
        this.url = formatUrl(url);
        this.logger.debug("Starting Websocket connection.");
        this.webSocketClient = this.client.createWebSocket(this.url, this.headers);
        this.webSocketClient.setOnReceive(message -> {
            onReceive(message);
        });
        this.webSocketClient.setOnClose((code, reason) -> {
            if (this.onClose != null) {
                onClose(code, reason);
            }
        });
        return this.webSocketClient.start().doOnComplete(() -> {
            this.logger.info("WebSocket transport connected to: {}.", this.url);
        });
    }

    @Override // com.microsoft.signalr.Transport
    public Completable send(ByteBuffer message) {
        return this.webSocketClient.send(message);
    }

    @Override // com.microsoft.signalr.Transport
    public void setOnReceive(OnReceiveCallBack callback) {
        this.onReceiveCallBack = callback;
        this.logger.debug("OnReceived callback has been set.");
    }

    @Override // com.microsoft.signalr.Transport
    public void onReceive(ByteBuffer message) {
        this.onReceiveCallBack.invoke(message);
    }

    @Override // com.microsoft.signalr.Transport
    public void setOnClose(TransportOnClosedCallback onCloseCallback) {
        this.onClose = onCloseCallback;
    }

    @Override // com.microsoft.signalr.Transport
    public Completable stop() {
        return this.webSocketClient.stop().doOnEvent(t -> {
            this.logger.info("WebSocket connection stopped.");
        });
    }

    void onClose(Integer code, String reason) {
        if (code == null || code.intValue() != 1000) {
            this.onClose.invoke(reason);
        } else {
            this.onClose.invoke(null);
        }
    }
}
