package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/StrideIndex.class */
public class StrideIndex extends Index {
    protected final long[] strides;

    public static long[] defaultStrides(long... sizes) {
        long[] strides = new long[sizes.length];
        strides[sizes.length - 1] = 1;
        for (int i = sizes.length - 2; i >= 0; i--) {
            strides[i] = strides[i + 1] * sizes[i + 1];
        }
        return strides;
    }

    public StrideIndex(long... sizes) {
        this(sizes, defaultStrides(sizes));
    }

    public StrideIndex(long[] sizes, long[] strides) {
        super(sizes);
        this.strides = strides;
    }

    public long[] strides() {
        return this.strides;
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long i) {
        return i * this.strides[0];
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long i, long j) {
        return (i * this.strides[0]) + (j * this.strides[1]);
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long i, long j, long k) {
        return (i * this.strides[0]) + (j * this.strides[1]) + (k * this.strides[2]);
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long... indices) {
        long index = 0;
        for (int i = 0; i < indices.length && i < this.strides.length; i++) {
            index += indices[i] * this.strides[i];
        }
        return index;
    }
}
