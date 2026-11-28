package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Single;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/Function5Single.class */
public interface Function5Single<T1, T2, T3, T4, T5, TResult> {
    Single<TResult> invoke(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5);
}
