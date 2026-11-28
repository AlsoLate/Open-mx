package a.a.a.b.a.a.e;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/c.class */
public class c extends a.a.a.b.a.b {
    public float be;
    private final a.a.a.b.a.b.b.d ba;
    private static final float aQ = 0.0f;
    public boolean bg;
    private final List bd;
    private static final float aI = 0.0f;
    private static final float aM = 0.0f;
    public float bf;
    private static final long aO = 0;
    private static final Color aS = null;
    private static final float aJ = 0.0f;
    public static final float aG = 0.0f;
    private final a.a.a.b.a.b.b.d bc;
    private static final float aK = 0.0f;
    private static final Color aW = null;
    private static final float aL = 0.0f;
    private static final Color aU = null;
    private static final Color aR = null;
    private static final long aN = 0;
    private static final float aH = 0.0f;
    private static final Color aX = null;
    public static final float aF = 0.0f;
    public static c aD;
    private static final Color aV = null;
    private static final long aP = 0;
    public static final float aE = 0.0f;
    private static final Color aT = null;
    private final a.a.a.b.a.b.b.f aY;
    private final a.a.a.b.a.b.b.d aZ;
    private final a.a.a.b.a.b.b.d bb;
    public static boolean $skidonion$1800608715;

    private void aD(float tickDelta) {
        float fP = this.aY.P();
        float f = 74.0f * fP;
        float f2 = 8.0f * fP;
        for (n nVar : this.bd) {
            nVar.g = at(nVar.g, nVar.f, 220.0f, tickDelta);
            if (nVar.l) {
                float f3 = (float) a.a.a.a.b.a.t.gQ.f(Math.min(1.0f, nVar.a() / 180.0f));
                nVar.h = nVar.n * (1.0f - f3);
                nVar.i = nVar.o + ((1.0f - nVar.o) * f3);
            } else {
                float f4 = (float) a.a.a.a.b.a.t.gQ.f(Math.min(1.0f, nVar.a() / 155.0f));
                nVar.h = nVar.n + ((1.0f - nVar.n) * f4);
                nVar.i = nVar.o * (1.0f - f4);
            }
            nVar.j = at(nVar.j, nVar.l ? 0.0f : aC(nVar), 220.0f, tickDelta);
            nVar.d = ar(nVar.f84a);
            nVar.e = ap(nVar.f84a);
        }
    }

    private void au(class_332 context, n entry, float baseX, float baseY, float cardW, float cardH, float scaleFactor) {
        if (entry.h <= 0.01f) {
            return;
        }
        float f = baseX + (entry.i * 12.0f * scaleFactor);
        float f2 = baseY + entry.g;
        float fMin = Math.min(1.0f, Math.max(0.0f, entry.h));
        float f3 = 16.0f * scaleFactor;
        float f4 = 14.0f * scaleFactor;
        boolean z = this.bg;
        boolean zEP = a.a.a.a.b.b.c.eP();
        if (zEP) {
            a.a.a.a.b.b.c.eW(context.method_51448(), f, f2, cardW, cardH, f3, fMin);
        } else {
            if (this.aZ.u()) {
                a.a.a.a.b.b.c.ed(context.method_51448(), f, f2, cardW, cardH, f3, 11.0f * scaleFactor, aF(aU, fMin), 0.0f, 3.0f * scaleFactor);
            }
            a.a.a.a.b.b.c.fw(context.method_51448(), f, f2, cardW, cardH, f3, aF(z ? aS : aR, fMin));
            a.a.a.a.b.b.c.dV(context.method_51448(), f, f2, cardW, cardH, f3, aF(aT, fMin * 0.55f), 10, 1.0f);
        }
        float f5 = f2 + ((cardH - (10.0f * scaleFactor)) / 2.0f);
        float f6 = 34.0f * scaleFactor;
        float f7 = f + f4;
        av(context, entry, f7, f5 - (f6 / 2.0f), f6, fMin);
        aw(context, entry, f7 + f6 + (10.0f * scaleFactor), (f + cardW) - f4, f5, scaleFactor, fMin);
        if (!this.ba.u() || entry.j < 0.0f) {
            return;
        }
        float f8 = f + f4;
        float f9 = cardW - (f4 * 2.0f);
        float f10 = ((f2 + cardH) - (10.0f * scaleFactor)) - (6.0f * scaleFactor);
        float f11 = 6.0f * scaleFactor;
        float f12 = f11 / 2.0f;
        a.a.a.a.b.b.c.fw(context.method_51448(), f8, f10, f9, f11, f12, zEP ? a.a.a.a.b.b.i.a(a.a.a.a.b.b.i.i, fMin * 0.16f) : aF(aX, fMin));
        float f13 = f9 * entry.j;
        if (f13 > 0.5f) {
            float fMin2 = Math.min(f13, f9);
            if (fMin2 >= f11) {
                a.a.a.a.b.b.c.fw(context.method_51448(), f8, f10, fMin2, f11, f12, aF(entry.c, fMin));
            } else {
                a.a.a.a.b.b.c.dO(context.method_51448(), f8 + (fMin2 / 2.0f), f10 + (f11 / 2.0f), fMin2 / 2.0f, aF(entry.c, fMin), 24);
            }
        }
    }

