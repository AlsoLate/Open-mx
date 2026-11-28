package a.a.a.c.a;

import a.a.a.a.a.a.C0018o;
import a.a.a.a.a.a.C0029z;
import a.a.a.a.a.a.ab;
import dev.mx.addon.Addon;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.class_1511;
import net.minecraft.class_2824;

/* JADX INFO: renamed from: a.a.a.c.a.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/e.class */
public class C0182e extends a.a.a.c.a {
    private static final double h = 3.0d;
    private static final int g = 3;
    private static final int f = 50;
    private final ArrayDeque i = new ArrayDeque(50);
    private final Set j = new HashSet();
    private long k = 20;
    private boolean l = false;
    private int m = -1;
    private int n = -1;

    @a.a.a.a.a.b.b
    public void z(C0018o event) {
        class_1511 class_1511VarB = event.b();
        if (class_1511VarB instanceof class_1511) {
            this.j.remove(Integer.valueOf(class_1511VarB.method_5628()));
        }
    }

    @a.a.a.a.a.b.b
    public void y(C0029z event) {
        int iMethod_5628 = event.b().method_5628();
        this.n = Math.max(this.n, iMethod_5628);
        if (event.b() instanceof class_1511) {
            this.j.add(Integer.valueOf(iMethod_5628));
        }
    }

    public long C() {
        return this.k;
    }

    public Set B(int count, int minSpread, int maxOffset, int maxSize) {
        if (!this.l || this.m < 0) {
            return Collections.emptySet();
        }
        int i = this.n + maxOffset;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < count && linkedHashSet.size() < maxSize; i2++) {
            long j = ((long) this.m) + (this.k * ((long) (i2 + 1)));
            long jMax = Math.max(this.m + 1, j - ((long) minSpread));
            long jMin = Math.min(j + ((long) minSpread), i);
            long j2 = jMax;
            while (true) {
                long j3 = j2;
                if (j3 > jMin || linkedHashSet.size() >= maxSize) {
                    break;
                }
                linkedHashSet.add(Integer.valueOf((int) j3));
                j2 = j3 + 1;
            }
        }
        return linkedHashSet;
    }

    private long A(ArrayDeque deque) {
        long[] jArr = new long[deque.size()];
        int i = 0;
        Iterator it = deque.iterator();
        while (it.hasNext()) {
            int i2 = i;
            i++;
            jArr[i2] = ((Long) it.next()).longValue();
        }
        Arrays.sort(jArr);
        int length = jArr.length / 2;
        return jArr.length % 2 == 0 ? (jArr[length - 1] + jArr[length]) / 2 : jArr[length];
    }

    public void D() {
        this.i.clear();
        this.j.clear();
        this.m = -1;
        this.n = -1;
        this.k = 20L;
        this.l = false;
    }

    @a.a.a.a.a.b.b
    public void x(ab event) {
        class_2824 class_2824VarO = event.o();
        if (class_2824VarO instanceof class_2824) {
            class_2824 class_2824Var = class_2824VarO;
            if (class_2824Var.field_12871 != class_2824.field_29170) {
                return;
            }
            int i = class_2824Var.field_12870;
            if (this.j.remove(Integer.valueOf(i))) {
                if (this.m < 0) {
                    this.m = i;
                    return;
                }
                long j = i - this.m;
                this.m = i;
                if (j <= 0) {
                    return;
                }
                if (this.l && j > this.k * 3.0d && j > 100) {
                    this.i.clear();
                    this.l = false;
                    this.i.addLast(Long.valueOf(j));
                    return;
                }
                this.i.addLast(Long.valueOf(j));
                if (this.i.size() > 50) {
                    this.i.removeFirst();
                }
                if (this.i.size() >= 3) {
                    this.k = A(this.i);
                    this.l = true;
                }
            }
        }
    }

    public C0182e() {
        Addon.e.d(this);
    }
}
