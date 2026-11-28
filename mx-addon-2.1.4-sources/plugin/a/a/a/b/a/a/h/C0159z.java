package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2665;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/z.class */
public class C0159z extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f sV;
    private final a.a.a.b.a.b.b.f eg;
    private final a.a.a.b.a.b.b.f fW;
    private final a.a.a.b.a.b.b.f sU;
    private final a.a.a.b.a.b.b.f sP;
    public static C0159z sI;
    private final C0031b hz;
    public class_2338 tb;
    public int hn;
    private final a.a.a.b.a.b.b.e eu;
    private final C0031b O;
    private final a.a.a.b.a.b.b.d bK;
    private final a.a.a.b.a.b.b.d sK;
    public class_2350 tc;
    private final a.a.a.b.a.b.b.f sQ;
    private final a.a.a.b.a.b.b.d sZ;
    private final a.a.a.b.a.b.b.f sT;
    private final a.a.a.b.a.b.b.d sL;
    private final a.a.a.b.a.b.b.f sS;
    private final a.a.a.b.a.b.b.f sR;
    private final a.a.a.b.a.b.b.d sO;
    private class_1657 jc;
    private final a.a.a.b.a.b.b.d sM;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.d bI;
    private final a.a.a.b.a.b.b.f sY;
    private final a.a.a.b.a.b.b.d af;
    private final a.a.a.b.a.b.b.f sX;
    public boolean td;
    public double hk;
    public class_2338 ta;
    private final a.a.a.b.a.b.b.d sJ;
    private boolean te;
    private final a.a.a.b.a.b.b.d sN;
    private final a.a.a.b.a.b.b.f sW;
    public static boolean $skidonion$26538499;

    private native class_2248 py(class_2338 pos);

    private native void pp(class_2338 pos, class_2350 facing, class_2338 oPos);

    private native void ci(int slot);

    private native void pm(class_2338 pos);

    public native int pv(class_1792 itemIn);

    private native void pn(class_2338 pos, class_2350 i);

    public native int pw(class_2248 blockIn);

    public native int px(Class clazz);

    private native void pq(class_2338 pos, class_2350 facing);

    public native boolean pj(boolean onlyStatic, boolean onGround, boolean onlyGround);

    private native void po(class_2338 pos, class_2350 facing, class_2338 oPos);

    private native boolean pl(class_2338 pos);

    private static native boolean ph(class_2338 pos);

    private native void ps(class_2338 pos, class_2350 facing);

    private native void pu(class_2338 pos, class_2350 facing, class_2338 crystalPos);

    static {
        ___.___(157, C0159z.class);
        ____.___157_150(C0159z.class);
    }

    private native boolean pr(class_2338 pos, class_2350 facing);

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        pi();
        this.jc = a.a.a.a.b.l.b.Ec(this.ew.O());
        if (this.jc == null) {
            return;
        }
        if (this.sK.u() && a.a.a.a.b.d.b.bH()) {
            return;
        }
        if (a.a.a.b.a.a.c.g.kn.bb() && a.a.a.b.a.a.c.g.kn.kZ()) {
            return;
        }
        if (pj(this.sO.u(), !Bh.field_1724.method_24828(), this.bI.u())) {
            return;
        }
        class_2338 class_2338VarZt = a.a.a.a.b.d.b.zt(this.jc, true);
        if (!a.a.a.a.b.d.b.bH() || this.sL.u()) {
            if (pk(class_2338VarZt.method_10086(0))) {
                a.a.a.a.b.l.b.DV(class_2338VarZt.method_10086(0), this.af.u(), true);
            }
            if (pk(class_2338VarZt.method_10086(1))) {
                a.a.a.a.b.l.b.DV(class_2338VarZt.method_10086(1), this.af.u(), true);
            }
            if (pk(class_2338VarZt.method_10086(2))) {
                a.a.a.a.b.l.b.DV(class_2338VarZt.method_10086(2), this.af.u(), true);
            }
        }
        if (this.ta != null && (Bh.field_1687.method_8320(this.ta).method_26204() instanceof class_2665)) {
            this.te = true;
        } else if (this.te) {
            this.te = false;
            this.hz.a();
            this.ta = null;
        }
        if (this.hz.e(this.sP.Q())) {
            this.hn = 0;
            this.hk = 100.0d;
            this.td = false;
            pm(class_2338VarZt.method_10086(2));
            pm(class_2338VarZt.method_10084());
        }
        if (this.O.e(this.fW.Q()) && this.td && this.ta != null) {
            this.O.a();
            if (this.sZ.u()) {
                bm("[Debug] PistonPos:" + String.valueOf(this.ta) + " Facing:" + String.valueOf(this.tc) + " CrystalPos:" + String.valueOf(this.tb.method_10093(this.tc)));
            }
            pp(this.ta, this.tc, this.tb);
        }
    }

    private native boolean pk(class_2338 pos);

    public native void pt(class_2338 pos);

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.jc != null) {
            return this.jc.method_5477().getString();
        }
        return null;
    }

    public void pi() {
        if (this.sR.O() > this.sQ.O()) {
            this.sR.R(this.sQ.O());
        }
        if (this.sX.O() > this.sQ.O()) {
            this.sX.R(this.sQ.O());
        }
        if (this.sT.O() > this.sQ.O()) {
            this.sT.R(this.sQ.O());
        }
        if (this.sV.O() > this.sQ.O()) {
            this.sV.R(this.sQ.O());
        }
        if (this.sS.O() > this.sQ.O()) {
            this.sS.R(this.sQ.O());
        }
        if (this.sY.O() > this.sQ.O()) {
            this.sY.R(this.sQ.O());
        }
        if (this.sU.O() > this.sQ.O()) {
            this.sU.R(this.sQ.O());
        }
        if (this.sW.O() > this.sQ.O()) {
            this.sW.R(this.sQ.O());
        }
        if (this.sW.O() < this.sV.O()) {
            this.sV.R(this.sW.O());
        }
        if (this.sU.O() < this.sT.O()) {
            this.sT.R(this.sU.O());
        }
        if (this.sS.O() < this.sR.O()) {
            this.sR.R(this.sS.O());
        }
        if (this.sY.O() < this.sX.O()) {
            this.sX.R(this.sY.O());
        }
    }

    public C0159z() {
        super((String) pz((char) (-1833041920)), a.a.a.b.a.h.eF);
        this.af = bA(new a.a.a.b.a.b.b.d((String) pz((char) 254672897), false));
        this.sJ = bA(new a.a.a.b.a.b.b.d((String) pz((char) 305987586), false));
        this.sK = bA(new a.a.a.b.a.b.b.d((String) pz((char) (-684720125)), true));
        this.sL = bA(new a.a.a.b.a.b.b.d((String) pz((char) 21692420), false));
        this.eg = bz(new a.a.a.b.a.b.b.f((String) pz((char) (-1739194363)), 5.0d, 1.0d, 8.0d));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) pz((char) 1397424134), 4.0d, 1.0d, 8.0d));
        this.sM = bA(new a.a.a.b.a.b.b.d((String) pz((char) (-1531117561)), true));
        this.sN = bA(new a.a.a.b.a.b.b.d((String) pz((char) (-951386104)), false));
        this.bI = bA(new a.a.a.b.a.b.b.d((String) pz((char) 391381001), true));
        this.sO = bA(new a.a.a.b.a.b.b.d((String) pz((char) (-720830454)), true));
        this.fW = bz(new a.a.a.b.a.b.b.f((String) pz((char) 2125463563), 100, 0, 500));
        this.sP = bz(new a.a.a.b.a.b.b.f((String) pz((char) (-379846644)), 500, 0, 1000));
        this.sQ = bz(new a.a.a.b.a.b.b.f((String) pz((char) 1069350925), 4, 1, 10));
        this.sR = bz(new a.a.a.b.a.b.b.f((String) pz((char) (-1110245362)), 1, 1, 10));
        this.sS = bz(new a.a.a.b.a.b.b.f((String) pz((char) 1657012239), 1, 1, 10));
        this.sT = bz(new a.a.a.b.a.b.b.f((String) pz((char) (-1931411440)), 3, 1, 10));
        this.sU = bz(new a.a.a.b.a.b.b.f((String) pz((char) (-448659439)), 3, 1, 10));
        this.sV = bz(new a.a.a.b.a.b.b.f((String) pz((char) (-1227882478)), 4, 1, 10));
        this.sW = bz(new a.a.a.b.a.b.b.f((String) pz((char) 1855979539), 4, 1, 10));
        this.sX = bz(new a.a.a.b.a.b.b.f((String) pz((char) 1061093396), 2, 1, 10));
        this.sY = bz(new a.a.a.b.a.b.b.f((String) pz((char) (-122421227)), 2, 1, 10));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) pz((char) (-1085145066)), true));
        this.sZ = bA(new a.a.a.b.a.b.b.d((String) pz((char) (-1966735337)), false));
        this.eu = bD(new a.a.a.b.a.b.b.e((String) pz((char) (-49348584)), -1).l((String) pz((char) (-839516135))));
        this.O = new C0031b();
        this.hz = new C0031b();
        this.ta = null;
        this.tb = null;
        this.tc = null;
        this.hk = 100.0d;
        this.td = false;
        this.hn = 1;
        this.jc = null;
        this.te = false;
        aU((String) pz((char) (-190250982)));
        sI = this;
    }

    private static native Object pz(char c);
}
