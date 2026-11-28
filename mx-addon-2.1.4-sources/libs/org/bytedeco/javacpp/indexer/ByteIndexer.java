package org.bytedeco.javacpp.indexer;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import org.bytedeco.javacpp.BytePointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/ByteIndexer.class */
public abstract class ByteIndexer extends Indexer {
    public static final int VALUE_BYTES = 1;

    public abstract byte get(long j);

    public abstract ByteIndexer get(long j, byte[] bArr, int i, int i2);

    public abstract byte get(long j, long j2);

    public abstract ByteIndexer get(long j, long j2, byte[] bArr, int i, int i2);

    public abstract byte get(long j, long j2, long j3);

    public abstract byte get(long... jArr);

    public abstract ByteIndexer get(long[] jArr, byte[] bArr, int i, int i2);

    public abstract ByteIndexer put(long j, byte b);

    public abstract ByteIndexer put(long j, byte[] bArr, int i, int i2);

    public abstract ByteIndexer put(long j, long j2, byte b);

    public abstract ByteIndexer put(long j, long j2, byte[] bArr, int i, int i2);

    public abstract ByteIndexer put(long j, long j2, long j3, byte b);

    public abstract ByteIndexer put(long[] jArr, byte b);

    public abstract ByteIndexer put(long[] jArr, byte[] bArr, int i, int i2);

    public abstract byte getByte(long j);

    public abstract ByteIndexer putByte(long j, byte b);

    public abstract short getShort(long j);

    public abstract ByteIndexer putShort(long j, short s);

    public abstract int getInt(long j);

    public abstract ByteIndexer putInt(long j, int i);

    public abstract long getLong(long j);

    public abstract ByteIndexer putLong(long j, long j2);

    public abstract float getFloat(long j);

    public abstract ByteIndexer putFloat(long j, float f);

    public abstract double getDouble(long j);

    public abstract ByteIndexer putDouble(long j, double d);

    public abstract char getChar(long j);

    public abstract ByteIndexer putChar(long j, char c);

    protected ByteIndexer(Index index) {
        super(index);
    }

    protected ByteIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static ByteIndexer create(byte[] array) {
        return new ByteArrayIndexer(array);
    }

    public static ByteIndexer create(ByteBuffer buffer) {
        return new ByteBufferIndexer(buffer);
    }

    public static ByteIndexer create(BytePointer pointer) {
        return new ByteRawIndexer(pointer);
    }

    public static ByteIndexer create(byte[] array, Index index) {
        return new ByteArrayIndexer(array, index);
    }

    public static ByteIndexer create(ByteBuffer buffer, Index index) {
        return new ByteBufferIndexer(buffer, index);
    }

    public static ByteIndexer create(BytePointer pointer, Index index) {
        return new ByteRawIndexer(pointer, index);
    }

    public static ByteIndexer create(byte[] array, long... sizes) {
        return new ByteArrayIndexer(array, sizes);
    }

    public static ByteIndexer create(ByteBuffer buffer, long... sizes) {
        return new ByteBufferIndexer(buffer, sizes);
    }

    public static ByteIndexer create(BytePointer pointer, long... sizes) {
        return new ByteRawIndexer(pointer, sizes);
    }

    public static ByteIndexer create(byte[] array, long[] sizes, long[] strides) {
        return new ByteArrayIndexer(array, sizes, strides);
    }

    public static ByteIndexer create(ByteBuffer buffer, long[] sizes, long[] strides) {
        return new ByteBufferIndexer(buffer, sizes, strides);
    }

    public static ByteIndexer create(BytePointer pointer, long[] sizes, long[] strides) {
        return new ByteRawIndexer(pointer, sizes, strides);
    }

    public static ByteIndexer create(BytePointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static ByteIndexer create(final BytePointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new ByteRawIndexer(pointer, index) : new ByteBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        byte[] array = new byte[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new ByteArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.ByteIndexer.1
            @Override // org.bytedeco.javacpp.indexer.ByteArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public ByteIndexer get(long i, byte[] b) {
        return get(i, b, 0, b.length);
    }

    public ByteIndexer get(long i, long j, byte[] b) {
        return get(i, j, b, 0, b.length);
    }

    public ByteIndexer get(long[] indices, byte[] b) {
        return get(indices, b, 0, b.length);
    }

    public ByteIndexer put(long i, byte... b) {
        return put(i, b, 0, b.length);
    }

    public ByteIndexer put(long i, long j, byte... b) {
        return put(i, j, b, 0, b.length);
    }

    public ByteIndexer put(long[] indices, byte... b) {
        return put(indices, b, 0, b.length);
    }

    public int getUByte(long i) {
        return getByte(i) & 255;
    }

    public ByteIndexer putUByte(long i, int b) {
        return putByte(i, (byte) b);
    }

    public int getUShort(long i) {
        return getShort(i) & 65535;
    }

    public ByteIndexer putUShort(long i, int s) {
        return putShort(i, (short) s);
    }

    public long getUInt(long i) {
        return ((long) getInt(i)) & 4294967295L;
    }

    public ByteIndexer putUInt(long i, long n) {
        return putInt(i, (int) n);
    }

    public BigInteger getULong(long i) {
        return ULongIndexer.toBigInteger(getLong(i));
    }

    public ByteIndexer putULong(long i, BigInteger l) {
        return putLong(i, ULongIndexer.fromBigInteger(l));
    }

    public float getHalf(long i) {
        return HalfIndexer.toFloat(getShort(i));
    }

    public ByteIndexer putHalf(long i, float h) {
        return putShort(i, (short) HalfIndexer.fromFloat(h));
    }

    public float getBfloat16(long i) {
        return Bfloat16Indexer.toFloat(getShort(i));
    }

    public ByteIndexer putBfloat16(long i, float h) {
        return putShort(i, (short) Bfloat16Indexer.fromFloat(h));
    }

    public boolean getBoolean(long i) {
        return get(i) != 0;
    }

    public ByteIndexer putBoolean(long i, boolean b) {
        return put(i, b ? (byte) 1 : (byte) 0);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ByteIndexer putDouble(long[] indices, double b) {
        return put(indices, (byte) b);
    }
}
