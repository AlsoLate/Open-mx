package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import java.awt.Color;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/aq.class */
public class C0129aq extends a.a.a.b.a.b implements a.a.a.a.b.a {
    private final a.a.a.b.a.b.b.f hL;
    private final a.a.a.b.a.b.b.f Oo;
    private final a.a.a.b.a.b.b.d bK;
    double jg;
    private final a.a.a.b.a.b.b.d es;
    private final a.a.a.b.a.b.b.f Op;
    private final a.a.a.b.a.b.b.f er;
    private class_243 xE;
    public final C0031b eY;

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    private final a.a.a.b.a.b.b.d f112io;
    private final a.a.a.b.a.b.b.f is;
    public class_243 cO;
    private final a.a.a.b.a.b.b.d On;
    private final a.a.a.b.a.b.b.i ec;
    private final C0031b fc;
    private final a.a.a.b.a.b.b.f eg;
    private class_243 xF;
    private final a.a.a.b.a.b.b.f sa;
    private final a.a.a.b.a.b.b.f fW;
    private final a.a.a.b.a.b.b.f et;
    private final a.a.a.b.a.b.b.f dA;
    private final a.a.a.b.a.b.b.d hI;
    List Oq;
    private final a.a.a.b.a.b.b.d ep;
    private final a.a.a.b.a.b.b.f ed;
    private final a.a.a.b.a.b.b.d ih;
    private final a.a.a.b.a.b.b.f wK;
    private final a.a.a.b.a.b.b.d wI;
    private final a.a.a.b.a.b.b.d ej;
    private final a.a.a.b.a.b.b.d wh;
    private final a.a.a.b.a.b.b.d bI;
    private final a.a.a.b.a.b.b.i iK;
    public final C0031b iV;
    private final a.a.a.b.a.b.b.a iq;
    private final a.a.a.b.a.b.b.d af;
    private class_2338 Or;
    private final a.a.a.b.a.b.b.i iN;
    private final a.a.a.b.a.b.b.d wP;
    private final a.a.a.b.a.b.b.f iv;
    public final C0031b iW;
    private final C0031b bO;
    private final a.a.a.b.a.b.b.f nK;
    private final a.a.a.b.a.b.b.a wJ;
    public class_2338 ja;
    private final a.a.a.b.a.b.b.f hS;
    public static C0129aq Om;
    public static boolean $skidonion$1244120572;

    public native List DJ(class_1657 player);

    private native boolean ja(class_2338 pos, boolean ignoreCrystal, boolean ignoreItem);

    static {
        ___.___(348, C0129aq.class);
        ____.___348_90(C0129aq.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (!this.wP.u()) {
            am();
        }
        DP(matrixStack);
    }

    public native boolean DO(class_2338 explosionCenter, class_2338 targetBlock, float power);

    @Override // a.a.a.b.a.b
    public void am() {
        if (this.Or != null) {
            class_2338 class_2338Var = this.Or;
            this.Or = null;
            if (iA(Bh.field_1724)) {
                iT(class_2338Var);
                return;
            }
            return;
        }
        if (!iA(Bh.field_1724)) {
            this.cO = null;
            this.ja = null;
            return;
        }
        if (!this.On.u() || a.a.a.a.b.d.b.zn()) {
            if (!this.bI.u() || Bh.field_1724.method_24828()) {
                if (this.wh.u() && Bh.field_1724.method_6115()) {
                    return;
                }
                if (!(a.a.a.b.a.a.c.g.kn.bb() && a.a.a.b.a.a.c.g.kn.kZ()) && this.bO.e((long) this.fW.O())) {
                    if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
                        return;
                    }
                    this.bO.a();
                    this.Oq = DJ(Bh.field_1724);
                    if (this.Oq.isEmpty()) {
                        return;
                    }
                    for (class_2338 class_2338Var2 : a.a.a.a.b.i.f.Jw(((float) this.eg.O()) + 1.0f)) {
                        if (!iA(Bh.field_1724)) {
                            this.Oq.clear();
                            return;
                        } else if (!qP(class_2338Var2) && Bh.field_1724.method_33571().method_1022(class_2338Var2.method_46558().method_1031(0.0d, -0.5d, 0.0d)) <= this.eg.O() && jb(class_2338Var2.method_10074()) && iZ(class_2338Var2, true, false) && DO(class_2338Var2, (class_2338) this.Oq.get(0), 6.0f) && a.a.a.a.b.a.n.lG(class_2338Var2.method_46558(), Bh.field_1724, Bh.field_1724, 6.0f) <= this.Op.O()) {
                            iI(class_2338Var2);
                        }
                    }
                    this.Oq.clear();
                }
            }
        }
    }

