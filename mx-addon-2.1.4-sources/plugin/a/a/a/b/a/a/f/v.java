package a.a.a.b.a.a.f;

import a.a.a.a.b.a.C0031b;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/v.class */
public class v extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d HD;
    private final a.a.a.b.a.b.b.f HF;
    private final a.a.a.b.a.b.b.a HG;
    private final a.a.a.b.a.b.b.f HE;
    private final a.a.a.b.a.b.b.f iv;
    private final a.a.a.b.a.b.b.a HH;
    private final a.a.a.b.a.b.b.f sb;
    private final a.a.a.b.a.b.b.f wN;
    private final a.a.a.b.a.b.b.i j;
    private final ConcurrentHashMap HC;
    private final C0031b O;
    public static v HB;
    public static boolean $skidonion$1136745020;

    static {
        ___.___(279, v.class);
        ____.___279_10(v.class);
    }

    public v() {
        super((String) yH((char) 377946112), a.a.a.b.a.h.eH);
        this.HC = new ConcurrentHashMap();
        this.O = new C0031b();
        this.HD = bA(new a.a.a.b.a.b.b.d((String) yH((char) 2147024897), true)).B();
        String str = (String) yH((char) 635961346);
        a.a.a.b.a.b.b.d dVar = this.HD;
        Objects.requireNonNull(dVar);
        this.HE = bz(new a.a.a.b.a.b.b.f(str, 12, 0, 256, dVar::u));
        this.wN = bz(new a.a.a.b.a.b.b.f((String) yH((char) (-1705836541)), 500, 0, 1500));
        this.iv = bz(new a.a.a.b.a.b.b.f((String) yH((char) 1361117188), 500.0d, 0.0d, 1500.0d, 0.1d));
        this.j = bB(new a.a.a.b.a.b.b.i((String) yH((char) 738000901), M.mo));
        this.HF = bz(new a.a.a.b.a.b.b.f((String) yH((char) (-2051801082)), 3, 1, 10, () -> {
            return this.j.al() == M.mo;
        }));
        this.sb = bz(new a.a.a.b.a.b.b.f((String) yH((char) 1777401863), 2, 1, 100, () -> {
            return this.j.al() == M.mp;
        }));
        this.HG = by(new a.a.a.b.a.b.b.a((String) yH((char) 2053505032), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 150)).f(true));
        this.HH = by(new a.a.a.b.a.b.b.a((String) yH((char) 1916928009), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 150)).f(true));
        aU((String) yH((char) 1778188298));
        HB = this;
    }

    public static void yD(class_4587 stack, class_1297 ent, float radius, float height, Color color) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        double dMethod_23317 = (ent.field_6014 + ((ent.method_23317() - ent.field_6014) * ((double) Bh.method_60646().method_60637(false)))) - Bh.method_1561().field_4686.method_19326().method_10216();
        double dMethod_23318 = (ent.field_6036 + ((ent.method_23318() - ent.field_6036) * ((double) Bh.method_60646().method_60637(false)))) - Bh.method_1561().field_4686.method_19326().method_10214();
        double dMethod_23321 = (ent.field_5969 + ((ent.method_23321() - ent.field_5969) * ((double) Bh.method_60646().method_60637(false)))) - Bh.method_1561().field_4686.method_19326().method_10215();
        stack.method_22903();
        stack.method_22904(dMethod_23317, dMethod_23318, dMethod_23321);
        float red = color.getRed() / 255.0f;
        float green = color.getGreen() / 255.0f;
        float blue = color.getBlue() / 255.0f;
        float alpha = color.getAlpha() / 255.0f;
        Matrix4f matrix4fMethod_23761 = stack.method_23760().method_23761();
        for (int i = 0; i <= 180; i++) {
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) radius) * Math.cos((((double) i) * 6.28d) / 45.0d)), 0.0f, (float) (((double) radius) * Math.sin((((double) i) * 6.28d) / 45.0d))).method_22915(red, green, blue, alpha);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
        stack.method_22904(-dMethod_23317, (-dMethod_23318) + ((double) height), -dMethod_23321);
        RenderSystem.enableDepthTest();
        stack.method_22909();
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (bG()) {
            return;
        }
        for (class_1511 class_1511Var : Bh.field_1687.method_18112()) {
            if ((class_1511Var instanceof class_1511) && (!this.HD.u() || Bh.field_1724.method_5739(class_1511Var) <= this.HE.O())) {
                this.HC.computeIfAbsent(class_1511Var, crystal -> {
                    return new C0075i(crystal, System.currentTimeMillis());
                });
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.j.al() == M.mo) {
            for (C0075i c0075i : this.HC.values()) {
                yE(matrixStack, c0075i.q, c0075i.r, c0075i.r);
            }
        } else if (this.j.al() == M.mp && this.O.e(500.0d)) {
            this.O.a();
            long jO = 0;
            for (int i = 0; i < this.HF.O(); i++) {
                long j = jO;
                for (C0075i c0075i2 : this.HC.values()) {
                    yE(matrixStack, c0075i2.q, c0075i2.r - j, c0075i2.r - j);
                }
                jO += (long) this.sb.O();
            }
        }
        this.HC.entrySet().removeIf(entry -> {
            if (jCurrentTimeMillis - ((C0075i) entry.getValue()).r <= this.wN.O()) {
                return false;
            }
            class_1297 class_1297Var = (class_1297) entry.getKey();
            if (class_1297Var.method_5805()) {
                return this.HD.u() && ((double) Bh.field_1724.method_5739(class_1297Var)) > this.HE.O();
            }
            return true;
        });
    }

    private void yE(class_4587 matrixStack, class_1511 entity, long radTime, long heightTime) {
        long jCurrentTimeMillis = System.currentTimeMillis() - radTime;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - heightTime;
        if (jCurrentTimeMillis <= this.wN.O()) {
            if (this.HG.f) {
                yD(matrixStack, entity, jCurrentTimeMillis / this.iv.P(), jCurrentTimeMillis2 / 1000.0f, this.HG.a());
            }
            if (this.HH.f) {
                yD(matrixStack, entity, jCurrentTimeMillis / this.iv.P(), jCurrentTimeMillis2 / 1000.0f, this.HH.a());
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.HC.clear();
    }

    private static native Object yH(char c);
}
