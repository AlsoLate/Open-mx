package a.a.a.a.b.b;

import a.a.a.a.b.a.C0030a;
import a.a.a.b.a.a.h.aP;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.asm.accessors.aa;
import dev.mx.addon.asm.accessors.ay;
import dev.mx.addon.asm.accessors.ja;
import java.awt.Color;
import java.util.Iterator;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5602;
import net.minecraft.class_5617;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import skidonion.ZZovm.I;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/m.class */
public class m extends class_591 {
    private static final Vector4f c = null;
    private static final Vector4f d = null;
    private static final Vector4f b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final class_1657 f48a;
    private static final Vector4f e = null;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/m$G.class */
    public abstract class G implements I.d {
        public static byte ku = 119;
        public static boolean kv = true;
        public short kt = 453;

        G() {
        }

        public abstract int kr(double d, float f, float f2);

        public abstract boolean kq(int i);

        public static String ks(float f, byte b, long j) {
            aP.d.md = (short) -956;
            return "If thou wilt send our brother with us, we will go down and buy thee food: But if thou wilt not send him, we will not go down: for the man said unto us, Ye shall not see my face, except your brother be with you.";
        }
    }

    private static void h(class_4587.class_4665 entry, class_4588 buffer, Vector4f p1, Vector4f p2, float r, float g, float b2, float a2) {
        float f = p2.x - p1.x;
        float f2 = p2.y - p1.y;
        float f3 = p2.z - p1.z;
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
        if (fSqrt != 0.0f) {
            f /= fSqrt;
            f2 /= fSqrt;
            f3 /= fSqrt;
        }
        buffer.method_22912(p1.x, p1.y, p1.z).method_22915(r, g, b2, a2).method_60831(entry, f, f2, f3);
        buffer.method_22912(p2.x, p2.y, p2.z).method_22915(r, g, b2, a2).method_60831(entry, f, f2, f3);
    }

