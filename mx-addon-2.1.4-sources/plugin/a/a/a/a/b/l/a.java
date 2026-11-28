package a.a.a.a.b.l;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/l/a.class */
public final class a extends Record {
    private final class_2338 m;
    private final class_2680 B;

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, a.class, Object.class), a.class, "pos;state", "FIELD:La/a/a/a/b/l/a;->m:Lnet/minecraft/class_2338;", "FIELD:La/a/a/a/b/l/a;->B:Lnet/minecraft/class_2680;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public class_2338 n() {
        return this.m;
    }

    public a(class_2338 pos, class_2680 state) {
        this.m = pos;
        this.B = state;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, a.class), a.class, "pos;state", "FIELD:La/a/a/a/b/l/a;->m:Lnet/minecraft/class_2338;", "FIELD:La/a/a/a/b/l/a;->B:Lnet/minecraft/class_2680;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, a.class), a.class, "pos;state", "FIELD:La/a/a/a/b/l/a;->m:Lnet/minecraft/class_2338;", "FIELD:La/a/a/a/b/l/a;->B:Lnet/minecraft/class_2680;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public class_2680 H() {
        return this.B;
    }
}
