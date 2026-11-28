package com.microsoft.signalr;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HubProtocol.class */
public interface HubProtocol {
    String getName();

    int getVersion();

    List<HubMessage> parseMessages(ByteBuffer byteBuffer, InvocationBinder invocationBinder);

    ByteBuffer writeMessage(HubMessage hubMessage);
}
