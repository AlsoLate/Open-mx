package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/UShortArrayIndexer.class */
public class UShortArrayIndexer extends UShortIndexer {
    protected short[] array;

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ Indexer putDouble(long[] jArr, double d) {
        return super.putDouble(jArr, d);
    }

    public UShortArrayIndexer(short[] array) {
        this(array, Index.create(array.length));
    }

    public UShortArrayIndexer(short[] array, long... sizes) {
        this(array, Index.create(sizes));
    }

    public UShortArrayIndexer(short[] array, long[] sizes, long[] strides) {
        this(array, Index.create(sizes, strides));
    }

    public UShortArrayIndexer(short[] array, Index index) {
        super(index);
        this.array = array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public short[] array() {
        return this.array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public UShortIndexer reindex(Index index) {
        return new UShortArrayIndexer(this.array, index);
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public int get(long i) {
        return this.array[(int) index(i)] & 65535;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer get(long i, int[] s, int offset, int length) {
        for (int n = 0; n < length; n++) {
            s[offset + n] = this.array[((int) index(i)) + n] & 65535;
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public int get(long i, long j) {
        return this.array[(int) index(i, j)] & 65535;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer get(long i, long j, int[] s, int offset, int length) {
        for (int n = 0; n < length; n++) {
            s[offset + n] = this.array[((int) index(i, j)) + n] & 65535;
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public int get(long i, long j, long k) {
        return this.array[(int) index(i, j, k)] & 65535;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public int get(long... indices) {
        return this.array[(int) index(indices)] & 65535;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer get(long[] indices, int[] s, int offset, int length) {
        for (int n = 0; n < length; n++) {
            s[offset + n] = this.array[((int) index(indices)) + n] & 65535;
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer put(long i, int s) {
        this.array[(int) index(i)] = (short) s;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer put(long i, int[] s, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i)) + n] = (short) s[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer put(long i, long j, int s) {
        this.array[(int) index(i, j)] = (short) s;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer put(long i, long j, int[] s, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i, j)) + n] = (short) s[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer put(long i, long j, long k, int s) {
        this.array[(int) index(i, j, k)] = (short) s;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer put(long[] indices, int s) {
        this.array[(int) index(indices)] = (short) s;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UShortIndexer
    public UShortIndexer put(long[] indices, int[] s, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(indices)) + n] = (short) s[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.array = null;
    }
}
