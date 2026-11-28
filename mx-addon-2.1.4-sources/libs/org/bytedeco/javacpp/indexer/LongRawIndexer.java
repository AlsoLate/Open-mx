package org.bytedeco.javacpp.indexer;

import org.bytedeco.javacpp.LongPointer;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/LongRawIndexer.class */
public class LongRawIndexer extends LongIndexer {
    protected static final Raw RAW = Raw.getInstance();
    protected LongPointer pointer;
    final long base;
    final long size;

    public LongRawIndexer(LongPointer pointer) {
        this(pointer, Index.create(pointer.limit() - pointer.position()));
    }

    public LongRawIndexer(LongPointer pointer, long... sizes) {
        this(pointer, Index.create(sizes));
    }

    public LongRawIndexer(LongPointer pointer, long[] sizes, long[] strides) {
        this(pointer, Index.create(sizes, strides));
    }

    public LongRawIndexer(LongPointer pointer, Index index) {
        super(index);
        this.pointer = pointer;
        this.base = pointer.address() + (pointer.position() * 8);
        this.size = pointer.limit() - pointer.position();
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Pointer pointer() {
        return this.pointer;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public LongIndexer reindex(Index index) {
        return new LongRawIndexer(this.pointer, index);
    }

    public long getRaw(long i) {
        return RAW.getLong(this.base + (checkIndex(i, this.size) * 8));
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long i) {
        return getRaw(index(i));
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer get(long i, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = getRaw(index(i) + ((long) n));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long i, long j) {
        return getRaw(index(i, j));
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer get(long i, long j, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = getRaw(index(i, j) + ((long) n));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long i, long j, long k) {
        return getRaw(index(i, j, k));
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long... indices) {
        return getRaw(index(indices));
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer get(long[] indices, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            l[offset + n] = getRaw(index(indices) + ((long) n));
        }
        return this;
    }

    public LongIndexer putRaw(long i, long l) {
        RAW.putLong(this.base + (checkIndex(i, this.size) * 8), l);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long l) {
        return putRaw(index(i), l);
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(i) + ((long) n), l[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long j, long l) {
        putRaw(index(i, j), l);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long j, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(i, j) + ((long) n), l[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long i, long j, long k, long l) {
        putRaw(index(i, j, k), l);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long[] indices, long l) {
        putRaw(index(indices), l);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public LongIndexer put(long[] indices, long[] l, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(indices) + ((long) n), l[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.pointer = null;
    }
}
