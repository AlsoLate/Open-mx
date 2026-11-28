package io.reactivex.rxjava3.internal.util;

import io.reactivex.rxjava3.core.Observer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/util/ObservableQueueDrain.class */
public interface ObservableQueueDrain<T, U> {
    boolean cancelled();

    boolean done();

    Throwable error();

    boolean enter();

    int leave(int m);

    void accept(Observer<? super U> a2, T v);
}
