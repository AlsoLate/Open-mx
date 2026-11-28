package io.reactivex.rxjava3.internal.observers;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/observers/InnerQueuedObserverSupport.class */
public interface InnerQueuedObserverSupport<T> {
    void innerNext(InnerQueuedObserver<T> inner, T value);

    void innerError(InnerQueuedObserver<T> inner, Throwable e);

    void innerComplete(InnerQueuedObserver<T> inner);

    void drain();
}
