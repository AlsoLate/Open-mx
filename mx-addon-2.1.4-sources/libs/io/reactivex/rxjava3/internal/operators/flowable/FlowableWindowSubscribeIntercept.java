package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.processors.FlowableProcessor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/operators/flowable/FlowableWindowSubscribeIntercept.class */
final class FlowableWindowSubscribeIntercept<T> extends Flowable<T> {
    final FlowableProcessor<T> window;
    final AtomicBoolean once = new AtomicBoolean();

    FlowableWindowSubscribeIntercept(FlowableProcessor<T> source) {
        this.window = source;
    }

    @Override // io.reactivex.rxjava3.core.Flowable
    protected void subscribeActual(Subscriber<? super T> s) {
        this.window.subscribe(s);
        this.once.set(true);
    }

    boolean tryAbandon() {
        return !this.once.get() && this.once.compareAndSet(false, true);
    }
}
