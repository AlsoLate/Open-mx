package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.annotations.NonNull;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/core/CompletableOnSubscribe.class */
@FunctionalInterface
public interface CompletableOnSubscribe {
    void subscribe(@NonNull CompletableEmitter emitter) throws Throwable;
}
