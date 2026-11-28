package org.bytedeco.javacpp.indexer;

import java.nio.ShortBuffer;
import org.bytedeco.javacpp.ShortPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/Bfloat16Indexer.class */
public abstract class Bfloat16Indexer extends Indexer {
    public static final int VALUE_BYTES = 2;

    public abstract float get(long j);

    public abstract Bfloat16Indexer get(long j, float[] fArr, int i, int i2);

    public abstract float get(long j, long j2);

    public abstract Bfloat16Indexer get(long j, long j2, float[] fArr, int i, int i2);

    public abstract float get(long j, long j2, long j3);

    public abstract float get(long... jArr);

    public abstract Bfloat16Indexer get(long[] jArr, float[] fArr, int i, int i2);

    public abstract Bfloat16Indexer put(long j, float f);

    public abstract Bfloat16Indexer put(long j, float[] fArr, int i, int i2);

    public abstract Bfloat16Indexer put(long j, long j2, float f);

    public abstract Bfloat16Indexer put(long j, long j2, float[] fArr, int i, int i2);

    public abstract Bfloat16Indexer put(long j, long j2, long j3, float f);

    public abstract Bfloat16Indexer put(long[] jArr, float f);

    public abstract Bfloat16Indexer put(long[] jArr, float[] fArr, int i, int i2);

    protected Bfloat16Indexer(Index index) {
        super(index);
    }

    protected Bfloat16Indexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static Bfloat16Indexer create(short[] array) {
        return new Bfloat16ArrayIndexer(array);
    }

    public static Bfloat16Indexer create(ShortBuffer buffer) {
        return new Bfloat16BufferIndexer(buffer);
    }

    public static Bfloat16Indexer create(ShortPointer pointer) {
        return new Bfloat16RawIndexer(pointer);
    }

    public static Bfloat16Indexer create(short[] array, Index index) {
        return new Bfloat16ArrayIndexer(array, index);
    }

    public static Bfloat16Indexer create(ShortBuffer buffer, Index index) {
        return new Bfloat16BufferIndexer(buffer, index);
    }

    public static Bfloat16Indexer create(ShortPointer pointer, Index index) {
        return new Bfloat16RawIndexer(pointer, index);
    }

    public static Bfloat16Indexer create(short[] array, long... sizes) {
        return new Bfloat16ArrayIndexer(array, sizes);
    }

    public static Bfloat16Indexer create(ShortBuffer buffer, long... sizes) {
        return new Bfloat16BufferIndexer(buffer, sizes);
    }

    public static Bfloat16Indexer create(ShortPointer pointer, long... sizes) {
        return new Bfloat16RawIndexer(pointer, sizes);
    }

    public static Bfloat16Indexer create(short[] array, long[] sizes, long[] strides) {
        return new Bfloat16ArrayIndexer(array, sizes, strides);
    }

    public static Bfloat16Indexer create(ShortBuffer buffer, long[] sizes, long[] strides) {
        return new Bfloat16BufferIndexer(buffer, sizes, strides);
    }

    public static Bfloat16Indexer create(ShortPointer pointer, long[] sizes, long[] strides) {
        return new Bfloat16RawIndexer(pointer, sizes, strides);
    }

    public static Bfloat16Indexer create(ShortPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static Bfloat16Indexer create(final ShortPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new Bfloat16RawIndexer(pointer, index) : new Bfloat16BufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        short[] array = new short[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new Bfloat16ArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.Bfloat16Indexer.1
            @Override // org.bytedeco.javacpp.indexer.Bfloat16ArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public static float toFloat(int h) {
        return Float.intBitsToFloat(h << 16);
    }

    public static int fromFloat(float h) {
        return Float.floatToIntBits(h) >>> 16;
    }

    public Bfloat16Indexer get(long i, float[] h) {
        return get(i, h, 0, h.length);
    }

    public Bfloat16Indexer get(long i, long j, float[] h) {
        return get(i, j, h, 0, h.length);
    }

    public Bfloat16Indexer get(long[] indices, float[] h) {
        return get(indices, h, 0, h.length);
    }

    public Bfloat16Indexer put(long i, float... h) {
        return put(i, h, 0, h.length);
    }

    public Bfloat16Indexer put(long i, long j, float... h) {
        return put(i, j, h, 0, h.length);
    }

    public Bfloat16Indexer put(long[] indices, float... h) {
        return put(indices, h, 0, h.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Bfloat16Indexer putDouble(long[] indices, double h) {
        return put(indices, (float) h);
    }
}
