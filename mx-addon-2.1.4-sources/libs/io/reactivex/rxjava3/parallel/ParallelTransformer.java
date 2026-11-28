package io.reactivex.rxjava3.parallel;

import io.reactivex.rxjava3.annotations.NonNull;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/parallel/ParallelTransformer.class */
@FunctionalInterface
public interface ParallelTransformer<Upstream, Downstream> {
    @NonNull
    ParallelFlowable<Downstream> apply(@NonNull ParallelFlowable<Upstream> upstream);
}
