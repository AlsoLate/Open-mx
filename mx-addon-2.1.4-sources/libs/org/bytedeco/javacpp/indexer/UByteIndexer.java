package org.bytedeco.javacpp.indexer;

import java.nio.ByteBuffer;
import org.bytedeco.javacpp.BytePointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/UByteIndexer.class */
public abstract class UByteIndexer extends Indexer {
    public static final int VALUE_BYTES = 1;

    public abstract int get(long j);

    public abstract UByteIndexer get(long j, int[] iArr, int i, int i2);

    public abstract int get(long j, long j2);

    public abstract UByteIndexer get(long j, long j2, int[] iArr, int i, int i2);

    public abstract int get(long j, long j2, long j3);

    public abstract int get(long... jArr);

    public abstract UByteIndexer get(long[] jArr, int[] iArr, int i, int i2);

    public abstract UByteIndexer put(long j, int i);

    public abstract UByteIndexer put(long j, int[] iArr, int i, int i2);

    public abstract UByteIndexer put(long j, long j2, int i);

    public abstract UByteIndexer put(long j, long j2, int[] iArr, int i, int i2);

    public abstract UByteIndexer put(long j, long j2, long j3, int i);

    public abstract UByteIndexer put(long[] jArr, int i);

    public abstract UByteIndexer put(long[] jArr, int[] iArr, int i, int i2);

    protected UByteIndexer(Index index) {
        super(index);
    }

    protected UByteIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static UByteIndexer create(byte[] array) {
        return new UByteArrayIndexer(array);
    }

    public static UByteIndexer create(ByteBuffer buffer) {
        return new UByteBufferIndexer(buffer);
    }

    public static UByteIndexer create(BytePointer pointer) {
        return new UByteRawIndexer(pointer);
    }

    public static UByteIndexer create(byte[] array, Index index) {
        return new UByteArrayIndexer(array, index);
    }

    public static UByteIndexer create(ByteBuffer buffer, Index index) {
        return new UByteBufferIndexer(buffer, index);
    }

    public static UByteIndexer create(BytePointer pointer, Index index) {
        return new UByteRawIndexer(pointer, index);
    }

    public static UByteIndexer create(byte[] array, long... sizes) {
        return new UByteArrayIndexer(array, sizes);
    }

    public static UByteIndexer create(ByteBuffer buffer, long... sizes) {
        return new UByteBufferIndexer(buffer, sizes);
    }

    public static UByteIndexer create(BytePointer pointer, long... sizes) {
        return new UByteRawIndexer(pointer, sizes);
    }

    public static UByteIndexer create(byte[] array, long[] sizes, long[] strides) {
        return new UByteArrayIndexer(array, sizes, strides);
    }

    public static UByteIndexer create(ByteBuffer buffer, long[] sizes, long[] strides) {
        return new UByteBufferIndexer(buffer, sizes, strides);
    }

    public static UByteIndexer create(BytePointer pointer, long[] sizes, long[] strides) {
        return new UByteRawIndexer(pointer, sizes, strides);
    }

    public static UByteIndexer create(BytePointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static UByteIndexer create(final BytePointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new UByteRawIndexer(pointer, index) : new UByteBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        byte[] array = new byte[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new UByteArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.UByteIndexer.1
            @Override // org.bytedeco.javacpp.indexer.UByteArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public UByteIndexer get(long i, int[] b) {
        return get(i, b, 0, b.length);
    }

    public UByteIndexer get(long i, long j, int[] b) {
        return get(i, j, b, 0, b.length);
    }

    public UByteIndexer get(long[] indices, int[] b) {
        return get(indices, b, 0, b.length);
    }

    public UByteIndexer put(long i, int... b) {
        return put(i, b, 0, b.length);
    }

    public UByteIndexer put(long i, long j, int... b) {
        return put(i, j, b, 0, b.length);
    }

    public UByteIndexer put(long[] indices, int... b) {
        return put(indices, b, 0, b.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public UByteIndexer putDouble(long[] indices, double b) {
        return put(indices, (int) b);
    }
}
