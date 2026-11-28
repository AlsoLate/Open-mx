package org.bytedeco.javacpp.indexer;

import java.nio.DoubleBuffer;
import org.bytedeco.javacpp.DoublePointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/DoubleIndexer.class */
public abstract class DoubleIndexer extends Indexer {
    public static final int VALUE_BYTES = 8;

    public abstract double get(long j);

    public abstract DoubleIndexer get(long j, double[] dArr, int i, int i2);

    public abstract double get(long j, long j2);

    public abstract DoubleIndexer get(long j, long j2, double[] dArr, int i, int i2);

    public abstract double get(long j, long j2, long j3);

    public abstract double get(long... jArr);

    public abstract DoubleIndexer get(long[] jArr, double[] dArr, int i, int i2);

    public abstract DoubleIndexer put(long j, double d);

    public abstract DoubleIndexer put(long j, double[] dArr, int i, int i2);

    public abstract DoubleIndexer put(long j, long j2, double d);

    public abstract DoubleIndexer put(long j, long j2, double[] dArr, int i, int i2);

    public abstract DoubleIndexer put(long j, long j2, long j3, double d);

    public abstract DoubleIndexer put(long[] jArr, double d);

    public abstract DoubleIndexer put(long[] jArr, double[] dArr, int i, int i2);

    protected DoubleIndexer(Index index) {
        super(index);
    }

    protected DoubleIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static DoubleIndexer create(double[] array) {
        return new DoubleArrayIndexer(array);
    }

    public static DoubleIndexer create(DoubleBuffer buffer) {
        return new DoubleBufferIndexer(buffer);
    }

    public static DoubleIndexer create(DoublePointer pointer) {
        return new DoubleRawIndexer(pointer);
    }

    public static DoubleIndexer create(double[] array, Index index) {
        return new DoubleArrayIndexer(array, index);
    }

    public static DoubleIndexer create(DoubleBuffer buffer, Index index) {
        return new DoubleBufferIndexer(buffer, index);
    }

    public static DoubleIndexer create(DoublePointer pointer, Index index) {
        return new DoubleRawIndexer(pointer, index);
    }

    public static DoubleIndexer create(double[] array, long... sizes) {
        return new DoubleArrayIndexer(array, sizes);
    }

    public static DoubleIndexer create(DoubleBuffer buffer, long... sizes) {
        return new DoubleBufferIndexer(buffer, sizes);
    }

    public static DoubleIndexer create(DoublePointer pointer, long... sizes) {
        return new DoubleRawIndexer(pointer, sizes);
    }

    public static DoubleIndexer create(double[] array, long[] sizes, long[] strides) {
        return new DoubleArrayIndexer(array, sizes, strides);
    }

    public static DoubleIndexer create(DoubleBuffer buffer, long[] sizes, long[] strides) {
        return new DoubleBufferIndexer(buffer, sizes, strides);
    }

    public static DoubleIndexer create(DoublePointer pointer, long[] sizes, long[] strides) {
        return new DoubleRawIndexer(pointer, sizes, strides);
    }

    public static DoubleIndexer create(DoublePointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static DoubleIndexer create(final DoublePointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new DoubleRawIndexer(pointer, index) : new DoubleBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        double[] array = new double[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new DoubleArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.DoubleIndexer.1
            @Override // org.bytedeco.javacpp.indexer.DoubleArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public DoubleIndexer get(long i, double[] d) {
        return get(i, d, 0, d.length);
    }

    public DoubleIndexer get(long i, long j, double[] d) {
        return get(i, j, d, 0, d.length);
    }

    public DoubleIndexer get(long[] indices, double[] d) {
        return get(indices, d, 0, d.length);
    }

    public DoubleIndexer put(long i, double... d) {
        return put(i, d, 0, d.length);
    }

    public DoubleIndexer put(long i, long j, double... d) {
        return put(i, j, d, 0, d.length);
    }

    public DoubleIndexer put(long[] indices, double... d) {
        return put(indices, d, 0, d.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public DoubleIndexer putDouble(long[] indices, double d) {
        return put(indices, d);
    }
}
