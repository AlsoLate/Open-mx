package a.a.a.b.c.c;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/c/e.class */
final class e extends Record {
    private final c X;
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

    public c ae() {
        return this.X;
    }

    public int ab() {
        return this.U;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, e.class, Object.class), e.class, "u;v;width;height;value;owner", "FIELD:La/a/a/b/c/c/e;->S:I", "FIELD:La/a/a/b/c/c/e;->T:I", "FIELD:La/a/a/b/c/c/e;->U:I", "FIELD:La/a/a/b/c/c/e;->V:I", "FIELD:La/a/a/b/c/c/e;->W:C", "FIELD:La/a/a/b/c/c/e;->X:La/a/a/b/c/c/c;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    e(int u, int v, int width, int height, char value, c owner) {
        this.S = u;
        this.T = v;
        this.U = width;
        this.V = height;
        this.W = value;
        this.X = owner;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, e.class), e.class, "u;v;width;height;value;owner", "FIELD:La/a/a/b/c/c/e;->S:I", "FIELD:La/a/a/b/c/c/e;->T:I", "FIELD:La/a/a/b/c/c/e;->U:I", "FIELD:La/a/a/b/c/c/e;->V:I", "FIELD:La/a/a/b/c/c/e;->W:C", "FIELD:La/a/a/b/c/c/e;->X:La/a/a/b/c/c/c;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public int Z() {
        return this.S;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, e.class), e.class, "u;v;width;height;value;owner", "FIELD:La/a/a/b/c/c/e;->S:I", "FIELD:La/a/a/b/c/c/e;->T:I", "FIELD:La/a/a/b/c/c/e;->U:I", "FIELD:La/a/a/b/c/c/e;->V:I", "FIELD:La/a/a/b/c/c/e;->W:C", "FIELD:La/a/a/b/c/c/e;->X:La/a/a/b/c/c/c;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }
}
