package a.a.a.a.a.a;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/D.class */
public class D {
    private float b;
    private float c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f7a = new D();

    public void c(float yaw) {
        this.b = yaw;
    }

    public float d() {
        return this.c;
    }

    private D() {
    }

    public static D a(float yaw, float pitch) {
        f7a.b = yaw;
        f7a.c = pitch;
        return f7a;
    }

    public float b() {
        return this.b;
    }

    public void e(float pitch) {
        this.c = pitch;
    }
}
