package com.microsoft.signalr;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/InvocationHandler.class */
class InvocationHandler {
    private final List<Type> types;
    private final Object action;

    InvocationHandler(Object action, Type... types) {
        this.action = action;
        this.types = Arrays.asList(types);
    }

    public List<Type> getTypes() {
        return this.types;
    }

    public Object getAction() {
        return this.action;
    }

    public boolean getHasResult() {
        return this.action instanceof FunctionBase;
    }
}
