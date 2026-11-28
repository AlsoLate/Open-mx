package a.a.a.c.a;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/F.class */
public final class F extends Record {
    private final Runnable ab;
    private final EnumC0181d ac;

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, F.class, Object.class), F.class, "task;shader", "FIELD:La/a/a/c/a/F;->ab:Ljava/lang/Runnable;", "FIELD:La/a/a/c/a/F;->ac:La/a/a/c/a/d;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public Runnable ai() {
        return this.ab;
    }

    public F(Runnable task, EnumC0181d shader) {
        this.ab = task;
        this.ac = shader;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, F.class), F.class, "task;shader", "FIELD:La/a/a/c/a/F;->ab:Ljava/lang/Runnable;", "FIELD:La/a/a/c/a/F;->ac:La/a/a/c/a/d;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, F.class), F.class, "task;shader", "FIELD:La/a/a/c/a/F;->ab:Ljava/lang/Runnable;", "FIELD:La/a/a/c/a/F;->ac:La/a/a/c/a/d;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public EnumC0181d aj() {
        return this.ac;
    }
}
