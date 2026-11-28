package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/Raw.class */
abstract class Raw {
    static final Raw INSTANCE;

    abstract byte getByte(long j);

    abstract void putByte(long j, byte b);

    abstract short getShort(long j);

    abstract void putShort(long j, short s);

    abstract int getInt(long j);

    abstract void putInt(long j, int i);

    abstract long getLong(long j);

    abstract void putLong(long j, long j2);

    abstract float getFloat(long j);

    abstract void putFloat(long j, float f);

    abstract double getDouble(long j);

    abstract void putDouble(long j, double d);

    abstract char getChar(long j);

    abstract void putChar(long j, char c);

    abstract boolean getBoolean(long j);

    abstract void putBoolean(long j, boolean z);

    abstract byte getByte(byte[] bArr, long j);

    abstract void putByte(byte[] bArr, long j, byte b);

    abstract short getShort(byte[] bArr, long j);

    abstract void putShort(byte[] bArr, long j, short s);

    abstract int getInt(byte[] bArr, long j);

    abstract void putInt(byte[] bArr, long j, int i);

    abstract long getLong(byte[] bArr, long j);

    abstract void putLong(byte[] bArr, long j, long j2);

    abstract float getFloat(byte[] bArr, long j);

    abstract void putFloat(byte[] bArr, long j, float f);

    abstract double getDouble(byte[] bArr, long j);

    abstract void putDouble(byte[] bArr, long j, double d);

    abstract char getChar(byte[] bArr, long j);

    abstract void putChar(byte[] bArr, long j, char c);

    abstract boolean getBoolean(byte[] bArr, long j);

    abstract void putBoolean(byte[] bArr, long j, boolean z);

    Raw() {
    }

    static {
        if (UnsafeRaw.isAvailable()) {
            INSTANCE = new UnsafeRaw();
        } else {
            INSTANCE = null;
        }
    }

    static Raw getInstance() {
        return INSTANCE;
    }
}
