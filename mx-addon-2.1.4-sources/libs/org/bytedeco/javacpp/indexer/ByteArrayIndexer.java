package org.bytedeco.javacpp.indexer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/ByteArrayIndexer.class */
public class ByteArrayIndexer extends ByteIndexer {
    protected static final Raw RAW = Raw.getInstance();
    protected ByteBuffer buffer;
    protected byte[] array;

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ Indexer putDouble(long[] jArr, double d) {
        return super.putDouble(jArr, d);
    }

    public ByteArrayIndexer(byte[] array) {
        this(array, Index.create(array.length));
    }

    public ByteArrayIndexer(byte[] array, long... sizes) {
        this(array, Index.create(sizes));
    }

    public ByteArrayIndexer(byte[] array, long[] sizes, long[] strides) {
        this(array, Index.create(sizes, strides));
    }

    public ByteArrayIndexer(byte[] array, Index index) {
        super(index);
        this.array = array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public byte[] array() {
        return this.array;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ByteIndexer reindex(Index index) {
        return new ByteArrayIndexer(this.array, index);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i) {
        return this.array[(int) index(i)];
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long i, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = this.array[((int) index(i)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i, long j) {
        return this.array[(int) index(i, j)];
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long i, long j, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = this.array[((int) index(i, j)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long i, long j, long k) {
        return this.array[(int) index(i, j, k)];
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long... indices) {
        return this.array[(int) index(indices)];
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer get(long[] indices, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            b[offset + n] = this.array[((int) index(indices)) + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, byte b) {
        this.array[(int) index(i)] = b;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i)) + n] = b[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, byte b) {
        this.array[(int) index(i, j)] = b;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(i, j)) + n] = b[offset + n];
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long i, long j, long k, byte b) {
        this.array[(int) index(i, j, k)] = b;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long[] indices, byte b) {
        this.array[(int) index(indices)] = b;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer put(long[] indices, byte[] b, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.array[((int) index(indices)) + n] = b[offset + n];
        }
        return this;
    }

    ByteBuffer getBuffer() {
        if (this.buffer == null) {
            this.buffer = ByteBuffer.wrap(this.array).order(ByteOrder.nativeOrder());
        }
        return this.buffer;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte getByte(long i) {
        return this.array[(int) i];
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putByte(long i, byte b) {
        this.array[(int) i] = b;
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public short getShort(long i) {
        if (RAW != null) {
            return RAW.getShort(this.array, checkIndex(i, this.array.length - 1));
        }
        return getBuffer().getShort((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putShort(long i, short s) {
        if (RAW != null) {
            RAW.putShort(this.array, checkIndex(i, this.array.length - 1), s);
        } else {
            getBuffer().putShort((int) i, s);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public int getInt(long i) {
        if (RAW != null) {
            return RAW.getInt(this.array, checkIndex(i, this.array.length - 3));
        }
        return getBuffer().getInt((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putInt(long i, int j) {
        if (RAW != null) {
            RAW.putInt(this.array, checkIndex(i, this.array.length - 3), j);
        } else {
            getBuffer().putInt((int) i, j);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public long getLong(long i) {
        if (RAW != null) {
            return RAW.getLong(this.array, checkIndex(i, this.array.length - 7));
        }
        return getBuffer().getLong((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putLong(long i, long j) {
        if (RAW != null) {
            RAW.putLong(this.array, checkIndex(i, this.array.length - 7), j);
        } else {
            getBuffer().putLong((int) i, j);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public float getFloat(long i) {
        if (RAW != null) {
            return RAW.getFloat(this.array, checkIndex(i, this.array.length - 3));
        }
        return getBuffer().getFloat((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putFloat(long i, float f) {
        if (RAW != null) {
            RAW.putFloat(this.array, checkIndex(i, this.array.length - 3), f);
        } else {
            getBuffer().putFloat((int) i, f);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public double getDouble(long i) {
        if (RAW != null) {
            return RAW.getDouble(this.array, checkIndex(i, this.array.length - 7));
        }
        return getBuffer().getDouble((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putDouble(long i, double d) {
        if (RAW != null) {
            RAW.putDouble(this.array, checkIndex(i, this.array.length - 7), d);
        } else {
            getBuffer().putDouble((int) i, d);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public char getChar(long i) {
        if (RAW != null) {
            return RAW.getChar(this.array, checkIndex(i, this.array.length - 1));
        }
        return getBuffer().getChar((int) i);
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public ByteIndexer putChar(long i, char c) {
        if (RAW != null) {
            RAW.putChar(this.array, checkIndex(i, this.array.length - 1), c);
        } else {
            getBuffer().putChar((int) i, c);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.array = null;
    }
}
