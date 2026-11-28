package com.microsoft.signalr;

import java.util.Map;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/StreamItem.class */
public final class StreamItem extends HubMessage {
    private final int type = HubMessageType.STREAM_ITEM.value;
    private Map<String, String> headers;
    private final String invocationId;
    private final Object item;

    public StreamItem(Map<String, String> headers, String invocationId, Object item) {
        if (headers != null && !headers.isEmpty()) {
            this.headers = headers;
        }
        this.invocationId = invocationId;
        this.item = item;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public String getInvocationId() {
        return this.invocationId;
    }

    public Object getItem() {
        return this.item;
    }

    @Override // com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.STREAM_ITEM;
    }
}
