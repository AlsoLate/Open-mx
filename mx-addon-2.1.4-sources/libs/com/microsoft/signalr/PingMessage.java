package com.microsoft.signalr;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/PingMessage.class */
public class PingMessage extends HubMessage {
    private final int type = HubMessageType.PING.value;
    private static PingMessage instance = new PingMessage();

    private PingMessage() {
    }

    public static PingMessage getInstance() {
        return instance;
    }

    @Override // com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.PING;
    }
}
