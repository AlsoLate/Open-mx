package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.annotations.Nullable;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/observers/DeferredScalarDisposable.class */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    private static final long serialVersionUID = -5502432239815349361L;
    protected final Observer<? super T> downstream;
    protected T value;
    static final int TERMINATED = 2;
    static final int DISPOSED = 4;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int FUSED_CONSUMED = 32;

    public DeferredScalarDisposable(Observer<? super T> downstream) {
        this.downstream = downstream;
    }

    @Override // io.reactivex.rxjava3.operators.QueueFuseable
    public final int requestFusion(int mode) {
        if ((mode & 2) != 0) {
            lazySet(8);
            return 2;
        }
        return 0;
    }

    public final void complete(T value) {
        int state = get();
        if ((state & 54) != 0) {
            return;
        }
        Observer<? super T> a2 = this.downstream;
        if (state == 8) {
            this.value = value;
            lazySet(16);
            a2.onNext(null);
        } else {
            lazySet(2);
            a2.onNext(value);
        }
        if (get() != 4) {
            a2.onComplete();
        }
    }

    public final void error(Throwable t) {
        int state = get();
        if ((state & 54) != 0) {
            RxJavaPlugins.onError(t);
        } else {
            lazySet(2);
            this.downstream.onError(t);
        }
    }

    public final void complete() {
        int state = get();
        if ((state & 54) != 0) {
            return;
        }
        lazySet(2);
        this.downstream.onComplete();
    }

    @Override // io.reactivex.rxjava3.operators.SimpleQueue
    @Nullable
    public final T poll() {
        if (get() == 16) {
            T v = this.value;
            this.value = null;
            lazySet(32);
            return v;
        }
        return null;
    }

    @Override // io.reactivex.rxjava3.operators.SimpleQueue
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.rxjava3.operators.SimpleQueue
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public void dispose() {
        set(4);
        this.value = null;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    @Override // io.reactivex.rxjava3.disposables.Disposable
    public final boolean isDisposed() {
        return get() == 4;
    }
}
