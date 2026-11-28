package a.a.a.c.a;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/p.class */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f191a = 1.0f;
    public float b;

    public void c() {
        if (this.b != e()) {
            b();
        }
    }

    public float d() {
        return this.f191a;
    }

    public void a(float factor) {
        if (factor < 0.1f) {
            factor = 0.1f;
        }
        this.f191a = factor;
    }

    public void b() {
        float fE = e();
        this.f191a = fE;
        this.b = fE;
    }

    public float e() {
        if (a.a.a.b.a.a.c.l.AQ.bb()) {
            return a.a.a.b.a.a.c.l.AQ.AR.p() ? a.a.a.b.a.a.c.l.AQ.AS.P() : a.a.a.b.a.a.c.l.AQ.hd.P();
        }
        return 1.0f;
    }
}
