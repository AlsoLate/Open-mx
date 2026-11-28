package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Single;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/Function2Single.class */
public interface Function2Single<T1, T2, TResult> {
    Single<TResult> invoke(T1 t1, T2 t2);
}
