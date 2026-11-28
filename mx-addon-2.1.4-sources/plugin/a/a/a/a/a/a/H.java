package a.a.a.a.a.a;

import net.minecraft.class_2338;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/H.class */
public class H {
    private class_2338 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final H f8a = new H();
    private int d;
    private int c;

    public class_2338 b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public static H a(class_2338 pos, int breakerId, int progress) {
        f8a.b = pos;
        f8a.c = breakerId;
        f8a.d = progress;
        return f8a;
    }

    public int d() {
        return this.d;
    }

    private H() {
    }
}
