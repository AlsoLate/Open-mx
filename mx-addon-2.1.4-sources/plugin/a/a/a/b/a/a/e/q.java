package a.a.a.b.a.a.e;

import net.minecraft.class_310;
import net.minecraft.class_3532;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/q.class */
class q {
    private int b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86a;
    public static final class_310 d = null;
    private final int c;

    static {
        ___.___(389, q.class);
        ____.___389_00(q.class);
    }

    public static double a(double value) {
        return 1.0d + (2.70158d * Math.pow(value - 1.0d, 3.0d)) + (1.70158d * Math.pow(value - 1.0d, 2.0d));
    }

    public void b(boolean update) {
        this.f86a = this.b;
        this.b = class_3532.method_15340(this.b + (update ? 1 : -1), 0, this.c);
    }

    public q() {
        this(10);
    }

    public double c() {
        return a((this.f86a + ((this.b - this.f86a) * a.a.a.a.b.b.o.Dz())) / this.c);
    }

    public q(int maxTick) {
        this.c = maxTick;
    }
}
