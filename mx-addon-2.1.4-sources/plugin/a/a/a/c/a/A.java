package a.a.a.c.a;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/A.class */
public final class A extends Record {
    private final int N;
    private final double O;

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, A.class, Object.class), A.class, "armor;toughness", "FIELD:La/a/a/c/a/A;->N:I", "FIELD:La/a/a/c/a/A;->O:D").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public int U() {
        return this.N;
    }

    public A(int armor, double toughness) {
        this.N = armor;
        this.O = toughness;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, A.class), A.class, "armor;toughness", "FIELD:La/a/a/c/a/A;->N:I", "FIELD:La/a/a/c/a/A;->O:D").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, A.class), A.class, "armor;toughness", "FIELD:La/a/a/c/a/A;->N:I", "FIELD:La/a/a/c/a/A;->O:D").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public double V() {
        return this.O;
    }
}
