package a.a.a.c.a;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.ae;
import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.b.C0055o;
import a.a.a.b.a.a.h.C0123ak;
import a.a.a.b.a.a.i.L;
import dev.mx.addon.Addon;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Iterator;
import net.minecraft.class_2761;
import net.minecraft.class_2824;
import net.minecraft.class_2868;
import net.minecraft.class_2879;
import net.minecraft.class_7438;
import net.minecraft.class_7439;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/H.class */
public class H implements a.a.a.a.b.a {
    int kN;
    private long UQ;
    private float US;
    private long UR;
    public final C0031b UM = new C0031b();
    public int UN = -1;
    private final ArrayDeque UO = new ArrayDeque(20);
    boolean UP = true;

    @a.a.a.a.a.b.b
    public void IB(ae event) {
        this.UN = -1;
    }

    @a.a.a.a.a.b.b(c = 999)
    public void t(C0006c event) {
        if (event.o() instanceof class_2761) {
            if (this.UQ != 0) {
                this.UR = System.currentTimeMillis() - this.UQ;
                if (this.UO.size() > 20) {
                    this.UO.poll();
                }
                this.UO.add(Float.valueOf(20.0f * (1000.0f / this.UR)));
                float fA = 0.0f;
                Iterator it = this.UO.iterator();
                while (it.hasNext()) {
                    fA += C0030a.a(((Float) it.next()).floatValue(), 0.0f, 20.0f);
                }
                this.US = fA / this.UO.size();
            }
            this.UQ = System.currentTimeMillis();
        }
    }

    public void am() {
        if (Bh.field_1724 == null) {
            this.UM.a();
        }
        if (this.UP && Bh.field_1687 != null) {
            L.RN.GC();
            C0055o.rN = false;
            Addon.j.bs();
            this.UP = false;
            return;
        }
        if (this.UP || Bh.field_1687 != null) {
            return;
        }
        Addon.b();
        Addon.j.bt();
        this.UP = true;
    }

    @a.a.a.a.a.b.b
    public void C(Q event) {
        class_2868 class_2868VarO = event.o();
        if (class_2868VarO instanceof class_2868) {
            int iMethod_12442 = class_2868VarO.method_12442();
            if (a.a.a.b.a.a.i.Q.Vv.VE.u() && iMethod_12442 == this.UN) {
                event.p();
            } else {
                this.UN = iMethod_12442;
            }
        }
    }

    public float ID() {
        return Hx(20.0f * (this.UR / 1000.0f));
    }

    @a.a.a.a.a.b.b
    private void GE(C0006c event) {
        if (Bh.field_1724 == null || Bh.field_1687 == null) {
            return;
        }
        class_7439 class_7439VarO = event.o();
        if (class_7439VarO instanceof class_7439) {
            class_7439 class_7439Var = class_7439VarO;
            if (class_7439Var.comp_763() != null) {
                class_7439Var.comp_763().getString();
                return;
            }
            return;
        }
        class_7438 class_7438VarO = event.o();
        if (class_7438VarO instanceof class_7438) {
            class_7438 class_7438Var = class_7438VarO;
            if (class_7438Var.comp_1103() != null) {
                class_7438Var.comp_1103().getString();
            }
        }
    }

    public float IC() {
        return Hx(this.US);
    }

    public float IE() {
        return IC() / 20.0f;
    }

    public static float Hx(double value) {
        return new BigDecimal(value).setScale(2, RoundingMode.HALF_UP).floatValue();
    }

    @a.a.a.a.a.b.b(c = -200)
    public void la(Q event) {
        if (!a.a.a.b.a.a.i.Q.Vv.Vw.u() || event.q()) {
            return;
        }
        class_2824 class_2824VarO = event.o();
        if ((class_2824VarO instanceof class_2879) || ((class_2824VarO instanceof class_2824) && C0123ak.BZ(class_2824VarO) == class_2824.class_5907.field_29172)) {
            Bh.field_1724.method_7350();
            return;
        }
        if (class_2824VarO instanceof class_2868) {
            class_2868 class_2868Var = (class_2868) class_2824VarO;
            if (this.kN != class_2868Var.method_12442()) {
                this.kN = class_2868Var.method_12442();
                Bh.field_1724.method_7350();
            }
        }
    }

    public H() {
        Addon.e.d(this);
    }
}
