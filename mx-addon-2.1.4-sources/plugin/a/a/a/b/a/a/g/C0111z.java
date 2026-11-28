package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0022s;
import a.a.a.b.a.a.h.C0143j;
import a.a.a.b.a.a.h.C0153t;
import dev.mx.addon.Addon;
import net.minecraft.class_2828;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/z.class */
public class C0111z extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d yn;
    private final a.a.a.b.a.b.b.d yj;
    private final a.a.a.b.a.b.b.d ym;
    private final a.a.a.b.a.b.b.d yh;
    int yp;
    public static C0111z yf;
    boolean yo;
    private final a.a.a.b.a.b.b.d yg;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.d yi;
    private final a.a.a.b.a.b.b.d yl;
    private final a.a.a.b.a.b.b.f fE;
    private final a.a.a.b.a.b.b.d yk;
    public static boolean $skidonion$1947075819;

    @a.a.a.a.a.b.b
    public void rV(C0022s event) {
        double[] dArrRX;
        if (event.s()) {
            this.yp--;
            return;
        }
        if (this.yo && this.yp <= 0) {
            Addon.s.b();
            this.yo = false;
        }
        boolean z = this.j.al() == ag.nT;
        if (((ag) this.j.al()).equals(ag.nS) || z) {
            double dMethod_23318 = Bh.field_1724.method_23318() - Bh.field_1724.field_6036;
            if (dMethod_23318 <= 0.75d || dMethod_23318 > this.fE.O() || (dArrRX = rX(dMethod_23318)) == null || dArrRX.length <= 1) {
                return;
            }
            if (this.yg.u()) {
                Addon.s.a((float) rW(dMethod_23318));
                this.yo = true;
                this.yp = 2;
            }
            for (double d : dArrRX) {
                Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.field_6014, Bh.field_1724.field_6036 + d, Bh.field_1724.field_5969, false));
            }
        }
    }

    static {
        ___.___(182, C0111z.class);
        ____.___182_10(C0111z.class);
    }

    public native double[] rX(double height);

    public native double rW(double height);

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((ag) this.j.al()).name();
    }

    public C0111z() {
        super((String) rY((char) (-1870594048)), (String) rY((char) 985792513), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) rY((char) 1770848258), ag.nR));
        this.fE = bz(new a.a.a.b.a.b.b.f((String) rY((char) 1801060355), 1.0d, 0.0d, 5.0d, 0.5d));
        this.yg = bA(new a.a.a.b.a.b.b.d((String) rY((char) (-1598095356)), true, () -> {
            return this.j.al() == ag.nS || this.j.al() == ag.nT;
        }));
        this.yh = bA(new a.a.a.b.a.b.b.d((String) rY((char) 63307781), true, () -> {
            return this.j.al() == ag.nT && this.yg.u();
        }));
        this.yi = bA(new a.a.a.b.a.b.b.d((String) rY((char) (-1575419898)), true));
        this.yj = bA(new a.a.a.b.a.b.b.d((String) rY((char) (-295567353)), true));
        this.yk = bA(new a.a.a.b.a.b.b.d((String) rY((char) (-820445176)), true));
        this.yl = bA(new a.a.a.b.a.b.b.d((String) rY((char) (-163905527)), true));
        this.ym = bA(new a.a.a.b.a.b.b.d((String) rY((char) 1216020490), true));
        this.yn = bA(new a.a.a.b.a.b.b.d((String) rY((char) (-2095644661)), true));
        this.yp = 0;
        aU((String) rY((char) 1198325772));
        yf = this;
    }

    public static native void rU(float v);

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        if ((this.yn.u() && a.a.a.a.b.h.f.mF()) || ((this.ym.u() && Bh.field_1724.method_5715()) || ((this.yl.u() && a.a.a.a.b.d.b.zn()) || Bh.field_1724.method_5771() || Bh.field_1724.method_5799() || ((this.yk.u() && Addon.g.iA(Bh.field_1724)) || !Bh.field_1724.method_24828() || ((this.yi.u() && !a.a.a.a.b.d.a.V()) || (this.yj.u() && (C0143j.fj.bb() || C0153t.oo.bb()))))))) {
            rU(0.6f);
        } else {
            rU(this.fE.P());
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (bG()) {
            return;
        }
        rU(0.6f);
        Addon.s.b();
    }

    private static native Object rY(char c);
}
