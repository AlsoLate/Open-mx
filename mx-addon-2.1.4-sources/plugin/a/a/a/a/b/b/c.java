package a.a.a.a.b.b;

import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.C0173n;
import a.a.a.b.a.a.i.EnumC0161b;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Stack;
import java.util.function.BiConsumer;
import java.util.function.DoubleFunction;
import javax.imageio.ImageIO;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_757;
import net.minecraft.class_9801;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/c.class */
public class c implements a.a.a.a.b.a {
    public static HashMap dw;
    private static final float[] du = null;
    public static HashMap dx;
    static final Stack dy = null;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public static a.a.a.a.b.b.a.d f0do;
    private static int dq;
    private static a.a.a.a.b.b.a.a dp;
    private static float ds;
    private static final HashMap dk = null;
    private static boolean dv;
    public static a.a.a.a.b.b.a.b dl;
    private static float dr;
    public static a.a.a.a.b.b.a.e dn;
    public static a.a.a.a.b.b.a.c dm;
    private static final float[] dt = null;
    public static boolean $skidonion$557552055;

    public static void dQ(class_4587 matrices, float cx, float cy, float r, Color c) {
        dR(matrices, cx, cy, r, c, 1.25f, 64);
    }

    public static boolean em() {
        C0170k c0170kLH = C0170k.lH();
        return eP() || (c0170kLH != null && c0170kLH.mc() && ((Bh.field_1755 instanceof a.a.a.b.c.i) || c0170kLH.mD > 0.001d));
    }

