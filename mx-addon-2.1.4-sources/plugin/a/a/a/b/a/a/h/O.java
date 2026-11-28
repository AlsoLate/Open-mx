package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_465;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/O.class */
public class O extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a CG;
    private final a.a.a.b.a.b.b.i CA;
    private final a.a.a.b.a.b.b.d wi;
    private final a.a.a.b.a.b.b.d sZ;
    private final a.a.a.b.a.b.b.i CD;
    public static O Cz;
    private class_2338 CN;
    private long CP;
    private final Map CT;
    private class_1657 jc;
    private boolean CM;
    private final C0031b CK;
    private final a.a.a.b.a.b.b.f bA;
    private static final long CQ = 0;
    private final a.a.a.b.a.b.b.f CE;
    private final C0031b CL;

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    private final a.a.a.b.a.b.b.d f107io;
    private final a.a.a.b.a.b.b.d af;
    private final a.a.a.b.a.b.b.d CF;
    private final a.a.a.b.a.b.b.f fW;
    private final a.a.a.b.a.b.b.d fq;
    private boolean CU;
    private final a.a.a.b.a.b.b.d fp;
    private final a.a.a.b.a.b.b.i eN;
    private final a.a.a.b.a.b.b.d CC;
    private final a.a.a.b.a.b.b.a CJ;
    private final a.a.a.b.a.b.b.f cD;
    private final a.a.a.b.a.b.b.a CI;
    private final Map CS;
    private final Map CR;
    private class_2338 CO;
    private final a.a.a.b.a.b.b.f eg;
    private static final class_2350[] CV = null;
    private final a.a.a.b.a.b.b.d CB;
    private final a.a.a.b.a.b.b.a CH;
    public static boolean $skidonion$2110495965;

    private native boolean vA(class_1657 player, List spots);

    private static /* synthetic */ boolean vR(int ly, class_2338 b) {
        return b.method_10264() > ly;
    }

    private native boolean V();

    @Override // a.a.a.b.a.b
    public void v() {
        this.jc = null;
        this.CM = false;
        this.CN = null;
        this.CO = null;
        this.CR.clear();
        this.CS.clear();
        this.CT.clear();
        this.CL.a();
    }

    private native List vh(List baseSpots);

    private native boolean vJ(class_2338 pos);

    private native boolean uZ();

    private native boolean vz(class_1657 p);

    private native class_2338 vG(class_2338 cell, class_2350 pushDir, class_2338 basePos);

    private native boolean tM(class_1792 item);

    private native boolean vn(class_2680 state);

    private native boolean vg(class_2338 pos, class_1657 target);

    private native class_2350 vt(class_2338 pos);

    private native int ve(class_2338 pos);

    private native boolean vr(class_2338 targetPos, class_1657 target);

    private native int vp(class_2338 pos, class_2350 axis);

    private native void vM(class_2338 pos);

    private native boolean vq(class_2338 pos, class_2350 pushDir);

    public O() {
        super((String) vT((char) (-380567552)), (String) vT((char) (-1302921215)), a.a.a.b.a.h.eF);
        this.cD = bz(new a.a.a.b.a.b.b.f((String) vT((char) (-1411514366)), 5.0d, 2.0d, 6.0d, 0.1d)).l((String) vT((char) (-1189019645)));
        this.eg = bz(new a.a.a.b.a.b.b.f((String) vT((char) (-1954611196)), 5.0d, 2.0d, 6.0d, 0.1d)).l((String) vT((char) (-1541537787)));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) vT((char) 1095172102), 50.0d, 0.0d, 500.0d, 1.0d).X((String) vT((char) (-1654063097)))).l((String) vT((char) (-1266483192)));
        this.af = bA(new a.a.a.b.a.b.b.d((String) vT((char) (-362676215)), true)).l((String) vT((char) (-2110324726)));
        this.CA = bB(new a.a.a.b.a.b.b.i((String) vT((char) 994967563), EnumC0130ar.kl)).l((String) vT((char) 1103953932));
        this.eN = bB(new a.a.a.b.a.b.b.i((String) vT((char) 1239744525), J.gd)).l((String) vT((char) 1011417102));
        this.fp = bA(new a.a.a.b.a.b.b.d((String) vT((char) 1123614735), true)).l((String) vT((char) (-1093992432)));
        this.CB = bA(new a.a.a.b.a.b.b.d((String) vT((char) 1711603729), false)).l((String) vT((char) (-27394030)));
        this.CC = bA(new a.a.a.b.a.b.b.d((String) vT((char) (-420872173)), true)).l((String) vT((char) 58064916));
        this.fq = bA(new a.a.a.b.a.b.b.d((String) vT((char) 1195311125), true)).l((String) vT((char) (-452001770)));
        this.wi = bA(new a.a.a.b.a.b.b.d((String) vT((char) (-1737687017)), true)).l((String) vT((char) 667025432));
        this.CD = bB(new a.a.a.b.a.b.b.i((String) vT((char) 1808203801), aA.ls)).l((String) vT((char) (-1926234086)));
        this.CE = bz(new a.a.a.b.a.b.b.f((String) vT((char) (-1669267429)), 3.0d, 1.0d, 20.0d, 1.0d)).l((String) vT((char) 1912930332));
        this.fW = bz(new a.a.a.b.a.b.b.f((String) vT((char) 1826619421), 2000.0d, 500.0d, 10000.0d, 100.0d).X((String) vT((char) (-803536889)))).l((String) vT((char) 1971453982));
        this.CF = bA(new a.a.a.b.a.b.b.d((String) vT((char) 1900085279), true)).l((String) vT((char) (-824311776)));
        this.f107io = bA(new a.a.a.b.a.b.b.d((String) vT((char) (-1414922207)), true)).l((String) vT((char) 1298006050));
        this.sZ = bA(new a.a.a.b.a.b.b.d((String) vT((char) (-1635188701)), false)).l((String) vT((char) 532807716));
        String str = (String) vT((char) (-1021706203));
        Color color = new Color(0, 150, avcodec.AV_CODEC_ID_SGA_VIDEO, 80);
        a.a.a.b.a.b.b.d dVar = this.f107io;
        Objects.requireNonNull(dVar);
        this.CG = by(new a.a.a.b.a.b.b.a(str, color, dVar::u)).l((String) vT((char) 1636761638));
        String str2 = (String) vT((char) 804978727);
        Color color2 = new Color(0, 150, avcodec.AV_CODEC_ID_SGA_VIDEO, 180);
        a.a.a.b.a.b.b.d dVar2 = this.f107io;
        Objects.requireNonNull(dVar2);
        this.CH = by(new a.a.a.b.a.b.b.a(str2, color2, dVar2::u)).l((String) vT((char) 1442644008));
        String str3 = (String) vT((char) (-1499070423));
        Color color3 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 50, 50, 80);
        a.a.a.b.a.b.b.d dVar3 = this.f107io;
        Objects.requireNonNull(dVar3);
        this.CI = by(new a.a.a.b.a.b.b.a(str3, color3, dVar3::u)).l((String) vT((char) 1175322666));
        String str4 = (String) vT((char) 502005803);
        Color color4 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 50, 50, 180);
        a.a.a.b.a.b.b.d dVar4 = this.f107io;
        Objects.requireNonNull(dVar4);
        this.CJ = by(new a.a.a.b.a.b.b.a(str4, color4, dVar4::u)).l((String) vT((char) (-1759248340)));
        this.CK = new C0031b();
        this.CL = new C0031b();
        this.jc = null;
        this.CM = false;
        this.CN = null;
        this.CO = null;
        this.CP = 0L;
        this.CR = new HashMap();
        this.CS = new HashMap();
        this.CT = new HashMap();
        this.CU = false;
        aU((String) vT((char) 1381236781));
        Cz = this;
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (this.f107io.u()) {
            if (this.CN != null) {
                a.a.a.a.b.b.o.Ds(matrixStack, new class_238(this.CN), this.CG.a(), this.CH.a(), true, true, 1.5f);
            }
            if (this.CO != null) {
                a.a.a.a.b.b.o.Ds(matrixStack, new class_238(this.CO), this.CI.a(), this.CJ.a(), true, true, 1.5f);
            }
        }
    }

    private native boolean vI(class_2338 cell, class_2350 pushDir, class_2338 basePos);

    private native boolean vi(List baseSpots, class_2350 dir, class_2338 basePos);

    private native void vF(class_2350 pushDir, class_2338 cell, class_2338 basePos);

    @Override // a.a.a.b.a.b
    public void am() {
        if (!bG() && this.CK.e(this.bA.O())) {
            if (this.CB.u() && V()) {
                return;
            }
            if (this.CC.u() && Bh.field_1724.method_6115()) {
                return;
            }
            if (this.wi.u() && (Bh.field_1755 instanceof class_465)) {
                this.CM = false;
                return;
            }
            if (uZ()) {
                this.CM = false;
                return;
            }
            boolean z = this.eN.al() == J.gf;
            if (!(z ? tM(class_1802.field_8249) || tM(class_1802.field_8105) : vb(class_1802.field_8249) || vb(class_1802.field_8105))) {
                this.CM = false;
                this.CN = null;
                return;
            }
            if (!z ? vb(class_1802.field_8793) : tM(class_1802.field_8793)) {
                this.CM = false;
                this.CO = null;
                return;
            }
            this.CK.a();
            this.jc = null;
            this.CM = false;
            List<class_1657> listVc = vc();
            if (this.sZ.u()) {
                va("targets=" + listVc.size());
            }
            if (listVc.isEmpty()) {
                this.CN = null;
                this.CO = null;
                this.CR.clear();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.CR.entrySet().removeIf(e -> {
                return jCurrentTimeMillis - ((C0157x) e.getValue()).c > 2500;
            });
            for (class_1657 class_1657Var : listVc) {
                UUID uuidMethod_5667 = class_1657Var.method_5667();
                C0157x c0157x = (C0157x) this.CR.get(uuidMethod_5667);
                if (!vd(class_1657Var.method_24515()) || (c0157x != null && new class_238(c0157x.b).method_994(class_1657Var.method_5829()))) {
                    List listVf = vf(class_1657Var);
                    va(class_1657Var.method_5477().getString() + " baseSpots=" + listVf.size());
                    if (listVf.isEmpty()) {
                        this.CR.remove(uuidMethod_5667);
                    } else {
                        List listVu = vu(class_1657Var, vh(listVf));
                        va("spots=" + listVu.size() + (listVu.isEmpty() ? (String) vT((char) (-115933138)) : " top=" + ((C0137d) listVu.get(0)).f));
                        if (!listVu.isEmpty() && !vw(class_1657Var) && !vz(class_1657Var)) {
                            this.CP = System.currentTimeMillis() + 400;
                            if (vA(class_1657Var, listVu)) {
                                this.jc = class_1657Var;
                                this.CM = true;
                                return;
                            }
                        }
                    }
                } else {
                    this.CR.remove(uuidMethod_5667);
                }
            }
            if (this.CM) {
                return;
            }
            this.CN = null;
            this.CO = null;
        }
    }

    private native void ci(int slot);

    private native float vK(class_2350 dir);

    private native boolean vk(class_2680 state);

    private native int vv(class_2338 pos, class_2350 excludeDir);

    private native boolean vw(class_1657 p);

    private static /* synthetic */ C0157x vP(class_2350 facing, class_2338 pos, UUID k) {
        return new C0157x(facing, pos.method_10062());
    }

    private native boolean vH(class_2338 cell, class_2338 basePos, class_2350 pushDir);

    private native boolean vd(class_2338 pos);

    public static native void uY(class_2350 i);

    @Override // a.a.a.b.a.b
    public void z() {
        v();
    }

    private native void vx(class_1657 p);

    private native class_2350 vm(class_2338 pos, double range, boolean allowReplaceable);

    private native void ne(int slot);

    private static /* synthetic */ double vQ(C0137d s) {
        return -s.f;
    }

    private native boolean vj(class_2338 pos);

    private native class_2338 vE(class_2338 pos);

    private native boolean vl(class_2338 pos, class_2350 side, double range);

    private native List vf(class_1657 p);

    private native List vc();

    private native class_2350 vo(class_2338 pos, double range);

    static {
        ___.___(avcodec.AV_CODEC_ID_RASC, O.class);
        ____.___236_450(O.class);
    }

    private native boolean vb(class_1792 item);

    public native boolean uX();

    private native void vy(class_1657 p);

    private native void va(String msg);

    private native boolean vD(class_2338 pos);

    private native void vC(class_1657 player, class_2350 facing, class_2338 pos);

    private native boolean vs(class_2338 pistonPos, class_2350 pushDir);

    private native boolean vB(class_2338 pos, class_1657 target);

    private native void vO();

    private native void vN();

    private native float vL(class_2338 pos);

    private native List vu(class_1657 player, List spots);

    private static native Object vT(char c);
}
