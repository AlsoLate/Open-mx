package com.microsoft.signalr;

import com.google.gson.stream.JsonReader;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;
import io.reactivex.rxjava3.subjects.BehaviorSubject;
import io.reactivex.rxjava3.subjects.CompletableSubject;
import io.reactivex.rxjava3.subjects.ReplaySubject;
import io.reactivex.rxjava3.subjects.SingleSubject;
import io.reactivex.rxjava3.subjects.Subject;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HubConnection.class */
public class HubConnection implements AutoCloseable {
    private static final byte RECORD_SEPARATOR = 30;
    private static final List<Type> emptyArray = new ArrayList();
    private static final int MAX_NEGOTIATE_ATTEMPTS = 100;
    private final HubProtocol protocol;
    private final boolean skipNegotiate;
    private final Map<String, String> headers;
    private final HttpClient httpClient;
    private final Transport customTransport;
    private final OnReceiveCallBack callback;
    private final Single<String> accessTokenProvider;
    private final TransportEnum transportEnum;
    private String baseUrl;
    private List<OnClosedCallback> onClosedCallbackList;
    private long handshakeResponseTimeout;
    private final ReconnectingConnectionState state;
    private final CallbackMap handlers = new CallbackMap();
    private final int negotiateVersion = 1;
    private final Logger logger = LoggerFactory.getLogger(HubConnection.class);
    private long keepAliveInterval = 15000;
    private long serverTimeout = 30000;
    private long tickRate = 1000;

    public void setServerTimeout(long serverTimeoutInMilliseconds) {
        this.serverTimeout = serverTimeoutInMilliseconds;
    }

    public long getServerTimeout() {
        return this.serverTimeout;
    }

    public void setKeepAliveInterval(long keepAliveIntervalInMilliseconds) {
        this.keepAliveInterval = keepAliveIntervalInMilliseconds;
    }

    public long getKeepAliveInterval() {
        return this.keepAliveInterval;
    }

    public String getConnectionId() {
        ConnectionState state = this.state.getConnectionStateUnsynchronized(true);
        if (state != null) {
            return state.connectionId;
        }
        return null;
    }

    void setTickRate(long tickRateInMilliseconds) {
        this.tickRate = tickRateInMilliseconds;
    }

    Transport getTransport() {
        return this.state.getConnectionState().transport;
    }

    HubConnection(String url, Transport transport, boolean skipNegotiate, HttpClient httpClient, HubProtocol protocol, Single<String> accessTokenProvider, long handshakeResponseTimeout, Map<String, String> headers, TransportEnum transportEnum, Action1<OkHttpClient.Builder> configureBuilder) {
        this.handshakeResponseTimeout = 15000L;
        if (url == null || url.isEmpty()) {
            throw new IllegalArgumentException("A valid url is required.");
        }
        this.state = new ReconnectingConnectionState(this.logger);
        this.baseUrl = url;
        this.protocol = protocol;
        if (accessTokenProvider != null) {
            this.accessTokenProvider = accessTokenProvider;
        } else {
            this.accessTokenProvider = Single.just(HttpUrl.FRAGMENT_ENCODE_SET);
        }
        if (httpClient != null) {
            this.httpClient = httpClient;
        } else {
            this.httpClient = new DefaultHttpClient(configureBuilder);
        }
        if (transport != null) {
            this.transportEnum = TransportEnum.ALL;
            this.customTransport = transport;
        } else if (transportEnum != null) {
            this.transportEnum = transportEnum;
            this.customTransport = null;
        } else {
            this.transportEnum = TransportEnum.ALL;
            this.customTransport = null;
        }
        if (handshakeResponseTimeout > 0) {
            this.handshakeResponseTimeout = handshakeResponseTimeout;
        }
        this.headers = headers;
        this.skipNegotiate = skipNegotiate;
        this.callback = payload -> {
            ReceiveLoop(payload);
        };
    }

    private Single<NegotiateResponse> handleNegotiate(String url, Map<String, String> localHeaders) {
        HttpRequest request = new HttpRequest();
        request.addHeaders(localHeaders);
        HttpClient httpClient = this.httpClient;
        Objects.requireNonNull(this);
        return httpClient.post(Negotiate.resolveNegotiateUrl(url, 1), request).map(response -> {
            if (response.getStatusCode() != 200) {
                throw new HttpRequestException(String.format("Unexpected status code returned from negotiate: %d %s.", Integer.valueOf(response.getStatusCode()), response.getStatusText()), response.getStatusCode());
            }
            JsonReader reader = new JsonReader(new StringReader(new String(response.getContent().array(), StandardCharsets.UTF_8)));
            NegotiateResponse negotiateResponse = new NegotiateResponse(reader);
            if (negotiateResponse.getError() != null) {
                throw new RuntimeException(negotiateResponse.getError());
            }
            if (negotiateResponse.getAccessToken() != null) {
                localHeaders.put("Authorization", "Bearer " + negotiateResponse.getAccessToken());
            }
            return negotiateResponse;
        });
    }

    public HubConnectionState getConnectionState() {
        return this.state.getHubConnectionState();
    }

    String getBaseUrl() {
        return this.baseUrl;
    }

    public void setBaseUrl(String url) {
        if (url == null || url.isEmpty()) {
            throw new IllegalArgumentException("The HubConnection url must be a valid url.");
        }
        if (this.state.getHubConnectionState() != HubConnectionState.DISCONNECTED) {
            throw new IllegalStateException("The HubConnection must be in the disconnected state to change the url.");
        }
        this.baseUrl = url;
    }

