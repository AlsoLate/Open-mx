package a.a.a.b.a.a.e;

import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.i.C0173n;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.io.IOException;
import java.util.Objects;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_742;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Math;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/m.class */
public class m extends a.a.a.b.a.b {
    private static final Color GY = null;
    private final a.a.a.b.a.b.b.f GP;
    private final a.a.a.b.a.b.b.f GJ;
    private final q GW;
    private final a.a.a.b.a.b.b.a I;
    private static final Color Hg = null;
    private static final u GU = null;
    private static final Color GZ = null;
    private final a.a.a.b.a.b.b.d GS;
    private final a.a.a.b.a.b.b.f GQ;
    private float Hh;
    private final a.a.a.b.a.b.b.d GR;
    private static final Color Hb = null;
    private float GO;
    private float Hi;
    private final C0031b O;
    private static final Color aT = null;
    private final a.a.a.b.a.b.b.f GN;
    private float Hj;
    private static final Color Hc = null;
    private final a.a.a.b.a.b.b.f GH;
    private boolean GX;
    private static final u GV = null;
    private final a.a.a.b.a.b.b.f GL;
    private final a.a.a.b.a.b.b.a GG;
    private static final Color Hf = null;
    public final a.a.a.b.a.b.b.d yv;
    private static final Color Hd = null;
    private final a.a.a.b.a.b.b.d tg;
    private final a.a.a.b.a.b.b.f GM;
    public static m GF;
    public final a.a.a.b.a.b.b.i lt;
    private final a.a.a.b.a.b.b.d GT;
    private final a.a.a.b.a.b.b.d GK;
    private static final Color aR = null;
    private final a.a.a.b.a.b.b.f GI;
    private static final Color aX = null;
    private static final Color Ha = null;
    private static final Color He = null;
    public static boolean $skidonion$1605104883;

    private static Color yl(Color color, float amount) {
        if (amount <= 0.0f) {
            return color;
        }
        if (amount > 1.0f) {
            amount = 1.0f;
        }
        return new Color(Math.round(color.getRed() + ((avcodec.AV_CODEC_ID_SGA_VIDEO - color.getRed()) * amount)), Math.round(color.getGreen() + ((avcodec.AV_CODEC_ID_SGA_VIDEO - color.getGreen()) * amount)), Math.round(color.getBlue() + ((avcodec.AV_CODEC_ID_SGA_VIDEO - color.getBlue()) * amount)), color.getAlpha());
    }

    public int ys() {
        if (this.lt.aq(l.gH)) {
            return Math.round(this.GQ.P());
        }
        return 50;
    }

