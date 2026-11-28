package io.reactivex.rxjava3.internal.subscribers;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/subscribers/InnerQueuedSubscriberSupport.class */
public interface InnerQueuedSubscriberSupport<T> {
    void innerNext(InnerQueuedSubscriber<T> inner, T value);

    void innerError(InnerQueuedSubscriber<T> inner, Throwable e);

    void innerComplete(InnerQueuedSubscriber<T> inner);

    void drain();
}
