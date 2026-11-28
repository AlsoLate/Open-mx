package a.a.a.b.a.a.f.a;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_1937;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_291;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_5820;
import net.minecraft.class_757;
import net.minecraft.class_758;
import net.minecraft.class_9801;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/a/d.class */
public class d {
    private boolean r;
    private Vector3f o;
    private static final class_2960 b = null;
    private class_291 m;
    private class_291 l;
    private class_291 h;
    private static final class_2960 e = null;
    private static final class_2960 c = null;
    private class_291 j;
    private Vector3f q;
    private Vector3f n;
    private Vector3f p;
    private class_291 f;
    private static final class_2960 d = null;
    private class_291 k;
    private class_291 g;
    private class_291 i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final class_2960 f93a = null;
    public static boolean $skidonion$837514278;

    private void e() {
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        this.i = f(class_289VarMethod_1348, this.i, 0.1f, 0.3f, 3500, 41315L, this::i);
        this.j = f(class_289VarMethod_1348, this.j, 0.1f, 0.35f, 2000, 35151L, this::i);
        this.k = f(class_289VarMethod_1348, this.k, 0.4f, 1.2f, 1000, 61354L, this::j);
        this.l = f(class_289VarMethod_1348, this.l, 0.4f, 1.2f, 1000, 61355L, this::j);
        this.f = f(class_289VarMethod_1348, this.f, 40.0f, 60.0f, 30, 11515L, this::k);
        this.g = f(class_289VarMethod_1348, this.g, 40.0f, 60.0f, 10, 14151L, this::k);
        this.h = g(class_289VarMethod_1348, this.h);
        this.m = h(class_289VarMethod_1348, this.m);
    }

    private void d(class_4587 matrices, Matrix4f matrix4f, class_291 buffer, class_293 format, float r, float g, float b2, float a2) {
        RenderSystem.setShaderColor(r, g, b2, a2);
        buffer.method_1353();
        if (format == class_290.field_1592) {
            buffer.method_34427(matrices.method_23760().method_23761(), matrix4f, class_757.method_34539());
        } else {
            buffer.method_34427(matrices.method_23760().method_23761(), matrix4f, class_757.method_34542());
        }
        class_291.method_1354();
    }

    private class_291 h(class_289 tessellator, class_291 buffer) {
        return f(tessellator, buffer, 0.0f, 0.0f, 0, 0L, (_builder, _minSize, _maxSize, _count, _seed) -> {
            return l(_builder, 16, 50.0f, 70.0f);
        });
    }

    public void b(class_1937 world, float tickDelta, Matrix4f positionMatrix, Matrix4f projectionMatrix) {
        c(world, tickDelta, null, positionMatrix, projectionMatrix);
    }

    private float m(float min, float max, class_5820 random) {
        return min + (random.method_43057() * (max - min));
    }

