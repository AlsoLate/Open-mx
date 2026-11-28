package org.bytedeco.javacpp.indexer;

import java.nio.ShortBuffer;
import org.bytedeco.javacpp.ShortPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/UShortIndexer.class */
public abstract class UShortIndexer extends Indexer {
    public static final int VALUE_BYTES = 2;

    public abstract int get(long j);

    public abstract UShortIndexer get(long j, int[] iArr, int i, int i2);

    public abstract int get(long j, long j2);

    public abstract UShortIndexer get(long j, long j2, int[] iArr, int i, int i2);

    public abstract int get(long j, long j2, long j3);

    public abstract int get(long... jArr);

    public abstract UShortIndexer get(long[] jArr, int[] iArr, int i, int i2);

    public abstract UShortIndexer put(long j, int i);

    public abstract UShortIndexer put(long j, int[] iArr, int i, int i2);

    public abstract UShortIndexer put(long j, long j2, int i);

    public abstract UShortIndexer put(long j, long j2, int[] iArr, int i, int i2);

    public abstract UShortIndexer put(long j, long j2, long j3, int i);

    public abstract UShortIndexer put(long[] jArr, int i);

    public abstract UShortIndexer put(long[] jArr, int[] iArr, int i, int i2);

    protected UShortIndexer(Index index) {
        super(index);
    }

    protected UShortIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static UShortIndexer create(short[] array) {
        return new UShortArrayIndexer(array);
    }

    public static UShortIndexer create(ShortBuffer buffer) {
        return new UShortBufferIndexer(buffer);
    }

    public static UShortIndexer create(ShortPointer pointer) {
        return new UShortRawIndexer(pointer);
    }

    public static UShortIndexer create(short[] array, Index index) {
        return new UShortArrayIndexer(array, index);
    }

    public static UShortIndexer create(ShortBuffer buffer, Index index) {
        return new UShortBufferIndexer(buffer, index);
    }

    public static UShortIndexer create(ShortPointer pointer, Index index) {
        return new UShortRawIndexer(pointer, index);
    }

    public static UShortIndexer create(short[] array, long... sizes) {
        return new UShortArrayIndexer(array, sizes);
    }

    public static UShortIndexer create(ShortBuffer buffer, long... sizes) {
        return new UShortBufferIndexer(buffer, sizes);
    }

    public static UShortIndexer create(ShortPointer pointer, long... sizes) {
        return new UShortRawIndexer(pointer, sizes);
    }

    public static UShortIndexer create(short[] array, long[] sizes, long[] strides) {
        return new UShortArrayIndexer(array, sizes, strides);
    }

    public static UShortIndexer create(ShortBuffer buffer, long[] sizes, long[] strides) {
        return new UShortBufferIndexer(buffer, sizes, strides);
    }

    public static UShortIndexer create(ShortPointer pointer, long[] sizes, long[] strides) {
        return new UShortRawIndexer(pointer, sizes, strides);
    }

    public static UShortIndexer create(ShortPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static UShortIndexer create(final ShortPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new UShortRawIndexer(pointer, index) : new UShortBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        short[] array = new short[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new UShortArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.UShortIndexer.1
            @Override // org.bytedeco.javacpp.indexer.UShortArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public UShortIndexer get(long i, int[] s) {
        return get(i, s, 0, s.length);
    }

    public UShortIndexer get(long i, long j, int[] s) {
        return get(i, j, s, 0, s.length);
    }

    public UShortIndexer get(long[] indices, int[] s) {
        return get(indices, s, 0, s.length);
    }

    public UShortIndexer put(long i, int... s) {
        return put(i, s, 0, s.length);
    }

    public UShortIndexer put(long i, long j, int... s) {
        return put(i, j, s, 0, s.length);
    }

    public UShortIndexer put(long[] indices, int... s) {
        return put(indices, s, 0, s.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public UShortIndexer putDouble(long[] indices, double s) {
        return put(indices, (int) s);
    }
}
