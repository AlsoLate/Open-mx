package a.a.a.b.a.a.a;

import a.a.a.a.a.a.A;
import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0019p;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.V;
import a.a.a.a.a.a.W;
import a.a.a.a.a.a.ab;
import a.a.a.a.b.a.C0031b;
import a.a.a.a.b.a.C0040k;
import a.a.a.b.a.a.h.C0123ak;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2663;
import net.minecraft.class_2824;
import net.minecraft.class_2886;
import net.minecraft.class_4587;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/c.class */
public class c extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f cA;
    private final a.a.a.b.a.b.b.d co;
    private boolean cX;
    private final a.a.a.b.a.b.b.d cH;
    private final a.a.a.b.a.b.b.f cv;
    float cQ;
    private ArrayList cS;
    private final a.a.a.b.a.b.b.f cx;
    private final a.a.a.b.a.b.b.f cE;
    boolean cP;
    private n cV;
    private final a.a.a.b.a.b.b.f cn;
    private final a.a.a.b.a.b.b.f bA;
    public static c ch;
    private double dg;
    private class_243 cO;
    private double di;
    private final a.a.a.b.a.b.b.f cu;
    private final a.a.a.b.a.b.b.f cD;
    private final a.a.a.b.a.b.b.f cF;
    private final a.a.a.b.a.b.b.d cm;
    private final C0031b de;
    private class_243 cY;
    private double cZ;
    private final a.a.a.b.a.b.b.d ct;
    private final C0031b cK;
    float cR;
    private final C0031b cJ;
    private final a.a.a.b.a.b.b.f cr;
    private int cT;
    private boolean db;
    private final a.a.a.b.a.b.b.f cq;
    private final a.a.a.b.a.b.b.f ck;
    private boolean cU;
    private final a.a.a.b.a.b.b.f cG;
    private class_1657 da;
    private class_2338 cM;
    private double dd;
    private final a.a.a.b.a.b.b.f cy;
    private double dh;
    private final a.a.a.b.a.b.b.f cC;
    private final C0031b cW;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private final a.a.a.b.a.b.b.d f71cl;
    private v df;
    private final a.a.a.b.a.b.b.f bJ;
    private final a.a.a.b.a.b.b.f cj;
    private final a.a.a.b.a.b.b.f cs;
    private final C0031b bO;
    private final a.a.a.b.a.b.b.f cw;
    private r cI;
    private final a.a.a.b.a.b.b.f cp;
    private final a.a.a.b.a.b.b.f cz;
    private class_1309 cN;
    private double dj;
    private final C0031b cL;
    private boolean dc;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f cB;
    private final a.a.a.b.a.b.b.f ci;
    public static boolean $skidonion$319880963;

    private native void cB();

    @a.a.a.a.a.b.b
    private void cp(C0025v event) {
        if (this.j.aq(y.ph) && !bG() && event.t()) {
            if ((!this.f71cl.u() || Bh.field_1724.method_6047().method_7909() == class_1802.field_49814) && Bh.field_1724.method_23318() <= this.dg + this.ck.O()) {
                ct();
                Bh.field_1724.method_18800(Bh.field_1724.method_18798().field_1352, 0.0d, Bh.field_1724.method_18798().field_1350);
            }
        }
    }

    private native double cu();

    private native void cS();

    private native double cE();

    @Override // a.a.a.b.a.b
    public void z() {
        cI();
        this.db = false;
    }

    private native void cD();

    public native double cw();

    @a.a.a.a.a.b.b
    private void L(W event) {
        if (this.cO != null) {
            float[] fArrCF = a.a.a.c.a.x.CF(this.cO);
            event.c(fArrCF[0]);
            event.e(fArrCF[1]);
        }
    }

    private native ArrayList cW();

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (this.cS == null || this.cS.isEmpty()) {
            return;
        }
        Iterator it = this.cS.iterator();
        a.a.a.a.b.h.e eVar = (a.a.a.a.b.h.e) it.next();
        while (true) {
            a.a.a.a.b.h.e eVar2 = eVar;
            if (!it.hasNext()) {
                return;
            }
            a.a.a.a.b.h.e eVar3 = (a.a.a.a.b.h.e) it.next();
            a.a.a.a.b.b.o.Du(eVar2.y(), eVar3.y(), Color.RED);
            eVar = eVar3;
        }
    }

    public native boolean cT();

    private native void cQ();

    public native boolean cz(class_1297 target);

    private native void cO();

    private native void cI();

    public native void cL(class_2350 direction);

    private native void cV();

    private native void cJ();

    private native void cs();

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            return;
        }
        this.cV = n.hE;
        this.cI = r.jP;
        this.df = v.mT;
        this.dg = cu();
        this.dh = Bh.field_1724.method_23317();
        this.di = Bh.field_1724.method_23318() + ((double) Bh.field_1724.method_18381(Bh.field_1724.method_18376()));
        this.dj = Bh.field_1724.method_23321();
        this.cZ = 0.0d;
        this.cX = false;
        this.cY = Bh.field_1724.method_19538();
        this.cO = null;
        this.cN = null;
        this.cS.clear();
        this.cT = 0;
        this.cU = false;
        this.db = false;
        this.dc = false;
        this.dd = 1.0d;
        if (this.j.aq(y.pc)) {
            cG();
        }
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

    private static /* synthetic */ class_2596 db(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.MV, -90.0f);
    }

    private static /* synthetic */ class_2596 cY(float pitch, int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.MV, pitch);
    }

    private native void cM();

    @Override // a.a.a.b.a.b
    public String ak() {
        switch (((y) this.j.al()).ordinal()) {
            case 0:
                return this.cV.name();
            case 1:
                return this.cI.name();
            case 2:
                return String.valueOf((int) this.cZ);
            case 3:
                return this.cN != null ? this.cN.method_5477().getString() : String.valueOf((int) this.cZ);
            case 4:
            case 5:
            default:
                return null;
            case 6:
                return this.df.name();
            case 7:
                return this.ci.Q() + "x" + this.cj.Q();
        }
    }

    @a.a.a.a.a.b.b
    private void cn(V event) {
        class_2338 class_2338Var;
        if (this.j.aq(y.pg)) {
            this.cN = a.a.a.a.b.l.b.Ec(128.0d);
            if (this.cN == null) {
                this.df = v.mT;
                return;
            }
            class_243 class_243VarLm = C0040k.lm(this.cN, this.bJ.Q());
            double dAbs = Math.abs(this.cN.method_23317() - Bh.field_1724.method_23317());
            double dAbs2 = Math.abs(this.cN.method_23321() - Bh.field_1724.method_23321());
            class_243 class_243VarMethod_1031 = null;
            switch (this.df.ordinal()) {
                case 0:
                    class_243VarMethod_1031 = class_243VarLm.method_1031(0.0d, this.cF.O(), 0.0d);
                    if (dAbs < this.cG.O() && dAbs2 < this.cG.O() && Bh.field_1724.method_23318() - this.cN.method_23318() >= this.cF.O()) {
                        this.df = v.mS;
                    }
                    break;
                case 1:
                    class_243VarMethod_1031 = class_243VarLm.method_1031(0.0d, -3.0d, 0.0d);
                    if (dAbs > this.cG.O() || dAbs2 > this.cG.O()) {
                        this.df = v.mT;
                    }
                    if (Bh.field_1724.method_23318() - class_243VarLm.method_10214() < 1.5d) {
                        this.df = v.mT;
                    }
                    break;
                case 2:
                    if (Addon.g.hy || a.a.a.b.a.a.c.o.Gk.bc()) {
                        this.df = v.mR;
                        return;
                    }
                    class_2338 class_2338VarMethod_24515 = Bh.field_1724.method_24515();
                    while (true) {
                        class_2338Var = class_2338VarMethod_24515;
                        if (a.a.a.a.b.i.f.py(class_2338Var) != class_2246.field_10124 && class_2338Var.method_10264() > -64) {
                            class_2338VarMethod_24515 = class_2338Var.method_10074();
                        }
                    }
                    class_243VarMethod_1031 = new class_243(Bh.field_1724.method_23317(), ((double) class_2338Var.method_10264()) + 0.5d, Bh.field_1724.method_23321());
                    break;
            }
            class_243 class_243VarMethod_1021 = class_243VarMethod_1031.method_1020(Bh.field_1724.method_19538()).method_1029().method_1021(this.cE.O());
            event.N(class_243VarMethod_1021.method_10216());
            event.O(class_243VarMethod_1021.method_10214());
            event.P(class_243VarMethod_1021.method_10215());
        }
    }

    private static /* synthetic */ class_2596 cZ(float pitch, int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.MV, pitch);
    }

    private native void cH();

    public native void cK();

    private native void cU();

    public c() {
        super((String) dy((char) (-35323902)), a.a.a.b.a.h.eL);
        this.j = bB(new a.a.a.b.a.b.b.i((String) dy((char) 57671683), y.pa)).l((String) dy((char) (-1242693628)));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-101187579)), 1000, 0, 10000)).l((String) dy((char) 478150662));
        this.ci = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-964886521)), 4.0d, 0.5d, 5.0d, 0.1d, () -> {
            return this.j.aq(y.ph);
        })).l((String) dy((char) 732561416));
        this.cj = bz(new a.a.a.b.a.b.b.f((String) dy((char) 1144455177), 3, 2, 10, () -> {
            return this.j.aq(y.ph);
        })).l((String) dy((char) (-302448630)));
        this.ck = bz(new a.a.a.b.a.b.b.f((String) dy((char) 849674251), 0.1d, 0.05d, 0.5d, 0.05d, () -> {
            return this.j.aq(y.ph);
        })).l((String) dy((char) (-1871249396)));
        this.f71cl = bA(new a.a.a.b.a.b.b.d((String) dy((char) 1638413), false, () -> {
            return this.j.aq(y.ph);
        })).l((String) dy((char) (-1852768242)));
        this.cm = bA(new a.a.a.b.a.b.b.d((String) dy((char) (-2016739313)), true, () -> {
            return this.j.aq(y.ph);
        })).l((String) dy((char) (-927924208)));
        this.cn = bz(new a.a.a.b.a.b.b.f((String) dy((char) 1458962449), 5.0d, 0.0d, 10.0d, 0.1d, () -> {
            return this.j.aq(y.pc) || this.j.aq(y.pd);
        })).l((String) dy((char) 1539112978));
        this.co = bA(new a.a.a.b.a.b.b.d((String) dy((char) 2114846739), false, () -> {
            return this.j.aq(y.pc);
        })).l((String) dy((char) (-1265237996)));
        this.cp = bz(new a.a.a.b.a.b.b.f((String) dy((char) 25559061), 500, 0, 1000, () -> {
            return this.j.aq(y.pc);
        })).l((String) dy((char) 38469654));
        this.cq = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-1607532521)), 10.0d, 0.0d, 20.0d, 0.1d, () -> {
            return this.j.aq(y.pd);
        })).l((String) dy((char) 436011032));
        this.cr = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-230555623)), 100, 1, 200, () -> {
            return this.j.aq(y.pd);
        })).l((String) dy((char) 5242906));
        this.cs = bz(new a.a.a.b.a.b.b.f((String) dy((char) 1452474395), 600.0d, 0.0d, 3000.0d, 10.0d, () -> {
            return this.j.aq(y.pd);
        })).X((String) dy((char) 560332828)).l((String) dy((char) (-704446435)));
        this.ct = bA(new a.a.a.b.a.b.b.d((String) dy((char) (-1617887202)), true, () -> {
            return this.j.aq(y.pd);
        })).l((String) dy((char) (-1603993569)));
        this.cu = bz(new a.a.a.b.a.b.b.f((String) dy((char) 601882656), 1.0d, 0.1d, 10.0d, 0.1d, () -> {
            return this.j.aq(y.pd) && this.ct.y();
        })).l((String) dy((char) (-2058026975)));
        this.cv = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-561577950)), 1.0d, 0.1d, 5.0d, 0.1d, () -> {
            return this.j.aq(y.pd) && this.ct.y();
        })).l((String) dy((char) 1040187427));
        this.cw = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-1542782940)), 7.0d, 1.0d, 20.0d, 0.1d, () -> {
            return this.j.aq(y.pd);
        })).l((String) dy((char) 468844581));
        this.cx = bz(new a.a.a.b.a.b.b.f((String) dy((char) 1613758502), 50, 10, 200, () -> {
            return this.j.aq(y.pb);
        })).l((String) dy((char) (-786628569)));
        this.cy = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-1000210392)), 3, 1, 6, () -> {
            return this.j.aq(y.pb);
        })).l((String) dy((char) (-1570176983)));
        this.cz = bz(new a.a.a.b.a.b.b.f((String) dy((char) 1107755050), 20, 5, 100, () -> {
            return this.j.aq(y.pb);
        })).l((String) dy((char) (-1305870293)));
        this.cA = bz(new a.a.a.b.a.b.b.f((String) dy((char) 1033961516), 200, 0, 1000, () -> {
            return this.j.aq(y.pb);
        })).l((String) dy((char) 916783149));
        this.cB = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-1425932242)), 200, 0, 1000, () -> {
            return this.j.aq(y.pb);
        })).l((String) dy((char) (-1961885649)));
        this.cC = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-225771472)), 0.1d, 0.01d, 10.0d, -1.0d, () -> {
            return this.j.aq(y.pb);
        })).l((String) dy((char) 204406833));
        this.cD = bz(new a.a.a.b.a.b.b.f((String) dy((char) 1479540786), 100, 10, 200, () -> {
            return this.j.aq(y.pb);
        })).l((String) dy((char) (-1173422029)));
        this.cE = bz(new a.a.a.b.a.b.b.f((String) dy((char) 1020330036), 10.0d, 0.0d, 10.0d, 0.1d, () -> {
            return this.j.aq(y.pg);
        })).l((String) dy((char) (-514719691)));
        this.cF = bz(new a.a.a.b.a.b.b.f((String) dy((char) 219742262), 20, 0, 100, () -> {
            return this.j.aq(y.pg) || this.j.aq(y.pe);
        })).l((String) dy((char) (-343670729)));
        this.cG = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-1419313096)), 5, 0, 10, () -> {
            return this.j.aq(y.pg) || this.j.aq(y.pe);
        })).l((String) dy((char) (-1398013895)));
        this.bJ = bz(new a.a.a.b.a.b.b.f((String) dy((char) (-816316358)), 0, 0, 10, () -> {
            return this.j.aq(y.pg);
        })).l((String) dy((char) (-2139291589)));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) dy((char) 455082044), false)).l((String) dy((char) (-1819738051)));
        this.bO = new C0031b();
        this.cI = r.jP;
        this.cJ = new C0031b();
        this.cK = new C0031b();
        this.cL = new C0031b();
        this.cM = null;
        this.cN = null;
        this.cO = null;
        this.cS = new ArrayList();
        this.cT = 0;
        this.cU = false;
        this.cV = n.hE;
        this.cW = new C0031b();
        this.de = new C0031b();
        this.df = v.mR;
        aU((String) dy((char) (-1145503682)));
        ch = this;
    }

    public native void cA();

    private native void ct();

    private native void cN();

    private native void cR();

    @a.a.a.a.a.b.b
    private void cF(A event) {
        if (this.j.aq(y.pc) && event.h() == Bh.field_1724 && event.L() > 0.0d) {
            cG();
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
                if (this.j.aq(y.pc)) {
                    cG();
                }
            }
        }
    }

    public native double cy();

    private native void cC();

    public native boolean cv();

    static {
        ___.___(42, c.class);
        ____.___42_590(c.class);
    }

    private native void cG();

    @a.a.a.a.a.b.b
    private void bX(V event) {
        if (this.cX) {
            event.O(0.0d);
        }
        if (this.j.aq(y.pd) && this.cN != null && this.cN.method_5805()) {
            class_243 class_243VarMethod_1020 = this.cN.method_19538().method_1020(Bh.field_1724.method_19538());
            double dSqrt = Math.sqrt((class_243VarMethod_1020.field_1352 * class_243VarMethod_1020.field_1352) + (class_243VarMethod_1020.field_1350 * class_243VarMethod_1020.field_1350));
            if (dSqrt > 0.5d) {
                double dO = this.cq.O() * 0.05d;
                event.N((class_243VarMethod_1020.field_1352 / dSqrt) * dO);
                event.P((class_243VarMethod_1020.field_1350 / dSqrt) * dO);
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void am() {
        if (!this.j.aq(y.pd)) {
            cI();
        }
        switch (((y) this.j.al()).ordinal()) {
            case 0:
                cJ();
                break;
            case 1:
                cM();
                break;
            case 2:
                cC();
                break;
            case 3:
                cD();
                break;
            case 4:
                cB();
                break;
            case 5:
                cs();
                break;
        }
    }

    private static /* synthetic */ class_2596 cX(int id) {
        return new class_2886(class_1268.field_5808, id, Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
    }

    public native double cx();

    @a.a.a.a.a.b.b
    private void co(ab event) {
        if (this.cN != null) {
            class_2824 class_2824VarO = event.o();
            if (class_2824VarO instanceof class_2824) {
                class_2824 class_2824Var = class_2824VarO;
                if (class_2824Var.field_12871 != class_2824.field_29170 || class_2824Var.field_12870 == this.cN.method_5628()) {
                }
            }
        }
    }

    @a.a.a.a.a.b.b
    private void cm(C0019p event) {
        if (this.cO != null) {
            float[] fArrCF = a.a.a.c.a.x.CF(this.cO);
            if (event.t()) {
                this.cP = true;
                this.cQ = Bh.field_1724.method_36455();
                this.cR = Bh.field_1724.method_36454();
                Bh.field_1724.method_36456(fArrCF[0]);
                Bh.field_1724.method_36457(-fArrCF[1]);
                return;
            }
            if (this.cP) {
                this.cP = false;
                Bh.field_1724.method_36456(this.cR);
                Bh.field_1724.method_36457(this.cQ);
            }
        }
    }

    private static /* synthetic */ class_2596 da(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.MV, -90.0f);
    }

    private native void cP();

    private static native Object dy(char c);
}
