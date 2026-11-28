package org.bytedeco.javacpp.indexer;

import java.nio.ShortBuffer;
import org.bytedeco.javacpp.ShortPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/HalfIndexer.class */
public abstract class HalfIndexer extends Indexer {
    public static final int VALUE_BYTES = 2;

    public abstract float get(long j);

    public abstract HalfIndexer get(long j, float[] fArr, int i, int i2);

    public abstract float get(long j, long j2);

    public abstract HalfIndexer get(long j, long j2, float[] fArr, int i, int i2);

    public abstract float get(long j, long j2, long j3);

    public abstract float get(long... jArr);

    public abstract HalfIndexer get(long[] jArr, float[] fArr, int i, int i2);

    public abstract HalfIndexer put(long j, float f);

    public abstract HalfIndexer put(long j, float[] fArr, int i, int i2);

    public abstract HalfIndexer put(long j, long j2, float f);

    public abstract HalfIndexer put(long j, long j2, float[] fArr, int i, int i2);

    public abstract HalfIndexer put(long j, long j2, long j3, float f);

    public abstract HalfIndexer put(long[] jArr, float f);

    public abstract HalfIndexer put(long[] jArr, float[] fArr, int i, int i2);

    protected HalfIndexer(Index index) {
        super(index);
    }

    protected HalfIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static HalfIndexer create(short[] array) {
        return new HalfArrayIndexer(array);
    }

    public static HalfIndexer create(ShortBuffer buffer) {
        return new HalfBufferIndexer(buffer);
    }

    public static HalfIndexer create(ShortPointer pointer) {
        return new HalfRawIndexer(pointer);
    }

    public static HalfIndexer create(short[] array, Index index) {
        return new HalfArrayIndexer(array, index);
    }

    public static HalfIndexer create(ShortBuffer buffer, Index index) {
        return new HalfBufferIndexer(buffer, index);
    }

    public static HalfIndexer create(ShortPointer pointer, Index index) {
        return new HalfRawIndexer(pointer, index);
    }

    public static HalfIndexer create(short[] array, long... sizes) {
        return new HalfArrayIndexer(array, sizes);
    }

    public static HalfIndexer create(ShortBuffer buffer, long... sizes) {
        return new HalfBufferIndexer(buffer, sizes);
    }

    public static HalfIndexer create(ShortPointer pointer, long... sizes) {
        return new HalfRawIndexer(pointer, sizes);
    }

    public static HalfIndexer create(short[] array, long[] sizes, long[] strides) {
        return new HalfArrayIndexer(array, sizes, strides);
    }

    public static HalfIndexer create(ShortBuffer buffer, long[] sizes, long[] strides) {
        return new HalfBufferIndexer(buffer, sizes, strides);
    }

    public static HalfIndexer create(ShortPointer pointer, long[] sizes, long[] strides) {
        return new HalfRawIndexer(pointer, sizes, strides);
    }

    public static HalfIndexer create(ShortPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static HalfIndexer create(final ShortPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new HalfRawIndexer(pointer, index) : new HalfBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        short[] array = new short[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new HalfArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.HalfIndexer.1
            @Override // org.bytedeco.javacpp.indexer.HalfArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public static float toFloat(int hbits) {
        int mant = hbits & 1023;
        int exp = hbits & 31744;
        if (exp == 31744) {
            exp = 261120;
        } else if (exp != 0) {
            exp += 114688;
        } else if (mant != 0) {
            exp = 115712;
            do {
                mant <<= 1;
                exp -= 1024;
            } while ((mant & 1024) == 0);
            mant &= 1023;
        }
        return Float.intBitsToFloat(((hbits & 32768) << 16) | ((exp | mant) << 13));
    }

    public static int fromFloat(float fval) {
        int fbits = Float.floatToIntBits(fval);
        int sign = (fbits >>> 16) & 32768;
        int val = (fbits & Integer.MAX_VALUE) + 4096;
        if (val >= 1199570944) {
            if ((fbits & Integer.MAX_VALUE) >= 1199570944) {
                if (val < 2139095040) {
                    return sign | 31744;
                }
                return sign | 31744 | ((fbits & 8388607) >>> 13);
            }
            return sign | 31743;
        }
        if (val >= 947912704) {
            return sign | ((val - 939524096) >>> 13);
        }
        if (val < 855638016) {
            return sign;
        }
        int val2 = (fbits & Integer.MAX_VALUE) >>> 23;
        return sign | ((((fbits & 8388607) | 8388608) + (8388608 >>> (val2 - 102))) >>> (126 - val2));
    }

    public HalfIndexer get(long i, float[] h) {
        return get(i, h, 0, h.length);
    }

    public HalfIndexer get(long i, long j, float[] h) {
        return get(i, j, h, 0, h.length);
    }

    public HalfIndexer get(long[] indices, float[] h) {
        return get(indices, h, 0, h.length);
    }

    public HalfIndexer put(long i, float... h) {
        return put(i, h, 0, h.length);
    }

    public HalfIndexer put(long i, long j, float... h) {
        return put(i, j, h, 0, h.length);
    }

    public HalfIndexer put(long[] indices, float... h) {
        return put(indices, h, 0, h.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public HalfIndexer putDouble(long[] indices, double h) {
        return put(indices, (float) h);
    }
}
