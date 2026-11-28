package org.reactivestreams;

import java.util.Objects;
import java.util.concurrent.Flow;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters.class */
public final class FlowAdapters {
    private FlowAdapters() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> Publisher<T> toPublisher(Flow.Publisher<? extends T> flowPublisher) {
        Publisher<? extends T> reactivePublisherFromFlow;
        Objects.requireNonNull(flowPublisher, "flowPublisher");
        if (flowPublisher instanceof FlowPublisherFromReactive) {
            reactivePublisherFromFlow = ((FlowPublisherFromReactive) flowPublisher).reactiveStreams;
        } else if (flowPublisher instanceof Publisher) {
            reactivePublisherFromFlow = (Publisher) flowPublisher;
        } else {
            reactivePublisherFromFlow = new ReactivePublisherFromFlow(flowPublisher);
        }
        return reactivePublisherFromFlow;
    }

    public static <T> Flow.Publisher<T> toFlowPublisher(Publisher<? extends T> reactiveStreamsPublisher) {
        Flow.Publisher<? extends T> flowPublisherFromReactive;
        Objects.requireNonNull(reactiveStreamsPublisher, "reactiveStreamsPublisher");
        if (reactiveStreamsPublisher instanceof ReactivePublisherFromFlow) {
            flowPublisherFromReactive = ((ReactivePublisherFromFlow) reactiveStreamsPublisher).flow;
        } else if (reactiveStreamsPublisher instanceof Flow.Publisher) {
            flowPublisherFromReactive = (Flow.Publisher) reactiveStreamsPublisher;
        } else {
            flowPublisherFromReactive = new FlowPublisherFromReactive(reactiveStreamsPublisher);
        }
        return flowPublisherFromReactive;
    }

    public static <T, U> Processor<T, U> toProcessor(Flow.Processor<? super T, ? extends U> flowProcessor) {
        Processor<? super T, ? extends U> reactiveToFlowProcessor;
        Objects.requireNonNull(flowProcessor, "flowProcessor");
        if (flowProcessor instanceof FlowToReactiveProcessor) {
            reactiveToFlowProcessor = ((FlowToReactiveProcessor) flowProcessor).reactiveStreams;
        } else if (flowProcessor instanceof Processor) {
            reactiveToFlowProcessor = (Processor) flowProcessor;
        } else {
            reactiveToFlowProcessor = new ReactiveToFlowProcessor(flowProcessor);
        }
        return reactiveToFlowProcessor;
    }

    public static <T, U> Flow.Processor<T, U> toFlowProcessor(Processor<? super T, ? extends U> reactiveStreamsProcessor) {
        Flow.Processor<? super T, ? extends U> flowToReactiveProcessor;
        Objects.requireNonNull(reactiveStreamsProcessor, "reactiveStreamsProcessor");
        if (reactiveStreamsProcessor instanceof ReactiveToFlowProcessor) {
            flowToReactiveProcessor = ((ReactiveToFlowProcessor) reactiveStreamsProcessor).flow;
        } else if (reactiveStreamsProcessor instanceof Flow.Processor) {
            flowToReactiveProcessor = (Flow.Processor) reactiveStreamsProcessor;
        } else {
            flowToReactiveProcessor = new FlowToReactiveProcessor(reactiveStreamsProcessor);
        }
        return flowToReactiveProcessor;
    }

    public static <T> Flow.Subscriber<T> toFlowSubscriber(Subscriber<T> reactiveStreamsSubscriber) {
        Flow.Subscriber<? super T> flowToReactiveSubscriber;
        Objects.requireNonNull(reactiveStreamsSubscriber, "reactiveStreamsSubscriber");
        if (reactiveStreamsSubscriber instanceof ReactiveToFlowSubscriber) {
            flowToReactiveSubscriber = ((ReactiveToFlowSubscriber) reactiveStreamsSubscriber).flow;
        } else if (reactiveStreamsSubscriber instanceof Flow.Subscriber) {
            flowToReactiveSubscriber = (Flow.Subscriber) reactiveStreamsSubscriber;
        } else {
            flowToReactiveSubscriber = new FlowToReactiveSubscriber(reactiveStreamsSubscriber);
        }
        return flowToReactiveSubscriber;
    }

