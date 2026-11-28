package org.reactivestreams;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/Publisher.class */
public interface Publisher<T> {
    void subscribe(Subscriber<? super T> subscriber);
}
