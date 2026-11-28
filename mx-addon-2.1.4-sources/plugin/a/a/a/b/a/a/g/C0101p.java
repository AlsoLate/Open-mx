package a.a.a.b.a.a.g;

import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_1747;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import org.lwjgl.opengl.GL11;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/p.class */
public class C0101p extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f et;
    public final a.a.a.b.a.b.b.a H;
    private final C0031b O;
    private final a.a.a.b.a.b.b.d nL;
    private final a.a.a.b.a.b.b.f er;
    private final a.a.a.b.a.b.b.d nH;
    private final a.a.a.b.a.b.b.d fo;
    private final a.a.a.b.a.b.b.d ep;
    private static class_243 nF;

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    private final a.a.a.b.a.b.b.d f103io;
    private final a.a.a.b.a.b.b.d eq;
    public final a.a.a.b.a.b.b.f nG;
    public final a.a.a.b.a.b.b.a nJ;
    private final a.a.a.b.a.b.b.d nM;
    private final a.a.a.b.a.b.b.f dA;
    private final a.a.a.b.a.b.b.d af;
    private class_243 nP;
    private class_2338 nQ;
    private final a.a.a.b.a.b.b.d es;
    private final C0031b nO;
    public final a.a.a.b.a.b.b.f nK;
    private final a.a.a.b.a.b.b.d nN;
    private final a.a.a.b.a.b.b.d nI;
    public static C0101p nE;
    public static boolean $skidonion$2011260565;

    static {
        ___.___(116, C0101p.class);
        ____.___116_30(C0101p.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (this.f103io.u()) {
            if (this.nL.u()) {
                GL11.glEnable(3042);
                double d = 0.0d;
                while (true) {
                    double d2 = d;
                    if (d2 >= 0.8d) {
                        break;
                    }
                    C0107v.oI(matrixStack, a.a.a.a.b.b.l.d(this.H.a(), (int) Math.min(((double) (this.H.a().getAlpha() * 2)) / (0.8d / 0.01d), 255.0d)), d2, new class_243(C0030a.h(Bh.field_1724.field_6038, Bh.field_1724.method_23317(), Bh.method_60646().method_60637(true)), C0030a.h(Bh.field_1724.field_5971, Bh.field_1724.method_23318(), Bh.method_60646().method_60637(true)), C0030a.h(Bh.field_1724.field_5989, Bh.field_1724.method_23321(), Bh.method_60646().method_60637(true))), 5);
                    d = d2 + 0.01d;
                }
                GL11.glDisable(3042);
            }
            if (this.nQ != null) {
                class_243 class_243VarMethod_46558 = this.nQ.method_46558();
                nF = nF == null ? class_243VarMethod_46558 : new class_243(a.a.a.a.b.a.w.uW(nF.method_10216(), class_243VarMethod_46558.field_1352, this.nK.O()), a.a.a.a.b.a.w.uW(nF.method_10214(), class_243VarMethod_46558.field_1351, this.nK.O()), a.a.a.a.b.a.w.uW(nF.method_10215(), class_243VarMethod_46558.field_1350, this.nK.O()));
                a.a.a.a.b.b.o.Dr(matrixStack, new class_238(nF.method_1031(0.5d, 0.5d, 0.5d), nF.method_1031(-0.5d, -0.5d, -0.5d)), a.a.a.a.b.b.l.d(this.H.a(), this.H.a().getAlpha()), a.a.a.a.b.b.l.d(this.nJ.a(), this.nJ.a().getAlpha()), this.nN.u(), this.nM.u());
            }
        }
    }

    private native boolean fK();

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        int iAf = Bh.field_1724.method_6047().method_7909() instanceof class_1747 ? a.a.a.a.b.d.c.Af() : a.a.a.a.b.d.c.Ak();
        if (iAf == -1) {
            return;
        }
        class_2338 class_2338VarMethod_10074 = Bh.field_1724.method_24515().method_10074();
        if (a.a.a.a.b.i.f.IS(class_2338VarMethod_10074, false)) {
            int i = Bh.field_1724.method_31548().field_7545;
            if (a.a.a.a.b.i.f.Jk(class_2338VarMethod_10074) == null) {
                double dMethod_5707 = 1000.0d;
                class_2338 class_2338VarMethod_10093 = null;
                for (class_2350 class_2350Var : class_2350.values()) {
                    if (class_2350Var != class_2350.field_11036 && a.a.a.a.b.i.f.cj(class_2338VarMethod_10074.method_10093(class_2350Var)) && (class_2338VarMethod_10093 == null || Bh.field_1724.method_5707(class_2338VarMethod_10074.method_10093(class_2350Var).method_46558()) < dMethod_5707)) {
                        class_2338VarMethod_10093 = class_2338VarMethod_10074.method_10093(class_2350Var);
                        dMethod_5707 = Bh.field_1724.method_5707(class_2338VarMethod_10074.method_10093(class_2350Var).method_46558());
                    }
                }
                if (class_2338VarMethod_10093 == null) {
                    return;
                } else {
                    class_2338VarMethod_10074 = class_2338VarMethod_10093;
                }
            }
            if (this.af.u()) {
                class_2350 class_2350VarJk = a.a.a.a.b.i.f.Jk(class_2338VarMethod_10074);
                this.nP = class_2338VarMethod_10074.method_10093(class_2350VarJk).method_46558().method_1031(((double) class_2350VarJk.method_10153().method_10163().method_10263()) * 0.5d, ((double) class_2350VarJk.method_10153().method_10163().method_10264()) * 0.5d, ((double) class_2350VarJk.method_10153().method_10163().method_10260()) * 0.5d);
                this.O.a();
                if (!fP(this.nP)) {
                    return;
                }
            }
            a.a.a.a.b.d.c.zU(iAf);
            a.a.a.a.b.i.f.Jb(class_2338VarMethod_10074, false, this.fo.u());
            a.a.a.a.b.d.c.zU(i);
            if (this.af.u()) {
                Addon.m.Ck();
            }
            this.nQ = class_2338VarMethod_10074;
            if (!this.nH.u() || !Bh.field_1690.field_1903.method_1434() || a.a.a.a.b.d.a.V()) {
                this.nO.a();
                return;
            }
            a.a.a.a.b.d.a.af(0.42d);
            a.a.a.a.b.d.a.ad(0.0d);
            a.a.a.a.b.d.a.ah(0.0d);
            if (this.nO.h(1500L)) {
                a.a.a.a.b.d.a.af(-0.28d);
                this.nO.a();
            }
        }
    }

    public C0101p() {
        super((String) mJ((char) (-1090977792)), a.a.a.b.a.h.eI);
        this.nG = bz(new a.a.a.b.a.b.b.f((String) mJ((char) (-1576927231)), 1000.0d, 0.0d, 3000.0d, 10.0d));
        this.nH = bA(new a.a.a.b.a.b.b.d((String) mJ((char) (-742522878)), true));
        this.fo = bA(new a.a.a.b.a.b.b.d((String) mJ((char) 1544814595), false));
        this.nI = bA(new a.a.a.b.a.b.b.d((String) mJ((char) (-652738556)), false));
        this.af = bA(new a.a.a.b.a.b.b.d((String) mJ((char) (-228786171)), true).B());
        this.ep = bA(new a.a.a.b.a.b.b.d((String) mJ((char) 2109997062), false, () -> {
            return this.af.y() && this.af.y();
        }).B());
        this.eq = bA(new a.a.a.b.a.b.b.d((String) mJ((char) (-1696464889)), true, () -> {
            return this.af.y() && this.ep.y() && this.af.y();
        }));
        this.er = bz(new a.a.a.b.a.b.b.f((String) mJ((char) (-1046216696)), 0.05d, 0.0d, 1.0d, 0.01d, () -> {
            return this.af.y() && this.ep.y();
        }));
        this.es = bA(new a.a.a.b.a.b.b.d((String) mJ((char) (-846462967)), true, () -> {
            return this.af.y() && this.ep.y();
        }).B());
        this.dA = bz(new a.a.a.b.a.b.b.f((String) mJ((char) (-1300561910)), 20.0d, 0.0d, 360.0d, 0.1d, () -> {
            return this.es.y() && this.af.y() && this.ep.y();
        }));
        this.et = bz(new a.a.a.b.a.b.b.f((String) mJ((char) 1585053707), 10, 0, 100, () -> {
            return this.af.y() && this.ep.y();
        }));
        this.f103io = bA(new a.a.a.b.a.b.b.d((String) mJ((char) 1583808524), true).B());
        String str = (String) mJ((char) 543490061);
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100);
        a.a.a.b.a.b.b.d dVar = this.f103io;
        Objects.requireNonNull(dVar);
        this.H = by(new a.a.a.b.a.b.b.a(str, color, dVar::y));
        String str2 = (String) mJ((char) 1910505486);
        Color color2 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100);
        a.a.a.b.a.b.b.d dVar2 = this.f103io;
        Objects.requireNonNull(dVar2);
        this.nJ = by(new a.a.a.b.a.b.b.a(str2, color2, dVar2::y));
        String str3 = (String) mJ((char) (-1687748593));
        a.a.a.b.a.b.b.d dVar3 = this.f103io;
        Objects.requireNonNull(dVar3);
        this.nK = bz(new a.a.a.b.a.b.b.f(str3, 0.2d, 0.01d, 1.0d, 0.01d, dVar3::y));
        String str4 = (String) mJ((char) (-1668481008));
        a.a.a.b.a.b.b.d dVar4 = this.f103io;
        Objects.requireNonNull(dVar4);
        this.nL = bA(new a.a.a.b.a.b.b.d(str4, true, dVar4::y));
        String str5 = (String) mJ((char) (-1167982575));
        a.a.a.b.a.b.b.d dVar5 = this.f103io;
        Objects.requireNonNull(dVar5);
        this.nM = bA(new a.a.a.b.a.b.b.d(str5, true, dVar5::y));
        String str6 = (String) mJ((char) 896204818);
        a.a.a.b.a.b.b.d dVar6 = this.f103io;
        Objects.requireNonNull(dVar6);
        this.nN = bA(new a.a.a.b.a.b.b.d(str6, true, dVar6::y));
        this.O = new C0031b();
        this.nO = new C0031b();
        aU((String) mJ((char) 1664352275));
        nE = this;
    }

    @a.a.a.a.a.b.b(c = -100)
    public void bX(a.a.a.a.a.a.V event) {
        if (this.nI.u()) {
            C.Ay.bX(event);
        }
    }

    private native boolean fP(class_243 directionVec);

    @Override // a.a.a.b.a.b
    public void v() {
        nF = null;
        this.nQ = null;
    }

    @a.a.a.a.a.b.b
    public void mI(a.a.a.a.a.a.aa event) {
        if (!this.af.u() || this.O.h(this.nG.Q()) || this.nP == null) {
            return;
        }
        event.g(this.nP, this.er.P(), this.et.P());
    }

    private static native Object mJ(char c);
}
