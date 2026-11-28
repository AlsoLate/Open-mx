package a.a.a.b.a.b.b;

import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.i.H;
import a.a.a.b.a.a.i.P;
import java.awt.Color;
import java.util.function.BooleanSupplier;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b/a.class */
public class a extends a.a.a.b.a.b.a {
    private boolean i;
    private boolean j;
    private boolean h;
    private Color g;
    private final Color c;
    public boolean d;
    public boolean f;
    public boolean e;
    public static final float b = 4.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0031b f129a = new C0031b();

    public a e(boolean defaultRainbow) {
        this.h = defaultRainbow;
        this.d = defaultRainbow;
        return this;
    }

    public void b(Color value) {
        this.g = value;
    }

    public a(String name, int defaultValue, BooleanSupplier visibilityIn) {
        this(name, new Color(defaultValue, true), visibilityIn);
    }

    public Color a() {
        if (this.d) {
            H h = H.MH;
            if (this.j && h != null && h.mn.al() == P.oi) {
                Color hSBColor = Color.getHSBColor((float) ((Math.ceil(((System.currentTimeMillis() * h.mo.O()) + h.mq.O()) / 20.0d) % 360.0d) / 360.0d), h.mp.P() / 255.0f, 1.0f);
                b(new Color(hSBColor.getRed(), hSBColor.getGreen(), hSBColor.getBlue(), this.g.getAlpha()));
            } else {
                float[] fArrRGBtoHSB = Color.RGBtoHSB(this.g.getRed(), this.g.getGreen(), this.g.getBlue(), (float[]) null);
                Color hSBColor2 = Color.getHSBColor((float) (((((f129a.b() * 0.36d) * 4.0d) / 20.0d) % 361.0d) / 360.0d), fArrRGBtoHSB[1], fArrRGBtoHSB[2]);
                b(new Color(hSBColor2.getRed(), hSBColor2.getGreen(), hSBColor2.getBlue(), this.g.getAlpha()));
            }
        }
        return this.g;
    }

    public void c(int value) {
        this.g = new Color(value, true);
    }

    public boolean k() {
        return this.h;
    }

    public void d(boolean rainbow) {
        this.d = rainbow;
    }

    public a f(boolean value) {
        this.e = true;
        this.i = value;
        this.f = value;
        return this;
    }

    @Override // a.a.a.b.a.b.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a l(String chinese) {
        super.l(chinese);
        return this;
    }

    public a(String name, Color defaultValue) {
        super(name);
        this.d = false;
        this.e = false;
        this.f = false;
        this.h = false;
        this.i = false;
        this.j = true;
        this.g = defaultValue;
        this.c = defaultValue;
    }

    public a(String name) {
        this(name, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO));
        this.h = true;
    }

    public a g(boolean value) {
        this.j = value;
        return this;
    }

    public boolean j() {
        return this.i;
    }

    public a(String name, int defaultValue) {
        this(name, new Color(defaultValue, true));
    }

    public a(String name, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.d = false;
        this.e = false;
        this.f = false;
        this.h = false;
        this.i = false;
        this.j = true;
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO);
        this.g = color;
        this.c = color;
        this.h = true;
    }

    public Color i() {
        return this.c;
    }

    public a(String name, Color defaultValue, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.d = false;
        this.e = false;
        this.f = false;
        this.h = false;
        this.i = false;
        this.j = true;
        this.g = defaultValue;
        this.c = defaultValue;
    }
}
