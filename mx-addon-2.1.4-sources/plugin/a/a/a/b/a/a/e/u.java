package a.a.a.b.a.a.e;

import net.minecraft.class_310;
import net.minecraft.class_3532;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/u.class */
class u {
    private int f;
    private double c;
    private double d;
    private final int b;
    private int e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final class_310 f87a = null;

    static {
        ___.___(472, u.class);
        ____.___472_00(u.class);
    }

    public static double b(double value) {
        return Math.sqrt(1.0d - Math.pow(value - 1.0d, 2.0d));
    }

    public void c(double value) {
        if (value != this.d) {
            this.e = 0;
            this.f = 0;
            this.c = this.d;
            this.d = value;
        }
    }

    public u(int maxTicks) {
        this.b = maxTicks;
    }

    public u() {
        this(5);
    }

    public void a() {
        this.e = this.f;
        this.f = class_3532.method_15340(this.f + 1, 0, this.b);
    }

    public double d() {
        return this.c + ((this.d - this.c) * b(((double) (this.e + ((this.f - this.e) * a.a.a.a.b.b.o.Dz()))) / ((double) this.b)));
    }
}
