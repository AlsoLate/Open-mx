package a.a.a.c.a;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.C0025v;
import a.a.a.b.a.a.f.P;
import a.a.a.b.a.a.i.Q;
import dev.mx.addon.Addon;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_2338;
import net.minecraft.class_2620;
import net.minecraft.class_3532;

/* JADX INFO: renamed from: a.a.a.c.a.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/i.class */
public class C0186i implements a.a.a.a.b.a {
    public final ConcurrentHashMap kj = new ConcurrentHashMap();
    public final ConcurrentHashMap kk = new ConcurrentHashMap();

    @a.a.a.a.a.b.b
    public void kV(C0006c event) {
        if (a.a.a.b.a.b.bG()) {
            return;
        }
        class_2620 class_2620VarO = event.o();
        if (class_2620VarO instanceof class_2620) {
            class_2620 class_2620Var = class_2620VarO;
            if (class_2620Var.method_11277() == null) {
                return;
            }
            E e = new E(class_2620Var.method_11277(), class_2620Var.method_11280(), false);
            if (e.a() != null && class_3532.method_15355((float) e.a().method_33571().method_1025(class_2620Var.method_11277().method_46558())) <= 8.0f) {
                if (Q.Vv.VS.u() && class_2620Var.method_11278() != 255) {
                    if (class_2620Var.method_11278() != 0) {
                        E e2 = (E) this.kk.get(Integer.valueOf(class_2620Var.method_11280()));
                        if (e2 != null) {
                            e2.f186a = class_2620Var.method_11277();
                            e2.d.a();
                            return;
                        } else {
                            if (a.a.a.b.a.a.c.m.xD(class_2620Var.method_11277())) {
                                return;
                            }
                            this.kk.put(Integer.valueOf(class_2620Var.method_11280()), new E(class_2620Var.method_11277(), class_2620Var.method_11280(), true));
                            return;
                        }
                    }
                    E e3 = (E) this.kk.get(Integer.valueOf(class_2620Var.method_11280()));
                    if (e3 != null && e3.f186a.equals(class_2620Var.method_11277()) && !e3.d.d(150.0d)) {
                        return;
                    }
                }
                E e4 = (E) this.kj.get(Integer.valueOf(class_2620Var.method_11280()));
                if (e4 == null || e4.f || !e4.f186a.equals(class_2620Var.method_11277())) {
                    this.kj.put(Integer.valueOf(class_2620Var.method_11280()), e);
                    Addon.e.b(a.a.a.a.a.a.H.a(class_2620Var.method_11277(), class_2620Var.method_11280(), class_2620Var.method_11278()));
                    if (!Q.Vv.VS.u() || this.kk.containsKey(Integer.valueOf(class_2620Var.method_11280())) || a.a.a.b.a.a.c.m.xD(class_2620Var.method_11277())) {
                        return;
                    }
                    this.kk.put(Integer.valueOf(class_2620Var.method_11280()), new E(class_2620Var.method_11277(), class_2620Var.method_11280(), true));
                }
            }
        }
    }

    public boolean kW(class_2338 pos) {
        return kX(pos, true);
    }

    public C0186i() {
        Addon.e.d(this);
    }

    @a.a.a.a.a.b.b
    public void kU(C0014k event) {
        this.kj.clear();
        this.kk.clear();
    }

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (a.a.a.b.a.b.bG()) {
            return;
        }
        if (Q.Vv.VS.u()) {
            Iterator it = Addon.n.kk.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                E e = (E) Addon.n.kk.get(Integer.valueOf(iIntValue));
                if (e == null || e.a() == null || Bh.field_1687.method_22347(e.f186a) || e.d.e(Math.max(Q.Vv.VU.O() * 1000.0d, e.e * Q.Vv.VT.O()))) {
                    Addon.n.kk.remove(Integer.valueOf(iIntValue));
                }
            }
        }
        for (E e2 : this.kj.values()) {
            e2.e = Math.max(P.HH(e2.f186a, false), 50.0d);
            if (a.a.a.b.a.a.c.m.xD(e2.f186a)) {
                e2.c.d(0L);
                e2.g = false;
                e2.f = true;
            } else if (Bh.field_1687.method_22347(e2.f186a)) {
                e2.c.d(0L);
                e2.g = true;
                e2.f = false;
            } else if (e2.g || !e2.d.e(e2.e * Q.Vv.VV.O())) {
                e2.c.d((long) e2.e);
            } else {
                e2.c.d(0L);
                e2.f = true;
            }
        }
    }

    public boolean kX(class_2338 pos, boolean self) {
        if (self && a.a.a.b.a.a.c.m.xg() != null && a.a.a.b.a.a.c.m.xg().equals(pos)) {
            return true;
        }
        for (E e : this.kj.values()) {
            if (e.a() != null && e.a().method_33571().method_1022(pos.method_46558()) <= 7.0d && !e.f && e.f186a.equals(pos)) {
                return true;
            }
        }
        return false;
    }
}
