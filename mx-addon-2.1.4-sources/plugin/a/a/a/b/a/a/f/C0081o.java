package a.a.a.b.a.a.f;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_9801;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/o.class */
public class C0081o extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f uz;
    private final a.a.a.b.a.b.b.d uv;
    public static C0081o ut;
    private final a.a.a.b.a.b.b.f lY;
    private float uE;
    private final a.a.a.b.a.b.b.a ux;
    private final a.a.a.b.a.b.b.f uB;
    private final List uC;
    private final a.a.a.b.a.b.b.d uw;
    private final a.a.a.b.a.b.b.f uA;
    private final a.a.a.b.a.b.b.f qP;
    private final a.a.a.b.a.b.b.d uu;
    private final a.a.a.b.a.b.b.f uy;
    private boolean uD;
    public static boolean $skidonion$1453568502;

    @Override // a.a.a.b.a.b
    public void am() {
        if (bG()) {
            return;
        }
        boolean zMethod_24828 = Bh.field_1724.method_24828();
        if (!zMethod_24828) {
            this.uE = Math.max(this.uE, Bh.field_1724.field_6017);
        }
        if (this.uD && !zMethod_24828 && this.uu.u() && Bh.field_1724.method_18798().field_1351 > 0.05d) {
            pD(Bh.field_1724.method_19538(), F.kU, 1.0f);
        }
        if (!this.uD && zMethod_24828 && this.uE > 0.1f) {
            boolean z = ((double) this.uE) >= this.uz.O();
            if ((z && this.uw.u()) || (!z && this.uv.u())) {
                pD(Bh.field_1724.method_19538(), z ? F.kW : F.kV, class_3532.method_15363(0.9f + ((this.uE / ((float) Math.max(this.uz.O(), 0.5d))) * 0.15f), 0.9f, 1.2f));
            }
        }
        if (zMethod_24828) {
            this.uE = 0.0f;
        }
        this.uD = zMethod_24828;
    }

    private void pG(class_287 builder, Matrix4f matrix, double x, double y, double z, float inner, float outer, Color color, float alphaInner, float alphaOuter, int segments) {
        int i = (int) (alphaInner * 255.0f);
        int i2 = (int) (alphaOuter * 255.0f);
        for (int i3 = 0; i3 < segments; i3++) {
            float f = (i3 / segments) * 6.2831855f;
            float f2 = ((i3 + 1) / segments) * 6.2831855f;
            float fMethod_15362 = class_3532.method_15362(f);
            float fMethod_15374 = class_3532.method_15374(f);
            float fMethod_15363 = class_3532.method_15362(f2);
            float fMethod_15375 = class_3532.method_15374(f2);
            builder.method_22918(matrix, ((float) x) + (fMethod_15362 * inner), (float) y, ((float) z) + (fMethod_15374 * inner)).method_1336(color.getRed(), color.getGreen(), color.getBlue(), i);
            builder.method_22918(matrix, ((float) x) + (fMethod_15363 * inner), (float) y, ((float) z) + (fMethod_15375 * inner)).method_1336(color.getRed(), color.getGreen(), color.getBlue(), i);
            builder.method_22918(matrix, ((float) x) + (fMethod_15363 * outer), (float) y, ((float) z) + (fMethod_15375 * outer)).method_1336(color.getRed(), color.getGreen(), color.getBlue(), i2);
            builder.method_22918(matrix, ((float) x) + (fMethod_15362 * outer), (float) y, ((float) z) + (fMethod_15374 * outer)).method_1336(color.getRed(), color.getGreen(), color.getBlue(), i2);
        }
    }

    private static float pI(float edge0, float edge1, float x) {
        float fMethod_15363 = class_3532.method_15363((x - edge0) / (edge1 - edge0), 0.0f, 1.0f);
        return fMethod_15363 * fMethod_15363 * (3.0f - (2.0f * fMethod_15363));
    }

    private void pD(class_243 position, F type, float impact) {
        this.uC.add(new C0067a(new class_243(position.field_1352, position.field_1351 + this.uy.O(), position.field_1350), type, impact));
    }

    private void pE(class_4587 matrixStack, class_243 center, float radius, float progress) {
        float fP = this.uB.P() * pH(progress);
        if (fP <= 0.004f) {
            return;
        }
        class_243 class_243VarMethod_19326 = Bh.field_1773.method_19418().method_19326();
        double d = center.field_1352 - class_243VarMethod_19326.field_1352;
        double d2 = center.field_1351 - class_243VarMethod_19326.field_1351;
        double d3 = center.field_1350 - class_243VarMethod_19326.field_1350;
        float fPow = radius * (0.1f + (0.85f * (1.0f - ((float) Math.pow(1.0f - progress, 3.0d)))));
        float fO = ((float) this.uA.O()) * radius;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_757::method_34540);
        Color colorA = this.ux.a();
        Matrix4f matrix4fMethod_23761 = matrixStack.method_23760().method_23761();
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        float f = fO * 3.0f;
        for (int i = 0; i < 12; i++) {
            float f2 = (-f) + (((2.0f * f) * i) / 12);
            float f3 = (-f) + (((2.0f * f) * (i + 1)) / 12);
            float f4 = fPow + f2;
            float f5 = fPow + f3;
            if (f5 > 0.0f) {
                float fMax = Math.max(f4, 0.0f);
                float fPF = pF(f2, fO);
                float fPF2 = pF(f3, fO);
                if (fPF2 > 0.004f || fPF > 0.004f) {
                    pG(class_287VarMethod_60827, matrix4fMethod_23761, d, d2, d3, fMax, f5, colorA, fP * fPF, fP * fPF2, 128);
                }
            }
        }
        class_9801 class_9801VarMethod_60800 = class_287VarMethod_60827.method_60800();
        if (class_9801VarMethod_60800 != null) {
            class_286.method_43433(class_9801VarMethod_60800);
        }
        RenderSystem.enableCull();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }

    static {
        ___.___(166, C0081o.class);
        ____.___166_50(C0081o.class);
    }

    private static float pH(float progress) {
        return pI(0.0f, 0.06f, progress) * (1.0f - pI(0.55f, 1.0f, progress));
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (bG()) {
            return;
        }
        long jO = (long) this.qP.O();
        Iterator it = this.uC.iterator();
        while (it.hasNext()) {
            C0067a c0067a = (C0067a) it.next();
            long jB = c0067a.d.b();
            if (jB >= jO) {
                it.remove();
            } else {
                pE(matrixStack, c0067a.f91a, ((float) this.lY.O()) * c0067a.c, class_3532.method_15363(jB / jO, 0.0f, 1.0f));
            }
        }
    }

    private static float pF(float x, float sigma) {
        float f = x / sigma;
        return (float) Math.exp((-0.5d) * ((double) f) * ((double) f));
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.uD = Bh.field_1724 != null && Bh.field_1724.method_24828();
        this.uE = 0.0f;
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.uC.clear();
        this.uE = 0.0f;
    }

    public C0081o() {
        super((String) pJ((char) (-300613632)), (String) pJ((char) 2146631681), a.a.a.b.a.h.eH);
        this.uu = bA(new a.a.a.b.a.b.b.d((String) pJ((char) 1781792770), true).l((String) pJ((char) 804782083)));
        this.uv = bA(new a.a.a.b.a.b.b.d((String) pJ((char) 1552941060), true).l((String) pJ((char) (-212467707))));
        this.uw = bA(new a.a.a.b.a.b.b.d((String) pJ((char) 463667206), true).l((String) pJ((char) 259522567)));
        this.ux = by(new a.a.a.b.a.b.b.a((String) pJ((char) (-960561144)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).l((String) pJ((char) 1297416201)));
        this.lY = bz(new a.a.a.b.a.b.b.f((String) pJ((char) 1740701706), 1.6d, 0.4d, 8.0d, 0.05d).l((String) pJ((char) (-1394343925))));
        this.qP = bz(new a.a.a.b.a.b.b.f((String) pJ((char) (-456327156)), 800.0d, 200.0d, 4000.0d, 50.0d).X((String) pJ((char) (-1638858739))).l((String) pJ((char) (-336592882))));
        this.uy = bz(new a.a.a.b.a.b.b.f((String) pJ((char) (-341835761)), 0.02d, 0.002d, 0.12d, 0.002d).l((String) pJ((char) (-577568752))));
        this.uz = bz(new a.a.a.b.a.b.b.f((String) pJ((char) (-1504444399)), 3.0d, 0.5d, 12.0d, 0.1d).l((String) pJ((char) (-2077884398))));
        this.uA = bz(new a.a.a.b.a.b.b.f((String) pJ((char) 1075118099), 0.035d, 0.015d, 0.3d, 0.005d).X((String) pJ((char) 1195900948)).l((String) pJ((char) 363790357)));
        this.uB = bz(new a.a.a.b.a.b.b.f((String) pJ((char) (-1899167722)), 1.0d, 0.05d, 1.0d, 0.01d).l((String) pJ((char) (-1046740969))));
        this.uC = new ArrayList();
        this.uD = true;
        aU((String) pJ((char) 738000920));
        ut = this;
    }

    private static native Object pJ(char c);
}
