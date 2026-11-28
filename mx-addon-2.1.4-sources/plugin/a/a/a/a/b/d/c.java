package a.a.a.a.b.d;

import a.a.a.b.a.a.d.v;
import a.a.a.b.a.a.i.Q;
import dev.mx.addon.Addon;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_2248;
import net.minecraft.class_9334;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/d/c.class */
public class c implements a.a.a.a.b.a {
    static int Km;
    public static boolean Kn;
    static int kN;

    public static int Al(class_2248 block) {
        return xO(block.method_8389());
    }

    public static native int yV(class_1792 item);

    public static native void zY(int id);

    public static native void zX(int fromId);

    public static native int Ar(Predicate predicate);

    private static /* synthetic */ boolean Av(class_1799 x) {
        return !(x.method_7909() instanceof class_1747);
    }

    public static native boolean Am(class_1792 item, Class clazz);

    public static native int Aj();

    public static int pw(class_2248 blockIn) {
        return Ad(x -> {
            return (x.method_7909() instanceof class_1747) && x.method_7909().method_7711() == blockIn;
        });
    }

    private static native void zT(int slot, int selectedSlot);

    public static native int Ah(class_1291 targetEffect);

    public static native Map Ao();

    public static native void zR(int slot, int selectedSlot);

    public static int Ap(Predicate predicate) {
        if (Q.Vv.VA.u()) {
            return Aq(predicate);
        }
        if (v.Kz.AF() && Addon.j.Bf() != null && Addon.j.Bf().hh().u()) {
            for (int i = 1; i <= 4; i++) {
                if (predicate.test(v.Kz.AH(i))) {
                    return i;
                }
            }
        }
        int i2 = 35;
        while (i2 >= 0) {
            if (predicate.test(Aa(i2))) {
                return i2 < 9 ? i2 + 36 : i2;
            }
            i2--;
        }
        if (!v.Kz.AF()) {
            return -1;
        }
        if (Addon.j.Bf() != null && Addon.j.Bf().hh().u()) {
            return -1;
        }
        for (int i3 = 1; i3 <= 4; i3++) {
            if (predicate.test(v.Kz.AH(i3))) {
                return i3;
            }
        }
        return -1;
    }

    public static int Aq(Predicate predicate) {
        if (v.Kz.AF() && Addon.j.Bf() != null && Addon.j.Bf().hh().u()) {
            for (int i = 1; i <= 4; i++) {
                if (predicate.test(v.Kz.AH(i))) {
                    return i;
                }
            }
        }
        int i2 = 0;
        while (i2 < 36) {
            if (predicate.test(Aa(i2))) {
                return i2 < 9 ? i2 + 36 : i2;
            }
            i2++;
        }
        if (!v.Kz.AF()) {
            return -1;
        }
        if (Addon.j.Bf() != null && Addon.j.Bf().hh().u()) {
            return -1;
        }
        for (int i3 = 1; i3 <= 4; i3++) {
            if (predicate.test(v.Kz.AH(i3))) {
                return i3;
            }
        }
        return -1;
    }

    public static native int Af();

    private static /* synthetic */ boolean Az(class_1291 targetEffect, class_1799 x) {
        if (x.method_7909() != class_1802.field_8436) {
            return false;
        }
        Iterator it = ((class_1844) x.method_57825(class_9334.field_49651, class_1844.field_49274)).method_57397().iterator();
        while (it.hasNext()) {
            if (((class_1293) it.next()).method_5579().comp_349() == targetEffect) {
                return true;
            }
        }
        return false;
    }

    public static native void zU(int slot);

    public static class_1792 Ac(int i) {
        return Aa(i).method_7909();
    }

    public static native int Ag(Class clazz);

    public static native int zZ();

    public static int Ak() {
        return Ad(x -> {
            return (!(x.method_7909() instanceof class_1747) || a.a.a.a.b.i.f.JD(class_2248.method_9503(x.method_7909())) || x.method_7909() == class_1802.field_8786) ? false : true;
        });
    }

    public static native int px(Class clazz);

    public static class_1799 Ab(int id) {
        class_1703 class_1703Var;
        if (Bh.field_1724 != null && (class_1703Var = Bh.field_1724.field_7512) != null) {
            for (int i = 0; i < class_1703Var.field_7761.size(); i++) {
                class_1735 class_1735Var = (class_1735) class_1703Var.field_7761.get(i);
                if (class_1735Var.field_7874 == id) {
                    return class_1735Var.method_7677();
                }
            }
            return class_1799.field_8037;
        }
        return class_1799.field_8037;
    }

    private static /* synthetic */ boolean AB(class_1792 item, class_1799 x) {
        return x.method_7909() == item;
    }

    public static int An(class_1792 item) {
        return Aq(x -> {
            return x.method_7909() == item;
        });
    }

    public static int Ad(Predicate predicate) {
        for (int i = 0; i < 9; i++) {
            if (predicate.test(Aa(i))) {
                return i;
            }
        }
        return -1;
    }

    static {
        ___.___(313, c.class);
        ____.___313_340(c.class);
    }

    public static native void zV(int fromId, int toId);

    public static native void zW(int id);

    public static class_1799 Aa(int i) {
        return Bh.field_1724.method_31548().method_5438(i);
    }

    public static native int Ae();

    public static native int Ai(Class clazz);

    public static int pv(class_1792 input) {
        return Ad(x -> {
            return x.method_7909() == input;
        });
    }

    private static native boolean zQ(boolean isHighPriority);

    public static int xO(class_1792 item) {
        return Aq(x -> {
            return x.method_7909() == item;
        });
    }

    public static native void zS(int slot, int selectedSlot);
}