    public void b(class_4587 matrices, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a line, float lineWidth) {
        d(matrices, fill, line, 1.0d, 0.0d, 1.0d, 0.0d, false, false, lineWidth);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(class_1657 player) {
        super(new class_5617.class_5618(a.a.a.a.b.a.Bh.method_1561(), a.a.a.a.b.a.Bh.method_1480(), a.a.a.a.b.a.Bh.method_1541(), a.a.a.a.b.a.Bh.method_1561().method_43336(), a.a.a.a.b.a.Bh.method_1478(), a.a.a.a.b.a.Bh.method_31974(), a.a.a.a.b.a.Bh.field_1772).method_32167(class_5602.field_27577), false);
        this.f48a = player;
        ((aa) this).getLeftPants().field_3665 = false;
        ((aa) this).getRightPants().field_3665 = false;
        ((aa) this).getLeftSleeve().field_3665 = false;
        ((aa) this).getRightSleeve().field_3665 = false;
        ((aa) this).getJacket().field_3665 = false;
        this.field_3394.field_3665 = false;
        method_2838().method_41924(new Vector3f(-0.05f, -0.05f, -0.05f));
        this.field_3400 = player.method_18276();
    }

    public void e(class_4587 matrices, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a line, float x, float y, float scale, double yaw, boolean noLimb, boolean forceSneaking, float lineWidth) {
        if (forceSneaking) {
            this.field_3400 = true;
        }
        matrices.method_22903();
        matrices.method_46416(x, y, 0.0f);
        matrices.method_22907(class_7833.field_40716.rotation(C0030a.g((180.0f - this.f48a.field_6283) + ((float) yaw))));
        this.field_3447 = this.f48a.method_6055(1.0f);
        float leaningPitch = this.f48a.getLeaningPitch();
        if (this.f48a.method_6128()) {
            float fMethod_36455 = this.f48a.method_36455();
            float fMethod_6003 = this.f48a.method_6003() + this.f48a.field_6283 + ((float) yaw);
            float fMethod_15363 = class_3532.method_15363((fMethod_6003 * fMethod_6003) / 100.0f, 0.0f, 1.0f);
            if (!this.f48a.method_6123()) {
                matrices.method_22907(class_7833.field_40714.rotationDegrees(fMethod_15363 * ((-90.0f) - fMethod_36455)));
            }
            class_243 class_243VarMethod_5828 = this.f48a.method_5828(1.0f);
            class_243 class_243VarMethod_18798 = this.f48a.method_18798();
            double dMethod_37268 = class_243VarMethod_18798.method_37268();
            double dMethod_37269 = class_243VarMethod_5828.method_37268();
            if (dMethod_37268 > 0.0d && dMethod_37269 > 0.0d) {
                matrices.method_22907(class_7833.field_40716.rotation((float) (Math.signum((class_243VarMethod_18798.field_1352 * class_243VarMethod_5828.field_1350) - (class_243VarMethod_18798.field_1350 * class_243VarMethod_5828.field_1352)) * Math.acos(((class_243VarMethod_18798.field_1352 * class_243VarMethod_5828.field_1352) + (class_243VarMethod_18798.field_1350 * class_243VarMethod_5828.field_1350)) / Math.sqrt(dMethod_37268 * dMethod_37269)))));
            }
        } else if (leaningPitch > 0.0f) {
            matrices.method_22907(class_7833.field_40714.rotationDegrees(class_3532.method_16439(leaningPitch, 0.0f, this.f48a.method_5799() ? (-90.0f) - this.f48a.method_36455() : -90.0f)));
            if (this.f48a.method_20232()) {
                matrices.method_46416(0.0f, -1.0f, 0.3f);
            }
        }
        matrices.method_22905(-1.0f, -1.0f, 1.0f);
        matrices.method_46416(0.0f, -1.401f, 0.0f);
        matrices.method_22905(scale, scale, scale);
        method_17086(this.f48a, noLimb ? 0.0f : this.f48a.field_42108.method_48569(), noLimb ? 0.0f : this.f48a.field_42108.method_48566(), a.a.a.a.b.a.Bh.method_60646().method_60637(true));
        method_17087(this.f48a, noLimb ? 0.0f : this.f48a.field_42108.method_48569(), noLimb ? 0.0f : this.f48a.field_42108.method_48566(), this.f48a.field_6012, this.f48a.field_6241 - this.f48a.field_6283, this.f48a.method_36455());
        this.field_3449 = this.f48a.method_5765();
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_757::method_34540);
        method_22946().forEach(modelPart -> {
            f(matrices, modelPart, fill, line, lineWidth, 1.0d, false);
        });
        method_22948().forEach(modelPart2 -> {
            f(matrices, modelPart2, fill, line, lineWidth, 1.0d, false);
        });
        matrices.method_22909();
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
    }

    static {
        ___.___(277, m.class);
        ____.___277_40(m.class);
    }

