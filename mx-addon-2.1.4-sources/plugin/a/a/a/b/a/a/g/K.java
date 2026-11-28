package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0020q;
import a.a.a.a.a.a.C0025v;
import net.minecraft.class_1297;
import net.minecraft.class_2833;
import net.minecraft.class_746;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/K.class */
public class K extends a.a.a.b.a.b {
    private boolean Gj;
    private final a.a.a.b.a.b.b.f ad;
    private final a.a.a.b.a.b.b.f rA;
    private final a.a.a.b.a.b.b.d Gh;
    private class_1297 Gi;
    public static K Gg;
    public static boolean $skidonion$1510175687;

    private native void xU();

    static {
        ___.___(avcodec.AV_CODEC_ID_IPU, K.class);
        ____.___251_10(K.class);
    }

    private native void xT(class_1297 vehicle);

    public K() {
        super((String) xV((char) 1397948416), a.a.a.b.a.h.eI);
        this.Gh = bA(new a.a.a.b.a.b.b.d((String) xV((char) (-1143341055)), true));
        this.ad = bz(new a.a.a.b.a.b.b.f((String) xV((char) (-342622206)), 1.0d, 0.1d, 5.0d, 0.1d));
        this.rA = bz(new a.a.a.b.a.b.b.f((String) xV((char) (-256180221)), 0.5d, 0.1d, 3.0d, 0.1d));
        aU((String) xV((char) 820510724));
        Gg = this;
    }

    @a.a.a.a.a.b.b(c = -100)
    public void P(C0020q event) {
        if (bG() || !Bh.field_1724.method_5765()) {
            return;
        }
        Bh.field_1724.field_3913.field_3903 = false;
    }

    public native boolean xR();

    @Override // a.a.a.b.a.b
    public void z() {
        xU();
    }

    @Override // a.a.a.b.a.b
    public void bt() {
        xU();
    }

    @a.a.a.a.a.b.b(c = -100)
    public void xS(C0025v event) {
        class_746 class_746VarMethod_5668;
        if (!event.s() || bG() || this.Gi == null || !Bh.field_1724.method_5765() || (class_746VarMethod_5668 = Bh.field_1724.method_5668()) != this.Gi || class_746VarMethod_5668 == Bh.field_1724 || Bh.method_1562() == null) {
            return;
        }
        Bh.method_1562().method_52787(new class_2833(class_746VarMethod_5668));
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        if (bG() || !Bh.field_1724.method_5765()) {
            xU();
            return;
        }
        class_746 class_746VarMethod_5668 = Bh.field_1724.method_5668();
        if (class_746VarMethod_5668 == Bh.field_1724) {
            xU();
            return;
        }
        xT(class_746VarMethod_5668);
        class_746VarMethod_5668.method_5875(true);
        class_746VarMethod_5668.method_36456(Bh.field_1724.method_36454());
        double[] dArrAa = a.a.a.a.b.d.a.aa(this.ad.P());
        double dO = 0.0d;
        if (Bh.field_1690.field_1903.method_1434()) {
            dO = this.rA.O();
        } else if (Bh.field_1690.field_1832.method_1434()) {
            dO = -this.rA.O();
        }
        class_746VarMethod_5668.method_18800(dArrAa[0], dO, dArrAa[1]);
    }

    private static native Object xV(char c);
}
