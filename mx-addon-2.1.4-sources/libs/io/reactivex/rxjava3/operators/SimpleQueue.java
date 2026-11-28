package io.reactivex.rxjava3.operators;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.annotations.Nullable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/operators/SimpleQueue.class */
public interface SimpleQueue<T> {
    boolean offer(@NonNull T value);

    boolean offer(@NonNull T v1, @NonNull T v2);

    @Nullable
    T poll() throws Throwable;

    boolean isEmpty();

    void clear();
}
