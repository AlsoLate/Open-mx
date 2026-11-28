package a.a.a.c.a;

import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.f.P;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/E.class */
public class E {
    public double e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public class_2338 f186a;
    private final int b;
    public final a.a.a.a.b.a.I c;
    public boolean f = false;
    public boolean g = false;
    public final C0031b d = new C0031b();

    public class_1297 a() {
        if (a.a.a.a.b.a.Bh.field_1687 == null) {
            return null;
        }
        class_1297 class_1297VarMethod_8469 = a.a.a.a.b.a.Bh.field_1687.method_8469(this.b);
        if (class_1297VarMethod_8469 instanceof class_1657) {
            return class_1297VarMethod_8469;
        }
        return null;
    }

    public E(class_2338 pos, int entityId, boolean extraBreak) {
        this.f186a = pos;
        this.b = entityId;
        this.e = Math.max(P.HH(pos, extraBreak), 50.0d);
        this.c = new a.a.a.a.b.a.I((long) this.e);
    }
}
