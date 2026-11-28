package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0020q;
import a.a.a.b.a.a.h.aP;
import dev.mx.addon.asm.mixins.zw;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/Y.class */
public class Y extends a.a.a.b.a.b {
    private a.a.a.a.a.a.V Pk;
    public final a.a.a.b.a.b.b.f Dz;
    private final a.a.a.b.a.b.b.f DO;
    public final a.a.a.b.a.b.b.f ad;
    private final a.a.a.b.a.b.b.f Dy;
    public static Y Pj;
    public static boolean $skidonion$417749085;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/Y$g.class */
    public abstract class g implements zw.F, a.a.a.b.a.a.e.n.v, skidonion.ZZovm.I.d {
        public static boolean lg = false;
        public boolean le = false;
        public short ld = -9274;
        public int lc = 2137551192;
        public float lf = 0.099969566f;

        g() {
        }

        public static byte lb(float f, int i, int i2) {
            return aP.d.mc;
        }

        public static byte kZ() {
            return (byte) -80;
        }

        public static short la(long j, boolean z, char c, String str, boolean z2) {
            a.a.a.b.a.a.f.E.at.ig = 0.25420707f;
            return (short) 25043;
        }
    }

    static {
        ___.___(367, Y.class);
        ____.___367_00(Y.class);
    }

    private native void wN(double f);

    private native void wP(double f);

    public Y() {
        super((String) a((char) 393412608), a.a.a.b.a.h.eI);
        this.ad = bz(new a.a.a.b.a.b.b.f((String) a((char) 1731788801), 0.2d, 0.0d, 1.0d, 0.01d));
        this.Dz = bz(new a.a.a.b.a.b.b.f((String) a((char) 649854978), 0.0d, 0.0d, 1.0d, 1.0E-6d));
        this.DO = bz(new a.a.a.b.a.b.b.f((String) a((char) (-1646198781)), 0.2d, 0.0d, 1.0d, 0.01d));
        this.Dy = bz(new a.a.a.b.a.b.b.f((String) a((char) 1802371076), 0.2d, 0.0d, 1.0d, 0.01d));
        aU((String) a((char) (-130744315)));
        Pj = this;
    }

    @a.a.a.a.a.b.b
    public void P(C0020q event) {
        if (Bh.field_1724.method_52535()) {
            Bh.field_1724.field_3913.field_3903 = false;
        }
    }

    @a.a.a.a.a.b.b
    public void bX(a.a.a.a.a.a.V event) {
        if (!bG() && Bh.field_1724.method_52535()) {
            this.Pk = event;
            if (Bh.field_1690.field_1832.method_1434() && Bh.field_1724.field_3913.field_3904) {
                wP(0.0d);
            } else if (Bh.field_1690.field_1832.method_1434()) {
                wP(-this.DO.O());
            } else if (Bh.field_1724.field_3913.field_3904) {
                wP(this.Dy.O());
            } else {
                wP(-this.Dz.O());
            }
            double[] dArrAa = a.a.a.a.b.d.a.aa(this.ad.O());
            wN(dArrAa[0]);
            wR(dArrAa[1]);
        }
    }

    private native void wR(double f);

    private static native Object a(char c);
}
