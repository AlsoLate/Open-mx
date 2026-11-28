package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0020q;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/C.class */
public class C extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d Az;
    private final a.a.a.b.a.b.b.d AA;
    public static C Ay;
    public static boolean $skidonion$378015125;

    static {
        ___.___(206, C.class);
        ____.___206_00(C.class);
    }

    @a.a.a.a.a.b.b(c = -100)
    public void bX(a.a.a.a.a.a.V event) {
        double d;
        if (Bh.field_1724.method_24828() && !this.Az.u() && ub()) {
            double dK = event.K();
            double dL = event.L();
            double dM = event.M();
            while (dK != 0.0d && uc(dK, -1.0d, 0.0d)) {
                if (dK >= 0.05d || dK < (-0.05d)) {
                    dK = dK > 0.0d ? dK - 0.05d : dK + 0.05d;
                } else {
                    dK = 0.0d;
                }
            }
            while (dM != 0.0d && uc(0.0d, -1.0d, dM)) {
                if (dM >= 0.05d || dM < (-0.05d)) {
                    dM = dM > 0.0d ? dM - 0.05d : dM + 0.05d;
                } else {
                    dM = 0.0d;
                }
            }
            while (dK != 0.0d && dM != 0.0d && uc(dK, -1.0d, dM)) {
                if (dK >= 0.05d || dK < (-0.05d)) {
                    d = dK > 0.0d ? dK - 0.05d : dK + 0.05d;
                    dK = -1.0d;
                } else {
                    d = 0.0d;
                }
                if (dM >= 0.05d || dM < (-0.05d)) {
                    dM = dM > 0.0d ? dM - 0.05d : dM + 0.05d;
                } else {
                    dM = 0.0d;
                }
            }
            event.N(dK);
            event.O(dL);
            event.P(dM);
        }
    }

    public native boolean ub();

    @a.a.a.a.a.b.b(c = -200)
    public native void ua(C0020q event);

    public native boolean uc(double offsetX, double offsetY, double offsetZ);

    public C() {
        super((String) ud((char) (-1882980352)), a.a.a.b.a.h.eI);
        this.Az = bA(new a.a.a.b.a.b.b.d((String) ud((char) 772997121), true));
        this.AA = bA(new a.a.a.b.a.b.b.d((String) ud((char) 1351811074), false));
        aU((String) ud((char) 1439760387));
        Ay = this;
    }

    private static native Object ud(char c);
}
