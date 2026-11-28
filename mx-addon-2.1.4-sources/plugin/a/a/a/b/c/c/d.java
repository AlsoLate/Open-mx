package a.a.a.b.c.c;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/c/d.class */
final class d extends Record {
    private final e A;
    private final float c;
    private final float d;
    private final float b;
    private final float z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f171a;

    public float b() {
        return this.b;
    }

    public float F() {
        return this.z;
    }

    public float d() {
        return this.d;
    }

    public e G() {
        return this.A;
    }

    public float c() {
        return this.c;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, d.class, Object.class), d.class, "atX;atY;r;g;elementCodec;toDraw", "FIELD:La/a/a/b/c/c/d;->a:F", "FIELD:La/a/a/b/c/c/d;->b:F", "FIELD:La/a/a/b/c/c/d;->c:F", "FIELD:La/a/a/b/c/c/d;->d:F", "FIELD:La/a/a/b/c/c/d;->z:F", "FIELD:La/a/a/b/c/c/d;->A:La/a/a/b/c/c/e;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    d(float atX, float atY, float r, float g, float elementCodec, e toDraw) {
        this.f171a = atX;
        this.b = atY;
        this.c = r;
        this.d = g;
        this.z = elementCodec;
        this.A = toDraw;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, d.class), d.class, "atX;atY;r;g;elementCodec;toDraw", "FIELD:La/a/a/b/c/c/d;->a:F", "FIELD:La/a/a/b/c/c/d;->b:F", "FIELD:La/a/a/b/c/c/d;->c:F", "FIELD:La/a/a/b/c/c/d;->d:F", "FIELD:La/a/a/b/c/c/d;->z:F", "FIELD:La/a/a/b/c/c/d;->A:La/a/a/b/c/c/e;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public float a() {
        return this.f171a;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, d.class), d.class, "atX;atY;r;g;elementCodec;toDraw", "FIELD:La/a/a/b/c/c/d;->a:F", "FIELD:La/a/a/b/c/c/d;->b:F", "FIELD:La/a/a/b/c/c/d;->c:F", "FIELD:La/a/a/b/c/c/d;->d:F", "FIELD:La/a/a/b/c/c/d;->z:F", "FIELD:La/a/a/b/c/c/d;->A:La/a/a/b/c/c/e;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }
}
