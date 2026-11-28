package a.a.a.a.b.a;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_243;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/H.class */
public final class H extends Record {
    private final class_243 Q;
    private final class_243 R;

    static {
        ___.___(402, H.class);
        ____.___402_00(H.class);
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, H.class, Object.class), H.class, "start;end", "FIELD:La/a/a/a/b/a/H;->Q:Lnet/minecraft/class_243;", "FIELD:La/a/a/a/b/a/H;->R:Lnet/minecraft/class_243;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public class_243 X() {
        return this.Q;
    }

    public H(class_243 start, class_243 end) {
        this.Q = start;
        this.R = end;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, H.class), H.class, "start;end", "FIELD:La/a/a/a/b/a/H;->Q:Lnet/minecraft/class_243;", "FIELD:La/a/a/a/b/a/H;->R:Lnet/minecraft/class_243;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, H.class), H.class, "start;end", "FIELD:La/a/a/a/b/a/H;->Q:Lnet/minecraft/class_243;", "FIELD:La/a/a/a/b/a/H;->R:Lnet/minecraft/class_243;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public class_243 Y() {
        return this.R;
    }
}
