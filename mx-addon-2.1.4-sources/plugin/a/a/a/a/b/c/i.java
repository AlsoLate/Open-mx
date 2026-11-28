package a.a.a.a.b.c;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/c/i.class */
final class i extends Record {
    private final d ae;
    private final int U;
    private final int V;
    private final int T;
    private final char W;
    private final int S;

    public int aa() {
        return this.T;
    }

    public char ad() {
        return this.W;
    }

    public int ac() {
        return this.V;
    }

    public d am() {
        return this.ae;
    }

    public int ab() {
        return this.U;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, i.class, Object.class), i.class, "u;v;width;height;value;owner", "FIELD:La/a/a/a/b/c/i;->S:I", "FIELD:La/a/a/a/b/c/i;->T:I", "FIELD:La/a/a/a/b/c/i;->U:I", "FIELD:La/a/a/a/b/c/i;->V:I", "FIELD:La/a/a/a/b/c/i;->W:C", "FIELD:La/a/a/a/b/c/i;->ae:La/a/a/a/b/c/d;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    i(int u, int v, int width, int height, char value, d owner) {
        this.S = u;
        this.T = v;
        this.U = width;
        this.V = height;
        this.W = value;
        this.ae = owner;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, i.class), i.class, "u;v;width;height;value;owner", "FIELD:La/a/a/a/b/c/i;->S:I", "FIELD:La/a/a/a/b/c/i;->T:I", "FIELD:La/a/a/a/b/c/i;->U:I", "FIELD:La/a/a/a/b/c/i;->V:I", "FIELD:La/a/a/a/b/c/i;->W:C", "FIELD:La/a/a/a/b/c/i;->ae:La/a/a/a/b/c/d;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public int Z() {
        return this.S;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, i.class), i.class, "u;v;width;height;value;owner", "FIELD:La/a/a/a/b/c/i;->S:I", "FIELD:La/a/a/a/b/c/i;->T:I", "FIELD:La/a/a/a/b/c/i;->U:I", "FIELD:La/a/a/a/b/c/i;->V:I", "FIELD:La/a/a/a/b/c/i;->W:C", "FIELD:La/a/a/a/b/c/i;->ae:La/a/a/a/b/c/d;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }
}
