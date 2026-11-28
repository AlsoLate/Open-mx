package a.a.a.a.b.b;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_327;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.bytedeco.ffmpeg.global.avcodec;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/o.class */
public class o implements a.a.a.a.b.a {
    public static class_243 Dm(double x, double y, double z) {
        class_4184 class_4184VarMethod_19418 = Bh.field_1773.method_19418();
        class_4587 class_4587Var = new class_4587();
        class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(class_4184VarMethod_19418.method_19329()));
        class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(class_4184VarMethod_19418.method_19330() + 180.0f));
        class_4587Var.method_22904(x - class_4184VarMethod_19418.method_19326().field_1352, y - class_4184VarMethod_19418.method_19326().field_1351, z - class_4184VarMethod_19418.method_19326().field_1350);
        Vector4f vector4f = new Vector4f(0.0f, 0.0f, 0.0f, 1.0f);
        class_4587Var.method_23760().method_23761().transform(vector4f);
        if (vector4f.z >= 0.0f) {
            return null;
        }
        Bh.field_1773.method_22973(((Integer) Bh.field_1690.method_41808().method_41753()).intValue()).transform(vector4f);
        if (vector4f.w == 0.0f) {
            return null;
        }
        return new class_243((((double) Bh.method_22683().method_4486()) / 2.0d) * (1.0d + ((double) (vector4f.x / vector4f.w))), (((double) Bh.method_22683().method_4502()) / 2.0d) * (1.0d - ((double) (vector4f.y / vector4f.w))), -vector4f.z);
    }

    public static Vector3f Dx(float x1, float y1, float z1, float x2, float y2, float z2) {
        float f = x2 - x1;
        float f2 = y2 - y1;
        float f3 = z2 - z1;
        float fMethod_15355 = class_3532.method_15355((f * f) + (f2 * f2) + (f3 * f3));
        return new Vector3f(f / fMethod_15355, f2 / fMethod_15355, f3 / fMethod_15355);
    }

    public static void Dw(class_4587 matrices, class_4588 buffer, double x1, double y1, double z1, double x2, double y2, double z2, Color lineColor) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        class_4587.class_4665 class_4665VarMethod_23760 = matrices.method_23760();
        Vector3f vector3fDx = Dx((float) x1, (float) y1, (float) z1, (float) x2, (float) y2, (float) z2);
        buffer.method_22918(matrix4fMethod_23761, (float) x1, (float) y1, (float) z1).method_1336(lineColor.getRed(), lineColor.getGreen(), lineColor.getBlue(), lineColor.getAlpha()).method_60831(class_4665VarMethod_23760, vector3fDx.x(), vector3fDx.y(), vector3fDx.z());
        buffer.method_22918(matrix4fMethod_23761, (float) x2, (float) y2, (float) z2).method_1336(lineColor.getRed(), lineColor.getGreen(), lineColor.getBlue(), lineColor.getAlpha()).method_60831(class_4665VarMethod_23760, vector3fDx.x(), vector3fDx.y(), vector3fDx.z());
    }

    public static void Du(class_243 start, class_243 end, Color color) {
        Dv(start.field_1352, start.method_10214(), start.field_1350, end.method_10216(), end.method_10214(), end.method_10215(), color, 1.0f);
    }

    public static void Dk(class_2561 text, class_243 vec3d, double offX, double offY, double scale, Color color) {
        Dl(text, vec3d.field_1352, vec3d.field_1351, vec3d.field_1350, offX, offY, scale, color.getRGB());
    }

    public static void Di(String text, class_243 vec3d, Color color) {
        Dl(class_2561.method_30163(text), vec3d.field_1352, vec3d.field_1351, vec3d.field_1350, 0.0d, 0.0d, 1.0d, color.getRGB());
    }

    public static void Dq(class_4587 matrixStack, class_238 box, Color fillColor, Color outlineColor) {
        Dr(matrixStack, box, fillColor, outlineColor, true, true);
    }

    public static void Dj(String text, class_243 vec3d, int color) {
        Dl(class_2561.method_30163(text), vec3d.field_1352, vec3d.field_1351, vec3d.field_1350, 0.0d, 0.0d, 1.0d, color);
    }

    public static void Dt(class_4587 stack, class_238 box, Color c, Color c1) {
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        Matrix4f matrix4fMethod_23761 = stack.method_23760().method_23761();
        float fMethod_10216 = (float) (box.field_1323 - Bh.method_1561().field_4686.method_19326().method_10216());
        float fMethod_10214 = (float) (box.field_1322 - Bh.method_1561().field_4686.method_19326().method_10214());
        float fMethod_10215 = (float) (box.field_1321 - Bh.method_1561().field_4686.method_19326().method_10215());
        float fMethod_10217 = (float) (box.field_1320 - Bh.method_1561().field_4686.method_19326().method_10216());
        float fMethod_10218 = (float) (box.field_1325 - Bh.method_1561().field_4686.method_19326().method_10214());
        float fMethod_10219 = (float) (box.field_1324 - Bh.method_1561().field_4686.method_19326().method_10215());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10214, fMethod_10215).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10214, fMethod_10215).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10214, fMethod_10219).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10214, fMethod_10219).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10214, fMethod_10215).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10218, fMethod_10215).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10218, fMethod_10215).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10214, fMethod_10215).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10214, fMethod_10215).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10218, fMethod_10215).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10218, fMethod_10219).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10214, fMethod_10219).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10214, fMethod_10219).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10214, fMethod_10219).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10218, fMethod_10219).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10218, fMethod_10219).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10214, fMethod_10215).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10214, fMethod_10219).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10218, fMethod_10219).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10218, fMethod_10215).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10218, fMethod_10215).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10216, fMethod_10218, fMethod_10219).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10218, fMethod_10219).method_39415(c1.getRGB());
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10217, fMethod_10218, fMethod_10215).method_39415(c1.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void Ds(class_4587 matrixStack, class_238 box, Color fillColor, Color outlineColor, boolean outline, boolean fill, float lineWidth) {
        class_238 class_238VarMethod_997 = box.method_997(Bh.field_1773.method_19418().method_19326().method_22882());
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        Matrix4f matrix4fMethod_23761 = matrixStack.method_23760().method_23761();
        if (outline) {
            float alpha = outlineColor.getAlpha() / 255.0f;
            float red = outlineColor.getRed() / 255.0f;
            float green = outlineColor.getGreen() / 255.0f;
            float blue = outlineColor.getBlue() / 255.0f;
            RenderSystem.setShader(class_757::method_34540);
            RenderSystem.lineWidth(lineWidth);
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_29344, class_290.field_1576);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
            class_286.method_43433(class_287VarMethod_60827.method_60800());
        }
        if (fill) {
            float alpha2 = fillColor.getAlpha() / 255.0f;
            float red2 = fillColor.getRed() / 255.0f;
            float green2 = fillColor.getGreen() / 255.0f;
            float blue2 = fillColor.getBlue() / 255.0f;
            RenderSystem.setShader(class_757::method_34540);
            class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
            class_286.method_43433(class_287VarMethod_60828.method_60800());
        }
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }

    public static void Dp(class_4587 matrixStack, class_238 bb, Color outlineColor, float lineWidth) {
        Ds(matrixStack, bb, new Color(0, 0, 0, 0), outlineColor, true, false, lineWidth);
    }

    public static void Dn(class_4587 matrixStack, class_238 bb, Color fillColor) {
        Dr(matrixStack, bb, fillColor, new Color(0, 0, 0, 0), false, true);
    }

    public static void Dr(class_4587 matrixStack, class_238 box, Color fillColor, Color outlineColor, boolean outline, boolean fill) {
        Ds(matrixStack, box, fillColor, outlineColor, outline, fill, 1.5f);
    }

    public static void Dl(class_2561 text, double x, double y, double z, double offX, double offY, double scale, int color) {
        RenderSystem.disableDepthTest();
        class_4587 class_4587VarDh = Dh(x, y, z);
        class_4184 class_4184VarMethod_19418 = Bh.field_1773.method_19418();
        class_4587VarDh.method_22907(class_7833.field_40716.rotationDegrees(-class_4184VarMethod_19418.method_19330()));
        class_4587VarDh.method_22907(class_7833.field_40714.rotationDegrees(class_4184VarMethod_19418.method_19329()));
        RenderSystem.enableBlend();
        class_4587VarDh.method_22904(offX, offY, 0.0d);
        class_4587VarDh.method_22905((-0.025f) * ((float) scale), (-0.025f) * ((float) scale), 1.0f);
        int iMethod_27525 = Bh.field_1772.method_27525(text) / 2;
        class_4597.class_4598 class_4598VarMethod_22991 = class_4597.method_22991(new class_9799(1536));
        Bh.field_1772.method_27521(text.getString(), -iMethod_27525, 0.0f, -1, true, class_4587VarDh.method_23760().method_23761(), class_4598VarMethod_22991, class_327.class_6415.field_33994, 0, 15728880);
        class_4598VarMethod_22991.method_22993();
        Bh.field_1772.method_30882(text.method_27661(), -iMethod_27525, 0.0f, color, false, class_4587VarDh.method_23760().method_23761(), class_4598VarMethod_22991, class_327.class_6415.field_33994, 0, 15728880);
        class_4598VarMethod_22991.method_22993();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    public static float Dz() {
        return Bh.method_60646().method_60637(true);
    }

    public static void Do(class_4587 matrixStack, class_238 bb, Color outlineColor) {
        Dr(matrixStack, bb, new Color(0, 0, 0, 0), outlineColor, true, false);
    }

    public static void Dy(class_4587 stack, @NotNull class_1297 target, Color color) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        double dMethod_23317 = (target.field_6014 + ((target.method_23317() - target.field_6014) * ((double) Dz()))) - Bh.method_1561().field_4686.method_19326().method_10216();
        double dMethod_23318 = (target.field_6036 + ((target.method_23318() - target.field_6036) * ((double) Dz()))) - Bh.method_1561().field_4686.method_19326().method_10214();
        double dMethod_23321 = (target.field_5969 + ((target.method_23321() - target.field_5969) * ((double) Dz()))) - Bh.method_1561().field_4686.method_19326().method_10215();
        double dMethod_17682 = target.method_17682();
        for (int i = 0; i <= 361; i++) {
            arrayList.add(new class_243((float) (Math.cos(Math.toRadians(i)) * 0.5d), dMethod_17682, (float) (Math.sin(Math.toRadians(i)) * 0.5d)));
            arrayList2.add(new class_243((float) (Math.cos(Math.toRadians(i + 120) % 360.0d) * 0.5d), dMethod_17682, (float) (Math.sin(Math.toRadians((i + 120) % 360)) * 0.5d)));
            arrayList3.add(new class_243((float) (Math.cos(Math.toRadians((i + avcodec.AV_CODEC_ID_LSCR) % 360)) * 0.5d), dMethod_17682, (float) (Math.sin(Math.toRadians((i + avcodec.AV_CODEC_ID_LSCR) % 360)) * 0.5d)));
            dMethod_17682 -= 0.004000000189989805d;
        }
        stack.method_22903();
        stack.method_22904(dMethod_23317, dMethod_23318, dMethod_23321);
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        Matrix4f matrix4fMethod_23761 = stack.method_23760().method_23761();
        for (int i2 = 0; i2 < arrayList.size() - 1; i2++) {
            float fCurrentTimeMillis = 1.0f - (((i2 + ((System.currentTimeMillis() - Addon.C) / 5.0f)) % 360.0f) / 60.0f);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) ((class_243) arrayList.get(i2)).field_1352, (float) ((class_243) arrayList.get(i2)).field_1351, (float) ((class_243) arrayList.get(i2)).field_1350).method_39415(l.d(l.g(color, (int) (i2 / 20.0f), 10, 1.0d), (int) (fCurrentTimeMillis * 255.0f)).getRGB());
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) ((class_243) arrayList.get(i2 + 1)).field_1352, ((float) ((class_243) arrayList.get(i2 + 1)).field_1351) + 0.1f, (float) ((class_243) arrayList.get(i2 + 1)).field_1350).method_39415(l.d(l.g(color, (int) (i2 / 20.0f), 10, 1.0d), (int) (fCurrentTimeMillis * 255.0f)).getRGB());
        }
        fn(class_287VarMethod_60827);
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        for (int i3 = 0; i3 < arrayList2.size() - 1; i3++) {
            float fCurrentTimeMillis2 = 1.0f - (((i3 + ((System.currentTimeMillis() - Addon.C) / 5.0f)) % 360.0f) / 60.0f);
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) ((class_243) arrayList2.get(i3)).field_1352, (float) ((class_243) arrayList2.get(i3)).field_1351, (float) ((class_243) arrayList2.get(i3)).field_1350).method_39415(l.d(l.g(color, (int) (i3 / 20.0f), 10, 1.0d), (int) (fCurrentTimeMillis2 * 255.0f)).getRGB());
            class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) ((class_243) arrayList2.get(i3 + 1)).field_1352, ((float) ((class_243) arrayList2.get(i3 + 1)).field_1351) + 0.1f, (float) ((class_243) arrayList2.get(i3 + 1)).field_1350).method_39415(l.d(l.g(color, (int) (i3 / 20.0f), 10, 1.0d), (int) (fCurrentTimeMillis2 * 255.0f)).getRGB());
        }
        fn(class_287VarMethod_60828);
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60829 = class_289.method_1348().method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        for (int i4 = 0; i4 < arrayList3.size() - 1; i4++) {
            float fCurrentTimeMillis3 = 1.0f - (((i4 + ((System.currentTimeMillis() - Addon.C) / 5.0f)) % 360.0f) / 60.0f);
            class_287VarMethod_60829.method_22918(matrix4fMethod_23761, (float) ((class_243) arrayList3.get(i4)).field_1352, (float) ((class_243) arrayList3.get(i4)).field_1351, (float) ((class_243) arrayList3.get(i4)).field_1350).method_39415(l.d(l.g(color, (int) (i4 / 20.0f), 10, 1.0d), (int) (fCurrentTimeMillis3 * 255.0f)).getRGB());
            class_287VarMethod_60829.method_22918(matrix4fMethod_23761, (float) ((class_243) arrayList3.get(i4 + 1)).field_1352, ((float) ((class_243) arrayList3.get(i4 + 1)).field_1351) + 0.1f, (float) ((class_243) arrayList3.get(i4 + 1)).field_1350).method_39415(l.d(l.g(color, (int) (i4 / 20.0f), 10, 1.0d), (int) (fCurrentTimeMillis3 * 255.0f)).getRGB());
        }
        fn(class_287VarMethod_60829);
        RenderSystem.enableCull();
        stack.method_22904(-dMethod_23317, -dMethod_23318, -dMethod_23321);
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        stack.method_22909();
    }

    public static void Dv(double x1, double y1, double z1, double x2, double y2, double z2, Color color, float width) {
        RenderSystem.enableBlend();
        class_4587 class_4587VarDh = Dh(x1, y1, z1);
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34535);
        RenderSystem.lineWidth(width);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27377, class_290.field_29337);
        Dw(class_4587VarDh, class_287VarMethod_60827, 0.0d, 0.0d, 0.0d, (float) (x2 - x1), (float) (y2 - y1), (float) (z2 - z1), color);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableCull();
        RenderSystem.lineWidth(1.0f);
        RenderSystem.disableBlend();
    }

    public static void fn(class_287 bb) {
        class_9801 class_9801VarMethod_60800 = bb.method_60800();
        if (class_9801VarMethod_60800 != null) {
            class_286.method_43433(class_9801VarMethod_60800);
        }
    }

    static {
        ___.___(343, o.class);
        ____.___343_200(o.class);
    }

    public static class_4587 Dh(double x, double y, double z) {
        class_4587 class_4587Var = new class_4587();
        class_4184 class_4184VarMethod_19418 = Bh.field_1773.method_19418();
        class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(class_4184VarMethod_19418.method_19329()));
        class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(class_4184VarMethod_19418.method_19330() + 180.0f));
        class_4587Var.method_22904(x - class_4184VarMethod_19418.method_19326().field_1352, y - class_4184VarMethod_19418.method_19326().field_1351, z - class_4184VarMethod_19418.method_19326().field_1350);
        return class_4587Var;
    }
}