    private n aA(class_1291 effect) {
        for (n nVar : this.bd) {
            if (nVar.b == effect && !nVar.l) {
                return nVar;
            }
        }
        return null;
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 context, float tickDelta) {
        if (Bh.field_1724 == null || Bh.field_1690.field_1842) {
            aE();
            return;
        }
        ay();
        float fP = this.aY.P();
        float f = 200.0f * fP;
        float f2 = 74.0f * fP;
        float f3 = 8.0f * fP;
        aB();
        float fAH = aH();
        float fAI = aI();
        float f4 = 0.0f;
        int i = 0;
        for (n nVar : this.bd) {
            if (!nVar.l) {
                nVar.f = f4;
                f4 += f2 + f3;
                i++;
            }
        }
        float f5 = f4;
        for (n nVar2 : this.bd) {
            if (nVar2.l) {
                nVar2.f = f5;
            }
        }
        aD(tickDelta);
        this.bf = f;
        this.be = i == 0 ? f2 : f4 - f3;
        this.bg = aG(fAH, fAI, f, this.be);
        Iterator it = this.bd.iterator();
        while (it.hasNext()) {
            au(context, (n) it.next(), fAH, fAI, f, f2, fP);
        }
        this.bd.removeIf(e -> {
            return e.l && e.h <= 0.01f && e.i >= 0.999f;
        });
    }

    private void aw(class_332 context, n entry, float textX, float cardRight, float contentCenterY, float scaleFactor, float alpha) {
        float fL = a.a.a.a.b.c.e.f53a.l();
        float f = 3.0f * scaleFactor;
        float f2 = (fL * 2.0f) + f;
        float fMax = Math.max(10.0f, cardRight - textX);
        float f3 = contentCenterY - (f2 / 2.0f);
        a.a.a.a.b.c.e.f53a.c(context.method_51448(), ax(entry.d, fMax), textX, f3, aF(a.a.a.a.b.b.c.eP() ? a.a.a.a.b.b.i.h : aV, alpha).getRGB());
        a.a.a.a.b.c.e.f53a.c(context.method_51448(), ax(entry.e, fMax), textX, f3 + fL + f, aF(a.a.a.a.b.b.c.eP() ? a.a.a.a.b.b.i.i : aW, alpha).getRGB());
    }