    public Completable start() {
        Single<NegotiateResponse> negotiate;
        CompletableSubject localStart = CompletableSubject.create();
        this.state.lock.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.DISCONNECTED) {
                this.logger.debug("The connection is in the '{}' state. Waiting for in-progress start to complete or completing this start immediately.", this.state.getHubConnectionState());
                return this.state.getConnectionStateUnsynchronized(false).startTask;
            }
            this.state.changeState(HubConnectionState.DISCONNECTED, HubConnectionState.CONNECTING);
            CompletableSubject tokenCompletable = CompletableSubject.create();
            Map<String, String> localHeaders = new HashMap<>();
            localHeaders.put(UserAgentHelper.getUserAgentName(), UserAgentHelper.createUserAgentString());
            if (this.headers != null) {
                localHeaders.putAll(this.headers);
            }
            ConnectionState connectionState = new ConnectionState(this);
            this.state.setConnectionState(connectionState);
            connectionState.startTask = localStart;
            this.accessTokenProvider.subscribe(token -> {
                if (token != null && !token.isEmpty()) {
                    localHeaders.put("Authorization", "Bearer " + token);
                }
                tokenCompletable.onComplete();
            }, error -> {
                tokenCompletable.onError(error);
            });
            if (!this.skipNegotiate) {
                negotiate = tokenCompletable.andThen(Single.defer(() -> {
                    return startNegotiate(this.baseUrl, 0, localHeaders);
                }));
            } else {
                negotiate = tokenCompletable.andThen(Single.defer(() -> {
                    return Single.just(new NegotiateResponse(this.baseUrl));
                }));
            }
            negotiate.flatMapCompletable(negotiateResponse -> {
                TransportEnum chosenTransport;
                this.logger.debug("Starting HubConnection.");
                Transport transport = this.customTransport;
                if (transport == null) {
                    Single<String> tokenProvider = negotiateResponse.getAccessToken() != null ? Single.just(negotiateResponse.getAccessToken()) : this.accessTokenProvider;
                    if (this.skipNegotiate) {
                        if (this.transportEnum != TransportEnum.WEBSOCKETS) {
                            throw new RuntimeException("Negotiation can only be skipped when using the WebSocket transport directly with '.withTransport(TransportEnum.WEBSOCKETS)' on the 'HubConnectionBuilder'.");
                        }
                        chosenTransport = this.transportEnum;
                    } else {
                        chosenTransport = negotiateResponse.getChosenTransport();
                    }
                    switch (chosenTransport) {
                        case LONG_POLLING:
                            transport = new LongPollingTransport(localHeaders, this.httpClient, tokenProvider);
                            break;
                        default:
                            transport = new WebSocketTransport(localHeaders, this.httpClient);
                            break;
                    }
                }
                connectionState.transport = transport;
                transport.setOnReceive(this.callback);
                transport.setOnClose(message -> {
                    stopConnection(message);
                });
                return transport.start(negotiateResponse.getFinalUrl()).andThen(Completable.defer(() -> {
                    ByteBuffer handshake = HandshakeProtocol.createHandshakeRequestMessage(new HandshakeRequestMessage(this.protocol.getName(), this.protocol.getVersion()));
                    this.state.lock();
                    try {
                        if (this.state.hubConnectionState != HubConnectionState.CONNECTING) {
                            return Completable.error(new RuntimeException("Connection closed while trying to connect."));
                        }
                        return connectionState.transport.send(handshake).andThen(Completable.defer(() -> {
                            this.state.lock();
                            try {
                                ConnectionState activeState = this.state.getConnectionStateUnsynchronized(true);
                                if (activeState != null && activeState == connectionState) {
                                    connectionState.timeoutHandshakeResponse(this.handshakeResponseTimeout, TimeUnit.MILLISECONDS);
                                    return connectionState.handshakeResponseSubject.andThen(Completable.defer(() -> {
                                        this.state.lock();
                                        try {
                                            ConnectionState activeState2 = this.state.getConnectionStateUnsynchronized(true);
                                            if (activeState2 == null || activeState2 != connectionState) {
                                                return Completable.error(new RuntimeException("Connection closed while waiting for handshake."));
                                            }
                                            this.state.changeState(HubConnectionState.CONNECTING, HubConnectionState.CONNECTED);
                                            this.logger.info("HubConnection started.");
                                            connectionState.resetServerTimeout();
                                            if (negotiateResponse.getChosenTransport() != TransportEnum.LONG_POLLING) {
                                                connectionState.activatePingTimer();
                                            }
                                            return Completable.complete();
                                        } finally {
                                            this.state.unlock();
                                        }
                                    }));
                                }
                                return Completable.error(new RuntimeException("Connection closed while sending handshake."));
                            } finally {
                                this.state.unlock();
                            }
                        }));
                    } finally {
                        this.state.unlock();
                    }
                }));
            }).subscribe(() -> {
                localStart.onComplete();
            }, error2 -> {
                this.state.lock();
                try {
                    ConnectionState activeState = this.state.getConnectionStateUnsynchronized(true);
                    if (activeState == connectionState) {
                        this.state.changeState(HubConnectionState.CONNECTING, HubConnectionState.DISCONNECTED);
                    }
                } catch (Exception e) {
                } finally {
                    this.state.unlock();
                }
                localStart.onError(error2);
            });
            return localStart;
        } finally {
            this.state.lock.unlock();
        }
    }

    private Single<NegotiateResponse> startNegotiate(String url, int negotiateAttempts, Map<String, String> localHeaders) {
        if (this.state.getHubConnectionState() != HubConnectionState.CONNECTING) {
            throw new RuntimeException("HubConnection trying to negotiate when not in the CONNECTING state.");
        }
        return handleNegotiate(url, localHeaders).flatMap(response -> {
            String connectionToken;
            if (response.getRedirectUrl() != null && negotiateAttempts >= 100) {
                throw new RuntimeException("Negotiate redirection limit exceeded.");
            }
            if (response.getRedirectUrl() == null) {
                Set<String> transports = response.getAvailableTransports();
                if (this.transportEnum == TransportEnum.ALL) {
                    if (transports.contains("WebSockets")) {
                        response.setChosenTransport(TransportEnum.WEBSOCKETS);
                    } else if (transports.contains("LongPolling")) {
                        response.setChosenTransport(TransportEnum.LONG_POLLING);
                    } else {
                        throw new RuntimeException("There were no compatible transports on the server.");
                    }
                } else {
                    if ((this.transportEnum == TransportEnum.WEBSOCKETS && !transports.contains("WebSockets")) || (this.transportEnum == TransportEnum.LONG_POLLING && !transports.contains("LongPolling"))) {
                        throw new RuntimeException("There were no compatible transports on the server.");
                    }
                    response.setChosenTransport(this.transportEnum);
                }
                if (response.getVersion() > 0) {
                    this.state.getConnectionState().connectionId = response.getConnectionId();
                    connectionToken = response.getConnectionToken();
                } else {
                    connectionToken = response.getConnectionId();
                    this.state.getConnectionState().connectionId = connectionToken;
                }
                String finalUrl = Utils.appendQueryString(url, "id=" + connectionToken);
                response.setFinalUrl(finalUrl);
                return Single.just(response);
            }
            return startNegotiate(response.getRedirectUrl(), negotiateAttempts + 1, localHeaders);
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Completable stop(String errorMessage) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() == HubConnectionState.DISCONNECTED) {
                Completable completableComplete = Completable.complete();
                this.state.unlock();
                return completableComplete;
            }
            ConnectionState connectionState = this.state.getConnectionStateUnsynchronized(false);
            if (errorMessage != null) {
                connectionState.stopError = errorMessage;
                this.logger.error("HubConnection disconnected with an error: {}.", errorMessage);
            } else {
                this.logger.debug("Stopping HubConnection.");
            }
            Completable startTask = connectionState.startTask;
            this.state.unlock();
            Completable stopTask = startTask.onErrorComplete().andThen(Completable.defer(() -> {
                Completable stop = connectionState.transport.stop();
                stop.onErrorComplete().subscribe();
                return stop;
            }));
            stopTask.onErrorComplete().subscribe();
            return stopTask;
        } catch (Throwable th) {
            this.state.unlock();
            throw th;
        }
    }

    private void ReceiveLoop(ByteBuffer payload) {
        this.state.lock();
        try {
            ConnectionState connectionState = this.state.getConnectionState();
            connectionState.resetServerTimeout();
            connectionState.handleHandshake(payload);
            if (payload.hasRemaining()) {
                List<HubMessage> messages = this.protocol.parseMessages(payload, connectionState);
                this.state.unlock();
                for (HubMessage message : messages) {
                    this.logger.debug("Received message of type {}.", message.getMessageType());
                    switch (message.getMessageType()) {
                        case INVOCATION_BINDING_FAILURE:
                            InvocationBindingFailureMessage msg = (InvocationBindingFailureMessage) message;
                            this.logger.error("Failed to bind arguments received in invocation '{}' of '{}'.", new Object[]{msg.getInvocationId(), msg.getTarget(), msg.getException()});
                            break;
                        case INVOCATION:
                            InvocationMessage invocationMessage = (InvocationMessage) message;
                            connectionState.dispatchInvocation(invocationMessage);
                            break;
                        case CLOSE:
                            this.logger.info("Close message received from server.");
                            CloseMessage closeMessage = (CloseMessage) message;
                            stop(closeMessage.getError());
                            break;
                        case COMPLETION:
                            CompletionMessage completionMessage = (CompletionMessage) message;
                            InvocationRequest irq = connectionState.tryRemoveInvocation(completionMessage.getInvocationId());
                            if (irq == null) {
                                this.logger.warn("Dropped unsolicited Completion message for invocation '{}'.", completionMessage.getInvocationId());
                            } else {
                                irq.complete(completionMessage);
                            }
                            break;
                        case STREAM_ITEM:
                            StreamItem streamItem = (StreamItem) message;
                            InvocationRequest streamInvocationRequest = connectionState.getInvocation(streamItem.getInvocationId());
                            if (streamInvocationRequest == null) {
                                this.logger.warn("Dropped unsolicited Completion message for invocation '{}'.", streamItem.getInvocationId());
                            } else {
                                streamInvocationRequest.addItem(streamItem);
                            }
                            break;
                        case STREAM_INVOCATION:
                        case CANCEL_INVOCATION:
                            this.logger.error("This client does not support {} messages.", message.getMessageType());
                            throw new UnsupportedOperationException(String.format("The message type %s is not supported yet.", message.getMessageType()));
                    }
                }
                return;
            }
            this.state.unlock();
        } catch (Throwable th) {
            this.state.unlock();
            throw th;
        }
    }

    public Completable stop() {
        return stop(null);
    }

    private void stopConnection(String errorMessage) {
        RuntimeException exception = null;
        this.state.lock();
        try {
            ConnectionState connectionState = this.state.getConnectionStateUnsynchronized(true);
            if (connectionState == null) {
                this.logger.error("'stopConnection' called with a null ConnectionState. This is not expected, please file a bug. https://github.com/dotnet/aspnetcore/issues/new?assignees=&labels=&template=bug_report.md");
                this.state.unlock();
                return;
            }
            if (connectionState.stopError != null) {
                errorMessage = connectionState.stopError;
            }
            if (errorMessage != null) {
                exception = new RuntimeException(errorMessage);
                this.logger.error("HubConnection disconnected with an error {}.", errorMessage);
            }
            this.state.setConnectionState(null);
            connectionState.cancelOutstandingInvocations(exception);
            connectionState.close();
            this.logger.info("HubConnection stopped.");
            this.state.changeState(HubConnectionState.DISCONNECTED);
            this.state.unlock();
            if (this.onClosedCallbackList != null) {
                for (OnClosedCallback callback : this.onClosedCallbackList) {
                    try {
                        callback.invoke(exception);
                    } catch (Exception ex) {
                        this.logger.warn("Invoking 'onClosed' method failed:", ex);
                    }
                }
            }
        } catch (Throwable th) {
            this.state.unlock();
            throw th;
        }
    }

    public void send(String method, Object... args) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("The 'send' method cannot be called if the connection is not active.");
            }
            sendInvocationMessage(method, args);
            this.state.unlock();
        } catch (Throwable th) {
            this.state.unlock();
            throw th;
        }
    }

    private void sendInvocationMessage(String method, Object[] args) {
        sendInvocationMessage(method, args, null, false);
    }

    private void sendInvocationMessage(String method, Object[] args, String id, Boolean isStreamInvocation) {
        InvocationMessage invocationMessage;
        List<String> streamIds = new ArrayList<>();
        List<Observable> streams = new ArrayList<>();
        Object[] args2 = checkUploadStream(args, streamIds, streams);
        if (isStreamInvocation.booleanValue()) {
            invocationMessage = new StreamInvocationMessage(null, id, method, args2, streamIds);
        } else {
            invocationMessage = new InvocationMessage(null, id, method, args2, streamIds);
        }
        sendHubMessageWithLock(invocationMessage);
        launchStreams(streamIds, streams);
    }

    void launchStreams(List<String> streamIds, List<Observable> streams) {
        if (streams.isEmpty()) {
            return;
        }
        for (int i = 0; i < streamIds.size(); i++) {
            String streamId = streamIds.get(i);
            Observable stream = streams.get(i);
            stream.subscribe(item -> {
                sendHubMessageWithLock(new StreamItem(null, streamId, item));
            }, error -> {
                sendHubMessageWithLock(new CompletionMessage(null, streamId, null, error.toString()));
            }, () -> {
                sendHubMessageWithLock(new CompletionMessage(null, streamId, null, null));
            });
        }
    }

    Object[] checkUploadStream(Object[] args, List<String> streamIds, List<Observable> streams) {
        if (args == null) {
            return new Object[]{null};
        }
        ConnectionState connectionState = this.state.getConnectionState();
        List<Object> params = new ArrayList<>(Arrays.asList(args));
        for (Object arg : args) {
            if (arg instanceof Observable) {
                params.remove(arg);
                Observable stream = (Observable) arg;
                String streamId = connectionState.getNextInvocationId();
                streamIds.add(streamId);
                streams.add(stream);
            }
        }
        return params.toArray();
    }

    public Completable invoke(String method, Object... args) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("The 'invoke' method cannot be called if the connection is not active.");
            }
            ConnectionState connectionState = this.state.getConnectionStateUnsynchronized(false);
            String id = connectionState.getNextInvocationId();
            CompletableSubject subject = CompletableSubject.create();
            InvocationRequest irq = new InvocationRequest(null, id);
            connectionState.addInvocation(irq);
            Subject<Object> pendingCall = irq.getPendingCall();
            pendingCall.subscribe(result -> {
                subject.onComplete();
            }, error -> {
                subject.onError(error);
            }, () -> {
                subject.onComplete();
            });
            sendInvocationMessage(method, args, id, false);
            this.state.unlock();
            return subject;
        } catch (Throwable th) {
            this.state.unlock();
            throw th;
        }
    }

    public <T> Single<T> invoke(Class<T> returnType, String method, Object... args) {
        return invoke(returnType, returnType, method, args);
    }

    public <T> Single<T> invoke(Type returnType, String method, Object... args) {
        Class<?> returnClass = Utils.typeToClass(returnType);
        return invoke(returnType, returnClass, method, args);
    }

    private <T> Single<T> invoke(Type returnType, Class<?> returnClass, String method, Object... args) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("The 'invoke' method cannot be called if the connection is not active.");
            }
            ConnectionState connectionState = this.state.getConnectionStateUnsynchronized(false);
            String id = connectionState.getNextInvocationId();
            InvocationRequest irq = new InvocationRequest(returnType, id);
            connectionState.addInvocation(irq);
            SingleSubject<T> subject = SingleSubject.create();
            Subject<Object> pendingCall = irq.getPendingCall();
            pendingCall.subscribe(result -> {
                subject.onSuccess(Utils.cast((Class<?>) returnClass, result));
            }, error -> {
                subject.onError(error);
            });
            sendInvocationMessage(method, args, id, false);
            this.state.unlock();
            return subject;
        } catch (Throwable th) {
            this.state.unlock();
            throw th;
        }
    }

    public <T> Observable<T> stream(Class<T> returnType, String method, Object... args) {
        return stream(returnType, returnType, method, args);
    }

    public <T> Observable<T> stream(Type returnType, String method, Object... args) {
        Class<?> returnClass = Utils.typeToClass(returnType);
        return stream(returnType, returnClass, method, args);
    }

    private <T> Observable<T> stream(Type returnType, Class<?> returnClass, String method, Object... args) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("The 'stream' method cannot be called if the connection is not active.");
            }
            ConnectionState connectionState = this.state.getConnectionStateUnsynchronized(false);
            String invocationId = connectionState.getNextInvocationId();
            InvocationRequest irq = new InvocationRequest(returnType, invocationId);
            connectionState.addInvocation(irq);
            AtomicInteger subscriptionCount = new AtomicInteger();
            ReplaySubject<T> subject = ReplaySubject.create();
            Subject<Object> pendingCall = irq.getPendingCall();
            pendingCall.subscribe(result -> {
                subject.onNext(Utils.cast((Class<?>) returnClass, result));
            }, error -> {
                subject.onError(error);
            }, () -> {
                subject.onComplete();
            });
            Observable<T> observable = subject.doOnSubscribe(subscriber -> {
                subscriptionCount.incrementAndGet();
            });
            sendInvocationMessage(method, args, invocationId, true);
            Observable<T> observableDoOnDispose = observable.doOnDispose(() -> {
                if (subscriptionCount.decrementAndGet() == 0) {
                    CancelInvocationMessage cancelInvocationMessage = new CancelInvocationMessage(null, invocationId);
                    sendHubMessageWithLock(cancelInvocationMessage);
                    connectionState.tryRemoveInvocation(invocationId);
                    subject.onComplete();
                }
            });
            this.state.unlock();
            return observableDoOnDispose;
        } catch (Throwable th) {
            this.state.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendHubMessageWithLock(HubMessage message) {
        this.state.lock();
        try {
            if (this.state.getHubConnectionState() != HubConnectionState.CONNECTED) {
                throw new RuntimeException("Trying to send and message while the connection is not active.");
            }
            ByteBuffer serializedMessage = this.protocol.writeMessage(message);
            if (message.getMessageType() == HubMessageType.INVOCATION) {
                this.logger.debug("Sending {} message '{}'.", message.getMessageType().name(), ((InvocationMessage) message).getInvocationId());
            } else if (message.getMessageType() == HubMessageType.STREAM_INVOCATION) {
                this.logger.debug("Sending {} message '{}'.", message.getMessageType().name(), ((StreamInvocationMessage) message).getInvocationId());
            } else {
                this.logger.debug("Sending {} message.", message.getMessageType().name());
            }
            ConnectionState connectionState = this.state.getConnectionStateUnsynchronized(false);
            connectionState.transport.send(serializedMessage).subscribeWith(CompletableSubject.create());
            connectionState.resetKeepAlive();
            this.state.unlock();
        } catch (Throwable th) {
            this.state.unlock();
            throw th;
        }
    }

    public void remove(String name) {
        this.handlers.remove(name);
        this.logger.trace("Removing handlers for client method: {}.", name);
    }

    public void onClosed(OnClosedCallback callback) {
        if (this.onClosedCallbackList == null) {
            this.onClosedCallbackList = new ArrayList();
        }
        this.onClosedCallbackList.add(callback);
    }

    public Subscription on(String target, Action callback) {
        ActionBase action = args -> {
            callback.invoke();
            return Completable.complete();
        };
        return registerHandler(target, action, new Type[0]);
    }

    public <T1> Subscription on(String target, Action1<T1> callback, Class<T1> param1) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast((Class<?>) param1, params[0]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1);
    }

    public <T1, T2> Subscription on(String target, Action2<T1, T2> callback, Class<T1> param1, Class<T2> param2) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2);
    }

    public <T1, T2, T3> Subscription on(String target, Action3<T1, T2, T3> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3);
    }

    public <T1, T2, T3, T4> Subscription on(String target, Action4<T1, T2, T3, T4> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4);
    }

    public <T1, T2, T3, T4, T5> Subscription on(String target, Action5<T1, T2, T3, T4, T5> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4, Class<T5> param5) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]), Utils.cast((Class<?>) param5, params[4]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5);
    }

    public <T1, T2, T3, T4, T5, T6> Subscription on(String target, Action6<T1, T2, T3, T4, T5, T6> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4, Class<T5> param5, Class<T6> param6) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]), Utils.cast((Class<?>) param5, params[4]), Utils.cast((Class<?>) param6, params[5]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6);
    }

    public <T1, T2, T3, T4, T5, T6, T7> Subscription on(String target, Action7<T1, T2, T3, T4, T5, T6, T7> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4, Class<T5> param5, Class<T6> param6, Class<T7> param7) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]), Utils.cast((Class<?>) param5, params[4]), Utils.cast((Class<?>) param6, params[5]), Utils.cast((Class<?>) param7, params[6]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6, param7);
    }

    public <T1, T2, T3, T4, T5, T6, T7, T8> Subscription on(String target, Action8<T1, T2, T3, T4, T5, T6, T7, T8> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4, Class<T5> param5, Class<T6> param6, Class<T7> param7, Class<T8> param8) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]), Utils.cast((Class<?>) param5, params[4]), Utils.cast((Class<?>) param6, params[5]), Utils.cast((Class<?>) param7, params[6]), Utils.cast((Class<?>) param8, params[7]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6, param7, param8);
    }

    public <T1> Subscription on(String target, Action1<T1> callback, Type param1) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast(param1, params[0]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1);
    }

    public <T1, T2> Subscription on(String target, Action2<T1, T2> callback, Type param1, Type param2) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast(param1, params[0]), Utils.cast(param2, params[1]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2);
    }

    public <T1, T2, T3> Subscription on(String target, Action3<T1, T2, T3> callback, Type param1, Type param2, Type param3) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast(param1, params[0]), Utils.cast(param2, params[1]), Utils.cast(param3, params[2]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3);
    }

    public <T1, T2, T3, T4> Subscription on(String target, Action4<T1, T2, T3, T4> callback, Type param1, Type param2, Type param3, Type param4) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast(param1, params[0]), Utils.cast(param2, params[1]), Utils.cast(param3, params[2]), Utils.cast(param4, params[3]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4);
    }

    public <T1, T2, T3, T4, T5> Subscription on(String target, Action5<T1, T2, T3, T4, T5> callback, Type param1, Type param2, Type param3, Type param4, Type param5) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast(param1, params[0]), Utils.cast(param2, params[1]), Utils.cast(param3, params[2]), Utils.cast(param4, params[3]), Utils.cast(param5, params[4]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5);
    }

    public <T1, T2, T3, T4, T5, T6> Subscription on(String target, Action6<T1, T2, T3, T4, T5, T6> callback, Type param1, Type param2, Type param3, Type param4, Type param5, Type param6) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast(param1, params[0]), Utils.cast(param2, params[1]), Utils.cast(param3, params[2]), Utils.cast(param4, params[3]), Utils.cast(param5, params[4]), Utils.cast(param6, params[5]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6);
    }

    public <T1, T2, T3, T4, T5, T6, T7> Subscription on(String target, Action7<T1, T2, T3, T4, T5, T6, T7> callback, Type param1, Type param2, Type param3, Type param4, Type param5, Type param6, Type param7) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast(param1, params[0]), Utils.cast(param2, params[1]), Utils.cast(param3, params[2]), Utils.cast(param4, params[3]), Utils.cast(param5, params[4]), Utils.cast(param6, params[5]), Utils.cast(param7, params[6]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6, param7);
    }

    public <T1, T2, T3, T4, T5, T6, T7, T8> Subscription on(String target, Action8<T1, T2, T3, T4, T5, T6, T7, T8> callback, Type param1, Type param2, Type param3, Type param4, Type param5, Type param6, Type param7, Type param8) {
        ActionBase action = params -> {
            callback.invoke(Utils.cast(param1, params[0]), Utils.cast(param2, params[1]), Utils.cast(param3, params[2]), Utils.cast(param4, params[3]), Utils.cast(param5, params[4]), Utils.cast(param6, params[5]), Utils.cast(param7, params[6]), Utils.cast(param8, params[7]));
            return Completable.complete();
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6, param7, param8);
    }

    public <TResult> Subscription onWithResult(String target, FunctionSingle<TResult> callback) {
        FunctionBase action = args -> {
            return callback.invoke().cast(Object.class);
        };
        return registerHandler(target, action, new Type[0]);
    }

    public <T1, TResult> Subscription onWithResult(String target, Function1Single<T1, TResult> callback, Class<T1> param1) {
        FunctionBase action = params -> {
            return callback.invoke(Utils.cast((Class<?>) param1, params[0])).cast(Object.class);
        };
        return registerHandler(target, action, param1);
    }

    public <T1, T2, TResult> Subscription onWithResult(String target, Function2Single<T1, T2, TResult> callback, Class<T1> param1, Class<T2> param2) {
        FunctionBase action = params -> {
            return callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1])).cast(Object.class);
        };
        return registerHandler(target, action, param1, param2);
    }

    public <T1, T2, T3, TResult> Subscription onWithResult(String target, Function3Single<T1, T2, T3, TResult> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3) {
        FunctionBase action = params -> {
            return callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2])).cast(Object.class);
        };
        return registerHandler(target, action, param1, param2, param3);
    }

    public <T1, T2, T3, T4, TResult> Subscription onWithResult(String target, Function4Single<T1, T2, T3, T4, TResult> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4) {
        FunctionBase action = params -> {
            return callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3])).cast(Object.class);
        };
        return registerHandler(target, action, param1, param2, param3, param4);
    }

    public <T1, T2, T3, T4, T5, TResult> Subscription onWithResult(String target, Function5Single<T1, T2, T3, T4, T5, TResult> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4, Class<T5> param5) {
        FunctionBase action = params -> {
            return callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]), Utils.cast((Class<?>) param5, params[4])).cast(Object.class);
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5);
    }

    public <T1, T2, T3, T4, T5, T6, TResult> Subscription onWithResult(String target, Function6Single<T1, T2, T3, T4, T5, T6, TResult> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4, Class<T5> param5, Class<T6> param6) {
        FunctionBase action = params -> {
            return callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]), Utils.cast((Class<?>) param5, params[4]), Utils.cast((Class<?>) param6, params[5])).cast(Object.class);
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6);
    }

    public <T1, T2, T3, T4, T5, T6, T7, TResult> Subscription onWithResult(String target, Function7Single<T1, T2, T3, T4, T5, T6, T7, TResult> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4, Class<T5> param5, Class<T6> param6, Class<T7> param7) {
        FunctionBase action = params -> {
            return callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]), Utils.cast((Class<?>) param5, params[4]), Utils.cast((Class<?>) param6, params[5]), Utils.cast((Class<?>) param7, params[6])).cast(Object.class);
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6, param7);
    }

    public <T1, T2, T3, T4, T5, T6, T7, T8, TResult> Subscription onWithResult(String target, Function8Single<T1, T2, T3, T4, T5, T6, T7, T8, TResult> callback, Class<T1> param1, Class<T2> param2, Class<T3> param3, Class<T4> param4, Class<T5> param5, Class<T6> param6, Class<T7> param7, Class<T8> param8) {
        FunctionBase action = params -> {
            return callback.invoke(Utils.cast((Class<?>) param1, params[0]), Utils.cast((Class<?>) param2, params[1]), Utils.cast((Class<?>) param3, params[2]), Utils.cast((Class<?>) param4, params[3]), Utils.cast((Class<?>) param5, params[4]), Utils.cast((Class<?>) param6, params[5]), Utils.cast((Class<?>) param7, params[6]), Utils.cast((Class<?>) param8, params[7])).cast(Object.class);
        };
        return registerHandler(target, action, param1, param2, param3, param4, param5, param6, param7, param8);
    }

    private Subscription registerHandler(String target, Object action, Type... types) {
        InvocationHandler handler = this.handlers.put(target, action, types);
        this.logger.debug("Registering handler for client method: '{}'.", target);
        return new Subscription(this.handlers, handler, target);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HubConnection$ConnectionState.class */
    private final class ConnectionState implements InvocationBinder {
        private final HubConnection connection;
        private final AtomicInteger nextId = new AtomicInteger(0);
        private final HashMap<String, InvocationRequest> pendingInvocations = new HashMap<>();
        private final AtomicLong nextServerTimeout = new AtomicLong();
        private final AtomicLong nextPingActivation = new AtomicLong();
        private Timer pingTimer = null;
        private Boolean handshakeReceived = false;
        private ScheduledExecutorService handshakeTimeout = null;
        private BehaviorSubject<InvocationMessage> messages = BehaviorSubject.create();
        private ExecutorService resultInvocationPool = null;
        public final Lock lock = new ReentrantLock();
        public final CompletableSubject handshakeResponseSubject = CompletableSubject.create();
        public Transport transport;
        public String connectionId;
        public String stopError;
        public Completable startTask;

        public ConnectionState(HubConnection connection) {
            this.connection = connection;
        }

        public String getNextInvocationId() {
            int i = this.nextId.incrementAndGet();
            return Integer.toString(i);
        }

        public void cancelOutstandingInvocations(Exception ex) {
            this.lock.lock();
            try {
                Collection<String> keys = this.pendingInvocations.keySet();
                for (String key : keys) {
                    if (ex == null) {
                        this.pendingInvocations.get(key).cancel();
                    } else {
                        this.pendingInvocations.get(key).fail(ex);
                    }
                }
                this.pendingInvocations.clear();
            } finally {
                this.lock.unlock();
            }
        }

        public void addInvocation(InvocationRequest irq) {
            this.lock.lock();
            try {
                if (this.pendingInvocations.containsKey(irq.getInvocationId())) {
                    throw new IllegalStateException("Invocation Id is already used");
                }
                this.pendingInvocations.put(irq.getInvocationId(), irq);
                this.lock.unlock();
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }

        public InvocationRequest getInvocation(String id) {
            this.lock.lock();
            try {
                return this.pendingInvocations.get(id);
            } finally {
                this.lock.unlock();
            }
        }

        public InvocationRequest tryRemoveInvocation(String id) {
            this.lock.lock();
            try {
                return this.pendingInvocations.remove(id);
            } finally {
                this.lock.unlock();
            }
        }

        public void resetServerTimeout() {
            this.nextServerTimeout.set(System.currentTimeMillis() + HubConnection.this.serverTimeout);
        }

        public void resetKeepAlive() {
            this.nextPingActivation.set(System.currentTimeMillis() + HubConnection.this.keepAliveInterval);
        }

        public void activatePingTimer() {
            this.pingTimer = new Timer();
            this.pingTimer.schedule(new TimerTask() { // from class: com.microsoft.signalr.HubConnection.ConnectionState.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        if (System.currentTimeMillis() > ConnectionState.this.nextServerTimeout.get()) {
                            HubConnection.this.stop("Server timeout elapsed without receiving a message from the server.");
                        } else {
                            if (System.currentTimeMillis() > ConnectionState.this.nextPingActivation.get()) {
                                HubConnection.this.sendHubMessageWithLock(PingMessage.getInstance());
                            }
                        }
                    } catch (Exception e) {
                        HubConnection.this.logger.warn("Error sending ping: {}.", e.getMessage());
                        ConnectionState.this.pingTimer.cancel();
                    }
                }
            }, new Date(0L), HubConnection.this.tickRate);
        }

        public void handleHandshake(ByteBuffer payload) {
            if (!this.handshakeReceived.booleanValue()) {
                List<Byte> handshakeByteList = new ArrayList<>();
                byte b = payload.get();
                while (true) {
                    byte curr = b;
                    if (curr == 30) {
                        break;
                    }
                    handshakeByteList.add(Byte.valueOf(curr));
                    b = payload.get();
                }
                int handshakeLength = handshakeByteList.size() + 1;
                byte[] handshakeBytes = new byte[handshakeLength - 1];
                for (int i = 0; i < handshakeLength - 1; i++) {
                    handshakeBytes[i] = handshakeByteList.get(i).byteValue();
                }
                String handshakeResponseString = new String(handshakeBytes, StandardCharsets.UTF_8);
                try {
                    HandshakeResponseMessage handshakeResponse = HandshakeProtocol.parseHandshakeResponse(handshakeResponseString);
                    if (handshakeResponse.getHandshakeError() != null) {
                        String errorMessage = "Error in handshake " + handshakeResponse.getHandshakeError();
                        HubConnection.this.logger.error(errorMessage);
                        RuntimeException exception = new RuntimeException(errorMessage);
                        errorHandshake(exception);
                        throw exception;
                    }
                    this.handshakeReceived = true;
                    this.handshakeResponseSubject.onComplete();
                    startInvocationProcessing();
                } catch (RuntimeException ex) {
                    RuntimeException exception2 = new RuntimeException("An invalid handshake response was received from the server.", ex);
                    errorHandshake(exception2);
                    throw exception2;
                }
            }
        }

        public void timeoutHandshakeResponse(long timeout, TimeUnit unit) {
            this.handshakeTimeout = Executors.newSingleThreadScheduledExecutor();
            this.handshakeTimeout.schedule(() -> {
                errorHandshake(new TimeoutException("Timed out waiting for the server to respond to the handshake message."));
            }, timeout, unit);
        }

        public void close() {
            this.handshakeResponseSubject.onComplete();
            this.messages.onComplete();
            if (this.pingTimer != null) {
                this.pingTimer.cancel();
            }
            if (this.handshakeTimeout != null) {
                this.handshakeTimeout.shutdownNow();
            }
            if (this.resultInvocationPool != null) {
                this.resultInvocationPool.shutdownNow();
            }
        }

        public void dispatchInvocation(InvocationMessage message) {
            this.messages.onNext(message);
        }

        private void startInvocationProcessing() {
            this.resultInvocationPool = Executors.newCachedThreadPool();
            this.messages.observeOn(Schedulers.io()).subscribe(invocationMessage -> {
                if (invocationMessage.getInvocationId() != null) {
                    this.resultInvocationPool.submit(() -> {
                        handleInvocation(invocationMessage);
                    });
                } else {
                    handleInvocation(invocationMessage);
                }
            }, e -> {
                HubConnection.this.stop(e.getMessage());
            }, () -> {
            });
        }

        private void handleInvocation(InvocationMessage invocationMessage) {
            List<InvocationHandler> handlers = this.connection.handlers.get(invocationMessage.getTarget());
            boolean expectsResult = invocationMessage.getInvocationId() != null;
            if (handlers == null) {
                if (expectsResult) {
                    HubConnection.this.logger.warn("Failed to find a value returning handler for '{}' method. Sending error to server.", invocationMessage.getTarget());
                    HubConnection.this.sendHubMessageWithLock(new CompletionMessage(null, invocationMessage.getInvocationId(), null, "Client did not provide a result."));
                    return;
                } else {
                    HubConnection.this.logger.warn("Failed to find handler for '{}' method.", invocationMessage.getTarget());
                    return;
                }
            }
            Object result = null;
            Exception resultException = null;
            Boolean hasResult = false;
            for (InvocationHandler handler : handlers) {
                try {
                    Object action = handler.getAction();
                    if (handler.getHasResult()) {
                        FunctionBase function = (FunctionBase) action;
                        result = function.invoke(invocationMessage.getArguments()).blockingGet();
                        hasResult = true;
                    } else {
                        ((ActionBase) action).invoke(invocationMessage.getArguments()).blockingAwait();
                    }
                } catch (Exception e) {
                    HubConnection.this.logger.error("Invoking client side method '{}' failed:", invocationMessage.getTarget(), e);
                    if (handler.getHasResult()) {
                        resultException = e;
                    }
                }
            }
            if (expectsResult) {
                if (resultException != null) {
                    HubConnection.this.sendHubMessageWithLock(new CompletionMessage(null, invocationMessage.getInvocationId(), null, resultException.getMessage()));
                    return;
                } else if (hasResult.booleanValue()) {
                    HubConnection.this.sendHubMessageWithLock(new CompletionMessage(null, invocationMessage.getInvocationId(), result, null));
                    return;
                } else {
                    HubConnection.this.logger.warn("Failed to find a value returning handler for '{}' method. Sending error to server.", invocationMessage.getTarget());
                    HubConnection.this.sendHubMessageWithLock(new CompletionMessage(null, invocationMessage.getInvocationId(), null, "Client did not provide a result."));
                    return;
                }
            }
            if (hasResult.booleanValue()) {
                HubConnection.this.logger.warn("Result given for '{}' method but server is not expecting a result.", invocationMessage.getTarget());
            }
        }

        @Override // com.microsoft.signalr.InvocationBinder
        public Type getReturnType(String invocationId) {
            InvocationRequest irq = getInvocation(invocationId);
            if (irq == null) {
                return null;
            }
            return irq.getReturnType();
        }

        @Override // com.microsoft.signalr.InvocationBinder
        public List<Type> getParameterTypes(String methodName) {
            List<InvocationHandler> handlers = this.connection.handlers.get(methodName);
            if (handlers == null) {
                HubConnection.this.logger.warn("Failed to find handler for '{}' method.", methodName);
                return HubConnection.emptyArray;
            }
            if (handlers.isEmpty()) {
                throw new RuntimeException(String.format("There are no callbacks registered for the method '%s'.", methodName));
            }
            return handlers.get(0).getTypes();
        }

        private void errorHandshake(Exception error) {
            this.lock.lock();
            try {
                if (!this.handshakeResponseSubject.hasComplete() && !this.handshakeResponseSubject.hasThrowable()) {
                    this.handshakeResponseSubject.onError(error);
                }
            } finally {
                this.lock.unlock();
            }
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HubConnection$ReconnectingConnectionState.class */
    private final class ReconnectingConnectionState {
        private final Logger logger;
        private ConnectionState state;
        private final Lock lock = new ReentrantLock();
        private HubConnectionState hubConnectionState = HubConnectionState.DISCONNECTED;

        public ReconnectingConnectionState(Logger logger) {
            this.logger = logger;
        }

        public void setConnectionState(ConnectionState state) {
            this.lock.lock();
            try {
                this.state = state;
            } finally {
                this.lock.unlock();
            }
        }

        public ConnectionState getConnectionStateUnsynchronized(Boolean allowNull) {
            if (!allowNull.booleanValue() && this.state == null) {
                throw new RuntimeException("Connection is not active.");
            }
            return this.state;
        }

        public ConnectionState getConnectionState() {
            this.lock.lock();
            try {
                if (this.state == null) {
                    throw new RuntimeException("Connection is not active.");
                }
                ConnectionState connectionState = this.state;
                this.lock.unlock();
                return connectionState;
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }

        public HubConnectionState getHubConnectionState() {
            return this.hubConnectionState;
        }

        public void changeState(HubConnectionState from, HubConnectionState to) {
            this.lock.lock();
            try {
                this.logger.debug("The HubConnection is attempting to transition from the {} state to the {} state.", from, to);
                if (this.hubConnectionState != from) {
                    this.logger.debug("The HubConnection failed to transition from the {} state to the {} state because it was actually in the {} state.", new Object[]{from, to, this.hubConnectionState});
                    throw new RuntimeException(String.format("The HubConnection failed to transition from the '%s' state to the '%s' state because it was actually in the '%s' state.", from, to, this.hubConnectionState));
                }
                this.hubConnectionState = to;
                this.lock.unlock();
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }

        public void changeState(HubConnectionState to) {
            this.lock.lock();
            try {
                this.logger.debug("The HubConnection is transitioning from the {} state to the {} state.", this.hubConnectionState, to);
                this.hubConnectionState = to;
            } finally {
                this.lock.unlock();
            }
        }

        public void lock() {
            this.lock.lock();
        }

        public void unlock() {
            this.lock.unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        try {
            stop().blockingAwait();
        } finally {
            if (this.httpClient != null && (this.httpClient instanceof DefaultHttpClient)) {
                this.httpClient.close();
            }
        }
    }
}
