package a.a.a.b.a.a.f;

import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/e.class */
public class C0071e extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.f fE;
    boolean gc;
    private final a.a.a.b.a.b.b.a fU;
    private final a.a.a.b.a.b.b.a fP;
    private final a.a.a.b.a.b.b.a fT;
    private List gh;
    private List ge;
    private final a.a.a.b.a.b.b.a fR;
    private final a.a.a.b.a.b.b.a fQ;
    public final a.a.a.b.a.b.b.f fF;
    public final a.a.a.b.a.b.b.f fB;
    private final a.a.a.b.a.b.b.a fK;
    private final a.a.a.b.a.b.b.a fM;
    public final a.a.a.b.a.b.b.f fA;
    private final a.a.a.b.a.b.b.a fO;
    private final a.a.a.b.a.b.b.a fS;
    private final C0031b O;
    private List gg;
    private final List ga;
    private List gf;
    public final a.a.a.b.a.b.b.d fG;
    private final a.a.a.b.a.b.b.a fL;
    public final a.a.a.b.a.b.b.d fD;
    private final List fY;
    private final a.a.a.b.a.b.b.f fW;
    private final a.a.a.b.a.b.b.a fN;
    private final a.a.a.b.a.b.b.a fH;
    private final List fZ;
    private final a.a.a.b.a.b.b.a fJ;
    private final List fX;
    private List gd;
    private final a.a.a.b.a.b.b.a fV;
    private final List gb;
    public final a.a.a.b.a.b.b.f fC;
    private final a.a.a.b.a.b.b.a fI;
    public static C0071e fz;
    public static boolean $skidonion$13078454;

    static {
        ___.___(62, C0071e.class);
        ____.___62_00(C0071e.class);
    }

    private boolean gT(class_2338 pos) {
        return Bh.field_1687.method_8320(pos).method_26204() == class_2246.field_9987;
    }

    R gU(class_2338 pos) {
        if (Bh.field_1687.method_22347(pos) && ((!this.fD.u() || pos.method_10264() == Bh.field_1724.method_31478() - 1 || pos.method_10264() == Bh.field_1724.method_31478()) && Addon.f.he(pos.method_10084()))) {
            return R.oo;
        }
        int i = 0;
        boolean z = true;
        for (class_2350 class_2350Var : class_2350.values()) {
            if (class_2350Var != class_2350.field_11036 && class_2350Var != class_2350.field_11033 && Addon.f.he(pos.method_10093(class_2350Var))) {
                if (Bh.field_1687.method_8320(pos.method_10093(class_2350Var)).method_26204() != class_2246.field_9987) {
                    z = false;
                }
                i++;
            }
        }
        if (Bh.field_1687.method_22347(pos) && Bh.field_1687.method_22347(pos.method_10084()) && Bh.field_1687.method_22347(pos.method_10086(2)) && i > 3 && a.a.a.a.b.i.f.JF(Bh.field_1724, new class_238(pos.method_10074()))) {
            return z ? R.oq : R.op;
        }
        return Addon.f.hc(pos) ? R.op : R.on;
    }

    private void gV(class_4587 matrixStack, List list, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a fade, a.a.a.b.a.b.b.a box, double height) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            class_2338 class_2338Var = (class_2338) it.next();
            double dMethod_1022 = Bh.field_1724.method_19538().method_1022(class_2338Var.method_46558());
            double dMax = dMethod_1022 > this.fA.O() ? Math.max(Math.min(1.0d, 1.0d - ((dMethod_1022 - this.fA.O()) / (this.fB.O() - this.fA.O()))), 0.0d) : 1.0d;
            class_238 class_238Var = new class_238(class_2338Var.method_10263(), class_2338Var.method_10264(), class_2338Var.method_10260(), class_2338Var.method_10263() + 1, ((double) class_2338Var.method_10264()) + height, class_2338Var.method_10260() + 1);
            if (fill.f) {
                if (fade.f) {
                    a.a.a.a.b.b.o.Dt(matrixStack, class_238Var, a.a.a.a.b.b.l.d(fill.a(), (int) (((double) fill.a().getAlpha()) * dMax)), a.a.a.a.b.b.l.d(fade.a(), (int) (((double) fade.a().getAlpha()) * dMax)));
                } else {
                    a.a.a.a.b.b.o.Dn(matrixStack, class_238Var, a.a.a.a.b.b.l.d(fill.a(), (int) (((double) fill.a().getAlpha()) * dMax)));
                }
            }
            if (box.f) {
                a.a.a.a.b.b.o.Do(matrixStack, class_238Var, a.a.a.a.b.b.l.d(box.a(), (int) (((double) box.a().getAlpha()) * dMax)));
            }
        }
    }

    public C0071e() {
        super((String) gW((char) (-184483840)), a.a.a.b.a.h.eH);
        this.fA = bz(new a.a.a.b.a.b.b.f((String) gW((char) (-213057535)), 5.0d, 1.0d, 20.0d));
        this.fB = bz(new a.a.a.b.a.b.b.f((String) gW((char) 1487667202), 6.0d, 1.0d, 20.0d));
        this.fC = bz(new a.a.a.b.a.b.b.f((String) gW((char) 536346627), 1.0d, -3.0d, 3.0d, 0.01d));
        this.fD = bA(new a.a.a.b.a.b.b.d((String) gW((char) (-47579132)), true));
        this.fE = bz(new a.a.a.b.a.b.b.f((String) gW((char) (-1456340987)), 1.0d, -3.0d, 3.0d, 0.1d));
        this.fF = bz(new a.a.a.b.a.b.b.f((String) gW((char) 1421672454), 3.0d, -3.0d, 3.0d, 0.1d));
        this.fG = bA(new a.a.a.b.a.b.b.d((String) gW((char) (-985137145)), true));
        this.fH = by(new a.a.a.b.a.b.b.a((String) gW((char) 1562837000), new Color(148, 0, 0, 100)).f(true));
        this.fI = by(new a.a.a.b.a.b.b.a((String) gW((char) 263979017), new Color(148, 0, 0, 100)).f(true));
        this.fJ = by(new a.a.a.b.a.b.b.a((String) gW((char) 1657274378), new Color(148, 0, 0, 0)).f(true));
        this.fK = by(new a.a.a.b.a.b.b.a((String) gW((char) 1629618187), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 50)).f(true));
        this.fL = by(new a.a.a.b.a.b.b.a((String) gW((char) 875364364), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 100)).f(true));
        this.fM = by(new a.a.a.b.a.b.b.a((String) gW((char) 1535377421), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 0)).f(true));
        this.fN = by(new a.a.a.b.a.b.b.a((String) gW((char) (-1073348594)), new Color(8, avcodec.AV_CODEC_ID_SGA_VIDEO, 79, 50)).f(true));
        this.fO = by(new a.a.a.b.a.b.b.a((String) gW((char) 1934426127), new Color(8, avcodec.AV_CODEC_ID_SGA_VIDEO, 79, 100)).f(true));
        this.fP = by(new a.a.a.b.a.b.b.a((String) gW((char) (-1151205360)), new Color(8, avcodec.AV_CODEC_ID_SGA_VIDEO, 79, 100)).f(true));
        this.fQ = by(new a.a.a.b.a.b.b.a((String) gW((char) (-701693935)), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 128)).f(true));
        this.fR = by(new a.a.a.b.a.b.b.a((String) gW((char) (-2076245998)), new Color(0, 225, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.fS = by(new a.a.a.b.a.b.b.a((String) gW((char) (-1918042093)), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 64)).f(true));
        this.fT = by(new a.a.a.b.a.b.b.a((String) gW((char) (-130416620)), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 128)).f(true));
        this.fU = by(new a.a.a.b.a.b.b.a((String) gW((char) (-1040908267)), new Color(0, 225, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.fV = by(new a.a.a.b.a.b.b.a((String) gW((char) 1926627350), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 64)).f(true));
        this.fW = bz(new a.a.a.b.a.b.b.f((String) gW((char) 169017367), 50, 0, 1000));
        this.fX = new ArrayList();
        this.fY = new ArrayList();
        this.fZ = new ArrayList();
        this.ga = new ArrayList();
        this.gb = new ArrayList();
        this.O = new C0031b();
        this.gc = false;
        this.gd = new ArrayList();
        this.ge = new ArrayList();
        this.gf = new ArrayList();
        this.gg = new ArrayList();
        this.gh = new ArrayList();
        aU((String) gW((char) (-2061303784)));
        fz = this;
    }

    @Override // a.a.a.b.a.b
    public void bq() {
        if (bG() || this.gc || !this.O.e(this.fW.O())) {
            return;
        }
        this.gd = new ArrayList(this.fX);
        this.ge = new ArrayList(this.fY);
        this.gf = new ArrayList(this.fZ);
        this.gg = new ArrayList(this.ga);
        this.gh = new ArrayList(this.gb);
        this.O.a();
        this.fY.clear();
        this.fX.clear();
        this.fZ.clear();
        this.ga.clear();
        this.gb.clear();
        for (class_2338 class_2338Var : a.a.a.a.b.i.f.Jz(this.fB.P(), Bh.field_1724.method_19538())) {
            if (gT(class_2338Var) && gT(class_2338Var.method_10086(2)) && gT(class_2338Var.method_10074())) {
                class_2350 class_2350VarGS = gS(class_2338Var);
                if (class_2350VarGS != null || !this.fG.u()) {
                    this.ga.add(class_2338Var);
                }
                if (class_2350VarGS != null) {
                    this.gb.add(class_2338Var.method_10093(class_2350VarGS));
                }
            }
            R rGU = gU(class_2338Var);
            if (rGU == R.oq) {
                this.fY.add(class_2338Var);
            } else if (rGU == R.op) {
                this.fX.add(class_2338Var);
            } else if (rGU == R.oo) {
                this.fZ.add(class_2338Var);
            }
        }
    }

    private class_2350 gS(class_2338 pos) {
        double dMethod_1022 = Double.MAX_VALUE;
        class_2350 class_2350Var = null;
        for (class_2350 class_2350Var2 : class_2350.values()) {
            if (class_2350Var2 != class_2350.field_11036 && class_2350Var2 != class_2350.field_11033) {
                class_2338 class_2338VarMethod_10093 = pos.method_10093(class_2350Var2);
                if (a.a.a.a.b.i.f.JE(new class_238(class_2338VarMethod_10093.method_10074())) && !a.a.a.a.b.i.f.JE(new class_238(class_2338VarMethod_10093)) && !a.a.a.a.b.i.f.JE(new class_238(class_2338VarMethod_10093.method_10084()))) {
                    if (class_2350Var == null) {
                        class_2350Var = class_2350Var2;
                        dMethod_1022 = Bh.field_1724.method_33571().method_1022(class_2338VarMethod_10093.method_46558());
                    } else if (Bh.field_1724.method_33571().method_1022(class_2338VarMethod_10093.method_46558()) < dMethod_1022) {
                        class_2350Var = class_2350Var2;
                        dMethod_1022 = Bh.field_1724.method_33571().method_1022(class_2338VarMethod_10093.method_46558());
                    }
                }
            }
        }
        return class_2350Var;
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        this.gc = true;
        gV(matrixStack, this.ge, this.fN, this.fP, this.fO, this.fE.O());
        gV(matrixStack, this.gf, this.fH, this.fJ, this.fI, this.fC.O());
        gV(matrixStack, this.gd, this.fK, this.fM, this.fL, this.fE.O());
        gV(matrixStack, this.gg, this.fQ, this.fS, this.fR, this.fF.O());
        gV(matrixStack, this.gh, this.fT, this.fV, this.fU, this.fE.O());
        this.gc = false;
    }

    private static native Object gW(char c);
}
