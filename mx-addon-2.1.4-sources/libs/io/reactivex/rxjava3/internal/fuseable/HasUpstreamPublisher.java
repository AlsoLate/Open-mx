package io.reactivex.rxjava3.internal.fuseable;

import io.reactivex.rxjava3.annotations.NonNull;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/fuseable/HasUpstreamPublisher.class */
public interface HasUpstreamPublisher<T> {
    @NonNull
    Publisher<T> source();
}
