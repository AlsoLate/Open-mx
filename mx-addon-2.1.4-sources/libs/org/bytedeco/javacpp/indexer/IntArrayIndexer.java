package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/IntArrayIndexer.class */
public class IntArrayIndexer extends IntIndexer {
    protected int[] array;

    @Override // org.bytedeco.javacpp.indexer.IntIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ Indexer putDouble(long[] jArr, double d) {
        return super.putDouble(jArr, d);
    }

    public IntArrayIndexer(int[] array) {
        this(array, Index.create(array.length));
    }

    public IntArrayIndexer(int[] array, long... sizes) {
        this(array, Index.create(sizes));
    }

    public IntArrayIndexer(int[] array, long[] sizes, long[] strides) {
        this(array, Index.create(sizes, strides));
    }

    public IntArrayIndexer(int[] array, Index index) {
        super(index);
        this.array = array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public int[] array() {
        return this.array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public IntIndexer reindex(Index index) {
        return new IntArrayIndexer(this.array, index);
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public int get(long i) {
        return this.array[(int) index(i)];
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer get(long i, int[] m, int offset, int length) {
        for (int n = 0; n < length; n++) {
            m[offset + n] = this.array[((int) index(i)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public int get(long i, long j) {
        return this.array[(int) index(i, j)];
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer get(long i, long j, int[] m, int offset, int length) {
        for (int n = 0; n < length; n++) {
            m[offset + n] = this.array[((int) index(i, j)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public int get(long i, long j, long k) {
        return this.array[(int) index(i, j, k)];
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public int get(long... indices) {
        return this.array[(int) index(indices)];
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer get(long[] indices, int[] m, int offset, int length) {
        for (int n = 0; n < length; n++) {
            m[offset + n] = this.array[((int) index(indices)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer put(long i, int n) {
        this.array[(int) index(i)] = n;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer put(long i, int[] m, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i)) + n] = m[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer put(long i, long j, int n) {
        this.array[(int) index(i, j)] = n;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer put(long i, long j, int[] m, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i, j)) + n] = m[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer put(long i, long j, long k, int n) {
        this.array[(int) index(i, j, k)] = n;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer put(long[] indices, int n) {
        this.array[(int) index(indices)] = n;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.IntIndexer
    public IntIndexer put(long[] indices, int[] m, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(indices)) + n] = m[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.array = null;
    }
}
