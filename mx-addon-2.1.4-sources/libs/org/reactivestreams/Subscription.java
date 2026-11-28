package org.reactivestreams;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/Subscription.class */
public interface Subscription {
    void request(long j);

    void cancel();
}
