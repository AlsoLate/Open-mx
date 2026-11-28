package org.bytedeco.javacpp.indexer;

import java.nio.IntBuffer;
import org.bytedeco.javacpp.IntPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/IntIndexer.class */
public abstract class IntIndexer extends Indexer {
    public static final int VALUE_BYTES = 4;

    public abstract int get(long j);

    public abstract IntIndexer get(long j, int[] iArr, int i, int i2);

    public abstract int get(long j, long j2);

    public abstract IntIndexer get(long j, long j2, int[] iArr, int i, int i2);

    public abstract int get(long j, long j2, long j3);

    public abstract int get(long... jArr);

    public abstract IntIndexer get(long[] jArr, int[] iArr, int i, int i2);

    public abstract IntIndexer put(long j, int i);

    public abstract IntIndexer put(long j, int[] iArr, int i, int i2);

    public abstract IntIndexer put(long j, long j2, int i);

    public abstract IntIndexer put(long j, long j2, int[] iArr, int i, int i2);

    public abstract IntIndexer put(long j, long j2, long j3, int i);

    public abstract IntIndexer put(long[] jArr, int i);

    public abstract IntIndexer put(long[] jArr, int[] iArr, int i, int i2);

    protected IntIndexer(Index index) {
        super(index);
    }

    protected IntIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static IntIndexer create(int[] array) {
        return new IntArrayIndexer(array);
    }

    public static IntIndexer create(IntBuffer buffer) {
        return new IntBufferIndexer(buffer);
    }

    public static IntIndexer create(IntPointer pointer) {
        return new IntRawIndexer(pointer);
    }

    public static IntIndexer create(int[] array, Index index) {
        return new IntArrayIndexer(array, index);
    }

    public static IntIndexer create(IntBuffer buffer, Index index) {
        return new IntBufferIndexer(buffer, index);
    }

    public static IntIndexer create(IntPointer pointer, Index index) {
        return new IntRawIndexer(pointer, index);
    }

    public static IntIndexer create(int[] array, long... sizes) {
        return new IntArrayIndexer(array, sizes);
    }

    public static IntIndexer create(IntBuffer buffer, long... sizes) {
        return new IntBufferIndexer(buffer, sizes);
    }

    public static IntIndexer create(IntPointer pointer, long... sizes) {
        return new IntRawIndexer(pointer, sizes);
    }

    public static IntIndexer create(int[] array, long[] sizes, long[] strides) {
        return new IntArrayIndexer(array, sizes, strides);
    }

    public static IntIndexer create(IntBuffer buffer, long[] sizes, long[] strides) {
        return new IntBufferIndexer(buffer, sizes, strides);
    }

    public static IntIndexer create(IntPointer pointer, long[] sizes, long[] strides) {
        return new IntRawIndexer(pointer, sizes, strides);
    }

    public static IntIndexer create(IntPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static IntIndexer create(final IntPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new IntRawIndexer(pointer, index) : new IntBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        int[] array = new int[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new IntArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.IntIndexer.1
            @Override // org.bytedeco.javacpp.indexer.IntArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public IntIndexer get(long i, int[] n) {
        return get(i, n, 0, n.length);
    }

    public IntIndexer get(long i, long j, int[] n) {
        return get(i, j, n, 0, n.length);
    }

    public IntIndexer get(long[] indices, int[] n) {
        return get(indices, n, 0, n.length);
    }

    public IntIndexer put(long i, int... n) {
        return put(i, n, 0, n.length);
    }

    public IntIndexer put(long i, long j, int... n) {
        return put(i, j, n, 0, n.length);
    }

    public IntIndexer put(long[] indices, int... n) {
        return put(indices, n, 0, n.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public IntIndexer putDouble(long[] indices, double n) {
        return put(indices, (int) n);
    }
}
