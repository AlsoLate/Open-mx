package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.U;
import a.a.a.a.a.a.V;
import java.awt.Color;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/l.class */
public class l extends a.a.a.b.a.b {
    int vD;
    class_243 vA;
    class_2708 vB;
    private final a.a.a.b.a.b.b.a H;
    boolean vC;
    final a.a.a.b.a.b.b.b vz;
    public static boolean $skidonion$1358670034;

    @a.a.a.a.a.b.b(c = -200)
    public void bX(V event) {
        if (this.vB != null) {
            event.N(0.0d);
            event.O(0.0d);
            event.P(0.0d);
        }
    }

    private native void aE();

    @a.a.a.a.a.b.b
    public void t(C0006c e) {
        class_2708 class_2708VarO = e.o();
        if (class_2708VarO instanceof class_2708) {
            class_2708 class_2708Var = class_2708VarO;
            if (this.vC || this.vA != null) {
                this.vB = class_2708Var;
                this.vA = new class_243(this.vB.method_11734(), this.vB.method_11735(), this.vB.method_11738());
                e.p();
            }
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (Bh.field_1724.method_6030() == null) {
            return;
        }
        if (Bh.field_1724.method_6030().method_7909() == class_1802.field_8233) {
            this.vC = true;
        } else if (this.vC) {
            this.vD++;
            if (this.vD > 5) {
                this.vC = false;
                this.vD = 0;
            }
        }
        if (!this.vz.p() || this.vB == null) {
            return;
        }
        this.vB.method_11740(Bh.method_1562());
        aE();
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (this.vA != null) {
            a.a.a.a.b.b.o.Dn(matrixStack, new class_238(this.vA.method_10216() - 0.3d, this.vA.method_10214(), this.vB.method_11738() - 0.3d, this.vA.method_10216() + 0.3d, this.vA.method_10214() + 1.85d, this.vA.method_10215() + 0.3d), this.H.a());
        }
    }

    @a.a.a.a.a.b.b
    public void C(Q e) {
        if (this.vB != null) {
            if ((e.o() instanceof class_2828) || (e.o() instanceof class_2828.class_2830) || (e.o() instanceof class_2828.class_2831) || (e.o() instanceof class_2828.class_5911) || (e.o() instanceof class_2828.class_2829)) {
                e.p();
            }
        }
    }

    static {
        ___.___(169, l.class);
        ____.___169_60(l.class);
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (this.vB != null) {
            this.vB.method_11740(Bh.method_1562());
            aE();
        }
    }

    public l() {
        super((String) a((char) 1355481088), a.a.a.b.a.h.eK);
        this.vz = bC(new a.a.a.b.a.b.b.b((String) a((char) (-1282080767)), -1));
        this.H = by(new a.a.a.b.a.b.b.a((String) a((char) 770113538), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)));
        this.vA = null;
        this.vB = null;
        this.vC = false;
        this.vD = 0;
        aU((String) a((char) (-435290109)));
    }

    private static native Object a(char c);
}
