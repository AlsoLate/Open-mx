package com.microsoft.signalr;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HttpClient.java */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HttpRequest.class */
class HttpRequest {
    private String method;
    private String url;
    private final Map<String, String> headers = new HashMap();

    HttpRequest() {
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void addHeader(String key, String value) {
        this.headers.put(key, value);
    }

    public void addHeaders(Map<String, String> headers) {
        this.headers.putAll(headers);
    }

    public String getMethod() {
        return this.method;
    }

    public String getUrl() {
        return this.url;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }
}
