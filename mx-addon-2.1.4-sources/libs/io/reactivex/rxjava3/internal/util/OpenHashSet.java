package io.reactivex.rxjava3.internal.util;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/util/OpenHashSet.class */
public final class OpenHashSet<T> {
    private static final int INT_PHI = -1640531527;
    final float loadFactor;
    int mask;
    int size;
    int maxSize;
    T[] keys;

    public OpenHashSet() {
        this(16, 0.75f);
    }

    public OpenHashSet(int capacity) {
        this(capacity, 0.75f);
    }

    public OpenHashSet(int i, float f) {
        this.loadFactor = f;
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i);
        this.mask = iRoundToPowerOfTwo - 1;
        this.maxSize = (int) (f * iRoundToPowerOfTwo);
        this.keys = (T[]) new Object[iRoundToPowerOfTwo];
    }

    public boolean add(T value) {
        T curr;
        T[] a2 = this.keys;
        int m = this.mask;
        int pos = mix(value.hashCode()) & m;
        T curr2 = a2[pos];
        if (curr2 != null) {
            if (curr2.equals(value)) {
                return false;
            }
            do {
                pos = (pos + 1) & m;
                curr = a2[pos];
                if (curr == null) {
                }
            } while (!curr.equals(value));
            return false;
        }
        a2[pos] = value;
        int i = this.size + 1;
        this.size = i;
        if (i >= this.maxSize) {
            rehash();
            return true;
        }
        return true;
    }

    public boolean remove(T value) {
        T curr;
        T[] a2 = this.keys;
        int m = this.mask;
        int pos = mix(value.hashCode()) & m;
        T curr2 = a2[pos];
        if (curr2 == null) {
            return false;
        }
        if (curr2.equals(value)) {
            return removeEntry(pos, a2, m);
        }
        do {
            pos = (pos + 1) & m;
            curr = a2[pos];
            if (curr == null) {
                return false;
            }
        } while (!curr.equals(value));
        return removeEntry(pos, a2, m);
    }

    boolean removeEntry(int pos, T[] a2, int m) {
        T curr;
        this.size--;
        while (true) {
            int last = pos;
            while (true) {
                pos = (pos + 1) & m;
                curr = a2[pos];
                if (curr == null) {
                    a2[last] = null;
                    return true;
                }
                int slot = mix(curr.hashCode()) & m;
                if (last > pos) {
                    if (last >= slot && slot > pos) {
                        break;
                    }
                } else if (last >= slot || slot > pos) {
                    break;
                }
            }
            a2[last] = curr;
        }
    }

    void rehash() {
        T[] tArr = this.keys;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.size;
        while (true) {
            int i4 = i3;
            i3--;
            if (i4 != 0) {
                do {
                    length--;
                } while (tArr[length] == null);
                int iMix = mix(tArr[length].hashCode()) & i2;
                if (tArr2[iMix] != null) {
                    do {
                        iMix = (iMix + 1) & i2;
                    } while (tArr2[iMix] != null);
                }
                tArr2[iMix] = tArr[length];
            } else {
                this.mask = i2;
                this.maxSize = (int) (i * this.loadFactor);
                this.keys = tArr2;
                return;
            }
        }
    }

    static int mix(int x) {
        int h = x * INT_PHI;
        return h ^ (h >>> 16);
    }

    public Object[] keys() {
        return this.keys;
    }

    public int size() {
        return this.size;
    }
}
