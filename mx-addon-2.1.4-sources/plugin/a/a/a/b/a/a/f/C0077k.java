package a.a.a.b.a.a.f;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0030a;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/k.class */
public class C0077k extends a.a.a.b.a.b {
    private double ao;
    private double ap;
    private double an;
    public static C0077k pn;
    private double am;
    public final a.a.a.b.a.b.b.d po;
    public final a.a.a.b.a.b.b.f pp;
    public final a.a.a.b.a.b.b.f ad;
    private double al;
    private double ak;
    public static boolean $skidonion$155076563;

    static {
        ___.___(133, C0077k.class);
        ____.___133_00(C0077k.class);
    }

    @a.a.a.a.a.b.b
    public void nE(C0025v event) {
        if (event.t() || bG()) {
            return;
        }
        this.an = this.ak;
        this.ao = this.al;
        this.ap = this.am;
        double dO = Bh.field_1690.method_31044().method_31034() ? this.pp.O() : this.ad.O();
        this.ak = a.a.a.a.b.a.w.uW(this.ak, Bh.field_1724.method_23317(), dO);
        this.al = a.a.a.a.b.a.w.uW(this.al, Bh.field_1724.method_23318() + ((double) Bh.field_1724.method_18381(Bh.field_1724.method_18376())), dO);
        this.am = a.a.a.a.b.a.w.uW(this.am, Bh.field_1724.method_23321(), dO);
    }

    public double S() {
        return C0030a.h(this.an, this.ak, Bh.method_60646().method_60637(true));
    }

    public double U() {
        return C0030a.h(this.ap, this.am, Bh.method_60646().method_60637(true));
    }

    public C0077k() {
        super((String) nF((char) 1942159360), a.a.a.b.a.h.eH);
        this.po = bA(new a.a.a.b.a.b.b.d((String) nF((char) 173801473), true));
        this.pp = bz(new a.a.a.b.a.b.b.f((String) nF((char) 983302146), 0.6d, 0.0d, 1.0d, 0.01d));
        this.ad = bz(new a.a.a.b.a.b.b.f((String) nF((char) 673579011), 0.3d, 0.0d, 1.0d, 0.01d));
        pn = this;
        aU((String) nF((char) 1310326788));
    }

    public boolean nD() {
        return bb() && !(this.po.u() && Bh.field_1690.method_31044().method_31034());
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            return;
        }
        this.ak = Bh.field_1724.method_23317();
        this.al = Bh.field_1724.method_23318() + ((double) Bh.field_1724.method_18381(Bh.field_1724.method_18376()));
        this.am = Bh.field_1724.method_23321();
        this.an = this.ak;
        this.ao = this.al;
        this.ap = this.am;
    }

    public double T() {
        return C0030a.h(this.ao, this.al, Bh.method_60646().method_60637(true));
    }

    private static native Object nF(char c);
}
