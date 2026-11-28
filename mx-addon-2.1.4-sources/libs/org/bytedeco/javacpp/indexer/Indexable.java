package org.bytedeco.javacpp.indexer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/indexer/Indexable.class */
public interface Indexable {
    <I extends Indexer> I createIndexer(boolean z);
}