    public static Color eF(int speed, int index, float saturation, float brightness, float opacity) {
        Color color = new Color(Color.HSBtoRGB(((int) (((System.currentTimeMillis() / ((long) speed)) + ((long) index)) % 360)) / 360.0f, saturation, brightness));
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (opacity * 255.0f))));
    }

    public static void eK(class_4587 matrices, float x, float y, float width, float height, float alpha, Color c1, Color c2, Color c3, Color c4) {
        eL(matrices, x, y, width, height, C0173n.rD.rH.P(), alpha, c1, c2, c3, c4);
    }

    public static void dI(class_4587 matrices, float x, float y, float width, float height, Color c) {
        dH(matrices, x, y, width, height, c.getRGB());
    }

    public static void fk() {
        dy.pop();
        if (dy.empty()) {
            fi();
        } else {
            p pVar = (p) dy.peek();
            fh(pVar.F, pVar.G, pVar.H, pVar.I);
        }
    }

    public static void dD(class_4587 matrices, float x1, float y1, float x2, float y2, Color startColor, Color endColor) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y1, 0.0f).method_39415(startColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x2, y1, 0.0f).method_39415(startColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x2, y2, 0.0f).method_39415(endColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y2, 0.0f).method_39415(endColor.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static void fn(class_287 bb) {
        class_9801 class_9801VarMethod_60794 = bb.method_60794();
        if (class_9801VarMethod_60794 != null) {
            class_286.method_43433(class_9801VarMethod_60794);
        }
    }

    public static void ep() {
        if (dq <= 0) {
            return;
        }
        try {
            dp.w();
            int i = dq;
        } finally {
            dq--;
            dr = dt[dq];
            ds = du[dq];
        }
    }

    public static void dY(class_4587 matrices, float x, float y, float width, float height, float radius, int seg, float speed, int alpha) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        float fMin = Math.min(radius, Math.min(width, height) / 2.0f);
        float f = x + fMin;
        float f2 = y + fMin;
        float f3 = (x + width) - fMin;
        float f4 = (y + height) - fMin;
        double dCurrentTimeMillis = (System.currentTimeMillis() % ((long) (1000.0f / Math.max(0.001f, speed)))) / ((double) (1000.0f / Math.max(0.001f, speed)));
        for (int i = 0; i <= seg; i++) {
            double d = (-1.5707963267948966d) + ((((double) i) * 1.5707963267948966d) / ((double) seg));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) f3) + (Math.cos(d) * ((double) fMin))), (float) (((double) f2) + (Math.sin(d) * ((double) fMin))), 0.0f).method_39415((alpha << 24) | (Color.HSBtoRGB(((float) (((d + 6.283185307179586d) / 6.283185307179586d) + dCurrentTimeMillis)) % 1.0f, 1.0f, 1.0f) & 16777215));
        }
        for (int i2 = 0; i2 <= seg; i2++) {
            double d2 = 0.0d + ((((double) i2) * 1.5707963267948966d) / ((double) seg));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) f3) + (Math.cos(d2) * ((double) fMin))), (float) (((double) f4) + (Math.sin(d2) * ((double) fMin))), 0.0f).method_39415((alpha << 24) | (Color.HSBtoRGB(((float) (((d2 + 6.283185307179586d) / 6.283185307179586d) + dCurrentTimeMillis)) % 1.0f, 1.0f, 1.0f) & 16777215));
        }
        for (int i3 = 0; i3 <= seg; i3++) {
            double d3 = 1.5707963267948966d + ((((double) i3) * 1.5707963267948966d) / ((double) seg));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) f) + (Math.cos(d3) * ((double) fMin))), (float) (((double) f4) + (Math.sin(d3) * ((double) fMin))), 0.0f).method_39415((alpha << 24) | (Color.HSBtoRGB(((float) (((d3 + 6.283185307179586d) / 6.283185307179586d) + dCurrentTimeMillis)) % 1.0f, 1.0f, 1.0f) & 16777215));
        }
        for (int i4 = 0; i4 <= seg; i4++) {
            double d4 = 3.141592653589793d + ((((double) i4) * 1.5707963267948966d) / ((double) seg));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) f) + (Math.cos(d4) * ((double) fMin))), (float) (((double) f2) + (Math.sin(d4) * ((double) fMin))), 0.0f).method_39415((alpha << 24) | (Color.HSBtoRGB(((float) (((d4 + 6.283185307179586d) / 6.283185307179586d) + dCurrentTimeMillis)) % 1.0f, 1.0f, 1.0f) & 16777215));
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        float fMax = Math.max(0.5f, fMin - 1.2f);
        for (int i5 = 0; i5 <= seg; i5++) {
            double d5 = (-1.5707963267948966d) + ((((double) i5) * 1.5707963267948966d) / ((double) seg));
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) (((double) f3) + (Math.cos(d5) * ((double) fMax))), (float) (((double) f2) + (Math.sin(d5) * ((double) fMax))), 0.0f).method_39415((alpha << 24) | (Color.HSBtoRGB(((float) (((d5 + 6.283185307179586d) / 6.283185307179586d) + dCurrentTimeMillis)) % 1.0f, 1.0f, 1.0f) & 16777215));
        }
        for (int i6 = 0; i6 <= seg; i6++) {
            double d6 = 0.0d + ((((double) i6) * 1.5707963267948966d) / ((double) seg));
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) (((double) f3) + (Math.cos(d6) * ((double) fMax))), (float) (((double) f4) + (Math.sin(d6) * ((double) fMax))), 0.0f).method_39415((alpha << 24) | (Color.HSBtoRGB(((float) (((d6 + 6.283185307179586d) / 6.283185307179586d) + dCurrentTimeMillis)) % 1.0f, 1.0f, 1.0f) & 16777215));
        }
        for (int i7 = 0; i7 <= seg; i7++) {
            double d7 = 1.5707963267948966d + ((((double) i7) * 1.5707963267948966d) / ((double) seg));
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) (((double) f) + (Math.cos(d7) * ((double) fMax))), (float) (((double) f4) + (Math.sin(d7) * ((double) fMax))), 0.0f).method_39415((alpha << 24) | (Color.HSBtoRGB(((float) (((d7 + 6.283185307179586d) / 6.283185307179586d) + dCurrentTimeMillis)) % 1.0f, 1.0f, 1.0f) & 16777215));
        }
        for (int i8 = 0; i8 <= seg; i8++) {
            double d8 = 3.141592653589793d + ((((double) i8) * 1.5707963267948966d) / ((double) seg));
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) (((double) f) + (Math.cos(d8) * ((double) fMax))), (float) (((double) f2) + (Math.sin(d8) * ((double) fMax))), 0.0f).method_39415((alpha << 24) | (Color.HSBtoRGB(((float) (((d8 + 6.283185307179586d) / 6.283185307179586d) + dCurrentTimeMillis)) % 1.0f, 1.0f, 1.0f) & 16777215));
        }
        class_286.method_43433(class_287VarMethod_60828.method_60800());
        RenderSystem.disableBlend();
    }

    private static void ej(class_287 buffer, Matrix4f matrix, float x1, float y1, float x2, float y2, int color) {
        buffer.method_22918(matrix, x1, y2, 0.0f).method_39415(color);
        buffer.method_22918(matrix, x2, y2, 0.0f).method_39415(color);
        buffer.method_22918(matrix, x2, y1, 0.0f).method_39415(color);
        buffer.method_22918(matrix, x1, y1, 0.0f).method_39415(color);
    }

    public static void fb(class_4587 matrices, double x0, double y0, double width, double height, float u, float v, double regionWidth, double regionHeight, double textureWidth, double textureHeight) {
        double d = x0 + width;
        double d2 = y0 + height;
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.setShader(class_757::method_34542);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) x0, (float) d2, (float) 0.0d).method_22913(u / ((float) textureWidth), (v + ((float) regionHeight)) / ((float) textureHeight));
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) 0.0d).method_22913((u + ((float) regionWidth)) / ((float) textureWidth), (v + ((float) regionHeight)) / ((float) textureHeight));
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) y0, (float) 0.0d).method_22913((u + ((float) regionWidth)) / ((float) textureWidth), v / ((float) textureHeight));
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) x0, (float) y0, (float) 0.0d).method_22913(u / ((float) textureWidth), (v + 0.0f) / ((float) textureHeight));
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    public static void eq() {
        if (dp == null || dq != 0) {
            return;
        }
        dp.F();
    }

    public static void el() {
        dq = 0;
        dr = 1.0f;
        ds = 1.0f;
        if (dp != null) {
            dp.u();
        }
    }

    public static void fj(class_4587 stack, float x, float y, float x1, float y1, double animation_factor) {
        float fB = (float) (((double) (y + y1)) * (1.0d - b(animation_factor, 0.0d, 1.002500057220459d)));
        float f = y + fB;
        float f2 = x1;
        float f3 = y1 - fB;
        if (f2 < x) {
            f2 = x;
        }
        if (f3 < f) {
            f3 = f;
        }
        fg(stack, new p(x, f, f2, f3));
    }

    public static Color eC(int speed, int index) {
        int iCurrentTimeMillis = ((int) (((System.currentTimeMillis() / ((long) speed)) + ((long) index)) % 360)) % 360;
        return Color.getHSBColor(((double) ((float) (((double) iCurrentTimeMillis) / 360.0d))) < 0.5d ? -((float) (((double) iCurrentTimeMillis) / 360.0d)) : (float) (((double) iCurrentTimeMillis) / 360.0d), 0.5f, 1.0f);
    }

    public static void ed(class_4587 matrices, float x, float y, float width, float height, float radius, float blurRadius, Color color, float offsetX, float offsetY) {
        if (width <= 0.0f || height <= 0.0f || color.getAlpha() <= 0) {
            return;
        }
        int iMax = Math.max(1, Math.round(blurRadius));
        float f = iMax * 2.0f;
        int iRound = Math.round(width);
        int iRound2 = Math.round(height);
        int iRound3 = (((((iRound * 31) + iRound2) * 31) + Math.round(radius * 2.0f)) * 31) + iMax;
        a aVar = (a) dk.get(Integer.valueOf(iRound3));
        if (aVar == null) {
            if (dk.size() > 64) {
                dk.clear();
            }
            dk.put(Integer.valueOf(iRound3), new a(ee(iRound, iRound2, radius, iMax, f)));
            return;
        }
        float f2 = iRound + (f * 2.0f);
        float f3 = iRound2 + (f * 2.0f);
        fl();
        RenderSystem.setShaderColor(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
        aVar.a();
        fb(matrices, (x + offsetX) - f, (y + offsetY) - f, f2, f3, 0.0f, 0.0f, f2, f3, f2, f3);
        fm();
    }

    public static boolean eP() {
        return C0173n.rD != null && (C0173n.rD.rE.aq(EnumC0161b.av) || ((Bh.field_1755 instanceof a.a.a.b.c.i) && C0170k.lH() != null && C0170k.lH().mc()));
    }

    public static void fo(a.a.a.a.b.c.g i, BufferedImage bi) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ImageIO.write(bi, (String) fD((char) 125501440), byteArrayOutputStream);
            fp(i, byteArrayOutputStream.toByteArray());
        } catch (Exception e) {
        }
    }

    public static void ex(class_4587 matrices, float width, float height, float opacity) {
        fl();
        try {
            eA(matrices, 0.0f, 0.0f, width, height, i.a(i.m, opacity), i.a(new Color(5, 8, 16, 105), opacity));
            float fNanoTime = ((System.nanoTime() % 120000000000L) / 1.2E11f) * 6.2831855f;
            ey(matrices, width * (0.28f + (0.08f * ((float) Math.sin(fNanoTime)))), height * 0.23f, width * 0.47f, height * 0.72f, new Color(140, 165, 225, Math.round(13.0f * opacity)));
            ey(matrices, width * 0.8f, height * (0.58f + (0.05f * ((float) Math.cos(fNanoTime)))), width * 0.36f, height * 0.64f, new Color(125, 115, 195, Math.round(9.0f * opacity)));
        } finally {
            fm();
        }
    }

    private static void dW(class_287 buffer, Matrix4f m, float ocx, float ocy, float or, float icx, float icy, float ir, double startAngle, double endAngle, int segments, int argb) {
        for (int i = 0; i < segments; i++) {
            double d = startAngle + (((endAngle - startAngle) * ((double) i)) / ((double) segments));
            double d2 = startAngle + (((endAngle - startAngle) * ((double) (i + 1))) / ((double) segments));
            float fCos = (float) (((double) ocx) + (Math.cos(d) * ((double) or)));
            float fSin = (float) (((double) ocy) + (Math.sin(d) * ((double) or)));
            float fCos2 = (float) (((double) ocx) + (Math.cos(d2) * ((double) or)));
            float fSin2 = (float) (((double) ocy) + (Math.sin(d2) * ((double) or)));
            float fCos3 = (float) (((double) icx) + (Math.cos(d) * ((double) ir)));
            float fSin3 = (float) (((double) icy) + (Math.sin(d) * ((double) ir)));
            float fCos4 = (float) (((double) icx) + (Math.cos(d2) * ((double) ir)));
            float fSin4 = (float) (((double) icy) + (Math.sin(d2) * ((double) ir)));
            buffer.method_22918(m, fCos, fSin, 0.0f).method_39415(argb);
            buffer.method_22918(m, fCos2, fSin2, 0.0f).method_39415(argb);
            buffer.method_22918(m, fCos4, fSin4, 0.0f).method_39415(argb);
            buffer.method_22918(m, fCos, fSin, 0.0f).method_39415(argb);
            buffer.method_22918(m, fCos4, fSin4, 0.0f).method_39415(argb);
            buffer.method_22918(m, fCos3, fSin3, 0.0f).method_39415(argb);
        }
    }

    public static void fy(Matrix4f matrix, float cr, float cg, float cb, float ca, double fromX, double fromY, double toX, double toY, double radius, double samples) {
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        double[][] dArr = {new double[]{toX - radius, toY - radius, radius}, new double[]{toX - radius, fromY + radius, radius}, new double[]{fromX + radius, fromY + radius, radius}, new double[]{fromX + radius, toY - radius, radius}};
        for (int i = 0; i < 4; i++) {
            double[] dArr2 = dArr[i];
            double d = dArr2[2];
            double d2 = ((double) i) * 90.0d;
            while (true) {
                double d3 = d2;
                if (d3 < 90.0d + (((double) i) * 90.0d)) {
                    float radians = (float) Math.toRadians(d3);
                    class_287VarMethod_60827.method_22918(matrix, ((float) dArr2[0]) + ((float) (Math.sin(radians) * d)), ((float) dArr2[1]) + ((float) (Math.cos(radians) * d)), 0.0f).method_22915(cr, cg, cb, ca);
                    d2 = d3 + (90.0d / samples);
                }
            }
            float radians2 = (float) Math.toRadians(90.0d + (((double) i) * 90.0d));
            class_287VarMethod_60827.method_22918(matrix, ((float) dArr2[0]) + ((float) (Math.sin(radians2) * d)), ((float) dArr2[1]) + ((float) (Math.cos(radians2) * d)), 0.0f).method_22915(cr, cg, cb, ca);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    public static native double h(double oldValue, double newValue, double interpolationValue);

    public static class_287 eZ(class_4587 matrices, float x, float y, float width, float height) {
        fl();
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1592);
        ff(class_287VarMethod_60827, matrix4fMethod_23761, x, y, x + width, y + height);
        return class_287VarMethod_60827;
    }

    public static void dC(class_4587 matrices, float x1, float y1, float x2, float y2, int startColor, int endColor) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y1, 0.0f).method_39415(startColor);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y2, 0.0f).method_39415(startColor);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x2, y2, 0.0f).method_39415(endColor);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x2, y1, 0.0f).method_39415(endColor);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static native double b(double num, double min, double max);

    public static void fg(class_4587 stack, p r1) {
        Matrix4f matrix4fMethod_23761 = stack.method_23760().method_23761();
        Vector4f vector4f = new Vector4f(r1.F, r1.G, 0.0f, 1.0f);
        Vector4f vector4f2 = new Vector4f(r1.H, r1.I, 0.0f, 1.0f);
        vector4f.mulTranspose(matrix4fMethod_23761);
        vector4f2.mulTranspose(matrix4fMethod_23761);
        p pVar = new p(vector4f.x(), vector4f.y(), vector4f2.x(), vector4f2.y());
        if (dy.empty()) {
            dy.push(pVar);
            fh(pVar.F, pVar.G, pVar.H, pVar.I);
            return;
        }
        p pVar2 = (p) dy.peek();
        float f = pVar2.F;
        float f2 = pVar2.G;
        float f3 = pVar2.H;
        float f4 = pVar2.I;
        float fMethod_15363 = class_3532.method_15363(pVar.F, f, f3);
        float fMethod_15364 = class_3532.method_15363(pVar.G, f2, f4);
        float fMethod_15365 = class_3532.method_15363(pVar.H, fMethod_15363, f3);
        float fMethod_15366 = class_3532.method_15363(pVar.I, fMethod_15364, f4);
        dy.push(new p(fMethod_15363, fMethod_15364, fMethod_15365, fMethod_15366));
        fh(fMethod_15363, fMethod_15364, fMethod_15365, fMethod_15366);
    }

    public static Color eE(Color color) {
        float[] fArrRGBtoHSB = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), (float[]) null);
        return new Color(Color.HSBtoRGB(fArrRGBtoHSB[0] - 0.84f, fArrRGBtoHSB[1], fArrRGBtoHSB[2]));
    }

    private static void fp(a.a.a.a.b.c.g i, byte[] content) {
        try {
            ByteBuffer byteBufferPut = BufferUtils.createByteBuffer(content.length).put(content);
            byteBufferPut.flip();
            class_1043 class_1043Var = new class_1043(class_1011.method_4324(byteBufferPut));
            Bh.execute(() -> {
                Bh.method_1531().method_4616(i.b(), class_1043Var);
            });
        } catch (Exception e) {
        }
    }

    public static void ew(class_4587 matrices, float x, float y, float width, float height, float radius, float alpha, float blurStrength, float refraction, float borderThickness, float highlightStrength, Color tint) {
        if (width <= 0.0f || height <= 0.0f || alpha <= 0.0f || dr * ds <= 0.001f) {
            return;
        }
        if (f0do == null || !f0do.x()) {
            dZ(matrices, x, y, width, height, Math.min(radius, Math.min(width, height) * 0.5f), i.a(tint, dr * ds));
            return;
        }
        class_5944 shader = RenderSystem.getShader();
        float[] shaderColor = RenderSystem.getShaderColor();
        float f = shaderColor[0];
        float f2 = shaderColor[1];
        float f3 = shaderColor[2];
        float f4 = shaderColor[3];
        boolean zGlIsEnabled = GL11.glIsEnabled(2929);
        boolean zGlIsEnabled2 = GL11.glIsEnabled(2884);
        boolean zGlGetBoolean = GL11.glGetBoolean(2930);
        int iGlGetInteger = GL11.glGetInteger(35725);
        int shaderTexture = RenderSystem.getShaderTexture(0);
        int iGlGetInteger2 = GL11.glGetInteger(34016);
        RenderSystem.activeTexture(33984);
        int iGlGetInteger3 = GL11.glGetInteger(32873);
        boolean zGlIsEnabled3 = GL11.glIsEnabled(3042);
        int iGlGetInteger4 = GL11.glGetInteger(32969);
        int iGlGetInteger5 = GL11.glGetInteger(32968);
        int iGlGetInteger6 = GL11.glGetInteger(32971);
        int iGlGetInteger7 = GL11.glGetInteger(32970);
        int iGlGetInteger8 = GL11.glGetInteger(32777);
        int iGlGetInteger9 = GL11.glGetInteger(34877);
        try {
            GL20.glBlendEquationSeparate(32774, 32774);
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            f0do.ah(matrices, x, y, width, height, radius, alpha, blurStrength, refraction, borderThickness, highlightStrength, tint, dp);
            f0do.ai(dr * ds);
            class_287 class_287VarEZ = eZ(matrices, x - 12.0f, y - 12.0f, width + (12.0f * 2.0f), height + (12.0f * 2.0f));
            f0do.aj();
            class_286.method_43433(class_287VarEZ.method_60800());
        } finally {
            fm();
            RenderSystem.depthMask(zGlGetBoolean);
            if (zGlIsEnabled) {
                RenderSystem.enableDepthTest();
            } else {
                RenderSystem.disableDepthTest();
            }
            if (zGlIsEnabled2) {
                RenderSystem.enableCull();
            } else {
                RenderSystem.disableCull();
            }
            RenderSystem.setShaderTexture(0, shaderTexture);
            RenderSystem.activeTexture(33984);
            RenderSystem.bindTexture(iGlGetInteger3);
            RenderSystem.activeTexture(iGlGetInteger2);
            RenderSystem.blendFuncSeparate(iGlGetInteger4, iGlGetInteger5, iGlGetInteger6, iGlGetInteger7);
            GL20.glBlendEquationSeparate(iGlGetInteger8, iGlGetInteger9);
            if (zGlIsEnabled3) {
                RenderSystem.enableBlend();
            } else {
                RenderSystem.disableBlend();
            }
            GL20.glUseProgram(iGlGetInteger);
            RenderSystem.setShader(() -> {
                return shader;
            });
            RenderSystem.setShaderColor(f, f2, f3, f4);
        }
    }

    public static void dF(class_4587 matrices, float x, float y, float x1, float y1, int color) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(color);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y1, 0.0f).method_39415(color);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static void ec(class_4587 matrices, float x, float y, float width, float height, float radius, float blurRadius, Color color) {
        ed(matrices, x, y, width, height, radius, blurRadius, color, 0.0f, 3.0f);
    }

    public static void eJ(class_4587 matrices, float x, float y, float width, float height, float radius, float alpha) {
        class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
        dm.a(x, y, width, height, radius, alpha);
        dm.c();
        class_286.method_43433(class_287VarEZ.method_60800());
        fm();
    }

    private static BufferedImage ee(int width, int height, float radius, int blur, float pad) {
        BufferedImage bufferedImage = new BufferedImage(Math.max(1, (int) (width + (pad * 2.0f))), Math.max(1, (int) (height + (pad * 2.0f))), 2);
        Graphics graphics = bufferedImage.getGraphics();
        graphics.setColor(new Color(-1));
        int iMin = (int) Math.min(radius, Math.min(width, height) / 2.0f);
        graphics.fillRoundRect((int) pad, (int) pad, Math.max(1, width), Math.max(1, height), iMin * 2, iMin * 2);
        graphics.dispose();
        return new j(blur).e(bufferedImage, null);
    }

    public static void dz(class_4587 matrixStack, float x, float y, Color color) {
        dG(matrixStack, x - 1.0f, y - 1.0f, 2.0f, 2.0f, color, Color.BLACK);
    }

    public static void dJ(class_332 drawContext, float x, float y, float width, float height, Color c) {
        dI(drawContext.method_51448(), x, y, width, height, c);
    }

    public static void ev(class_4587 matrices, float x, float y, float width, float height, float radius, float alpha, float blurStrength, float refraction, float borderThickness, float highlightStrength) {
        ew(matrices, x, y, width, height, radius, alpha, blurStrength, refraction, borderThickness, highlightStrength, i.f45a);
    }

    public static void eY(class_4587 matrices, float x, float y, float width, float height, float radius, Color c1, float blurStrenth, float blurOpacity) {
        class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
        dn.a(x, y, width, height, radius, c1, blurStrenth, blurOpacity);
        dn.b();
        class_286.method_43433(class_287VarEZ.method_60800());
        fm();
    }

    public static void eO(class_4587 matrices, float x, float y, float width, float height, float radius, float opacity) {
        class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
        dl.a(x, y, width, height, radius, 1.0f, opacity);
        dl.b();
        class_286.method_43433(class_287VarEZ.method_60800());
        fm();
    }

    public static void fm() {
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void fe(class_4587 matrices, float x, float y, float width, float height, int blurRadius, Color color1, Color color2, Color color3, Color color4) {
        if (C0173n.rD.rG.u()) {
            float f = width + (blurRadius * 2);
            float f2 = height + (blurRadius * 2);
            float f3 = x - blurRadius;
            float f4 = y - blurRadius;
            int i = (int) ((f * f2) + (f * blurRadius));
            if (dx.containsKey(Integer.valueOf(i))) {
                ((a) dx.get(Integer.valueOf(i))).a();
                fl();
                RenderSystem.blendFunc(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
                fc(matrices, f3, f4, f, f2, 0.0f, 0.0f, f, f2, f, f2, color1, color2, color3, color4);
                fm();
                return;
            }
            BufferedImage bufferedImage = new BufferedImage((int) f, (int) f2, 2);
            Graphics graphics = bufferedImage.getGraphics();
            graphics.setColor(new Color(-1));
            graphics.fillRect(blurRadius, blurRadius, (int) (f - (blurRadius * 2)), (int) (f2 - (blurRadius * 2)));
            graphics.dispose();
            BufferedImage bufferedImageE = new j(blurRadius).e(bufferedImage, null);
            BufferedImage bufferedImage2 = new BufferedImage(((int) f) + (blurRadius * 2), ((int) f2) + (blurRadius * 2), 2);
            Graphics graphics2 = bufferedImage2.getGraphics();
            graphics2.setColor(new Color(0));
            graphics2.fillRect(0, 0, ((int) f) + (blurRadius * 2), ((int) f2) + (blurRadius * 2));
            graphics2.dispose();
            BufferedImage bufferedImage3 = new BufferedImage((int) f, (int) f2, 2);
            Graphics graphics3 = bufferedImage3.getGraphics();
            graphics3.drawImage(bufferedImage2, -blurRadius, -blurRadius, (ImageObserver) null);
            graphics3.drawImage(bufferedImageE, 0, 0, (ImageObserver) null);
            graphics3.dispose();
            dx.put(Integer.valueOf(i), new a(bufferedImage3));
        }
    }

    public static void eT(class_4587 matrices, float x, float y, float width, float height, float radius, float blurStrenth, float blurOpacity, float animationFactor) {
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, animationFactor);
            return;
        }
        if (C0173n.rD.rE.aq(EnumC0161b.at)) {
            eY(matrices, x, y, width, height, radius, ft(Color.BLACK, C0173n.rD.rF.a(), animationFactor), blurStrenth * animationFactor, (float) h(1.0d, blurOpacity, animationFactor));
        } else {
            class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
            dl.a(x, y, width, height, radius, C0173n.rD.lF.P(), C0173n.rD.lF.P());
            dl.b();
            class_286.method_43433(class_287VarEZ.method_60800());
            fm();
        }
    }

    public static Color eG(Color cl1, Color cl2, double speed, double count) {
        int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / speed) + count) % 360.0d);
        return ft(cl1, cl2, ((iCurrentTimeMillis >= 180 ? 360 - iCurrentTimeMillis : iCurrentTimeMillis) * 2) / 360.0f);
    }

    public static void fh(double x, double y, double endX, double endY) {
        double dMax = Math.max(0.0d, endX - x);
        double dMax2 = Math.max(0.0d, endY - y);
        float fIntValue = ((Integer) Bh.field_1690.method_42474().method_41753()).intValue();
        RenderSystem.enableScissor((int) (x * ((double) fIntValue)), (int) ((((double) Bh.method_22683().method_4502()) - (y + dMax2)) * ((double) fIntValue)), (int) (dMax * ((double) fIntValue)), (int) (dMax2 * ((double) fIntValue)));
    }

    public static Color eI(Color color1, Color color2, float amount) {
        float fMin = Math.min(1.0f, Math.max(0.0f, amount));
        float[] fArrRGBtoHSB = Color.RGBtoHSB(color1.getRed(), color1.getGreen(), color1.getBlue(), (float[]) null);
        float[] fArrRGBtoHSB2 = Color.RGBtoHSB(color2.getRed(), color2.getGreen(), color2.getBlue(), (float[]) null);
        Color hSBColor = Color.getHSBColor(fq(fArrRGBtoHSB[0], fArrRGBtoHSB2[0], fMin), fq(fArrRGBtoHSB[1], fArrRGBtoHSB2[1], fMin), fq(fArrRGBtoHSB[2], fArrRGBtoHSB2[2], fMin));
        return new Color(hSBColor.getRed(), hSBColor.getGreen(), hSBColor.getBlue(), fr(color1.getAlpha(), color2.getAlpha(), fMin));
    }

    public static Color eH(int speed, int index, Color start, Color end, boolean trueColor) {
        int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / ((long) speed)) + ((long) index)) % 360);
        int i = (iCurrentTimeMillis >= 180 ? 360 - iCurrentTimeMillis : iCurrentTimeMillis) * 2;
        return trueColor ? eI(start, end, i / 360.0f) : ft(start, end, i / 360.0f);
    }

    public static int fv(int color_int, float opacity) {
        float fMin = Math.min(1.0f, Math.max(0.0f, opacity));
        Color color = new Color(color_int);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int) (color.getAlpha() * fMin)).getRGB();
    }

    public static void eU(class_4587 matrices, float x, float y, float width, float height, float radius, boolean hud) {
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, 1.0f);
            return;
        }
        class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
        dl.a(x, y, width, height, radius, C0173n.rD.lF.P(), C0173n.rD.lF.P());
        dl.b();
        class_286.method_43433(class_287VarEZ.method_60800());
        fm();
    }

    private static void eQ(class_4587 matrices, float x, float y, float width, float height, float radius, float factor) {
        C0173n c0173n = C0173n.rD;
        float fEt = et(ds * Math.clamp(factor, 0.0f, 1.0f));
        try {
            ew(matrices, x, y, width, height, radius, 0.18f * c0173n.lF.P() * (0.5f + c0173n.rL.P()), c0173n.rM.P() * 0.3f, 1.2f, c0173n.rJ.P(), c0173n.rG.u() ? 0.55f * (0.5f + c0173n.rK.P()) : 0.25f, ft(i.f45a, c0173n.rF.a(), Math.clamp(c0173n.rI.P() / 60.0f, 0.0f, 0.25f)));
        } finally {
            et(fEt);
        }
    }

    public static void ef(class_4587 matrices, float x, float y, float width, float height, Color color, Color outlineColor, boolean enableOutline, float outlineThickness) {
        eg(matrices, x, y, width, height, color, outlineColor, enableOutline, outlineThickness, true, true, true, true);
    }

    public static void dE(class_4587 matrices, float x1, float y1, float x2, float y2, int startColor, int endColor) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y1, 0.0f).method_39415(startColor);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x2, y1, 0.0f).method_39415(startColor);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x2, y2, 0.0f).method_39415(endColor);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y2, 0.0f).method_39415(endColor);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static Color fs(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), class_3532.method_15340(alpha, 0, avcodec.AV_CODEC_ID_SGA_VIDEO));
    }

    public static void dZ(class_4587 matrices, float x, float y, float width, float height, float radius, Color c) {
        if (radius <= 0.0f) {
            dI(matrices, x, y, width, height, c);
            return;
        }
        float fMin = Math.min(radius, Math.min(width, height) / 2.0f);
        dI(matrices, x + fMin, y, width - (2.0f * fMin), height, c);
        dI(matrices, x, y + fMin, fMin, height - (2.0f * fMin), c);
        dI(matrices, (x + width) - fMin, y + fMin, fMin, height - (2.0f * fMin), c);
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34540);
        float f = x + fMin;
        float f2 = y + fMin;
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_39415(c.getRGB());
        for (int i = 0; i <= 48; i++) {
            double d = 3.141592653589793d + ((((double) i) * 1.5707963267948966d) / ((double) 48));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) f) + (Math.cos(d) * ((double) fMin))), (float) (((double) f2) + (Math.sin(d) * ((double) fMin))), 0.0f).method_39415(c.getRGB());
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        float f3 = (x + width) - fMin;
        float f4 = y + fMin;
        class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        class_287VarMethod_60828.method_22918(matrix4fMethod_23761, f3, f4, 0.0f).method_39415(c.getRGB());
        for (int i2 = 0; i2 <= 48; i2++) {
            double d2 = 4.71238898038469d + ((((double) i2) * 1.5707963267948966d) / ((double) 48));
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) (((double) f3) + (Math.cos(d2) * ((double) fMin))), (float) (((double) f4) + (Math.sin(d2) * ((double) fMin))), 0.0f).method_39415(c.getRGB());
        }
        class_286.method_43433(class_287VarMethod_60828.method_60800());
        float f5 = (x + width) - fMin;
        float f6 = (y + height) - fMin;
        class_287 class_287VarMethod_60829 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        class_287VarMethod_60829.method_22918(matrix4fMethod_23761, f5, f6, 0.0f).method_39415(c.getRGB());
        for (int i3 = 0; i3 <= 48; i3++) {
            double d3 = 0.0d + ((((double) i3) * 1.5707963267948966d) / ((double) 48));
            class_287VarMethod_60829.method_22918(matrix4fMethod_23761, (float) (((double) f5) + (Math.cos(d3) * ((double) fMin))), (float) (((double) f6) + (Math.sin(d3) * ((double) fMin))), 0.0f).method_39415(c.getRGB());
        }
        class_286.method_43433(class_287VarMethod_60829.method_60800());
        float f7 = x + fMin;
        float f8 = (y + height) - fMin;
        class_287 class_287VarMethod_608210 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        class_287VarMethod_608210.method_22918(matrix4fMethod_23761, f7, f8, 0.0f).method_39415(c.getRGB());
        for (int i4 = 0; i4 <= 48; i4++) {
            double d4 = 1.5707963267948966d + ((((double) i4) * 1.5707963267948966d) / ((double) 48));
            class_287VarMethod_608210.method_22918(matrix4fMethod_23761, (float) (((double) f7) + (Math.cos(d4) * ((double) fMin))), (float) (((double) f8) + (Math.sin(d4) * ((double) fMin))), 0.0f).method_39415(c.getRGB());
        }
        class_286.method_43433(class_287VarMethod_608210.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void ek() {
        dl = new a.a.a.a.b.b.a.b();
        dm = new a.a.a.a.b.b.a.c();
        dn = new a.a.a.a.b.b.a.e();
        if (f0do == null) {
            f0do = new a.a.a.a.b.b.a.d();
        }
        if (dp == null) {
            dp = new a.a.a.a.b.b.a.a();
        }
        if (dv) {
            return;
        }
        dv = true;
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            if (dp != null) {
                dp.close();
            }
            if (f0do != null) {
                f0do.close();
            }
        });
    }

    public static native int fr(int oldValue, int newValue, double interpolationValue);

    public static void dV(class_4587 matrices, float x, float y, float width, float height, float radius, Color c, int seg, float thickness) {
        if (width <= 0.0f || height <= 0.0f || thickness <= 0.0f) {
            return;
        }
        int iMax = Math.max(seg, 12);
        int rgb = c.getRGB();
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        float fMin = Math.min(radius, Math.min(width, height) / 2.0f);
        float fMax = Math.max(0.0f, fMin - thickness);
        float f = x + fMin;
        float f2 = y + fMin;
        float f3 = (x + width) - fMin;
        float f4 = (y + height) - fMin;
        float f5 = x + thickness + fMax;
        float f6 = y + thickness + fMax;
        float f7 = ((x + width) - thickness) - fMax;
        float f8 = ((y + height) - thickness) - fMax;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27379, class_290.field_1576);
        dW(class_287VarMethod_60827, matrix4fMethod_23761, f, f2, fMin, f5, f6, fMax, 3.141592653589793d, 4.71238898038469d, iMax, rgb);
        dW(class_287VarMethod_60827, matrix4fMethod_23761, f3, f2, fMin, f7, f6, fMax, 4.71238898038469d, 6.283185307179586d, iMax, rgb);
        dW(class_287VarMethod_60827, matrix4fMethod_23761, f3, f4, fMin, f7, f8, fMax, 0.0d, 1.5707963267948966d, iMax, rgb);
        dW(class_287VarMethod_60827, matrix4fMethod_23761, f, f4, fMin, f5, f8, fMax, 1.5707963267948966d, 3.141592653589793d, iMax, rgb);
        dX(class_287VarMethod_60827, matrix4fMethod_23761, f, y, f3 - f, thickness, true, rgb);
        dX(class_287VarMethod_60827, matrix4fMethod_23761, f, (y + height) - thickness, f3 - f, thickness, true, rgb);
        dX(class_287VarMethod_60827, matrix4fMethod_23761, x, f2, f4 - f2, thickness, false, rgb);
        dX(class_287VarMethod_60827, matrix4fMethod_23761, (x + width) - thickness, f2, f4 - f2, thickness, false, rgb);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void fa(class_4587 matrices, float x, float y, float width, float height, int blurRadius, Color color) {
        if (C0173n.rD.rG.u()) {
            float f = width + (blurRadius * 2);
            float f2 = height + (blurRadius * 2);
            float f3 = x - blurRadius;
            float f4 = y - blurRadius;
            int i = (int) ((f * f2) + (f * blurRadius));
            if (dw.containsKey(Integer.valueOf(i))) {
                ((a) dw.get(Integer.valueOf(i))).a();
                fl();
                RenderSystem.setShaderColor(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
                fb(matrices, f3, f4, f, f2, 0.0f, 0.0f, f, f2, f, f2);
                fm();
                return;
            }
            BufferedImage bufferedImage = new BufferedImage((int) f, (int) f2, 2);
            Graphics graphics = bufferedImage.getGraphics();
            graphics.setColor(new Color(-1));
            graphics.fillRect(blurRadius, blurRadius, (int) (f - (blurRadius * 2)), (int) (f2 - (blurRadius * 2)));
            graphics.dispose();
            dw.put(Integer.valueOf(i), new a(new j(blurRadius).e(bufferedImage, null)));
        }
    }

    public static void dB(class_4587 matrices, float x1, float y1, float x2, float y2, Color startColor, Color endColor) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y1, 0.0f).method_39415(startColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y2, 0.0f).method_39415(startColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x2, y2, 0.0f).method_39415(endColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x2, y1, 0.0f).method_39415(endColor.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static void eh(class_4587 matrices, float x, float y, float width, float height, Color outlineColor, float outlineThickness) {
        ei(matrices, x, y, width, height, outlineColor, outlineThickness, true, true, true, true);
    }

    public static void dU(class_4587 matrices, float x, float y, float width, float height, float radius, Color c, int seg) {
        dV(matrices, x, y, width, height, radius, c, seg, 1.0f);
    }

    public static void eA(class_4587 matrices, float x, float y, float width, float height, Color startColor, Color endColor) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        fl();
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        RenderSystem.setShader(class_757::method_34540);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(startColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y + height, 0.0f).method_39415(endColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + width, y + height, 0.0f).method_39415(endColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + width, y, 0.0f).method_39415(startColor.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        fm();
    }

    public static void eL(class_4587 matrices, float x, float y, float width, float height, float radius, float alpha, Color c1, Color c2, Color c3, Color c4) {
        class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
        dm.b(x, y, width, height, radius, alpha, c1, c2, c3, c4);
        dm.c();
        class_286.method_43433(class_287VarEZ.method_60800());
        fm();
    }

    private static void dX(class_287 buffer, Matrix4f m, float x, float y, float len, float thickness, boolean horizontal, int argb) {
        if (len <= 0.0f || thickness <= 0.0f) {
            return;
        }
        float f = horizontal ? x + len : x + thickness;
        float f2 = horizontal ? y + thickness : y + len;
        buffer.method_22918(m, x, y, 0.0f).method_39415(argb);
        buffer.method_22918(m, f, y, 0.0f).method_39415(argb);
        buffer.method_22918(m, f, f2, 0.0f).method_39415(argb);
        buffer.method_22918(m, x, y, 0.0f).method_39415(argb);
        buffer.method_22918(m, f, f2, 0.0f).method_39415(argb);
        buffer.method_22918(m, x, f2, 0.0f).method_39415(argb);
    }

    public static native float fq(float oldValue, float newValue, double interpolationValue);

    public static void dR(class_4587 matrices, float cx, float cy, float r, Color c, float feather, int segments) {
        if (r <= 0.0f) {
            return;
        }
        float fMax = Math.max(0.0f, r - feather);
        int rgb = c.getRGB();
        int rgb2 = l.d(c, 0).getRGB();
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34540);
        if (fMax > 0.0f) {
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, cx, cy, 0.0f).method_39415(rgb);
            for (int i = 0; i <= segments; i++) {
                double d = (((double) i) * 6.283185307179586d) / ((double) segments);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) cx) + (Math.cos(d) * ((double) fMax))), (float) (((double) cy) + (Math.sin(d) * ((double) fMax))), 0.0f).method_39415(rgb);
            }
            class_286.method_43433(class_287VarMethod_60827.method_60800());
        }
        class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_27379, class_290.field_1576);
        for (int i2 = 0; i2 < segments; i2++) {
            double d2 = (((double) i2) * 6.283185307179586d) / ((double) segments);
            double d3 = (((double) (i2 + 1)) * 6.283185307179586d) / ((double) segments);
            float fCos = (float) (((double) cx) + (Math.cos(d2) * ((double) fMax)));
            float fSin = (float) (((double) cy) + (Math.sin(d2) * ((double) fMax)));
            float fCos2 = (float) (((double) cx) + (Math.cos(d3) * ((double) fMax)));
            float fSin2 = (float) (((double) cy) + (Math.sin(d3) * ((double) fMax)));
            float fCos3 = (float) (((double) cx) + (Math.cos(d2) * ((double) r)));
            float fSin3 = (float) (((double) cy) + (Math.sin(d2) * ((double) r)));
            float fCos4 = (float) (((double) cx) + (Math.cos(d3) * ((double) r)));
            float fSin4 = (float) (((double) cy) + (Math.sin(d3) * ((double) r)));
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, fCos, fSin, 0.0f).method_39415(rgb);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, fCos2, fSin2, 0.0f).method_39415(rgb);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, fCos4, fSin4, 0.0f).method_39415(rgb2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, fCos, fSin, 0.0f).method_39415(rgb);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, fCos4, fSin4, 0.0f).method_39415(rgb2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, fCos3, fSin3, 0.0f).method_39415(rgb2);
        }
        class_286.method_43433(class_287VarMethod_60828.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void ei(class_4587 matrices, float rectX, float rectY, float rectWidth, float rectHeight, Color color, float thickness, Boolean upSide, Boolean downSide, Boolean leftSide, Boolean rightSide) {
        float f = (rectX - 0.2f) - thickness;
        float f2 = (rectY - 0.2f) - thickness;
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        fl();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        int rgb = color.getRGB();
        float f3 = f + rectWidth + (2.0f * (0.2f + thickness));
        float f4 = f2 + rectHeight + (2.0f * (0.2f + thickness));
        if (upSide.booleanValue()) {
            ej(class_287VarMethod_60827, matrix4fMethod_23761, f + thickness, f2, f3 - thickness, f2 + thickness, rgb);
        }
        if (rightSide.booleanValue()) {
            ej(class_287VarMethod_60827, matrix4fMethod_23761, f3 - thickness, f2 + thickness, f3, f4 - thickness, rgb);
        }
        if (downSide.booleanValue()) {
            ej(class_287VarMethod_60827, matrix4fMethod_23761, f + thickness, f4 - thickness, f3 - thickness, f4, rgb);
        }
        if (leftSide.booleanValue()) {
            ej(class_287VarMethod_60827, matrix4fMethod_23761, f, f2 + thickness, f + thickness, f4 - thickness, rgb);
        }
        ej(class_287VarMethod_60827, matrix4fMethod_23761, f, f2, f + thickness, f2 + thickness, rgb);
        ej(class_287VarMethod_60827, matrix4fMethod_23761, f3 - thickness, f2, f3, f2 + thickness, rgb);
        ej(class_287VarMethod_60827, matrix4fMethod_23761, f3 - thickness, f4 - thickness, f3, f4, rgb);
        ej(class_287VarMethod_60827, matrix4fMethod_23761, f, f4 - thickness, f + thickness, f4, rgb);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        fm();
    }

    public static void eb(class_4587 matrices, float x, float y, float width, float height, float radius) {
    }

    public static void dH(class_4587 matrices, float x, float y, float width, float height, int c) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y + height, 0.0f).method_39415(c);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + width, y + height, 0.0f).method_39415(c);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + width, y, 0.0f).method_39415(c);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(c);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static native boolean dM(double mouseX, double mouseY, double x, double y, double width, double height);

    public static void eS(class_4587 matrices, float x, float y, float width, float height, float radius) {
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, 1.0f);
            return;
        }
        if (C0173n.rD.rE.aq(EnumC0161b.at)) {
            eX(matrices, x, y, width, height, radius, C0173n.rD.rF.a());
            return;
        }
        class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
        dl.a(x, y, width, height, radius, C0173n.rD.lF.P(), C0173n.rD.lF.P());
        dl.b();
        class_286.method_43433(class_287VarEZ.method_60800());
        fm();
    }

    public static void fl() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void dN(class_4587 matrices, float x, float y, float width, float height, int color) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        int iE = l.e(color, 20);
        RenderSystem.setShader(class_757::method_34540);
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        float f = x + (width / 2.0f);
        float f2 = y + (height / 2.0f);
        float f3 = x + width;
        float f4 = y + height;
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_39415(color);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, f2, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, y, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_39415(color);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, y, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f3, y, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f3, f2, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_39415(color);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, f2, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, f4, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f4, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_39415(color);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f3, f2, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f3, f4, 0.0f).method_39415(iE);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f4, 0.0f).method_39415(iE);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
        RenderSystem.enableCull();
    }

    public static void dO(class_4587 matrices, float cx, float cy, float r, Color c, int segments) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, cx, cy, 0.0f).method_39415(c.getRGB());
        for (int i = 0; i <= segments; i++) {
            double d = (((double) i) * 6.283185307179586d) / ((double) segments);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) cx) + (Math.cos(d) * ((double) r))), (float) (((double) cy) + (Math.sin(d) * ((double) r))), 0.0f).method_39415(c.getRGB());
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void eX(class_4587 matrices, float x, float y, float width, float height, float radius, Color c1) {
        eY(matrices, x, y, width, height, radius, c1, C0173n.rD.rM.P(), C0173n.rD.rL.P());
    }

    public static float es() {
        return ds;
    }

    public static float et(float opacity) {
        float f = ds;
        ds = Math.clamp(opacity, 0.0f, 1.0f);
        return f;
    }

    public static void dG(class_4587 matrices, float x, float y, float width, float height, Color c, Color c2) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y + height, 0.0f).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + width, y + height, 0.0f).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + width, y, 0.0f).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(c.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        class_287VarMethod_60828.method_22918(matrix4fMethod_23761, x, y + height, 0.0f).method_39415(c2.getRGB());
        class_287VarMethod_60828.method_22918(matrix4fMethod_23761, x + width, y + height, 0.0f).method_39415(c2.getRGB());
        class_287VarMethod_60828.method_22918(matrix4fMethod_23761, x + width, y, 0.0f).method_39415(c2.getRGB());
        class_287VarMethod_60828.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(c2.getRGB());
        class_287VarMethod_60828.method_22918(matrix4fMethod_23761, x, y + height, 0.0f).method_39415(c2.getRGB());
        class_286.method_43433(class_287VarMethod_60828.method_60800());
        RenderSystem.disableBlend();
    }

    public static void eW(class_4587 matrices, float x, float y, float width, float height, float radius, float factor) {
        if (factor <= 0.001f) {
            return;
        }
        if (factor > 1.0f) {
            factor = 1.0f;
        }
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, factor);
            return;
        }
        if (C0173n.rD.rE.aq(EnumC0161b.at)) {
            eY(matrices, x, y, width, height, radius, C0173n.rD.rF.a(), C0173n.rD.rM.P(), C0173n.rD.rL.P() * factor);
            return;
        }
        float fP = C0173n.rD.lF.P() * factor;
        class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
        dl.a(x, y, width, height, radius, fP, C0173n.rD.lF.P());
        dl.b();
        class_286.method_43433(class_287VarEZ.method_60800());
        fm();
    }

    public static void fi() {
        RenderSystem.disableScissor();
    }

    public static void eR(class_4587 matrices, float x, float y, float width, float height) {
        eS(matrices, x, y, width, height, C0173n.rD.rH.P());
    }

    public static void dP(class_4587 matrices, float x, float y, float width, float height, Color c) {
        float f = height / 2.0f;
        dI(matrices, x + f, y, width - (2.0f * f), height, c);
        dO(matrices, x + f, y + f, f, c, 64);
        dO(matrices, (x + width) - f, y + f, f, c, 64);
    }

    public static void eo(class_332 context, float opacity, float blurStrength) {
        if (dp == null) {
            return;
        }
        if (dq >= dt.length) {
            throw new IllegalStateException((String) fD((char) 1988820993));
        }
        context.method_51452();
        dt[dq] = dr;
        du[dq] = ds;
        dp.v(blurStrength);
        dr = Math.clamp(opacity, 0.0f, 1.0f);
        ds = 1.0f;
        dq++;
    }

    public static void fc(class_4587 matrices, double x0, double y0, double width, double height, float u, float v, double regionWidth, double regionHeight, double textureWidth, double textureHeight, Color c1, Color c2, Color c3, Color c4) {
        double d = x0 + width;
        double d2 = y0 + height;
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.setShader(class_757::method_34543);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) x0, (float) d2, (float) 0.0d).method_22913(u / ((float) textureWidth), (v + ((float) regionHeight)) / ((float) textureHeight)).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) 0.0d).method_22913((u + ((float) regionWidth)) / ((float) textureWidth), (v + ((float) regionHeight)) / ((float) textureHeight)).method_39415(c2.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) y0, (float) 0.0d).method_22913((u + ((float) regionWidth)) / ((float) textureWidth), v / ((float) textureHeight)).method_39415(c3.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) x0, (float) y0, (float) 0.0d).method_22913(u / ((float) textureWidth), (v + 0.0f) / ((float) textureHeight)).method_39415(c4.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    public static void eg(class_4587 matrices, float x, float y, float width, float height, Color color, Color outlineColor, boolean enableOutline, float outlineThickness, Boolean upSide, Boolean downSide, Boolean leftSide, Boolean rightSide) {
        if (color.getAlpha() > 5) {
            dI(matrices, x, y, width, height, color);
        }
        if (!enableOutline || outlineThickness <= 0.0f) {
            return;
        }
        ei(matrices, x, y, width, height, outlineColor, outlineThickness, upSide, downSide, leftSide, rightSide);
    }

    public static void er(class_332 context, int x1, int y1, int x2, int y2) {
        Matrix4f matrix4fMethod_23761 = context.method_51448().method_23760().method_23761();
        float fM00 = (matrix4fMethod_23761.m00() * x1) + (matrix4fMethod_23761.m10() * y1) + matrix4fMethod_23761.m30();
        float fM01 = (matrix4fMethod_23761.m01() * x1) + (matrix4fMethod_23761.m11() * y1) + matrix4fMethod_23761.m31();
        float fM02 = (matrix4fMethod_23761.m00() * x2) + (matrix4fMethod_23761.m10() * y2) + matrix4fMethod_23761.m30();
        float fM03 = (matrix4fMethod_23761.m01() * x2) + (matrix4fMethod_23761.m11() * y2) + matrix4fMethod_23761.m31();
        context.method_44379((int) Math.floor(Math.min(fM00, fM02)), (int) Math.floor(Math.min(fM01, fM03)), (int) Math.ceil(Math.max(fM00, fM02)), (int) Math.ceil(Math.max(fM01, fM03)));
    }

    public static void dK(class_4587 matrices, float x, float y, float width, float height, float segment, DoubleFunction colorAtY) {
        if (width <= 0.0f || height <= 0.0f || segment <= 0.0f) {
            return;
        }
        float f = y + height;
        float fMin = Math.min(y, f);
        float fMax = Math.max(y, f);
        float f2 = fMin;
        while (true) {
            float f3 = f2;
            if (f3 >= fMax) {
                return;
            }
            dH(matrices, x, f3, width, Math.min(f3 + segment, fMax) - f3, ((Integer) colorAtY.apply(f3)).intValue());
            f2 = f3 + segment;
        }
    }

    public static void ea(class_4587 matrices, float x, float y, float width, float height, float radius, Color c) {
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        if (radius <= 0.0f) {
            dI(matrices, x, y, width, height, c);
            return;
        }
        float fMin = Math.min(radius, Math.min(width, height) / 2.0f);
        dO(matrices, (x + width) - fMin, y + (height / 2.0f), fMin, new Color(Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) Math.round(((double) c.getRed()) * 0.85d))), Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) Math.round(((double) c.getGreen()) * 0.85d))), Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) Math.round(((double) c.getBlue()) * 0.85d))), c.getAlpha()), 64);
        dI(matrices, x, y, width - fMin, height, c);
        if (height > 2.0f * fMin) {
            dI(matrices, (x + width) - fMin, y + fMin, fMin, height - (2.0f * fMin), c);
        }
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34540);
        float f = (x + width) - fMin;
        float f2 = y + fMin;
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_39415(c.getRGB());
        for (int i = 0; i <= 48; i++) {
            double d = 4.71238898038469d + ((((double) i) * 1.5707963267948966d) / ((double) 48));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (((double) f) + (Math.cos(d) * ((double) fMin))), (float) (((double) f2) + (Math.sin(d) * ((double) fMin))), 0.0f).method_39415(c.getRGB());
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        float f3 = (x + width) - fMin;
        float f4 = (y + height) - fMin;
        class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        class_287VarMethod_60828.method_22918(matrix4fMethod_23761, f3, f4, 0.0f).method_39415(c.getRGB());
        for (int i2 = 0; i2 <= 48; i2++) {
            double d2 = 0.0d + ((((double) i2) * 1.5707963267948966d) / ((double) 48));
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) (((double) f3) + (Math.cos(d2) * ((double) fMin))), (float) (((double) f4) + (Math.sin(d2) * ((double) fMin))), 0.0f).method_39415(c.getRGB());
        }
        class_286.method_43433(class_287VarMethod_60828.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void eV(class_4587 matrices, float x, float y, float width, float height, float radius, float alpha) {
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, alpha);
            return;
        }
        class_287 class_287VarEZ = eZ(matrices, x - 10.0f, y - 10.0f, width + 20.0f, height + 20.0f);
        dl.a(x, y, width, height, radius, alpha, C0173n.rD.lF.P());
        dl.b();
        class_286.method_43433(class_287VarEZ.method_60800());
        fm();
    }

    public static void eu(class_4587 matrices, float x, float y, float width, float height, float radius, float alpha) {
        ew(matrices, x, y, width, height, radius, alpha, 6.0f, 1.2f, 0.85f, 0.55f, i.f45a);
    }

    private static void ey(class_4587 matrices, float x, float y, float rx, float ry, Color color) {
        fl();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(color.getRGB());
        int rgb = color.getRGB() & 16777215;
        for (int i = 0; i <= 48; i++) {
            double d = (6.283185307179586d * ((double) i)) / 48.0d;
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + (((float) Math.cos(d)) * rx), y + (((float) Math.sin(d)) * ry), 0.0f).method_39415(rgb);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    static {
        ___.___(43, c.class);
        ____.___43_940(c.class);
    }

    private static void dT(class_287 buf, Matrix4f m, float x, float y, int argb) {
        buf.method_22918(m, x, y, 0.0f).method_39415(argb);
    }

    public static void eM(class_4587 matrices, float x, float y, float x1, float y1, Color c1) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        fl();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y1, 0.0f).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y1, 0.0f).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x1, y, 0.0f).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(c1.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        fm();
    }

    public static void eB(class_4587 matrices, float x, float y, float width, float height, Color startColor, Color endColor) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        fl();
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        RenderSystem.setShader(class_757::method_34540);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y, 0.0f).method_39415(startColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x, y + height, 0.0f).method_39415(startColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + width, y + height, 0.0f).method_39415(endColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + width, y, 0.0f).method_39415(endColor.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        fm();
    }

    public static void dy(class_4587 stack, float x1, float y1, float x2, float y2, int color) {
        dA(stack, x1, y1, x2, y2, color);
    }

    public static void ez(class_287 bufferBuilder, Matrix4f matrix, float x, float y, float x1, float y1, Color c1, Color c2, Color c3, Color c4) {
        bufferBuilder.method_22918(matrix, x, y1, 0.0f).method_39415(c1.getRGB());
        bufferBuilder.method_22918(matrix, x1, y1, 0.0f).method_39415(c2.getRGB());
        bufferBuilder.method_22918(matrix, x1, y, 0.0f).method_39415(c3.getRGB());
        bufferBuilder.method_22918(matrix, x, y, 0.0f).method_39415(c4.getRGB());
    }

    public static Color eD(int speed, int index, Color color, float alpha) {
        float[] fArrRGBtoHSB = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), (float[]) null);
        int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / ((long) speed)) + ((long) index)) % 360);
        Color color2 = new Color(Color.HSBtoRGB(fArrRGBtoHSB[0], fArrRGBtoHSB[1], ((iCurrentTimeMillis > 180 ? 360 - iCurrentTimeMillis : iCurrentTimeMillis) + 180) / 360.0f));
        return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (alpha * 255.0f))));
    }

    public static float en() {
        C0170k c0170kLH = C0170k.lH();
        return Math.max(((c0170kLH != null && c0170kLH.mc() && ((Bh.field_1755 instanceof a.a.a.b.c.i) || (c0170kLH.mD > 0.001d ? 1 : (c0170kLH.mD == 0.001d ? 0 : -1)) > 0)) && c0170kLH.lW.u()) ? 6.0f + ((1.0f - ((float) Math.clamp(c0170kLH.mD, 0.0d, 1.0d))) * 2.0f) : 0.0f, (eP() && C0173n.rD.rE.aq(EnumC0161b.av)) ? C0173n.rD.rM.P() * 0.3f : 0.0f);
    }

    public static void eN(class_4587 matrices, float left, float top, float right, float bottom, Color leftBottomColor, Color leftTopColor, Color rightBottomColor, Color rightTopColor) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        fl();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, right, top, 0.0f).method_39415(rightTopColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, left, top, 0.0f).method_39415(leftTopColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, left, bottom, 0.0f).method_39415(leftBottomColor.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, right, bottom, 0.0f).method_39415(rightBottomColor.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        fm();
    }

    public static void dS(class_4587 matrices, float x, float y, float width, float height, Color c) {
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = height / 2.0f;
        int rgb = c.getRGB();
        int rgb2 = l.d(c, 0).getRGB();
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34540);
        float fMax = Math.max(0.0f, f - 1.25f);
        float f2 = x + f;
        float f3 = (x + width) - f;
        float f4 = y + f;
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + (width / 2.0f), f4, 0.0f).method_39415(rgb);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + (width / 2.0f), f4 - fMax, 0.0f).method_39415(rgb);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f3, f4 - fMax, 0.0f).method_39415(rgb);
        for (int i = 1; i <= 48; i++) {
            double d = (-1.5707963267948966d) + ((3.141592653589793d * ((double) i)) / ((double) 48));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f3 + ((float) (Math.cos(d) * ((double) fMax))), f4 + ((float) (Math.sin(d) * ((double) fMax))), 0.0f).method_39415(rgb);
        }
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f2, f4 + fMax, 0.0f).method_39415(rgb);
        for (int i2 = 1; i2 <= 48; i2++) {
            double d2 = 1.5707963267948966d + ((3.141592653589793d * ((double) i2)) / ((double) 48));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f2 + ((float) (Math.cos(d2) * ((double) fMax))), f4 + ((float) (Math.sin(d2) * ((double) fMax))), 0.0f).method_39415(rgb);
        }
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, x + (width / 2.0f), f4 - fMax, 0.0f).method_39415(rgb);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        float fMax2 = Math.max(0.0f, f - 1.25f);
        float f5 = x + f;
        float f6 = (x + width) - f;
        float f7 = y + f;
        class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        BiConsumer biConsumer = (ox, oy) -> {
            float fFloatValue;
            float f8;
            dT(class_287VarMethod_60828, matrix4fMethod_23761, ox.floatValue(), oy.floatValue(), rgb2);
            if (ox.floatValue() <= f5 + 1.0E-4f) {
                float fFloatValue2 = ox.floatValue() - f5;
                float fFloatValue3 = oy.floatValue() - f7;
                float fSqrt = (float) Math.sqrt((fFloatValue2 * fFloatValue2) + (fFloatValue3 * fFloatValue3));
                if (fSqrt < 1.0E-4f) {
                    fFloatValue = f5;
                    f8 = f7;
                } else {
                    fFloatValue = f5 + ((fFloatValue2 / fSqrt) * fMax2);
                    f8 = f7 + ((fFloatValue3 / fSqrt) * fMax2);
                }
            } else if (ox.floatValue() >= f6 - 1.0E-4f) {
                float fFloatValue4 = ox.floatValue() - f6;
                float fFloatValue5 = oy.floatValue() - f7;
                float fSqrt2 = (float) Math.sqrt((fFloatValue4 * fFloatValue4) + (fFloatValue5 * fFloatValue5));
                if (fSqrt2 < 1.0E-4f) {
                    fFloatValue = f6;
                    f8 = f7;
                } else {
                    fFloatValue = f6 + ((fFloatValue4 / fSqrt2) * fMax2);
                    f8 = f7 + ((fFloatValue5 / fSqrt2) * fMax2);
                }
            } else {
                fFloatValue = ox.floatValue();
                f8 = oy.floatValue() < f7 ? f7 - fMax2 : f7 + fMax2;
            }
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, fFloatValue, f8, 0.0f).method_39415(rgb);
        };
        biConsumer.accept(Float.valueOf(f5), Float.valueOf(y));
        biConsumer.accept(Float.valueOf(f6), Float.valueOf(y));
        for (int i3 = 1; i3 <= 48; i3++) {
            double d3 = (-1.5707963267948966d) + ((3.141592653589793d * ((double) i3)) / ((double) 48));
            biConsumer.accept(Float.valueOf(f6 + ((float) (Math.cos(d3) * ((double) f)))), Float.valueOf(f7 + ((float) (Math.sin(d3) * ((double) f)))));
        }
        biConsumer.accept(Float.valueOf(f5), Float.valueOf(y + height));
        for (int i4 = 1; i4 <= 48; i4++) {
            double d4 = 1.5707963267948966d + ((3.141592653589793d * ((double) i4)) / ((double) 48));
            biConsumer.accept(Float.valueOf(f5 + ((float) (Math.cos(d4) * ((double) f)))), Float.valueOf(f7 + ((float) (Math.sin(d4) * ((double) f)))));
        }
        class_286.method_43433(class_287VarMethod_60828.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void fx(class_4587 matrices, Color c, double fromX, double fromY, double toX, double toY, double radius, double samples) {
        fl();
        RenderSystem.setShader(class_757::method_34540);
        fy(matrices.method_23760().method_23761(), c.getRed() / 255.0f, c.getGreen() / 255.0f, c.getBlue() / 255.0f, c.getAlpha() / 255.0f, fromX, fromY, toX, toY, radius, samples);
        fm();
    }

    public static Color ft(Color color1, Color color2, float amount) {
        float fMin = Math.min(1.0f, Math.max(0.0f, amount));
        return new Color(fr(color1.getRed(), color2.getRed(), fMin), fr(color1.getGreen(), color2.getGreen(), fMin), fr(color1.getBlue(), color2.getBlue(), fMin), fr(color1.getAlpha(), color2.getAlpha(), fMin));
    }

    public static void dA(class_4587 matrix, float x1, float y1, float x2, float y2, int color) {
        float f = ((color >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f2 = ((color >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f3 = ((color >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f4 = (color & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        if (f <= 0.01d) {
            return;
        }
        if (x1 < x2) {
            x1 = x2;
            x2 = x1;
        }
        if (y1 < y2) {
            y1 = y2;
            y2 = y1;
        }
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix.method_23760().method_23761(), x1, y2, 0.0f).method_22915(f2, f3, f4, f);
        class_287VarMethod_60827.method_22918(matrix.method_23760().method_23761(), x2, y2, 0.0f).method_22915(f2, f3, f4, f);
        class_287VarMethod_60827.method_22918(matrix.method_23760().method_23761(), x2, y1, 0.0f).method_22915(f2, f3, f4, f);
        class_287VarMethod_60827.method_22918(matrix.method_23760().method_23761(), x1, y1, 0.0f).method_22915(f2, f3, f4, f);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static void dL(class_4587 matrices, float x, float y, float width, float height, class_2960 texture, int lutHeight, int alpha) {
        if (width == 0.0f || height == 0.0f || lutHeight <= 0) {
            return;
        }
        float f = x + width;
        float f2 = y + height;
        float fMin = Math.min(x, f);
        float fMax = Math.max(x, f);
        float fMin2 = Math.min(y, f2);
        float fMax2 = Math.max(y, f2);
        float fMax3 = Math.max(1, lutHeight - 1);
        float fMax4 = Math.max(0.0f, Math.min(1.0f, fMin2 / fMax3));
        float fMax5 = Math.max(0.0f, Math.min(1.0f, fMax2 / fMax3));
        float fMax6 = Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, alpha)) / 255.0f;
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34543);
        RenderSystem.setShaderTexture(0, texture);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMin, fMax2, 0.0f).method_22913(0.5f, fMax5).method_22915(1.0f, 1.0f, 1.0f, fMax6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMax, fMax2, 0.0f).method_22913(0.5f, fMax5).method_22915(1.0f, 1.0f, 1.0f, fMax6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMax, fMin2, 0.0f).method_22913(0.5f, fMax4).method_22915(1.0f, 1.0f, 1.0f, fMax6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMin, fMin2, 0.0f).method_22913(0.5f, fMax4).method_22915(1.0f, 1.0f, 1.0f, fMax6);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static void fw(class_4587 matrices, float x, float y, float width, float height, float radius, Color color) {
        fx(matrices, color, x, y, width + x, height + y, radius, 4.0d);
    }

    public static Color fu(Color color, float opacity) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int) (color.getAlpha() * Math.min(1.0f, Math.max(0.0f, opacity))));
    }

    public static void ff(class_287 buffer, Matrix4f matrix, float x, float y, float x1, float y1) {
        buffer.method_22918(matrix, x, y, 0.0f);
        buffer.method_22918(matrix, x, y1, 0.0f);
        buffer.method_22918(matrix, x1, y1, 0.0f);
        buffer.method_22918(matrix, x1, y, 0.0f);
    }

    public static void fd(class_4587 matrices, float x, float y, float width, float height, int blurRadius, Color color1, Color color2, Color color3, Color color4) {
        if (C0173n.rD.rG.u()) {
            float f = width + (blurRadius * 2);
            float f2 = height + (blurRadius * 2);
            float f3 = x - blurRadius;
            float f4 = y - blurRadius;
            int i = (int) ((f * f2) + (f * blurRadius));
            if (dw.containsKey(Integer.valueOf(i))) {
                ((a) dw.get(Integer.valueOf(i))).a();
                fl();
                fc(matrices, f3, f4, f, f2, 0.0f, 0.0f, f, f2, f, f2, color1, color2, color3, color4);
                fm();
                return;
            }
            BufferedImage bufferedImage = new BufferedImage((int) f, (int) f2, 2);
            Graphics graphics = bufferedImage.getGraphics();
            graphics.setColor(new Color(-1));
            graphics.fillRect(blurRadius, blurRadius, (int) (f - (blurRadius * 2)), (int) (f2 - (blurRadius * 2)));
            graphics.dispose();
            dw.put(Integer.valueOf(i), new a(new j(blurRadius).e(bufferedImage, null)));
        }
    }

    private static native Object fD(char c);
}
