package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/ReverseUnsafeRaw.class */
class ReverseUnsafeRaw extends UnsafeRaw {
    ReverseUnsafeRaw() {
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    short getShort(long address) {
        return Short.reverseBytes(super.getShort(address));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putShort(long address, short s) {
        super.putShort(address, Short.reverseBytes(s));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    int getInt(long address) {
        return Integer.reverseBytes(super.getInt(address));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putInt(long address, int i) {
        super.putInt(address, Integer.reverseBytes(i));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    long getLong(long address) {
        return Long.reverseBytes(super.getLong(address));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putLong(long address, long l) {
        super.putLong(address, Long.reverseBytes(l));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    float getFloat(long address) {
        return Float.intBitsToFloat(Integer.reverseBytes(super.getInt(address)));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putFloat(long address, float f) {
        super.putFloat(address, Integer.reverseBytes(Float.floatToRawIntBits(f)));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    double getDouble(long address) {
        return Double.longBitsToDouble(Long.reverseBytes(super.getLong(address)));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putDouble(long address, double d) {
        super.putDouble(address, Long.reverseBytes(Double.doubleToRawLongBits(d)));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    char getChar(long address) {
        return Character.reverseBytes(super.getChar(address));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putChar(long address, char c) {
        super.putChar(address, Character.reverseBytes(c));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    short getShort(byte[] array, long offset) {
        return Short.reverseBytes(super.getShort(array, offset));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putShort(byte[] array, long offset, short s) {
        super.putShort(array, offset, Short.reverseBytes(s));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    int getInt(byte[] array, long offset) {
        return Integer.reverseBytes(super.getInt(array, offset));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putInt(byte[] array, long offset, int i) {
        super.putInt(array, offset, Integer.reverseBytes(i));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    long getLong(byte[] array, long offset) {
        return Long.reverseBytes(super.getLong(array, offset));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putLong(byte[] array, long offset, long l) {
        super.putLong(array, offset, Long.reverseBytes(l));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    float getFloat(byte[] array, long offset) {
        return Float.intBitsToFloat(Integer.reverseBytes(super.getInt(array, offset)));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putFloat(byte[] array, long offset, float f) {
        super.putFloat(array, offset, Integer.reverseBytes(Float.floatToRawIntBits(f)));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    double getDouble(byte[] array, long offset) {
        return Double.longBitsToDouble(Long.reverseBytes(super.getLong(array, offset)));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putDouble(byte[] array, long offset, double d) {
        super.putDouble(array, offset, Long.reverseBytes(Double.doubleToRawLongBits(d)));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    char getChar(byte[] array, long offset) {
        return Character.reverseBytes(super.getChar(array, offset));
    }

    @Override // org.bytedeco.javacpp.indexer.UnsafeRaw, org.bytedeco.javacpp.indexer.Raw
    void putChar(byte[] array, long offset, char c) {
        super.putChar(array, offset, Character.reverseBytes(c));
    }
}
