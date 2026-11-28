package org.bytedeco.javacpp.indexer;

import org.bytedeco.javacpp.BooleanPointer;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/BooleanRawIndexer.class */
public class BooleanRawIndexer extends BooleanIndexer {
    protected static final Raw RAW = Raw.getInstance();
    protected BooleanPointer pointer;
    final long base;
    final long size;

    public BooleanRawIndexer(BooleanPointer pointer) {
        this(pointer, Index.create(pointer.limit() - pointer.position()));
    }

    public BooleanRawIndexer(BooleanPointer pointer, long... sizes) {
        this(pointer, sizes, strides(sizes));
    }

    public BooleanRawIndexer(BooleanPointer pointer, long[] sizes, long[] strides) {
        this(pointer, Index.create(sizes, strides));
    }

    public BooleanRawIndexer(BooleanPointer pointer, Index index) {
        super(index);
        this.pointer = pointer;
        this.base = pointer.address() + (pointer.position() * 1);
        this.size = pointer.limit() - pointer.position();
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Pointer pointer() {
        return this.pointer;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public BooleanIndexer reindex(Index index) {
        return new BooleanRawIndexer(this.pointer, index);
    }

    public boolean getRaw(long i) {
        return RAW.getBoolean(this.base + (checkIndex(i, this.size) * 1));
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public boolean get(long i) {
        return getRaw(index(i));
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer get(long i, boolean[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = getRaw(index(i) + ((long) n));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public boolean get(long i, long j) {
        return getRaw(index(i, j));
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer get(long i, long j, boolean[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = getRaw(index(i, j) + ((long) n));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public boolean get(long i, long j, long k) {
        return getRaw(index(i, j, k));
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public boolean get(long... indices) {
        return getRaw(index(indices));
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer get(long[] indices, boolean[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = getRaw(index(indices) + ((long) n));
        }
        return this;
    }

    public BooleanIndexer putRaw(long i, boolean b) {
        RAW.putBoolean(this.base + (checkIndex(i, this.size) * 1), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer put(long i, boolean b) {
        return putRaw(index(i), b);
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer put(long i, boolean[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(i) + ((long) n), b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer put(long i, long j, boolean b) {
        putRaw(index(i, j), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer put(long i, long j, boolean[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(i, j) + ((long) n), b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer put(long i, long j, long k, boolean b) {
        putRaw(index(i, j, k), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer put(long[] indices, boolean b) {
        putRaw(index(indices), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public BooleanIndexer put(long[] indices, boolean[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(indices) + ((long) n), b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.pointer = null;
    }
}
