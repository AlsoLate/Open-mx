package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Completable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/ActionBase.class */
interface ActionBase {
    Completable invoke(Object... objArr);
}