    public void d(class_4587 matrices, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a line, double alpha, double yOffset, double scale, double yaw, boolean noLimb, boolean forceSneaking, float lineWidth) {
        if (forceSneaking) {
            this.field_3400 = true;
        }
        double dMethod_23317 = this.f48a.method_23317() - a.a.a.a.b.a.Bh.method_1561().field_4686.method_19326().method_10216();
        double dMethod_23318 = (this.f48a.method_23318() - a.a.a.a.b.a.Bh.method_1561().field_4686.method_19326().method_10214()) + yOffset;
        double dMethod_23321 = this.f48a.method_23321() - a.a.a.a.b.a.Bh.method_1561().field_4686.method_19326().method_10215();
        matrices.method_22903();
        matrices.method_46416((float) dMethod_23317, (float) dMethod_23318, (float) dMethod_23321);
        matrices.method_22907(class_7833.field_40716.rotation(C0030a.g((180.0f - this.f48a.field_6283) + ((float) yaw))));
        this.field_3447 = this.f48a.method_6055(1.0f);
        float leaningPitch = this.f48a.getLeaningPitch();
        if (this.f48a.method_6128()) {
            float fMethod_36455 = this.f48a.method_36455();
            float fMethod_6003 = this.f48a.method_6003() + this.f48a.field_6283 + ((float) yaw);
            float fMethod_15363 = class_3532.method_15363((fMethod_6003 * fMethod_6003) / 100.0f, 0.0f, 1.0f);
            if (!this.f48a.method_6123()) {
                matrices.method_22907(class_7833.field_40714.rotationDegrees(fMethod_15363 * ((-90.0f) - fMethod_36455)));
            }
            class_243 class_243VarMethod_5828 = this.f48a.method_5828(1.0f);
            class_243 class_243VarMethod_18798 = this.f48a.method_18798();
            double dMethod_37268 = class_243VarMethod_18798.method_37268();
            double dMethod_37269 = class_243VarMethod_5828.method_37268();
            if (dMethod_37268 > 0.0d && dMethod_37269 > 0.0d) {
                matrices.method_22907(class_7833.field_40716.rotation((float) (Math.signum((class_243VarMethod_18798.field_1352 * class_243VarMethod_5828.field_1350) - (class_243VarMethod_18798.field_1350 * class_243VarMethod_5828.field_1352)) * Math.acos(((class_243VarMethod_18798.field_1352 * class_243VarMethod_5828.field_1352) + (class_243VarMethod_18798.field_1350 * class_243VarMethod_5828.field_1350)) / Math.sqrt(dMethod_37268 * dMethod_37269)))));
            }
        } else if (leaningPitch > 0.0f) {
            matrices.method_22907(class_7833.field_40714.rotationDegrees(class_3532.method_16439(leaningPitch, 0.0f, this.f48a.method_5799() ? (-90.0f) - this.f48a.method_36455() : -90.0f)));
            if (this.f48a.method_20232()) {
                matrices.method_46416(0.0f, -1.0f, 0.3f);
            }
        }
        matrices.method_22905(-1.0f, -1.0f, 1.0f);
        matrices.method_46416(0.0f, -1.401f, 0.0f);
        matrices.method_22905(((float) scale) * 0.93f, ((float) scale) * 0.93f, ((float) scale) * 0.93f);
        method_17086(this.f48a, noLimb ? 0.0f : this.f48a.field_42108.method_48569(), noLimb ? 0.0f : this.f48a.field_42108.method_48566(), a.a.a.a.b.a.Bh.method_60646().method_60637(true));
        method_17087(this.f48a, noLimb ? 0.0f : this.f48a.field_42108.method_48569(), noLimb ? 0.0f : this.f48a.field_42108.method_48566(), this.f48a.field_6012, this.f48a.field_6241 - this.f48a.field_6283, this.f48a.method_36455());
        this.field_3449 = this.f48a.method_5765();
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_757::method_34540);
        method_22946().forEach(modelPart -> {
            f(matrices, modelPart, fill, line, lineWidth, alpha, false);
        });
        method_22948().forEach(modelPart2 -> {
            f(matrices, modelPart2, fill, line, lineWidth, alpha, false);
        });
        matrices.method_22909();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    public void c(class_4587 matrices, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a line, double alpha, double yOffset, double scale, double yaw, boolean noLimb, boolean forceSneaking) {
        d(matrices, fill, line, alpha, yOffset, scale, yaw, noLimb, forceSneaking, 1.0f);
    }

    public static void f(class_4587 matrices, class_630 part, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a line, float lineWidth, double alpha, boolean texture) {
        if (part.field_3665) {
            if (((ja) part).getCuboids().isEmpty() && ((ja) part).getChildren().isEmpty()) {
                return;
            }
            matrices.method_22903();
            part.method_22703(matrices);
            Iterator it = ((ja) part).getCuboids().iterator();
            while (it.hasNext()) {
                g(matrices, (class_630.class_628) it.next(), fill, line, lineWidth, alpha, texture);
            }
            Iterator it2 = ((ja) part).getChildren().values().iterator();
            while (it2.hasNext()) {
                f(matrices, (class_630) it2.next(), fill, line, lineWidth, alpha, texture);
            }
            matrices.method_22909();
        }
    }

    public void a(class_4587 matrices, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a line) {
        b(matrices, fill, line, 1.0f);
    }

