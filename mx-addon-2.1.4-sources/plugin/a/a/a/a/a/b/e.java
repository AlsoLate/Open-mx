package a.a.a.a.a.b;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/b/e.class */
final class e extends Record {
    private final d w;

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, e.class), e.class, "factory", "FIELD:La/a/a/a/a/b/e;->w:La/a/a/a/a/b/d;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, e.class, Object.class), e.class, "factory", "FIELD:La/a/a/a/a/b/e;->w:La/a/a/a/a/b/d;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, e.class), e.class, "factory", "FIELD:La/a/a/a/a/b/e;->w:La/a/a/a/a/b/d;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public d C() {
        return this.w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    e(d factory) {
        this.w = factory;
    }
}
