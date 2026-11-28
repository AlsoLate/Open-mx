package org.bytedeco.javacpp.indexer;

import java.nio.LongBuffer;
import org.bytedeco.javacpp.LongPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/LongIndexer.class */
public abstract class LongIndexer extends Indexer {
    public static final int VALUE_BYTES = 8;

    public abstract long get(long j);

    public abstract LongIndexer get(long j, long[] jArr, int i, int i2);

    public abstract long get(long j, long j2);

    public abstract LongIndexer get(long j, long j2, long[] jArr, int i, int i2);

    public abstract long get(long j, long j2, long j3);

    public abstract long get(long... jArr);

    public abstract LongIndexer get(long[] jArr, long[] jArr2, int i, int i2);

    public abstract LongIndexer put(long j, long j2);

    public abstract LongIndexer put(long j, long[] jArr, int i, int i2);

    public abstract LongIndexer put(long j, long j2, long j3);

    public abstract LongIndexer put(long j, long j2, long[] jArr, int i, int i2);

    public abstract LongIndexer put(long j, long j2, long j3, long j4);

    public abstract LongIndexer put(long[] jArr, long j);

    public abstract LongIndexer put(long[] jArr, long[] jArr2, int i, int i2);

    protected LongIndexer(Index index) {
        super(index);
    }

    protected LongIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static LongIndexer create(long[] array) {
        return new LongArrayIndexer(array);
    }

    public static LongIndexer create(LongBuffer buffer) {
        return new LongBufferIndexer(buffer);
    }

    public static LongIndexer create(LongPointer pointer) {
        return new LongRawIndexer(pointer);
    }

    public static LongIndexer create(long[] array, Index index) {
        return new LongArrayIndexer(array, index);
    }

    public static LongIndexer create(LongBuffer buffer, Index index) {
        return new LongBufferIndexer(buffer, index);
    }

    public static LongIndexer create(LongPointer pointer, Index index) {
        return new LongRawIndexer(pointer, index);
    }

    public static LongIndexer create(long[] array, long... sizes) {
        return new LongArrayIndexer(array, sizes);
    }

    public static LongIndexer create(LongBuffer buffer, long... sizes) {
        return new LongBufferIndexer(buffer, sizes);
    }

    public static LongIndexer create(LongPointer pointer, long... sizes) {
        return new LongRawIndexer(pointer, sizes);
    }

    public static LongIndexer create(long[] array, long[] sizes, long[] strides) {
        return new LongArrayIndexer(array, sizes, strides);
    }

    public static LongIndexer create(LongBuffer buffer, long[] sizes, long[] strides) {
        return new LongBufferIndexer(buffer, sizes, strides);
    }

    public static LongIndexer create(LongPointer pointer, long[] sizes, long[] strides) {
        return new LongRawIndexer(pointer, sizes, strides);
    }

    public static LongIndexer create(LongPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static LongIndexer create(final LongPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new LongRawIndexer(pointer, index) : new LongBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        long[] array = new long[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new LongArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.LongIndexer.1
            @Override // org.bytedeco.javacpp.indexer.LongArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public LongIndexer get(long i, long[] l) {
        return get(i, l, 0, l.length);
    }

    public LongIndexer get(long i, long j, long[] l) {
        return get(i, j, l, 0, l.length);
    }

    public LongIndexer get(long[] indices, long[] l) {
        return get(indices, l, 0, l.length);
    }

    public LongIndexer put(long i, long... l) {
        return put(i, l, 0, l.length);
    }

    public LongIndexer put(long i, long j, long... l) {
        return put(i, j, l, 0, l.length);
    }

    public LongIndexer put(long[] indices, long... l) {
        return put(indices, l, 0, l.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public LongIndexer putDouble(long[] indices, double l) {
        return put(indices, (long) l);
    }
}