    private static Color fu(Color color, float factor) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, Math.round(color.getAlpha() * Math.min(1.0f, Math.max(0.0f, factor))))));
    }

    private float at(float current, float target, float durationMs, float tickDelta) {
        if (current < 0.0f) {
            return target;
        }
        float f = target - current;
        if (Math.abs(f) < 0.01f) {
            return target;
        }
        return current + (f * ((float) a.a.a.a.b.a.t.gQ.f(Math.min(1.0f, (Math.max(tickDelta, 0.0f) * 50.0f) / durationMs))));
    }

    public m() {
        super((String) yu((char) (-734461952)), a.a.a.b.a.h.eN);
        this.lt = bB(new a.a.a.b.a.b.b.i((String) yu((char) (-482869247)), l.gH));
        this.tg = bA(new a.a.a.b.a.b.b.d((String) yu((char) (-1914699774)), true));
        this.GG = by(new a.a.a.b.a.b.b.a((String) yu((char) 1154154499), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 200), () -> {
            return this.lt.aq(l.gG);
        }));
        this.I = by(new a.a.a.b.a.b.b.a((String) yu((char) (-482410492)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.lt.aq(l.gG);
        }));
        this.yv = bA(new a.a.a.b.a.b.b.d((String) yu((char) (-965279739)), false)).B();
        String str = (String) yu((char) 680460294);
        a.a.a.b.a.b.b.d dVar = this.yv;
        Objects.requireNonNull(dVar);
        this.GH = bz(new a.a.a.b.a.b.b.f(str, 8, 1, 100, dVar::y));
        String str2 = (String) yu((char) 908328967);
        a.a.a.b.a.b.b.d dVar2 = this.yv;
        Objects.requireNonNull(dVar2);
        this.GI = bz(new a.a.a.b.a.b.b.f(str2, 0.0d, -300.0d, 300.0d, 1.0d, dVar2::y).l((String) yu((char) 1338834952)));
        String str3 = (String) yu((char) 625410057);
        a.a.a.b.a.b.b.d dVar3 = this.yv;
        Objects.requireNonNull(dVar3);
        this.GJ = bz(new a.a.a.b.a.b.b.f(str3, 0.0d, -300.0d, 300.0d, 1.0d, dVar3::y).l((String) yu((char) 74055690)));
        String str4 = (String) yu((char) (-385417205));
        a.a.a.b.a.b.b.d dVar4 = this.yv;
        Objects.requireNonNull(dVar4);
        this.GK = bA(new a.a.a.b.a.b.b.d(str4, false, dVar4::y).B().l((String) yu((char) 1863909388)));
        this.GL = bz(new a.a.a.b.a.b.b.f((String) yu((char) (-208142323)), 1.0d, 0.30000001192092896d, 2.0d, 0.05000000074505806d, () -> {
            return this.yv.y() && this.GK.u();
        }).l((String) yu((char) 910360590)));
        this.GM = bz(new a.a.a.b.a.b.b.f((String) yu((char) (-1491533809)), 0.6499999761581421d, 0.30000001192092896d, 2.0d, 0.05000000074505806d, () -> {
            return this.yv.y() && this.GK.u();
        }).l((String) yu((char) 1228013584)));
        this.GN = bz(new a.a.a.b.a.b.b.f((String) yu((char) (-249757679)), 0.25d, 0.019999999552965164d, 1.0d, 0.009999999776482582d, () -> {
            return this.yv.y() && this.GK.u();
        }).l((String) yu((char) 2083258386)));
        this.GO = 1.0f;
        this.GP = bz(new a.a.a.b.a.b.b.f((String) yu((char) (-955514861)), 210, 120, 460, () -> {
            return this.lt.aq(l.gH);
        }).l((String) yu((char) 1668349972)));
        this.GQ = bz(new a.a.a.b.a.b.b.f((String) yu((char) 298123285), 62, 40, 200, () -> {
            return this.lt.aq(l.gH);
        }).l((String) yu((char) 1361182742)));
        this.GR = bA(new a.a.a.b.a.b.b.d((String) yu((char) 2110259223), true, () -> {
            return this.lt.aq(l.gH);
        }).l((String) yu((char) 31784984)));
        this.GS = bA(new a.a.a.b.a.b.b.d((String) yu((char) (-1504903143)), true, () -> {
            return this.lt.aq(l.gH);
        }).l((String) yu((char) 238419994)));
        this.GT = bA(new a.a.a.b.a.b.b.d((String) yu((char) 654639131), true, () -> {
            return this.lt.aq(l.gH);
        }).l((String) yu((char) 1669922844)));
        this.GW = new q();
        this.O = new C0031b();
        this.GX = false;
        this.Hh = 20.0f;
        this.Hi = -1.0f;
        this.Hj = -1.0f;
        aU((String) yu((char) (-1413283811)));
        this.lt.l((String) yu((char) (-670236642)));
        GF = this;
    }

    private void yn(class_332 drawContext, float x, float y, float width, float height, float radius, Color color) {
        if (width <= 0.5f) {
            return;
        }
        if (width >= height) {
            a.a.a.a.b.b.c.fw(drawContext.method_51448(), x, y, width, height, radius, color);
        } else {
            a.a.a.a.b.b.c.dO(drawContext.method_51448(), x + (width / 2.0f), y + (height / 2.0f), width / 2.0f, color, 24);
        }
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (bG()) {
            return;
        }
        class_1657 class_1657VarA = a.a.a.b.c.g.a((Bh.field_1755 instanceof class_408) || (Bh.field_1755 instanceof a.a.a.b.c.i));
        this.GX = class_1657VarA != null;
        if (class_1657VarA == null || Bh.field_1724 == null || class_1657VarA.method_29504() || Bh.field_1724.method_29504()) {
            return;
        }
        drawContext.method_51448().method_22903();
        float fP = -1.0f;
        float fP2 = -1.0f;
        float f = Float.NaN;
        if (this.yv.u() && class_1657VarA.method_5739(Bh.field_1724) <= this.GH.O()) {
            class_243 class_243Var = new class_243(class_1657VarA.field_6014 + ((class_1657VarA.method_23317() - class_1657VarA.field_6014) * ((double) a.a.a.a.b.b.o.Dz())), class_1657VarA.field_6036 + ((class_1657VarA.method_23318() - class_1657VarA.field_6036) * ((double) a.a.a.a.b.b.o.Dz())) + class_1657VarA.method_5829().method_17940() + 0.3d, class_1657VarA.field_5969 + ((class_1657VarA.method_23321() - class_1657VarA.field_5969) * ((double) a.a.a.a.b.b.o.Dz())));
            class_243 class_243VarZP = a.a.a.a.b.b.n.zP(new class_243(class_243Var.field_1352, class_243Var.field_1351, class_243Var.field_1350));
            if (class_243VarZP.field_1350 > 0.0d && class_243VarZP.field_1350 < 1.0d) {
                f = (float) class_243VarZP.field_1352;
                fP2 = (float) class_243VarZP.field_1351;
            }
        }
        if (!this.yv.u()) {
            fP = Addon.A.OX.h();
            fP2 = Addon.A.OX.i();
        } else if (!Float.isNaN(f)) {
            fP = f;
        }
        if (fP == -1.0f || fP2 == -1.0f) {
            return;
        }
        if (this.yv.u()) {
            fP += this.GI.P();
            fP2 += this.GJ.P();
        }
        yj(class_1657VarA, tickDelta);
        GV.c(class_1657VarA.field_6235 / 8.0f);
        GU.c(class_1657VarA.method_6032() + class_1657VarA.method_6067());
        double d = GU.d();
        String strValueOf = (String) yu((char) (-1088749537));
        if (Addon.o.sG.containsKey(class_1657VarA.method_5477().getString())) {
            strValueOf = String.valueOf(Addon.o.sG.get(class_1657VarA.method_5477().getString()));
        }
        this.Hh = at(this.Hh, Math.max(0.0f, class_1657VarA.method_6032()), 200.0f, tickDelta);
        if (this.lt.aq(l.gH)) {
            ym(drawContext, class_1657VarA, fP, fP2, tickDelta, strValueOf, this.yv.u());
        } else {
            yk(drawContext, class_1657VarA, fP, fP2, d, strValueOf, this.yv.u());
        }
        drawContext.method_51448().method_22909();
    }

    private void yj(class_1657 target, float tickDelta) {
        float f = 1.0f;
        if (this.yv.u() && this.GK.u()) {
            float fP = this.GH.P();
            float fP2 = this.GL.P();
            float fP3 = this.GM.P();
            if (fP > 0.01f) {
                float fMethod_5739 = target.method_5739(Bh.field_1724) / fP;
                if (fMethod_5739 < 0.0f) {
                    fMethod_5739 = 0.0f;
                }
                if (fMethod_5739 > 1.0f) {
                    fMethod_5739 = 1.0f;
                }
                f = fP2 + ((fP3 - fP2) * fMethod_5739);
            }
        }
        this.GO = at(this.GO, f, 1000.0f / (Math.min(1.0f, Math.max(0.01f, this.GN.P())) * 60.0f), tickDelta);
    }

    public void yt(int width, int height) {
        if (this.lt.aq(l.gH)) {
            this.GP.R(class_3532.method_15340(width, (int) this.GP.S(), (int) this.GP.T()));
            this.GQ.R(class_3532.method_15340(height, (int) this.GQ.S(), (int) this.GQ.T()));
        }
    }

    public int yr() {
        if (this.lt.aq(l.gH)) {
            return Math.round(this.GP.P());
        }
        return 150;
    }

    private String yp(class_1657 target) {
        long jIy = Addon.g.iy(target);
        return jIy <= 0 ? (String) yu((char) (-1409613792)) : (jIy / 20) + "s";
    }

    private void yq(class_332 drawContext, class_1657 target, String pops, float textX, float y, float lineH, float maxWidth) {
        String str = String.format((String) yu((char) 1011548193), Float.valueOf(Bh.field_1724.method_5739(target)));
        a.a.a.a.b.c.e.f53a.c(drawContext.method_51448(), str, textX, y, Hf.getRGB());
        float fK = textX + a.a.a.a.b.c.e.f53a.k(str);
        if (!this.GS.u() || pops.isEmpty()) {
            return;
        }
        String str2 = "  ·  " + pops + " pops";
        if (fK + a.a.a.a.b.c.e.f53a.k(str2) <= textX + maxWidth) {
            a.a.a.a.b.c.e.f53a.c(drawContext.method_51448(), str2, fK, y, Hg.getRGB());
        }
    }

    private void ym(class_332 drawContext, class_1657 target, float posX, float posY, float tickDelta, String pops, boolean centerOnBody) {
        boolean zEP = a.a.a.a.b.b.c.eP();
        float fD = (float) GV.d();
        if (fD < 0.0f) {
            fD = 0.0f;
        }
        if (fD > 1.0f) {
            fD = 1.0f;
        }
        Color colorYl = yl(Hb, fD * 0.18f);
        float fP = this.GP.P();
        float fP2 = this.GQ.P();
        if (this.Hi < 0.0f) {
            this.Hi = fP;
            this.Hj = fP2;
        } else {
            this.Hi = at(this.Hi, fP, 160.0f, tickDelta);
            this.Hj = at(this.Hj, fP2, 160.0f, tickDelta);
        }
        float f = this.Hi * this.GO;
        float f2 = this.Hj * this.GO;
        if (centerOnBody) {
            posX -= f / 2.0f;
        }
        float f3 = 16.0f * (f2 / 62.0f);
        if (f3 > 20.0f) {
            f3 = 20.0f;
        }
        if (f3 < 10.0f) {
            f3 = 10.0f;
        }
        float f4 = 12.0f * (f2 / 62.0f);
        if (f4 < 8.0f) {
            f4 = 8.0f;
        }
        if (f4 > 16.0f) {
            f4 = 16.0f;
        }
        float f5 = posX + f4;
        float f6 = f - (f4 * 2.0f);
        float f7 = ((posY + f2) - f4) - 6.0f;
        float fMin = Math.min((f7 - 4.0f) - (posY + f4), f2 - (f4 * 2.0f));
        if (fMin < 12.0f) {
            fMin = 12.0f;
        }
        if (fMin > 64.0f) {
            fMin = 64.0f;
        }
        if (zEP) {
            a.a.a.a.b.b.c.eu(drawContext.method_51448(), posX, posY, f, f2, f3, 0.28f);
        } else {
            if (this.GR.u()) {
                a.a.a.a.b.b.c.ed(drawContext.method_51448(), posX, posY, f, f2, f3, 11.0f, GY, 0.0f, 3.0f);
            }
            a.a.a.a.b.b.c.fw(drawContext.method_51448(), posX, posY, f, f2, f3, aR);
            a.a.a.a.b.b.c.dV(drawContext.method_51448(), posX, posY, f, f2, f3, fu(aT, 0.55f), 10, 1.0f);
        }
        float f8 = posX + f4;
        yo(drawContext, target, f8, posY + f4, fMin, fD);
        String string = target.method_5477().getString();
        float f9 = f8 + fMin + 10.0f;
        float f10 = (posX + f) - f4;
        float fMax = Math.max(target.method_6063(), 1.0f);
        float fMethod_6067 = target.method_6067();
        String str = Math.round(this.Hh + fMethod_6067) + " HP";
        float fK = a.a.a.a.b.c.e.f53a.k(str);
        String strYp = yp(target);
        float fK2 = strYp.isEmpty() ? 0.0f : a.a.a.a.b.c.e.f53a.k(strYp);
        float fL = a.a.a.a.b.c.e.f53a.l();
        float f11 = ((posY + f4) + ((((f7 - 6.0f) - (posY + f4)) - ((fL * 2.0f) + 1.0f)) / 2.0f)) - 1.0f;
        boolean z = Math.abs(this.GO - 1.0f) > 0.001f;
        if (z) {
            drawContext.method_51448().method_22903();
            drawContext.method_51448().method_46416(f9, f11, 0.0f);
            drawContext.method_51448().method_22905(this.GO, this.GO, 1.0f);
            drawContext.method_51448().method_46416(-f9, -f11, 0.0f);
        }
        Color color = zEP ? a.a.a.a.b.b.i.h : GZ;
        Color color2 = zEP ? a.a.a.a.b.b.i.i : Ha;
        Color color3 = zEP ? a.a.a.a.b.b.i.k : Hd;
        float fMax2 = Math.max(10.0f, ((f10 - fK) - 8.0f) - f9);
        a.a.a.a.b.c.e.f53a.c(drawContext.method_51448(), a.a.a.a.b.c.e.f53a.q(string, fMax2 + 1.0f), f9, f11, color.getRGB());
        if (fK2 > 0.0f) {
            float f12 = (f10 - fK) - 8.0f;
            if ((f12 - (f9 + Math.min(a.a.a.a.b.c.e.f53a.k(string), fMax2 * 0.6f))) - 6.0f >= fK2) {
                a.a.a.a.b.c.e.f53a.c(drawContext.method_51448(), strYp, f12 - fK2, f11, color3.getRGB());
            }
        }
        a.a.a.a.b.c.e.f53a.c(drawContext.method_51448(), str, f10 - fK, f11, He.getRGB());
        yq(drawContext, target, pops, f9, f11 + fL + 1.0f, fL, Math.max(10.0f, f10 - f9));
        if (z) {
            drawContext.method_51448().method_22909();
        }
        a.a.a.a.b.b.c.fw(drawContext.method_51448(), f5, f7, f6, 6.0f, 3.0f, zEP ? a.a.a.a.b.b.i.a(a.a.a.a.b.b.i.i, 0.18f) : aX);
        float fMax3 = f6 * Math.max(0.0f, Math.min(1.0f, this.Hh / fMax));
        yn(drawContext, f5, f7, fMax3, 6.0f, 3.0f, colorYl);
        if (!this.GT.u() || fMethod_6067 <= 0.0f) {
            return;
        }
        float fMin2 = (float) Math.min(1.0d, fMethod_6067 / fMax);
        float f13 = f5 + fMax3;
        float fMin3 = Math.min(f6 - fMax3, f6 * fMin2);
        if (fMin3 > 0.5f) {
            yn(drawContext, f13, f7, fMin3, 6.0f, 3.0f, Hc);
        }
    }

    private int oO(String s) {
        return this.tg.u() ? (int) a.a.a.a.b.c.e.f53a.k(s) : Bh.field_1772.method_1727(s);
    }

    private int lj() {
        if (this.tg.u()) {
            return (int) a.a.a.a.b.c.e.f53a.l();
        }
        Objects.requireNonNull(Bh.field_1772);
        return 9;
    }

    public class_1657 wa() throws IOException {
        float fMethod_5739 = 1000000.0f;
        class_1657 class_1657Var = null;
        for (class_1657 class_1657Var2 : Bh.field_1687.method_18456()) {
            if (class_1657Var2.method_5739(Bh.field_1724) < fMethod_5739 && !class_1657Var2.method_29504() && class_1657Var2 != Bh.field_1724 && !Addon.p.au(class_1657Var2)) {
                fMethod_5739 = class_1657Var2.method_5739(Bh.field_1724);
                class_1657Var = class_1657Var2;
            }
        }
        return class_1657Var;
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_PHM, m.class);
        ____.___260_230(m.class);
    }

    private void yk(class_332 drawContext, class_1657 target, float posX, float posY, double health, String pops, boolean centerOnBody) {
        String str = "Name: " + target.method_5477().getString();
        String str2 = "HP: " + Math.round(health);
        String str3 = "Pops: " + pops;
        float fMax = ((float) Math.max(Math.max(Math.max(oO(str), oO(target.method_5477().getString())), ((health * 100.0d) / 36.0d) + ((double) oO(str2))), Math.max(oO(str3), oO(pops)))) + 20.0f + 50.0f;
        if (centerOnBody) {
            posX -= fMax / 2.0f;
        }
        boolean z = Math.abs(this.GO - 1.0f) > 0.001f;
        if (z) {
            drawContext.method_51448().method_22903();
            drawContext.method_51448().method_46416(posX, posY, 0.0f);
            drawContext.method_51448().method_22905(this.GO, this.GO, 1.0f);
            drawContext.method_51448().method_46416(-posX, -posY, 0.0f);
        }
        a.a.a.a.b.b.c.eR(drawContext.method_51448(), posX, posY, fMax, 55.0f);
        RenderSystem.setShaderColor(1.0f, (float) (1.0d - GV.d()), (float) (1.0d - GV.d()), 1.0f);
        drawContext.method_25293(((class_742) target).method_52814().comp_1626(), ((int) (((double) posX) + GV.d())) + 5, ((int) (((double) posY) + GV.d())) + 5, (int) (44.0d - (GV.d() * 2.0d)), (int) (44.0d - (GV.d() * 2.0d)), 8.0f, 8.0f, 8, 8, 64, 64);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        a.a.a.a.b.b.n.zL(drawContext, str, posX + 54.0f, posY + 5.0f, this.I.a().getRGB(), this.tg.u());
        a.a.a.a.b.b.n.zL(drawContext, str2, posX + 54.0f, posY + 33.0f, this.I.a().getRGB(), this.tg.u());
        a.a.a.a.b.b.n.zL(drawContext, str3, posX + 87.0f, posY + 33.0f, this.I.a().getRGB(), this.tg.u());
        a.a.a.a.b.b.c.fx(drawContext.method_51448(), this.GG.a(), posX + 55.0f, ((double) posY) + (((double) (55 - lj())) / 3.0d) + 4.0d, ((double) (posX + 70.0f)) + ((health * 100.0d) / 36.0d), ((double) posY) + (((double) (55 - lj())) / 3.0d) + ((double) lj()) + 4.0d, C0173n.rD.rH.O(), 4.0d);
        if (z) {
            drawContext.method_51448().method_22909();
        }
    }

    private void yo(class_332 drawContext, class_1657 target, float x, float y, float size, float hurt) {
        if (target instanceof class_742) {
            class_742 class_742Var = (class_742) target;
            float fMin = 1.0f - (Math.min(1.0f, Math.max(0.0f, hurt)) * 0.45f);
            RenderSystem.setShaderColor(1.0f, fMin, fMin, 1.0f);
            try {
                drawContext.method_25293(class_742Var.method_52814().comp_1626(), (int) x, (int) y, (int) size, (int) size, 8.0f, 8.0f, 8, 8, 64, 64);
            } catch (Exception e) {
            } finally {
                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void am() {
        GU.a();
        GV.a();
        this.GW.b(this.GX);
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.GX = false;
        this.O.a();
        a.a.a.b.c.g.b();
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.GX = false;
        this.O.a();
        a.a.a.b.c.g.b();
    }

    private static native Object yu(char c);
}
