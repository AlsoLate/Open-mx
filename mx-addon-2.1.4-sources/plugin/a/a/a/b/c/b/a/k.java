package a.a.a.b.c.b.a;

import a.a.a.a.b.a.o;
import a.a.a.a.b.a.t;
import a.a.a.a.b.b.l;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.EnumC0171l;
import a.a.a.b.a.a.i.v;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_7833;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/b/a/k.class */
public class k extends d {
    public double Xm;
    public boolean Xl;
    private final o qu;
    private final o Xn;
    public final o mG;
    private final HashMap Xo;
    private boolean yY;
    private List yH;
    private final a.a.a.b.a.b Xk;
    static Object Xp;

    private void KC() {
        C0170k c0170kLH = C0170k.lH();
        if (c0170kLH != null) {
            this.yW = c0170kLH.me();
        }
    }

    private boolean KL(a.a.a.b.a.b.b.d parent, a.a.a.b.a.b.a setting) {
        boolean zY = parent.y();
        parent.z(true);
        boolean zF = setting.F();
        parent.z(zY);
        return !zF;
    }

    private boolean KK(a.a.a.b.a.b.b.d parent, a.a.a.b.a.b.a setting) {
        boolean zY = parent.y();
        parent.z(true);
        boolean zF = setting.F();
        parent.z(false);
        boolean zF2 = setting.F();
        parent.z(zY);
        return !zF || zF2;
    }

    private double KJ(a.a.a.b.a.b.b.d parent) {
        o oVar = (o) this.Xo.get(parent);
        if (oVar == null) {
            oVar = new o();
            this.Xo.put(parent, oVar);
        }
        return oVar.a(parent.y() ? 1.0d : 0.0d, 200L, t.gR);
    }

    @Override // a.a.a.b.c.b.a.d
    public boolean sJ(int mouseX, int mouseY) {
        KC();
        return super.sJ(mouseX, mouseY);
    }

    public a.a.a.b.a.b KN() {
        return this.Xk;
    }

    @Override // a.a.a.b.c.b.a.d, a.a.a.b.c.b.b
    public int lj() {
        KC();
        if (!this.Xl) {
            return super.lj();
        }
        int iLj = super.lj();
        for (a.a.a.b.c.b.b bVar : this.yH) {
            if (!bVar.sB()) {
                iLj += bVar.lj() + 1;
            }
        }
        return iLj + 2;
    }

