package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/aB.class */
public class aB extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.i QU;
    private int Ro;
    private final a.a.a.b.a.b.b.d QZ;
    private final a.a.a.b.a.b.b.d lw;
    private final a.a.a.b.a.b.b.i QT;
    private final List xQ;
    private final a.a.a.b.a.b.b.d QW;
    private final a.a.a.b.a.b.b.i QS;
    private final C0031b O;
    private final a.a.a.b.a.b.b.f Rh;
    private final a.a.a.b.a.b.b.f Rf;
    private final a.a.a.b.a.b.b.f Rd;
    public static aB QR;
    private final a.a.a.b.a.b.b.f Rg;
    private final a.a.a.b.a.b.b.d bG;
    private final a.a.a.b.a.b.b.d QX;
    private final a.a.a.b.a.b.b.f Rj;
    private final a.a.a.b.a.b.b.f Rl;
    private final a.a.a.b.a.b.b.d ft;
    private final a.a.a.b.a.b.b.d Rb;
    private final a.a.a.b.a.b.b.f GH;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.d Re;
    private final a.a.a.b.a.b.b.d EG;
    private final a.a.a.b.a.b.b.d bK;
    private final a.a.a.b.a.b.b.d eJ;
    private final a.a.a.b.a.b.b.d fp;
    private int Rn;
    private final a.a.a.b.a.b.b.d fo;
    private final a.a.a.b.a.b.b.d fr;
    private final a.a.a.b.a.b.b.f Ri;
    private final a.a.a.b.a.b.b.f sa;
    private final a.a.a.b.a.b.b.f cf;
    private final a.a.a.b.a.b.b.d QY;
    private final C0031b QN;
    private class_243 Rm;
    private final a.a.a.b.a.b.b.f Rk;
    private class_2338 Rp;
    private final a.a.a.b.a.b.b.d Ra;
    private int cg;
    private final a.a.a.b.a.b.b.f QV;
    private final a.a.a.b.a.b.b.d Ps;
    private final a.a.a.b.a.b.b.d eo;
    private final a.a.a.b.a.b.b.f Rc;
    public static boolean $skidonion$688705739;

    private native boolean FM(class_2338 pos);

    private native int cl();

    private native boolean cj(class_2338 pos);

    private native boolean FH();

    private native void FI(class_2338 pos, boolean rotate);

    private native void mC(class_2338 offPos);

    @Override // a.a.a.b.a.b
    public void v() {
        this.Rn = 0;
        this.Ro = 0;
        this.Rp = null;
    }

    private native boolean FN(class_2338 pos);

    private native boolean FK(class_2338 pos);

    @a.a.a.a.a.b.b
    public void nE(C0025v event) {
        if ((!this.bK.u() || a.a.a.a.b.d.b.zk()) && event.s()) {
            if (!this.Ps.u() && this.ft.u() && Bh.field_1724.field_3913.field_3904) {
                bl();
                return;
            }
            if (Addon.g.iA(Bh.field_1724)) {
                this.QN.a();
                return;
            }
            if (this.bG.u() && a.a.a.a.b.d.b.bH()) {
                return;
            }
            if (!(a.a.a.b.a.a.c.g.kn.bb() && a.a.a.b.a.a.c.g.kn.kZ()) && this.QN.e(this.QV.O())) {
                if ((this.Ps.u() || this.O.e(this.bA.O())) && Bh.field_1724.method_24828()) {
                    if (!this.QW.u() || a.a.a.a.b.i.f.JF(Bh.field_1724, new class_238(a.a.a.a.b.d.b.zs(true).method_10074()))) {
                        if (this.QX.u() && a.a.a.a.b.d.b.zn()) {
                            if (this.Ps.u()) {
                                bl();
                                return;
                            }
                            return;
                        }
                        if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
                            return;
                        }
                        if (!this.Rb.u()) {
                            FO(cl(), true, false);
                            return;
                        }
                        if (this.Rp != null && FL(this.Rp)) {
                            bl();
                            return;
                        }
                        if (this.Ro > 0) {
                            this.Ro--;
                            return;
                        }
                        this.Ro = this.Rd.Q();
                        class_2338 class_2338VarFO = FO(cl(), false, false);
                        if (class_2338VarFO != null) {
                            this.Rp = class_2338VarFO;
                        }
                        this.Rn++;
                        if (this.Rn >= this.Rc.Q()) {
                            bl();
                        }
                    }
                }
            }
        }
    }

    public native class_2338 FO(int block, boolean disableAfter, boolean forceUp);

    private native boolean FL(class_2338 pos);

    private native void ci(int slot);

    static {
        ___.___(387, aB.class);
        ____.___387_170(aB.class);
    }

    private native boolean ck(class_2338 pos);

    private static /* synthetic */ class_2596 FP(class_1268 hand, class_3965 result, int id) {
        return new class_2885(hand, result, id);
    }

    public native void FJ(class_2338 pos, class_2350 side, boolean rotate, class_1268 hand, boolean packet);

    public aB() {
        super((String) FQ((char) (-1127874559)), a.a.a.b.a.h.eF);
        this.QS = bB(new a.a.a.b.a.b.b.i((String) FQ((char) 1835859970), EnumC0113aa.ip));
        this.QT = bB(new a.a.a.b.a.b.b.i((String) FQ((char) 1359544323), aE.mw));
        this.QU = bB(new a.a.a.b.a.b.b.i((String) FQ((char) 24051716), aE.mu));
        this.xQ = new ArrayList();
        this.O = new C0031b();
        this.QN = new C0031b();
        this.Ps = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 1458700293), true));
        this.ft = bA(new a.a.a.b.a.b.b.d((String) FQ((char) (-510001146)), true, () -> {
            return !this.Ps.u();
        }));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) FQ((char) 54722567), 500, 0, 1000, () -> {
            return !this.Ps.u();
        }));
        this.QV = bz(new a.a.a.b.a.b.b.f((String) FQ((char) 2017918984), 0, 0, 500));
        this.eJ = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 2037055497), true));
        this.QW = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 1588789258), false));
        this.QX = bA(new a.a.a.b.a.b.b.d((String) FQ((char) (-135004149)), false));
        this.QY = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 1730019340), false));
        this.QZ = bA(new a.a.a.b.a.b.b.d((String) FQ((char) (-346750963)), false));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 992346126), false));
        this.eo = bA(new a.a.a.b.a.b.b.d((String) FQ((char) (-1135673329)), true));
        this.Ra = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 1453326352), false));
        this.fo = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 1001193489), true));
        this.lw = bA(new a.a.a.b.a.b.b.d((String) FQ((char) (-1737687022)), true));
        this.cf = bz(new a.a.a.b.a.b.b.f((String) FQ((char) 1147207699), 4.0d, 1.0d, 4.0d, 1.0d));
        this.fp = bA(new a.a.a.b.a.b.b.d((String) FQ((char) (-892076012)), true));
        this.Rb = bA(new a.a.a.b.a.b.b.d((String) FQ((char) (-1112473579)), false).l((String) FQ((char) 830341142)));
        String str = (String) FQ((char) (-1389821929));
        a.a.a.b.a.b.b.d dVar = this.Rb;
        Objects.requireNonNull(dVar);
        this.Rc = bz(new a.a.a.b.a.b.b.f(str, 1.0d, 1.0d, 4.0d, 1.0d, dVar::u).l((String) FQ((char) (-1142095848))));
        String str2 = (String) FQ((char) 261685273);
        a.a.a.b.a.b.b.d dVar2 = this.Rb;
        Objects.requireNonNull(dVar2);
        this.Rd = bz(new a.a.a.b.a.b.b.f(str2, 4.0d, 0.0d, 40.0d, 1.0d, dVar2::u).X((String) FQ((char) 731512858)).l((String) FQ((char) (-1380515813))));
        String str3 = (String) FQ((char) 540672028);
        a.a.a.b.a.b.b.d dVar3 = this.Ps;
        Objects.requireNonNull(dVar3);
        this.EG = bA(new a.a.a.b.a.b.b.d(str3, true, dVar3::u));
        this.Re = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 1120141341), true).B());
        String str4 = (String) FQ((char) 442236958);
        a.a.a.b.a.b.b.d dVar4 = this.Re;
        Objects.requireNonNull(dVar4);
        this.fr = bA(new a.a.a.b.a.b.b.d(str4, true, dVar4::y));
        String str5 = (String) FQ((char) (-1252720609));
        a.a.a.b.a.b.b.d dVar5 = this.Re;
        Objects.requireNonNull(dVar5);
        this.Rf = bz(new a.a.a.b.a.b.b.f(str5, 0.25d, 0.0d, 1.0d, 0.001d, dVar5::y));
        String str6 = (String) FQ((char) (-882835424));
        a.a.a.b.a.b.b.d dVar6 = this.Re;
        Objects.requireNonNull(dVar6);
        this.GH = bz(new a.a.a.b.a.b.b.f(str6, 0.25d, 0.0d, 1.0d, 0.001d, dVar6::y));
        String str7 = (String) FQ((char) 1790836769);
        a.a.a.b.a.b.b.d dVar7 = this.Re;
        Objects.requireNonNull(dVar7);
        this.Rg = bz(new a.a.a.b.a.b.b.f(str7, 0.25d, 0.0d, 1.0d, 0.001d, dVar7::y));
        String str8 = (String) FQ((char) (-1639514078));
        a.a.a.b.a.b.b.d dVar8 = this.Re;
        Objects.requireNonNull(dVar8);
        this.Rh = bz(new a.a.a.b.a.b.b.f(str8, 0.25d, 0.0d, 1.0d, 0.001d, dVar8::y));
        String str9 = (String) FQ((char) 1824260131);
        a.a.a.b.a.b.b.d dVar9 = this.Re;
        Objects.requireNonNull(dVar9);
        this.sa = bz(new a.a.a.b.a.b.b.f(str9, 0.01d, 0.0d, 1.0d, 0.001d, dVar9::y));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) FQ((char) 669646884), true));
        this.Ri = bz(new a.a.a.b.a.b.b.f((String) FQ((char) (-415629275)), 3.0d, 0.0d, 10.0d, 0.1d, () -> {
            return this.QT.al() == aE.mu || this.QU.al() == aE.mu;
        }));
        this.Rj = bz(new a.a.a.b.a.b.b.f((String) FQ((char) (-220659674)), 3.0d, 0.0d, 10.0d, 0.1d, () -> {
            return this.QT.al() == aE.mu || this.QU.al() == aE.mu;
        }));
        this.Rk = bz(new a.a.a.b.a.b.b.f((String) FQ((char) 438239271), 3.0d, 0.0d, 10.0d, 0.1d, () -> {
            return this.QT.al() == aE.mu || this.QU.al() == aE.mu;
        }));
        this.Rl = bz(new a.a.a.b.a.b.b.f((String) FQ((char) 802291752), 2.0d, 0.0d, 10.0d, 0.1d, () -> {
            return this.QT.al() == aE.mu || this.QU.al() == aE.mu;
        }));
        this.cg = 0;
        this.Rn = 0;
        this.Ro = 0;
        this.Rp = null;
        aU((String) FQ((char) (-116129751)));
        QR = this;
    }

    private static native Object FQ(char c);
}