    private void av(class_332 context, n entry, float x, float y, float size, float alpha) {
        float f = x + (size / 2.0f);
        float f2 = y + (size / 2.0f);
        if (this.bb.u()) {
            a.a.a.a.b.b.c.dO(context.method_51448(), f, f2, size / 2.0f, aF(new Color(entry.c.getRed(), entry.c.getGreen(), entry.c.getBlue(), 34), alpha), 48);
        }
        float f3 = RenderSystem.getShaderColor()[0];
        float f4 = RenderSystem.getShaderColor()[1];
        float f5 = RenderSystem.getShaderColor()[2];
        float f6 = RenderSystem.getShaderColor()[3];
        context.method_51448().method_22903();
        context.method_51448().method_46416(x, y, 0.0f);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, alpha);
        try {
            int iRound = Math.round(size);
            context.method_25298(0, 0, 0, iRound, iRound, Bh.method_18505().method_18663(entry.f84a.method_5579()));
        } catch (Exception e) {
        } finally {
            RenderSystem.setShaderColor(f3, f4, f5, f6);
            context.method_51448().method_22909();
        }
    }

    public c() {
        super((String) aM((char) (-2028666880)), a.a.a.b.a.h.eN);
        this.aY = bz(new a.a.a.b.a.b.b.f((String) aM((char) 228458497), 1.0d, 0.6000000238418579d, 1.600000023841858d, 0.05000000074505806d));
        this.aZ = bA(new a.a.a.b.a.b.b.d((String) aM((char) 1465647106), true));
        this.ba = bA(new a.a.a.b.a.b.b.d((String) aM((char) 988741635), true));
        this.bb = bA(new a.a.a.b.a.b.b.d((String) aM((char) 274857988), true));
        this.bc = bA(new a.a.a.b.a.b.b.d((String) aM((char) 1729036293), false));
        this.bd = new ArrayList();
        aU((String) aM((char) (-757465082)));
        this.aY.l((String) aM((char) 1592590343));
        this.aZ.l((String) aM((char) 1977483272));
        this.ba.l((String) aM((char) (-15269879)));
        this.bb.l((String) aM((char) (-1841364982)));
        this.bc.l((String) aM((char) 1281753099));
        aD = this;
    }

    private static float at(float current, float target, float durationMs, float tickDelta) {
        float f = target - current;
        if (Math.abs(f) >= 0.02f && durationMs > 0.0f) {
            return current + (f * ((float) a.a.a.a.b.a.t.gQ.f(Math.min(1.0f, (Math.max(tickDelta, 0.0f) * 50.0f) / durationMs))));
        }
        return target;
    }

    private float az() {
        float fP = this.aY.P();
        float fMax = 0.0f;
        for (n nVar : this.bd) {
            if (!nVar.l) {
                fMax = Math.max(fMax, nVar.g);
            }
        }
        return fMax + (74.0f * fP) + (8.0f * fP);
    }

    private boolean aG(float x, float y, float width, float height) {
        if (Bh.field_1755 == null || Addon.A == null) {
            return false;
        }
        double dEz = Addon.A.Ez();
        double dEA = Addon.A.EA();
        return dEz >= ((double) x) && dEz <= ((double) (x + width)) && dEA >= ((double) y) && dEA <= ((double) (y + height));
    }

    private int aI() {
        return Addon.A.OZ.i();
    }

    static {
        ___.___(31, c.class);
        ____.___31_110(c.class);
    }

    private void ay() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (class_1293 class_1293Var : Bh.field_1724.method_6026()) {
            linkedHashMap.put((class_1291) class_1293Var.method_5579().comp_349(), class_1293Var);
        }
        for (n nVar : this.bd) {
            if (!linkedHashMap.containsKey(nVar.b) && !nVar.l) {
                nVar.l = true;
                nVar.m = System.currentTimeMillis();
                nVar.n = nVar.h;
                nVar.o = nVar.i;
            }
        }
        for (class_1293 class_1293Var2 : linkedHashMap.values()) {
            n nVarAA = aA((class_1291) class_1293Var2.method_5579().comp_349());
            if (nVarAA == null) {
                n nVar2 = new n(class_1293Var2);
                nVar2.g = az();
                nVar2.h = 0.0f;
                nVar2.i = 1.0f;
                nVar2.j = aC(nVar2);
                this.bd.add(nVar2);
            } else {
                nVarAA.f84a = class_1293Var2;
            }
        }
    }

    private void aE() {
        this.bd.clear();
        this.bf = 200.0f;
        this.be = 74.0f;
    }

    private static String ar(class_1293 pe) {
        return ((class_1291) pe.method_5579().comp_349()).method_5560().getString() + " " + aq(pe.method_5578());
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Color as(class_1293 pe) {
        Color color = new Color(((class_1291) pe.method_5579().comp_349()).method_5556());
        float[] fArrRGBtoHSB = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), (float[]) null);
        return new Color(Color.HSBtoRGB(fArrRGBtoHSB[0], Math.max(fArrRGBtoHSB[1], 0.45f), Math.min(Math.max(fArrRGBtoHSB[2], 0.55f), 0.92f)));
    }

    private static String aq(int amplifier) {
        int i = amplifier + 1;
        switch (i) {
            case 1:
                return (String) aM((char) (-1800601588));
            case 2:
                return (String) aM((char) 160694285);
            case 3:
                return (String) aM((char) (-1865678834));
            case 4:
                return (String) aM((char) 235995151);
            case 5:
                return (String) aM((char) (-554565616));
            case 6:
                return (String) aM((char) (-1023016943));
            case 7:
                return (String) aM((char) 1996029970);
            case 8:
                return (String) aM((char) 669122579);
            case 9:
                return (String) aM((char) 1236140052);
            case 10:
                return (String) aM((char) (-426377195));
            default:
                return String.valueOf(i);
        }
    }

    private static Color aF(Color color, float factor) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, Math.round(color.getAlpha() * Math.min(1.0f, Math.max(0.0f, factor))))));
    }

    private String ax(String text, float maxWidth) {
        if (maxWidth > 0.0f && a.a.a.a.b.c.e.f53a.k(text) > maxWidth) {
            return a.a.a.a.b.c.e.f53a.q(text, maxWidth);
        }
        return text;
    }

    private float aC(n entry) {
        class_1293 class_1293Var = entry.f84a;
        if (class_1293Var.method_48559()) {
            return -1.0f;
        }
        int iMethod_5584 = class_1293Var.method_5584();
        if (iMethod_5584 > entry.k) {
            entry.k = iMethod_5584;
        }
        if (entry.k <= 0) {
            return -1.0f;
        }
        return Math.min(1.0f, Math.max(0.0f, iMethod_5584 / entry.k));
    }

    private void aB() {
        if (this.bc.u()) {
            this.bd.sort(Comparator.comparingInt(e -> {
                if (e.l) {
                    return Integer.MAX_VALUE;
                }
                return -e.f84a.method_5584();
            }));
        } else {
            this.bd.sort(Comparator.comparingInt(e2 -> {
                return e2.p;
            }));
        }
    }

    public static String ap(class_1293 pe) {
        if (pe.method_48559()) {
            return (String) aM((char) 1352925206);
        }
        int iMethod_5584 = pe.method_5584() / 20;
        int i = iMethod_5584 / 3600;
        int i2 = (iMethod_5584 % 3600) / 60;
        int i3 = iMethod_5584 % 60;
        return i > 0 ? String.format((String) aM((char) 2120679447), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)) : String.format((String) aM((char) 2082734104), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    private int aH() {
        return Addon.A.OZ.h();
    }

    private static native Object aM(char c);
}