    public void KB() {
        ArrayList arrayList = new ArrayList();
        for (a.a.a.b.a.b.a aVar : this.Xk.bF()) {
            if (aVar instanceof a.a.a.b.a.b.b.g) {
                arrayList.add(new a((a.a.a.b.a.b.b.g) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.d) {
                arrayList.add(new j((a.a.a.b.a.b.b.d) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.b) {
                arrayList.add(new i((a.a.a.b.a.b.b.b) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.h) {
                arrayList.add(new h((a.a.a.b.a.b.b.h) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.f) {
                arrayList.add(new e((a.a.a.b.a.b.b.f) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.i) {
                arrayList.add(new b((a.a.a.b.a.b.b.i) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.a) {
                arrayList.add(new c((a.a.a.b.a.b.b.a) aVar));
            }
        }
        this.yH = arrayList;
    }

    @Override // a.a.a.b.c.b.a.d, a.a.a.b.c.b.b
    public void cd(class_332 context, int mouseX, int mouseY, float partialTicks) {
        KC();
        if (this.yY) {
            return;
        }
        boolean zSJ = sJ(mouseX, mouseY);
        boolean zCg = cg();
        double dA = this.Xn.a(zSJ ? 1.0d : 0.0d, 100L, t.gR);
        double dA2 = this.qu.a(zCg ? 1.0d : 0.0d, 160L, t.gR);
        double dSq = sq();
        Color colorA = C0170k.lH().mw.a();
        Color colorA2 = C0170k.lH().mv.a();
        Color color = new Color(colorA.getRed(), colorA.getGreen(), colorA.getBlue(), colorA.getAlpha());
        int iMl = C0170k.lH().ml();
        int iMm = C0170k.lH().mm();
        int iMax = Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) Math.round(((double) iMl) + (((double) (iMm - iMl)) * dA))));
        Color colorA3 = l.a(color, new Color(colorA2.getRed(), colorA2.getGreen(), colorA2.getBlue(), iMm), dA);
        float f = this.yW - 0.5f;
        float fMin = Math.min(10.0f, Math.min(this.yV, f) / 2.0f);
        boolean zMi = C0170k.lH().mi();
        boolean zMc = C0170k.lH().mc();
        if (zMc) {
            yQ(context, this.yV, f, (float) dA, (float) dA2);
            if (dA2 > 0.001d) {
                a.a.a.a.b.b.c.dZ(context.method_51448(), this.U + 2.0f, this.V + (f * 0.25f), 2.0f, f * 0.5f, 1.0f, sL(l.d(a.a.a.a.b.b.i.k, (int) (190.0d * dA2))));
            }
            float fUA = uA(this.V, f);
            yS((zSJ && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) ? (String) KP((char) 353566720) : this.Xk.aX(), this.U + 7.0f, fUA, this.yV - (C0170k.lH().mj.f ? 23.0f : 13.0f), l.a(a.a.a.a.b.b.i.i, a.a.a.a.b.b.i.h, dA2));
            if (C0170k.lH().mj.f) {
                Color colorA4 = l.a(a.a.a.a.b.b.i.i, a.a.a.a.b.b.i.k, dA);
                switch (g.f168a[((v) C0170k.lH().mk.al()).ordinal()]) {
                    case 1:
                        sM(this.Xl ? (String) KP((char) 2077884417) : (String) KP((char) (-417529854)), (this.U + this.yV) - 11.0f, fUA, sL(colorA4));
                        break;
                    case 2:
                        sM(this.Xl ? (String) KP((char) 883490819) : (String) KP((char) (-1000407036)), (this.U + this.yV) - 11.0f, fUA, sL(colorA4));
                        break;
                    case 3:
                        float fY = a.a.a.c.a.l.c.Y((String) KP((char) 2140930053));
                        float fZ = a.a.a.c.a.l.c.Z((String) KP((char) (-1796931579)));
                        Color colorSL = sL(colorA4);
                        if (colorSL.getAlpha() >= 4) {
                            a.a.a.c.a.l.c.P(context.method_51448(), (String) KP((char) (-2051342331)), ((this.U + this.yV) - 10.0f) - (fY / 2.0f), this.V + ((f - fZ) / 2.0f), colorSL.getRGB());
                        }
                        break;
                }
            }
        } else if (zMi) {
            float fMk = C0170k.lH().mk();
            context.method_51448().method_22903();
            context.method_51448().method_46416(0.0f, -((float) (dA * 1.5d)), 0.0f);
            a.a.a.a.b.b.c.dI(context.method_51448(), this.U, this.V, this.yV, f, new Color(8, 20, 30, Math.round(110.0f * fMk)));
            int i = (int) (((double) this.yV) * dA2);
            if (i > 0) {
                a.a.a.a.b.b.c.dI(context.method_51448(), this.U, this.V, i, f, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.round(40.0f * fMk)));
            }
            a.a.a.a.b.b.c.eA(context.method_51448(), this.U, this.V, 2.0f, f, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.round(255.0f * fMk)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.round(80.0f * fMk)));
            if (dA2 >= 0.5d) {
                a.a.a.a.b.b.c.dN(context.method_51448(), this.U, this.V, this.yV, f, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.round(60.0f * fMk)).getRGB());
            }
            if (dA2 > 0.009999999776482582d && dA2 < 0.9900000095367432d) {
                float f2 = this.U + (this.yV * ((float) dA2));
                a.a.a.a.b.b.c.dF(context.method_51448(), f2, this.V, f2, this.V + f, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.round(120.0f * fMk)).getRGB());
            }
            float fUA2 = uA(this.V, this.yW - 0.5f);
            if (zSJ && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) {
                sN((String) KP((char) (-569180160)), this.U + 2.3f, fUA2, Ir);
            } else {
                sN(this.Xk.aX(), this.U + 2.3f, fUA2, cg() ? Ir : Iq);
            }
            if (C0170k.lH().mj.f) {
                boolean z = this.Xl || this.Xm > 0.0d;
                int rgb = C0170k.lH().mj.a().getRGB();
                switch (g.f168a[((v) C0170k.lH().mk.al()).ordinal()]) {
                    case 1:
                        sN(this.Xl ? (String) KP((char) 27328518) : (String) KP((char) (-1719402494)), (this.U + this.yV) - 8.0f, fUA2, rgb);
                        break;
                    case 2:
                        sN(this.Xl ? (String) KP((char) 1349320707) : (String) KP((char) 1831731204), (this.U + this.yV) - 8.0f, fUA2, rgb);
                        break;
                    case 3:
                        float fY2 = a.a.a.c.a.l.c.Y((String) KP((char) (-1645936635)));
                        float fZ2 = a.a.a.c.a.l.c.Z((String) KP((char) 2000748549));
                        float f3 = (this.U + this.yV) - fMin;
                        float f4 = this.V + (f / 2.0f);
                        float f5 = f3 - (fY2 / 2.0f);
                        float f6 = f4 - (fZ2 / 2.0f);
                        int iKF = KF();
                        float fMin2 = iKF <= 0 ? 0.0f : (float) Math.min(1.0d, Math.max(0.0d, this.Xm / ((double) iKF)));
                        if (fMin2 > 0.001f) {
                            float fCurrentTimeMillis = ((System.currentTimeMillis() % 2000) / 2000.0f) * 360.0f * fMin2;
                            context.method_51448().method_22903();
                            context.method_51448().method_46416(f3, f4, 0.0f);
                            context.method_51448().method_22907(class_7833.field_40718.rotationDegrees(fCurrentTimeMillis));
                            a.a.a.c.a.l.c.P(context.method_51448(), (String) KP((char) (-2071330811)), (-fY2) / 2.0f, (-fZ2) / 2.0f, rgb);
                            context.method_51448().method_22909();
                        } else {
                            a.a.a.c.a.l.c.P(context.method_51448(), (String) KP((char) (-1857552379)), f5, f6, rgb);
                        }
                        break;
                }
            }
            if (dA2 >= 0.5d) {
                float fCurrentTimeMillis2 = this.U + (((System.currentTimeMillis() % 600) / 600.0f) * this.yV);
                a.a.a.a.b.b.c.dF(context.method_51448(), fCurrentTimeMillis2, this.V + f, fCurrentTimeMillis2 + 8.0f, this.V + f, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.round(140.0f * fMk)).getRGB());
            }
            context.method_51448().method_22909();
        } else if (C0170k.lH().mn.al() != EnumC0171l.dB) {
            Color colorLX = C0170k.lH().lX(dSq);
            a.a.a.a.b.b.c.dI(context.method_51448(), this.U, this.V, this.yV, f, l.a(colorA3, new Color(colorLX.getRed(), colorLX.getGreen(), colorLX.getBlue(), iMax), dA2));
        } else if (dA2 >= 0.999d) {
            a.a.a.a.b.b.c.dL(context.method_51448(), this.U, this.V, this.yV, f, C0170k.lH().lP(), C0170k.lH().lQ(), iMax);
        } else {
            a.a.a.a.b.b.c.dI(context.method_51448(), this.U, this.V, this.yV, f, colorA3);
            int iRound = (int) Math.round(((double) iMax) * dA2);
            if (iRound > 0) {
                a.a.a.a.b.b.c.dL(context.method_51448(), this.U, this.V, this.yV, f, C0170k.lH().lP(), C0170k.lH().lQ(), iRound);
            }
        }
        if (!zMi && !zMc) {
            float fUA3 = uA(this.V, this.yW - 0.5f);
            if (zSJ && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) {
                sN((String) KP((char) (-1717370880)), this.U + 2.3f, fUA3, Ir);
            } else {
                sN(this.Xk.aX(), this.U + 2.3f, fUA3, cg() ? Ir : Iq);
            }
            if (C0170k.lH().mj.f) {
                boolean z2 = this.Xl || this.Xm > 0.0d;
                switch (g.f168a[((v) C0170k.lH().mk.al()).ordinal()]) {
                    case 1:
                        sN(this.Xl ? (String) KP((char) 1368457222) : (String) KP((char) 328269826), (this.U + this.yV) - 8.0f, fUA3, C0170k.lH().mj.a().getRGB());
                        break;
                    case 2:
                        sN(this.Xl ? (String) KP((char) (-2021130237)) : (String) KP((char) (-1487994876)), (this.U + this.yV) - 8.0f, fUA3, C0170k.lH().mj.a().getRGB());
                        break;
                    case 3:
                        int rgb2 = C0170k.lH().mj.a().getRGB();
                        float fY3 = a.a.a.c.a.l.c.Y((String) KP((char) (-1948450811)));
                        float fZ3 = a.a.a.c.a.l.c.Z((String) KP((char) (-1253048315)));
                        float f7 = (this.U + this.yV) - fMin;
                        float f8 = this.V + (f / 2.0f);
                        float f9 = f7 - (fY3 / 2.0f);
                        float f10 = f8 - (fZ3 / 2.0f);
                        int iKF2 = KF();
                        float fMin3 = iKF2 <= 0 ? 0.0f : (float) Math.min(1.0d, Math.max(0.0d, this.Xm / ((double) iKF2)));
                        if (fMin3 > 0.001f) {
                            float fCurrentTimeMillis3 = ((System.currentTimeMillis() % 2000) / 2000.0f) * 360.0f * fMin3;
                            context.method_51448().method_22903();
                            context.method_51448().method_46416(f7, f8, 0.0f);
                            context.method_51448().method_22907(class_7833.field_40718.rotationDegrees(fCurrentTimeMillis3));
                            a.a.a.c.a.l.c.P(context.method_51448(), (String) KP((char) 500957189), (-fY3) / 2.0f, (-fZ3) / 2.0f, rgb2);
                            context.method_51448().method_22909();
                        } else {
                            a.a.a.c.a.l.c.P(context.method_51448(), (String) KP((char) 1967718405), f9, f10, rgb2);
                        }
                        break;
                }
            }
        }
        if (this.Xl || this.Xm > 0.0d) {
            double dKE = KE();
            double dMax = Math.max(0.0d, Math.min(this.Xm, dKE));
            float f11 = dKE <= 0.0d ? 0.0f : (float) (dMax / dKE);
            if (this.Xl && f11 < 0.9f) {
                for (a.a.a.b.c.b.b bVar : this.yH) {
                    if (bVar instanceof e) {
                        ((e) bVar).Cg();
                    }
                }
            }
            float f12 = (1.0f - f11) * 6.0f;
            if (!zMc && C0170k.lH().mi.u() && dMax > 0.01d) {
                float f13 = (this.V + this.yW) - 0.5f;
                float f14 = (float) ((((double) (this.V + this.yW)) + dMax) - 0.5d);
                float f15 = (float) ((((double) (this.V + this.yW)) + dMax) - 0.699999988079071d);
                float f16 = this.U + 0.6f;
                float f17 = (this.U + this.yV) - 0.6f;
                int iMin = Math.min(160, C0170k.lH().mn());
                if (C0170k.lH().mn.al() == EnumC0171l.dB) {
                    a.a.a.a.b.b.c.dL(context.method_51448(), f16, f13, 1.0f, f14 - f13, C0170k.lH().lP(), C0170k.lH().lQ(), iMin);
                    a.a.a.a.b.b.c.dL(context.method_51448(), f17 - 1.0f, f13, 1.0f, f14 - f13, C0170k.lH().lP(), C0170k.lH().lQ(), iMin);
                } else {
                    float f18 = f13;
                    while (true) {
                        float f19 = f18;
                        if (f19 < f14) {
                            float fMin4 = Math.min(f19 + 2.0f, f14);
                            int iE = l.e(C0170k.lH().lV(((double) f19) * 0.25d).getRGB(), iMin);
                            a.a.a.a.b.b.c.dF(context.method_51448(), f16, fMin4, f16, f19, iE);
                            a.a.a.a.b.b.c.dF(context.method_51448(), f17, fMin4, f17, f19, iE);
                            f18 = f19 + 2.0f;
                        }
                    }
                }
                a.a.a.a.b.b.c.dF(context.method_51448(), f16, f14, f17, f15, l.e(C0170k.lH().lV(((double) f14) * 0.25d).getRGB(), iMin));
            }
            float f20 = this.yW + 2;
            List listBF = this.Xk.bF();
            int i2 = 0;
            while (i2 < this.yH.size() && i2 < listBF.size()) {
                a.a.a.b.a.b.a aVar = (a.a.a.b.a.b.a) listBF.get(i2);
                a.a.a.b.c.b.b bVar2 = (a.a.a.b.c.b.b) this.yH.get(i2);
                bVar2.sA(this.yW);
                double dUy = bVar2.uy();
                if (dUy > 0.01d || !bVar2.sB()) {
                    bVar2.uu(this.U + 1.0f, this.V + f20 + f12);
                    bVar2.sz(this.yV - 9);
                    if (aVar instanceof a.a.a.b.a.b.b.d) {
                        a.a.a.b.a.b.b.d dVar = (a.a.a.b.a.b.b.d) aVar;
                        if (dVar.A()) {
                            bVar2.cd(context, mouseX, mouseY, partialTicks);
                            float f21 = f20 + ((float) (dUy + 2.0d));
                            double dKJ = KJ(dVar);
                            int i3 = i2 + 1;
                            while (i3 < listBF.size() && !KK(dVar, (a.a.a.b.a.b.a) listBF.get(i3))) {
                                i3++;
                            }
                            double d = 0.0d;
                            for (int i4 = i2 + 1; i4 < i3 && i4 < this.yH.size(); i4++) {
                                if (!KL(dVar, (a.a.a.b.a.b.a) listBF.get(i4))) {
                                    a.a.a.b.c.b.b bVar3 = (a.a.a.b.c.b.b) this.yH.get(i4);
                                    bVar3.sA(this.yW);
                                    double dUy2 = bVar3.uy();
                                    if (dUy2 > 0.01d || !bVar3.sB()) {
                                        d += dUy2 + 2.0d;
                                    }
                                }
                            }
                            double d2 = d * dKJ;
                            if (d2 > 0.01d) {
                                float f22 = this.V + f21 + f12 + ((1.0f - ((float) dKJ)) * 6.0f);
                                float f23 = this.U + 2.0f;
                                int i5 = this.yV - 11;
                                int i6 = ((int) f23) - 1;
                                int i7 = ((int) f22) - 1;
                                int i8 = ((int) (f23 + i5 + 8.0f)) + 1;
                                int iRound2 = ((int) Math.round(((double) f22) + d2)) + 1;
                                yN(context, i6, i7, i8, iRound2);
                                float f24 = f22;
                                for (int i9 = i2 + 1; i9 < i3 && i9 < this.yH.size(); i9++) {
                                    if (!KL(dVar, (a.a.a.b.a.b.a) listBF.get(i9))) {
                                        a.a.a.b.c.b.b bVar4 = (a.a.a.b.c.b.b) this.yH.get(i9);
                                        bVar4.sA(this.yW);
                                        double dUy3 = bVar4.uy();
                                        if (dUy3 > 0.01d || !bVar4.sB()) {
                                            bVar4.uu(f23, f24);
                                            bVar4.sz(i5);
                                            if (dUy3 < ((double) bVar4.lj()) - 0.01d) {
                                                int iUw = ((int) bVar4.uw()) - 1;
                                                int iUx = ((int) bVar4.ux()) - 1;
                                                int iUw2 = ((int) (bVar4.uw() + bVar4.sy() + 7.0f)) + 1;
                                                int iUx2 = ((int) (((double) bVar4.ux()) + dUy3)) + 1;
                                                int iMax2 = Math.max(i6, iUw);
                                                int iMax3 = Math.max(i7, iUx);
                                                int iMin2 = Math.min(i8, iUw2);
                                                int iMin3 = Math.min(iRound2, iUx2);
                                                if (iMin2 > iMax2 && iMin3 > iMax3) {
                                                    yN(context, iMax2, iMax3, iMin2, iMin3);
                                                    bVar4.cd(context, mouseX, mouseY, partialTicks);
                                                    context.method_44380();
                                                }
                                            } else {
                                                bVar4.cd(context, mouseX, mouseY, partialTicks);
                                            }
                                            f24 += (float) (dUy3 + 2.0d);
                                        }
                                    }
                                }
                                context.method_44380();
                            }
                            f20 = f21 + ((float) d2);
                            i2 = i3;
                        }
                    }
                    if (dUy < ((double) bVar2.lj()) - 0.01d) {
                        yN(context, ((int) bVar2.uw()) - 1, ((int) bVar2.ux()) - 1, ((int) (bVar2.uw() + bVar2.sy() + 7.0f)) + 1, ((int) (((double) bVar2.ux()) + dUy)) + 1);
                        bVar2.cd(context, mouseX, mouseY, partialTicks);
                        context.method_44380();
                    } else {
                        bVar2.cd(context, mouseX, mouseY, partialTicks);
                    }
                    f20 += (float) (dUy + 2.0d);
                    i2++;
                } else {
                    i2++;
                }
            }
        }
    }

    public void KI(a.a.a.b.a.b.b.i page) {
        Enum enumAl = page.al();
        Enum[] enumArr = (Enum[]) enumAl.getDeclaringClass().getEnumConstants();
        String strName = enumAl.name();
        page.an(strName);
        for (a.a.a.b.a.b.a aVar : this.Xk.bF()) {
            if (aVar != page) {
                page.an(strName);
                if (aVar.F()) {
                    boolean z = true;
                    for (Enum r0 : enumArr) {
                        page.an(r0.name());
                        if (!aVar.F()) {
                            z = false;
                            break;
                        }
                    }
                    page.an(strName);
                    if (!z) {
                        if (aVar instanceof a.a.a.b.a.b.b.d) {
                            a.a.a.b.a.b.b.d dVar = (a.a.a.b.a.b.b.d) aVar;
                            if (dVar.A()) {
                                KH(dVar);
                            }
                        }
                        KM(aVar);
                    }
                }
            }
        }
        page.an(strName);
    }

    static {
        int i;
        byte[] bytes = "¨\u0093Kóñ5×»dK\u009bûË3¨j\u0007%\u001b&T³0D/\u0097 ¡¼¦GKçþ\bÃï ÕÄ\u0015-]\u001cX\r¬Ûæa@²êÁ ·eF«2\"÷Þñ#pP¿§.û\u008a".getBytes("ISO_8859_1");
        byte[] bytes2 = "â\u009dôÿºí\u000b\u0098".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -209483662;
                    break;
                case 1:
                    i = 1203549415;
                    break;
                case 2:
                    i = 2002661556;
                    break;
                case 3:
                    i = 1076024404;
                    break;
                case 4:
                    i = 502849328;
                    break;
                case 5:
                    i = 372553822;
                    break;
                case 6:
                    i = -113600411;
                    break;
                case 7:
                    i = -546941615;
                    break;
                case 8:
                    i = -1253679459;
                    break;
                case 9:
                    i = -1289207037;
                    break;
                case 10:
                    i = -1737087283;
                    break;
                case 11:
                    i = -1377683493;
                    break;
                case 12:
                    i = -1390224281;
                    break;
                case 13:
                    i = 816075418;
                    break;
                case 14:
                    i = -397550907;
                    break;
                case 15:
                    i = -658969220;
                    break;
                case 16:
                    i = -1307375175;
                    break;
                case 17:
                    i = 1330741789;
                    break;
                case 18:
                    i = 448839104;
                    break;
                case 19:
                    i = 1712879423;
                    break;
                case 20:
                    i = -1975277190;
                    break;
                case 21:
                    i = -190111180;
                    break;
                case 22:
                    i = -439737219;
                    break;
                case 23:
                    i = 1341859493;
                    break;
                case 24:
                    i = 1112797827;
                    break;
                case 25:
                    i = -1351762137;
                    break;
                case 26:
                    i = 1204010714;
                    break;
                case 27:
                    i = -1768994963;
                    break;
                case 28:
                    i = 130057414;
                    break;
                case 29:
                    i = 204457651;
                    break;
                case 30:
                    i = 540049487;
                    break;
                case 31:
                    i = -796107762;
                    break;
                case 32:
                    i = 1388414553;
                    break;
                case 33:
                    i = 271320936;
                    break;
                case 34:
                    i = -1229083883;
                    break;
                case 35:
                    i = 1358160896;
                    break;
                case 36:
                    i = 2037704680;
                    break;
                case 37:
                    i = -395365060;
                    break;
                case 38:
                    i = -1017679773;
                    break;
                case 39:
                    i = 522638281;
                    break;
                case 40:
                    i = 274189023;
                    break;
                case 41:
                    i = 1695985070;
                    break;
                case 42:
                    i = -1677524528;
                    break;
                case 43:
                    i = 1192772628;
                    break;
                case 44:
                    i = 379625483;
                    break;
                case 45:
                    i = 1952459382;
                    break;
                case 46:
                    i = 537394031;
                    break;
                case 47:
                    i = -1225193103;
                    break;
                case 48:
                    i = -96634454;
                    break;
                case 49:
                    i = -1792073681;
                    break;
                case 50:
                    i = 1477414863;
                    break;
                case 51:
                    i = 759107930;
                    break;
                case 52:
                    i = 89160841;
                    break;
                case 53:
                    i = 1302718859;
                    break;
                case 54:
                    i = -1602237995;
                    break;
                case 55:
                    i = 279370750;
                    break;
                case 56:
                    i = -264326073;
                    break;
                case 57:
                    i = -1782706163;
                    break;
                case 58:
                    i = 1656609551;
                    break;
                case 59:
                    i = 1258057225;
                    break;
                case 60:
                    i = -1375503378;
                    break;
                case 61:
                    i = -391362821;
                    break;
                case 62:
                    i = -1150660092;
                    break;
                case 63:
                    i = -94603791;
                    break;
                case 64:
                    i = 1186809596;
                    break;
                case 65:
                    i = 932308585;
                    break;
                case 66:
                    i = 190223281;
                    break;
                case 67:
                    i = -1972005336;
                    break;
                case 68:
                    i = -863069015;
                    break;
                case 69:
                    i = 1036454208;
                    break;
                case 70:
                    i = -148695766;
                    break;
                case 71:
                    i = 1130173600;
                    break;
                case 72:
                    i = 1664643117;
                    break;
                case 73:
                    i = 136678648;
                    break;
                case 74:
                    i = 711596015;
                    break;
                case 75:
                    i = -989247732;
                    break;
                case 76:
                    i = -1853803742;
                    break;
                case 77:
                    i = -1100047956;
                    break;
                case 78:
                    i = -1219302242;
                    break;
                case 79:
                    i = 548903658;
                    break;
                case 80:
                    i = -422687235;
                    break;
                case 81:
                    i = -1654029893;
                    break;
                case 82:
                    i = -827980000;
                    break;
                case 83:
                    i = 598407633;
                    break;
                case 84:
                    i = -1920215528;
                    break;
                case 85:
                    i = 1525940034;
                    break;
                case 86:
                    i = -12950997;
                    break;
                case 87:
                    i = -66391496;
                    break;
                case 88:
                    i = -161955700;
                    break;
                case 89:
                    i = 2703153;
                    break;
                case 90:
                    i = 572059117;
                    break;
                case 91:
                    i = 679144712;
                    break;
                case 92:
                    i = 246140572;
                    break;
                case 93:
                    i = 1380331025;
                    break;
                case 94:
                    i = -1959058907;
                    break;
                case 95:
                    i = -796639320;
                    break;
                case 96:
                    i = -1039665184;
                    break;
                case 97:
                    i = -1371081710;
                    break;
                case 98:
                    i = 1100344686;
                    break;
                case 99:
                    i = 1583677766;
                    break;
                case 100:
                    i = 220014776;
                    break;
                case 101:
                    i = 1587718108;
                    break;
                case 102:
                    i = -1536002669;
                    break;
                case 103:
                    i = -712974269;
                    break;
                case 104:
                    i = 144472358;
                    break;
                case 105:
                    i = -616068971;
                    break;
                case 106:
                    i = -2077585825;
                    break;
                case 107:
                    i = -1160748358;
                    break;
                case 108:
                    i = -1001044165;
                    break;
                case 109:
                    i = -1823775156;
                    break;
                case 110:
                    i = -646525622;
                    break;
                case 111:
                    i = -109165237;
                    break;
                case 112:
                    i = -190658330;
                    break;
                case 113:
                    i = 719909426;
                    break;
                case 114:
                    i = -1126658981;
                    break;
                case 115:
                    i = 1957298454;
                    break;
                case 116:
                    i = -1702359137;
                    break;
                case 117:
                    i = -392421390;
                    break;
                case 118:
                    i = 1468686306;
                    break;
                case 119:
                    i = -1690203067;
                    break;
                case 120:
                    i = 1548915450;
                    break;
                case 121:
                    i = 515694105;
                    break;
                case 122:
                    i = 1426439140;
                    break;
                case 123:
                    i = 1934877101;
                    break;
                case 124:
                    i = 125411550;
                    break;
                case 125:
                    i = 85511460;
                    break;
                case 126:
                    i = -137046636;
                    break;
                case 127:
                    i = 39909697;
                    break;
                case 128:
                    i = 519270023;
                    break;
                case 129:
                    i = -721311627;
                    break;
                case 130:
                    i = -1168900109;
                    break;
                case 131:
                    i = 2135109173;
                    break;
                case 132:
                    i = -1046571237;
                    break;
                case 133:
                    i = 1263506923;
                    break;
                case 134:
                    i = 880149987;
                    break;
                case 135:
                    i = 1402549581;
                    break;
                case 136:
                    i = 350827283;
                    break;
                case 137:
                    i = -2076992007;
                    break;
                case 138:
                    i = 2127777334;
                    break;
                case 139:
                    i = 223816619;
                    break;
                case 140:
                    i = -1764953978;
                    break;
                case 141:
                    i = -1784157500;
                    break;
                case 142:
                    i = 562283445;
                    break;
                case 143:
                    i = 546857866;
                    break;
                case 144:
                    i = -909520440;
                    break;
                case 145:
                    i = 1410372791;
                    break;
                case 146:
                    i = -1228945776;
                    break;
                case 147:
                    i = -718083248;
                    break;
                case 148:
                    i = -67147615;
                    break;
                case 149:
                    i = 1383667998;
                    break;
                case 150:
                    i = 910473106;
                    break;
                case 151:
                    i = 1042874426;
                    break;
                case 152:
                    i = 35571502;
                    break;
                case 153:
                    i = -771238524;
                    break;
                case 154:
                    i = -1824665384;
                    break;
                case 155:
                    i = 1646516918;
                    break;
                case 156:
                    i = -1913817142;
                    break;
                case 157:
                    i = -469628087;
                    break;
                case 158:
                    i = 725242089;
                    break;
                case 159:
                    i = 1055299191;
                    break;
                case 160:
                    i = -525065465;
                    break;
                case 161:
                    i = 1146113634;
                    break;
                case 162:
                    i = -171551300;
                    break;
                case 163:
                    i = 1969167246;
                    break;
                case 164:
                    i = 1920588394;
                    break;
                case 165:
                    i = 1092381701;
                    break;
                case 166:
                    i = 1909177631;
                    break;
                case 167:
                    i = -874102186;
                    break;
                case 168:
                    i = 1503071743;
                    break;
                case 169:
                    i = -1944118108;
                    break;
                case 170:
                    i = -1137376455;
                    break;
                case 171:
                    i = 1604300400;
                    break;
                case 172:
                    i = -918968048;
                    break;
                case 173:
                    i = -725281036;
                    break;
                case 174:
                    i = -761006185;
                    break;
                case 175:
                    i = 402456883;
                    break;
                case 176:
                    i = -2094665702;
                    break;
                case 177:
                    i = 481844541;
                    break;
                case 178:
                    i = -777346211;
                    break;
                case 179:
                    i = 1869573911;
                    break;
                case 180:
                    i = 529924649;
                    break;
                case 181:
                    i = -2083270322;
                    break;
                case 182:
                    i = -1877679008;
                    break;
                case 183:
                    i = -712124556;
                    break;
                case 184:
                    i = 1070867543;
                    break;
                case 185:
                    i = -900440603;
                    break;
                case 186:
                    i = -1531610744;
                    break;
                case 187:
                    i = 816111298;
                    break;
                case 188:
                    i = 726286546;
                    break;
                case 189:
                    i = -1854120273;
                    break;
                case 190:
                    i = 34701384;
                    break;
                case 191:
                    i = 1779023550;
                    break;
                case 192:
                    i = -1383911113;
                    break;
                case 193:
                    i = -653064745;
                    break;
                case 194:
                    i = 2138160466;
                    break;
                case 195:
                    i = -2132821582;
                    break;
                case 196:
                    i = -465517146;
                    break;
                case 197:
                    i = -730670330;
                    break;
                case 198:
                    i = 26286049;
                    break;
                case 199:
                    i = -1786024769;
                    break;
                case 200:
                    i = -1047290206;
                    break;
                case 201:
                    i = -1049122433;
                    break;
                case 202:
                    i = 1653874005;
                    break;
                case 203:
                    i = 1812883864;
                    break;
                case 204:
                    i = 1964002957;
                    break;
                case 205:
                    i = 1338862828;
                    break;
                case 206:
                    i = -1586653485;
                    break;
                case 207:
                    i = 1748558172;
                    break;
                case 208:
                    i = 2064602608;
                    break;
                case 209:
                    i = -1792600153;
                    break;
                case 210:
                    i = 1888506977;
                    break;
                case 211:
                    i = 1531328923;
                    break;
                case 212:
                    i = 1604052144;
                    break;
                case 213:
                    i = -872595500;
                    break;
                case 214:
                    i = -1559305010;
                    break;
                case 215:
                    i = 710201470;
                    break;
                case 216:
                    i = 512724857;
                    break;
                case 217:
                    i = -874379811;
                    break;
                case 218:
                    i = -1437742715;
                    break;
                case 219:
                    i = 1601725891;
                    break;
                case 220:
                    i = -1583920351;
                    break;
                case 221:
                    i = 2105070837;
                    break;
                case 222:
                    i = -847949302;
                    break;
                case 223:
                    i = -819344276;
                    break;
                case 224:
                    i = 29382806;
                    break;
                case 225:
                    i = -2047491711;
                    break;
                case 226:
                    i = -1155773333;
                    break;
                case 227:
                    i = 1221455739;
                    break;
                case 228:
                    i = -1695412180;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 535929628;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -847964981;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1506195098;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -2036097448;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -23249918;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -707079874;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -894152860;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -160750911;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 774833016;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1909141290;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1096317081;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 150327553;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -32743481;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 830623267;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 602204605;
                    break;
                case 244:
                    i = -623970159;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 132673348;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 155269248;
                    break;
                case 247:
                    i = -240853341;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1437199217;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1742753802;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -2021222409;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1594795181;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 966937218;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -398913588;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1707587955;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -797258023;
                    break;
                default:
                    i = 471072335;
                    break;
            }
            int i3 = i2;
            i2++;
            bytes[i3] = (byte) i;
        } while (i2 != length);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes2)), new IvParameterSpec(new byte[8]));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        int length2 = bArrDoFinal.length;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.reset();
        int i4 = length2 - 32;
        messageDigest.update(bArrDoFinal, 0, i4);
        byte[] bArrDigest = messageDigest.digest();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        do {
            i6 |= bArrDoFinal[i4 + i5] ^ bArrDigest[i5];
            i5++;
        } while (i5 != 32);
        if (i6 == 0) {
            Object[] objArr = new Object[7];
            Xp = objArr;
            int i8 = 0;
            do {
                int i9 = i8;
                int i10 = i8 + 1;
                int i11 = i10 + 1;
                int i12 = (bArrDoFinal[i9] & 255) | ((bArrDoFinal[i10] & 255) << 8);
                byte[] bArr = new byte[i12];
                System.arraycopy(bArrDoFinal, i11, bArr, 0, i12);
                i8 = i11 + i12;
                int i13 = i7;
                i7++;
                objArr[i13] = new String(bArr, "UTF-8").intern();
            } while (i8 != i4);
        }
    }

    @Override // a.a.a.b.c.b.a.d
    public void bd() {
        this.Xk.bd();
    }

    public void KH(a.a.a.b.a.b.b.d parent) {
        boolean zY = parent.y();
        for (a.a.a.b.a.b.a aVar : this.Xk.bF()) {
            if (aVar != parent) {
                parent.z(true);
                boolean zF = aVar.F();
                parent.z(false);
                boolean zF2 = aVar.F();
                parent.z(zY);
                if (zF && !zF2) {
                    if (aVar instanceof a.a.a.b.a.b.b.d) {
                        a.a.a.b.a.b.b.d dVar = (a.a.a.b.a.b.b.d) aVar;
                        if (dVar.A()) {
                            KH(dVar);
                        }
                    }
                    KM(aVar);
                }
            }
        }
    }

    public void sG() {
        this.Xl = false;
        this.mG.b();
    }

    public int KD() {
        KC();
        return super.lj();
    }

    @Override // a.a.a.b.c.b.a.d
    public boolean cg() {
        return this.Xk.bb();
    }

    public boolean sD() {
        return this.yY;
    }

    public k(a.a.a.b.a.b module) {
        super(module.gR());
        this.yH = new ArrayList();
        this.mG = new o();
        this.Xn = new o();
        this.qu = new o();
        this.Xo = new HashMap();
        this.yY = false;
        this.Xk = module;
        KB();
    }

    public int KF() {
        return (int) Math.round(KE());
    }

    public void KO() {
        for (a.a.a.b.a.b.a aVar : this.Xk.bF()) {
            if (aVar instanceof a.a.a.b.a.b.b.d) {
                a.a.a.b.a.b.b.d dVar = (a.a.a.b.a.b.b.d) aVar;
                if (dVar.A() && dVar.y()) {
                    dVar.z(false);
                }
            }
        }
        for (a.a.a.b.c.b.b bVar : this.yH) {
            if (bVar instanceof b) {
                ((b) bVar).lk(false);
            }
        }
        this.Xl = false;
    }

    @Override // a.a.a.b.c.b.a.d, a.a.a.b.c.b.b
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && sJ(mouseX, mouseY) && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) {
            KG();
            uv();
            return;
        }
        super.cf(mouseX, mouseY, mouseButton);
        if (this.yH.isEmpty()) {
            return;
        }
        if (mouseButton == 1 && sJ(mouseX, mouseY)) {
            if (C0170k.lH().mc() || C0170k.lH().mi()) {
                a.a.a.b.c.d dVarA = a.a.a.b.c.d.a();
                dVarA.h(this.Xk);
                dVarA.k(mouseX + 10.0f, mouseY + 2.0f);
                uv();
                return;
            }
            this.Xl = !this.Xl;
            if (this.Xl) {
                for (a.a.a.b.c.b.b bVar : this.yH) {
                    if (bVar instanceof e) {
                        ((e) bVar).Cg();
                    }
                }
            }
            uv();
        }
        if (this.Xl) {
            for (a.a.a.b.c.b.b bVar2 : this.yH) {
                if (!bVar2.sB()) {
                    bVar2.cf(mouseX, mouseY, mouseButton);
                }
            }
        }
    }

    private void KM(a.a.a.b.a.b.a setting) {
        if (setting instanceof a.a.a.b.a.b.b.d) {
            a.a.a.b.a.b.b.d dVar = (a.a.a.b.a.b.b.d) setting;
            dVar.v(dVar.E());
            if (dVar.A()) {
                dVar.z(false);
                return;
            }
            return;
        }
        if (setting instanceof a.a.a.b.a.b.b.f) {
            a.a.a.b.a.b.b.f fVar = (a.a.a.b.a.b.b.f) setting;
            fVar.R(fVar.N());
            return;
        }
        if (setting instanceof a.a.a.b.a.b.b.h) {
            a.a.a.b.a.b.b.h hVar = (a.a.a.b.a.b.b.h) setting;
            hVar.ad(hVar.ae());
            return;
        }
        if (setting instanceof a.a.a.b.a.b.b.b) {
            a.a.a.b.a.b.b.b bVar = (a.a.a.b.a.b.b.b) setting;
            bVar.c(bVar.t());
            bVar.s(false);
            bVar.q(false);
            bVar.l = false;
            return;
        }
        if (setting instanceof a.a.a.b.a.b.b.i) {
            a.a.a.b.a.b.b.i iVar = (a.a.a.b.a.b.b.i) setting;
            iVar.an(iVar.ar().name());
        } else if (setting instanceof a.a.a.b.a.b.b.a) {
            a.a.a.b.a.b.b.a aVar = (a.a.a.b.a.b.b.a) setting;
            aVar.b(aVar.i());
            aVar.d = aVar.k();
            if (aVar.e) {
                aVar.f = aVar.j();
            }
        }
    }

    @Override // a.a.a.b.c.b.b
    public void ok(int key) {
        super.ok(key);
        if (this.yH.isEmpty() || !this.Xl) {
            return;
        }
        for (a.a.a.b.c.b.b bVar : this.yH) {
            if (!bVar.sB()) {
                bVar.ok(key);
            }
        }
    }

    @Override // a.a.a.b.c.b.b
    public void oj(char typedChar, int keyCode) {
        super.oj(typedChar, keyCode);
        if (this.yH.isEmpty() || !this.Xl) {
            return;
        }
        for (a.a.a.b.c.b.b bVar : this.yH) {
            if (!bVar.sB()) {
                bVar.oj(typedChar, keyCode);
            }
        }
    }

    public double KE() {
        KC();
        if (this.yY) {
            return 0.0d;
        }
        double d = 3.0d;
        List listBF = this.Xk.bF();
        int i = 0;
        while (i < this.yH.size() && i < listBF.size()) {
            a.a.a.b.a.b.a aVar = (a.a.a.b.a.b.a) listBF.get(i);
            a.a.a.b.c.b.b bVar = (a.a.a.b.c.b.b) this.yH.get(i);
            bVar.sA(this.yW);
            double dUy = bVar.uy();
            if (dUy > 0.01d || !bVar.sB()) {
                d += dUy + 2.0d;
                if (aVar instanceof a.a.a.b.a.b.b.d) {
                    a.a.a.b.a.b.b.d dVar = (a.a.a.b.a.b.b.d) aVar;
                    if (dVar.A()) {
                        double dKJ = KJ(dVar);
                        int i2 = i + 1;
                        while (i2 < listBF.size() && !KK(dVar, (a.a.a.b.a.b.a) listBF.get(i2))) {
                            i2++;
                        }
                        double d2 = 0.0d;
                        for (int i3 = i + 1; i3 < i2 && i3 < this.yH.size(); i3++) {
                            if (!KL(dVar, (a.a.a.b.a.b.a) listBF.get(i3))) {
                                a.a.a.b.c.b.b bVar2 = (a.a.a.b.c.b.b) this.yH.get(i3);
                                bVar2.sA(this.yW);
                                double dUy2 = bVar2.uy();
                                if (dUy2 > 0.01d || !bVar2.sB()) {
                                    d2 += dUy2 + 2.0d;
                                }
                            }
                        }
                        d += d2 * dKJ;
                        i = i2;
                    }
                }
                i++;
            } else {
                i++;
            }
        }
        return d;
    }

    @Override // a.a.a.b.c.b.b
    public void ce() {
        KC();
        Iterator it = this.yH.iterator();
        while (it.hasNext()) {
            ((a.a.a.b.c.b.b) it.next()).ce();
        }
    }

    public void sE(boolean filtered) {
        this.yY = filtered;
    }

    private void KG() {
        Iterator it = this.Xk.bF().iterator();
        while (it.hasNext()) {
            KM((a.a.a.b.a.b.a) it.next());
        }
    }

    private static Object KP(char c) {
        return ((Object[]) Xp)[c];
    }
}
