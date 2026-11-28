package org.bytedeco.javacpp.indexer;

import java.nio.IntBuffer;
import org.bytedeco.javacpp.IntPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/UIntIndexer.class */
public abstract class UIntIndexer extends Indexer {
    public static final int VALUE_BYTES = 4;

    public abstract long get(long j);

    public abstract UIntIndexer get(long j, long[] jArr, int i, int i2);

    public abstract long get(long j, long j2);

    public abstract UIntIndexer get(long j, long j2, long[] jArr, int i, int i2);

    public abstract long get(long j, long j2, long j3);

    public abstract long get(long... jArr);

    public abstract UIntIndexer get(long[] jArr, long[] jArr2, int i, int i2);

    public abstract UIntIndexer put(long j, long j2);

    public abstract UIntIndexer put(long j, long[] jArr, int i, int i2);

    public abstract UIntIndexer put(long j, long j2, long j3);

    public abstract UIntIndexer put(long j, long j2, long[] jArr, int i, int i2);

    public abstract UIntIndexer put(long j, long j2, long j3, long j4);

    public abstract UIntIndexer put(long[] jArr, long j);

    public abstract UIntIndexer put(long[] jArr, long[] jArr2, int i, int i2);

    protected UIntIndexer(Index index) {
        super(index);
    }

    protected UIntIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static UIntIndexer create(int[] array) {
        return new UIntArrayIndexer(array);
    }

    public static UIntIndexer create(IntBuffer buffer) {
        return new UIntBufferIndexer(buffer);
    }

    public static UIntIndexer create(IntPointer pointer) {
        return new UIntRawIndexer(pointer);
    }

    public static UIntIndexer create(int[] array, Index index) {
        return new UIntArrayIndexer(array, index);
    }

    public static UIntIndexer create(IntBuffer buffer, Index index) {
        return new UIntBufferIndexer(buffer, index);
    }

    public static UIntIndexer create(IntPointer pointer, Index index) {
        return new UIntRawIndexer(pointer, index);
    }

    public static UIntIndexer create(int[] array, long... sizes) {
        return new UIntArrayIndexer(array, sizes);
    }

    public static UIntIndexer create(IntBuffer buffer, long... sizes) {
        return new UIntBufferIndexer(buffer, sizes);
    }

    public static UIntIndexer create(IntPointer pointer, long... sizes) {
        return new UIntRawIndexer(pointer, sizes);
    }

    public static UIntIndexer create(int[] array, long[] sizes, long[] strides) {
        return new UIntArrayIndexer(array, sizes, strides);
    }

    public static UIntIndexer create(IntBuffer buffer, long[] sizes, long[] strides) {
        return new UIntBufferIndexer(buffer, sizes, strides);
    }

    public static UIntIndexer create(IntPointer pointer, long[] sizes, long[] strides) {
        return new UIntRawIndexer(pointer, sizes, strides);
    }

    public static UIntIndexer create(IntPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static UIntIndexer create(final IntPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new UIntRawIndexer(pointer, index) : new UIntBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        int[] array = new int[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new UIntArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.UIntIndexer.1
            @Override // org.bytedeco.javacpp.indexer.UIntArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public UIntIndexer get(long i, long[] n) {
        return get(i, n, 0, n.length);
    }

    public UIntIndexer get(long i, long j, long[] n) {
        return get(i, j, n, 0, n.length);
    }

    public UIntIndexer get(long[] indices, long[] n) {
        return get(indices, n, 0, n.length);
    }

    public UIntIndexer put(long i, long... n) {
        return put(i, n, 0, n.length);
    }

    public UIntIndexer put(long i, long j, long... n) {
        return put(i, j, n, 0, n.length);
    }

    public UIntIndexer put(long[] indices, long... n) {
        return put(indices, n, 0, n.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public UIntIndexer putDouble(long[] indices, double n) {
        return put(indices, (int) n);
    }
}
