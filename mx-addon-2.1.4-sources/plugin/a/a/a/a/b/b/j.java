package a.a.a.a.b.b;

import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.Kernel;
import java.util.Hashtable;
import org.bytedeco.ffmpeg.global.avcodec;
import org.jetbrains.annotations.NotNull;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/j.class */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f46a;
    protected Kernel b;
    public static boolean $skidonion$215174464;

    public static Kernel c(float radius) {
        int iCeil = (int) Math.ceil(radius);
        int i = (iCeil * 2) + 1;
        float[] fArr = new float[i];
        float f = radius / 3.0f;
        float f2 = 2.0f * f * f;
        float fSqrt = (float) Math.sqrt(6.2831855f * f);
        float f3 = radius * radius;
        float f4 = 0.0f;
        int i2 = 0;
        for (int i3 = -iCeil; i3 <= iCeil; i3++) {
            float f5 = i3 * i3;
            if (f5 > f3) {
                fArr[i2] = 0.0f;
            } else {
                fArr[i2] = ((float) Math.exp((-f5) / f2)) / fSqrt;
            }
            f4 += fArr[i2];
            i2++;
        }
        for (int i4 = 0; i4 < i; i4++) {
            fArr[i4] = fArr[i4] / f4;
        }
        return new Kernel(i, 1, fArr);
    }

    public static int b(int c) {
        if (c < 0) {
            return 0;
        }
        return Math.min(c, avcodec.AV_CODEC_ID_SGA_VIDEO);
    }

    public BufferedImage f(BufferedImage src, ColorModel dstCM) {
        if (dstCM == null) {
            dstCM = src.getColorModel();
        }
        return new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(src.getWidth(), src.getHeight()), dstCM.isAlphaPremultiplied(), (Hashtable) null);
    }

    public BufferedImage e(BufferedImage src, BufferedImage dst) {
        int width = src.getWidth();
        int height = src.getHeight();
        if (dst == null) {
            dst = f(src, null);
        }
        int[] iArr = new int[width * height];
        int[] iArr2 = new int[width * height];
        src.getRGB(0, 0, width, height, iArr, 0, width);
        if (this.f46a > 0.0f) {
            a(this.b, iArr, iArr2, width, height, true, true, false, 1);
            a(this.b, iArr2, iArr, height, width, true, false, true, 1);
        }
        dst.setRGB(0, 0, width, height, iArr, 0, width);
        return dst;
    }

    public void d(float radius) {
        this.f46a = radius;
        this.b = c(radius);
    }

    public String toString() {
        return (String) g((char) 890437632);
    }

    static {
        ___.___(204, j.class);
        ____.___204_60(j.class);
    }

    public static void a(@NotNull Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, boolean alpha, boolean premultiply, boolean unpremultiply, int edgeAction) {
        float[] kernelData = kernel.getKernelData((float[]) null);
        int width2 = kernel.getWidth() / 2;
        for (int i = 0; i < height; i++) {
            int i2 = i;
            int i3 = i * width;
            for (int i4 = 0; i4 < width; i4++) {
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                float f4 = 0.0f;
                for (int i5 = -width2; i5 <= width2; i5++) {
                    float f5 = kernelData[width2 + i5];
                    if (f5 != 0.0f) {
                        int i6 = i4 + i5;
                        if (i6 < 0) {
                            if (edgeAction == 1) {
                                i6 = 0;
                            } else if (edgeAction == 2) {
                                i6 = (i4 + width) % width;
                            }
                        } else if (i6 >= width) {
                            if (edgeAction == 1) {
                                i6 = width - 1;
                            } else if (edgeAction == 2) {
                                i6 = (i4 + width) % width;
                            }
                        }
                        int i7 = inPixels[i3 + i6];
                        int i8 = (i7 >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO;
                        int i9 = (i7 >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO;
                        int i10 = (i7 >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO;
                        int i11 = i7 & avcodec.AV_CODEC_ID_SGA_VIDEO;
                        if (premultiply) {
                            float f6 = i8 * 0.003921569f;
                            i9 = (int) (i9 * f6);
                            i10 = (int) (i10 * f6);
                            i11 = (int) (i11 * f6);
                        }
                        f4 += f5 * i8;
                        f += f5 * i9;
                        f2 += f5 * i10;
                        f3 += f5 * i11;
                    }
                }
                if (unpremultiply && f4 != 0.0f && f4 != 255.0f) {
                    float f7 = 255.0f / f4;
                    f *= f7;
                    f2 *= f7;
                    f3 *= f7;
                }
                outPixels[i2] = ((alpha ? b((int) (((double) f4) + 0.5d)) : avcodec.AV_CODEC_ID_SGA_VIDEO) << 24) | (b((int) (((double) f) + 0.5d)) << 16) | (b((int) (((double) f2) + 0.5d)) << 8) | b((int) (((double) f3) + 0.5d));
                i2 += height;
            }
        }
    }

    public j(float radius) {
        d(radius);
    }

    private static native Object g(char c);
}
