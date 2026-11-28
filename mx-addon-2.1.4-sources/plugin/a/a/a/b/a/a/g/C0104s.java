package a.a.a.b.a.a.g;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/s.class */
public class C0104s extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f ad;
    private final a.a.a.b.a.b.b.f on;
    public static C0104s om;
    public static boolean $skidonion$265307389;

    @a.a.a.a.a.b.b
    public void bX(a.a.a.a.a.a.V event) {
        if (a.a.a.a.b.d.b.zn()) {
            double dO = 0.002873d * (a.a.a.b.a.a.h.N.Bj.BI == null ? this.ad.O() : this.on.O());
            double dSin = Bh.field_1724.field_3913.field_3905;
            double dCos = Bh.field_1724.field_3913.field_3907;
            double dMethod_36454 = Bh.field_1724.method_36454();
            if (dSin == 0.0d && dCos == 0.0d) {
                event.N(0.0d);
                event.P(0.0d);
                return;
            }
            if (dSin != 0.0d && dCos != 0.0d) {
                dSin *= Math.sin(0.7853981633974483d);
                dCos *= Math.cos(0.7853981633974483d);
            }
            event.N((dSin * dO * (-Math.sin(Math.toRadians(dMethod_36454)))) + (dCos * dO * Math.cos(Math.toRadians(dMethod_36454))));
            event.P(((dSin * dO) * Math.cos(Math.toRadians(dMethod_36454))) - ((dCos * dO) * (-Math.sin(Math.toRadians(dMethod_36454)))));
        }
    }

    static {
        ___.___(123, C0104s.class);
        ____.___123_10(C0104s.class);
    }

    public C0104s() {
        super((String) a((char) 678297600), a.a.a.b.a.h.eI);
        this.ad = bz(new a.a.a.b.a.b.b.f((String) a((char) (-713687039)), 10.0d, 0.0d, 20.0d, 1.0d).X((String) a((char) 811335682)));
        this.on = bz(new a.a.a.b.a.b.b.f((String) a((char) 1254424579), 3.0d, 0.0d, 20.0d, 1.0d).X((String) a((char) 1965293570)));
        aU((String) a((char) (-732037116)));
        om = this;
    }

    private static native Object a(char c);
}
