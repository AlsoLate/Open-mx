package org.bytedeco.javacpp.indexer;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/ByteRawIndexer.class */
public class ByteRawIndexer extends ByteIndexer {
    protected static final Raw RAW = Raw.getInstance();
    protected BytePointer pointer;
    final long base;
    final long size;

    public ByteRawIndexer(BytePointer pointer) {
        this(pointer, Index.create(pointer.limit() - pointer.position()));
    }

    public ByteRawIndexer(BytePointer pointer, long... sizes) {
        this(pointer, sizes, strides(sizes));
    }

    public ByteRawIndexer(BytePointer pointer, long[] sizes, long[] strides) {
        this(pointer, Index.create(sizes, strides));
    }

    public ByteRawIndexer(BytePointer pointer, Index index) {
        super(index);
        this.pointer = pointer;
        this.base = pointer.address() + pointer.position();
        this.size = pointer.limit() - pointer.position();
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Pointer pointer() {
        return this.pointer;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ByteIndexer reindex(Index index) {
        return new ByteRawIndexer(this.pointer, index);
    }

    public byte getRaw(long i) {
        return RAW.getByte(this.base + checkIndex(i, this.size));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i) {
        return getRaw(index(i));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long i, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = getRaw(index(i) + ((long) n));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i, long j) {
        return getRaw(index(i, j));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long i, long j, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = getRaw(index(i, j) + ((long) n));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i, long j, long k) {
        return getRaw(index(i, j, k));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long... indices) {
        return getRaw(index(indices));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long[] indices, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = getRaw(index(indices) + ((long) n));
        }
        return this;
    }

    public ByteIndexer putRaw(long i, byte b) {
        RAW.putByte(this.base + checkIndex(i, this.size), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, byte b) {
        return putRaw(index(i), b);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(i) + ((long) n), b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, byte b) {
        putRaw(index(i, j), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(i, j) + ((long) n), b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, long k, byte b) {
        putRaw(index(i, j, k), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long[] indices, byte b) {
        putRaw(index(indices), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long[] indices, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            putRaw(index(indices) + ((long) n), b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte getByte(long i) {
        return RAW.getByte(this.base + checkIndex(i, this.size - 1));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putByte(long i, byte b) {
        RAW.putByte(this.base + checkIndex(i, this.size - 1), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public short getShort(long i) {
        return RAW.getShort(this.base + checkIndex(i, this.size - 1));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putShort(long i, short s) {
        RAW.putShort(this.base + checkIndex(i, this.size - 1), s);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public int getInt(long i) {
        return RAW.getInt(this.base + checkIndex(i, this.size - 3));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putInt(long i, int j) {
        RAW.putInt(this.base + checkIndex(i, this.size - 3), j);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public long getLong(long i) {
        return RAW.getLong(this.base + checkIndex(i, this.size - 7));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putLong(long i, long j) {
        RAW.putLong(this.base + checkIndex(i, this.size - 7), j);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public float getFloat(long i) {
        return RAW.getFloat(this.base + checkIndex(i, this.size - 3));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putFloat(long i, float f) {
        RAW.putFloat(this.base + checkIndex(i, this.size - 3), f);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public double getDouble(long i) {
        return RAW.getDouble(this.base + checkIndex(i, this.size - 7));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putDouble(long i, double d) {
        RAW.putDouble(this.base + checkIndex(i, this.size - 7), d);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public char getChar(long i) {
        return RAW.getChar(this.base + checkIndex(i, this.size - 1));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putChar(long i, char c) {
        RAW.putChar(this.base + checkIndex(i, this.size - 1), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.pointer = null;
    }
}
