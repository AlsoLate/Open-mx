package io.reactivex.rxjava3.functions;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/functions/Function.class */
@FunctionalInterface
public interface Function<T, R> {
    R apply(T t) throws Throwable;
}
