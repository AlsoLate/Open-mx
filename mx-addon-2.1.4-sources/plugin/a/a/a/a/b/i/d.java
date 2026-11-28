package a.a.a.a.b.i;

import net.minecraft.class_1799;
import net.minecraft.class_9279;
import net.minecraft.class_9334;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/i/d.class */
public class d {
    private static final int h = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static final int g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f64a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int f = 0;
    public static boolean $skidonion$1553964030;

    public static boolean a(class_1799 stack) {
        class_9279 class_9279Var;
        if (stack == null || stack.method_7960() || (class_9279Var = (class_9279) stack.method_57824(class_9334.field_49628)) == null || !class_9279Var.method_57450((String) c((char) 222953472))) {
            return false;
        }
        int iMethod_10550 = class_9279Var.method_57463().method_10550((String) c((char) (-957546496)));
        return iMethod_10550 == 1296 || iMethod_10550 == 1297 || iMethod_10550 == 1298 || iMethod_10550 == 1299 || iMethod_10550 == 1300 || iMethod_10550 == 1301 || iMethod_10550 == 1302;
    }

    static {
        ___.___(247, d.class);
        ____.___247_20(d.class);
    }

    public static String b(class_1799 stack) {
        class_9279 class_9279Var;
        if (stack == null || stack.method_7960() || (class_9279Var = (class_9279) stack.method_57824(class_9334.field_49628)) == null || !class_9279Var.method_57450((String) c((char) (-1715011584)))) {
            return null;
        }
        switch (class_9279Var.method_57463().method_10550((String) c((char) (-1046347776)))) {
            case 1296:
                return (String) c((char) 534249473);
            case 1297:
                return (String) c((char) (-790102014));
            case 1298:
                return (String) c((char) (-1487405053));
            case 1299:
                return (String) c((char) 1247936516);
            case 1300:
                return (String) c((char) 414646277);
            case 1301:
                return (String) c((char) 1349124102);
            case 1302:
                return (String) c((char) 1931345927);
            default:
                return null;
        }
    }

    private static native Object c(char c2);
}
