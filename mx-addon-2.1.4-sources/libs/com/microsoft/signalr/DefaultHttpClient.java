package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.subjects.SingleSubject;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.ByteString;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/DefaultHttpClient.class */
final class DefaultHttpClient extends HttpClient {
    private OkHttpClient client;

    public DefaultHttpClient(Action1<OkHttpClient.Builder> configureBuilder) {
        this(null, configureBuilder);
    }

    @Override // com.microsoft.signalr.HttpClient
    public DefaultHttpClient cloneWithTimeOut(int timeoutInMilliseconds) {
        OkHttpClient newClient = this.client.newBuilder().readTimeout(timeoutInMilliseconds, TimeUnit.MILLISECONDS).build();
        return new DefaultHttpClient(newClient, null);
    }

    @Override // com.microsoft.signalr.HttpClient, java.lang.AutoCloseable
    public void close() {
        if (this.client != null) {
            this.client.dispatcher().executorService().shutdown();
        }
    }

    public DefaultHttpClient(OkHttpClient client, Action1<OkHttpClient.Builder> configureBuilder) {
        this.client = null;
        if (client != null) {
            this.client = client;
            return;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder().cookieJar(new CookieJar() { // from class: com.microsoft.signalr.DefaultHttpClient.1
            private List<Cookie> cookieList = new ArrayList();
            private Lock cookieLock = new ReentrantLock();

            @Override // okhttp3.CookieJar
            public void saveFromResponse(HttpUrl url, List<Cookie> cookies) {
                this.cookieLock.lock();
                try {
                    for (Cookie cookie : cookies) {
                        boolean replacedCookie = false;
                        for (int i = 0; i < this.cookieList.size(); i++) {
                            Cookie innerCookie = this.cookieList.get(i);
                            if (cookie.name().equals(innerCookie.name()) && innerCookie.matches(url)) {
                                this.cookieList.set(i, innerCookie);
                                replacedCookie = true;
                                break;
                            }
                        }
                        if (!replacedCookie) {
                            this.cookieList.add(cookie);
                        }
                    }
                } finally {
                    this.cookieLock.unlock();
                }
            }

            @Override // okhttp3.CookieJar
            public List<Cookie> loadForRequest(HttpUrl url) {
                this.cookieLock.lock();
                try {
                    List<Cookie> matchedCookies = new ArrayList<>();
                    List<Cookie> expiredCookies = new ArrayList<>();
                    for (Cookie cookie : this.cookieList) {
                        if (cookie.expiresAt() < System.currentTimeMillis()) {
                            expiredCookies.add(cookie);
                        } else if (cookie.matches(url)) {
                            matchedCookies.add(cookie);
                        }
                    }
                    this.cookieList.removeAll(expiredCookies);
                    return matchedCookies;
                } finally {
                    this.cookieLock.unlock();
                }
            }
        });
        if (configureBuilder != null) {
            configureBuilder.invoke(builder);
        }
        this.client = builder.build();
    }

    @Override // com.microsoft.signalr.HttpClient
    public Single<HttpResponse> send(HttpRequest httpRequest) {
        return send(httpRequest, null);
    }

    @Override // com.microsoft.signalr.HttpClient
    public Single<HttpResponse> send(HttpRequest httpRequest, ByteBuffer bodyContent) {
        RequestBody body;
        Request.Builder requestBuilder = new Request.Builder().url(httpRequest.getUrl());
        switch (httpRequest.getMethod()) {
            case "GET":
                requestBuilder.get();
                break;
            case "POST":
                if (bodyContent != null) {
                    body = RequestBody.create(MediaType.parse("text/plain"), ByteString.of(bodyContent));
                } else {
                    body = RequestBody.create((MediaType) null, new byte[0]);
                }
                requestBuilder.post(body);
                break;
            case "DELETE":
                requestBuilder.delete();
                break;
        }
        if (httpRequest.getHeaders() != null) {
            Collection<String> keys = httpRequest.getHeaders().keySet();
            for (String key : keys) {
                requestBuilder.addHeader(key, httpRequest.getHeaders().get(key));
            }
        }
        Request request = requestBuilder.build();
        final SingleSubject<HttpResponse> responseSubject = SingleSubject.create();
        this.client.newCall(request).enqueue(new Callback() { // from class: com.microsoft.signalr.DefaultHttpClient.2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                responseSubject.onError(cause);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                ResponseBody body2 = response.body();
                try {
                    HttpResponse httpResponse = new HttpResponse(response.code(), response.message(), ByteBuffer.wrap(body2.bytes()));
                    responseSubject.onSuccess(httpResponse);
                    if (body2 != null) {
                        body2.close();
                    }
                } catch (Throwable th) {
                    if (body2 != null) {
                        try {
                            body2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        });
        return responseSubject;
    }

    @Override // com.microsoft.signalr.HttpClient
    public WebSocketWrapper createWebSocket(String url, Map<String, String> headers) {
        return new OkHttpWebSocketWrapper(url, headers, this.client);
    }
}
