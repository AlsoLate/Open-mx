package org.bytedeco.javacpp.indexer;

import java.nio.FloatBuffer;
import org.bytedeco.javacpp.FloatPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/FloatIndexer.class */
public abstract class FloatIndexer extends Indexer {
    public static final int VALUE_BYTES = 4;

    public abstract float get(long j);

    public abstract FloatIndexer get(long j, float[] fArr, int i, int i2);

    public abstract float get(long j, long j2);

    public abstract FloatIndexer get(long j, long j2, float[] fArr, int i, int i2);

    public abstract float get(long j, long j2, long j3);

    public abstract float get(long... jArr);

    public abstract FloatIndexer get(long[] jArr, float[] fArr, int i, int i2);

    public abstract FloatIndexer put(long j, float f);

    public abstract FloatIndexer put(long j, float[] fArr, int i, int i2);

    public abstract FloatIndexer put(long j, long j2, float f);

    public abstract FloatIndexer put(long j, long j2, float[] fArr, int i, int i2);

    public abstract FloatIndexer put(long j, long j2, long j3, float f);

    public abstract FloatIndexer put(long[] jArr, float f);

    public abstract FloatIndexer put(long[] jArr, float[] fArr, int i, int i2);

    protected FloatIndexer(Index index) {
        super(index);
    }

    protected FloatIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static FloatIndexer create(float[] array) {
        return new FloatArrayIndexer(array);
    }

    public static FloatIndexer create(FloatBuffer buffer) {
        return new FloatBufferIndexer(buffer);
    }

    public static FloatIndexer create(FloatPointer pointer) {
        return new FloatRawIndexer(pointer);
    }

    public static FloatIndexer create(float[] array, Index index) {
        return new FloatArrayIndexer(array, index);
    }

    public static FloatIndexer create(FloatBuffer buffer, Index index) {
        return new FloatBufferIndexer(buffer, index);
    }

    public static FloatIndexer create(FloatPointer pointer, Index index) {
        return new FloatRawIndexer(pointer, index);
    }

    public static FloatIndexer create(float[] array, long... sizes) {
        return new FloatArrayIndexer(array, sizes);
    }

    public static FloatIndexer create(FloatBuffer buffer, long... sizes) {
        return new FloatBufferIndexer(buffer, sizes);
    }

    public static FloatIndexer create(FloatPointer pointer, long... sizes) {
        return new FloatRawIndexer(pointer, sizes);
    }

    public static FloatIndexer create(float[] array, long[] sizes, long[] strides) {
        return new FloatArrayIndexer(array, sizes, strides);
    }

    public static FloatIndexer create(FloatBuffer buffer, long[] sizes, long[] strides) {
        return new FloatBufferIndexer(buffer, sizes, strides);
    }

    public static FloatIndexer create(FloatPointer pointer, long[] sizes, long[] strides) {
        return new FloatRawIndexer(pointer, sizes, strides);
    }

    public static FloatIndexer create(FloatPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static FloatIndexer create(final FloatPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new FloatRawIndexer(pointer, index) : new FloatBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        float[] array = new float[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new FloatArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.FloatIndexer.1
            @Override // org.bytedeco.javacpp.indexer.FloatArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public FloatIndexer get(long i, float[] f) {
        return get(i, f, 0, f.length);
    }

    public FloatIndexer get(long i, long j, float[] f) {
        return get(i, j, f, 0, f.length);
    }

    public FloatIndexer get(long[] indices, float[] f) {
        return get(indices, f, 0, f.length);
    }

    public FloatIndexer put(long i, float... f) {
        return put(i, f, 0, f.length);
    }

    public FloatIndexer put(long i, long j, float... f) {
        return put(i, j, f, 0, f.length);
    }

    public FloatIndexer put(long[] indices, float... f) {
        return put(indices, f, 0, f.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public FloatIndexer putDouble(long[] indices, double f) {
        return put(indices, (float) f);
    }
}
