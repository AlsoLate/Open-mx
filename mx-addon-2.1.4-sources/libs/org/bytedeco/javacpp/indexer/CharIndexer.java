package org.bytedeco.javacpp.indexer;

import java.nio.CharBuffer;
import org.bytedeco.javacpp.CharPointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/CharIndexer.class */
public abstract class CharIndexer extends Indexer {
    public static final int VALUE_BYTES = 2;

    public abstract char get(long j);

    public abstract CharIndexer get(long j, char[] cArr, int i, int i2);

    public abstract char get(long j, long j2);

    public abstract CharIndexer get(long j, long j2, char[] cArr, int i, int i2);

    public abstract char get(long j, long j2, long j3);

    public abstract char get(long... jArr);

    public abstract CharIndexer get(long[] jArr, char[] cArr, int i, int i2);

    public abstract CharIndexer put(long j, char c);

    public abstract CharIndexer put(long j, char[] cArr, int i, int i2);

    public abstract CharIndexer put(long j, long j2, char c);

    public abstract CharIndexer put(long j, long j2, char[] cArr, int i, int i2);

    public abstract CharIndexer put(long j, long j2, long j3, char c);

    public abstract CharIndexer put(long[] jArr, char c);

    public abstract CharIndexer put(long[] jArr, char[] cArr, int i, int i2);

    protected CharIndexer(Index index) {
        super(index);
    }

    protected CharIndexer(long[] sizes, long[] strides) {
        super(sizes, strides);
    }

    public static CharIndexer create(char[] array) {
        return new CharArrayIndexer(array);
    }

    public static CharIndexer create(CharBuffer buffer) {
        return new CharBufferIndexer(buffer);
    }

    public static CharIndexer create(CharPointer pointer) {
        return new CharRawIndexer(pointer);
    }

    public static CharIndexer create(char[] array, Index index) {
        return new CharArrayIndexer(array, index);
    }

    public static CharIndexer create(CharBuffer buffer, Index index) {
        return new CharBufferIndexer(buffer, index);
    }

    public static CharIndexer create(CharPointer pointer, Index index) {
        return new CharRawIndexer(pointer, index);
    }

    public static CharIndexer create(char[] array, long... sizes) {
        return new CharArrayIndexer(array, sizes);
    }

    public static CharIndexer create(CharBuffer buffer, long... sizes) {
        return new CharBufferIndexer(buffer, sizes);
    }

    public static CharIndexer create(CharPointer pointer, long... sizes) {
        return new CharRawIndexer(pointer, sizes);
    }

    public static CharIndexer create(char[] array, long[] sizes, long[] strides) {
        return new CharArrayIndexer(array, sizes, strides);
    }

    public static CharIndexer create(CharBuffer buffer, long[] sizes, long[] strides) {
        return new CharBufferIndexer(buffer, sizes, strides);
    }

    public static CharIndexer create(CharPointer pointer, long[] sizes, long[] strides) {
        return new CharRawIndexer(pointer, sizes, strides);
    }

    public static CharIndexer create(CharPointer pointer, long[] sizes, long[] strides, boolean direct) {
        return create(pointer, Index.create(sizes, strides), direct);
    }

    public static CharIndexer create(final CharPointer pointer, Index index, boolean direct) {
        if (direct) {
            return Raw.getInstance() != null ? new CharRawIndexer(pointer, index) : new CharBufferIndexer(pointer.asBuffer(), index);
        }
        final long position = pointer.position();
        char[] array = new char[(int) Math.min(pointer.limit() - position, 2147483647L)];
        pointer.get(array);
        return new CharArrayIndexer(array, index) { // from class: org.bytedeco.javacpp.indexer.CharIndexer.1
            @Override // org.bytedeco.javacpp.indexer.CharArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                pointer.position(position).put(this.array);
                super.release();
            }
        };
    }

    public CharIndexer get(long i, char[] c) {
        return get(i, c, 0, c.length);
    }

    public CharIndexer get(long i, long j, char[] c) {
        return get(i, j, c, 0, c.length);
    }

    public CharIndexer get(long[] indices, char[] c) {
        return get(indices, c, 0, c.length);
    }

    public CharIndexer put(long i, char... c) {
        return put(i, c, 0, c.length);
    }

    public CharIndexer put(long i, long j, char... c) {
        return put(i, j, c, 0, c.length);
    }

    public CharIndexer put(long[] indices, char... c) {
        return put(indices, c, 0, c.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... indices) {
        return get(indices);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public CharIndexer putDouble(long[] indices, double c) {
        return put(indices, (char) c);
    }
}
