package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.subjects.Subject;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/operators/observable/ObservableWindowSubscribeIntercept.class */
final class ObservableWindowSubscribeIntercept<T> extends Observable<T> {
    final Subject<T> window;
    final AtomicBoolean once = new AtomicBoolean();

    ObservableWindowSubscribeIntercept(Subject<T> source) {
        this.window = source;
    }

    @Override // io.reactivex.rxjava3.core.Observable
    protected void subscribeActual(Observer<? super T> s) {
        this.window.subscribe(s);
        this.once.set(true);
    }

    boolean tryAbandon() {
        return !this.once.get() && this.once.compareAndSet(false, true);
    }
}
