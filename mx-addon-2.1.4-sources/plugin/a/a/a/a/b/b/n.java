package a.a.a.a.b.b;

import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_243;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/n.class */
public class n implements a.a.a.a.b.a {
    public static final Matrix4f Kk = null;
    public static final Matrix4f Kl = null;
    public static final Matrix4f Kj = null;

    public static void zI(class_332 drawContext, String text, float x, float y, int color, float scale) {
        class_4587 class_4587VarMethod_51448 = drawContext.method_51448();
        if (scale != 1.0f) {
            class_4587VarMethod_51448.method_22903();
            class_4587VarMethod_51448.method_22905(scale, scale, 1.0f);
            if (scale > 1.0f) {
                class_4587VarMethod_51448.method_46416((-x) / scale, (-y) / scale, 0.0f);
            } else {
                class_4587VarMethod_51448.method_46416((x / scale) / 2.0f, (y / scale) / 2.0f, 0.0f);
            }
        }
        zK(drawContext, text, x, y, color);
        if (scale != 1.0f) {
            class_4587VarMethod_51448.method_22909();
        }
    }

    public static void zN(class_332 drawContext, String text, double x, double y, Color startColor, Color endColor, double speed, int counter, boolean customFont) {
        char[] charArray = text.toCharArray();
        int i = 0;
        boolean z = false;
        String str = null;
        int length = charArray.length;
        for (int i2 = 0; i2 < length; i2++) {
            char c = charArray[i2];
            if (c == 167) {
                z = true;
            } else if (z) {
                str = c == 'r' ? null : "§" + c;
                z = false;
            } else {
                i++;
                if (str != null) {
                    zL(drawContext, str + c, x, y, startColor.getRGB(), customFont);
                } else {
                    zL(drawContext, String.valueOf(c), x, y, l.f(startColor, endColor, i, counter, speed).getRGB(), customFont);
                }
                x += customFont ? a.a.a.a.b.c.e.f53a.k(String.valueOf(c)) : Bh.field_1772.method_1727(String.valueOf(c));
            }
        }
    }

    public static class_243 zP(class_243 pos) {
        class_4184 class_4184Var = Bh.method_1561().field_4686;
        int iMethod_4507 = Bh.method_22683().method_4507();
        int[] iArr = new int[4];
        GL11.glGetIntegerv(2978, iArr);
        Vector3f vector3f = new Vector3f();
        Vector4f vector4fMul = new Vector4f((float) (pos.field_1352 - class_4184Var.method_19326().field_1352), (float) (pos.field_1351 - class_4184Var.method_19326().field_1351), (float) (pos.field_1350 - class_4184Var.method_19326().field_1350), 1.0f).mul(Kl);
        new Matrix4f(Kj).mul(new Matrix4f(Kk)).project(vector4fMul.x(), vector4fMul.y(), vector4fMul.z(), iArr, vector3f);
        return new class_243(((double) vector3f.x) / Bh.method_22683().method_4495(), ((double) (iMethod_4507 - vector3f.y)) / Bh.method_22683().method_4495(), vector3f.z);
    }

    public static void zJ(class_332 drawContext, String text, float x, float y, int color, float scale, boolean shadow) {
        class_4587 class_4587VarMethod_51448 = drawContext.method_51448();
        if (scale != 1.0f) {
            class_4587VarMethod_51448.method_22903();
            class_4587VarMethod_51448.method_22905(scale, scale, 1.0f);
            if (scale > 1.0f) {
                class_4587VarMethod_51448.method_46416((-x) / scale, (-y) / scale, 0.0f);
            } else {
                class_4587VarMethod_51448.method_46416((x / scale) / 2.0f, (y / scale) / 2.0f, 0.0f);
            }
        }
        drawContext.method_51433(Bh.field_1772, text, (int) x, (int) y, color, shadow);
        if (scale != 1.0f) {
            class_4587VarMethod_51448.method_22909();
        }
    }

    public static void zL(class_332 drawContext, String text, double x, double y, int color, boolean customFont) {
        zM(drawContext, text, x, y, color, customFont, true);
    }

    static {
        ___.___(310, n.class);
        ____.___310_50(n.class);
    }

    public static void zO(class_332 drawContext, String text, double x, double y, Color startColor, Color endColor, double speed, int counter, boolean customFont, boolean shadow) {
        char[] charArray = text.toCharArray();
        int i = 0;
        boolean z = false;
        String str = null;
        int length = charArray.length;
        for (int i2 = 0; i2 < length; i2++) {
            char c = charArray[i2];
            if (c == 167) {
                z = true;
            } else if (z) {
                str = c == 'r' ? null : "§" + c;
                z = false;
            } else {
                i++;
                if (str != null) {
                    zM(drawContext, str + c, x, y, startColor.getRGB(), customFont, shadow);
                } else {
                    zM(drawContext, String.valueOf(c), x, y, l.f(startColor, endColor, i, counter, speed).getRGB(), customFont, shadow);
                }
                x += customFont ? a.a.a.a.b.c.e.f53a.k(String.valueOf(c)) : Bh.field_1772.method_1727(String.valueOf(c));
            }
        }
    }

    public static void zK(class_332 drawContext, String text, double x, double y, int color) {
        zL(drawContext, text, x, y, color, false);
    }

    public static void zM(class_332 drawContext, String text, double x, double y, int color, boolean customFont, boolean shadow) {
        if (customFont) {
            a.a.a.a.b.c.e.f53a.o(drawContext.method_51448(), text, (int) x, (int) y, color, shadow);
        } else {
            drawContext.method_51433(Bh.field_1772, text, (int) x, (int) y, color, shadow);
        }
    }

    public static float zG(String s) {
        return Bh.field_1772.method_1727(s);
    }

    public static float zH() {
        Objects.requireNonNull(Bh.field_1772);
        return 9.0f;
    }
}
