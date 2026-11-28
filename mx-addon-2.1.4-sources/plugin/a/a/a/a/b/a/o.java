package a.a.a.a.b.a;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/o.class */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f36a = new I(0);
    public double b = 0.0d;
    public double c = 0.0d;

    public double a(double target, long length, t ease) {
        if (target != this.c) {
            this.b += (this.c - this.b) * this.f36a.g(ease);
            this.c = target;
            this.f36a.a();
        }
        this.f36a.d(length);
        return this.b + ((this.c - this.b) * this.f36a.g(ease));
    }

    static {
        ___.___(113, o.class);
        ____.___113_20(o.class);
    }

    public void b() {
        this.b = 0.0d;
        this.c = 0.0d;
        this.f36a.a();
    }
}
