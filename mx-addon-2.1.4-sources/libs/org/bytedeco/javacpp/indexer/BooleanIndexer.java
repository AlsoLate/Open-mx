package org.bytedeco.javacpp.indexer;

import java.nio.ByteBuffer;
import org.bytedeco.javacpp.BooleanPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/BooleanIndexer.class */
public abstract class BooleanIndexer extends Indexer {
    public static final int VALUE_BYTES = 1;

    public abstract boolean get(long j);

    public abstract BooleanIndexer get(long j, boolean[] zArr, int i, int i2);

    public abstract boolean get(long j, long j2);

    public abstract BooleanIndexer get(long j, long j2, boolean[] zArr, int i, int i2);

    public abstract boolean get(long j, long j2, long j3);

    public abstract boolean get(long... jArr);

    public abstract BooleanIndexer get(long[] jArr, boolean[] zArr, int i, int i2);

    public abstract BooleanIndexer put(long j, boolean z);

    public abstract BooleanIndexer put(long j, boolean[] zArr, int i, int i2);

    public abstract BooleanIndexer put(long j, long j2, boolean z);

    public abstract BooleanIndexer put(long j, long j2, boolean[] zArr, int i, int i2);

    public abstract BooleanIndexer put(long j, long j2, long j3, boolean z);

    public abstract BooleanIndexer put(long[] jArr, boolean z);

    public abstract BooleanIndexer put(long[] jArr, boolean[] zArr, int i, int i2);

    protected BooleanIndexer(Index index) {
        super(index);
    }

    protected BooleanIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static BooleanIndexer create(boolean[] array) {
        return new BooleanArrayIndexer(array);
    }

    public static BooleanIndexer create(ByteBuffer buffer) {
        return new BooleanBufferIndexer(buffer);
    }

    public static BooleanIndexer create(BooleanPointer pointer) {
        return new BooleanRawIndexer(pointer);
    }

    public static BooleanIndexer create(boolean[] array, Index index) {
        return new BooleanArrayIndexer(array, index);
    }

    public static BooleanIndexer create(ByteBuffer buffer, Index index) {
        return new BooleanBufferIndexer(buffer, index);
    }

    public static BooleanIndexer create(BooleanPointer pointer, Index index) {
        return new BooleanRawIndexer(pointer, index);
    }

    public static BooleanIndexer create(boolean[] array, long... sizes) {
        return new BooleanArrayIndexer(array, sizes);
    }

    public static BooleanIndexer create(ByteBuffer buffer, long... sizes) {
        return new BooleanBufferIndexer(buffer, sizes);
    }

    public static BooleanIndexer create(BooleanPointer pointer, long... sizes) {
        return new BooleanRawIndexer(pointer, sizes);
    }

    public static BooleanIndexer create(boolean[] array, long[] sizes, long[] strides) {
        return new BooleanArrayIndexer(array, sizes, strides);
    }

    public static BooleanIndexer create(ByteBuffer buffer, long[] sizes, long[] strides) {
        return new BooleanBufferIndexer(buffer, sizes, strides);
    }

    public static BooleanIndexer create(BooleanPointer pointer, long[] sizes, long[] strides) {
        return new BooleanRawIndexer(pointer, sizes, strides);
    }

    public static BooleanIndexer create(BooleanPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static BooleanIndexer create(final BooleanPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new BooleanRawIndexer(pointer, index) : new BooleanBufferIndexer(pointer.asByteBuffer(), index);
        }
        final long position = pointer.position();
        boolean[] array = new boolean[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new BooleanArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.BooleanIndexer.1
            @Override // org.bytedeco.javacpp.indexer.BooleanArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public BooleanIndexer get(long i, boolean[] b) {
        return get(i, b, 0, b.length);
    }

    public BooleanIndexer get(long i, long j, boolean[] b) {
        return get(i, j, b, 0, b.length);
    }

    public BooleanIndexer get(long[] indices, boolean[] b) {
        return get(indices, b, 0, b.length);
    }

    public BooleanIndexer put(long i, boolean... b) {
        return put(i, b, 0, b.length);
    }

    public BooleanIndexer put(long i, long j, boolean... b) {
        return put(i, j, b, 0, b.length);
    }

    public BooleanIndexer put(long[] indices, boolean... b) {
        return put(indices, b, 0, b.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices) ? 1.0d : 0.0d;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public BooleanIndexer putDouble(long[] indices, double b) {
        return put(indices, b != 0.0d);
    }
}
