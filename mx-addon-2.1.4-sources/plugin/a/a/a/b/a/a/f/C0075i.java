package a.a.a.b.a.a.f;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1511;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/i.class */
final class C0075i extends Record {
    private final class_1511 q;
    private final long r;

    static {
        ___.___(115, C0075i.class);
        ____.___115_00(C0075i.class);
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, C0075i.class, Object.class), C0075i.class, "entity;time", "FIELD:La/a/a/b/a/a/f/i;->q:Lnet/minecraft/class_1511;", "FIELD:La/a/a/b/a/a/f/i;->r:J").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public class_1511 r() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    C0075i(class_1511 entity, long time) {
        this.q = entity;
        this.r = time;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, C0075i.class), C0075i.class, "entity;time", "FIELD:La/a/a/b/a/a/f/i;->q:Lnet/minecraft/class_1511;", "FIELD:La/a/a/b/a/a/f/i;->r:J").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, C0075i.class), C0075i.class, "entity;time", "FIELD:La/a/a/b/a/a/f/i;->q:Lnet/minecraft/class_1511;", "FIELD:La/a/a/b/a/a/f/i;->r:J").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public long s() {
        return this.r;
    }
}
