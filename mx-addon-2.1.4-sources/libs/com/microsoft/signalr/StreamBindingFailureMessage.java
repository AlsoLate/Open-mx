package com.microsoft.signalr;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/StreamBindingFailureMessage.class */
public class StreamBindingFailureMessage extends HubMessage {
    private final String invocationId;
    private final Exception exception;

    public StreamBindingFailureMessage(String invocationId, Exception exception) {
        this.invocationId = invocationId;
        this.exception = exception;
    }

    public String getInvocationId() {
        return this.invocationId;
    }

    public Exception getException() {
        return this.exception;
    }

    @Override // com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.STREAM_BINDING_FAILURE;
    }
}
