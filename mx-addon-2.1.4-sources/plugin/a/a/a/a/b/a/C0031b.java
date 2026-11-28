package a.a.a.a.b.a;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.a.b.a.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/b.class */
public class C0031b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f32a = -1;

    public boolean h(long ms) {
        return ms <= 0 || System.currentTimeMillis() - this.f32a >= ms;
    }

    static {
        ___.___(9, C0031b.class);
        ____.___9_10(C0031b.class);
    }

    public void g(long ms) {
        this.f32a = System.currentTimeMillis() - ms;
    }

    public C0031b() {
        a();
    }

    public boolean f(int ticks) {
        return h(((long) ticks) * 50);
    }

    public void a() {
        this.f32a = System.currentTimeMillis();
    }

    public long b() {
        return System.currentTimeMillis() - this.f32a;
    }

    public long c() {
        return System.currentTimeMillis() - this.f32a;
    }

    public boolean e(double ms) {
        return h((long) ms);
    }

    public boolean d(double s) {
        return h(((long) s) * 1000);
    }
}
