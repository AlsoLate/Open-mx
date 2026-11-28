package io.reactivex.rxjava3.internal.fuseable;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.ObservableSource;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/fuseable/HasUpstreamObservableSource.class */
public interface HasUpstreamObservableSource<T> {
    @NonNull
    ObservableSource<T> source();
}