    public static void g(class_4587 matrices, class_630.class_628 cuboid, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a line, float lineWidth, double alpha, boolean texture) {
        Matrix4f matrix4fMethod_23761 = matrices.method_23760().method_23761();
        class_4587.class_4665 class_4665VarMethod_23760 = matrices.method_23760();
        for (class_630.class_593 class_593Var : ((ay) cuboid).getSides()) {
            b.set(class_593Var.field_3502[0].field_3605.x / 16.0f, class_593Var.field_3502[0].field_3605.y / 16.0f, class_593Var.field_3502[0].field_3605.z / 16.0f, 1.0f);
            b.mul(matrix4fMethod_23761);
            c.set(class_593Var.field_3502[1].field_3605.x / 16.0f, class_593Var.field_3502[1].field_3605.y / 16.0f, class_593Var.field_3502[1].field_3605.z / 16.0f, 1.0f);
            c.mul(matrix4fMethod_23761);
            d.set(class_593Var.field_3502[2].field_3605.x / 16.0f, class_593Var.field_3502[2].field_3605.y / 16.0f, class_593Var.field_3502[2].field_3605.z / 16.0f, 1.0f);
            d.mul(matrix4fMethod_23761);
            e.set(class_593Var.field_3502[3].field_3605.x / 16.0f, class_593Var.field_3502[3].field_3605.y / 16.0f, class_593Var.field_3502[3].field_3605.z / 16.0f, 1.0f);
            e.mul(matrix4fMethod_23761);
            if (fill.f) {
                Color colorA = fill.a();
                float alpha2 = (float) (((double) (colorA.getAlpha() / 255.0f)) * alpha);
                float red = colorA.getRed() / 255.0f;
                float green = colorA.getGreen() / 255.0f;
                float blue = colorA.getBlue() / 255.0f;
                class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, texture ? class_290.field_1575 : class_290.field_1576);
                class_287VarMethod_60827.method_22912(b.x, b.y, b.z).method_22913(class_593Var.field_3502[0].field_3604, class_593Var.field_3502[0].field_3603).method_22915(red, green, blue, alpha2);
                class_287VarMethod_60827.method_22912(c.x, c.y, c.z).method_22913(class_593Var.field_3502[1].field_3604, class_593Var.field_3502[1].field_3603).method_22915(red, green, blue, alpha2);
                class_287VarMethod_60827.method_22912(d.x, d.y, d.z).method_22913(class_593Var.field_3502[2].field_3604, class_593Var.field_3502[2].field_3603).method_22915(red, green, blue, alpha2);
                class_287VarMethod_60827.method_22912(e.x, e.y, e.z).method_22913(class_593Var.field_3502[3].field_3604, class_593Var.field_3502[3].field_3603).method_22915(red, green, blue, alpha2);
                o.fn(class_287VarMethod_60827);
            }
            if (line.f) {
                Color colorA2 = line.a();
                float alpha3 = (float) (((double) (colorA2.getAlpha() / 255.0f)) * alpha);
                float red2 = colorA2.getRed() / 255.0f;
                float green2 = colorA2.getGreen() / 255.0f;
                float blue2 = colorA2.getBlue() / 255.0f;
                RenderSystem.enableBlend();
                RenderSystem.disableCull();
                RenderSystem.setShader(class_757::method_34535);
                RenderSystem.lineWidth(lineWidth);
                class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_27377, class_290.field_29337);
                h(class_4665VarMethod_23760, class_287VarMethod_60828, b, c, red2, green2, blue2, alpha3);
                h(class_4665VarMethod_23760, class_287VarMethod_60828, c, d, red2, green2, blue2, alpha3);
                h(class_4665VarMethod_23760, class_287VarMethod_60828, d, e, red2, green2, blue2, alpha3);
                h(class_4665VarMethod_23760, class_287VarMethod_60828, e, b, red2, green2, blue2, alpha3);
                o.fn(class_287VarMethod_60828);
                RenderSystem.lineWidth(1.0f);
                RenderSystem.enableCull();
            }
        }
    }
}
