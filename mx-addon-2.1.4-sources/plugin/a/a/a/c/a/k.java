package a.a.a.c.a;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/k.class */
final class k extends Record {
    private final boolean o;
    private final long p;
    private final String l;

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, k.class, Object.class), k.class, "name;enabled;start", "FIELD:La/a/a/c/a/k;->l:Ljava/lang/String;", "FIELD:La/a/a/c/a/k;->o:Z", "FIELD:La/a/a/c/a/k;->p:J").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public String m() {
        return this.l;
    }

    public long q() {
        return this.p;
    }

    private k(String name, boolean enabled, long start) {
        this.l = name;
        this.o = enabled;
        this.p = start;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, k.class), k.class, "name;enabled;start", "FIELD:La/a/a/c/a/k;->l:Ljava/lang/String;", "FIELD:La/a/a/c/a/k;->o:Z", "FIELD:La/a/a/c/a/k;->p:J").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, k.class), k.class, "name;enabled;start", "FIELD:La/a/a/c/a/k;->l:Ljava/lang/String;", "FIELD:La/a/a/c/a/k;->o:Z", "FIELD:La/a/a/c/a/k;->p:J").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public boolean p() {
        return this.o;
    }
}
