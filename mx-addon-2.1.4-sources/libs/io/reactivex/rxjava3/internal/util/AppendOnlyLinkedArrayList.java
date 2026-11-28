package io.reactivex.rxjava3.internal.util;

import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.functions.BiPredicate;
import io.reactivex.rxjava3.functions.Predicate;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/util/AppendOnlyLinkedArrayList.class */
public class AppendOnlyLinkedArrayList<T> {
    final int capacity;
    final Object[] head;
    Object[] tail;
    int offset;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/util/AppendOnlyLinkedArrayList$NonThrowingPredicate.class */
    public interface NonThrowingPredicate<T> extends Predicate<T> {
        @Override // io.reactivex.rxjava3.functions.Predicate
        boolean test(T t);
    }

    public AppendOnlyLinkedArrayList(int capacity) {
        this.capacity = capacity;
        this.head = new Object[capacity + 1];
        this.tail = this.head;
    }

    public void add(T value) {
        int c = this.capacity;
        int o = this.offset;
        if (o == c) {
            Object[] next = new Object[c + 1];
            this.tail[c] = next;
            this.tail = next;
            o = 0;
        }
        this.tail[o] = value;
        this.offset = o + 1;
    }

    public void setFirst(T value) {
        this.head[0] = value;
    }

    public void forEachWhile(NonThrowingPredicate<? super T> consumer) {
        Object o;
        int c = this.capacity;
        for (Object[] a2 = this.head; a2 != null; a2 = (Object[]) a2[c]) {
            for (int i = 0; i < c && (o = a2[i]) != null; i++) {
                if (consumer.test(o)) {
                    return;
                }
            }
        }
    }

    public <U> boolean accept(Subscriber<? super U> subscriber) {
        Object o;
        int c = this.capacity;
        for (Object[] a2 = this.head; a2 != null; a2 = (Object[]) a2[c]) {
            for (int i = 0; i < c && (o = a2[i]) != null; i++) {
                if (NotificationLite.acceptFull(o, subscriber)) {
                    return true;
                }
            }
        }
        return false;
    }

    public <U> boolean accept(Observer<? super U> observer) {
        Object o;
        int c = this.capacity;
        for (Object[] a2 = this.head; a2 != null; a2 = (Object[]) a2[c]) {
            for (int i = 0; i < c && (o = a2[i]) != null; i++) {
                if (NotificationLite.acceptFull(o, observer)) {
                    return true;
                }
            }
        }
        return false;
    }

    public <S> void forEachWhile(S state, BiPredicate<? super S, ? super T> consumer) throws Throwable {
        Object[] a2 = this.head;
        int c = this.capacity;
        while (true) {
            for (int i = 0; i < c; i++) {
                Object o = a2[i];
                if (o == null || consumer.test(state, o)) {
                    return;
                }
            }
            a2 = (Object[]) a2[c];
        }
    }
}
