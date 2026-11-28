package io.reactivex.rxjava3.internal.operators.mixed;

import a.a.a.a.a.a.G;
import io.reactivex.rxjava3.core.CompletableObserver;
import io.reactivex.rxjava3.core.CompletableSource;
import io.reactivex.rxjava3.core.MaybeSource;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.core.SingleSource;
import io.reactivex.rxjava3.exceptions.Exceptions;
import io.reactivex.rxjava3.functions.Function;
import io.reactivex.rxjava3.functions.Supplier;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeToObservable;
import io.reactivex.rxjava3.internal.operators.single.SingleToObservable;
import java.util.Objects;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/operators/mixed/ScalarXMapZHelper.class */
final class ScalarXMapZHelper {
    private ScalarXMapZHelper() {
        throw new IllegalStateException("No instances!");
    }

    static <T> boolean tryAsCompletable(Object obj, Function<? super T, ? extends CompletableSource> function, CompletableObserver completableObserver) {
        if (obj instanceof Supplier) {
            CompletableSource completableSource = null;
            try {
                G g = (T) ((Supplier) obj).get();
                if (g != null) {
                    completableSource = (CompletableSource) Objects.requireNonNull(function.apply(g), "The mapper returned a null CompletableSource");
                }
                if (completableSource == null) {
                    EmptyDisposable.complete(completableObserver);
                    return true;
                }
                completableSource.subscribe(completableObserver);
                return true;
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                EmptyDisposable.error(th, completableObserver);
                return true;
            }
        }
        return false;
    }

    static <T, R> boolean tryAsMaybe(Object obj, Function<? super T, ? extends MaybeSource<? extends R>> function, Observer<? super R> observer) {
        if (obj instanceof Supplier) {
            MaybeSource maybeSource = null;
            try {
                G g = (T) ((Supplier) obj).get();
                if (g != null) {
                    maybeSource = (MaybeSource) Objects.requireNonNull(function.apply(g), "The mapper returned a null MaybeSource");
                }
                if (maybeSource == null) {
                    EmptyDisposable.complete(observer);
                    return true;
                }
                maybeSource.subscribe(MaybeToObservable.create(observer));
                return true;
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                EmptyDisposable.error(th, observer);
                return true;
            }
        }
        return false;
    }

    static <T, R> boolean tryAsSingle(Object obj, Function<? super T, ? extends SingleSource<? extends R>> function, Observer<? super R> observer) {
        if (obj instanceof Supplier) {
            SingleSource singleSource = null;
            try {
                G g = (T) ((Supplier) obj).get();
                if (g != null) {
                    singleSource = (SingleSource) Objects.requireNonNull(function.apply(g), "The mapper returned a null SingleSource");
                }
                if (singleSource == null) {
                    EmptyDisposable.complete(observer);
                    return true;
                }
                singleSource.subscribe(SingleToObservable.create(observer));
                return true;
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                EmptyDisposable.error(th, observer);
                return true;
            }
        }
        return false;
    }
}
