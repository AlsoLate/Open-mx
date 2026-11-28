package io.reactivex.rxjava3.operators;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/operators/QueueFuseable.class */
public interface QueueFuseable<T> extends SimpleQueue<T> {
    public static final int NONE = 0;
    public static final int SYNC = 1;
    public static final int ASYNC = 2;
    public static final int ANY = 3;
    public static final int BOUNDARY = 4;

    int requestFusion(int mode);
}
