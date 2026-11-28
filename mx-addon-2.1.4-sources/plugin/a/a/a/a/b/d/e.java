package a.a.a.a.b.d;

import dev.mx.addon.asm.accessors.gp;
import dev.mx.addon.asm.accessors.ht;
import net.minecraft.class_1492;
import net.minecraft.class_1498;
import net.minecraft.class_1501;
import net.minecraft.class_1506;
import net.minecraft.class_1507;
import net.minecraft.class_1703;
import net.minecraft.class_1704;
import net.minecraft.class_1706;
import net.minecraft.class_1707;
import net.minecraft.class_1708;
import net.minecraft.class_1714;
import net.minecraft.class_1716;
import net.minecraft.class_1718;
import net.minecraft.class_1722;
import net.minecraft.class_1723;
import net.minecraft.class_1724;
import net.minecraft.class_1726;
import net.minecraft.class_1728;
import net.minecraft.class_1733;
import net.minecraft.class_3705;
import net.minecraft.class_3706;
import net.minecraft.class_3803;
import net.minecraft.class_3858;
import net.minecraft.class_3910;
import net.minecraft.class_3916;
import net.minecraft.class_3971;
import net.minecraft.class_481;
import net.minecraft.class_7706;
import net.minecraft.class_7923;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/d/e.class */
public class e implements a.a.a.a.b.a {
    public static final int UF = 0;
    public static final int UC = 0;
    public static final int UD = 0;
    public static final int Uz = 0;
    public static final int UA = 0;
    public static final int UB = 0;
    public static final int UE = 0;

    private static int Iq(int i) {
        if (Iy(i)) {
            return 30 + i;
        }
        if (Iz(i)) {
            return 3 + (i - 9);
        }
        return -1;
    }

    private static int Is(class_1703 handler, int i) {
        class_1501 entity = ((ht) handler).getEntity();
        if (entity instanceof class_1501) {
            int iMethod_6803 = entity.method_6803();
            if (Iy(i)) {
                return 2 + (3 * iMethod_6803) + 28 + i;
            }
            if (Iz(i)) {
                return 2 + (3 * iMethod_6803) + 1 + (i - 9);
            }
            return -1;
        }
        if ((entity instanceof class_1498) || (entity instanceof class_1506) || (entity instanceof class_1507)) {
            if (Iy(i)) {
                return 29 + i;
            }
            if (Iz(i)) {
                return 2 + (i - 9);
            }
            return -1;
        }
        if (!(entity instanceof class_1492)) {
            return -1;
        }
        boolean zMethod_6703 = ((class_1492) entity).method_6703();
        if (Iy(i)) {
            return (zMethod_6703 ? 44 : 29) + i;
        }
        if (Iz(i)) {
            return (zMethod_6703 ? 17 : 2) + (i - 9);
        }
        return -1;
    }

    public static boolean Iy(int i) {
        return i >= 0 && i <= 8;
    }

    private static int Iv() {
        return -1;
    }

    private static int In(int i) {
        if (Iy(i)) {
            return 32 + i;
        }
        if (Iz(i)) {
            return 5 + (i - 9);
        }
        return -1;
    }

    private static int Ih(int i) {
        if ((Bh.field_1755 instanceof class_481) && gp.getSelectedTab() == class_7923.field_44687.method_29107(class_7706.field_40206)) {
            return Ig(i);
        }
        return -1;
    }

    private static int Ii(int i, int rows) {
        if (Iy(i)) {
            return ((rows + 3) * 9) + i;
        }
        if (Iz(i)) {
            return (rows * 9) + (i - 9);
        }
        return -1;
    }

    private static int Il(int i) {
        if (Iy(i)) {
            return 36 + i;
        }
        if (Iz(i)) {
            return i;
        }
        return -1;
    }

