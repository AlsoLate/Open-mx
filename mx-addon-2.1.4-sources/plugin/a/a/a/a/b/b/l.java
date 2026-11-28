package a.a.a.a.b.b;

import java.awt.Color;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/l.class */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f47a = null;
    private static final int[] b = null;
    public static boolean $skidonion$1572218376;

    public static int e(int color, int alpha) {
        return (color & 16777215) | (alpha << 24);
    }

    public static Color d(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, alpha), 0));
    }

    public static String h(String text, Color start, Color end) {
        return j(text, start, end, false);
    }

    public static Color b(float f, float f2, float f3, float f4) {
        float f5;
        if (f2 < 0.0f || f2 > 100.0f) {
            throw new IllegalArgumentException((String) p((char) 694353920));
        }
        if (f3 < 0.0f || f3 > 100.0f) {
            throw new IllegalArgumentException((String) p((char) (-2134114303)));
        }
        if (f4 < 0.0f || f4 > 1.0f) {
            throw new IllegalArgumentException((String) p((char) (-1372979198)));
        }
        float f6 = f % 360.0f;
        if (f3 < 0.5d) {
            f5 = f3 * (1.0f + f2);
        } else {
            float f7 = f3 / 100.0f;
            f3 = f7;
            float f8 = f2 / 100.0f;
            f5 = (f7 + f8) - (f8 * f3);
        }
        float f9 = f5;
        float f10 = (2.0f * f3) - f9;
        float f11 = f6 / 360.0f;
        return new Color(Math.min(Math.max(0.0f, c(f10, f9, f11 + 0.33333334f)), 1.0f), Math.min(Math.max(0.0f, c(f10, f9, f11)), 1.0f), Math.min(Math.max(0.0f, c(f10, f9, f11 - 0.33333334f)), 1.0f), f4);
    }

    public static String m(Color color) {
        StringBuilder sb = new StringBuilder(14);
        sb.append((char) 167).append('x');
        sb.append((char) 167).append(l(color.getRed() >> 4));
        sb.append((char) 167).append(l(color.getRed() & 15));
        sb.append((char) 167).append(l(color.getGreen() >> 4));
        sb.append((char) 167).append(l(color.getGreen() & 15));
        sb.append((char) 167).append(l(color.getBlue() >> 4));
        sb.append((char) 167).append(l(color.getBlue() & 15));
        return sb.toString();
    }

    public static String k(String text, Color start, Color end, boolean animated, double speed) {
        if (text == null || text.isEmpty()) {
            return (String) p((char) (-1210253309));
        }
        int length = text.length();
        StringBuilder sb = new StringBuilder(length * 14);
        double dCurrentTimeMillis = animated ? ((System.currentTimeMillis() % 4000) / 4000.0d) * Math.max(0.0d, speed) : 0.0d;
        for (int i = 0; i < length; i++) {
            char cCharAt = text.charAt(i);
            if (cCharAt == ' ') {
                sb.append(cCharAt);
            } else {
                double d = length <= 1 ? 0.0d : ((double) i) / ((double) (length - 1));
                Color colorA = a(start, end, animated ? (d + dCurrentTimeMillis) % 1.0d : d);
                sb.append((char) 167).append('x');
                sb.append((char) 167).append(l(colorA.getRed() >> 4));
                sb.append((char) 167).append(l(colorA.getRed() & 15));
                sb.append((char) 167).append(l(colorA.getGreen() >> 4));
                sb.append((char) 167).append(l(colorA.getGreen() & 15));
                sb.append((char) 167).append(l(colorA.getBlue() >> 4));
                sb.append((char) 167).append(l(colorA.getBlue() & 15));
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    static {
        ___.___(210, l.class);
        ____.___210_70(l.class);
    }

    private static char l(int nibble) {
        return ((String) p((char) 2068119556)).charAt(nibble & 15);
    }

    public static Color f(Color startColor, Color endColor, double index, int count, double speed) {
        return a(startColor, endColor, Math.abs((((((System.currentTimeMillis() * speed) % 2000.0d) / ((double) Float.intBitsToFloat(Float.floatToIntBits(0.0013786979f) ^ 2127476077))) + ((index / ((double) count)) * ((double) Float.intBitsToFloat(Float.floatToIntBits(0.09192204f) ^ 2109489567)))) % ((double) Float.intBitsToFloat(Float.floatToIntBits(0.7858098f) ^ 2135501525))) - ((double) Float.intBitsToFloat(Float.floatToIntBits(6.46708f) ^ 2135880274))) % ((double) Float.intBitsToFloat(Float.floatToIntBits(0.8992331f) ^ 2137404452)));
    }

    public static Color g(Color color, double index, int count, double speed) {
        float[] fArr = {0.0f, 0.0f, (float) ((((double) Float.intBitsToFloat(Float.floatToIntBits(18.996923f) ^ 2123889075)) + (((double) Float.intBitsToFloat(Float.floatToIntBits(2.7958195f) ^ 2134044341)) * dAbs)) % ((double) Float.intBitsToFloat(Float.floatToIntBits(0.8992331f) ^ 2137404452)))};
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArr);
        double dAbs = Math.abs((((((System.currentTimeMillis() * speed) % 2000.0d) / ((double) Float.intBitsToFloat(Float.floatToIntBits(0.0013786979f) ^ 2127476077))) + ((index / ((double) count)) * ((double) Float.intBitsToFloat(Float.floatToIntBits(0.09192204f) ^ 2109489567)))) % ((double) Float.intBitsToFloat(Float.floatToIntBits(0.7858098f) ^ 2135501525))) - ((double) Float.intBitsToFloat(Float.floatToIntBits(6.46708f) ^ 2135880274)));
        return new Color(Color.HSBtoRGB(fArr[0], fArr[1], fArr[2]));
    }

    public static String o(Color color) {
        return "§" + n(color);
    }

    public static char n(Color color) {
        int i = 0;
        double d = Double.MAX_VALUE;
        for (int i2 = 0; i2 < b.length; i2++) {
            int i3 = b[i2];
            int red = ((i3 >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) - color.getRed();
            int green = ((i3 >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) - color.getGreen();
            int blue = (i3 & avcodec.AV_CODEC_ID_SGA_VIDEO) - color.getBlue();
            double d2 = (red * red) + (green * green) + (blue * blue);
            if (d2 < d) {
                d = d2;
                i = i2;
            }
        }
        return f47a[i];
    }

    public static String i(String text, Color start, Color end, double speed) {
        return k(text, start, end, true, speed);
    }

    public static Color a(Color startColor, Color endColor, double progress) {
        double dMin = Math.min(Math.max(progress, 0.0d), 1.0d);
        int red = startColor.getRed();
        int green = startColor.getGreen();
        int blue = startColor.getBlue();
        int alpha = startColor.getAlpha();
        return new Color(Math.min((int) (((double) red) + (((double) (endColor.getRed() - red)) * dMin)), avcodec.AV_CODEC_ID_SGA_VIDEO), Math.min((int) (((double) green) + (((double) (endColor.getGreen() - green)) * dMin)), avcodec.AV_CODEC_ID_SGA_VIDEO), Math.min((int) (((double) blue) + (((double) (endColor.getBlue() - blue)) * dMin)), avcodec.AV_CODEC_ID_SGA_VIDEO), Math.min((int) (((double) alpha) + (((double) (endColor.getAlpha() - alpha)) * dMin)), avcodec.AV_CODEC_ID_SGA_VIDEO));
    }

    private static float c(float f, float f2, float f3) {
        if (f3 < 0.0f) {
            f3 += 1.0f;
        }
        if (f3 > 1.0f) {
            f3 -= 1.0f;
        }
        if (6.0f * f3 < 1.0f) {
            return f + ((f2 - f) * 6.0f * f3);
        }
        if (2.0f * f3 < 1.0f) {
            return f2;
        }
        return 3.0f * f3 < 2.0f ? f + ((f2 - f) * 6.0f * (0.6666667f - f3)) : f;
    }

    public static String j(String text, Color start, Color end, boolean animated) {
        return k(text, start, end, animated, 1.0d);
    }

    private static native Object p(char c);
}
