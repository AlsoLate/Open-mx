package a.a.a.b.c;

import a.a.a.b.a.a.f.C0074h;
import a.a.a.b.a.a.h.D;
import a.a.a.b.a.a.h.aP;
import net.minecraft.class_1297;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/g.class */
public final class g {
    private static class_1297 b;
    private static long c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f183a = 400;

    public static void b() {
        b = null;
        c = 0L;
    }

    private static class_1657 c() {
        C0074h c0074h = C0074h.ld;
        if (c0074h != null && c0074h.bb()) {
            class_1657 class_1657VarLB = c0074h.lB();
            if (class_1657VarLB instanceof class_1657) {
                class_1657 class_1657Var = class_1657VarLB;
                if (d(class_1657Var)) {
                    return class_1657Var;
                }
            }
        }
        D d = D.wb;
        if (d != null && d.bb() && !d.iV.e(500.0d)) {
            class_1657 class_1657Var2 = d.xD;
            if (class_1657Var2 instanceof class_1657) {
                class_1657 class_1657Var3 = class_1657Var2;
                if (d(class_1657Var3)) {
                    return class_1657Var3;
                }
            }
        }
        class_1657 class_1657Var4 = aP.Lm;
        if (!(class_1657Var4 instanceof class_1657)) {
            return null;
        }
        class_1657 class_1657Var5 = class_1657Var4;
        if (d(class_1657Var5)) {
            return class_1657Var5;
        }
        return null;
    }

    public static class_1657 a(boolean allowSelfWhenGui) {
        class_1657 class_1657VarC = c();
        if (class_1657VarC != null) {
            b = class_1657VarC;
            c = System.currentTimeMillis();
            return class_1657VarC;
        }
        class_1657 class_1657Var = b;
        if (class_1657Var instanceof class_1657) {
            class_1657 class_1657Var2 = class_1657Var;
            if (d(class_1657Var2) && System.currentTimeMillis() - c <= 400) {
                return class_1657Var2;
            }
        }
        b = null;
        if (allowSelfWhenGui) {
            return a.a.a.a.b.a.Bh.field_1724;
        }
        return null;
    }

    private static boolean d(class_1657 player) {
        if (player == null || player.method_29504()) {
            return false;
        }
        if (player == a.a.a.a.b.a.Bh.field_1724) {
            return true;
        }
        return (a.a.a.a.b.a.Bh.field_1687 == null || a.a.a.a.b.a.Bh.field_1687.method_18470(player.method_5667()) == null) ? false : true;
    }

    private g() {
    }
}
