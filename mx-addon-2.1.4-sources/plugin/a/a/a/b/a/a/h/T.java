package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2664;
import net.minecraft.class_2886;
import net.minecraft.class_3417;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/T.class */
public class T extends a.a.a.b.a.b {
    private final C0031b Gq;
    private final a.a.a.b.a.b.b.f Gp;
    private final C0031b O;
    private final a.a.a.b.a.b.b.f Gn;
    private boolean Gr;
    public static T Gl;
    private class_1657 jc;
    private final a.a.a.b.a.b.b.f jv;
    private final a.a.a.b.a.b.b.i Gm;
    private final a.a.a.b.a.b.b.d Go;
    private final a.a.a.b.a.b.b.d eH;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.d cH;
    public static boolean $skidonion$1266706984;

    private native void ig(int slot, int select);

    private native class_243 np();

    static {
        ___.___(avcodec.AV_CODEC_ID_SGA_VIDEO, T.class);
        ____.___255_30(T.class);
    }

    @a.a.a.a.a.b.b
    public void kD(C0006c event) {
        if (bG() || !this.Gr) {
            return;
        }
        class_2664 class_2664VarO = event.o();
        if (class_2664VarO instanceof class_2664) {
            class_2664 class_2664Var = class_2664VarO;
            if (class_2664Var.method_55331() == class_3417.field_49044 && Bh.field_1724.method_5649(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()) <= 5.0d) {
                this.Gr = false;
                if (this.jc == null || !this.jc.method_5805()) {
                    return;
                }
                xY(this.jc);
                this.O.a();
                if (this.eH.u()) {
                    bl();
                }
            }
        }
    }

    private native void xY(class_1657 target);

    private native class_1657 xX();

    private native class_243 ya(class_1657 target);

    public T() {
        super((String) yc((char) (-341245952)), (String) yc((char) 1969750017), a.a.a.b.a.h.eF);
        this.Gm = bB(new a.a.a.b.a.b.b.i((String) yc((char) 1728643074), EnumC0139f.ad)).l((String) yc((char) (-776601597)));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) yc((char) (-867041276)), 20.0d, 0.0d, 64.0d, 0.5d).X((String) yc((char) (-2050097147)))).l((String) yc((char) (-1846345722)));
        this.jv = bz(new a.a.a.b.a.b.b.f((String) yc((char) 1182793735), 15.0d, 0.0d, 100.0d, 0.5d).X((String) yc((char) 939065349))).l((String) yc((char) 2121859080));
        this.Gn = bz(new a.a.a.b.a.b.b.f((String) yc((char) (-1635975159)), 5.0d, 1.0d, 20.0d, 0.5d).X((String) yc((char) 1139146757))).l((String) yc((char) (-640221174)));
        this.Go = bA(new a.a.a.b.a.b.b.d((String) yc((char) 1209466891), false)).l((String) yc((char) (-1503526900)));
        this.Gp = bz(new a.a.a.b.a.b.b.f((String) yc((char) (-1484652531)), 0, 0, 1000).X((String) yc((char) 1432354830))).l((String) yc((char) 898957327));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) yc((char) 165150736), true)).l((String) yc((char) 1342570513));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) yc((char) 2086404114), false)).l((String) yc((char) 301465619));
        this.O = new C0031b();
        this.Gq = new C0031b();
        this.Gr = false;
        aU((String) yc((char) (-34602988)));
        Gl = this;
    }

    private native int pv(class_1792 item);

    @Override // a.a.a.b.a.b
    public void v() {
        this.jc = null;
        this.Gr = false;
    }

    private native void xZ(class_243 targetPos, boolean snapToCenter);

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        int iPv;
        class_243 class_243VarNp;
        if (bG()) {
            return;
        }
        if (this.Gr) {
            if (!this.O.e(1500.0d)) {
                return;
            } else {
                this.Gr = false;
            }
        }
        if (!Bh.field_1724.method_7357().method_7904(class_1802.field_49098) && this.Gq.h(this.Gp.Q())) {
            this.jc = xX();
            if (this.jc == null || (iPv = pv(class_1802.field_49098)) == -1 || (class_243VarNp = np()) == null) {
                return;
            }
            int iAf = a.a.a.a.b.d.c.Af();
            Addon.m.Co(class_243VarNp);
            ig(iPv, iAf);
            bI(id -> {
                return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
            });
            ig(iPv, iAf);
            this.Gr = true;
            this.O.a();
            this.Gq.a();
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.jc = null;
        this.Gr = false;
    }

    private native double yb(double x, double y, double z, double fallbackY);

    private static native Object yc(char c);
}
