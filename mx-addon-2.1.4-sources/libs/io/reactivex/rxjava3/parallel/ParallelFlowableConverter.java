package io.reactivex.rxjava3.parallel;

import io.reactivex.rxjava3.annotations.NonNull;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/parallel/ParallelFlowableConverter.class */
@FunctionalInterface
public interface ParallelFlowableConverter<T, R> {
    @NonNull
    R apply(@NonNull ParallelFlowable<T> upstream);
}
