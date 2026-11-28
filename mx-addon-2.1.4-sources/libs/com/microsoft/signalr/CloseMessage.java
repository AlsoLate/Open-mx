package com.microsoft.signalr;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/CloseMessage.class */
public final class CloseMessage extends HubMessage {
    private final String error;
    private final boolean allowReconnect;

    @Override // com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.CLOSE;
    }

    public CloseMessage() {
        this(null, false);
    }

    public CloseMessage(String error) {
        this(error, false);
    }

    public CloseMessage(boolean allowReconnect) {
        this(null, allowReconnect);
    }

    public CloseMessage(String error, boolean allowReconnect) {
        this.error = error;
        this.allowReconnect = allowReconnect;
    }

    public String getError() {
        return this.error;
    }

    public boolean getAllowReconnect() {
        return this.allowReconnect;
    }
}
