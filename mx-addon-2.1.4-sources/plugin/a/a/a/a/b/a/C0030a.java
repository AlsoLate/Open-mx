package a.a.a.a.b.a;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.a.b.a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/a.class */
public class C0030a implements a.a.a.a.b.a {
    static {
        ___.___(3, C0030a.class);
        ____.___3_00(C0030a.class);
    }

    public static class_243 q(class_243 eyePos, class_238 boundingBox) {
        return p(eyePos, boundingBox.field_1323, boundingBox.field_1322, boundingBox.field_1321, boundingBox.field_1320, boundingBox.field_1325, boundingBox.field_1324);
    }

    public static class_2350 j(float yaw, float pitch) {
        float f = pitch * 0.017453292f;
        float f2 = (-yaw) * 0.017453292f;
        float fMethod_15374 = class_3532.method_15374(f);
        float fMethod_15362 = class_3532.method_15362(f);
        float fMethod_15375 = class_3532.method_15374(f2);
        float fMethod_15363 = class_3532.method_15362(f2);
        boolean z = fMethod_15375 > 0.0f;
        boolean z2 = fMethod_15374 < 0.0f;
        boolean z3 = fMethod_15363 > 0.0f;
        float f3 = z ? fMethod_15375 : -fMethod_15375;
        float f4 = z2 ? -fMethod_15374 : fMethod_15374;
        float f5 = z3 ? fMethod_15363 : -fMethod_15363;
        float f6 = f3 * fMethod_15362;
        float f7 = f5 * fMethod_15362;
        class_2350 class_2350Var = z ? class_2350.field_11034 : class_2350.field_11039;
        class_2350 class_2350Var2 = z2 ? class_2350.field_11036 : class_2350.field_11033;
        class_2350 class_2350Var3 = z3 ? class_2350.field_11035 : class_2350.field_11043;
        if (f3 > f5) {
            return f4 > f6 ? class_2350Var2 : class_2350Var;
        }
        return f4 > f7 ? class_2350Var2 : class_2350Var3;
    }

    public static class_243 m(class_1297 entity, float tickDelta) {
        return new class_243(entity.field_6014 + ((entity.method_23317() - entity.field_6014) * ((double) tickDelta)), entity.field_6036 + ((entity.method_23318() - entity.field_6036) * ((double) tickDelta)), entity.field_5969 + ((entity.method_23321() - entity.field_5969) * ((double) tickDelta)));
    }

    public static double d(double input) {
        return input * input;
    }

    public static double c(double value, int places) {
        return new BigDecimal(value).setScale(places, RoundingMode.HALF_UP).doubleValue();
    }

    public static class_243 s(class_1297 entity) {
        return q(Bh.field_1724.method_33571(), entity.method_5829());
    }

    public static class_2350 k(class_2338 pos, class_1309 entity) {
        if (Math.abs(entity.method_23317() - (((double) pos.method_10263()) + 0.5d)) < 2.0d && Math.abs(entity.method_23321() - (((double) pos.method_10260()) + 0.5d)) < 2.0d) {
            double dMethod_23318 = entity.method_23318() + ((double) entity.method_18381(entity.method_18376()));
            if (dMethod_23318 - ((double) pos.method_10264()) > 2.0d) {
                return class_2350.field_11036;
            }
            if (((double) pos.method_10264()) - dMethod_23318 > 0.0d) {
                return class_2350.field_11033;
            }
        }
        return entity.method_5735().method_10153();
    }

    public static class_243 p(class_243 pos, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        return new class_243(Math.max(minX, Math.min(pos.field_1352, maxX)), Math.max(minY, Math.min(pos.field_1351, maxY)), Math.max(minZ, Math.min(pos.field_1350, maxZ)));
    }

    public static double b(double value, double min, double max) {
        return value < min ? min : Math.min(value, max);
    }

    public static float e(float min, float max) {
        return (float) ((Math.random() * ((double) (max - min))) + ((double) min));
    }

