package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Completable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/WebSocketWrapper.class */
abstract class WebSocketWrapper {
    public abstract Completable start();

    public abstract Completable stop();

    public abstract Completable send(ByteBuffer byteBuffer);

    public abstract void setOnReceive(OnReceiveCallBack onReceiveCallBack);

    public abstract void setOnClose(WebSocketOnClosedCallback webSocketOnClosedCallback);

    WebSocketWrapper() {
    }
}
