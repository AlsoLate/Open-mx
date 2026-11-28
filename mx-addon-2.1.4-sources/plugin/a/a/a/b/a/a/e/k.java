package a.a.a.b.a.a.e;

import a.a.a.a.b.a.I;
import a.a.a.b.a.a.i.C0173n;
import a.a.a.b.a.a.i.EnumC0161b;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_640;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/k.class */
public class k extends a.a.a.b.a.b {
    private String zG;
    private double zD;
    private final a.a.a.b.a.b.b.h re;
    private double zB;
    private final class_2960 zA;
    public static final Map zw = null;
    private final a.a.a.b.a.b.b.f zu;
    public final a.a.a.b.a.b.b.a H;
    private final I zy;
    private boolean zF;
    private double zC;
    private double zE;
    private final a.a.a.b.a.b.b.f zv;
    private final a.a.a.b.a.b.b.d rG;
    private final float zz = 0.55f;
    private final a.a.a.b.a.b.b.i wO;
    private final Map zx;
    public static k zt;
    public static boolean $skidonion$719906075;

    private void td(class_332 ctx, int x, int y, p notify, float height) {
        float fK = a.a.a.a.b.c.e.b.k(notify.b);
        float fK2 = a.a.a.a.b.c.e.f53a.k(notify.c);
        float fL = a.a.a.a.b.c.e.b.l();
        int iL = (y + ((int) ((height - ((fL + 7.0f) + a.a.a.a.b.c.e.f53a.l())) / 2.0f))) - 6;
        a.a.a.a.b.c.e.b.c(ctx.method_51448(), notify.b, x + (((int) (this.zB - ((double) fK))) / 2.0f), iL, -1);
        a.a.a.a.b.c.e.f53a.c(ctx.method_51448(), notify.c, x + (((int) (this.zB - ((double) fK2))) / 2.0f), iL + fL + 7.0f, -1);
    }

    @Override // a.a.a.b.a.b
    public void am() {
        this.zG = " | " + Bh.method_1548().method_1676() + " | " + Addon.v.b() + "FPS | " + ta() + "ms";
        ce();
        int iO = (int) this.zv.O();
        while (zw.size() > iO) {
            boolean z = false;
            Iterator it = zw.entrySet().iterator();
            while (it.hasNext()) {
                p pVar = (p) ((Map.Entry) it.next()).getValue();
                if (pVar.f85a != e.bn && pVar.f <= 0) {
                    it.remove();
                    z = true;
                    break;
                }
            }
            if (!z) {
                Iterator it2 = zw.entrySet().iterator();
                while (it2.hasNext()) {
                    if (((p) ((Map.Entry) it2.next()).getValue()).f85a != e.bn) {
                        it2.remove();
                        break;
                    }
                }
            }
        }
        for (p pVar2 : new ArrayList(zw.values())) {
            if (pVar2.f85a == e.bn) {
                pVar2.h--;
                if (pVar2.h <= 0) {
                    zw.remove(pVar2.e != null ? pVar2.e : String.valueOf(pVar2.hashCode()));
                }
            } else {
                pVar2.f--;
                if (pVar2.f <= 0) {
                    zw.remove(pVar2.e != null ? pVar2.e : String.valueOf(pVar2.hashCode()));
                }
            }
        }
    }

    public k() {
        super((String) th((char) (-1787625472)), a.a.a.b.a.h.eN);
        this.re = bx(new a.a.a.b.a.b.b.h((String) th((char) (-529793023)), (String) th((char) 1320157186)));
        this.H = by(new a.a.a.b.a.b.b.a((String) th((char) 1427767299), new Color(-5013249)));
        this.rG = bA(new a.a.a.b.a.b.b.d((String) th((char) (-85983228)), false).B());
        String str = (String) th((char) (-247529467));
        a.a.a.b.a.b.b.d dVar = this.rG;
        Objects.requireNonNull(dVar);
        this.zu = bz(new a.a.a.b.a.b.b.f(str, 30, 1, 50, dVar::y));
        this.zv = bz(new a.a.a.b.a.b.b.f((String) th((char) (-634126330)), 5, 1, 10));
        this.wO = bB(new a.a.a.b.a.b.b.i((String) th((char) (-2115043321)), a.a.a.a.b.a.t.gR));
        this.zx = new HashMap();
        this.zy = new I(300L);
        this.zz = 0.55f;
        this.zA = class_2960.method_60654((String) th((char) 1503330312));
        this.zB = 100.0d;
        this.zC = 20.0d;
        this.zD = 100.0d;
        this.zE = 20.0d;
        this.zF = false;
        this.zG = (String) th((char) 1103953929);
        aU((String) th((char) 2106064906));
        zt = this;
    }

