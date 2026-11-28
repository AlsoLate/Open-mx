package a.a.a.b.c.f.a;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1792;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/f/a/b.class */
final class b extends Record {
    private final float K;
    private final float J;
    private final String M;
    private final class_1792 L;

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, b.class, Object.class), b.class, "id;offset;item;key", "FIELD:La/a/a/b/c/f/a/b;->J:F", "FIELD:La/a/a/b/c/f/a/b;->K:F", "FIELD:La/a/a/b/c/f/a/b;->L:Lnet/minecraft/class_1792;", "FIELD:La/a/a/b/c/f/a/b;->M:Ljava/lang/String;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, b.class), b.class, "id;offset;item;key", "FIELD:La/a/a/b/c/f/a/b;->J:F", "FIELD:La/a/a/b/c/f/a/b;->K:F", "FIELD:La/a/a/b/c/f/a/b;->L:Lnet/minecraft/class_1792;", "FIELD:La/a/a/b/c/f/a/b;->M:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public class_1792 S() {
        return this.L;
    }

    public float R() {
        return this.K;
    }

    public float Q() {
        return this.J;
    }

    public String T() {
        return this.M;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, b.class), b.class, "id;offset;item;key", "FIELD:La/a/a/b/c/f/a/b;->J:F", "FIELD:La/a/a/b/c/f/a/b;->K:F", "FIELD:La/a/a/b/c/f/a/b;->L:Lnet/minecraft/class_1792;", "FIELD:La/a/a/b/c/f/a/b;->M:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    /* JADX INFO: Access modifiers changed from: private */
    b(float id, float offset, class_1792 item, String key) {
        this.J = id;
        this.K = offset;
        this.L = item;
        this.M = key;
    }
}
