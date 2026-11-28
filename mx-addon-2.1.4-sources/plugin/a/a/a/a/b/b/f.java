package a.a.a.a.b.b;

import a.a.a.b.a.a.i.R;
import net.minecraft.class_1074;
import net.minecraft.class_155;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_642;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/f.class */
public final class f {
    public static boolean $skidonion$1088158237;

    public static String a(class_310 mc) {
        if (R.Xp == null) {
            return (String) b((char) (-1286799360));
        }
        if (R.Xp.Xy.u()) {
            return R.Xp.Xz.ab();
        }
        StringBuilder sb = new StringBuilder((String) b((char) (-1856831487)));
        sb.append(' ').append(class_155.method_16673().method_48019());
        class_634 class_634VarMethod_1562 = mc.method_1562();
        if (class_634VarMethod_1562 != null && class_634VarMethod_1562.method_48296().method_10758()) {
            sb.append((String) b((char) (-2097938430)));
            class_642 class_642VarMethod_1558 = mc.method_1558();
            if (mc.method_1496()) {
                sb.append(class_1074.method_4662((String) b((char) 1583153155), new Object[0]));
            } else if (class_642VarMethod_1558 != null && class_642VarMethod_1558.method_52811()) {
                sb.append(class_1074.method_4662((String) b((char) (-683409404)), new Object[0]));
            } else if (class_642VarMethod_1558 == null || !class_642VarMethod_1558.method_2994()) {
                sb.append(class_1074.method_4662((String) b((char) (-2126249978)), new Object[0]));
            } else {
                sb.append(class_1074.method_4662((String) b((char) (-411631611)), new Object[0]));
            }
        }
        return sb.toString();
    }

    static {
        ___.___(127, f.class);
        ____.___127_10(f.class);
    }

    private f() {
    }

    private static native Object b(char c);
}