    private void ce() {
        double dMax;
        float fL;
        double dMax2;
        double dL;
        if (bG()) {
            return;
        }
        double d = 0.0d;
        if (zw.isEmpty()) {
            dMax = Math.max(100.0f, a.a.a.a.b.c.e.f53a.k(this.re.ab()) + a.a.a.a.b.c.e.f53a.k(this.zG) + 25.0f);
            d = 20.0d;
        } else {
            double d2 = 0.0d;
            for (p pVar : zw.values()) {
                switch (pVar.f85a.ordinal()) {
                    case 0:
                        float fK = a.a.a.a.b.c.e.b.k(pVar.b);
                        float fK2 = a.a.a.a.b.c.e.f53a.k(pVar.c);
                        float fL2 = a.a.a.a.b.c.e.b.l() + 10.0f + a.a.a.a.b.c.e.f53a.l();
                        dMax2 = Math.max(100.0f, Math.max(fK, fK2) + 20.0f);
                        dL = fL2 + 20.0f;
                        break;
                    case 1:
                    case 3:
                        float fK3 = a.a.a.a.b.c.e.d.k(pVar.d) + a.a.a.a.b.c.e.f53a.k(pVar.c) + 12.0f;
                        float fMax = Math.max(a.a.a.a.b.c.e.d.l(), a.a.a.a.b.c.e.f53a.l());
                        dMax2 = Math.max(100.0f, fK3 + 20.0f);
                        dL = fMax + 20.0f;
                        break;
                    case 2:
                    default:
                        dMax2 = Math.max(100.0f, a.a.a.a.b.c.e.f53a.k(pVar.c) + 20.0f);
                        dL = a.a.a.a.b.c.e.f53a.l() + 20.0f;
                        break;
                }
                if (dMax2 > d2) {
                    d2 = dMax2;
                }
                d += dL + ((double) 5);
            }
            if (!zw.isEmpty()) {
                d -= (double) 5;
            }
            dMax = d2;
        }
        if (dMax == this.zD && d == this.zE) {
            this.zF = false;
        } else if (!this.zF) {
            this.zy.a();
            this.zD = this.zB;
            this.zE = this.zC;
            this.zF = true;
        }
        double dG = this.zy.g((a.a.a.a.b.a.t) this.wO.al());
        this.zB = tb(this.zD, dMax, dG);
        this.zC = tb(this.zE, d, dG);
        if (dG >= 1.0d) {
            this.zB = dMax;
            this.zC = d;
            this.zD = dMax;
            this.zE = d;
            this.zF = false;
        }
        int i = 20;
        for (p pVar2 : zw.values()) {
            float f = i;
            String strValueOf = pVar2.e != null ? pVar2.e : String.valueOf(pVar2.hashCode());
            float fFloatValue = ((Float) this.zx.getOrDefault(strValueOf, Float.valueOf(i))).floatValue();
            this.zx.put(strValueOf, Float.valueOf(fFloatValue + ((f - fFloatValue) * 0.55f)));
            switch (pVar2.f85a.ordinal()) {
                case 0:
                    fL = a.a.a.a.b.c.e.b.l() + 10.0f + a.a.a.a.b.c.e.f53a.l();
                    break;
                case 1:
                case 3:
                    fL = Math.max(a.a.a.a.b.c.e.d.l(), a.a.a.a.b.c.e.f53a.l());
                    break;
                case 2:
                default:
                    fL = a.a.a.a.b.c.e.f53a.l();
                    break;
            }
            i += (int) (((double) (fL + 20.0f)) + 5.0d);
        }
    }

