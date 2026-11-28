package a.a.a.a.b.b;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/p.class */
public final class p extends Record {
    private final float G;
    private final float F;
    private final float I;
    private final float H;

    public float P() {
        return this.I;
    }

    static {
        ___.___(365, p.class);
        ____.___365_10(p.class);
    }

    public float O() {
        return this.H;
    }

    public p(float x, float y, float x1, float y1) {
        this.F = x;
        this.G = y;
        this.H = x1;
        this.I = y1;
    }

    public float N() {
        return this.G;
    }

    public boolean L(double x, double y) {
        return x >= ((double) this.F) && x <= ((double) this.H) && y >= ((double) this.G) && y <= ((double) this.I);
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, p.class), p.class, "x;y;x1;y1", "FIELD:La/a/a/a/b/b/p;->F:F", "FIELD:La/a/a/a/b/b/p;->G:F", "FIELD:La/a/a/a/b/b/p;->H:F", "FIELD:La/a/a/a/b/b/p;->I:F").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, p.class), p.class, "x;y;x1;y1", "FIELD:La/a/a/a/b/b/p;->F:F", "FIELD:La/a/a/a/b/b/p;->G:F", "FIELD:La/a/a/a/b/b/p;->H:F", "FIELD:La/a/a/a/b/b/p;->I:F").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public float M() {
        return this.F;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, p.class, Object.class), p.class, "x;y;x1;y1", "FIELD:La/a/a/a/b/b/p;->F:F", "FIELD:La/a/a/a/b/b/p;->G:F", "FIELD:La/a/a/a/b/b/p;->H:F", "FIELD:La/a/a/a/b/b/p;->I:F").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }
}
