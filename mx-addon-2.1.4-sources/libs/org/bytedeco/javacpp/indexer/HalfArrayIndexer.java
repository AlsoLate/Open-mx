package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/HalfArrayIndexer.class */
public class HalfArrayIndexer extends HalfIndexer {
    protected short[] array;

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ Indexer putDouble(long[] jArr, double d) {
        return super.putDouble(jArr, d);
    }

    public HalfArrayIndexer(short[] array) {
        this(array, Index.create(array.length));
    }

    public HalfArrayIndexer(short[] array, long... sizes) {
        this(array, Index.create(sizes));
    }

    public HalfArrayIndexer(short[] array, long[] sizes, long[] strides) {
        this(array, Index.create(sizes, strides));
    }

    public HalfArrayIndexer(short[] array, Index index) {
        super(index);
        this.array = array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public short[] array() {
        return this.array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public HalfIndexer reindex(Index index) {
        return new HalfArrayIndexer(this.array, index);
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public float get(long i) {
        return toFloat(this.array[(int) index(i)]);
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer get(long i, float[] h, int offset, int length) {
        for (int n = 0; n < length; n++) {
            h[offset + n] = toFloat(this.array[((int) index(i)) + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public float get(long i, long j) {
        return toFloat(this.array[(int) index(i, j)]);
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer get(long i, long j, float[] h, int offset, int length) {
        for (int n = 0; n < length; n++) {
            h[offset + n] = toFloat(this.array[((int) index(i, j)) + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public float get(long i, long j, long k) {
        return toFloat(this.array[(int) index(i, j, k)]);
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public float get(long... indices) {
        return toFloat(this.array[(int) index(indices)]);
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer get(long[] indices, float[] h, int offset, int length) {
        for (int n = 0; n < length; n++) {
            h[offset + n] = toFloat(this.array[((int) index(indices)) + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer put(long i, float h) {
        this.array[(int) index(i)] = (short) fromFloat(h);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer put(long i, float[] h, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i)) + n] = (short) fromFloat(h[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer put(long i, long j, float h) {
        this.array[(int) index(i, j)] = (short) fromFloat(h);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer put(long i, long j, float[] h, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i, j)) + n] = (short) fromFloat(h[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer put(long i, long j, long k, float h) {
        this.array[(int) index(i, j, k)] = (short) fromFloat(h);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer put(long[] indices, float h) {
        this.array[(int) index(indices)] = (short) fromFloat(h);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.HalfIndexer
    public HalfIndexer put(long[] indices, float[] h, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(indices)) + n] = (short) fromFloat(h[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.array = null;
    }
}
