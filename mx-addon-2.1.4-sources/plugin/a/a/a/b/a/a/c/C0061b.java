package a.a.a.b.a.a.c;

import a.a.a.a.a.a.C0020q;
import a.a.a.a.a.a.U;
import a.a.a.a.a.a.W;
import net.minecraft.class_4587;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.c.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/b.class */
public class C0061b extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f ae;
    private double al;
    private float ah;
    private final a.a.a.b.a.b.b.f ad;
    private float ar;
    public static C0061b ac;
    private float ai;
    private double ak;
    private double am;
    private float ag;
    private final a.a.a.b.a.b.b.d af;
    private double ap;
    private double ao;
    private float aj;
    private float aq;
    private double an;
    public static boolean $skidonion$784281558;

    public native float Q();

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.af.u() && Bh.field_1765 != null && Bh.field_1765.method_17784() != null) {
            float[] fArrCF = a.a.a.c.a.x.CF(Bh.field_1765.method_17784());
            this.aq = fArrCF[0];
            this.ar = fArrCF[1];
        }
        if (a.a.a.a.b.h.f.mB()) {
            double[] dArrAa = a.a.a.a.b.d.a.aa(this.ad.O());
            this.an = this.ak;
            this.ao = this.al;
            this.ap = this.am;
            this.ak += dArrAa[0];
            this.am += dArrAa[1];
            if (Bh.field_1690.field_1903.method_1434()) {
                this.al += this.ae.O();
            }
            if (Bh.field_1690.field_1832.method_1434()) {
                this.al -= this.ae.O();
            }
        }
    }

    public C0061b() {
        super((String) V((char) (-568393728)), a.a.a.b.a.h.eJ);
        this.ad = bz(new a.a.a.b.a.b.b.f((String) V((char) (-1496317951)), 1.0d, 0.0d, 3.0d));
        this.ae = bz(new a.a.a.b.a.b.b.f((String) V((char) 1177944066), 0.42d, 0.0d, 3.0d));
        this.af = bA(new a.a.a.b.a.b.b.d((String) V((char) (-1387724797)), true));
        aU((String) V((char) 1883045892));
        ac = this;
    }

    private native float N();

    static {
        ___.___(21, C0061b.class);
        ____.___21_40(C0061b.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        this.ai = this.ag;
        this.aj = this.ah;
        this.ag = N();
        this.ah = O();
    }

    public native double S();

    public native double T();

    @a.a.a.a.a.b.b(c = 200)
    public void L(W event) {
        if (a.a.a.a.b.h.f.mB() || event.f()) {
            return;
        }
        event.h(this.aq);
        event.i(this.ar);
    }

    public native float R();

    private native float O();

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            bl();
            return;
        }
        this.aq = N();
        this.ar = O();
        this.ah = O();
        this.ag = N();
        this.aj = this.ah;
        this.ai = this.ag;
        this.ak = Bh.field_1724.method_23317();
        this.al = Bh.field_1724.method_23318() + ((double) Bh.field_1724.method_18381(Bh.field_1724.method_18376()));
        this.am = Bh.field_1724.method_23321();
        this.an = this.ak;
        this.ao = this.al;
        this.ap = this.am;
    }

    @a.a.a.a.a.b.b
    public void P(C0020q event) {
        if (Bh.field_1724 == null) {
            return;
        }
        double[] dArrAa = a.a.a.a.b.d.a.aa(this.ad.O());
        this.an = this.ak;
        this.ao = this.al;
        this.ap = this.am;
        this.ak += dArrAa[0];
        this.am += dArrAa[1];
        if (Bh.field_1690.field_1903.method_1434()) {
            this.al += this.ae.O();
        }
        if (Bh.field_1690.field_1832.method_1434()) {
            this.al -= this.ae.O();
        }
        Bh.field_1724.field_3913.field_3905 = 0.0f;
        Bh.field_1724.field_3913.field_3907 = 0.0f;
        Bh.field_1724.field_3913.field_3904 = false;
        Bh.field_1724.field_3913.field_3903 = false;
    }

    public native double U();

    private static native Object V(char c);
}
