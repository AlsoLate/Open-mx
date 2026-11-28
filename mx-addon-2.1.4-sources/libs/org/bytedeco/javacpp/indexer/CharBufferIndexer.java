package org.bytedeco.javacpp.indexer;

import java.nio.Buffer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/CharBufferIndexer.class */
public class CharBufferIndexer extends CharIndexer {
    protected CharBuffer buffer;

    public CharBufferIndexer(CharBuffer buffer) {
        this(buffer, Index.create(buffer.limit()));
    }

    public CharBufferIndexer(CharBuffer buffer, long... sizes) {
        this(buffer, Index.create(sizes));
    }

    public CharBufferIndexer(CharBuffer buffer, long[] sizes, long[] strides) {
        this(buffer, Index.create(sizes, strides));
    }

    public CharBufferIndexer(CharBuffer buffer, Index index) {
        super(index);
        this.buffer = buffer;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Buffer buffer() {
        return this.buffer;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public CharIndexer reindex(Index index) {
        return new CharBufferIndexer(this.buffer, index);
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public char get(long i) {
        return this.buffer.get((int) index(i));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer get(long i, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            c[offset + n] = this.buffer.get(((int) index(i)) + n);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public char get(long i, long j) {
        return this.buffer.get((int) index(i, j));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer get(long i, long j, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            c[offset + n] = this.buffer.get(((int) index(i, j)) + n);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public char get(long i, long j, long k) {
        return this.buffer.get((int) index(i, j, k));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public char get(long... indices) {
        return this.buffer.get((int) index(indices));
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer get(long[] indices, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            c[offset + n] = this.buffer.get(((int) index(indices)) + n);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, char c) {
        this.buffer.put((int) index(i), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.buffer.put(((int) index(i)) + n, c[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, long j, char c) {
        this.buffer.put((int) index(i, j), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, long j, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.buffer.put(((int) index(i, j)) + n, c[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long i, long j, long k, char c) {
        this.buffer.put((int) index(i, j, k), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long[] indices, char c) {
        this.buffer.put((int) index(indices), c);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.CharIndexer
    public CharIndexer put(long[] indices, char[] c, int offset, int length) {
        for (int n = 0; n < length; n++) {
            this.buffer.put(((int) index(indices)) + n, c[offset + n]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.buffer = null;
    }
}
