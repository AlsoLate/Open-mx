package a.a.a.a.a.a;

import net.minecraft.class_1309;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/K.class */
public class K {
    private long h;
    private double d;
    private double e;
    private float g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final K f9a = new K();
    private class_1309 b;
    private double c;
    private float f;

    public long h() {
        return this.h;
    }

    public float g() {
        return this.g;
    }

    private K() {
    }

    public float f() {
        return this.f;
    }

    public static K a(class_1309 entity, double x, double y, double z, float yRot, float xRot, long lastLerp) {
        f9a.b = entity;
        f9a.c = x;
        f9a.d = y;
        f9a.e = z;
        f9a.f = yRot;
        f9a.g = xRot;
        f9a.h = lastLerp;
        return f9a;
    }

    public double b() {
        return this.c;
    }

    public double c() {
        return this.d;
    }

    public class_1309 e() {
        return this.b;
    }

    public double d() {
        return this.e;
    }
}
