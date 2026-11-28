package a.a.a.a.b.c;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/c/a.class */
final class a extends Record {
    private final i f;
    private final float c;
    private final float d;
    private final float b;
    private final float e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f49a;

    public float b() {
        return this.b;
    }

    public float e() {
        return this.e;
    }

    public float d() {
        return this.d;
    }

    public i f() {
        return this.f;
    }

    public float c() {
        return this.c;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, a.class, Object.class), a.class, "atX;atY;r;g;b;toDraw", "FIELD:La/a/a/a/b/c/a;->a:F", "FIELD:La/a/a/a/b/c/a;->b:F", "FIELD:La/a/a/a/b/c/a;->c:F", "FIELD:La/a/a/a/b/c/a;->d:F", "FIELD:La/a/a/a/b/c/a;->e:F", "FIELD:La/a/a/a/b/c/a;->f:La/a/a/a/b/c/i;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    a(float atX, float atY, float r, float g, float b, i toDraw) {
        this.f49a = atX;
        this.b = atY;
        this.c = r;
        this.d = g;
        this.e = b;
        this.f = toDraw;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, a.class), a.class, "atX;atY;r;g;b;toDraw", "FIELD:La/a/a/a/b/c/a;->a:F", "FIELD:La/a/a/a/b/c/a;->b:F", "FIELD:La/a/a/a/b/c/a;->c:F", "FIELD:La/a/a/a/b/c/a;->d:F", "FIELD:La/a/a/a/b/c/a;->e:F", "FIELD:La/a/a/a/b/c/a;->f:La/a/a/a/b/c/i;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public float a() {
        return this.f49a;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, a.class), a.class, "atX;atY;r;g;b;toDraw", "FIELD:La/a/a/a/b/c/a;->a:F", "FIELD:La/a/a/a/b/c/a;->b:F", "FIELD:La/a/a/a/b/c/a;->c:F", "FIELD:La/a/a/a/b/c/a;->d:F", "FIELD:La/a/a/a/b/c/a;->e:F", "FIELD:La/a/a/a/b/c/a;->f:La/a/a/a/b/c/i;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }
}
