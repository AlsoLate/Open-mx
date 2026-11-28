package com.microsoft.signalr;

import java.nio.ByteBuffer;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: HttpClient.java */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HttpResponse.class */
class HttpResponse {
    private final int statusCode;
    private final String statusText;
    private final ByteBuffer content;

    public HttpResponse(int statusCode) {
        this(statusCode, HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public HttpResponse(int statusCode, String statusText) {
        this(statusCode, statusText, ByteBuffer.wrap(new byte[0]));
    }

    public HttpResponse(int statusCode, String statusText, ByteBuffer content) {
        this.statusCode = statusCode;
        this.statusText = statusText;
        this.content = content;
    }

    public ByteBuffer getContent() {
        return this.content;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusText() {
        return this.statusText;
    }
}
