package a.a.a.a.b.l;

import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import a.a.a.a.b.i.f;
import a.a.a.b.a.a.i.Q;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2824;
import net.minecraft.class_742;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/l/b.class */
public class b implements a.a.a.a.b.a {
    private static final ThreadLocal Os = new ThreadLocal();
    public static final C0031b fc = new C0031b();
    public static boolean Ot = false;

    public static class_243 Ed(class_1657 entity, int ticks) {
        return ticks <= 0 ? entity.method_19538() : entity.method_19538().method_1019(Ee(entity, ticks, true));
    }

    public static void DQ(class_2338 pos, class_2680 state) {
        Os.set(new a(pos, state));
    }

    public static boolean Eb(class_1297 entity) {
        return !(entity == null || !entity.method_5805() || entity.equals(Bh.field_1724) || ((entity instanceof class_1657) && Addon.p.au((class_1657) entity)));
    }

    public static boolean Ea(class_1297 entity, double range) {
        return !DZ(entity, range);
    }

    public static void DW(class_238 box, boolean rotate, boolean eatingPause) {
        Iterator it = f.IU(box).iterator();
        while (it.hasNext()) {
            DX((class_1511) it.next(), rotate, eatingPause);
        }
    }

    public static List DT(double range) {
        ArrayList arrayList = new ArrayList();
        for (class_742 class_742Var : Addon.x.tm()) {
            if (!DZ(class_742Var, range)) {
                arrayList.add(class_742Var);
            }
        }
        arrayList.sort(Comparator.comparingInt(player -> {
            return DU(player) ? 0 : 1;
        }));
        return arrayList;
    }

    public static void DR() {
        Os.remove();
    }

    public static void DY(class_1297 entity, boolean rotate) {
        if (entity != null) {
            class_243 class_243VarQ = C0030a.q(Bh.field_1724.method_33571(), entity.method_5829());
            if (Bh.field_1724.method_33571().method_1022(class_243VarQ) > Q.Vv.VC.O()) {
                return;
            }
            fc.a();
            if (rotate && Q.Vv.Vy.u()) {
                Addon.m.Cl(class_243VarQ);
            }
            Bh.method_1562().method_52787(class_2824.method_34206(entity, Bh.field_1724.method_5715()));
            Bh.field_1724.method_7350();
            a.a.a.a.b.d.b.zv(class_1268.field_5808, (a.a.a.b.a.b.a.a) Q.Vv.VH.al());
            if (rotate && Q.Vv.Vy.u()) {
                Addon.m.Ck();
            }
        }
    }

    public static class_1657 Ec(double getDistance) {
        class_1657 class_1657Var = null;
        class_1657 class_1657Var2 = null;
        double d = Double.MAX_VALUE;
        double d2 = Double.MAX_VALUE;
        for (class_1657 class_1657Var3 : DT(getDistance)) {
            double dMethod_5707 = Bh.field_1724.method_5707(class_1657Var3.method_19538());
            if (DU(class_1657Var3)) {
                if (class_1657Var == null || dMethod_5707 < d) {
                    class_1657Var = class_1657Var3;
                    d = dMethod_5707;
                }
            } else if (class_1657Var2 == null || dMethod_5707 < d2) {
                class_1657Var2 = class_1657Var3;
                d2 = dMethod_5707;
            }
        }
        return class_1657Var != null ? class_1657Var : class_1657Var2;
    }

    public static class_243 Ee(class_1297 entity, float ticks, boolean collision) {
        double dMethod_23317 = entity.method_23317() - entity.field_6014;
        double dMethod_23321 = entity.method_23321() - entity.field_5969;
        double d = 0.0d;
        double d2 = 0.0d;
        if (collision) {
            double d3 = 1.0d;
            while (true) {
                double d4 = d3;
                if (d4 > ticks || Bh.field_1687.method_39454(entity, entity.method_5829().method_997(new class_243(dMethod_23317 * d4, 0.0d, dMethod_23321 * d4)))) {
                    break;
                }
                d = dMethod_23317 * d4;
                d2 = dMethod_23321 * d4;
                d3 = d4 + 0.5d;
            }
        } else {
            d = dMethod_23317 * ((double) ticks);
            d2 = dMethod_23321 * ((double) ticks);
        }
        return new class_243(d, 0.0d, d2);
    }

    public static boolean DU(class_1297 entity) {
        return (entity instanceof class_1657) && Addon.q.M((class_1657) entity);
    }

    public static a DS() {
        return (a) Os.get();
    }

    public static boolean DZ(class_1297 entity, double range) {
        return entity == null || !entity.method_5805() || entity.equals(Bh.field_1724) || ((entity instanceof class_1657) && Addon.p.au((class_1657) entity)) || Bh.field_1724.method_19538().method_1022(entity.method_19538()) > range;
    }

    public static void DV(class_2338 pos, boolean rotate, boolean eatingPause) {
        DW(new class_238(pos), rotate, eatingPause);
    }

    public static void DX(class_1297 entity, boolean rotate, boolean usingPause) {
        if (fc.e(Q.Vv.cA.O())) {
            if (usingPause && a.a.a.a.b.d.b.bH()) {
                return;
            }
            DY(entity, rotate);
        }
    }
}