    private class_287 k(class_289 tessellator, float minSize, float maxSize, int count, long seed) {
        class_5820 class_5820Var = new class_5820(seed);
        RenderSystem.setShader(class_757::method_34542);
        class_287 class_287VarMethod_60827 = tessellator.method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        for (int i = 0; i < count; i++) {
            float fMethod_43057 = (class_5820Var.method_43057() * 2.0f) - 1.0f;
            float fMethod_43058 = class_5820Var.method_43057() - 0.5f;
            float fMethod_43059 = (class_5820Var.method_43057() * 2.0f) - 1.0f;
            float fM = m(minSize, maxSize, class_5820Var);
            float f = (fMethod_43057 * fMethod_43057) + (fMethod_43058 * fMethod_43058) + (fMethod_43059 * fMethod_43059);
            if (f < 1.0f && f > 0.001f) {
                float fSqrt = 2.0f / ((float) Math.sqrt(f));
                float f2 = fM * 2.0f;
                float f3 = fMethod_43057 * fSqrt;
                float f4 = f3 * 100.0f;
                float f5 = fMethod_43058 * fSqrt;
                float f6 = f5 * 100.0f;
                float f7 = fMethod_43059 * fSqrt;
                float f8 = f7 * 100.0f;
                float fAtan2 = (float) Math.atan2(f3, f7);
                float fSin = (float) Math.sin(fAtan2);
                float fCos = (float) Math.cos(fAtan2);
                float fAtan3 = (float) Math.atan2((float) Math.sqrt((f3 * f3) + (f7 * f7)), f5);
                float fSin2 = (float) Math.sin(fAtan3);
                float fCos2 = (float) Math.cos(fAtan3);
                float fMethod_430510 = class_5820Var.method_43057() * 3.1415927f * 2.0f;
                float fSin3 = (float) Math.sin(fMethod_430510);
                float fCos3 = (float) Math.cos(fMethod_430510);
                for (int i2 = 0; i2 < 4; i2++) {
                    float f9 = ((i2 & 2) - 1) * f2;
                    float f10 = (((i2 + 1) & 2) - 1) * f2;
                    float f11 = (f9 * fCos3) - (f10 * fSin3);
                    float f12 = (f10 * fCos3) + (f9 * fSin3);
                    float f13 = f11 * fSin2;
                    float f14 = (-f11) * fCos2;
                    class_287VarMethod_60827.method_22912(f4 + ((f14 * fSin) - (f12 * fCos)), f6 + f13, f8 + (f12 * fSin) + (f14 * fCos)).method_22913((i2 >> 1) & 1, ((i2 + 1) >> 1) & 1);
                }
            }
        }
        return class_287VarMethod_60827;
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_IMM4, d.class);
        ____.___232_70(d.class);
    }

    private class_287 l(class_289 tessellator, int segments, float height, float radius) {
        RenderSystem.setShader(class_757::method_34542);
        class_287 class_287VarMethod_60827 = tessellator.method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        for (int i = 0; i < segments; i++) {
            float f = ((i * 3.1415927f) * 2.0f) / segments;
            float f2 = (((i + 1) * 3.1415927f) * 2.0f) / segments;
            float fSin = ((float) Math.sin(f)) * radius;
            float fCos = ((float) Math.cos(f)) * radius;
            float fSin2 = ((float) Math.sin(f2)) * radius;
            float fCos2 = ((float) Math.cos(f2)) * radius;
            float f3 = i / segments;
            float f4 = (i + 1) / segments;
            class_287VarMethod_60827.method_22912(fSin, -height, fCos).method_22913(f3, 0.0f);
            class_287VarMethod_60827.method_22912(fSin, height, fCos).method_22913(f3, 1.0f);
            class_287VarMethod_60827.method_22912(fSin2, height, fCos2).method_22913(f4, 1.0f);
            class_287VarMethod_60827.method_22912(fSin2, -height, fCos2).method_22913(f4, 0.0f);
        }
        return class_287VarMethod_60827;
    }

    private class_291 f(class_289 tessellator, class_291 vertexBuffer, float minSize, float maxSize, int count, long seed, a fkt) {
        if (vertexBuffer != null) {
            vertexBuffer.close();
        }
        class_291 class_291Var = new class_291(class_291.class_8555.field_44793);
        class_9801 class_9801VarMethod_60800 = fkt.a(tessellator, minSize, maxSize, count, seed).method_60800();
        class_291Var.method_1353();
        class_291Var.method_1352(class_9801VarMethod_60800);
        return class_291Var;
    }

    private class_291 g(class_289 tessellator, class_291 buffer) {
        return f(tessellator, buffer, 0.0f, 0.0f, 0, 0L, (_builder, _minSize, _maxSize, _count, _seed) -> {
            return l(_builder, 16, 50.0f, 100.0f);
        });
    }

    private class_287 i(class_289 tessellator, float minSize, float maxSize, int count, long seed) {
        class_5820 class_5820Var = new class_5820(seed);
        RenderSystem.setShader(class_757::method_34539);
        class_287 class_287VarMethod_60827 = tessellator.method_60827(class_293.class_5596.field_27382, class_290.field_1592);
        for (int i = 0; i < count; i++) {
            float fMethod_43057 = (class_5820Var.method_43057() * 2.0f) - 1.0f;
            float fMethod_43058 = (class_5820Var.method_43057() * 2.0f) - 1.0f;
            float fMethod_43059 = (class_5820Var.method_43057() * 2.0f) - 1.0f;
            float fM = m(minSize, maxSize, class_5820Var);
            float f = (fMethod_43057 * fMethod_43057) + (fMethod_43058 * fMethod_43058) + (fMethod_43059 * fMethod_43059);
            if (f < 1.0f && f > 0.001f) {
                float fSqrt = 1.0f / ((float) Math.sqrt(f));
                float f2 = fMethod_43057 * fSqrt;
                float f3 = f2 * 100.0f;
                float f4 = fMethod_43058 * fSqrt;
                float f5 = f4 * 100.0f;
                float f6 = fMethod_43059 * fSqrt;
                float f7 = f6 * 100.0f;
                float fAtan2 = (float) Math.atan2(f2, f6);
                float fSin = (float) Math.sin(fAtan2);
                float fCos = (float) Math.cos(fAtan2);
                float fAtan3 = (float) Math.atan2((float) Math.sqrt((f2 * f2) + (f6 * f6)), f4);
                float fSin2 = (float) Math.sin(fAtan3);
                float fCos2 = (float) Math.cos(fAtan3);
                float fMethod_430510 = class_5820Var.method_43057() * 3.1415927f * 2.0f;
                float fSin3 = (float) Math.sin(fMethod_430510);
                float fCos3 = (float) Math.cos(fMethod_430510);
                for (int i2 = 0; i2 < 4; i2++) {
                    float f8 = ((i2 & 2) - 1) * fM;
                    float f9 = (((i2 + 1) & 2) - 1) * fM;
                    float f10 = (f8 * fCos3) - (f9 * fSin3);
                    float f11 = (f9 * fCos3) + (f8 * fSin3);
                    float f12 = f10 * fSin2;
                    float f13 = (-f10) * fCos2;
                    class_287VarMethod_60827.method_22912(f3 + ((f13 * fSin) - (f11 * fCos)), f5 + f12, f7 + (f11 * fSin) + (f13 * fCos));
                }
            }
        }
        return class_287VarMethod_60827;
    }

    private void a() {
        if (this.r) {
            return;
        }
        e();
        class_5820 class_5820Var = new class_5820(131L);
        this.n = new Vector3f(class_5820Var.method_43057(), class_5820Var.method_43057(), class_5820Var.method_43057());
        this.o = new Vector3f(class_5820Var.method_43057(), class_5820Var.method_43057(), class_5820Var.method_43057());
        this.p = new Vector3f(class_5820Var.method_43057(), class_5820Var.method_43057(), class_5820Var.method_43057());
        this.q = new Vector3f(class_5820Var.method_43057(), class_5820Var.method_43057(), class_5820Var.method_43057());
        this.n.normalize();
        this.o.normalize();
        this.p.normalize();
        this.q.normalize();
        this.r = true;
    }

    private void c(class_1937 world, float tickDelta, class_4587 inputMatrices, Matrix4f positionMatrix, Matrix4f projectionMatrix) {
        f fVar = f.TC;
        if (fVar == null || !fVar.bb()) {
            return;
        }
        a();
        class_4587 class_4587Var = inputMatrices;
        if (class_4587Var == null) {
            class_4587Var = new class_4587();
            class_4587Var.method_34425(positionMatrix);
        }
        float fMethod_8532 = ((world.method_8532() + tickDelta) % 360000.0f) * 1.7453292E-5f;
        float f = fMethod_8532 * 2.0f;
        float f2 = fMethod_8532 * 3.0f;
        class_758.method_3212();
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.blendFunc(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
        float f3 = 1.0f - e.e;
        float f4 = f3 * 0.2f;
        float f5 = f3 * 0.6f;
        Color colorA = fVar.TD.a();
        Color colorA2 = fVar.TE.a();
        Color colorA3 = fVar.TF.a();
        Color colorA4 = fVar.TG.a();
        Color colorA5 = fVar.TH.a();
        Color colorA6 = fVar.TI.a();
        Color colorA7 = fVar.TJ.a();
        if (f3 > 0.0f) {
            class_4587Var.method_22903();
            class_4587Var.method_22907(new Quaternionf().rotationXYZ(0.0f, fMethod_8532, 0.0f));
            RenderSystem.setShaderTexture(0, c);
            d(class_4587Var, projectionMatrix, this.h, class_290.field_1585, colorA.getRed() / 255.0f, colorA.getGreen() / 255.0f, colorA.getBlue() / 255.0f, 0.7f * f3);
            class_4587Var.method_22909();
            class_4587Var.method_22903();
            class_4587Var.method_22907(new Quaternionf().rotationXYZ(0.0f, -fMethod_8532, 0.0f));
            RenderSystem.setShaderTexture(0, f93a);
            d(class_4587Var, projectionMatrix, this.f, class_290.field_1585, colorA2.getRed() / 255.0f, colorA2.getGreen() / 255.0f, colorA2.getBlue() / 255.0f, f4);
            class_4587Var.method_22909();
            class_4587Var.method_22903();
            class_4587Var.method_22907(new Quaternionf().rotationXYZ(0.0f, f, 0.0f));
            RenderSystem.setShaderTexture(0, b);
            d(class_4587Var, projectionMatrix, this.g, class_290.field_1585, colorA3.getRed() / 255.0f, colorA3.getGreen() / 255.0f, colorA3.getBlue() / 255.0f, f4);
            class_4587Var.method_22909();
            if (fVar.TK.u()) {
                RenderSystem.setShaderTexture(0, d);
                class_4587Var.method_22903();
                class_4587Var.method_22907(new Quaternionf().setAngleAxis(fMethod_8532, this.p.x, this.p.y, this.p.z));
                d(class_4587Var, projectionMatrix, this.k, class_290.field_1585, colorA4.getRed() / 255.0f, colorA4.getGreen() / 255.0f, colorA4.getBlue() / 255.0f, f5);
                class_4587Var.method_22909();
                class_4587Var.method_22903();
                class_4587Var.method_22907(new Quaternionf().setAngleAxis(f, this.q.x, this.q.y, this.q.z));
                d(class_4587Var, projectionMatrix, this.l, class_290.field_1585, colorA5.getRed() / 255.0f, colorA5.getGreen() / 255.0f, colorA5.getBlue() / 255.0f, f5);
                class_4587Var.method_22909();
            }
        }
        float f6 = e.d - 1.0f;
        if (f6 > 0.0f) {
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            RenderSystem.setShaderTexture(0, e);
            d(class_4587Var, projectionMatrix, this.m, class_290.field_1585, e.f94a, e.b, e.c, f6);
        }
        if (f3 > 0.0f && fVar.TK.u()) {
            class_4587Var.method_22903();
            class_4587Var.method_22907(new Quaternionf().setAngleAxis(f2, this.n.x, this.n.y, this.n.z));
            d(class_4587Var, projectionMatrix, this.i, class_290.field_1592, colorA6.getRed() / 255.0f, colorA6.getGreen() / 255.0f, colorA6.getBlue() / 255.0f, f5);
            class_4587Var.method_22909();
            class_4587Var.method_22903();
            class_4587Var.method_22907(new Quaternionf().setAngleAxis(f, this.o.x, this.o.y, this.o.z));
            d(class_4587Var, projectionMatrix, this.j, class_290.field_1592, colorA7.getRed() / 255.0f, colorA7.getGreen() / 255.0f, colorA7.getBlue() / 255.0f, f5);
            class_4587Var.method_22909();
        }
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private class_287 j(class_289 tessellator, float minSize, float maxSize, int count, long seed) {
        class_5820 class_5820Var = new class_5820(seed);
        RenderSystem.setShader(class_757::method_34542);
        class_287 class_287VarMethod_60827 = tessellator.method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        for (int i = 0; i < count; i++) {
            float fMethod_43057 = (class_5820Var.method_43057() * 2.0f) - 1.0f;
            float fMethod_43058 = (class_5820Var.method_43057() * 2.0f) - 1.0f;
            float fMethod_43059 = (class_5820Var.method_43057() * 2.0f) - 1.0f;
            float fM = m(minSize, maxSize, class_5820Var);
            float f = (fMethod_43057 * fMethod_43057) + (fMethod_43058 * fMethod_43058) + (fMethod_43059 * fMethod_43059);
            if (f < 1.0f && f > 0.001f) {
                float fSqrt = 1.0f / ((float) Math.sqrt(f));
                float f2 = fMethod_43057 * fSqrt;
                float f3 = f2 * 100.0f;
                float f4 = fMethod_43058 * fSqrt;
                float f5 = f4 * 100.0f;
                float f6 = fMethod_43059 * fSqrt;
                float f7 = f6 * 100.0f;
                float fAtan2 = (float) Math.atan2(f2, f6);
                float fSin = (float) Math.sin(fAtan2);
                float fCos = (float) Math.cos(fAtan2);
                float fAtan3 = (float) Math.atan2((float) Math.sqrt((f2 * f2) + (f6 * f6)), f4);
                float fSin2 = (float) Math.sin(fAtan3);
                float fCos2 = (float) Math.cos(fAtan3);
                float fMethod_430510 = class_5820Var.method_43057() * 3.1415927f * 2.0f;
                float fSin3 = (float) Math.sin(fMethod_430510);
                float fCos3 = (float) Math.cos(fMethod_430510);
                float fMethod_43048 = class_5820Var.method_43048(4) / 4.0f;
                for (int i2 = 0; i2 < 4; i2++) {
                    float f8 = ((i2 & 2) - 1) * fM;
                    float f9 = (((i2 + 1) & 2) - 1) * fM;
                    float f10 = (f8 * fCos3) - (f9 * fSin3);
                    float f11 = (f9 * fCos3) + (f8 * fSin3);
                    float f12 = f10 * fSin2;
                    float f13 = (-f10) * fCos2;
                    class_287VarMethod_60827.method_22912(f3 + ((f13 * fSin) - (f11 * fCos)), f5 + f12, f7 + (f11 * fSin) + (f13 * fCos)).method_22913((i2 >> 1) & 1, ((((i2 + 1) >> 1) & 1) / 4.0f) + fMethod_43048);
                }
            }
        }
        return class_287VarMethod_60827;
    }

    private static native Object p(char c2);
}
