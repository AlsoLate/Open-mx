package io.reactivex.rxjava3.observers;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.annotations.Nullable;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.functions.Predicate;
import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.internal.util.VolatileSizeArrayList;
import io.reactivex.rxjava3.observers.BaseTestConsumer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/observers/BaseTestConsumer.class */
public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>> {
    protected long completions;
    protected Thread lastThread;
    protected boolean checkSubscriptionOnce;
    protected CharSequence tag;
    protected boolean timeout;
    protected final List<T> values = new VolatileSizeArrayList();
    protected final List<Throwable> errors = new VolatileSizeArrayList();
    protected final CountDownLatch done = new CountDownLatch(1);

    @NonNull
    protected abstract U assertSubscribed();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean isDisposed();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void dispose();

    @NonNull
    public final List<T> values() {
        return this.values;
    }

    @NonNull
    protected final AssertionError fail(@NonNull String message) {
        StringBuilder b = new StringBuilder(64 + message.length());
        b.append(message);
        b.append(" (").append("latch = ").append(this.done.getCount()).append(", ").append("values = ").append(this.values.size()).append(", ").append("errors = ").append(this.errors.size()).append(", ").append("completions = ").append(this.completions);
        if (this.timeout) {
            b.append(", timeout!");
        }
        if (isDisposed()) {
            b.append(", disposed!");
        }
        CharSequence tag = this.tag;
        if (tag != null) {
            b.append(", tag = ").append(tag);
        }
        b.append(')');
        AssertionError ae = new AssertionError(b.toString());
        if (!this.errors.isEmpty()) {
            if (this.errors.size() == 1) {
                ae.initCause(this.errors.get(0));
            } else {
                CompositeException ce = new CompositeException(this.errors);
                ae.initCause(ce);
            }
        }
        return ae;
    }

    @NonNull
    public final U await() throws InterruptedException {
        if (this.done.getCount() == 0) {
            return this;
        }
        this.done.await();
        return this;
    }

    public final boolean await(long time, @NonNull TimeUnit unit) throws InterruptedException {
        boolean d = this.done.getCount() == 0 || this.done.await(time, unit);
        this.timeout = !d;
        return d;
    }

    @NonNull
    public final U assertComplete() {
        long c = this.completions;
        if (c == 0) {
            throw fail("Not completed");
        }
        if (c > 1) {
            throw fail("Multiple completions: " + c);
        }
        return this;
    }

    @NonNull
    public final U assertNotComplete() {
        long c = this.completions;
        if (c == 1) {
            throw fail("Completed!");
        }
        if (c > 1) {
            throw fail("Multiple completions: " + c);
        }
        return this;
    }

    @NonNull
    public final U assertNoErrors() {
        int s = this.errors.size();
        if (s != 0) {
            throw fail("Error(s) present: " + this.errors);
        }
        return this;
    }

    @NonNull
    public final U assertError(@NonNull Throwable th) {
        return (U) assertError(Functions.equalsWith(th), true);
    }

    @NonNull
    public final U assertError(@NonNull Class<? extends Throwable> cls) {
        return (U) assertError(Functions.isInstanceOf(cls), true);
    }

    @NonNull
    public final U assertError(@NonNull Predicate<Throwable> predicate) {
        return (U) assertError(predicate, false);
    }

    @NonNull
    private U assertError(@NonNull Predicate<Throwable> errorPredicate, boolean exact) {
        int s = this.errors.size();
        if (s == 0) {
            throw fail("No errors");
        }
        boolean found = false;
        for (Throwable e : this.errors) {
            try {
                if (errorPredicate.test(e)) {
                    found = true;
                    break;
                }
            } catch (Throwable ex) {
                throw ExceptionHelper.wrapOrThrow(ex);
            }
        }
        if (found) {
            if (s != 1) {
                if (exact) {
                    throw fail("Error present but other errors as well");
                }
                throw fail("One error passed the predicate but other errors are present as well");
            }
            return this;
        }
        if (exact) {
            throw fail("Error not present");
        }
        throw fail("No error(s) passed the predicate");
    }

    @NonNull
    public final U assertValue(@NonNull T value) {
        int s = this.values.size();
        if (s != 1) {
            throw fail("\nexpected: " + valueAndClass(value) + "\ngot: " + this.values);
        }
        T v = this.values.get(0);
        if (!Objects.equals(value, v)) {
            throw fail("\nexpected: " + valueAndClass(value) + "\ngot: " + valueAndClass(v));
        }
        return this;
    }

    @NonNull
    public final U assertValue(@NonNull Predicate<T> valuePredicate) {
        assertValueAt(0, (Predicate) valuePredicate);
        if (this.values.size() > 1) {
            throw fail("The first value passed the predicate but this consumer received more than one value");
        }
        return this;
    }

    @NonNull
    public final U assertValueAt(int index, @NonNull T value) {
        int s = this.values.size();
        if (s == 0) {
            throw fail("No values");
        }
        if (index < 0 || index >= s) {
            throw fail("Index " + index + " is out of range [0, " + s + ")");
        }
        T v = this.values.get(index);
        if (!Objects.equals(value, v)) {
            throw fail("\nexpected: " + valueAndClass(value) + "\ngot: " + valueAndClass(v) + "; Value at position " + index + " differ");
        }
        return this;
    }

    @NonNull
    public final U assertValueAt(int index, @NonNull Predicate<T> valuePredicate) {
        int s = this.values.size();
        if (s == 0) {
            throw fail("No values");
        }
        if (index < 0 || index >= s) {
            throw fail("Index " + index + " is out of range [0, " + s + ")");
        }
        boolean found = false;
        T v = this.values.get(index);
        try {
            if (valuePredicate.test(v)) {
                found = true;
            }
            if (!found) {
                throw fail("Value " + valueAndClass(v) + " at position " + index + " did not pass the predicate");
            }
            return this;
        } catch (Throwable ex) {
            throw ExceptionHelper.wrapOrThrow(ex);
        }
    }

    @NonNull
    public static String valueAndClass(@Nullable Object o) {
        if (o != null) {
            return o + " (class: " + o.getClass().getSimpleName() + ")";
        }
        return "null";
    }

    @NonNull
    public final U assertValueCount(int count) {
        int s = this.values.size();
        if (s != count) {
            throw fail("\nexpected: " + count + "\ngot: " + s + "; Value counts differ");
        }
        return this;
    }

    @NonNull
    public final U assertNoValues() {
        return (U) assertValueCount(0);
    }

    @SafeVarargs
    @NonNull
    public final U assertValues(@NonNull T... values) {
        int s = this.values.size();
        if (s != values.length) {
            throw fail("\nexpected: " + values.length + " " + Arrays.toString(values) + "\ngot: " + s + " " + this.values + "; Value count differs");
        }
        for (int i = 0; i < s; i++) {
            T v = this.values.get(i);
            T u = values[i];
            if (!Objects.equals(u, v)) {
                throw fail("\nexpected: " + valueAndClass(u) + "\ngot: " + valueAndClass(v) + "; Value at position " + i + " differ");
            }
        }
        return this;
    }

    @SafeVarargs
    @NonNull
    public final U assertValuesOnly(@NonNull T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertNoErrors().assertNotComplete();
    }

    @NonNull
    public final U assertValueSequence(@NonNull Iterable<? extends T> sequence) {
        boolean expectedNext;
        boolean actualNext;
        int i = 0;
        Iterator<T> actualIterator = this.values.iterator();
        Iterator<? extends T> expectedIterator = sequence.iterator();
        while (true) {
            expectedNext = expectedIterator.hasNext();
            actualNext = actualIterator.hasNext();
            if (!actualNext || !expectedNext) {
                break;
            }
            T u = expectedIterator.next();
            T v = actualIterator.next();
            if (!Objects.equals(u, v)) {
                throw fail("\nexpected: " + valueAndClass(u) + "\ngot: " + valueAndClass(v) + "; Value at position " + i + " differ");
            }
            i++;
        }
        if (actualNext) {
            throw fail("More values received than expected (" + i + ")");
        }
        if (expectedNext) {
            throw fail("Fewer values received than expected (" + i + ")");
        }
        return this;
    }

    @SafeVarargs
    @NonNull
    public final U assertResult(@NonNull T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertNoErrors().assertComplete();
    }

    @SafeVarargs
    @NonNull
    public final U assertFailure(@NonNull Class<? extends Throwable> cls, @NonNull T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertError(cls).assertNotComplete();
    }

    @NonNull
    public final U awaitDone(long time, @NonNull TimeUnit unit) {
        try {
            if (!this.done.await(time, unit)) {
                this.timeout = true;
                dispose();
            }
            return this;
        } catch (InterruptedException ex) {
            dispose();
            throw ExceptionHelper.wrapOrThrow(ex);
        }
    }

    @NonNull
    public final U assertEmpty() {
        return (U) assertSubscribed().assertNoValues().assertNoErrors().assertNotComplete();
    }

    @NonNull
    public final U withTag(@Nullable CharSequence tag) {
        this.tag = tag;
        return this;
    }

    @NonNull
    public final U awaitCount(int atLeast) {
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < 5000) {
            if (this.done.getCount() != 0 && this.values.size() < atLeast) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }
            } else {
                return this;
            }
        }
        this.timeout = true;
        return this;
    }
}
