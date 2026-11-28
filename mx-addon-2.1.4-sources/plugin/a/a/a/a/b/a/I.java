package a.a.a.a.b.a;

import okhttp3.internal.http.StatusLine;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/I.class */
public class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f30a;
    private long b;

    protected long c() {
        return System.currentTimeMillis() - this.b;
    }

    public boolean b() {
        return c() >= this.f30a;
    }

    public double f() {
        return 1.0d - ((1.0d - e()) * (1.0d - e()));
    }

    public double e() {
        if (b()) {
            return 1.0d;
        }
        return c() / this.f30a;
    }

    public void d(long length) {
        this.f30a = length;
    }

    public double g(t easing) {
        return easing.f(e());
    }

    static {
        ___.___(StatusLine.HTTP_MISDIRECTED_REQUEST, I.class);
        ____.___421_60(I.class);
    }

    public void a() {
        this.b = System.currentTimeMillis();
    }

    public I(long ms) {
        this.f30a = ms;
        a();
    }
}
