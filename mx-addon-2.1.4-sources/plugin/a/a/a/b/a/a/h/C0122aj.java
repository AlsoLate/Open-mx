package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_1132;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2708;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5321;
import net.minecraft.class_746;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/aj.class */
public class C0122aj extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d Ly;
    private class_243 LH;
    private class_1937 Mf;
    private volatile boolean Ma;
    private static final long LF = 0;
    private volatile int Mc;
    public static C0122aj Lp;
    private class_243 LK;
    private aM LG;
    private final C0031b O;
    private static final double LE = 0.0d;
    private static final double LD = 0.0d;
    private volatile boolean Mb;
    private final a.a.a.b.a.b.b.f Lt;
    private final AtomicInteger LZ;
    private class_243 cO;
    private final a.a.a.b.a.b.b.f Lu;
    private long LP;
    private final a.a.a.b.a.b.b.f Ls;
    private static final double LB = 0.0d;
    private final a.a.a.b.a.b.b.f DC;
    private int LU;
    private final a.a.a.b.a.b.b.f Lr;
    private final a.a.a.b.a.b.b.d Lz;
    private static final long Lq = 0;
    private final a.a.a.b.a.b.b.f uy;
    private final a.a.a.b.a.b.b.d Lw;
    private final a.a.a.b.a.b.b.f cy;
    private final Map Me;
    private int LL;
    private long LX;
    private W LN;
    private double LO;
    private final a.a.a.b.a.b.b.f Lx;
    private int LV;
    private final a.a.a.b.a.b.b.d HM;
    private final a.a.a.b.a.b.b.f cD;
    private static final double LC = 0.0d;
    private volatile long Md;
    private long LT;
    private class_243 LJ;
    private long LW;
    private long LS;
    private double LR;
    private final a.a.a.b.a.b.b.d Lv;
    private int LM;
    private static final double LA = 0.0d;
    private class_243 LY;
    private double LQ;
    private class_1657 jc;
    private class_243 LI;
    public static boolean $skidonion$998257424;

    @Override // a.a.a.b.a.b
    public void z() {
        BA();
        this.jc = null;
        this.cO = null;
        this.LH = class_243.field_1353;
        this.LJ = class_243.field_1353;
        this.LK = class_243.field_1353;
        this.LL = 0;
        this.LM = 0;
        this.LN = null;
        this.LZ.set(0);
        this.LU = 0;
        this.LX = 0L;
        this.LY = null;
        this.Me.clear();
        this.Mf = null;
    }

    private native class_243 By(class_243 toward);

    private native double BC();

    public static native boolean Bp();

    private native void Bz(boolean shouldHold);

    private /* synthetic */ void BH(class_1132 server, class_5321 dimension, List playerIds, class_1937 clientWorld) {
        class_3218 class_3218VarMethod_3847 = server.method_3847(dimension);
        if (class_3218VarMethod_3847 == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        Iterator it = playerIds.iterator();
        while (it.hasNext()) {
            UUID uuid = (UUID) it.next();
            class_3222 class_3222VarMethod_14190 = class_3218VarMethod_3847.method_14190(uuid);
            if (class_3222VarMethod_14190 instanceof class_3222) {
                class_3222 class_3222Var = class_3222VarMethod_14190;
                if (class_3222Var.method_5805()) {
                    arrayList.add(new B(uuid, class_3222Var.method_5829(), jCurrentTimeMillis));
                }
            }
        }
        Bh.execute(() -> {
            if (bb() && Bh.field_1687 == clientWorld && this.Mf == clientWorld && Bh.method_1576() == server) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    B b = (B) it2.next();
                    class_746 class_746VarMethod_18470 = clientWorld.method_18470(b.t());
                    if (class_746VarMethod_18470 != null && class_746VarMethod_18470 != Bh.field_1724) {
                        this.Me.put(b.t(), new C0148o(class_746VarMethod_18470.method_5628(), b.k(), b.l()));
                    }
                }
            }
        });
    }

    private static /* synthetic */ boolean BJ(class_1657 player) {
        return player != Bh.field_1724;
    }

    @Override // a.a.a.b.a.b
    public void am() {
        if (Bh.field_1687 == null || Bh.field_1724 == null) {
            BA();
            return;
        }
        if (this.Mf != Bh.field_1687) {
            this.Me.clear();
            this.LY = null;
            this.LX = 0L;
            this.LK = class_243.field_1353;
            this.LL = 0;
            this.LM = 0;
            this.Mf = Bh.field_1687;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int andSet = this.LZ.getAndSet(0);
        if (andSet > 0 && this.jc != null) {
            this.LS = jCurrentTimeMillis;
            this.LT = jCurrentTimeMillis;
            if (jCurrentTimeMillis - this.LW > 2000) {
                this.LW = jCurrentTimeMillis;
                this.LV = 0;
            }
            this.LV += andSet;
            this.LU = 4;
            BA();
            if (this.LG == aM.no) {
                this.LR = Math.max(0.25d, this.LR * Math.pow(0.7d, andSet));
            } else {
                this.LQ = Math.max(0.35d, Math.min(this.LQ, this.LO) * Math.pow(0.75d, andSet));
                this.LG = aM.np;
            }
            this.LO = 0.0d;
            this.LP = 0L;
            this.LL = 0;
            this.LK = class_243.field_1353;
            if (this.LV >= 5) {
                this.LX = jCurrentTimeMillis + 3000;
                this.LY = Bh.field_1724.method_19538();
                this.LU = 0;
                this.LV = 0;
                this.LW = jCurrentTimeMillis;
                this.LG = aM.np;
                this.cO = null;
            }
        } else if (this.LS != 0 && jCurrentTimeMillis - this.LS > 500) {
            double dMax = Math.max(0.0d, Math.min((jCurrentTimeMillis - this.LT) / 1000.0d, 0.1d));
            this.LT = jCurrentTimeMillis;
            this.LQ = Math.min(this.Lu.O(), this.LQ + (dMax * this.Lt.O() * 3.0d));
            this.LR = Math.min(1.8d, this.LR + (dMax * 0.06d));
        }
        if (this.LY != null) {
            if (jCurrentTimeMillis < this.LX || Bh.field_1724.method_19538().method_1025(this.LY) < 9.0d) {
                BA();
                this.cO = null;
                return;
            }
            this.LY = null;
            this.LX = 0L;
            this.jc = null;
            this.LH = class_243.field_1353;
            this.LK = class_243.field_1353;
            this.LL = 0;
            this.LO = 0.0d;
            this.LP = 0L;
        }
        if (this.LU > 0) {
            this.LU--;
            if (this.LU > 0) {
                BA();
                this.cO = null;
                return;
            }
        }
        if (jCurrentTimeMillis < this.LX) {
            BA();
            this.cO = null;
            return;
        }
        this.Me.entrySet().removeIf(entry -> {
            class_1657 class_1657VarMethod_18470 = Bh.field_1687.method_18470((UUID) entry.getKey());
            C0148o c0148o = (C0148o) entry.getValue();
            return class_1657VarMethod_18470 == null || class_1657VarMethod_18470.method_5628() != c0148o.j() || jCurrentTimeMillis - c0148o.l() > 350;
        });
        BG();
        if (this.Lv.u() && !Bh.field_1724.method_6128()) {
            BA();
            this.jc = null;
            this.cO = null;
            this.LH = class_243.field_1353;
            this.LN = null;
            this.LG = aM.np;
            this.LO = 0.0d;
            this.LP = 0L;
            this.LK = class_243.field_1353;
            this.LL = 0;
            return;
        }
        class_1657 class_1657Var = this.jc;
        if (this.jc == null || !a.a.a.a.b.l.b.Eb(this.jc) || this.jc.method_37908() != Bh.field_1687 || (this.LG != aM.no && BD(Bh.field_1724.method_19538(), BE(this.jc).method_1005()) > this.cD.O() * 1.5d)) {
            this.jc = iR();
        }
        if (this.jc != class_1657Var) {
            BA();
            this.LH = class_243.field_1353;
            this.LK = class_243.field_1353;
            this.LL = 0;
            this.LN = null;
            this.LG = aM.np;
        }
        if (this.jc == null || !this.jc.method_5805()) {
            BA();
            this.LG = aM.np;
            this.cO = null;
            return;
        }
        class_238 class_238VarBE = BE(this.jc);
        class_243 class_243VarMethod_1005 = class_238VarBE.method_1005();
        class_243 class_243VarMethod_19538 = Bh.field_1724.method_19538();
        class_243 class_243VarBB = BB(class_243VarMethod_1005.method_1020(class_243VarMethod_19538));
        class_243 class_243VarMethod_33571 = Bh.field_1724.method_33571();
        double dMethod_1022 = class_243VarMethod_33571.method_1022(C0030a.q(class_243VarMethod_33571, class_238VarBE));
        double dO = (class_238VarBE.method_1005().field_1351 + this.uy.O()) - Bh.field_1724.method_23320();
        double dMax2 = Math.max(this.Ls.O(), this.cy.O() + 5.0d);
        if (this.LH.method_1027() < 0.01d) {
            this.LH = By(class_243VarBB);
        }
        if (this.Lw.u() && this.LG != aM.no && this.LG != aM.nq && Math.abs(dO) >= 1.5d) {
            this.LN = dO > 0.0d ? W.hU : W.hV;
            this.LJ = By(class_243VarBB);
            this.LG = aM.no;
            BA();
        }
        if (this.LG == aM.no) {
            if (!(this.LN == W.hU ? dO <= 0.3d : dO >= -0.3d) && this.Lw.u()) {
                if (this.LN == W.hU) {
                    this.LJ = By(class_243VarBB);
                    class_243 class_243VarMethod_33572 = Bh.field_1724.method_33571();
                    this.cO = new class_243(Math.max(class_238VarBE.field_1323, Math.min(class_243VarMethod_33572.field_1352, class_238VarBE.field_1320)), class_238VarBE.method_1005().field_1351 + this.uy.O(), Math.max(class_238VarBE.field_1321, Math.min(class_243VarMethod_33572.field_1350, class_238VarBE.field_1324)));
                } else {
                    this.cO = class_243VarMethod_19538.method_1031(0.0d, -50.0d, 0.0d);
                }
                Bz(false);
                return;
            }
            this.LG = aM.np;
            this.LN = null;
            this.LH = this.LJ.method_1027() > 0.01d ? this.LJ : this.LH;
        }
        Bx(jCurrentTimeMillis);
        boolean z = false;
        switch (this.LG.ordinal()) {
            case 1:
                if (this.LL > 0) {
                    this.LH = this.LK;
                } else if (class_243VarBB.method_1027() > 0.01d) {
                    this.LH = class_243VarBB.method_1029();
                }
                if (this.LL == 0 && (dMethod_1022 <= BC() || Bt(class_238VarBE, class_243VarMethod_33571, this.LH, this.LO))) {
                    this.LI = this.LH;
                    this.LG = aM.nq;
                    this.O.a();
                }
                break;
            case 2:
                this.LH = this.LI;
                if (BB(class_243VarMethod_19538.method_1020(class_243VarMethod_1005)).method_1026(this.LI) >= dMax2 && this.O.e(this.Lr.O())) {
                    this.LH = this.LI.method_22882();
                    this.LG = aM.np;
                    this.O.a();
                    BA();
                    z = true;
                }
                break;
        }
        boolean z2 = this.LL > 0 && this.LG == aM.np;
        if (z2) {
            this.LH = this.LK;
            this.LL--;
        }
        this.cO = class_243VarMethod_33571.method_1019(this.LH.method_1021(50.0d));
        Bz(this.Ly.u() && a.a.a.a.b.i.d.a(Bh.field_1724.method_6047()) && this.LU == 0 && !z && !z2);
    }

    private native void Bx(long now);

    private native boolean Bw(class_243 motion, double ticksAhead);

    private native class_1657 iR();

    private native class_238 BE(class_1657 player);

    public C0122aj() {
        super((String) BL((char) 819658752), a.a.a.b.a.h.eF);
        this.cD = bz(new a.a.a.b.a.b.b.f((String) BL((char) (-1295843327)), 40, 1, 200, () -> {
            return true;
        })).l((String) BL((char) 1374158850));
        this.cy = bz(new a.a.a.b.a.b.b.f((String) BL((char) (-1327759357)), 4.0d, 1.0d, 8.0d, 0.1d, () -> {
            return true;
        })).l((String) BL((char) (-483786748)));
        this.Lr = bz(new a.a.a.b.a.b.b.f((String) BL((char) (-798687227)), 100, 0, 2000, () -> {
            return true;
        })).l((String) BL((char) (-2008481786)));
        this.Ls = bz(new a.a.a.b.a.b.b.f((String) BL((char) (-21561337)), 12.0d, 6.0d, 30.0d, 0.5d, () -> {
            return true;
        })).l((String) BL((char) (-1928331256)));
        this.DC = bz(new a.a.a.b.a.b.b.f((String) BL((char) (-1744240631)), 1.4d, 0.1d, 6.0d, 0.05d)).l((String) BL((char) (-1417478134)));
        this.Lt = bz(new a.a.a.b.a.b.b.f((String) BL((char) 2025914379), 0.9d, 0.1d, 6.0d, 0.05d)).l((String) BL((char) 1747714060));
        this.Lu = bz(new a.a.a.b.a.b.b.f((String) BL((char) (-1599668211)), 2.5d, 0.5d, 6.0d, 0.05d)).l((String) BL((char) (-449511410)));
        this.Lv = bA(new a.a.a.b.a.b.b.d((String) BL((char) 1341325327), true, () -> {
            return true;
        })).l((String) BL((char) (-1153630192)));
        this.HM = bA(new a.a.a.b.a.b.b.d((String) BL((char) (-968949743)), true, () -> {
            return true;
        })).l((String) BL((char) (-1779892206)));
        this.Lw = bA(new a.a.a.b.a.b.b.d((String) BL((char) 320405523), true, () -> {
            return true;
        })).l((String) BL((char) 1529741332));
        this.Lx = bz(new a.a.a.b.a.b.b.f((String) BL((char) 931135509), 0.45d, 0.1d, 1.8d, 0.05d, () -> {
            return this.Lw.u();
        })).l((String) BL((char) 529858582));
        this.uy = bz(new a.a.a.b.a.b.b.f((String) BL((char) 29818903), 0.0d, -0.5d, 0.5d, 0.1d, () -> {
            return this.Lw.u();
        })).l((String) BL((char) 739704856));
        this.Ly = bA(new a.a.a.b.a.b.b.d((String) BL((char) 2113011737), true, () -> {
            return true;
        })).l((String) BL((char) (-8388582)));
        this.Lz = bA(new a.a.a.b.a.b.b.d((String) BL((char) 475922459), true, () -> {
            return true;
        })).l((String) BL((char) (-1260912612)));
        this.LG = aM.np;
        this.O = new C0031b();
        this.LH = class_243.field_1353;
        this.LI = class_243.field_1353;
        this.LJ = class_243.field_1353;
        this.LK = class_243.field_1353;
        this.LQ = 6.0d;
        this.LR = 1.8d;
        this.LZ = new AtomicInteger();
        this.Me = new HashMap();
        aU((String) BL((char) (-1137049571)));
        Lp = this;
    }

    public static native boolean Bo();

    private static native double BD(class_243 first, class_243 second);

    private static native class_243 BB(class_243 value);

    @a.a.a.a.a.b.b
    private void BF(a.a.a.a.a.a.K event) {
        if (Bh.method_1576() == null) {
            class_746 class_746VarE = event.e();
            if (class_746VarE instanceof class_1657) {
                class_746 class_746Var = (class_1657) class_746VarE;
                if (Bh.field_1687 == null || Bh.field_1724 == null || class_746Var == Bh.field_1724 || class_746Var.method_37908() != Bh.field_1687) {
                    return;
                }
                if (this.Mf != Bh.field_1687) {
                    this.Me.clear();
                    this.Mf = Bh.field_1687;
                }
                this.Me.put(class_746Var.method_5667(), new C0148o(class_746Var.method_5628(), class_746Var.method_5829().method_997(new class_243(event.b(), event.c(), event.d()).method_1020(class_746Var.method_19538())), System.currentTimeMillis()));
            }
        }
    }

    private native class_243 Bv(class_243 motion);

    @a.a.a.a.a.b.b
    private void bX(a.a.a.a.a.a.V event) {
        class_243 class_243Var;
        if (Bh.field_1724 == null || this.LU > 0 || this.LY != null || System.currentTimeMillis() < this.LX) {
            return;
        }
        if ((!this.Lv.u() || Bh.field_1724.method_6128()) && this.jc != null && this.cO != null && this.LH.method_1027() >= 0.01d) {
            if (this.LG != aM.no) {
                class_243 class_243VarBv = Bv(new class_243(this.LH.field_1352 * this.LO, this.Lw.u() ? 0.0d : event.L(), this.LH.field_1350 * this.LO));
                if (class_243VarBv != null) {
                    Bu(event, class_243VarBv);
                    return;
                }
                return;
            }
            class_238 class_238VarBE = BE(this.jc);
            double dO = (class_238VarBE.method_1005().field_1351 + this.uy.O()) - Bh.field_1724.method_23320();
            if (this.LN == W.hU) {
                class_243 class_243VarBB = BB(class_238VarBE.method_1005().method_1020(Bh.field_1724.method_19538()));
                double dMethod_1033 = class_243VarBB.method_1033();
                double dMin = dMethod_1033 < 1.0d ? 0.0d : Math.min(1.0d, dMethod_1033 / 3.0d);
                double dMin2 = Math.min(this.LR, this.Lx.O());
                class_243 class_243VarMethod_1021 = dMethod_1033 > 1.0E-4d ? class_243VarBB.method_1021((dMin2 * dMin) / dMethod_1033) : class_243.field_1353;
                class_243Var = new class_243(class_243VarMethod_1021.field_1352, Math.min(dO, Math.min(dMin2, 0.08d + (dO * 0.18d))), class_243VarMethod_1021.field_1350);
            } else {
                class_243Var = new class_243(0.0d, -Math.min(this.LR, Math.max(0.0d, -dO)), 0.0d);
            }
            class_243 class_243VarBv2 = Bv(class_243Var);
            if (class_243VarBv2 != null) {
                Bu(event, class_243VarBv2);
            }
        }
    }

    @a.a.a.a.a.b.b
    private void L(a.a.a.a.a.a.W event) {
        if (!this.HM.u() || this.cO == null) {
            return;
        }
        float[] fArrCF = a.a.a.c.a.x.CF(this.cO);
        event.c(fArrCF[0]);
        if (this.jc == null || !this.Ma || this.LG == aM.no || BB(BE(this.jc).method_1005().method_1020(Bh.field_1724.method_19538())).method_1026(this.LH) <= 0.0d) {
            event.e(fArrCF[1]);
        } else {
            event.e(a.a.a.c.a.x.CF(BE(this.jc).method_1005())[1]);
        }
    }

    private native boolean Bt(class_238 box, class_243 eye, class_243 travelDirection, double speed);

    @a.a.a.a.a.b.b(c = -10000)
    private void Bs(a.a.a.a.a.a.W event) {
        if (this.LG == aM.no && this.LN == W.hU && this.cO != null) {
            float[] fArrCF = a.a.a.c.a.x.CF(this.cO);
            event.c(fArrCF[0]);
            event.e(fArrCF[1]);
        }
    }

    @a.a.a.a.a.b.b
    private void Br(C0006c event) {
        if (event.o() instanceof class_2708) {
            this.LZ.incrementAndGet();
        }
    }

    private native void BA();

    static {
        ___.___(324, C0122aj.class);
        ____.___324_360(C0122aj.class);
    }

    public static native void Bq(class_2596 packet);

    private native void BG();

    @Override // a.a.a.b.a.b
    public void v() {
        this.LG = aM.np;
        this.jc = null;
        this.cO = null;
        this.LH = class_243.field_1353;
        this.LI = class_243.field_1353;
        this.LJ = class_243.field_1353;
        this.LK = class_243.field_1353;
        this.LL = 0;
        this.LM = 0;
        this.LN = null;
        this.LO = 0.0d;
        this.LP = 0L;
        this.LQ = 6.0d;
        this.LR = 1.8d;
        this.LS = 0L;
        this.LT = 0L;
        this.LU = 0;
        this.LV = 0;
        this.LW = 0L;
        this.LX = 0L;
        this.LY = null;
        this.LZ.set(0);
        this.O.a();
        this.Ma = false;
        this.Mb = false;
        this.Mc = 0;
        this.Md = 0L;
        this.Me.clear();
        this.Mf = Bh.field_1687;
    }

    private native void Bu(a.a.a.a.a.a.V event, class_243 motion);

    private static native Object BL(char c);
}
