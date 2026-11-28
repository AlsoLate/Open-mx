package a.a.a.a.b.b;

import a.a.a.b.a.a.g.P;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_9334;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/e.class */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f43a = 0;
    private static final class_1799 b = null;

    public static boolean c(class_1657 player) {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        return player != null && class_310VarMethod_1551.field_1724 != null && player == class_310VarMethod_1551.field_1724 && a() && player.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833);
    }

    public static boolean b(class_1309 entity) {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (entity == null || class_310VarMethod_1551.field_1724 == null || entity != class_310VarMethod_1551.field_1724 || !a() || entity.method_6003() <= 0) {
            return false;
        }
        return entity.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833);
    }

    public static class_1799 f() {
        return b.method_7972();
    }

    public static class_1799 e(class_1799 stack) {
        return (!a() || stack == null || stack.method_7960() || !stack.method_31574(class_1802.field_8833)) ? stack : f();
    }

    public static int d(class_1657 player) {
        int iMethod_6096 = player.method_6096();
        if (c(player)) {
            return 20;
        }
        return iMethod_6096;
    }

    private static class_1799 g() {
        class_1799 class_1799Var = new class_1799(class_1802.field_22028);
        class_1799Var.method_57379(class_9334.field_49641, true);
        return class_1799Var;
    }

    static {
        ___.___(112, e.class);
        ____.___112_60(e.class);
    }

    public static boolean a() {
        return P.JB != null && P.JB.bb();
    }

    private e() {
    }
}
