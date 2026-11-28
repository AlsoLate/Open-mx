package com.microsoft.signalr;

import io.reactivex.rxjava3.core.Single;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/FunctionSingle.class */
public interface FunctionSingle<TResult> {
    Single<TResult> invoke();
}
