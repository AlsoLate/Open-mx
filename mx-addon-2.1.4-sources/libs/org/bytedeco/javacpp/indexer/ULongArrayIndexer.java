package org.bytedeco.javacpp.indexer;

import java.math.BigInteger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/ULongArrayIndexer.class */
public class ULongArrayIndexer extends ULongIndexer {
    protected long[] array;

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ Indexer putDouble(long[] jArr, double d) {
        return super.putDouble(jArr, d);
    }

    public ULongArrayIndexer(long[] array) {
        this(array, Index.create(array.length));
    }

    public ULongArrayIndexer(long[] array, long... sizes) {
        this(array, Index.create(sizes));
    }

    public ULongArrayIndexer(long[] array, long[] sizes, long[] strides) {
        this(array, Index.create(sizes, strides));
    }

    public ULongArrayIndexer(long[] array, Index index) {
        super(index);
        this.array = array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public long[] array() {
        return this.array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ULongIndexer reindex(Index index) {
        return new ULongArrayIndexer(this.array, index);
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public BigInteger get(long i) {
        return toBigInteger(this.array[(int) index(i)]);
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer get(long i, BigInteger[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = toBigInteger(this.array[((int) index(i)) + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public BigInteger get(long i, long j) {
        return toBigInteger(this.array[(int) index(i, j)]);
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer get(long i, long j, BigInteger[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = toBigInteger(this.array[((int) index(i, j)) + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public BigInteger get(long i, long j, long k) {
        return toBigInteger(this.array[(int) index(i, j, k)]);
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public BigInteger get(long... indices) {
        return toBigInteger(this.array[(int) index(indices)]);
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer get(long[] indices, BigInteger[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = toBigInteger(this.array[((int) index(indices)) + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long i, BigInteger l) {
        this.array[(int) index(i)] = fromBigInteger(l);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long i, BigInteger[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i)) + n] = fromBigInteger(l[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long i, long j, BigInteger l) {
        this.array[(int) index(i, j)] = fromBigInteger(l);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long i, long j, BigInteger[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i, j)) + n] = fromBigInteger(l[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long i, long j, long k, BigInteger l) {
        this.array[(int) index(i, j, k)] = fromBigInteger(l);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long[] indices, BigInteger l) {
        this.array[(int) index(indices)] = fromBigInteger(l);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long[] indices, BigInteger[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(indices)) + n] = fromBigInteger(l[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.array = null;
    }
}
