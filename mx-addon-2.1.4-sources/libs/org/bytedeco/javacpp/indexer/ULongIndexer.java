package org.bytedeco.javacpp.indexer;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.LongBuffer;
import org.bytedeco.javacpp.LongPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/ULongIndexer.class */
public abstract class ULongIndexer extends Indexer {
    public static final int VALUE_BYTES = 8;

    public abstract BigInteger get(long j);

    public abstract ULongIndexer get(long j, BigInteger[] bigIntegerArr, int i, int i2);

    public abstract BigInteger get(long j, long j2);

    public abstract ULongIndexer get(long j, long j2, BigInteger[] bigIntegerArr, int i, int i2);

    public abstract BigInteger get(long j, long j2, long j3);

    public abstract BigInteger get(long... jArr);

    public abstract ULongIndexer get(long[] jArr, BigInteger[] bigIntegerArr, int i, int i2);

    public abstract ULongIndexer put(long j, BigInteger bigInteger);

    public abstract ULongIndexer put(long j, BigInteger[] bigIntegerArr, int i, int i2);

    public abstract ULongIndexer put(long j, long j2, BigInteger bigInteger);

    public abstract ULongIndexer put(long j, long j2, BigInteger[] bigIntegerArr, int i, int i2);

    public abstract ULongIndexer put(long j, long j2, long j3, BigInteger bigInteger);

    public abstract ULongIndexer put(long[] jArr, BigInteger bigInteger);

    public abstract ULongIndexer put(long[] jArr, BigInteger[] bigIntegerArr, int i, int i2);

    protected ULongIndexer(Index index) {
        super(index);
    }

    protected ULongIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static ULongIndexer create(long[] array) {
        return new ULongArrayIndexer(array);
    }

    public static ULongIndexer create(LongBuffer buffer) {
        return new ULongBufferIndexer(buffer);
    }

    public static ULongIndexer create(LongPointer pointer) {
        return new ULongRawIndexer(pointer);
    }

    public static ULongIndexer create(long[] array, Index index) {
        return new ULongArrayIndexer(array, index);
    }

    public static ULongIndexer create(LongBuffer buffer, Index index) {
        return new ULongBufferIndexer(buffer, index);
    }

    public static ULongIndexer create(LongPointer pointer, Index index) {
        return new ULongRawIndexer(pointer, index);
    }

    public static ULongIndexer create(long[] array, long... sizes) {
        return new ULongArrayIndexer(array, sizes);
    }

    public static ULongIndexer create(LongBuffer buffer, long... sizes) {
        return new ULongBufferIndexer(buffer, sizes);
    }

    public static ULongIndexer create(LongPointer pointer, long... sizes) {
        return new ULongRawIndexer(pointer, sizes);
    }

    public static ULongIndexer create(long[] array, long[] sizes, long[] strides) {
        return new ULongArrayIndexer(array, sizes, strides);
    }

    public static ULongIndexer create(LongBuffer buffer, long[] sizes, long[] strides) {
        return new ULongBufferIndexer(buffer, sizes, strides);
    }

    public static ULongIndexer create(LongPointer pointer, long[] sizes, long[] strides) {
        return new ULongRawIndexer(pointer, sizes, strides);
    }

    public static ULongIndexer create(LongPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static ULongIndexer create(final LongPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new ULongRawIndexer(pointer, index) : new ULongBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        long[] array = new long[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new ULongArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.ULongIndexer.1
            @Override // org.bytedeco.javacpp.indexer.ULongArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public static BigInteger toBigInteger(long l) {
        BigInteger bi = BigInteger.valueOf(l & Long.MAX_VALUE);
        if (l < 0) {
            bi = bi.setBit(63);
        }
        return bi;
    }

    public static long fromBigInteger(BigInteger l) {
        return l.longValue();
    }

    public ULongIndexer get(long i, BigInteger[] l) {
        return get(i, l, 0, l.length);
    }

    public ULongIndexer get(long i, long j, BigInteger[] l) {
        return get(i, j, l, 0, l.length);
    }

    public ULongIndexer get(long[] indices, BigInteger[] l) {
        return get(indices, l, 0, l.length);
    }

    public ULongIndexer put(long i, BigInteger... l) {
        return put(i, l, 0, l.length);
    }

    public ULongIndexer put(long i, long j, BigInteger... l) {
        return put(i, j, l, 0, l.length);
    }

    public ULongIndexer put(long[] indices, BigInteger... l) {
        return put(indices, l, 0, l.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices).doubleValue();
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ULongIndexer putDouble(long[] indices, double l) {
        return put(indices, BigDecimal.valueOf(l).toBigInteger());
    }
}
