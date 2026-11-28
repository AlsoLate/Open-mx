package org.bytedeco.javacpp.indexer;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/UnsafeRaw.class */
class UnsafeRaw extends Raw {
    protected static final Unsafe UNSAFE;
    protected static final long arrayOffset;

    UnsafeRaw() {
    }

    static {
        Unsafe o;
        long offset;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field f = cls.getDeclaredField("theUnsafe");
            cls.getDeclaredMethod("getByte", Long.TYPE);
            cls.getDeclaredMethod("getShort", Long.TYPE);
            cls.getDeclaredMethod("getInt", Long.TYPE);
            cls.getDeclaredMethod("getLong", Long.TYPE);
            cls.getDeclaredMethod("getFloat", Long.TYPE);
            cls.getDeclaredMethod("getDouble", Long.TYPE);
            cls.getDeclaredMethod("getChar", Long.TYPE);
            cls.getDeclaredMethod("arrayBaseOffset", Class.class);
            f.setAccessible(true);
            o = (Unsafe) f.get(null);
            offset = o.arrayBaseOffset(byte[].class);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException e) {
            o = null;
            offset = 0;
        }
        UNSAFE = o;
        arrayOffset = offset;
    }

    static boolean isAvailable() {
        return UNSAFE != null;
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    byte getByte(long address) {
        return UNSAFE.getByte(address);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putByte(long address, byte b) {
        UNSAFE.putByte(address, b);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    short getShort(long address) {
        return UNSAFE.getShort(address);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putShort(long address, short s) {
        UNSAFE.putShort(address, s);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    int getInt(long address) {
        return UNSAFE.getInt(address);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putInt(long address, int i) {
        UNSAFE.putInt(address, i);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    long getLong(long address) {
        return UNSAFE.getLong(address);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putLong(long address, long l) {
        UNSAFE.putLong(address, l);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    float getFloat(long address) {
        return UNSAFE.getFloat(address);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putFloat(long address, float f) {
        UNSAFE.putFloat(address, f);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    double getDouble(long address) {
        return UNSAFE.getDouble(address);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putDouble(long address, double d) {
        UNSAFE.putDouble(address, d);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    char getChar(long address) {
        return UNSAFE.getChar(address);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putChar(long address, char c) {
        UNSAFE.putChar(address, c);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    boolean getBoolean(long address) {
        return UNSAFE.getByte(address) != 0;
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putBoolean(long address, boolean b) {
        UNSAFE.putByte(address, b ? (byte) 1 : (byte) 0);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    byte getByte(byte[] array, long offset) {
        return UNSAFE.getByte(array, arrayOffset + offset);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putByte(byte[] array, long offset, byte b) {
        UNSAFE.putByte(array, arrayOffset + offset, b);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    short getShort(byte[] array, long offset) {
        return UNSAFE.getShort(array, arrayOffset + offset);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putShort(byte[] array, long offset, short s) {
        UNSAFE.putShort(array, arrayOffset + offset, s);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    int getInt(byte[] array, long offset) {
        return UNSAFE.getInt(array, arrayOffset + offset);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putInt(byte[] array, long offset, int i) {
        UNSAFE.putInt(array, arrayOffset + offset, i);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    long getLong(byte[] array, long offset) {
        return UNSAFE.getLong(array, arrayOffset + offset);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putLong(byte[] array, long offset, long l) {
        UNSAFE.putLong(array, arrayOffset + offset, l);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    float getFloat(byte[] array, long offset) {
        return UNSAFE.getFloat(array, arrayOffset + offset);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putFloat(byte[] array, long offset, float f) {
        UNSAFE.putFloat(array, arrayOffset + offset, f);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    double getDouble(byte[] array, long offset) {
        return UNSAFE.getDouble(array, arrayOffset + offset);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putDouble(byte[] array, long offset, double d) {
        UNSAFE.putDouble(array, arrayOffset + offset, d);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    char getChar(byte[] array, long offset) {
        return UNSAFE.getChar(array, arrayOffset + offset);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putChar(byte[] array, long offset, char c) {
        UNSAFE.putChar(array, arrayOffset + offset, c);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    boolean getBoolean(byte[] array, long offset) {
        return UNSAFE.getBoolean(array, arrayOffset + offset);
    }

    @Override // org.bytedeco.javacpp.indexer.Raw
    void putBoolean(byte[] array, long offset, boolean b) {
        UNSAFE.putBoolean(array, arrayOffset + offset, b);
    }
}
