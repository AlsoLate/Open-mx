package a.a.a.c.a;

import a.a.a.b.a.a.h.C0127ao;
import dev.mx.addon.Addon;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_3532;

/* JADX INFO: renamed from: a.a.a.c.a.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/c.class */
public class C0180c implements a.a.a.a.b.a {
    public class_2338 hb(float range, boolean doubleHole, boolean any, boolean up) {
        class_2338 class_2338Var = null;
        double d = range + 1.0f;
        for (class_2338 class_2338Var2 : a.a.a.a.b.i.f.Jz(range, Bh.field_1724.method_19538())) {
            if ((class_2338Var2.method_10263() == Bh.field_1724.method_31477() && class_2338Var2.method_10260() == Bh.field_1724.method_31479()) || up || class_2338Var2.method_10264() + 1 <= Bh.field_1724.method_23318()) {
                if (Addon.f.ha(class_2338Var2, true, true, any) || (doubleHole && hc(class_2338Var2))) {
                    if (class_2338Var2.method_10264() - Bh.field_1724.method_31478() <= 1) {
                        double dMethod_15355 = class_3532.method_15355((float) Bh.field_1724.method_5649(((double) class_2338Var2.method_10263()) + 0.5d, ((double) class_2338Var2.method_10264()) + 0.5d, ((double) class_2338Var2.method_10260()) + 0.5d));
                        if (class_2338Var == null || dMethod_15355 < d) {
                            class_2338Var = class_2338Var2;
                            d = dMethod_15355;
                        }
                    }
                }
            }
        }
        return class_2338Var;
    }

    public boolean ha(class_2338 pos, boolean canStand, boolean checkTrap, boolean anyBlock) {
        int i = 0;
        for (class_2350 class_2350Var : class_2350.values()) {
            if (class_2350Var != class_2350.field_11036 && class_2350Var != class_2350.field_11033 && ((anyBlock && !Bh.field_1687.method_22347(pos.method_10093(class_2350Var))) || Addon.f.he(pos.method_10093(class_2350Var)))) {
                i++;
            }
        }
        return (!checkTrap || (Bh.field_1687.method_22347(pos) && Bh.field_1687.method_22347(pos.method_10084()) && Bh.field_1687.method_22347(pos.method_10086(1)) && Bh.field_1687.method_22347(pos.method_10086(2)) && ((Bh.field_1724.method_31478() - 1 <= pos.method_10264() || Bh.field_1687.method_22347(pos.method_10086(3))) && (Bh.field_1724.method_31478() - 2 <= pos.method_10264() || Bh.field_1687.method_22347(pos.method_10086(4)))))) && i > 3 && (!canStand || a.a.a.a.b.i.f.JE(new class_238(pos.method_10069(0, -1, 0))));
    }

    public boolean he(class_2338 pos) {
        return hf(Bh.field_1687.method_8320(pos).method_26204());
    }

    public class_2350 hd(class_2338 pos) {
        if (!he(pos.method_10074()) || !Bh.field_1687.method_22347(pos) || !Bh.field_1687.method_22347(pos.method_10084()) || !Bh.field_1687.method_22347(pos.method_10086(2))) {
            return null;
        }
        int i = 0;
        class_2350 class_2350Var = null;
        for (class_2350 class_2350Var2 : class_2350.values()) {
            if (class_2350Var2 != class_2350.field_11036 && class_2350Var2 != class_2350.field_11033) {
                if (he(pos.method_10093(class_2350Var2))) {
                    i++;
                } else {
                    int i2 = 0;
                    for (class_2350 class_2350Var3 : class_2350.values()) {
                        if (class_2350Var3 != class_2350.field_11033 && class_2350Var3 != class_2350Var2.method_10153() && he(pos.method_10093(class_2350Var2).method_10093(class_2350Var3))) {
                            i2++;
                        }
                    }
                    if (i2 == 4) {
                        i++;
                    } else {
                        class_2350Var = class_2350Var2;
                    }
                }
            }
        }
        if (i == 3) {
            return class_2350Var;
        }
        return null;
    }

    public boolean hc(class_2338 pos) {
        class_2350 class_2350VarHd = hd(pos);
        return (class_2350VarHd == null || hd(pos.method_10093(class_2350VarHd)) == null) ? false : true;
    }

    public boolean hf(class_2248 block) {
        return block == class_2246.field_9987 || C0127ao.NO.contains(block);
    }

    public boolean gZ(class_2338 pos) {
        return ha(pos, true, false, false);
    }
}
