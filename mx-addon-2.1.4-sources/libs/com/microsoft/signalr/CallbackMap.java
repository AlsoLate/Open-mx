package com.microsoft.signalr;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/CallbackMap.class */
class CallbackMap {
    private final Map<String, List<InvocationHandler>> handlers = new HashMap();
    private final ReentrantLock lock = new ReentrantLock();

    CallbackMap() {
    }

    public InvocationHandler put(String target, Object action, Type... types) {
        try {
            this.lock.lock();
            InvocationHandler handler = new InvocationHandler(action, types);
            if (!this.handlers.containsKey(target)) {
                this.handlers.put(target, new ArrayList());
            }
            List<InvocationHandler> methodHandlers = this.handlers.get(target);
            if (handler.getHasResult()) {
                for (InvocationHandler existingHandler : methodHandlers) {
                    if (existingHandler.getHasResult()) {
                        throw new RuntimeException(String.format("'%s' already has a value returning handler. Multiple return values are not supported.", target));
                    }
                }
            }
            List<InvocationHandler> methodHandlers2 = new ArrayList<>(methodHandlers);
            methodHandlers2.add(handler);
            this.handlers.remove(target);
            this.handlers.put(target, methodHandlers2);
            this.lock.unlock();
            return handler;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public List<InvocationHandler> get(String key) {
        try {
            this.lock.lock();
            return this.handlers.get(key);
        } finally {
            this.lock.unlock();
        }
    }

    public void remove(String key) {
        try {
            this.lock.lock();
            this.handlers.remove(key);
        } finally {
            this.lock.unlock();
        }
    }

    public void remove(String key, InvocationHandler handler) {
        try {
            this.lock.lock();
            List<InvocationHandler> handlers = this.handlers.get(key);
            if (handlers != null) {
                List<InvocationHandler> handlers2 = new ArrayList<>(handlers);
                handlers2.remove(handler);
                this.handlers.remove(key);
                this.handlers.put(key, handlers2);
            }
        } finally {
            this.lock.unlock();
        }
    }
}