    public static class_243 r(class_243 eyePos, class_2338 pos, class_2350 side) {
        double dB;
        double dB2;
        double dB3;
        double d = eyePos.field_1352;
        double d2 = eyePos.field_1351;
        double d3 = eyePos.field_1350;
        double dMethod_10263 = pos.method_10263();
        double dMethod_10264 = pos.method_10263() + 1;
        double dMethod_10265 = pos.method_10264();
        double dMethod_10266 = pos.method_10264() + 1;
        double dMethod_10260 = pos.method_10260();
        double dMethod_10261 = pos.method_10260() + 1;
        switch (x.f37a[side.ordinal()]) {
            case 1:
                dB3 = b(d, dMethod_10263, dMethod_10264);
                dB2 = b(d3, dMethod_10260, dMethod_10261);
                dB = dMethod_10265;
                break;
            case 2:
                dB3 = b(d, dMethod_10263, dMethod_10264);
                dB2 = b(d3, dMethod_10260, dMethod_10261);
                dB = dMethod_10266;
                break;
            case 3:
                dB3 = b(d, dMethod_10263, dMethod_10264);
                dB = b(d2, dMethod_10265, dMethod_10266);
                dB2 = dMethod_10260;
                break;
            case 4:
                dB3 = b(d, dMethod_10263, dMethod_10264);
                dB = b(d2, dMethod_10265, dMethod_10266);
                dB2 = dMethod_10261;
                break;
            case 5:
                dB = b(d2, dMethod_10265, dMethod_10266);
                dB2 = b(d3, dMethod_10260, dMethod_10261);
                dB3 = dMethod_10263;
                break;
            case 6:
                dB = b(d2, dMethod_10265, dMethod_10266);
                dB2 = b(d3, dMethod_10260, dMethod_10261);
                dB3 = dMethod_10264;
                break;
            default:
                return eyePos;
        }
        return new class_243(dB3, dB, dB2);
    }

    public static class_243 o(class_243 eye, class_243 bottom, double range, double boxSize, double step) {
        class_243 class_243Var = null;
        double d = boxSize / 2.0d;
        double d2 = Double.MAX_VALUE;
        boolean z = bottom.field_1352 < eye.field_1352;
        boolean z2 = bottom.field_1350 < eye.field_1350;
        double d3 = range * range;
        double d4 = 0.0d;
        while (true) {
            double d5 = d4;
            if (d5 > boxSize) {
                return class_243Var;
            }
            double d6 = 0.0d;
            while (true) {
                double d7 = d6;
                if (d7 <= d) {
                    double d8 = 0.0d;
                    while (true) {
                        double d9 = d8;
                        if (d9 <= d) {
                            double d10 = bottom.field_1351 + d5;
                            if (d5 != 0.0d && d10 > eye.field_1351) {
                                return class_243Var;
                            }
                            double d11 = bottom.field_1352 + (z ? d7 : -d7);
                            double d12 = bottom.field_1350 + (z2 ? d9 : -d9);
                            double d13 = d11 - eye.field_1352;
                            double d14 = d10 - eye.field_1351;
                            double d15 = d12 - eye.field_1350;
                            double d16 = (d13 * d13) + (d14 * d14) + (d15 * d15);
                            double d17 = d7 + d5 + d9;
                            if (d16 <= d3 && d17 < d2) {
                                d2 = d17;
                                class_243Var = new class_243(d11, d10, d12);
                            }
                            d8 = d9 + step;
                        }
                    }
                    d6 = d7 + step;
                }
            }
            d4 = d5 + step;
        }
    }

    public static float i(float previous, float current, float delta) {
        return previous + ((current - previous) * delta);
    }

    public static double f(double min, double max) {
        return (float) ((Math.random() * (max - min)) + min);
    }

    public static double h(double previous, double current, double delta) {
        return previous + ((current - previous) * delta);
    }

    public static float g(float angle) {
        return (float) ((((double) angle) * 3.141592653589793d) / 180.0d);
    }

    public static float a(float num, float min, float max) {
        return num < min ? min : Math.min(num, max);
    }

    public static double n(double x1, double y1, double z1, double x2, double y2, double z2) {
        double d = x2 - x1;
        double d2 = y2 - y1;
        double d3 = z2 - z1;
        return Math.sqrt((d * d) + (d2 * d2) + (d3 * d3));
    }

    public static class_243 l(class_1297 entity) {
        return m(entity, Bh.method_60646().method_60637(true));
    }
}
