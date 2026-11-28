package a.a.a.a.a.a;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/W.class */
public class W {
    private float b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final W f14a = new W();
    private boolean d;
    private float c;

    public void e(float pitch) {
        this.d = true;
        i(pitch);
    }

    public void h(float yaw) {
        this.b = yaw;
    }

    public void g(float yaw, float pitch) {
        c(yaw);
        e(pitch);
    }

    public void i(float pitch) {
        this.c = pitch;
    }

    public boolean f() {
        return this.d;
    }

    public void c(float yaw) {
        this.d = true;
        h(yaw);
    }

    private W() {
    }

    public static W a(float yaw, float pitch) {
        f14a.b = yaw;
        f14a.c = pitch;
        f14a.d = false;
        return f14a;
    }

    public float d() {
        return this.c;
    }

    public float b() {
        return this.b;
    }
}
