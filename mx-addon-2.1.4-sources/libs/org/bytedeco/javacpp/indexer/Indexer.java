package org.bytedeco.javacpp.indexer;

import java.nio.Buffer;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/Indexer.class */
public abstract class Indexer implements AutoCloseable {

    @Deprecated
    protected long[] sizes;

    @Deprecated
    protected long[] strides;
    protected final Index index;
    protected Indexable indexable;

    public abstract void release();

    public abstract double getDouble(long... jArr);

    public abstract Indexer putDouble(long[] jArr, double d);

    public abstract <I extends Indexer> I reindex(Index index);

    @Override // java.lang.AutoCloseable
    public void close() {
        release();
    }

    protected Indexer(Index index) {
        this.index = index;
        this.sizes = index.sizes();
        if (index instanceof StrideIndex) {
            this.strides = ((StrideIndex) index).strides();
        }
    }

    protected Indexer(long[] sizes, long[] strides) {
        this(Index.create(sizes, strides));
    }

    public int rank() {
        return this.index.rank();
    }

    public long[] sizes() {
        return this.index.sizes();
    }

    @Deprecated
    public long[] strides() {
        return this.strides;
    }

    public long size(int i) {
        return this.index.size(i);
    }

    @Deprecated
    public long stride(int i) {
        if (this.strides != null) {
            return this.strides[i];
        }
        return -1L;
    }

    @Deprecated
    public long rows() {
        if (this.sizes.length <= 0 || this.sizes.length >= 4) {
            return -1L;
        }
        return this.sizes[0];
    }

    @Deprecated
    public long cols() {
        if (this.sizes.length <= 1 || this.sizes.length >= 4) {
            return -1L;
        }
        return this.sizes[1];
    }

    @Deprecated
    public long width() {
        if (this.sizes.length <= 1 || this.sizes.length >= 4) {
            return -1L;
        }
        return this.sizes[1];
    }

    @Deprecated
    public long height() {
        if (this.sizes.length <= 0 || this.sizes.length >= 4) {
            return -1L;
        }
        return this.sizes[0];
    }

    @Deprecated
    public long channels() {
        if (this.sizes.length <= 2 || this.sizes.length >= 4) {
            return -1L;
        }
        return this.sizes[2];
    }

    protected static final long checkIndex(long i, long size) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException(Long.toString(i));
        }
        return i;
    }

    @Deprecated
    public static long[] strides(long... sizes) {
        return StrideIndex.defaultStrides(sizes);
    }

    public long index(long i) {
        return this.index.index(i);
    }

    public long index(long i, long j) {
        return this.index.index(i, j);
    }

    public long index(long i, long j, long k) {
        return this.index.index(i, j, k);
    }

    public long index(long... indices) {
        return this.index.index(indices);
    }

    public Indexable indexable() {
        return this.indexable;
    }

    public Indexer indexable(Indexable indexable) {
        this.indexable = indexable;
        return this;
    }

    public Object array() {
        return null;
    }

    public Buffer buffer() {
        return null;
    }

    public Pointer pointer() {
        return null;
    }

    public String toString() {
        long rows = this.sizes.length > 0 ? this.sizes[0] : 1L;
        long cols = this.sizes.length > 1 ? this.sizes[1] : 1L;
        long channels = this.sizes.length > 2 ? this.sizes[2] : 1L;
        StringBuilder s = new StringBuilder(rows > 1 ? "\n[ " : "[ ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (channels > 1) {
                    s.append("(");
                }
                for (int k = 0; k < channels; k++) {
                    double v = getDouble(i, j, k);
                    s.append((float) v);
                    if (k < channels - 1) {
                        s.append(", ");
                    }
                }
                if (channels > 1) {
                    s.append(")");
                }
                if (j < cols - 1) {
                    s.append(", ");
                }
            }
            if (i < rows - 1) {
                s.append("\n  ");
            }
        }
        s.append(" ]");
        return s.toString();
    }
}
