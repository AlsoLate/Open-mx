package a.a.a.b.a.a.f;

import a.a.a.a.a.a.C0029z;
import a.a.a.a.b.a.C0030a;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.gj;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1684;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2595;
import net.minecraft.class_2611;
import net.minecraft.class_2627;
import net.minecraft.class_2640;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/p.class */
public class C0082p extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a vs;
    private final a.a.a.b.a.b.b.a vq;
    public final a.a.a.b.a.b.b.d vt;
    private final a.a.a.b.a.b.b.a va;
    private final a.a.a.b.a.b.b.a vh;
    private final a.a.a.b.a.b.b.a vm;
    private final a.a.a.b.a.b.b.f ve;
    private final a.a.a.b.a.b.b.a vn;
    private final a.a.a.b.a.b.b.a vr;
    private final a.a.a.b.a.b.b.a vk;
    private final a.a.a.b.a.b.b.a vp;
    public final a.a.a.b.a.b.b.d vv;
    private final a.a.a.b.a.b.b.a vd;
    public static C0082p uW;
    private final a.a.a.b.a.b.b.a vl;
    public final a.a.a.b.a.b.b.d vg;
    private final a.a.a.b.a.b.b.a vi;
    private final a.a.a.b.a.b.b.a vb;
    private final a.a.a.b.a.b.b.a vw;
    public final a.a.a.b.a.b.b.d vx;
    private final a.a.a.b.a.b.b.a vo;
    private final a.a.a.b.a.b.b.a vj;
    private final a.a.a.b.a.b.b.d vc;
    private final a.a.a.b.a.b.b.d uY;
    private final a.a.a.b.a.b.b.a uZ;
    public final a.a.a.b.a.b.b.d vu;
    public final a.a.a.b.a.b.b.d vf;
    private final a.a.a.b.a.b.b.d uX;
    public final a.a.a.b.a.b.b.i j;
    public static boolean $skidonion$191965482;

    static {
        ___.___(167, C0082p.class);
        ____.___167_30(C0082p.class);
    }

    private void qb(class_4587 matrices, float minX, float minY, float maxY, class_1309 living) {
        float f = maxY - minY;
        float fMethod_6032 = living.method_6032();
        float fMax = Math.max(0.0f, Math.min(1.0f, fMethod_6032 / living.method_6063()));
        a.a.a.a.b.b.c.dI(matrices, minX - 4.0f, minY, 1.0f, f, Color.BLACK);
        a.a.a.a.b.b.c.dI(matrices, minX - 4.0f, maxY - (f * fMax), 1.0f, f * fMax, qc(fMethod_6032));
    }

    private void qf(class_332 drawContext, class_1542 itemEntity, float tickDelta) {
        double[] dArrQe = qe(itemEntity, tickDelta);
        if (dArrQe == null) {
            return;
        }
        int iMethod_7947 = itemEntity.method_6983().method_7947();
        String str = (this.vu.u() ? itemEntity.method_6983().method_7964() : itemEntity.method_6983().method_7909().method_7848()).getString() + ((!this.vv.u() || iMethod_7947 <= 1) ? (String) qj((char) (-326696960)) : " x" + iMethod_7947);
        drawContext.method_51433(Bh.field_1772, str, (int) ((dArrQe[0] + ((dArrQe[2] - dArrQe[0]) / 2.0d)) - (((double) Bh.field_1772.method_1727(str)) / 2.0d)), (int) (dArrQe[1] - 10.0d), this.vw.a().getRGB(), false);
    }

    private Color qc(float health) {
        if (health >= 20.0f) {
            return this.uZ.a();
        }
        return health > 10.0f ? this.va.a() : this.vb.a();
    }

    private void pZ(class_4587 matrices, class_1297 entity, Color outlineColor, Color fillColor, boolean outline, boolean fill, float tickDelta, boolean isPlayer) {
        double[] dArrQe = qe(entity, tickDelta);
        if (dArrQe == null) {
            return;
        }
        float f = (float) dArrQe[0];
        float f2 = (float) dArrQe[1];
        float f3 = (float) dArrQe[2];
        float f4 = (float) dArrQe[3];
        if (f3 - f <= 0.0f || f4 - f2 <= 0.0f) {
            return;
        }
        if (fill) {
            a.a.a.a.b.b.c.dI(matrices, f, f2, f3 - f, f4 - f2, fillColor);
        }
        if (outline) {
            qa(matrices, f, f2, f3, f4, outlineColor);
        }
        if (this.uY.u() && (entity instanceof class_1309)) {
            class_1309 class_1309Var = (class_1309) entity;
            if (class_1309Var.method_6063() > 0.0f && class_1309Var.method_6032() > 0.0f) {
                qb(matrices, f, f2, f4, class_1309Var);
            }
        }
        if (isPlayer && this.vc.u() && (entity instanceof class_1657)) {
            qd(matrices, f3, f2, f4, (class_1657) entity);
        }
    }

    private void qd(class_4587 matrices, float maxX, float minY, float maxY, class_1657 player) {
        float f = (maxY - minY) / 4.0f;
        ArrayList arrayList = new ArrayList();
        arrayList.add((class_1799) player.method_31548().field_7548.get(3));
        arrayList.add((class_1799) player.method_31548().field_7548.get(2));
        arrayList.add((class_1799) player.method_31548().field_7548.get(1));
        arrayList.add((class_1799) player.method_31548().field_7548.get(0));
        for (int i = 0; i < arrayList.size(); i++) {
            class_1799 class_1799Var = (class_1799) arrayList.get(i);
            if (!class_1799Var.method_7960() && class_1799Var.method_7936() > 0) {
                float fMax = Math.max(0.0f, Math.min(1.0f, (class_1799Var.method_7936() - class_1799Var.method_7919()) / class_1799Var.method_7936()));
                float f2 = minY + (f * i) + f;
                float fMin = Math.min(f, f * fMax * this.ve.P());
                a.a.a.a.b.b.c.dI(matrices, maxX + 1.5f, f2 - fMin, 1.5f, fMin, this.vd.a());
            }
        }
    }

    private double[] qe(class_1297 ent, float tickDelta) {
        double dH = C0030a.h(ent.field_6038, ent.method_23317(), tickDelta);
        double dH2 = C0030a.h(ent.field_5971, ent.method_23318(), tickDelta);
        double dH3 = C0030a.h(ent.field_5989, ent.method_23321(), tickDelta);
        class_238 class_238VarMethod_5829 = ent.method_5829();
        class_238 class_238Var = new class_238(((class_238VarMethod_5829.field_1323 - ent.method_23317()) + dH) - 0.05d, (class_238VarMethod_5829.field_1322 - ent.method_23318()) + dH2, ((class_238VarMethod_5829.field_1321 - ent.method_23321()) + dH3) - 0.05d, (class_238VarMethod_5829.field_1320 - ent.method_23317()) + dH + 0.05d, (class_238VarMethod_5829.field_1325 - ent.method_23318()) + dH2 + 0.15d, (class_238VarMethod_5829.field_1324 - ent.method_23321()) + dH3 + 0.05d);
        double dMin = Double.POSITIVE_INFINITY;
        double dMin2 = Double.POSITIVE_INFINITY;
        double dMax = Double.NEGATIVE_INFINITY;
        double dMax2 = Double.NEGATIVE_INFINITY;
        boolean z = false;
        for (class_243 class_243Var : new class_243[]{new class_243(class_238Var.field_1323, class_238Var.field_1322, class_238Var.field_1321), new class_243(class_238Var.field_1323, class_238Var.field_1325, class_238Var.field_1321), new class_243(class_238Var.field_1320, class_238Var.field_1322, class_238Var.field_1321), new class_243(class_238Var.field_1320, class_238Var.field_1325, class_238Var.field_1321), new class_243(class_238Var.field_1323, class_238Var.field_1322, class_238Var.field_1324), new class_243(class_238Var.field_1323, class_238Var.field_1325, class_238Var.field_1324), new class_243(class_238Var.field_1320, class_238Var.field_1322, class_238Var.field_1324), new class_243(class_238Var.field_1320, class_238Var.field_1325, class_238Var.field_1324)}) {
            class_243 class_243VarZP = a.a.a.a.b.b.n.zP(new class_243(class_243Var.field_1352, class_243Var.field_1351, class_243Var.field_1350));
            if (class_243VarZP.field_1350 > 0.0d && class_243VarZP.field_1350 < 1.0d) {
                z = true;
                dMin = Math.min(class_243VarZP.field_1352, dMin);
                dMin2 = Math.min(class_243VarZP.field_1351, dMin2);
                dMax = Math.max(class_243VarZP.field_1352, dMax);
                dMax2 = Math.max(class_243VarZP.field_1351, dMax2);
            }
        }
        if (z) {
            return new double[]{dMin, dMin2, dMax, dMax2};
        }
        return null;
    }

    @a.a.a.a.a.b.b
    public void qg(C0029z event) {
        if (!bG() && this.vx.u()) {
            class_1684 class_1684VarB = event.b();
            if (class_1684VarB instanceof class_1684) {
                class_1684 class_1684Var = class_1684VarB;
                if (class_1684Var.method_24921() == null) {
                    Bh.field_1687.method_18456().stream().min(Comparator.comparingDouble(p -> {
                        return p.method_19538().method_1022(new class_243(class_1684Var.method_23317(), class_1684Var.method_23318(), class_1684Var.method_23321()));
                    })).ifPresent(player -> {
                        class_1684Var.method_5665(player.method_5477());
                        class_1684Var.method_5880(true);
                    });
                } else {
                    class_1684Var.method_5665(class_1684Var.method_24921().method_5477());
                    class_1684Var.method_5880(true);
                }
            }
        }
    }

    private void qa(class_4587 matrices, float posX, float posY, float endPosX, float endPosY, Color col) {
        if (this.uX.u()) {
            a.a.a.a.b.b.c.dI(matrices, posX - 1.0f, posY, 1.5f, (endPosY - posY) + 0.5f, Color.BLACK);
            a.a.a.a.b.b.c.dI(matrices, posX - 1.0f, posY - 0.5f, (endPosX - posX) + 1.5f, 1.5f, Color.BLACK);
            a.a.a.a.b.b.c.dI(matrices, endPosX - 1.0f, posY, 1.5f, (endPosY - posY) + 0.5f, Color.BLACK);
            a.a.a.a.b.b.c.dI(matrices, posX - 1.0f, endPosY - 1.0f, (endPosX - posX) + 1.5f, 1.5f, Color.BLACK);
        }
        a.a.a.a.b.b.c.dI(matrices, posX - 0.5f, posY, 0.5f, endPosY - posY, col);
        a.a.a.a.b.b.c.dI(matrices, posX, endPosY - 0.5f, endPosX - posX, 0.5f, col);
        a.a.a.a.b.b.c.dI(matrices, posX - 0.5f, posY, (endPosX - posX) + 0.5f, 0.5f, col);
        a.a.a.a.b.b.c.dI(matrices, endPosX - 0.5f, posY, 0.5f, endPosY - posY, col);
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (this.j.al() == EnumC0085s.hk && !bG()) {
            if (this.vf.u()) {
                for (class_746 class_746Var : Addon.x.tl()) {
                    if (class_746Var instanceof class_1542) {
                        boolean z = this.vk.f;
                        boolean z2 = this.vj.f;
                        if (z || z2) {
                            pZ(drawContext.method_51448(), class_746Var, this.vk.a(), this.vj.a(), z, z2, tickDelta, false);
                        }
                    } else if (class_746Var != Bh.field_1724 || (this.vg.u() && !Bh.field_1690.method_31044().method_31034())) {
                        if (class_746Var instanceof class_1657) {
                            boolean z3 = this.vm.f;
                            boolean z4 = this.vl.f;
                            if (z3 || z4) {
                                pZ(drawContext.method_51448(), class_746Var, this.vm.a(), this.vl.a(), z3, z4, tickDelta, true);
                            }
                        }
                    }
                }
            }
            if (this.vt.u()) {
                for (class_1297 class_1297Var : Addon.x.tl()) {
                    if (class_1297Var instanceof class_1542) {
                        qf(drawContext, (class_1542) class_1297Var, tickDelta);
                    }
                }
            }
        }
    }

    public C0082p() {
        super((String) qj((char) 61669377), a.a.a.b.a.h.eH);
        this.j = bB(new a.a.a.b.a.b.b.i((String) qj((char) 605224962), EnumC0085s.hj));
        this.uX = bA(new a.a.a.b.a.b.b.d((String) qj((char) (-480706557)), true, () -> {
            return this.j.al() == EnumC0085s.hk;
        }));
        this.uY = bA(new a.a.a.b.a.b.b.d((String) qj((char) 1767899140), true, () -> {
            return this.j.al() == EnumC0085s.hk;
        }));
        this.uZ = by(new a.a.a.b.a.b.b.a((String) qj((char) (-25427963)), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.j.al() == EnumC0085s.hk;
        }));
        this.va = by(new a.a.a.b.a.b.b.a((String) qj((char) 1906835462), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.j.al() == EnumC0085s.hk;
        }));
        this.vb = by(new a.a.a.b.a.b.b.a((String) qj((char) (-1016987641)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.j.al() == EnumC0085s.hk;
        }));
        this.vc = bA(new a.a.a.b.a.b.b.d((String) qj((char) (-50135032)), true, () -> {
            return this.j.al() == EnumC0085s.hk;
        }));
        this.vd = by(new a.a.a.b.a.b.b.a((String) qj((char) 1566703625), new Color(3145472), () -> {
            return this.j.al() == EnumC0085s.hk && this.vc.u();
        }));
        this.ve = bz(new a.a.a.b.a.b.b.f((String) qj((char) (-173146102)), 1.0d, 0.0d, 2.0d, 0.1d, () -> {
            return this.j.al() == EnumC0085s.hk && this.vc.u();
        }));
        this.vf = bA(new a.a.a.b.a.b.b.d((String) qj((char) 948502539), true).B());
        String str = (String) qj((char) 1031995404);
        a.a.a.b.a.b.b.d dVar = this.vf;
        Objects.requireNonNull(dVar);
        this.vg = bA(new a.a.a.b.a.b.b.d(str, false, dVar::y));
        this.vh = by(new a.a.a.b.a.b.b.a((String) qj((char) 1882325005), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_MVDV, 129, 100), () -> {
            return this.j.al() != EnumC0085s.hk && this.vf.y();
        }).f(false));
        this.vi = by(new a.a.a.b.a.b.b.a((String) qj((char) (-1788411890)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_MVDV, 129, 100), () -> {
            return this.j.al() != EnumC0085s.hk && this.vf.y();
        }).f(false));
        String str2 = (String) qj((char) (-1433141233));
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100);
        a.a.a.b.a.b.b.d dVar2 = this.vf;
        Objects.requireNonNull(dVar2);
        this.vj = by(new a.a.a.b.a.b.b.a(str2, color, dVar2::y).f(true));
        String str3 = (String) qj((char) 1957101584);
        Color color2 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100);
        a.a.a.b.a.b.b.d dVar3 = this.vf;
        Objects.requireNonNull(dVar3);
        this.vk = by(new a.a.a.b.a.b.b.a(str3, color2, dVar3::y).f(true));
        String str4 = (String) qj((char) (-1473249263));
        Color color3 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100);
        a.a.a.b.a.b.b.d dVar4 = this.vf;
        Objects.requireNonNull(dVar4);
        this.vl = by(new a.a.a.b.a.b.b.a(str4, color3, dVar4::y).f(true));
        String str5 = (String) qj((char) (-1926627310));
        Color color4 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100);
        a.a.a.b.a.b.b.d dVar5 = this.vf;
        Objects.requireNonNull(dVar5);
        this.vm = by(new a.a.a.b.a.b.b.a(str5, color4, dVar5::y).f(true));
        this.vn = by(new a.a.a.b.a.b.b.a((String) qj((char) 185466899), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 198, 123, 100), () -> {
            return this.j.al() != EnumC0085s.hk && this.vf.y();
        }).f(false));
        this.vo = by(new a.a.a.b.a.b.b.a((String) qj((char) (-1361838060)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 198, 123, 100), () -> {
            return this.j.al() != EnumC0085s.hk && this.vf.y();
        }).f(false));
        this.vp = by(new a.a.a.b.a.b.b.a((String) qj((char) 1870462997), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 100, avcodec.AV_CODEC_ID_SGA_VIDEO, 100), () -> {
            return this.j.al() != EnumC0085s.hk && this.vf.y();
        }).f(false));
        this.vq = by(new a.a.a.b.a.b.b.a((String) qj((char) 1579352086), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 100, avcodec.AV_CODEC_ID_SGA_VIDEO, 100), () -> {
            return this.j.al() != EnumC0085s.hk && this.vf.y();
        }).f(false));
        this.vr = by(new a.a.a.b.a.b.b.a((String) qj((char) (-1780350953)), new Color(15, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100), () -> {
            return this.j.al() != EnumC0085s.hk && this.vf.y();
        }).f(false));
        this.vs = by(new a.a.a.b.a.b.b.a((String) qj((char) 2084110360), new Color(15, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100), () -> {
            return this.j.al() != EnumC0085s.hk && this.vf.y();
        }).f(false));
        this.vt = bA(new a.a.a.b.a.b.b.d((String) qj((char) (-1078722535)), false).B());
        String str6 = (String) qj((char) 1814036506);
        a.a.a.b.a.b.b.d dVar6 = this.vt;
        Objects.requireNonNull(dVar6);
        this.vu = bA(new a.a.a.b.a.b.b.d(str6, false, dVar6::y));
        String str7 = (String) qj((char) 448528411);
        a.a.a.b.a.b.b.d dVar7 = this.vt;
        Objects.requireNonNull(dVar7);
        this.vv = bA(new a.a.a.b.a.b.b.d(str7, true, dVar7::y));
        String str8 = (String) qj((char) (-619315172));
        Color color5 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO);
        a.a.a.b.a.b.b.d dVar8 = this.vt;
        Objects.requireNonNull(dVar8);
        this.vw = by(new a.a.a.b.a.b.b.a(str8, color5, dVar8::y));
        this.vx = bA(new a.a.a.b.a.b.b.d((String) qj((char) 997851165), true));
        aU((String) qj((char) (-1708261346)));
        uW = this;
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (this.j.al() == EnumC0085s.hk) {
            return;
        }
        if (this.vt.u()) {
            for (gj gjVar : Addon.x.tl()) {
                if (gjVar instanceof class_1542) {
                    gj gjVar2 = (class_1542) gjVar;
                    int iMethod_7947 = gjVar2.method_6983().method_7947();
                    a.a.a.a.b.b.o.Di((this.vu.u() ? gjVar2.method_6983().method_7964() : gjVar2.method_6983().method_7909().method_7848()).getString() + ((!this.vv.u() || iMethod_7947 <= 1) ? (String) qj((char) 780468224) : " x" + iMethod_7947), gjVar2.getDimensions().method_30757(new class_243(C0030a.h(((class_1542) gjVar2).field_6038, gjVar2.method_23317(), Bh.method_60646().method_60637(true)), C0030a.h(((class_1542) gjVar2).field_5971, gjVar2.method_23318(), Bh.method_60646().method_60637(true)), C0030a.h(((class_1542) gjVar2).field_5989, gjVar2.method_23321(), Bh.method_60646().method_60637(true)))).method_1009(0.0d, 0.1d, 0.0d).method_1005().method_1031(0.0d, 0.5d, 0.0d), this.vw.a());
                }
            }
        }
        if (this.vf.u()) {
            if (this.vj.f || this.vl.f) {
                for (gj gjVar3 : Addon.x.tl()) {
                    if ((gjVar3 instanceof class_1542) && (this.vj.f || this.vk.f)) {
                        a.a.a.a.b.b.o.Dr(matrixStack, gjVar3.getDimensions().method_30757(new class_243(C0030a.h(((class_1297) gjVar3).field_6038, gjVar3.method_23317(), Bh.method_60646().method_60637(true)), C0030a.h(((class_1297) gjVar3).field_5971, gjVar3.method_23318(), Bh.method_60646().method_60637(true)), C0030a.h(((class_1297) gjVar3).field_5989, gjVar3.method_23321(), Bh.method_60646().method_60637(true)))), this.vj.a(), this.vk.a(), this.vk.f, this.vj.f);
                    } else if (gjVar3 != Bh.field_1724 || (this.vg.u() && !Bh.field_1690.method_31044().method_31034())) {
                        if ((gjVar3 instanceof class_1657) && (this.vl.f || this.vm.f)) {
                            a.a.a.a.b.b.o.Dr(matrixStack, gjVar3.getDimensions().method_30757(new class_243(C0030a.h(((class_1297) gjVar3).field_6038, gjVar3.method_23317(), Bh.method_60646().method_60637(true)), C0030a.h(((class_1297) gjVar3).field_5971, gjVar3.method_23318(), Bh.method_60646().method_60637(true)), C0030a.h(((class_1297) gjVar3).field_5989, gjVar3.method_23321(), Bh.method_60646().method_60637(true)))).method_1009(0.0d, 0.1d, 0.0d), this.vl.a(), this.vm.a(), this.vm.f, this.vl.f);
                        }
                    }
                }
            }
            for (class_2586 class_2586Var : a.a.a.a.b.i.f.Ju()) {
                if ((class_2586Var instanceof class_2595) && (this.vn.f || this.vo.f)) {
                    a.a.a.a.b.b.o.Dr(matrixStack, new class_238(class_2586Var.method_11016()), this.vn.a(), this.vo.a(), this.vo.f, this.vn.f);
                } else if ((class_2586Var instanceof class_2611) && (this.vp.f || this.vq.f)) {
                    a.a.a.a.b.b.o.Dr(matrixStack, new class_238(class_2586Var.method_11016()), this.vp.a(), this.vq.a(), this.vq.f, this.vp.f);
                } else if ((class_2586Var instanceof class_2627) && (this.vr.f || this.vs.f)) {
                    a.a.a.a.b.b.o.Dr(matrixStack, new class_238(class_2586Var.method_11016()), this.vr.a(), this.vs.a(), this.vs.f, this.vr.f);
                } else if ((class_2586Var instanceof class_2640) && (this.vh.f || this.vi.f)) {
                    a.a.a.a.b.b.o.Dr(matrixStack, new class_238(class_2586Var.method_11016()), this.vh.a(), this.vi.a(), this.vi.f, this.vh.f);
                }
            }
        }
    }

    private static native Object qj(char c);
}
