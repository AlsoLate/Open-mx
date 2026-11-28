package com.microsoft.signalr;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/StreamInvocationMessage.class */
public final class StreamInvocationMessage extends InvocationMessage {
    public StreamInvocationMessage(Map<String, String> headers, String invocationId, String target, Object[] args, Collection<String> streamIds) {
        super(headers, invocationId, target, args, streamIds);
        this.type = HubMessageType.STREAM_INVOCATION.value;
    }

    @Override // com.microsoft.signalr.InvocationMessage, com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.STREAM_INVOCATION;
    }
}
