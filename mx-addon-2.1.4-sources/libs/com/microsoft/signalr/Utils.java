package com.microsoft.signalr;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/Utils.class */
class Utils {
    Utils() {
    }

    public static String appendQueryString(String original, String queryStringValue) {
        if (original.contains("?")) {
            return original + "&" + queryStringValue;
        }
        return original + "?" + queryStringValue;
    }

    public static Class<?> typeToClass(Type type) {
        if (type == null) {
            return null;
        }
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(typeToClass(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof ParameterizedType) {
            return typeToClass(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type[] bounds = ((TypeVariable) type).getBounds();
            return bounds.length == 0 ? Object.class : typeToClass(bounds[0]);
        }
        if (type instanceof WildcardType) {
            Type[] bounds2 = ((WildcardType) type).getUpperBounds();
            return bounds2.length == 0 ? Object.class : typeToClass(bounds2[0]);
        }
        throw new UnsupportedOperationException("Cannot handle type class: " + type.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Class<?> cls, Object obj) {
        if (cls.isPrimitive()) {
            return obj;
        }
        return (T) cls.cast(obj);
    }

    public static <T> T cast(Type type, Object obj) {
        return (T) cast(typeToClass(type), obj);
    }
}
