package org.reactivestreams;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/Subscriber.class */
public interface Subscriber<T> {
    void onSubscribe(Subscription subscription);

    void onNext(T t);

    void onError(Throwable th);

    void onComplete();
}
