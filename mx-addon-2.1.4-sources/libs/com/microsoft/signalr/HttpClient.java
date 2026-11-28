package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Single;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HttpClient.class */
abstract class HttpClient implements AutoCloseable {
    public abstract Single<HttpResponse> send(HttpRequest httpRequest);

    public abstract Single<HttpResponse> send(HttpRequest httpRequest, ByteBuffer byteBuffer);

    public abstract WebSocketWrapper createWebSocket(String str, Map<String, String> map);

    public abstract HttpClient cloneWithTimeOut(int i);

    @Override // java.lang.AutoCloseable
    public abstract void close();

    HttpClient() {
    }

    public Single<HttpResponse> get(String url) {
        HttpRequest request = new HttpRequest();
        request.setUrl(url);
        request.setMethod("GET");
        return send(request);
    }

    public Single<HttpResponse> get(String url, HttpRequest options) {
        options.setUrl(url);
        options.setMethod("GET");
        return send(options);
    }

    public Single<HttpResponse> post(String url) {
        HttpRequest request = new HttpRequest();
        request.setUrl(url);
        request.setMethod("POST");
        return send(request);
    }

    public Single<HttpResponse> post(String url, ByteBuffer body, HttpRequest options) {
        options.setUrl(url);
        options.setMethod("POST");
        return send(options, body);
    }

    public Single<HttpResponse> post(String url, HttpRequest options) {
        options.setUrl(url);
        options.setMethod("POST");
        return send(options);
    }

    public Single<HttpResponse> delete(String url) {
        HttpRequest request = new HttpRequest();
        request.setUrl(url);
        request.setMethod("DELETE");
        return send(request);
    }

    public Single<HttpResponse> delete(String url, HttpRequest options) {
        options.setUrl(url);
        options.setMethod("DELETE");
        return send(options);
    }
}