    public static int If(int i) {
        if (Bh.field_1724 == null) {
            return -1;
        }
        class_1707 class_1707Var = Bh.field_1724.field_7512;
        if (class_1707Var instanceof class_1723) {
            return Ig(i);
        }
        if (class_1707Var instanceof class_481.class_483) {
            return Ih(i);
        }
        if (class_1707Var instanceof class_1707) {
            return Ii(i, class_1707Var.method_17388());
        }
        if (class_1707Var instanceof class_1714) {
            return Ij(i);
        }
        if (!(class_1707Var instanceof class_3858) && !(class_1707Var instanceof class_3705) && !(class_1707Var instanceof class_3706)) {
            if (class_1707Var instanceof class_1716) {
                return Il(i);
            }
            if (class_1707Var instanceof class_1718) {
                return Im(i);
            }
            if (class_1707Var instanceof class_1708) {
                return In(i);
            }
            if (class_1707Var instanceof class_1728) {
                return Io(i);
            }
            if (class_1707Var instanceof class_1704) {
                return Ip(i);
            }
            if (class_1707Var instanceof class_1706) {
                return Iq(i);
            }
            if (class_1707Var instanceof class_1722) {
                return Ir(i);
            }
            if (class_1707Var instanceof class_1733) {
                return Ii(i, 3);
            }
            if (class_1707Var instanceof class_1724) {
                return Is(class_1707Var, i);
            }
            if (class_1707Var instanceof class_3910) {
                return It(i);
            }
            if (class_1707Var instanceof class_3803) {
                return Iu(i);
            }
            if (class_1707Var instanceof class_3916) {
                return Iv();
            }
            if (class_1707Var instanceof class_1726) {
                return Iw(i);
            }
            if (class_1707Var instanceof class_3971) {
                return Ix(i);
            }
            return -1;
        }
        return Ik(i);
    }

    private static int Ir(int i) {
        if (Iy(i)) {
            return 32 + i;
        }
        if (Iz(i)) {
            return 5 + (i - 9);
        }
        return -1;
    }

    private static int Im(int i) {
        if (Iy(i)) {
            return 29 + i;
        }
        if (Iz(i)) {
            return 2 + (i - 9);
        }
        return -1;
    }

    public static int Ig(int i) {
        if (Iy(i)) {
            return 36 + i;
        }
        return IA(i) ? 5 + (i - 36) : i;
    }

    private static int It(int i) {
        if (Iy(i)) {
            return 30 + i;
        }
        if (Iz(i)) {
            return 3 + (i - 9);
        }
        return -1;
    }

    private static int Iw(int i) {
        if (Iy(i)) {
            return 31 + i;
        }
        if (Iz(i)) {
            return 4 + (i - 9);
        }
        return -1;
    }

    private static int Ip(int i) {
        if (Iy(i)) {
            return 28 + i;
        }
        if (Iz(i)) {
            return 1 + (i - 9);
        }
        return -1;
    }

    private static int Ik(int i) {
        if (Iy(i)) {
            return 30 + i;
        }
        if (Iz(i)) {
            return 3 + (i - 9);
        }
        return -1;
    }

    public static boolean IA(int i) {
        return i >= 36 && i <= 39;
    }

    static {
        ___.___(431, e.class);
        ____.___431_170(e.class);
    }

    private static int Io(int i) {
        if (Iy(i)) {
            return 30 + i;
        }
        if (Iz(i)) {
            return 3 + (i - 9);
        }
        return -1;
    }

    public static boolean Iz(int i) {
        return i >= 9 && i <= 35;
    }

    private static int Iu(int i) {
        if (Iy(i)) {
            return 30 + i;
        }
        if (Iz(i)) {
            return 3 + (i - 9);
        }
        return -1;
    }

    private static int Ix(int i) {
        if (Iy(i)) {
            return 29 + i;
        }
        if (Iz(i)) {
            return 2 + (i - 9);
        }
        return -1;
    }

    private static int Ij(int i) {
        if (Iy(i)) {
            return 37 + i;
        }
        if (Iz(i)) {
            return i + 1;
        }
        return -1;
    }
}
