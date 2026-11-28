package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0017n;
import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.h.aP;
import dev.mx.addon.Addon;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2596;
import net.minecraft.class_2664;
import net.minecraft.class_2886;
import net.minecraft.class_3417;
import net.minecraft.class_8143;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/R.class */
public class R extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f Kc;
    private boolean Ke;
    private final a.a.a.b.a.b.b.d eH;
    private final a.a.a.b.a.b.b.d FJ;
    private final C0031b Kd;
    private final a.a.a.b.a.b.b.f xp;
    private final a.a.a.b.a.b.b.d bK;
    public static R JZ;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f Kb;
    private final a.a.a.b.a.b.b.d Ka;
    public static boolean $skidonion$1223064463;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/R$g.class */
    public interface g extends C0017n.InterfaceC0001n {
        public static final double bq = 0.1753988865598195d;
        public static final double bp = 0.47669636394411374d;
        public static final byte br = 83;

        String bl(char c, short s, char c2, byte b, char c3);

        static float bn(char c, double d, float f) {
            return 0.9073461f;
        }

        static byte bm(byte b, float f, short s, double d) {
            return aP.d.mc;
        }

        static boolean bo(char c, char c2) {
            return true;
        }
    }

    @Override // a.a.a.b.a.b
    public void am() {
        int iXt;
        if (this.j.aq(EnumC0109x.fh)) {
            if (Bh.field_1690.field_1903.method_1434() && Bh.field_1724.method_24828()) {
                zC();
                return;
            }
            return;
        }
        if (this.Ke && this.Kd.e(this.xp.O())) {
            zB();
            this.Ke = false;
        }
        if (this.j.aq(EnumC0109x.fe) && this.Ka.u()) {
            for (class_2350 class_2350Var : class_2350.field_11041) {
                class_2338 class_2338VarMethod_10093 = Bh.field_1724.method_24515().method_10093(class_2350Var);
                if (a.a.a.a.b.i.f.IX(class_2338VarMethod_10093)) {
                    a.a.a.a.b.l.b.DV(class_2338VarMethod_10093, true, true);
                    return;
                }
            }
            if (Bh.field_1724.method_6115() || (iXt = xt()) == -1) {
                return;
            }
            int i = Bh.field_1724.method_31548().field_7545;
            for (class_2350 class_2350Var2 : class_2350.field_11041) {
                class_2338 class_2338VarMethod_10094 = Bh.field_1724.method_24515().method_10093(class_2350Var2);
                if (!a.a.a.a.b.i.f.IZ(class_2338VarMethod_10094)) {
                    ig(iXt, i);
                    a.a.a.a.b.i.f.Ja(class_2338VarMethod_10094, true);
                    ig(i, iXt);
                    return;
                }
            }
        }
    }

    private native void zB();

    @a.a.a.a.a.b.b
    private void cr(C0006c event) {
        if ((this.j.aq(EnumC0109x.ff) || this.j.aq(EnumC0109x.fg)) && !bG()) {
            class_8143 class_8143VarO = event.o();
            if ((class_8143VarO instanceof class_8143) && class_8143VarO.comp_1267() == Bh.field_1724.method_5628()) {
                this.Ke = true;
                this.Kd.a();
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            return;
        }
        this.Ke = false;
        if (this.j.aq(EnumC0109x.fh) && this.FJ.u()) {
            return;
        }
        zC();
    }

    static {
        ___.___(301, R.class);
        ____.___301_40(R.class);
    }

    public R() {
        super((String) zE((char) (-2006515712)), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) zE((char) (-1002110975)), EnumC0109x.fe)).l((String) zE((char) 1460338690));
        this.Ka = bA(new a.a.a.b.a.b.b.d((String) zE((char) (-1478754301)), false, () -> {
            return this.j.aq(EnumC0109x.fe) || this.j.aq(EnumC0109x.ff);
        })).l((String) zE((char) 873922564));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) zE((char) 2083782661), false, () -> {
            return this.j.aq(EnumC0109x.fe) || this.j.aq(EnumC0109x.ff);
        })).l((String) zE((char) 1165230086));
        this.Kb = bz(new a.a.a.b.a.b.b.f((String) zE((char) android.R.raw.remote_views_color_resources), 1.5d, 0.1d, 2.0d)).l((String) zE((char) (-1138556920)));
        this.Kc = bz(new a.a.a.b.a.b.b.f((String) zE((char) 374865929), 1.0d, 0.0d, 10.0d)).l((String) zE((char) (-1010696182)));
        this.xp = bz(new a.a.a.b.a.b.b.f((String) zE((char) (-313589749)), avcodec.AV_CODEC_ID_PHOTOCD, 0, 500)).l((String) zE((char) 1833631756));
        this.FJ = bA(new a.a.a.b.a.b.b.d((String) zE((char) 613089293), false, () -> {
            return this.j.aq(EnumC0109x.fh);
        })).l((String) zE((char) 1192820750));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) zE((char) 1395785743), false)).l((String) zE((char) (-1120468976)));
        this.Kd = new C0031b();
        this.Ke = false;
        aU((String) zE((char) 1836646417));
        JZ = this;
    }

    private native int pv(class_1792 item);

    private native void ig(int slot, int select);

    private native void zC();

    @a.a.a.a.a.b.b(c = 200)
    public void zA(C0006c event) {
        if (this.j.aq(EnumC0109x.fe) || this.j.aq(EnumC0109x.fh)) {
            class_2664 class_2664VarO = event.o();
            if (class_2664VarO instanceof class_2664) {
                class_2664 class_2664Var = class_2664VarO;
                if (!this.j.aq(EnumC0109x.fh) || class_2664Var.method_55331() == class_3417.field_49044) {
                    if ((!this.j.aq(EnumC0109x.fe) || class_2664Var.method_55331() == class_3417.field_15152) && Bh.field_1724.method_5649(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()) <= 9.0d) {
                        zB();
                    }
                }
            }
        }
    }

    @a.a.a.a.a.b.b(c = -200)
    public void cF(a.a.a.a.a.a.A event) {
        if (event.h() != Bh.field_1724 || event.L() <= 0.0d) {
            return;
        }
        Bh.field_1724.method_18798().setY(Bh.field_1724.method_18798().method_10214() * this.Kc.O());
    }

    private native int xt();

    private static /* synthetic */ class_2596 zD(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    private static native Object zE(char c);
}
