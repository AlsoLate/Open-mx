package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.BackpressureOverflowStrategy;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.FlowableSubscriber;
import io.reactivex.rxjava3.exceptions.Exceptions;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.functions.Action;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.BackpressureHelper;
import io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/operators/flowable/FlowableOnBackpressureBufferStrategy.class */
public final class FlowableOnBackpressureBufferStrategy<T> extends AbstractFlowableWithUpstream<T, T> {
    final long bufferSize;
    final Action onOverflow;
    final BackpressureOverflowStrategy strategy;
    final Consumer<? super T> onDropped;

    public FlowableOnBackpressureBufferStrategy(Flowable<T> source, long bufferSize, Action onOverflow, BackpressureOverflowStrategy strategy, Consumer<? super T> onDropped) {
        super(source);
        this.bufferSize = bufferSize;
        this.onOverflow = onOverflow;
        this.strategy = strategy;
        this.onDropped = onDropped;
    }

    @Override // io.reactivex.rxjava3.core.Flowable
    protected void subscribeActual(Subscriber<? super T> s) {
        this.source.subscribe((FlowableSubscriber) new OnBackpressureBufferStrategySubscriber(s, this.onOverflow, this.strategy, this.bufferSize, this.onDropped));
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/operators/flowable/FlowableOnBackpressureBufferStrategy$OnBackpressureBufferStrategySubscriber.class */
    static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        private static final long serialVersionUID = 3240706908776709697L;
        final Subscriber<? super T> downstream;
        final Action onOverflow;
        final Consumer<? super T> onDropped;
        final BackpressureOverflowStrategy strategy;
        final long bufferSize;
        final AtomicLong requested = new AtomicLong();
        final Deque<T> deque = new ArrayDeque();
        Subscription upstream;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;

        OnBackpressureBufferStrategySubscriber(Subscriber<? super T> actual, Action onOverflow, BackpressureOverflowStrategy strategy, long bufferSize, Consumer<? super T> onDropped) {
            this.downstream = actual;
            this.onOverflow = onOverflow;
            this.strategy = strategy;
            this.bufferSize = bufferSize;
            this.onDropped = onDropped;
        }

        @Override // io.reactivex.rxjava3.core.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            boolean callOnOverflow = false;
            boolean callError = false;
            boolean callDrain = false;
            Deque<T> dq = this.deque;
            T toDrop = null;
            synchronized (dq) {
                if (dq.size() == this.bufferSize) {
                    switch (this.strategy) {
                        case DROP_LATEST:
                            toDrop = dq.pollLast();
                            dq.offer(t);
                            callOnOverflow = true;
                            break;
                        case DROP_OLDEST:
                            toDrop = dq.poll();
                            dq.offer(t);
                            callOnOverflow = true;
                            break;
                        default:
                            toDrop = t;
                            callError = true;
                            break;
                    }
                } else {
                    dq.offer(t);
                    callDrain = true;
                }
            }
            if (callOnOverflow && this.onOverflow != null) {
                try {
                    this.onOverflow.run();
                } catch (Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    onError(ex);
                }
            }
            if (this.onDropped != null && toDrop != null) {
                try {
                    this.onDropped.accept(toDrop);
                } catch (Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    this.upstream.cancel();
                    onError(ex2);
                }
            }
            if (callError) {
                this.upstream.cancel();
                onError(MissingBackpressureException.createDefault());
            }
            if (callDrain) {
                drain();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.error = t;
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                drain();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                clear(this.deque);
            }
        }

        void clear(Deque<T> dq) {
            synchronized (dq) {
                dq.clear();
            }
        }

        void drain() {
            long e;
            boolean empty;
            T v;
            if (getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            Deque<T> dq = this.deque;
            Subscriber<? super T> a2 = this.downstream;
            do {
                long r = this.requested.get();
                long j = 0;
                while (true) {
                    e = j;
                    if (e == r) {
                        break;
                    }
                    if (this.cancelled) {
                        clear(dq);
                        return;
                    }
                    boolean d = this.done;
                    synchronized (dq) {
                        v = dq.poll();
                    }
                    boolean empty2 = v == null;
                    if (d) {
                        Throwable ex = this.error;
                        if (ex != null) {
                            clear(dq);
                            a2.onError(ex);
                            return;
                        } else if (empty2) {
                            a2.onComplete();
                            return;
                        }
                    }
                    if (empty2) {
                        break;
                    }
                    a2.onNext(v);
                    j = e + 1;
                }
                if (e == r) {
                    if (this.cancelled) {
                        clear(dq);
                        return;
                    }
                    boolean d2 = this.done;
                    synchronized (dq) {
                        empty = dq.isEmpty();
                    }
                    if (d2) {
                        Throwable ex2 = this.error;
                        if (ex2 != null) {
                            clear(dq);
                            a2.onError(ex2);
                            return;
                        } else if (empty) {
                            a2.onComplete();
                            return;
                        }
                    }
                }
                if (e != 0) {
                    BackpressureHelper.produced(this.requested, e);
                }
                missed = addAndGet(-missed);
            } while (missed != 0);
        }
    }
}
