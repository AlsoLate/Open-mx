package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/Index.class */
public abstract class Index {
    protected final long[] sizes;

    public abstract long index(long... jArr);

    public static Index create(long size) {
        return new OneIndex(size);
    }

    public static Index create(long... sizes) {
        return new StrideIndex(sizes);
    }

    public static Index create(long[] sizes, long[] strides) {
        return new StrideIndex(sizes, strides);
    }

    public static Index create(long[] sizes, long[] selectionOffsets, long[] selectionStrides, long[] selectionCounts, long[] selectionBlocks) {
        return new HyperslabIndex(sizes, selectionOffsets, selectionStrides, selectionCounts, selectionBlocks);
    }

    public static Index create(long[] sizes, long[] strides, long[] selectionOffsets, long[] selectionStrides, long[] selectionCounts, long[] selectionBlocks) {
        return new HyperslabIndex(sizes, strides, selectionOffsets, selectionStrides, selectionCounts, selectionBlocks);
    }

    public Index(long... sizes) {
        this.sizes = sizes;
    }

    public int rank() {
        return this.sizes.length;
    }

    public long[] sizes() {
        return this.sizes;
    }

    public long size(int i) {
        return this.sizes[i];
    }

    public long index(long i) {
        return index(i);
    }

    public long index(long i, long j) {
        return index(i, j);
    }

    public long index(long i, long j, long k) {
        return index(i, j, k);
    }
}
