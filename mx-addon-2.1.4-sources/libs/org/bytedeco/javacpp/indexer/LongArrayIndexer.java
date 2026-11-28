package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/LongArrayIndexer.class */
public class LongArrayIndexer extends LongIndexer {
    protected long[] array;

    @Override // org.bytedeco.javacpp.indexer.LongIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ Indexer putDouble(long[] jArr, double d) {
        return super.putDouble(jArr, d);
    }

    public LongArrayIndexer(long[] array) {
        this(array, Index.create(array.length));
    }

    public LongArrayIndexer(long[] array, long... sizes) {
        this(array, Index.create(sizes));
    }

    public LongArrayIndexer(long[] array, long[] sizes, long[] strides) {
        this(array, Index.create(sizes, strides));
    }

    public LongArrayIndexer(long[] array, Index index) {
        super(index);
        this.array = array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public long[] array() {
        return this.array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public LongIndexer reindex(Index index) {
        return new LongArrayIndexer(this.array, index);
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long i) {
        return this.array[(int) index(i)];
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer get(long i, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = this.array[((int) index(i)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long i, long j) {
        return this.array[(int) index(i, j)];
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer get(long i, long j, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = this.array[((int) index(i, j)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long i, long j, long k) {
        return this.array[(int) index(i, j, k)];
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long... indices) {
        return this.array[(int) index(indices)];
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer get(long[] indices, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = this.array[((int) index(indices)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long l) {
        this.array[(int) index(i)] = l;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i)) + n] = l[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long j, long l) {
        this.array[(int) index(i, j)] = l;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long j, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i, j)) + n] = l[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long j, long k, long l) {
        this.array[(int) index(i, j, k)] = l;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long[] indices, long l) {
        this.array[(int) index(indices)] = l;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long[] indices, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(indices)) + n] = l[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.array = null;
    }
}
