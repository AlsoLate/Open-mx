package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2886;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/Y.class */
public class Y extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f dA;
    private final a.a.a.b.a.b.b.d Dq;
    public static Y Hq;
    private final a.a.a.b.a.b.b.f Hs;
    private class_243 Hx;
    private final a.a.a.b.a.b.b.d cH;
    private boolean Hu;
    private String Hv;
    private final a.a.a.b.a.b.b.f cz;
    private final C0031b cJ;
    private final a.a.a.b.a.b.b.f Ht;
    private final a.a.a.b.a.b.b.d Hr;
    private final a.a.a.b.a.b.b.f bJ;
    private class_243 Hw;
    public static boolean $skidonion$1047654872;

    public native class_241 yv();

    private native boolean yx(class_1657 player);

    public native float yw();

    @Override // a.a.a.b.a.b
    public void am() {
        class_243 class_243Var = this.Hw;
        class_243 class_243Var2 = null;
        for (class_1657 class_1657Var : Addon.x.tm()) {
            if (class_1657Var.method_7334().getName().equals(this.Hv)) {
                if (class_1657Var.method_29504()) {
                    bl();
                    return;
                } else {
                    this.Hw = class_1657Var.method_19538();
                    class_243Var2 = this.Hw;
                    break;
                }
            }
        }
        if (this.bJ.O() <= 0.0d || class_243Var == null || class_243Var2 == null) {
            double dMethod_10216 = this.Hw.method_10216() - Bh.field_1724.method_23317();
            double dMethod_10215 = this.Hw.method_10215() - Bh.field_1724.method_23321();
            double dSqrt = Math.sqrt((dMethod_10216 * dMethod_10216) + (dMethod_10215 * dMethod_10215)) + Double.MIN_NORMAL;
            this.Hw = this.Hw.method_1031((dMethod_10216 * 10.0d) / dSqrt, 0.0d, (dMethod_10215 * 10.0d) / dSqrt);
            this.Hx = this.Hw;
        } else {
            this.Hx = new class_243(this.Hw.method_10216() + ((this.Hw.method_10216() - class_243Var.method_10216()) * this.bJ.O()), this.Hw.method_10214(), this.Hw.method_10215() + ((this.Hw.method_10215() - class_243Var.method_10215()) * this.bJ.O()));
        }
        if (this.Hx.method_10214() - Bh.field_1724.method_23318() <= this.Hs.O() || !(a.a.a.b.a.a.g.J.Dl.xc() || a.a.a.b.a.a.g.P.JB.xc())) {
            this.Hu = false;
            return;
        }
        if (this.cJ.d(this.cz.O())) {
            if (this.cH.u()) {
                int iXO = a.a.a.a.b.d.c.xO(class_1802.field_8639);
                if (iXO == -1) {
                    return;
                }
                int iAf = a.a.a.a.b.d.c.Af();
                a.a.a.a.b.d.c.zS(iXO, iAf);
                bI(id -> {
                    return new class_2886(class_1268.field_5808, id, Bh.field_1724.method_36454(), -90.0f);
                });
                a.a.a.a.b.d.c.zS(iXO, iAf);
            } else {
                int iPv = a.a.a.a.b.d.c.pv(class_1802.field_8639);
                if (iPv == -1) {
                    return;
                }
                int iAf2 = a.a.a.a.b.d.c.Af();
                a.a.a.a.b.d.c.zU(iPv);
                bI(id2 -> {
                    return new class_2886(class_1268.field_5808, id2, Bh.field_1724.method_36454(), -90.0f);
                });
                a.a.a.a.b.d.c.zU(iAf2);
            }
            this.cJ.a();
            this.Hu = true;
        }
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_VQC, Y.class);
        ____.___264_50(Y.class);
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (Bh.field_1724 != null) {
            Bh.field_1724.field_3913.field_3905 = 0.0f;
        }
        this.Hv = null;
        this.Hx = null;
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.Hv == null) {
            return null;
        }
        return this.Hv;
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            bl();
            return;
        }
        if (a.a.a.b.a.a.g.J.Dl.bc() && a.a.a.b.a.a.g.P.JB.bc()) {
            a.a.a.c.a.G.bm((String) yz((char) 820903936));
            bl();
            return;
        }
        class_1657 class_1657Var = null;
        for (class_1657 class_1657Var2 : a.a.a.a.b.l.b.DT(256.0d)) {
            if (yx(class_1657Var2) && (class_1657Var == null || class_1657Var2.method_5858(Bh.field_1724) < class_1657Var.method_5858(Bh.field_1724))) {
                class_1657Var = class_1657Var2;
            }
        }
        if (class_1657Var == null) {
            a.a.a.c.a.G.bm((String) yz((char) (-1004470271)));
            bl();
        }
        this.Hv = class_1657Var.method_7334().getName();
        this.cJ.a();
        this.Hu = false;
    }

    public native boolean yu();

    public Y() {
        super((String) yz((char) 802029570), a.a.a.b.a.h.eF);
        this.Hr = bA(new a.a.a.b.a.b.b.d((String) yz((char) (-754778109)), true)).l((String) yz((char) (-1261502460)));
        this.Dq = bA(new a.a.a.b.a.b.b.d((String) yz((char) 12713989), true)).l((String) yz((char) 1659568134)).B();
        String str = (String) yz((char) 568066055);
        a.a.a.b.a.b.b.d dVar = this.Dq;
        Objects.requireNonNull(dVar);
        this.cz = bz(new a.a.a.b.a.b.b.f(str, 1.5d, 0.0d, 15.0d, 0.1d, dVar::y)).l((String) yz((char) 853082120)).X((String) yz((char) 1471283209));
        String str2 = (String) yz((char) 468582410);
        a.a.a.b.a.b.b.d dVar2 = this.Dq;
        Objects.requireNonNull(dVar2);
        this.cH = bA(new a.a.a.b.a.b.b.d(str2, true, dVar2::y)).l((String) yz((char) 1822818315));
        this.Hs = bz(new a.a.a.b.a.b.b.f((String) yz((char) 1303248908), 3.0d, 1.0d, 10.0d, 0.1d)).l((String) yz((char) 1100873741));
        this.Ht = bz(new a.a.a.b.a.b.b.f((String) yz((char) 462356494), 3.0d, 1.0d, 10.0d, 0.1d)).l((String) yz((char) (-1870659569)));
        this.bJ = bz(new a.a.a.b.a.b.b.f((String) yz((char) (-1533411312)), 0, 0, 20)).l((String) yz((char) (-684130287)));
        this.dA = bz(new a.a.a.b.a.b.b.f((String) yz((char) (-313851886)), 30, 15, 180)).l((String) yz((char) 571015187));
        this.cJ = new C0031b();
        aU((String) yz((char) 1160183828));
        Hq = this;
    }

    private static native Object yz(char c);
}
