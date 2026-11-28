package org.bytedeco.javacpp.indexer;

import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/ByteBufferIndexer.class */
public class ByteBufferIndexer extends ByteIndexer {
    protected ByteBuffer buffer;

    public ByteBufferIndexer(ByteBuffer buffer) {
        this(buffer, Index.create(buffer.limit()));
    }

    public ByteBufferIndexer(ByteBuffer buffer, long... sizes) {
        this(buffer, Index.create(sizes));
    }

    public ByteBufferIndexer(ByteBuffer buffer, long[] sizes, long[] strides) {
        this(buffer, Index.create(sizes, strides));
    }

    public ByteBufferIndexer(ByteBuffer buffer, Index index) {
        super(index);
        this.buffer = buffer;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Buffer buffer() {
        return this.buffer;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ByteIndexer reindex(Index index) {
        return new ByteBufferIndexer(this.buffer, index);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i) {
        return this.buffer.get((int) index(i));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long i, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = this.buffer.get(((int) index(i)) + n);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i, long j) {
        return this.buffer.get((int) index(i, j));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long i, long j, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = this.buffer.get(((int) index(i, j)) + n);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i, long j, long k) {
        return this.buffer.get((int) index(i, j, k));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long... indices) {
        return this.buffer.get((int) index(indices));
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long[] indices, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = this.buffer.get(((int) index(indices)) + n);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, byte b) {
        this.buffer.put((int) index(i), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.buffer.put(((int) index(i)) + n, b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, byte b) {
        this.buffer.put((int) index(i, j), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.buffer.put(((int) index(i, j)) + n, b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, long k, byte b) {
        this.buffer.put((int) index(i, j, k), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long[] indices, byte b) {
        this.buffer.put((int) index(indices), b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long[] indices, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.buffer.put(((int) index(indices)) + n, b[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte getByte(long i) {
        return this.buffer.get((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putByte(long i, byte b) {
        this.buffer.put((int) i, b);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public short getShort(long i) {
        return this.buffer.getShort((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putShort(long i, short s) {
        this.buffer.putShort((int) i, s);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public int getInt(long i) {
        return this.buffer.getInt((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putInt(long i, int j) {
        this.buffer.putInt((int) i, j);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public long getLong(long i) {
        return this.buffer.getLong((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putLong(long i, long j) {
        this.buffer.putLong((int) i, j);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public float getFloat(long i) {
        return this.buffer.getFloat((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putFloat(long i, float f) {
        this.buffer.putFloat((int) i, f);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public double getDouble(long i) {
        return this.buffer.getDouble((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putDouble(long i, double d) {
        this.buffer.putDouble((int) i, d);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public char getChar(long i) {
        return this.buffer.getChar((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putChar(long i, char c) {
        this.buffer.putChar((int) i, c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.buffer = null;
    }
}
