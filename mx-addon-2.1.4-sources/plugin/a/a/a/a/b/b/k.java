package a.a.a.a.b.b;

import java.awt.Color;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/k.class */
public final class k {
    private static float b(long timeMs, float speed) {
        long j = (long) (800.0f / (speed <= 0.0f ? 1.0f : speed));
        if (j <= 0) {
            j = 800;
        }
        return (timeMs % j) / j;
    }

    private static void c(class_4587 matrices, class_243 center, float r, Color color, float heightScale, boolean centerDot) {
        double d = center.field_1351;
        double d2 = 0.02d * ((double) heightScale);
        o.Dn(matrices, new class_238(center.field_1352 - ((double) r), d, center.field_1350 - ((double) r), center.field_1352 + ((double) r), d + d2, center.field_1350 + ((double) r)), color);
        if (centerDot) {
            double dMax = Math.max(0.06d, ((double) r) * 0.18d);
            o.Dn(matrices, new class_238(center.field_1352 - dMax, d, center.field_1350 - dMax, center.field_1352 + dMax, d + d2, center.field_1350 + dMax), color);
        }
    }

    public static void a(b style, class_4587 matrices, class_243 center, Color color, float radius, float speed, float scale, long timeMs, boolean centerDot) {
        if (matrices == null || center == null || color == null || color.getAlpha() <= 3 || radius <= 0.0f) {
            return;
        }
        float fB = b(timeMs, speed);
        float fMax = Math.max(0.02f, radius * scale);
        switch (style.ordinal()) {
            case 1:
                c(matrices, center, fMax, color, 1.0f, centerDot);
                break;
            case 2:
                c(matrices, center, fMax * 0.35f, color, 1.0f, centerDot);
                break;
            default:
                c(matrices, center, fMax * (0.25f + (0.75f * fB)), new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, (int) (color.getAlpha() * (1.0f - fB)))), 1.0f, centerDot);
                break;
        }
    }

    private k() {
    }

    static {
        ___.___(208, k.class);
        ____.___208_40(k.class);
    }
}
