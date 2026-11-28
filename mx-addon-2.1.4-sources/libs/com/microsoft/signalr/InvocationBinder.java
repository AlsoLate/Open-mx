package com.microsoft.signalr;

import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/InvocationBinder.class */
public interface InvocationBinder {
    Type getReturnType(String str);

    List<Type> getParameterTypes(String str);
}
