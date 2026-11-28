package com.microsoft.signalr;

import com.google.gson.Gson;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HandshakeProtocol.class */
final class HandshakeProtocol {
    private static final Gson gson = new Gson();
    private static final String RECORD_SEPARATOR = "\u001e";

    HandshakeProtocol() {
    }

    public static ByteBuffer createHandshakeRequestMessage(HandshakeRequestMessage message) {
        return ByteBuffer.wrap((gson.toJson(message) + RECORD_SEPARATOR).getBytes(StandardCharsets.UTF_8));
    }

    public static HandshakeResponseMessage parseHandshakeResponse(String message) {
        return (HandshakeResponseMessage) gson.fromJson(message, HandshakeResponseMessage.class);
    }
}
