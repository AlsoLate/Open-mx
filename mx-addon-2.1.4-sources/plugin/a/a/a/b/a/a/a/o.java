package a.a.a.b.a.a.a;

import a.a.a.a.a.a.A;
import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.V;
import a.a.a.a.a.a.ab;
import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.h.C0123ak;
import dev.mx.addon.asm.accessors.yd;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2663;
import net.minecraft.class_2743;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/o.class */
public class o extends a.a.a.b.a.b {
    private class_243 cY;
    private final a.a.a.b.a.b.b.d qZ;
    private boolean cX;
    private final a.a.a.b.a.b.b.f cp;
    private class_1657 da;
    public static o Hy;
    private double cZ;
    private final a.a.a.b.a.b.b.d co;
    private final a.a.a.b.a.b.b.f Hz;
    private final a.a.a.b.a.b.b.d HA;
    private final C0031b cW;
    private final a.a.a.b.a.b.b.f bA;
    private final C0031b bO;
    public static boolean $skidonion$1748825358;

    @a.a.a.a.a.b.b
    private void C(Q event) {
        if (this.HA.u() && (event.o() instanceof class_2828)) {
            event.o().setOnGround(false);
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            return;
        }
        this.cZ = 0.0d;
        this.cX = false;
        this.cY = Bh.field_1724.method_19538();
        this.da = null;
        this.bO.a();
        this.cW.a();
        cG();
    }

    public o() {
        super((String) yA((char) 1551695872), a.a.a.b.a.h.eL);
        this.Hz = bz(new a.a.a.b.a.b.b.f((String) yA((char) (-1920532479)), 3.0d, 0.5d, 10.0d, 0.1d)).l((String) yA((char) 1493696514));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) yA((char) 66519043), 300.0d, 0.0d, 2000.0d, 10.0d)).l((String) yA((char) (-177274876)));
        this.co = bA(new a.a.a.b.a.b.b.d((String) yA((char) (-967639035)), false)).l((String) yA((char) 1918107654));
        this.cp = bz(new a.a.a.b.a.b.b.f((String) yA((char) 1931673607), 500.0d, 0.0d, 1000.0d, 10.0d, () -> {
            return this.co.u();
        })).l((String) yA((char) (-323026936)));
        this.HA = bA(new a.a.a.b.a.b.b.d((String) yA((char) (-507117559)), true)).l((String) yA((char) (-1976565750)));
        this.qZ = bA(new a.a.a.b.a.b.b.d((String) yA((char) (-952369141)), true)).l((String) yA((char) (-1465516020)));
        this.bO = new C0031b();
        this.cW = new C0031b();
        aU((String) yA((char) 1159921677));
        Hy = this;
    }

    @a.a.a.a.a.b.b
    private void cq(ab event) {
        if (bG()) {
            return;
        }
        class_2824 class_2824VarO = event.o();
        if (class_2824VarO instanceof class_2824) {
            class_2824 class_2824Var = class_2824VarO;
            if (class_2824Var.field_12871 == class_2824.field_29170) {
                class_1657 class_1657VarOx = C0123ak.ox(class_2824Var);
                if (class_1657VarOx instanceof class_1657) {
                    this.da = class_1657VarOx;
                }
            }
        }
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_PDV, o.class);
        ____.___265_40(o.class);
    }

    @a.a.a.a.a.b.b
    private void bX(V event) {
        if (this.cX) {
            event.O(0.0d);
        }
    }

    private native void yz();

    private native void cG();

    @Override // a.a.a.b.a.b
    public void am() {
        yz();
    }

    @a.a.a.a.a.b.b
    private void t(C0006c event) {
        if (!this.qZ.u() || bG()) {
            return;
        }
        yd ydVarO = event.o();
        if (ydVarO instanceof class_2743) {
            yd ydVar = (class_2743) ydVarO;
            if (ydVar.method_11818() == Bh.field_1724.method_5628()) {
                ydVar.setY((int) (Bh.field_1724.method_18798().method_10214() / 8000.0d));
            }
        }
    }

    @a.a.a.a.a.b.b
    private void cr(C0006c event) {
        if (bG() || this.da == null) {
            return;
        }
        class_2663 class_2663VarO = event.o();
        if (class_2663VarO instanceof class_2663) {
            class_2663 class_2663Var = class_2663VarO;
            if (class_2663Var.method_11470() == 4 && class_2663Var.method_11469(Bh.field_1687) == this.da) {
                this.da = null;
                cG();
            }
        }
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return String.valueOf((int) this.cZ);
    }

    @a.a.a.a.a.b.b
    private void cF(A event) {
        if (event.h() != Bh.field_1724 || event.L() <= 0.0d) {
            return;
        }
        cG();
    }

    private static native Object yA(char c);
}
