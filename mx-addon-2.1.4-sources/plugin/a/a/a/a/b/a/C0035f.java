package a.a.a.a.b.a;

import a.a.a.b.a.a.h.C0123ak;
import a.a.a.b.a.a.h.aR;
import a.a.a.b.a.a.i.Q;
import a.a.a.b.a.a.i.R;
import dev.mx.addon.Addon;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import net.minecraft.class_1280;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_1922;
import net.minecraft.class_1934;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2902;
import net.minecraft.class_3483;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_8103;
import net.minecraft.class_9285;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import net.minecraft.class_9362;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Math;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.a.b.a.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/f.class */
public class C0035f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K f34a = null;

    private static float k(class_1309 attacker, class_1309 target, class_1799 weapon, class_1282 damageSource, float damage) {
        Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
        G(weapon, object2IntOpenHashMap);
        float f = 0.0f;
        int iZ = z(object2IntOpenHashMap, class_1893.field_9118);
        if (iZ > 0) {
            f = 0.0f + 1.0f + (0.5f * (iZ - 1));
        }
        int iZ2 = z(object2IntOpenHashMap, class_1893.field_9112);
        if (iZ2 > 0 && target.method_5864().method_20210(class_3483.field_48285)) {
            f += 2.5f * iZ2;
        }
        int iZ3 = z(object2IntOpenHashMap, class_1893.field_9106);
        if (iZ3 > 0 && target.method_5864().method_20210(class_3483.field_48284)) {
            f += 2.5f * iZ3;
        }
        int iZ4 = z(object2IntOpenHashMap, class_1893.field_9123);
        if (iZ4 > 0 && target.method_5864().method_20210(class_3483.field_49931)) {
            f += 2.5f * iZ4;
        }
        if (attacker instanceof class_1657) {
            float fMethod_7261 = ((class_1657) attacker).method_7261(0.5f);
            damage *= 0.2f + (fMethod_7261 * fMethod_7261 * 0.8f);
            f *= fMethod_7261;
            class_1792 class_1792VarMethod_7909 = weapon.method_7909();
            if (class_1792VarMethod_7909 instanceof class_9362) {
                float fMethod_58403 = class_1792VarMethod_7909.method_58403(target, damage, damageSource);
                float f2 = fMethod_58403;
                if (fMethod_58403 > 0.0f) {
                    if (y(weapon, class_1893.field_50157) > 0) {
                        f2 += 0.5f * attacker.field_6017;
                    }
                    damage += f2;
                }
            }
            if (fMethod_7261 > 0.9f && ((attacker.field_6017 > 0.0f || (attacker == a.a.a.a.b.a.Bh.field_1724 && C0123ak.Mt.bb() && !C0123ak.Mt.j.aq(aR.oL) && (a.a.a.a.b.a.Bh.field_1724.method_24828() || !C0123ak.Mt.bI.u()))) && ((!attacker.method_24828() || (attacker == a.a.a.a.b.a.Bh.field_1724 && C0123ak.Mt.bb() && !C0123ak.Mt.j.aq(aR.oL))) && !attacker.method_6101() && !attacker.method_5799() && !attacker.method_6059(class_1294.field_5919) && !attacker.method_5765()))) {
                damage *= 1.5f;
            }
        }
        return damage + f;
    }

    public static K h(class_2338 overridePos, class_2680 overrideState) {
        return (context, blockPos) -> {
            class_2680 class_2680VarMethod_8320;
            if (blockPos.equals(overridePos)) {
                class_2680VarMethod_8320 = overrideState;
            } else {
                class_2680VarMethod_8320 = a.a.a.a.b.a.Bh.field_1687.method_8320(blockPos);
                if (class_2680VarMethod_8320.method_26204().method_9520() < 600.0f) {
                    return null;
                }
            }
            return class_2680VarMethod_8320.method_26220(a.a.a.a.b.a.Bh.field_1687, blockPos).method_1092(context.X(), context.Y(), blockPos);
        };
    }

    public static float j(class_1309 attacker, class_1309 target, class_1799 weapon) {
        class_1282 class_1282VarMethod_48812;
        class_1324 class_1324VarMethod_5996 = attacker.method_5996(class_5134.field_23721);
        class_1324 class_1324Var = new class_1324(class_5134.field_23721, o -> {
        });
        class_1324Var.method_6192(class_1324VarMethod_5996.method_6201());
        Iterator it = class_1324VarMethod_5996.method_6195().iterator();
        while (it.hasNext()) {
            class_1324Var.method_26835((class_1322) it.next());
        }
        class_1324Var.method_6200(class_1792.field_8006);
        class_9285 class_9285Var = (class_9285) weapon.method_57824(class_9334.field_49636);
        if (class_9285Var != null) {
            class_9285Var.method_57482(class_1304.field_6173, (entry, modifier) -> {
                if (entry == class_5134.field_23721) {
                    class_1324Var.method_55696(modifier);
                }
            });
        }
        float fMethod_6194 = (float) class_1324Var.method_6194();
        if (attacker instanceof class_1657) {
            class_1282VarMethod_48812 = a.a.a.a.b.a.Bh.field_1687.method_48963().method_48802((class_1657) attacker);
        } else {
            class_1282VarMethod_48812 = a.a.a.a.b.a.Bh.field_1687.method_48963().method_48812(attacker);
        }
        class_1282 class_1282Var = class_1282VarMethod_48812;
        return o(k(attacker, target, weapon, class_1282Var, fMethod_6194), target, class_1282Var);
    }

    public static float d(class_1309 target, class_1309 predict, class_243 anchor) {
        return e(target, predict, anchor, 10.0f, class_2338.method_49638(anchor), class_2246.field_10124.method_9564());
    }

    public static native float g(class_1309 target, class_1309 predict, class_243 explosionPos, float power);

    private static float u(class_1309 player, float damage) {
        class_1293 class_1293VarMethod_6112 = player.method_6112(class_1294.field_5907);
        if (class_1293VarMethod_6112 != null) {
            damage *= 1.0f - ((class_1293VarMethod_6112.method_5578() + 1) * 0.2f);
        } else if (player instanceof class_1657) {
            if (Addon.g.iy((class_1657) player) > 0) {
                damage *= 0.2f;
            }
        }
        return Math.max(damage, 0.0f);
    }

    public static int y(class_1799 itemStack, class_5321 enchantment) {
        if (itemStack.method_7960()) {
            return 0;
        }
        Object2IntArrayMap object2IntArrayMap = new Object2IntArrayMap();
        G(itemStack, object2IntArrayMap);
        return z(object2IntArrayMap, enchantment);
    }

    public static int t(class_1799 stack) {
        int iMethod_8225 = class_1890.method_8225((class_6880) a.a.a.a.b.a.Bh.field_1687.method_30349().method_30530(class_1893.field_9107.method_58273()).method_40264(class_1893.field_9107).get(), stack);
        return (iMethod_8225 * 2) + class_1890.method_8225((class_6880) a.a.a.a.b.a.Bh.field_1687.method_30349().method_30530(class_1893.field_9111.method_58273()).method_40264(class_1893.field_9111).get(), stack);
    }

    private static float r(class_1309 player, float damage, class_1282 source) {
        if (source.method_48789(class_8103.field_42242)) {
            return damage;
        }
        int i = 0;
        for (class_1799 class_1799Var : player.method_56674()) {
            Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
            G(class_1799Var, object2IntOpenHashMap);
            int iZ = z(object2IntOpenHashMap, class_1893.field_9111);
            if (iZ > 0) {
                i += iZ;
            }
            int iZ2 = z(object2IntOpenHashMap, class_1893.field_9095);
            if (iZ2 > 0 && source.method_48789(class_8103.field_42246)) {
                i += 2 * iZ2;
            }
            int iZ3 = z(object2IntOpenHashMap, class_1893.field_9107);
            if (iZ3 > 0 && source.method_48789(class_8103.field_42249)) {
                i += 2 * iZ3;
            }
            int iZ4 = z(object2IntOpenHashMap, class_1893.field_9096);
            if (iZ4 > 0 && source.method_48789(class_8103.field_42247)) {
                i += 2 * iZ4;
            }
            int iZ5 = z(object2IntOpenHashMap, class_1893.field_9129);
            if (iZ5 > 0 && source.method_48789(class_8103.field_42250)) {
                i += 3 * iZ5;
            }
        }
        return class_1280.method_5497(damage, i);
    }

    public static double D(class_2338 blockPos) {
        return E(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260());
    }

    private static float v(class_243 source, class_238 box, K raycastFactory) {
        if (R.Xp.Xv.u()) {
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 <= 1; i3++) {
                for (int i4 = 0; i4 <= 1; i4++) {
                    for (int i5 = 0; i5 <= 1; i5++) {
                        if (w(new class_243(class_3532.method_16436(i3, box.field_1323, box.field_1320), class_3532.method_16436(i4, box.field_1322, box.field_1325), class_3532.method_16436(i5, box.field_1321, box.field_1324)), source, a.a.a.a.b.l.b.Ot) == class_239.class_240.field_1333) {
                            i++;
                        }
                        i2++;
                    }
                }
            }
            return i / i2;
        }
        double d = box.field_1320 - box.field_1323;
        double d2 = box.field_1325 - box.field_1322;
        double d3 = box.field_1324 - box.field_1321;
        double d4 = 1.0d / ((d * 2.0d) + 1.0d);
        double d5 = 1.0d / ((d2 * 2.0d) + 1.0d);
        double d6 = 1.0d / ((d3 * 2.0d) + 1.0d);
        if (d4 <= 0.0d || d5 <= 0.0d || d6 <= 0.0d) {
            return 0.0f;
        }
        int i6 = 0;
        int i7 = 0;
        double dFloor = (1.0d - (Math.floor(1.0d / d4) * d4)) * 0.5d;
        double dFloor2 = (1.0d - (Math.floor(1.0d / d6) * d6)) * 0.5d;
        double d7 = d4 * d;
        double d8 = d5 * d2;
        double d9 = d6 * d3;
        double d10 = box.field_1323 + dFloor;
        double d11 = box.field_1322;
        double d12 = box.field_1321 + dFloor2;
        double d13 = box.field_1320 + dFloor;
        double d14 = box.field_1325;
        double d15 = box.field_1324 + dFloor2;
        double d16 = d10;
        while (true) {
            double d17 = d16;
            if (d17 > d13) {
                return i6 / i7;
            }
            double d18 = d11;
            while (true) {
                double d19 = d18;
                if (d19 <= d14) {
                    double d20 = d12;
                    while (true) {
                        double d21 = d20;
                        if (d21 <= d15) {
                            if (x(new H(new class_243(d17, d19, d21), source), raycastFactory) == null) {
                                i6++;
                            }
                            i7++;
                            d20 = d21 + d9;
                        }
                    }
                    d18 = d19 + d8;
                }
            }
            d16 = d17 + d7;
        }
    }

    public static float e(class_1309 target, class_1309 predict, class_243 explosionPos, float power, class_2338 overridePos, class_2680 overrideState) {
        return f(target, predict, explosionPos, power, h(overridePos, overrideState));
    }

    private static float q(class_1309 entity) {
        a.a.a.c.a.A a2;
        return (!(entity instanceof class_1657) || (a2 = (a.a.a.c.a.A) Addon.g.ht.get((class_1657) entity)) == null) ? (float) Math.floor(entity.method_45325(class_5134.field_23724)) : a2.U();
    }

    public static class_239.class_240 w(class_243 start, class_243 end, boolean ignoreTerrain) {
        return (class_239.class_240) class_1922.method_17744(start, end, (Object) null, (innerContext, blockPos) -> {
            class_3965 class_3965VarMethod_1092;
            class_2680 class_2680VarMethod_8320 = a.a.a.a.b.a.Bh.field_1687.method_8320(blockPos);
            if ((class_2680VarMethod_8320.method_26204().method_9520() >= 600.0f || !ignoreTerrain) && (class_3965VarMethod_1092 = class_2680VarMethod_8320.method_26220(a.a.a.a.b.a.Bh.field_1687, blockPos).method_1092(start, end, blockPos)) != null) {
                return class_3965VarMethod_1092.method_17783();
            }
            return null;
        }, innerContext2 -> {
            return class_239.class_240.field_1333;
        });
    }

    public static double p(class_1309 entity) {
        a.a.a.c.a.A a2;
        return (!(entity instanceof class_1657) || (a2 = (a.a.a.c.a.A) Addon.g.ht.get((class_1657) entity)) == null) ? entity.method_45325(class_5134.field_23725) : a2.V();
    }

    static {
        ___.___(45, C0035f.class);
        ____.___45_190(C0035f.class);
    }

    public static float o(float damage, class_1309 entity, class_1282 damageSource) {
        if (damageSource.method_5514()) {
            switch (C0039j.f35a[a.a.a.a.b.a.Bh.field_1687.method_8407().ordinal()]) {
                case 1:
                    damage = Math.min((damage / 2.0f) + 1.0f, damage);
                    break;
                case 2:
                    damage *= 1.5f;
                    break;
            }
        }
        float fMethod_5496 = class_1280.method_5496(entity, damage, damageSource, q(entity), (float) p(entity));
        if (Q.Vv.VI.u()) {
            fMethod_5496 = u(entity, fMethod_5496);
        }
        return Math.max(r(entity, fMethod_5496, damageSource), 0.0f);
    }

    public static class_1934 B(class_1657 player) {
        class_640 class_640VarMethod_2871;
        if (player == null || (class_640VarMethod_2871 = a.a.a.a.b.a.Bh.method_1562().method_2871(player.method_5667())) == null) {
            return null;
        }
        return class_640VarMethod_2871.method_2958();
    }

    private static float m(class_1309 entity, int surface) {
        int iMethod_23318 = (int) (((entity.method_23318() - ((double) surface)) + ((double) entity.field_6017)) - 3.0d);
        class_1293 class_1293VarMethod_6112 = entity.method_6112(class_1294.field_5913);
        if (class_1293VarMethod_6112 != null) {
            iMethod_23318 -= class_1293VarMethod_6112.method_5578() + 1;
        }
        return o(iMethod_23318, entity, a.a.a.a.b.a.Bh.field_1687.method_48963().method_48827());
    }

    public static float i(class_1309 attacker, class_1309 target) {
        class_1282 class_1282VarMethod_48812;
        float fMethod_45325 = (float) attacker.method_45325(class_5134.field_23721);
        if (attacker instanceof class_1657) {
            class_1282VarMethod_48812 = a.a.a.a.b.a.Bh.field_1687.method_48963().method_48802((class_1657) attacker);
        } else {
            class_1282VarMethod_48812 = a.a.a.a.b.a.Bh.field_1687.method_48963().method_48812(attacker);
        }
        class_1282 class_1282Var = class_1282VarMethod_48812;
        class_1293 class_1293VarMethod_6112 = attacker.method_6112(class_1294.field_5910);
        if (class_1293VarMethod_6112 != null) {
            fMethod_45325 += 3.0f * (class_1293VarMethod_6112.method_5578() + 1);
        }
        return o(k(attacker, target, attacker.method_59958(), class_1282Var, fMethod_45325), target, class_1282Var);
    }

    public static double A(double x1, double y1, double z1, double x2, double y2, double z2) {
        return Math.sqrt(F(x1, y1, z1, x2, y2, z2));
    }

    public static native float c(class_1309 target, class_243 targetPos, class_238 targetBox, class_243 explosionPos, float power, K raycastFactory);

    public static float n(float damage, class_1309 entity, class_1282 damageSource) {
        if (damageSource.method_5514()) {
            switch (C0039j.f35a[a.a.a.a.b.a.Bh.field_1687.method_8407().ordinal()]) {
                case 1:
                    damage = Math.min((damage / 2.0f) + 1.0f, damage);
                    break;
                case 2:
                    damage *= 1.5f;
                    break;
            }
        }
        float fMethod_5496 = class_1280.method_5496(entity, damage, damageSource, q(entity), (float) p(entity));
        if (Q.Vv.VI.u() || entity == a.a.a.a.b.a.Bh.field_1724) {
            fMethod_5496 = u(entity, fMethod_5496);
        }
        return Math.max(class_1280.method_5497(fMethod_5496, s(entity.method_5661())), 0.0f);
    }

    public static double E(double x, double y, double z) {
        return F(a.a.a.a.b.a.Bh.field_1724.method_23317(), a.a.a.a.b.a.Bh.field_1724.method_23318(), a.a.a.a.b.a.Bh.field_1724.method_23321(), x, y, z);
    }

    public static double F(double x1, double y1, double z1, double x2, double y2, double z2) {
        double d = x1 - x2;
        double d2 = y1 - y2;
        double d3 = z1 - z2;
        return Math.fma(d, d, Math.fma(d2, d2, d3 * d3));
    }

    private static /* synthetic */ class_3965 O(H context, class_2338 blockPos) {
        class_2680 class_2680VarMethod_8320 = a.a.a.a.b.a.Bh.field_1687.method_8320(blockPos);
        if (class_2680VarMethod_8320.method_26204().method_9520() < 600.0f) {
            return null;
        }
        return class_2680VarMethod_8320.method_26220(a.a.a.a.b.a.Bh.field_1687, blockPos).method_1092(context.X(), context.Y(), blockPos);
    }

    private static native float f(class_1309 target, class_1309 predict, class_243 explosionPos, float power, K raycastFactory);

    public static class_3965 x(H context, K raycastFactory) {
        return (class_3965) class_1922.method_17744(context.X(), context.Y(), context, raycastFactory, ctx -> {
            return null;
        });
    }

    public static float l(class_1309 entity) {
        if (((entity instanceof class_1657) && ((class_1657) entity).method_31549().field_7479) || entity.method_6059(class_1294.field_5906) || entity.method_6059(class_1294.field_5902)) {
            return 0.0f;
        }
        int iMethod_12603 = a.a.a.a.b.a.Bh.field_1687.method_8500(entity.method_24515()).method_12032(class_2902.class_2903.field_13197).method_12603(entity.method_31477() & 15, entity.method_31479() & 15);
        if (entity.method_31478() >= iMethod_12603) {
            return m(entity, iMethod_12603);
        }
        class_3965 class_3965VarMethod_17742 = a.a.a.a.b.a.Bh.field_1687.method_17742(new class_3959(entity.method_19538(), new class_243(entity.method_23317(), a.a.a.a.b.a.Bh.field_1687.method_31607(), entity.method_23321()), class_3959.class_3960.field_17558, class_3959.class_242.field_36338, entity));
        if (class_3965VarMethod_17742.method_17783() == class_239.class_240.field_1333) {
            return 0.0f;
        }
        return m(entity, class_3965VarMethod_17742.method_17777().method_10264());
    }

    public static void G(class_1799 itemStack, Object2IntMap enchantments) {
        enchantments.clear();
        if (itemStack.method_7960()) {
            return;
        }
        for (Object2IntMap.Entry entry : itemStack.method_7909() == class_1802.field_8598 ? ((class_9304) itemStack.method_57824(class_9334.field_49643)).method_57539() : itemStack.method_58657().method_57539()) {
            enchantments.put((class_6880) entry.getKey(), entry.getIntValue());
        }
    }

    public static double C(class_1297 entity) {
        return E(entity.method_23317(), entity.method_23318(), entity.method_23321());
    }

    public static native float a(class_2338 pos, class_1309 entity);

    public static int s(Iterable equipment) {
        MutableInt mutableInt = new MutableInt();
        equipment.forEach(i -> {
            mutableInt.add(t(i));
        });
        return mutableInt.intValue();
    }

    public static native float b(class_243 pos, class_1309 entity);

    public static int z(Object2IntMap itemEnchantments, class_5321 enchantment) {
        ObjectIterator it = Object2IntMaps.fastIterable(itemEnchantments).iterator();
        while (it.hasNext()) {
            Object2IntMap.Entry entry = (Object2IntMap.Entry) it.next();
            if (((class_6880) entry.getKey()).method_40225(enchantment)) {
                return entry.getIntValue();
            }
        }
        return 0;
    }
}
