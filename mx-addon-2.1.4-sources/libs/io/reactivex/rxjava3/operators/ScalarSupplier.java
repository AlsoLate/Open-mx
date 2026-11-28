package io.reactivex.rxjava3.operators;

import io.reactivex.rxjava3.functions.Supplier;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/operators/ScalarSupplier.class */
@FunctionalInterface
public interface ScalarSupplier<T> extends Supplier<T> {
    @Override // io.reactivex.rxjava3.functions.Supplier
    T get();
}
