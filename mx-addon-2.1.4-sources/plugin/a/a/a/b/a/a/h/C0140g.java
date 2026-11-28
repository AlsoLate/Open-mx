package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import java.util.ArrayList;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/g.class */
public class C0140g extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.f eg;
    private final a.a.a.b.a.b.b.d em;
    public final a.a.a.b.a.b.b.f ef;
    public final a.a.a.b.a.b.b.f ee;
    public static C0140g dZ;
    private final a.a.a.b.a.b.b.d af;
    final ArrayList eh;
    private final a.a.a.b.a.b.b.f dA;
    public final a.a.a.b.a.b.b.f ed;
    public final a.a.a.b.a.b.b.f cf;
    private final a.a.a.b.a.b.b.d es;
    private final a.a.a.b.a.b.b.d en;
    private final a.a.a.b.a.b.b.f er;
    private final a.a.a.b.a.b.b.d el;
    private final a.a.a.b.a.b.b.d ej;
    private final a.a.a.b.a.b.b.i ek;
    private final C0031b O;
    public final a.a.a.b.a.b.b.f cD;
    private final a.a.a.b.a.b.b.d cH;
    private final a.a.a.b.a.b.b.d bG;
    private final a.a.a.b.a.b.b.d eo;
    private final a.a.a.b.a.b.b.e eu;
    private final a.a.a.b.a.b.b.d eq;
    int cg;
    public final a.a.a.b.a.b.b.f bJ;
    private final a.a.a.b.a.b.b.d ei;
    private final a.a.a.b.a.b.b.f et;
    public final a.a.a.b.a.b.b.i ec;
    public static boolean eb;
    public static boolean ea;
    public class_243 cO;
    private final a.a.a.b.a.b.b.d ep;
    public static boolean $skidonion$760810965;

    private native boolean fP(class_243 directionVec);

    public native boolean fN(class_2338 pos, boolean rotate, int slot);

    @Override // a.a.a.b.a.b
    public void z() {
        ea = false;
    }

    private native boolean fK();

    private native boolean fM(class_2338 pos);

    private native void ci(int slot);

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (bG()) {
            return;
        }
        if (this.ek.aq(a.a.a.b.a.b.a.c.oe) && event.s()) {
            return;
        }
        if (this.ek.aq(a.a.a.b.a.b.a.c.of) && event.t()) {
            return;
        }
        if (ea) {
            eb = true;
        }
        ce();
        eb = false;
    }

    private native void ce();

    private native boolean fL(class_2338 pos, class_1657 target);

    private static /* synthetic */ class_2596 fR(class_3965 result, int id) {
        return new class_2885(class_1268.field_5808, result, id);
    }

    public native boolean fO(class_2338 pos, class_2350 side, boolean rotate, int slot);

    static {
        ___.___(49, C0140g.class);
        ____.___49_290(C0140g.class);
    }

    private native int fQ();

    @a.a.a.a.a.b.b
    public void al(a.a.a.a.a.a.aa event) {
        if (this.af.u() && fK() && this.cO != null) {
            event.g(this.cO, this.er.P(), this.et.P());
        }
    }

    public C0140g() {
        super((String) fS((char) 1943011328), a.a.a.b.a.h.eF);
        this.ec = bB(new a.a.a.b.a.b.b.i((String) fS((char) (-116391935)), aO.ok));
        this.ed = bz(new a.a.a.b.a.b.b.f((String) fS((char) (-518848510)), 50, 0, 500, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.cf = bz(new a.a.a.b.a.b.b.f((String) fS((char) 2068643843), 2, 1, 10, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.bJ = bz(new a.a.a.b.a.b.b.f((String) fS((char) 92471300), 2.0d, 0.0d, 50.0d, 1.0d, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.ee = bz(new a.a.a.b.a.b.b.f((String) fS((char) (-977600507)), 2.0d, 1.0d, 8.0d, 1.0d, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.ef = bz(new a.a.a.b.a.b.b.f((String) fS((char) 1096679430), 0.25d, 0.0d, 0.3d, 0.01d, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.eg = bz(new a.a.a.b.a.b.b.f((String) fS((char) 1875050503), 5.0d, 0.0d, 6.0d, 0.1d, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.cD = bz(new a.a.a.b.a.b.b.f((String) fS((char) (-187498488)), 8.0d, 0.0d, 8.0d, 0.1d, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.eh = new ArrayList();
        this.ei = bA(new a.a.a.b.a.b.b.d((String) fS((char) (-438566903)), true, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.ej = bA(new a.a.a.b.a.b.b.d((String) fS((char) (-549126134)), true, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.ek = bB(new a.a.a.b.a.b.b.i((String) fS((char) (-59178997)), a.a.a.b.a.b.a.c.od, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.el = bA(new a.a.a.b.a.b.b.d((String) fS((char) 1770782732), true, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.em = bA(new a.a.a.b.a.b.b.d((String) fS((char) (-1652031475)), true, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.en = bA(new a.a.a.b.a.b.b.d((String) fS((char) 407371790), true, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.eo = bA(new a.a.a.b.a.b.b.d((String) fS((char) (-424280049)), true, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) fS((char) (-1543438320)), true, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) fS((char) (-177602543)), true, () -> {
            return this.ec.al() == aO.ok;
        }));
        this.af = bA(new a.a.a.b.a.b.b.d((String) fS((char) 870973458), true, () -> {
            return this.ec.al() == aO.ol;
        }).B());
        this.ep = bA(new a.a.a.b.a.b.b.d((String) fS((char) 1899167763), false, () -> {
            return this.af.y() && this.ec.al() == aO.ol;
        }).B());
        this.eq = bA(new a.a.a.b.a.b.b.d((String) fS((char) 257753108), true, () -> {
            return this.af.y() && this.ep.y() && this.ec.al() == aO.ol;
        }));
        this.er = bz(new a.a.a.b.a.b.b.f((String) fS((char) (-865599467)), 0.3d, 0.1d, 1.0d, 0.01d, () -> {
            return this.af.y() && this.ep.y() && this.ec.al() == aO.ol;
        }));
        this.es = bA(new a.a.a.b.a.b.b.d((String) fS((char) 584515606), true, () -> {
            return this.af.y() && this.ep.y() && this.ec.al() == aO.ol;
        }));
        this.dA = bz(new a.a.a.b.a.b.b.f((String) fS((char) 1874526231), 20.0d, 0.0d, 360.0d, 0.1d, () -> {
            return this.af.y() && this.ep.y() && this.es.u() && this.ec.al() == aO.ol;
        }));
        this.et = bz(new a.a.a.b.a.b.b.f((String) fS((char) (-337575912)), 10, 0, 100, () -> {
            return this.af.y() && this.ep.y() && this.ec.al() == aO.ol;
        }));
        this.eu = bD(new a.a.a.b.a.b.b.e((String) fS((char) (-1379074023)), -1, () -> {
            return this.ec.al() == aO.ok;
        }).l((String) fS((char) 1978531866)));
        this.O = new C0031b();
        this.cO = null;
        this.cg = 0;
        aU((String) fS((char) (-63373285)));
        dZ = this;
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.eh.isEmpty()) {
            return null;
        }
        return (String) fS((char) 1625423900);
    }

    private static native Object fS(char c);
}