    native boolean DK(class_2338 pos, class_1297 target);

    private native boolean fP(class_243 directionVec);

    @Override // a.a.a.b.a.b
    public void z() {
        if (this.Oq != null) {
            this.Oq.clear();
        }
        this.Or = null;
        this.ja = null;
        this.cO = null;
    }

    private native void ci(int slot);

    private native void DN(int slot);

    private void DP(class_4587 matrixStack) {
        if (this.ja != null) {
            this.xE = this.ja.method_46558();
        }
        if (this.xE == null) {
            return;
        }
        if (this.iv.O() >= 1.0d) {
            this.jg = this.iV.e((double) ((long) (this.wK.O() * 1000.0d))) ? 0.0d : 0.5d;
        } else {
            this.jg = a.a.a.a.b.a.w.uW(this.jg, this.iV.e((double) ((long) (this.wK.O() * 1000.0d))) ? 0.0d : 0.5d, this.iv.O() / 10.0d);
        }
        if (this.jg == 0.0d) {
            this.xF = null;
            return;
        }
        if (this.xF == null || this.nK.O() >= 1.0d) {
            this.xF = this.xE;
        } else {
            this.xF = new class_243(a.a.a.a.b.a.w.uW(this.xF.field_1352, this.xE.field_1352, this.nK.O() / 10.0d), a.a.a.a.b.a.w.uW(this.xF.field_1351, this.xE.field_1351, this.nK.O() / 10.0d), a.a.a.a.b.a.w.uW(this.xF.field_1350, this.xE.field_1350, this.nK.O() / 10.0d));
        }
        if (this.f112io.u()) {
            class_238 class_238Var = new class_238(this.xF, this.xF);
            class_238 class_238VarMethod_1014 = this.wI.u() ? class_238Var.method_1014(this.jg) : class_238Var.method_1014(0.5d);
            if (this.iq.f) {
                a.a.a.a.b.b.o.Dn(matrixStack, class_238VarMethod_1014, a.a.a.a.b.b.l.d(this.iq.a(), (int) (((double) this.iq.a().getAlpha()) * this.jg * 2.0d)));
            }
            if (this.wJ.f) {
                a.a.a.a.b.b.o.Dp(matrixStack, class_238VarMethod_1014, a.a.a.a.b.b.l.d(this.wJ.a(), (int) (((double) this.wJ.a().getAlpha()) * this.jg * 2.0d)), this.is.P());
            }
        }
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.ja != null) {
            return (String) DQ((char) (-74121216));
        }
        return null;
    }

    private native void iT(class_2338 pos);

    private native boolean qV();

    public C0129aq() {
        super((String) DQ((char) 261423105), a.a.a.b.a.h.eF);
        this.ec = bB(new a.a.a.b.a.b.b.i((String) DQ((char) 951779330), EnumC0145l.aM));
        this.wP = bA(new a.a.a.b.a.b.b.d((String) DQ((char) (-570753021)), true, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }));
        this.wh = bA(new a.a.a.b.a.b.b.d((String) DQ((char) (-1756299260)), true, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }));
        this.bI = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 470941701), false, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }));
        this.On = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 1496580102), true, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }));
        this.ih = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 1424818183), false, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }).B());
        this.Oo = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-506986488)), 300, 0, 1000, () -> {
            return this.ec.al() == EnumC0145l.aM && this.ih.y();
        }).X((String) DQ((char) (-762445815))));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) DQ((char) (-1136852982)), true, () -> {
            return this.ec.al() == EnumC0145l.aM && this.ih.y();
        }));
        this.ej = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 1295450123), false, () -> {
            return this.ec.al() == EnumC0145l.aM && this.ih.y();
        }));
        this.eg = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-1801519092)), 5.0d, 1.0d, 10.0d, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }).X((String) DQ((char) 716898317)));
        this.hL = bz(new a.a.a.b.a.b.b.f((String) DQ((char) 836239374), 5.0d, 0.0d, 6.0d, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }).X((String) DQ((char) 1305280525)));
        this.Op = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-169672689)), 8.0d, 0.0d, 36.0d, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }));
        this.ed = bz(new a.a.a.b.a.b.b.f((String) DQ((char) 320798736), 300, 0, 1000, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }).X((String) DQ((char) (-2141913079))));
        this.hS = bz(new a.a.a.b.a.b.b.f((String) DQ((char) 802947089), 300, 0, 1000, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }).X((String) DQ((char) (-626982903))));
        this.fW = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-796065774)), 10, 0, 1000, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }).X((String) DQ((char) (-80871415))));
        this.iK = bB(new a.a.a.b.a.b.b.i((String) DQ((char) (-426639341)), aF.mE, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }));
        this.iN = bB(new a.a.a.b.a.b.b.i((String) DQ((char) 744357908), a.a.a.b.a.b.a.a.ax, () -> {
            return this.ec.al() == EnumC0145l.aM;
        }));
        this.af = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 826671125), true, () -> {
            return this.ec.al() == EnumC0145l.aN;
        }).B());
        this.hI = bA(new a.a.a.b.a.b.b.d((String) DQ((char) (-1750925290)), false, () -> {
            return this.af.y() && this.ec.al() == EnumC0145l.aN;
        }));
        this.sa = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-285343721)), 0.05d, 0.0d, 1.0d, 0.01d, () -> {
            return this.af.y() && this.hI.u() && this.ec.al() == EnumC0145l.aN;
        }));
        this.ep = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 1676017688), false, () -> {
            return this.af.y() && this.ec.al() == EnumC0145l.aN;
        }));
        this.er = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-1650589671)), 0.05d, 0.0d, 1.0d, 0.01d, () -> {
            return this.af.y() && this.ep.u() && this.ec.al() == EnumC0145l.aN;
        }));
        this.es = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 1901002778), true, () -> {
            return this.af.y() && this.ep.u() && this.ec.al() == EnumC0145l.aN;
        }));
        this.dA = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-1426587621)), 30, 0, 50, () -> {
            return this.af.y() && this.ep.u() && this.es.u() && this.ec.al() == EnumC0145l.aN;
        }));
        this.et = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-2001534948)), 10, 0, 100, () -> {
            return this.af.y() && this.ep.u() && this.ec.al() == EnumC0145l.aN;
        }));
        this.f112io = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 1754791965), true, () -> {
            return this.ec.al() == EnumC0145l.aO;
        }));
        this.wI = bA(new a.a.a.b.a.b.b.d((String) DQ((char) 1861877790), true, () -> {
            return this.ec.al() == EnumC0145l.aO && this.f112io.u();
        }));
        this.wJ = by(new a.a.a.b.a.b.b.a((String) DQ((char) 1436876831), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.ec.al() == EnumC0145l.aO && this.f112io.u();
        }).f(true));
        this.is = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-2054946784)), 1.5d, 0.01d, 3.0d, 0.01d, () -> {
            return this.ec.al() == EnumC0145l.aO && this.f112io.u();
        }));
        this.iq = by(new a.a.a.b.a.b.b.a((String) DQ((char) (-1486749663)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100), () -> {
            return this.ec.al() == EnumC0145l.aO && this.f112io.u();
        }).f(true));
        this.nK = bz(new a.a.a.b.a.b.b.f((String) DQ((char) (-47513566)), 0.2d, 0.01d, 1.0d, 0.01d, () -> {
            return this.ec.al() == EnumC0145l.aO && this.f112io.u();
        }));
        this.wK = bz(new a.a.a.b.a.b.b.f((String) DQ((char) 1144127523), 0.3d, 0.0d, 2.0d, 0.01d, () -> {
            return this.ec.al() == EnumC0145l.aO && this.f112io.u();
        }).X((String) DQ((char) (-1859977180))));
        this.iv = bz(new a.a.a.b.a.b.b.f((String) DQ((char) 2061762597), 0.2d, 0.01d, 1.0d, 0.01d, () -> {
            return this.ec.al() == EnumC0145l.aO && this.f112io.u();
        }));
        this.iW = new C0031b();
        this.eY = new C0031b();
        this.bO = new C0031b();
        this.fc = new C0031b();
        this.iV = new C0031b();
        this.cO = null;
        this.jg = 0.0d;
        this.Or = null;
        aU((String) DQ((char) (-113704922)));
        Om = this;
    }

    public native void iV(class_2338 pos);

    private native void iI(class_2338 pos);

    private native boolean jb(class_2338 pos);

    public native boolean qP(class_2338 pos);

    private native int DM();

    private native boolean DL(class_2338 pos);

    @a.a.a.a.a.b.b
    public void al(a.a.a.a.a.a.aa event) {
        if (this.af.u() && this.ep.u() && this.cO != null) {
            event.g(this.cO, this.er.P(), this.et.P());
        }
    }

    private native void iU(class_2338 pos);

    private native int rb();

    public native boolean iZ(class_2338 pos, boolean ignoreCrystal, boolean ignoreItem);

    private native boolean iA(class_1657 player);

    @Override // a.a.a.b.a.b
    public void bq() {
        if (this.wP.u()) {
            am();
        }
    }

    private static native Object DQ(char c);
}
