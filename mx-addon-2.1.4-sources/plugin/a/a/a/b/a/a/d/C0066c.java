package a.a.a.b.a.a.d;

import a.a.a.a.a.a.aa;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_243;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.d.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/c.class */
public class C0066c extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f au;
    private final C0031b az;
    private class_243 aB;
    private final a.a.a.b.a.b.b.f av;
    private final a.a.a.b.a.b.b.d ax;
    private boolean aC;
    private a.a.a.a.b.j.b aA;
    private final a.a.a.b.a.b.b.d aw;
    private final C0031b ay;
    private final a.a.a.b.a.b.b.f as;
    private final a.a.a.b.a.b.b.f at;
    private final a.a.a.b.a.b.b.i j;
    public static boolean $skidonion$528659757;

    static {
        ___.___(29, C0066c.class);
        ____.___29_00(C0066c.class);
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.aC = false;
    }

    @Override // a.a.a.b.a.b
    public void am() {
        this.aA = ao();
        if (this.aA.f66a == null || this.aA.b == null || !Bh.field_1724.method_5765()) {
        }
        switch (((w) this.j.al()).ordinal()) {
            case 0:
                if (this.ay.e(this.as.O())) {
                    this.ay.a();
                    if (!this.aC) {
                        this.aB = Bh.field_1724.method_19538();
                        an(this.aA.b.method_23317(), this.aA.b.method_23318(), this.aA.b.method_23321());
                        this.aC = true;
                    } else if (this.az.e(this.at.O())) {
                        this.az.a();
                        this.aC = false;
                        an(this.aB.method_10216(), this.aB.method_10214() + 0.5d, this.aB.method_10215());
                    }
                }
                break;
            case 1:
                if (this.ay.e(this.as.O())) {
                    an(this.aA.f66a.method_23317(), this.aA.f66a.method_23318() + this.au.O(), this.aA.f66a.method_23321());
                    this.ay.a();
                } else if (this.az.e(this.at.O())) {
                    an(this.aA.b.method_23317(), 1000.0d, this.aA.b.method_23321());
                    this.az.a();
                }
                break;
        }
    }

    public native a.a.a.a.b.j.b ao();

    public C0066c() {
        super((String) ap((char) 853147648), a.a.a.b.a.h.eK);
        this.j = bB(new a.a.a.b.a.b.b.i((String) ap((char) 111738881), w.ki));
        this.as = bz(new a.a.a.b.a.b.b.f((String) ap((char) (-163184638)), 100.0d, 0.0d, 10000.0d, 1.0d));
        this.at = bz(new a.a.a.b.a.b.b.f((String) ap((char) (-1561198589)), 100.0d, 0.0d, 10000.0d, 1.0d));
        this.au = bz(new a.a.a.b.a.b.b.f((String) ap((char) 516423684), 2.1d, 0.0d, 5.0d, 0.01d));
        this.av = bz(new a.a.a.b.a.b.b.f((String) ap((char) (-1573126139)), 4, 0, 20));
        this.aw = bA(new a.a.a.b.a.b.b.d((String) ap((char) 5177350), false));
        this.ax = bA(new a.a.a.b.a.b.b.d((String) ap((char) (-1130823673)), false));
        this.ay = new C0031b();
        this.az = new C0031b();
        aU((String) ap((char) (-757334008)));
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.aA.f66a == null) {
            return null;
        }
        return this.aA.f66a.method_5477().getString();
    }

    @a.a.a.a.a.b.b
    private void al(aa event) {
        if (this.aw.u() && this.j.aq(w.kj) && this.aA.b != null) {
            if (Bh.field_1724.method_5765()) {
                Addon.m.Cl(this.aA.b.method_33571());
            } else {
                event.g(this.aA.b.method_33571(), 1.0f, 10.0f);
            }
        }
    }

    private native void an(double x, double y, double z);

    private static native Object ap(char c);
}