    static {
        ___.___(194, k.class);
        ____.___194_40(k.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        ce();
    }

    private void tf(class_332 ctx, int x, int y, p notify, float height) {
        a.a.a.a.b.c.e.f53a.c(ctx.method_51448(), notify.c, x + ((int) ((this.zB - ((double) a.a.a.a.b.c.e.f53a.k(notify.c))) / 2.0d)), (y + ((int) ((height - a.a.a.a.b.c.e.f53a.l()) / 2.0f))) - 6, -1);
    }

    private void tg(class_332 ctx, int x, int y) {
        float fK = a.a.a.a.b.c.e.f53a.k(this.re.ab());
        a.a.a.a.b.c.e.f53a.k(this.zG);
        int i = x + ((int) 16.0f) + 2;
        int i2 = i + ((int) fK);
        int iL = y + ((int) ((this.zC - ((double) a.a.a.a.b.c.e.f53a.l())) / 2.0d));
        a.a.a.a.b.c.e.f53a.c(ctx.method_51448(), this.re.ab(), i, iL + 3, this.H.a().getRGB());
        a.a.a.a.b.c.e.f53a.c(ctx.method_51448(), this.zG, i2, iL + 3, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO).getRGB());
        RenderSystem.setShaderColor(this.H.a().getRed() / 255.0f, this.H.a().getGreen() / 255.0f, this.H.a().getBlue() / 255.0f, this.H.a().getAlpha() / 255.0f);
        ctx.method_25291(this.zA, x + 2, y + (C0173n.rD.rE.al() == EnumC0161b.at ? 2 : 1), 0, 0.0f, 0.0f, (int) 16.0f, (int) 16.0f, (int) 16.0f, (int) 16.0f);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private double tb(double start, double end, double progress) {
        return start + (Math.min(progress, 1.0d) * (end - start));
    }

    private void te(class_332 ctx, int x, int y, p notify, float height) {
        float fK = a.a.a.a.b.c.e.d.k(notify.d);
        float fK2 = fK + a.a.a.a.b.c.e.f53a.k(notify.c) + 12.0f;
        float fMax = Math.max(a.a.a.a.b.c.e.d.l(), a.a.a.a.b.c.e.f53a.l());
        int i = x + ((int) ((this.zB - ((double) fK2)) / 2.0d));
        int i2 = (y + ((int) ((height - fMax) / 2.0f))) - 6;
        a.a.a.a.b.c.e.d.c(ctx.method_51448(), notify.d, i, i2, -1);
        a.a.a.a.b.c.e.f53a.c(ctx.method_51448(), notify.c, i + ((int) fK) + 12, i2, -1);
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        double dL;
        ce();
        if (!Bh.field_1690.field_1907.method_1434() || Bh.method_1542()) {
            int iMethod_4486 = (int) ((((double) Bh.method_22683().method_4486()) - this.zB) / 2.0d);
            if (this.rG.u()) {
                a.a.a.a.b.b.c.fa(drawContext.method_51448(), iMethod_4486, 10, (float) this.zB, (float) this.zC, this.zu.Q(), this.H.a());
            }
            a.a.a.a.b.b.c.eS(drawContext.method_51448(), iMethod_4486, 10, (float) this.zB, (float) this.zC, 10.0f);
            if (zw.isEmpty()) {
                tg(drawContext, iMethod_4486, 10);
                return;
            }
            Iterator it = zw.values().iterator();
            while (it.hasNext()) {
                p pVar = (p) it.next();
                String strValueOf = pVar.e != null ? pVar.e : String.valueOf(pVar.hashCode());
                float fFloatValue = ((Float) this.zx.getOrDefault(strValueOf, Float.valueOf(20.0f))).floatValue();
                switch (pVar.f85a.ordinal()) {
                    case 0:
                        dL = a.a.a.a.b.c.e.b.l() + 10.0f + a.a.a.a.b.c.e.f53a.l() + 20.0f;
                        break;
                    case 1:
                    case 3:
                        dL = Math.max(a.a.a.a.b.c.e.d.l(), a.a.a.a.b.c.e.f53a.l()) + 20.0f;
                        break;
                    case 2:
                    default:
                        dL = a.a.a.a.b.c.e.f53a.l() + 20.0f;
                        break;
                }
                double d = dL;
                try {
                    switch (pVar.f85a.ordinal()) {
                        case 0:
                            td(drawContext, iMethod_4486, (int) fFloatValue, pVar, (float) d);
                            break;
                        case 1:
                            te(drawContext, iMethod_4486, (int) fFloatValue, pVar, (float) d);
                            break;
                        case 2:
                        default:
                            tf(drawContext, iMethod_4486, (int) fFloatValue, pVar, (float) d);
                            break;
                        case 3:
                            tc(drawContext, iMethod_4486, (int) fFloatValue, pVar, (float) d);
                            break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    it.remove();
                    this.zx.remove(strValueOf);
                }
            }
        }
    }

    private int ta() {
        class_640 class_640VarMethod_2871;
        if (Bh.method_1562() == null || Bh.field_1724 == null || (class_640VarMethod_2871 = Bh.method_1562().method_2871(Bh.field_1724.method_7334().getId())) == null) {
            return 0;
        }
        return class_640VarMethod_2871.method_2959();
    }

    private void tc(class_332 ctx, int x, int y, p notify, float height) {
        float fK = a.a.a.a.b.c.e.d.k(notify.d);
        float fK2 = fK + a.a.a.a.b.c.e.f53a.k(notify.c) + 12.0f;
        float fMax = Math.max(a.a.a.a.b.c.e.d.l(), a.a.a.a.b.c.e.f53a.l());
        int i = x + ((int) ((this.zB - ((double) fK2)) / 2.0d));
        int i2 = (y + ((int) ((height - fMax) / 2.0f))) - 10;
        a.a.a.a.b.c.e.d.c(ctx.method_51448(), notify.d, i, i2, -1);
        a.a.a.a.b.c.e.f53a.c(ctx.method_51448(), notify.c, i + ((int) fK) + 12, i2, -1);
        float f = notify.h / notify.g;
        if (notify.i) {
            f = 1.0f - f;
        }
        a.a.a.a.b.b.c.fw(ctx.method_51448(), (float) (((double) x) + ((this.zB - ((double) fK2)) / 2.0d)), (y + height) - 20.0f, fK2 * f, 3.0f, 1.0f, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO));
    }

    @Override // a.a.a.b.a.b
    public void z() {
        zw.clear();
        this.zx.clear();
    }

    private static native Object th(char c);
}
