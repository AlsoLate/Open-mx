package org.bytedeco.javacpp.indexer;

import org.bytedeco.javacpp.CharPointer;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/CharRawIndexer.class */
public class CharRawIndexer extends CharIndexer {
    protected static final Raw RAW = Raw.getInstance();
    protected CharPointer pointer;
    final long base;
    final long size;

    public CharRawIndexer(CharPointer pointer) {
        this(pointer, Index.create(pointer.limit() - pointer.position()));
    }

    public CharRawIndexer(CharPointer pointer, long... sizes) {
        this(pointer, Index.create(sizes));
    }

    public CharRawIndexer(CharPointer pointer, long[] sizes, long[] strides) {
        this(pointer, Index.create(sizes, strides));
    }

    public CharRawIndexer(CharPointer pointer, Index index) {
        super(index);
        this.pointer = pointer;
        this.base = pointer.address() + (pointer.position() * 2);
        this.size = pointer.limit() - pointer.position();
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Pointer pointer() {
        return this.pointer;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public CharIndexer reindex(Index index) {
        return new CharRawIndexer(this.pointer, index);
    }

    public char getRaw(long i) {
        return RAW.getChar(this.base + (checkIndex(i, this.size) * 2));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public char get(long i) {
        return getRaw(index(i));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer get(long i, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            c[offset + n] = getRaw(index(i) + ((long) n));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public char get(long i, long j) {
        return getRaw(index(i, j));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer get(long i, long j, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            c[offset + n] = getRaw(index(i, j) + ((long) n));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public char get(long i, long j, long k) {
        return getRaw(index(i, j, k));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public char get(long... indices) {
        return getRaw(index(indices));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer get(long[] indices, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            c[offset + n] = getRaw(index(indices) + ((long) n));
        }
        return this;
    }

    public CharIndexer putRaw(long i, char c) {
        RAW.putChar(this.base + (checkIndex(i, this.size) * 2), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, char c) {
        return putRaw(index(i), c);
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(i) + ((long) n), c[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, long j, char c) {
        putRaw(index(i, j), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, long j, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(i, j) + ((long) n), c[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, long j, long k, char c) {
        putRaw(index(i, j, k), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long[] indices, char c) {
        putRaw(index(indices), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long[] indices, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(indices) + ((long) n), c[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.pointer = null;
    }
}