    public static <T> Subscriber<T> toSubscriber(Flow.Subscriber<T> flowSubscriber) {
        Subscriber<? super T> reactiveToFlowSubscriber;
        Objects.requireNonNull(flowSubscriber, "flowSubscriber");
        if (flowSubscriber instanceof FlowToReactiveSubscriber) {
            reactiveToFlowSubscriber = ((FlowToReactiveSubscriber) flowSubscriber).reactiveStreams;
        } else if (flowSubscriber instanceof Subscriber) {
            reactiveToFlowSubscriber = (Subscriber) flowSubscriber;
        } else {
            reactiveToFlowSubscriber = new ReactiveToFlowSubscriber(flowSubscriber);
        }
        return reactiveToFlowSubscriber;
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters$FlowToReactiveSubscription.class */
    static final class FlowToReactiveSubscription implements Flow.Subscription {
        final Subscription reactiveStreams;

        public FlowToReactiveSubscription(Subscription reactive) {
            this.reactiveStreams = reactive;
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void request(long n) {
            this.reactiveStreams.request(n);
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void cancel() {
            this.reactiveStreams.cancel();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters$ReactiveToFlowSubscription.class */
    static final class ReactiveToFlowSubscription implements Subscription {
        final Flow.Subscription flow;

        public ReactiveToFlowSubscription(Flow.Subscription flow) {
            this.flow = flow;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long n) {
            this.flow.request(n);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.flow.cancel();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters$FlowToReactiveSubscriber.class */
    static final class FlowToReactiveSubscriber<T> implements Flow.Subscriber<T> {
        final Subscriber<? super T> reactiveStreams;

        public FlowToReactiveSubscriber(Subscriber<? super T> reactive) {
            this.reactiveStreams = reactive;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.reactiveStreams.onSubscribe(subscription == null ? null : new ReactiveToFlowSubscription(subscription));
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T item) {
            this.reactiveStreams.onNext(item);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable throwable) {
            this.reactiveStreams.onError(throwable);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.reactiveStreams.onComplete();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters$ReactiveToFlowSubscriber.class */
    static final class ReactiveToFlowSubscriber<T> implements Subscriber<T> {
        final Flow.Subscriber<? super T> flow;

        public ReactiveToFlowSubscriber(Flow.Subscriber<? super T> flow) {
            this.flow = flow;
        }

        @Override // org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.flow.onSubscribe(subscription == null ? null : new FlowToReactiveSubscription(subscription));
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T item) {
            this.flow.onNext(item);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable throwable) {
            this.flow.onError(throwable);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.flow.onComplete();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters$ReactiveToFlowProcessor.class */
    static final class ReactiveToFlowProcessor<T, U> implements Processor<T, U> {
        final Flow.Processor<? super T, ? extends U> flow;

        public ReactiveToFlowProcessor(Flow.Processor<? super T, ? extends U> flow) {
            this.flow = flow;
        }

        @Override // org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.flow.onSubscribe(subscription == null ? null : new FlowToReactiveSubscription(subscription));
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.flow.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable t) {
            this.flow.onError(t);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.flow.onComplete();
        }

        @Override // org.reactivestreams.Publisher
        public void subscribe(Subscriber<? super U> s) {
            this.flow.subscribe(s == null ? null : new FlowToReactiveSubscriber(s));
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters$FlowToReactiveProcessor.class */
    static final class FlowToReactiveProcessor<T, U> implements Flow.Processor<T, U> {
        final Processor<? super T, ? extends U> reactiveStreams;

        public FlowToReactiveProcessor(Processor<? super T, ? extends U> reactive) {
            this.reactiveStreams = reactive;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.reactiveStreams.onSubscribe(subscription == null ? null : new ReactiveToFlowSubscription(subscription));
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T t) {
            this.reactiveStreams.onNext(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable t) {
            this.reactiveStreams.onError(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.reactiveStreams.onComplete();
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber<? super U> s) {
            this.reactiveStreams.subscribe(s == null ? null : new ReactiveToFlowSubscriber(s));
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters$ReactivePublisherFromFlow.class */
    static final class ReactivePublisherFromFlow<T> implements Publisher<T> {
        final Flow.Publisher<? extends T> flow;

        public ReactivePublisherFromFlow(Flow.Publisher<? extends T> flowPublisher) {
            this.flow = flowPublisher;
        }

        @Override // org.reactivestreams.Publisher
        public void subscribe(Subscriber<? super T> reactive) {
            this.flow.subscribe(reactive == null ? null : new FlowToReactiveSubscriber(reactive));
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/reactive-streams-1.0.4.jar:org/reactivestreams/FlowAdapters$FlowPublisherFromReactive.class */
    static final class FlowPublisherFromReactive<T> implements Flow.Publisher<T> {
        final Publisher<? extends T> reactiveStreams;

        public FlowPublisherFromReactive(Publisher<? extends T> reactivePublisher) {
            this.reactiveStreams = reactivePublisher;
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber<? super T> flow) {
            this.reactiveStreams.subscribe(flow == null ? null : new ReactiveToFlowSubscriber(flow));
        }
    }
}
