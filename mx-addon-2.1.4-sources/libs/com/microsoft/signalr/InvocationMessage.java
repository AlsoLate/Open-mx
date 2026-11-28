package com.microsoft.signalr;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/InvocationMessage.class */
public class InvocationMessage extends HubMessage {
    int type = HubMessageType.INVOCATION.value;
    private Map<String, String> headers;
    private final String invocationId;
    private final String target;
    private final Object[] arguments;
    private Collection<String> streamIds;

    public InvocationMessage(Map<String, String> headers, String invocationId, String target, Object[] args, Collection<String> streamIds) {
        if (headers != null && !headers.isEmpty()) {
            this.headers = headers;
        }
        this.invocationId = invocationId;
        this.target = target;
        this.arguments = args;
        if (streamIds != null && !streamIds.isEmpty()) {
            this.streamIds = streamIds;
        }
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public String getInvocationId() {
        return this.invocationId;
    }

    public String getTarget() {
        return this.target;
    }

    public Object[] getArguments() {
        return this.arguments;
    }

    public Collection<String> getStreamIds() {
        return this.streamIds;
    }

    @Override // com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.INVOCATION;
    }
}
