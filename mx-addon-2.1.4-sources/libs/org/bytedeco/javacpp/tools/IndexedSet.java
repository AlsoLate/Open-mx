package org.bytedeco.javacpp.tools;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/IndexedSet.class */
class IndexedSet<E> extends LinkedHashMap<E, Integer> implements Iterable<E> {
    IndexedSet() {
    }

    public int index(E e) {
        Integer i = get(e);
        if (i == null) {
            Integer numValueOf = Integer.valueOf(size());
            i = numValueOf;
            put(e, numValueOf);
        }
        return i.intValue();
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        return keySet().iterator();
    }
}
