package a.a.a.b.a.a.f;

import a.a.a.a.b.a.C0030a;
import a.a.a.b.a.a.h.aP;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Random;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/h.class */
public class C0074h extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f lh;
    private final a.a.a.b.a.b.b.a lg;
    private final a.a.a.b.a.b.b.d lj;
    private final a.a.a.b.a.b.b.i lf;
    private float lo;
    public static C0074h ld;
    private final a.a.a.b.a.b.b.d lm;
    private long lr;
    private float ln;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.d li;
    private float lq;
    private final Random lp;
    private final a.a.a.b.a.b.b.d lk;
    private static final class_2960 le = null;
    private final a.a.a.b.a.b.b.a H;
    private final a.a.a.b.a.b.b.f ll;
    public static boolean $skidonion$1704776743;

    /* JADX INFO: renamed from: a.a.a.b.a.a.f.h$aV */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/h$aV.class */
    public interface aV {
        public static final String ey = "And Israel said unto Joseph, Do not thy brethren feed the flock in Shechem? come, and I will send thee unto them. And he said to him, Here am I.";
        public static final byte ew = 42;
        public static final String ez = "And when Shechem the son of Hamor the Hivite, prince of the country, saw her, he took her, and lay with her, and defiled her.";
        public static final String ex = "And Israel stretched out his right hand, and laid it upon Ephraim's head, who was the younger, and his left hand upon Manasseh's head, guiding his hands wittingly; for Manasseh was the firstborn.";

        byte eu(long j, long j2);

        boolean et(short s, double d);

        static String ev(int i, double d, float f, char c, float f2) {
            return "And the LORD said unto Noah, Come thou and all thy house into the ark; for thee have I seen righteous before me in this generation.";
        }
    }

    static {
        ___.___(104, C0074h.class);
        ____.___104_00(C0074h.class);
    }

    public class_1297 lB() {
        return lC();
    }

    private class_1297 lC() {
        switch (((C) this.lf.al()).ordinal()) {
            case 0:
                class_1657 class_1657VarQA = a.a.a.b.a.a.h.D.wb != null ? a.a.a.b.a.a.h.D.wb.qA() : null;
                if (class_1657VarQA != null && a.a.a.a.b.l.b.Eb(class_1657VarQA) && Bh.field_1724.method_19538().method_1022(class_1657VarQA.method_19538()) <= this.ew.O()) {
                    return class_1657VarQA;
                }
                class_1297 class_1297Var = aP.Lm;
                return (class_1297Var == null || !a.a.a.a.b.l.b.Eb(class_1297Var) || Bh.field_1724.method_19538().method_1022(class_1297Var.method_19538()) > this.ew.O()) ? a.a.a.a.b.l.b.Ec(this.ew.O()) : class_1297Var;
            case 1:
                class_1297 class_1297Var2 = aP.Lm;
                return (class_1297Var2 == null || !a.a.a.a.b.l.b.Eb(class_1297Var2) || Bh.field_1724.method_19538().method_1022(class_1297Var2.method_19538()) > this.ew.O()) ? a.a.a.a.b.l.b.Ec(this.ew.O()) : class_1297Var2;
            default:
                return a.a.a.a.b.l.b.Ec(this.ew.O());
        }
    }

    private Color lE(int index) {
        Color colorA = this.H.a();
        Color colorA2 = this.lg.a();
        double dCurrentTimeMillis = (((System.currentTimeMillis() % 2000) / 2000.0d) + (((double) index) * 0.5d)) % 1.0d;
        return new Color(Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (((double) colorA.getRed()) + (((double) (colorA2.getRed() - colorA.getRed())) * dCurrentTimeMillis)))), Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (((double) colorA.getGreen()) + (((double) (colorA2.getGreen() - colorA.getGreen())) * dCurrentTimeMillis)))), Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (((double) colorA.getBlue()) + (((double) (colorA2.getBlue() - colorA.getBlue())) * dCurrentTimeMillis)))), colorA.getAlpha());
    }

    public C0074h() {
        super((String) lF((char) 1938096130), (String) lF((char) 292159491), a.a.a.b.a.h.eH);
        this.lf = bB(new a.a.a.b.a.b.b.i((String) lF((char) (-1732706300)), C.kq).l((String) lF((char) 1332412421)));
        this.H = by(new a.a.a.b.a.b.b.a((String) lF((char) (-828112890)), new Color(190, 175, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).l((String) lF((char) 1287192583)));
        this.lg = by(new a.a.a.b.a.b.b.a((String) lF((char) 303497224), new Color(150, 220, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).l((String) lF((char) (-835256311))));
        this.lh = bz(new a.a.a.b.a.b.b.f((String) lF((char) 436797450), 1.5d, 0.3d, 4.0d, 0.1d).X((String) lF((char) 1405157387)).l((String) lF((char) 1204289548)));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) lF((char) (-573767667)), 8.0d, 1.0d, 32.0d, 0.5d).l((String) lF((char) (-1308491762))));
        this.li = bA(new a.a.a.b.a.b.b.d((String) lF((char) (-1622278129)), true).l((String) lF((char) 2141257744)));
        this.lj = bA(new a.a.a.b.a.b.b.d((String) lF((char) (-424542191)), true).l((String) lF((char) 1218052114)));
        this.lk = bA(new a.a.a.b.a.b.b.d((String) lF((char) 1371340819), true).l((String) lF((char) 340852756)));
        this.ll = bz(new a.a.a.b.a.b.b.f((String) lF((char) (-158531563)), 1.0d, 0.1d, 10.0d, 0.1d).X((String) lF((char) (-1432813546))).l((String) lF((char) 1711931415)));
        this.lm = bA(new a.a.a.b.a.b.b.d((String) lF((char) (-723582952)), false).l((String) lF((char) 1407582233)));
        this.ln = 0.0f;
        this.lo = 0.0f;
        this.lp = new Random();
        this.lq = 1.0f;
        this.lr = 0L;
        aU((String) lF((char) (-1011613670)));
        ld = this;
    }

    @Override // a.a.a.b.a.b
    public void bq() {
        this.lo = this.ln;
        if (this.lm.u()) {
            if (System.currentTimeMillis() >= this.lr) {
                this.lq = (this.lp.nextBoolean() ? 1.0f : -1.0f) * (0.5f + (this.lp.nextFloat() * 2.0f));
                this.lr = System.currentTimeMillis() + 300 + ((long) this.lp.nextInt(1500));
            }
            this.ln += this.lq * 0.5f;
        } else {
            this.ln += this.ll.P() * 0.5f;
        }
        if (this.ln > 360.0f) {
            this.ln -= 360.0f;
            this.lo -= 360.0f;
        } else if (this.ln < -360.0f) {
            this.ln += 360.0f;
            this.lo += 360.0f;
        }
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        class_1297 class_1297VarLC;
        if (bG() || (class_1297VarLC = lC()) == null || !(class_1297VarLC instanceof class_1657)) {
            return;
        }
        lD(class_1297VarLC);
    }

    private void lD(class_1297 target) {
        if (Bh.field_1687 == null || Bh.field_1724 == null || Bh.field_1773 == null) {
            return;
        }
        try {
            double dDz = a.a.a.a.b.b.o.Dz();
            double dH = C0030a.h(target.field_6038, target.method_23317(), dDz) - Bh.field_1773.method_19418().method_19326().field_1352;
            double dH2 = C0030a.h(target.field_5971, target.method_23318(), dDz) - Bh.field_1773.method_19418().method_19326().field_1351;
            double dH3 = C0030a.h(target.field_5989, target.method_23321(), dDz) - Bh.field_1773.method_19418().method_19326().field_1350;
            class_4587 class_4587Var = new class_4587();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(Bh.field_1773.method_19418().method_19329()));
            class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(Bh.field_1773.method_19418().method_19330() + 180.0f));
            class_4587Var.method_22904(dH, dH2 + (((double) target.method_18381(target.method_18376())) / 2.0d), dH3);
            class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(-Bh.field_1773.method_19418().method_19330()));
            class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(Bh.field_1773.method_19418().method_19329()));
            if (this.lk.u()) {
                class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(this.lo + ((this.ln - this.lo) * ((float) dDz))));
            }
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
            RenderSystem.setShaderTexture(0, le);
            float fP = this.lh.P() / 2.0f;
            class_4587Var.method_22904(-fP, -fP, -0.01d);
            Color colorLE = this.lj.u() ? lE(0) : this.H.a();
            Color colorLE2 = this.lj.u() ? lE(1) : this.H.a();
            Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
            RenderSystem.setShader(class_757::method_34543);
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, 0.0f, this.lh.P(), 0.0f).method_22913(0.0f, 1.0f).method_1336(colorLE.getRed(), colorLE.getGreen(), colorLE.getBlue(), colorLE.getAlpha());
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, this.lh.P(), this.lh.P(), 0.0f).method_22913(1.0f, 1.0f).method_1336(colorLE.getRed(), colorLE.getGreen(), colorLE.getBlue(), colorLE.getAlpha());
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, this.lh.P(), 0.0f, 0.0f).method_22913(1.0f, 0.0f).method_1336(colorLE2.getRed(), colorLE2.getGreen(), colorLE2.getBlue(), colorLE2.getAlpha());
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, 0.0f, 0.0f, 0.0f).method_22913(0.0f, 0.0f).method_1336(colorLE2.getRed(), colorLE2.getGreen(), colorLE2.getBlue(), colorLE2.getAlpha());
            class_286.method_43433(class_287VarMethod_60827.method_60800());
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        } catch (Exception e) {
        }
    }

    private static native Object lF(char c);
}
