package a.a.a.b.a.a.i;

import a.a.a.a.b.a.C0031b;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.i.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/d.class */
class C0163d {
    final /* synthetic */ R g;
    private final int d;
    private String f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0031b f124a = new C0031b();
    private final a.a.a.a.b.a.o b = new a.a.a.a.b.a.o();
    private final a.a.a.a.b.a.o c = new a.a.a.a.b.a.o();
    private double e = 0.0d;

    static {
        ___.___(73, C0163d.class);
        ____.___73_00(C0163d.class);
    }

    public double b() {
        if (this.f124a.b() > this.g.XN.Q()) {
            return 1.0d - this.b.a(1.0d, this.g.XM.Q(), (a.a.a.a.b.a.t) this.g.XE.al());
        }
        return 1.0d;
    }

    public double c() {
        return (1.0d - this.c.a(1.0d, 300L, (a.a.a.a.b.a.t) this.g.XE.al())) * 20.0d * ((double) (this.g.XK.aq(I.kJ) ? -1 : 1));
    }

    public void a(int index, int yOffset) {
        this.e += (((double) (index * yOffset)) - this.e) * 0.3d;
    }

    public boolean d() {
        return this.f124a.b() >= ((long) this.g.XN.Q()) + ((long) this.g.XM.Q());
    }

    public C0163d(R r, String message, int id) {
        this.g = r;
        this.f = message;
        this.d = id;
        this.f124a.a();
    }
}
