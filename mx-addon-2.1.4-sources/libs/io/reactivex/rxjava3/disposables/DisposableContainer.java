package io.reactivex.rxjava3.disposables;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/disposables/DisposableContainer.class */
public interface DisposableContainer {
    boolean add(Disposable d);

    boolean remove(Disposable d);

    boolean delete(Disposable d);
}
