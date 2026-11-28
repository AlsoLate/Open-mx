package a.a.a.b.a.a.a;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_2596;
import net.minecraft.class_2886;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/t.class */
public class t extends a.a.a.b.a.b {
    private final C0031b oj;
    private boolean wa;
    private final a.a.a.b.a.b.b.i j;
    private int Jj;
    private final a.a.a.b.a.b.b.d vN;
    private final a.a.a.b.a.b.b.f Ox;
    private final a.a.a.b.a.b.b.f Jg;
    private final a.a.a.b.a.b.b.f cy;
    private final a.a.a.b.a.b.b.d vL;
    private double Oz;
    private boolean vZ;
    private q Oy;
    private final a.a.a.b.a.b.b.f Ov;
    private final a.a.a.b.a.b.b.f oa;
    private final a.a.a.b.a.b.b.d vM;
    private final a.a.a.b.a.b.b.f Ow;
    private final a.a.a.b.a.b.b.d cH;
    public static t Ou;
    public static boolean $skidonion$948528434;

    private native void qu(double x, double y, double z);

    private native void qw();

    private static /* synthetic */ class_2596 El(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    private native void Ej(double x, double targetY, double z);

    @Override // a.a.a.b.a.b
    public void z() {
        if (this.wa && a.a.a.b.a.a.c.g.kn != null && !a.a.a.b.a.a.c.g.kn.bb()) {
            a.a.a.b.a.a.c.g.kn.bk();
        }
        this.wa = false;
        qw();
        this.Oy = q.jm;
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.j.aq(a.b)) {
            return this.Oy.name();
        }
        return null;
    }

    private native void Eh(class_1297 target);

    public static native boolean mN();

    private native void qv();

    private native void Ei(class_1297 target);

    @Override // a.a.a.b.a.b
    public void v() {
        this.vZ = false;
        this.Jj = -1;
        this.Oy = q.jm;
        if (this.vN.u() && a.a.a.b.a.a.c.g.kn != null && a.a.a.b.a.a.c.g.kn.bb()) {
            a.a.a.b.a.a.c.g.kn.bl();
            this.wa = true;
        }
    }

    private native int nf();

    private static /* synthetic */ class_2596 Em(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    private native void qp(class_1297 target);

    private native void Eg(class_1297 target);

    static {
        ___.___(356, t.class);
        ____.___356_170(t.class);
    }

    private native boolean Ek();

    private native class_1297 qx();

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (event.s() || bG() || Bh.method_1562() == null) {
            return;
        }
        class_1297 class_1297VarQx = qx();
        if (class_1297VarQx == null) {
            qw();
            return;
        }
        if (this.vL.u()) {
            qv();
        }
        if (this.j.aq(a.b)) {
            Eh(class_1297VarQx);
        } else {
            Eg(class_1297VarQx);
        }
    }

    public t() {
        super((String) En((char) 2101084161), (String) En((char) 578289666), a.a.a.b.a.h.eL);
        this.j = bB(new a.a.a.b.a.b.b.i((String) En((char) 1486028803), a.f69a)).l((String) En((char) (-253886460)));
        this.cy = bz(new a.a.a.b.a.b.b.f((String) En((char) 1055260677), 6.0d, 1.0d, 20.0d, 0.1d));
        this.oa = bz(new a.a.a.b.a.b.b.f((String) En((char) 1476329478), -70.0d, -500.0d, 320.0d, 1.0d)).l((String) En((char) (-417660921)));
        this.Jg = bz(new a.a.a.b.a.b.b.f((String) En((char) 1301413896), 1.0d, 1.0d, 20.0d, 1.0d)).l((String) En((char) (-421265399)));
        this.Ov = bz(new a.a.a.b.a.b.b.f((String) En((char) 822476810), 10, 1, 100, () -> {
            return this.j.aq(a.b);
        })).l((String) En((char) (-839254005)));
        this.Ow = bz(new a.a.a.b.a.b.b.f((String) En((char) 2049900556), 3.0d, 1.0d, 50.0d, 0.1d, () -> {
            return this.j.aq(a.b);
        })).l((String) En((char) (-1872494579)));
        this.Ox = bz(new a.a.a.b.a.b.b.f((String) En((char) 1099104270), 300.0d, 0.0d, 2000.0d, 10.0d, () -> {
            return this.j.aq(a.b);
        })).X((String) En((char) 521404431)).l((String) En((char) (-1609826288)));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) En((char) (-161349615)), false, () -> {
            return this.j.aq(a.b);
        })).l((String) En((char) 1579810834));
        this.vL = bA(new a.a.a.b.a.b.b.d((String) En((char) 1997471763), true));
        this.vM = bA(new a.a.a.b.a.b.b.d((String) En((char) 293666836), false));
        this.vN = bA(new a.a.a.b.a.b.b.d((String) En((char) (-381222891)), true));
        this.Jj = -1;
        this.vZ = false;
        this.wa = false;
        this.Oy = q.jm;
        this.oj = new C0031b();
        aU((String) En((char) 762970134));
        Ou = this;
    }

    private static native Object En(char c);
}
