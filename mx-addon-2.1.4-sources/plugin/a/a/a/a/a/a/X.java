package a.a.a.a.a.a;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1041;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/X.class */
public final class X extends Record {
    private final class_1041 P;

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, X.class), X.class, "window", "FIELD:La/a/a/a/a/a/X;->P:Lnet/minecraft/class_1041;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, X.class, Object.class), X.class, "window", "FIELD:La/a/a/a/a/a/X;->P:Lnet/minecraft/class_1041;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, X.class), X.class, "window", "FIELD:La/a/a/a/a/a/X;->P:Lnet/minecraft/class_1041;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public class_1041 W() {
        return this.P;
    }

    public X(class_1041 window) {
        this.P = window;
    }
}
