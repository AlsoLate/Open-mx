package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Completable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/Transport.class */
interface Transport {
    Completable start(String str);

    Completable send(ByteBuffer byteBuffer);

    void setOnReceive(OnReceiveCallBack onReceiveCallBack);

    void onReceive(ByteBuffer byteBuffer);

    void setOnClose(TransportOnClosedCallback transportOnClosedCallback);

    Completable stop();
}
