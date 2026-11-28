package org.bytedeco.javacpp.indexer;

import java.nio.ShortBuffer;
import org.bytedeco.javacpp.ShortPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/ShortIndexer.class */
public abstract class ShortIndexer extends Indexer {
    public static final int VALUE_BYTES = 2;

    public abstract short get(long j);

    public abstract ShortIndexer get(long j, short[] sArr, int i, int i2);

    public abstract short get(long j, long j2);

    public abstract ShortIndexer get(long j, long j2, short[] sArr, int i, int i2);

    public abstract short get(long j, long j2, long j3);

    public abstract short get(long... jArr);

    public abstract ShortIndexer get(long[] jArr, short[] sArr, int i, int i2);

    public abstract ShortIndexer put(long j, short s);

    public abstract ShortIndexer put(long j, short[] sArr, int i, int i2);

    public abstract ShortIndexer put(long j, long j2, short s);

    public abstract ShortIndexer put(long j, long j2, short[] sArr, int i, int i2);

    public abstract ShortIndexer put(long j, long j2, long j3, short s);

    public abstract ShortIndexer put(long[] jArr, short s);

    public abstract ShortIndexer put(long[] jArr, short[] sArr, int i, int i2);

    protected ShortIndexer(Index index) {
        super(index);
    }

    protected ShortIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static ShortIndexer create(short[] array) {
        return new ShortArrayIndexer(array);
    }

    public static ShortIndexer create(ShortBuffer buffer) {
        return new ShortBufferIndexer(buffer);
    }

    public static ShortIndexer create(ShortPointer pointer) {
        return new ShortRawIndexer(pointer);
    }

    public static ShortIndexer create(short[] array, Index index) {
        return new ShortArrayIndexer(array, index);
    }

    public static ShortIndexer create(ShortBuffer buffer, Index index) {
        return new ShortBufferIndexer(buffer, index);
    }

    public static ShortIndexer create(ShortPointer pointer, Index index) {
        return new ShortRawIndexer(pointer, index);
    }

    public static ShortIndexer create(short[] array, long... sizes) {
        return new ShortArrayIndexer(array, sizes);
    }

    public static ShortIndexer create(ShortBuffer buffer, long... sizes) {
        return new ShortBufferIndexer(buffer, sizes);
    }

    public static ShortIndexer create(ShortPointer pointer, long... sizes) {
        return new ShortRawIndexer(pointer, sizes);
    }

    public static ShortIndexer create(short[] array, long[] sizes, long[] strides) {
        return new ShortArrayIndexer(array, sizes, strides);
    }

    public static ShortIndexer create(ShortBuffer buffer, long[] sizes, long[] strides) {
        return new ShortBufferIndexer(buffer, sizes, strides);
    }

    public static ShortIndexer create(ShortPointer pointer, long[] sizes, long[] strides) {
        return new ShortRawIndexer(pointer, sizes, strides);
    }

    public static ShortIndexer create(ShortPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static ShortIndexer create(final ShortPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new ShortRawIndexer(pointer, index) : new ShortBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        short[] array = new short[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new ShortArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.ShortIndexer.1
            @Override // org.bytedeco.javacpp.indexer.ShortArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public ShortIndexer get(long i, short[] s) {
        return get(i, s, 0, s.length);
    }

    public ShortIndexer get(long i, long j, short[] s) {
        return get(i, j, s, 0, s.length);
    }

    public ShortIndexer get(long[] indices, short[] s) {
        return get(indices, s, 0, s.length);
    }

    public ShortIndexer put(long i, short... s) {
        return put(i, s, 0, s.length);
    }

    public ShortIndexer put(long i, long j, short... s) {
        return put(i, j, s, 0, s.length);
    }

    public ShortIndexer put(long[] indices, short... s) {
        return put(indices, s, 0, s.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ShortIndexer putDouble(long[] indices, double s) {
        return put(indices, (short) s);
    }
}
