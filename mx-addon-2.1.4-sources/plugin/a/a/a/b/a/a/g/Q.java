package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0020q;
import a.a.a.a.b.a.C0031b;
import java.util.Objects;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/Q.class */
public class Q extends a.a.a.b.a.b {
    private final C0031b JY;
    private final a.a.a.b.a.b.b.d JV;
    private final a.a.a.b.a.b.b.d ro;
    private final C0031b JX;
    public static Q JS;
    private final a.a.a.b.a.b.b.f JT;
    private final a.a.a.b.a.b.b.f JU;
    private final a.a.a.b.a.b.b.d JW;
    public static boolean $skidonion$768487820;

    static {
        ___.___(300, Q.class);
        ____.___300_00(Q.class);
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            return;
        }
        this.JX.a();
        this.JY.a();
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        if (this.JX.h(3900L) && this.JV.u() && !Bh.field_1724.method_24828()) {
            a.a.a.a.b.d.a.af(-0.04d);
            this.JX.a();
        } else if (this.JY.h(4000L) && this.JV.u() && !Bh.field_1724.method_24828() && this.ro.u()) {
            a.a.a.a.b.d.a.af(0.04d);
            this.JY.a();
        } else {
            a.a.a.a.b.d.a.af(0.0d);
            if (Bh.field_1690.field_1903.method_1434()) {
                a.a.a.a.b.d.a.af(this.JU.O());
            } else if (Bh.field_1690.field_1832.method_1434()) {
                a.a.a.a.b.d.a.af(-this.JU.O());
            }
        }
        double[] dArrAa = a.a.a.a.b.d.a.aa(this.JT.P());
        a.a.a.a.b.d.a.ad(dArrAa[0]);
        a.a.a.a.b.d.a.ah(dArrAa[1]);
    }

    @Override // a.a.a.b.a.b
    public void bs() {
        this.JX.a();
        this.JY.a();
    }

    @a.a.a.a.a.b.b(c = -100)
    public native void ua(C0020q event);

    public Q() {
        super((String) a((char) (-1928396800)), a.a.a.b.a.h.eI);
        this.JT = bz(new a.a.a.b.a.b.b.f((String) a((char) (-806617087)), 2.5d, 0.1d, 10.0d));
        this.JU = bz(new a.a.a.b.a.b.b.f((String) a((char) 1798504450), 1.0d, 0.1d, 5.0d));
        this.JV = bA(new a.a.a.b.a.b.b.d((String) a((char) (-2092040189)), true).B());
        String str = (String) a((char) (-1608187900));
        a.a.a.b.a.b.b.d dVar = this.JV;
        Objects.requireNonNull(dVar);
        this.ro = bA(new a.a.a.b.a.b.b.d(str, true, dVar::y));
        this.JW = bA(new a.a.a.b.a.b.b.d((String) a((char) 386596869), false));
        this.JX = new C0031b();
        this.JY = new C0031b();
        aU((String) a((char) 1212153862));
        JS = this;
    }

    private static native Object a(char c);
}
