package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.disposables.DisposableContainer;
import io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/schedulers/ScheduledRunnable.class */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Disposable {
    private static final long serialVersionUID = -6120223772001106981L;
    final Runnable actual;
    static final Object PARENT_DISPOSED = new Object();
    static final Object SYNC_DISPOSED = new Object();
    static final Object ASYNC_DISPOSED = new Object();
    static final Object DONE = new Object();
    static final int PARENT_INDEX = 0;
    static final int FUTURE_INDEX = 1;
    static final int THREAD_INDEX = 2;

    public ScheduledRunnable(Runnable actual, DisposableContainer parent) {
        super(3);
        this.actual = actual;
        lazySet(0, parent);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object o;
        Object o2;
        lazySet(2, Thread.currentThread());
        try {
            try {
                this.actual.run();
                Object o3 = get(0);
                if (o3 != PARENT_DISPOSED && compareAndSet(0, o3, DONE) && o3 != null) {
                    ((DisposableContainer) o3).delete(this);
                }
                do {
                    o2 = get(1);
                    if (o2 == SYNC_DISPOSED || o2 == ASYNC_DISPOSED) {
                        break;
                    }
                } while (!compareAndSet(1, o2, DONE));
                lazySet(2, null);
            } catch (Throwable e) {
                RxJavaPlugins.onError(e);
                throw e;
            }
        } catch (Throwable th) {
            Object o4 = get(0);
            if (o4 != PARENT_DISPOSED && compareAndSet(0, o4, DONE) && o4 != null) {
                ((DisposableContainer) o4).delete(this);
            }
            do {
                o = get(1);
                if (o == SYNC_DISPOSED || o == ASYNC_DISPOSED) {
                    break;
                }
            } while (!compareAndSet(1, o, DONE));
            lazySet(2, null);
            throw th;
        }
    }

    public void setFuture(Future<?> f) {
        Object o;
        do {
            o = get(1);
            if (o == DONE) {
                return;
            }
            if (o == SYNC_DISPOSED) {
                f.cancel(false);
                return;
            } else if (o == ASYNC_DISPOSED) {
                f.cancel(true);
                return;
            }
        } while (!compareAndSet(1, o, f));
    }

    @Override // io.reactivex.rxjava3.disposables.Disposable
    public void dispose() {
        Object o;
        while (true) {
            Object o2 = get(1);
            if (o2 == DONE || o2 == SYNC_DISPOSED || o2 == ASYNC_DISPOSED) {
                break;
            }
            boolean async = get(2) != Thread.currentThread();
            if (compareAndSet(1, o2, async ? ASYNC_DISPOSED : SYNC_DISPOSED)) {
                if (o2 == null) {
                    break;
                }
                ((Future) o2).cancel(async);
                break;
            }
        }
        do {
            o = get(0);
            if (o == DONE || o == PARENT_DISPOSED || o == null) {
                return;
            }
        } while (!compareAndSet(0, o, PARENT_DISPOSED));
        ((DisposableContainer) o).delete(this);
    }

    @Override // io.reactivex.rxjava3.disposables.Disposable
    public boolean isDisposed() {
        Object o = get(0);
        return o == PARENT_DISPOSED || o == DONE;
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public String toString() {
        String state;
        Object o = get(1);
        if (o == DONE) {
            state = "Finished";
        } else if (o == SYNC_DISPOSED) {
            state = "Disposed(Sync)";
        } else if (o == ASYNC_DISPOSED) {
            state = "Disposed(Async)";
        } else {
            Object o2 = get(2);
            if (o2 == null) {
                state = "Waiting";
            } else {
                state = "Running on " + o2;
            }
        }
        return getClass().getSimpleName() + "[" + state + "]";
    }
}
