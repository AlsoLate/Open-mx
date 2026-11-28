package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/OneIndex.class */
public class OneIndex extends Index {
    public OneIndex(long size) {
        super(size);
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long i) {
        return i;
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long i, long j) {
        throw new UnsupportedOperationException();
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long i, long j, long k) {
        throw new UnsupportedOperationException();
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long... indices) {
        if (indices.length == 1) {
            return indices[0];
        }
        throw new UnsupportedOperationException();
    }
}
