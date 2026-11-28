package a.a.a.a.b.i;

import a.a.a.a.b.a.C0030a;
import a.a.a.b.a.a.c.t;
import a.a.a.b.a.a.h.C0140g;
import a.a.a.b.a.a.h.D;
import a.a.a.b.a.a.i.Q;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1303;
import net.minecraft.class_1511;
import net.minecraft.class_1531;
import net.minecraft.class_1542;
import net.minecraft.class_1667;
import net.minecraft.class_1683;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2199;
import net.minecraft.class_2231;
import net.minecraft.class_2237;
import net.minecraft.class_2244;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2269;
import net.minecraft.class_2304;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2406;
import net.minecraft.class_2428;
import net.minecraft.class_243;
import net.minecraft.class_2533;
import net.minecraft.class_2596;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2885;
import net.minecraft.class_3711;
import net.minecraft.class_3713;
import net.minecraft.class_3718;
import net.minecraft.class_3965;
import net.minecraft.class_5329;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/i/f.class */
public class f implements a.a.a.a.b.a {
    private static final double VZ = 0.0d;
    public static final List VY = null;
    private static final double Wb = 0.0d;
    private static final double Wa = 0.0d;

    public static class_2350 gz(class_2338 pos) {
        class_2350 class_2350Var = class_2350.field_11036;
        double d = Double.MAX_VALUE;
        for (class_2350 class_2350Var2 : class_2350.values()) {
            if (Jp(pos, class_2350Var2)) {
                double dMethod_1025 = Bh.field_1724.method_33571().method_1025(pos.method_10093(class_2350Var2).method_46558());
                if (dMethod_1025 <= d) {
                    class_2350Var = class_2350Var2;
                    d = dMethod_1025;
                }
            }
        }
        return class_2350Var;
    }

    public static class_2338 Jx(class_2248 block, float range) {
        for (class_2338 class_2338Var : Jw(range)) {
            if (Bh.field_1687.method_8320(class_2338Var).method_26204() == block) {
                return class_2338Var;
            }
        }
        return null;
    }

    public static List IU(class_238 box) {
        ArrayList arrayList = new ArrayList();
        for (class_1511 class_1511Var : Addon.x.tl()) {
            if (class_1511Var instanceof class_1511) {
                class_1511 class_1511Var2 = class_1511Var;
                if (class_1511Var2.method_5829().method_994(box)) {
                    arrayList.add(class_1511Var2);
                }
            }
        }
        return arrayList;
    }

    public static ArrayList Ju() {
        return (ArrayList) Jv().flatMap(chunk -> {
            return chunk.method_12214().values().stream();
        }).collect(Collectors.toCollection(ArrayList::new));
    }

    private static /* synthetic */ class_2596 JN(class_1268 hand, class_3965 result, int id) {
        return new class_2885(hand, result, id);
    }

    public static native void Jg(class_2338 pos, boolean rotate);

    public static boolean JA(class_2338 pos) {
        if (pos.method_10264() >= 320) {
            return false;
        }
        if (Q.Vv.Vx.u() && VY.contains(pos)) {
            return false;
        }
        class_2680 class_2680VarMethod_8320 = Bh.field_1687.method_8320(pos);
        if (class_2680VarMethod_8320.method_26204() == class_2246.field_10343 && C0140g.eb && D.wb.hP.u()) {
            return true;
        }
        return class_2680VarMethod_8320.method_45474();
    }

    private static boolean Js(class_238 bb, class_238 other) {
        return other.field_1320 - 1.0E-7d > bb.field_1323 && other.field_1323 + 1.0E-7d < bb.field_1320 && other.field_1325 - 1.0E-7d > bb.field_1322 && other.field_1322 + 1.0E-7d < bb.field_1325 && other.field_1324 - 1.0E-7d > bb.field_1321 && other.field_1321 + 1.0E-7d < bb.field_1324;
    }

    static {
        ___.___(454, f.class);
        ____.___454_90(f.class);
    }

    public static native double Jj(double x, double z);

    public static native void Jh(class_2338 pos, boolean rotate, class_1268 hand, boolean packet);

    public static native class_243 JB(class_2338 pos, class_2350 side);

    public static boolean IS(class_2338 pos, boolean ignoreCrystal) {
        return JA(pos) && !IV(pos, ignoreCrystal);
    }

    public static boolean IV(class_2338 pos, boolean ignoreCrystal) {
        return IW(new class_238(pos), ignoreCrystal);
    }

    public static boolean IQ(class_2338 pos, double getDistance) {
        return (Jm(pos, getDistance) == null || !JA(pos) || IV(pos, false)) ? false : true;
    }

    public static boolean IR(class_2338 pos, double getDistance, boolean ignoreCrystal) {
        return (Jm(pos, getDistance) == null || !JA(pos) || IV(pos, ignoreCrystal)) ? false : true;
    }

    public static native void Jc(class_2338 pos, class_2350 side, boolean rotate);

    public static native boolean IZ(class_2338 pos);

    public static class_2350 Jm(class_2338 pos, double reachDistance) {
        if (JG()) {
            class_2350 class_2350VarGz = gz(pos);
            if (Math.sqrt(Bh.field_1724.method_33571().method_1025(pos.method_46558().method_1031(((double) class_2350VarGz.method_10163().method_10263()) * 0.5d, ((double) class_2350VarGz.method_10163().method_10264()) * 0.5d, ((double) class_2350VarGz.method_10163().method_10260()) * 0.5d))) > reachDistance) {
                return null;
            }
            return class_2350.field_11033;
        }
        double d = Double.MAX_VALUE;
        class_2350 class_2350Var = null;
        for (class_2350 class_2350Var2 : class_2350.values()) {
            if (JC(pos.method_10093(class_2350Var2)) && !JA(pos.method_10093(class_2350Var2)) && Jp(pos.method_10093(class_2350Var2), class_2350Var2.method_10153())) {
                class_243 class_243VarMethod_33571 = Bh.field_1724.method_33571();
                class_243 class_243VarMethod_46558 = pos.method_46558();
                double dMethod_10263 = ((double) class_2350Var2.method_10163().method_10263()) * 0.5d;
                double dMethod_10264 = ((double) class_2350Var2.method_10163().method_10264()) * 0.5d;
                double dMethod_1025 = class_243VarMethod_33571.method_1025(class_243VarMethod_46558.method_1031(dMethod_10263, dMethod_10264, ((double) class_2350Var2.method_10163().method_10260()) * 0.5d));
                if (Math.sqrt(dMethod_10264) <= reachDistance && dMethod_1025 <= d) {
                    class_2350Var = class_2350Var2;
                    d = dMethod_1025;
                }
            }
        }
        return class_2350Var;
    }

    public static boolean JC(class_2338 pos) {
        if (Q.Vv.Vx.u() && VY.contains(pos)) {
            return true;
        }
        class_2248 class_2248VarMethod_26204 = Bh.field_1687.method_8320(pos).method_26204();
        if (class_2248VarMethod_26204 == class_2246.field_10343 && C0140g.eb) {
            return D.wb.hQ.u();
        }
        return Bh.field_1724.method_5715() || !JD(class_2248VarMethod_26204);
    }

    public static boolean JG() {
        return t.Ko.bb() && t.Ko.Kp.u();
    }

    private static /* synthetic */ class_2596 JO(class_1268 hand, class_3965 result, int id) {
        return new class_2885(hand, result, id);
    }

    public static class_2350 Jk(class_2338 pos) {
        if (JG()) {
            return gz(pos);
        }
        double d = Double.MAX_VALUE;
        class_2350 class_2350Var = null;
        for (class_2350 class_2350Var2 : class_2350.values()) {
            if (JC(pos.method_10093(class_2350Var2)) && !JA(pos.method_10093(class_2350Var2)) && Jp(pos.method_10093(class_2350Var2), class_2350Var2.method_10153())) {
                class_243 class_243VarMethod_33571 = Bh.field_1724.method_33571();
                class_243 class_243VarMethod_46558 = pos.method_46558();
                double dMethod_10263 = ((double) class_2350Var2.method_10163().method_10263()) * 0.5d;
                double dMethod_10264 = ((double) class_2350Var2.method_10163().method_10264()) * 0.5d;
                double dMethod_1025 = class_243VarMethod_33571.method_1025(class_243VarMethod_46558.method_1031(dMethod_10263, dMethod_10264, ((double) class_2350Var2.method_10163().method_10260()) * 0.5d));
                if (dMethod_10264 <= d) {
                    class_2350Var = class_2350Var2;
                    d = dMethod_1025;
                }
            }
        }
        return class_2350Var;
    }

    public static native Set IP(class_243 vec3d);

    public static boolean IX(class_2338 pos) {
        for (class_1297 class_1297Var : IU(new class_238(pos))) {
            if (class_1297Var.method_5805() && (class_1297Var instanceof class_1511)) {
                return true;
            }
        }
        return false;
    }

    public static native void FI(class_2338 pos, boolean rotate);

    private static /* synthetic */ class_2596 JM(class_1268 finalHand, class_3965 result, int id) {
        return new class_2885(finalHand, result, id);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Code duplicated, block: B:28:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    public static boolean Jq(class_2338 pos, class_2350 direction, class_638 level, class_746 player) throws MatchException {
        boolean z;
        class_238 class_238VarJr = Jr(pos, level);
        class_238 class_238VarMethod_1014 = new class_238(player.method_23317(), player.method_23318() + 0.4d, player.method_23321(), player.method_23317(), player.method_23318() + 1.62d, player.method_23321()).method_1014(2.0E-4d);
        if (Js(class_238VarMethod_1014, class_238VarJr)) {
            return true;
        }
        switch (c.b[direction.ordinal()]) {
            case 1:
                if (class_238VarMethod_1014.field_1321 <= class_238VarJr.field_1321) {
                    z = true;
                } else {
                    z = false;
                }
                return z;
            case 2:
                if (class_238VarMethod_1014.field_1324 >= class_238VarJr.field_1324) {
                    z = true;
                } else {
                    z = false;
                }
                return z;
            case 3:
                if (class_238VarMethod_1014.field_1320 >= class_238VarJr.field_1320) {
                    z = true;
                } else {
                    z = false;
                }
                return z;
            case 4:
                if (class_238VarMethod_1014.field_1323 <= class_238VarJr.field_1323) {
                    z = true;
                } else {
                    z = false;
                }
                return z;
            case 5:
                if (class_238VarMethod_1014.field_1325 >= class_238VarJr.field_1325) {
                    z = true;
                } else {
                    z = false;
                }
                return z;
            case 6:
                if (class_238VarMethod_1014.field_1322 > class_238VarJr.field_1322) {
                    z = false;
                } else {
                    z = true;
                }
                return z;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    public static ArrayList Jz(float range, class_243 pos) {
        ArrayList arrayList = new ArrayList();
        double dMethod_10214 = pos.method_10214() + ((double) range);
        while (true) {
            double d = dMethod_10214;
            if (d <= pos.method_10214() - ((double) range)) {
                return arrayList;
            }
            if (d >= -64.0d) {
                double dMethod_10216 = pos.method_10216() - ((double) range);
                while (true) {
                    double d2 = dMethod_10216;
                    if (d2 < pos.method_10216() + ((double) range)) {
                        double dMethod_10215 = pos.method_10215() - ((double) range);
                        while (true) {
                            double d3 = dMethod_10215;
                            if (d3 < pos.method_10215() + ((double) range)) {
                                b bVar = new b(d2, d, d3);
                                if (bVar.method_46558().method_1022(pos) <= range) {
                                    arrayList.add(bVar);
                                }
                                dMethod_10215 = d3 + 1.0d;
                            }
                        }
                        dMethod_10216 = d2 + 1.0d;
                    }
                }
            }
            dMethod_10214 = d - 1.0d;
        }
    }

    public static class_2338 Jy(Class block, float range) {
        for (class_2338 class_2338Var : Jw(range)) {
            if (block.isInstance(Bh.field_1687.method_8320(class_2338Var).method_26204())) {
                return class_2338Var;
            }
        }
        return null;
    }

    public static boolean JE(class_238 box) {
        return JF(Bh.field_1724, box);
    }

    public static native void Jd(class_2338 pos, class_2350 side, boolean rotate, class_1268 hand);

    public static class_2248 py(class_2338 pos) {
        return Bh.field_1687.method_8320(pos).method_26204();
    }

    public static boolean IW(class_238 box, boolean ignoreCrystal) {
        for (class_1297 class_1297Var : IT(box)) {
            if (class_1297Var.method_5805() && !(class_1297Var instanceof class_1542) && !(class_1297Var instanceof class_1303) && !(class_1297Var instanceof class_1683) && !(class_1297Var instanceof class_1667) && (!ignoreCrystal || !(class_1297Var instanceof class_1511) || Bh.field_1724.method_33571().method_1022(C0030a.s(class_1297Var)) > Q.Vv.VC.O())) {
                return true;
            }
        }
        return false;
    }

    public static Stream Jv() {
        int iMax = Math.max(2, Bh.field_1690.method_38521()) + 3;
        int i = (iMax * 2) + 1;
        class_1923 class_1923VarMethod_31476 = Bh.field_1724.method_31476();
        class_1923 class_1923Var = new class_1923(class_1923VarMethod_31476.field_9181 - iMax, class_1923VarMethod_31476.field_9180 - iMax);
        class_1923 class_1923Var2 = new class_1923(class_1923VarMethod_31476.field_9181 + iMax, class_1923VarMethod_31476.field_9180 + iMax);
        return Stream.iterate(class_1923Var, pos -> {
            int i2 = pos.field_9181;
            int i3 = pos.field_9180;
            int i4 = i2 + 1;
            if (i4 > class_1923Var2.field_9181) {
                i4 = class_1923Var.field_9181;
                i3++;
            }
            return new class_1923(i4, i3);
        }).limit(((long) i) * ((long) i)).filter(c -> {
            return Bh.field_1687.method_8393(c.field_9181, c.field_9180);
        }).map(c2 -> {
            return Bh.field_1687.method_8497(c2.field_9181, c2.field_9180);
        }).filter((v0) -> {
            return Objects.nonNull(v0);
        });
    }

    public static boolean Jp(class_2338 pos, class_2350 side) {
        switch (c.f63a[((a.a.a.b.a.b.a.b) Q.Vv.VF.al()).ordinal()]) {
            case 1:
                return true;
            case 2:
                return a.a.a.a.b.d.b.zu(pos, side);
            case 3:
                return Jq(pos, side, Bh.field_1687, Bh.field_1724);
            case 4:
                if (Bh.field_1687.method_8320(pos.method_10093(side)).method_26234(Bh.field_1687, pos.method_10093(side))) {
                    return false;
                }
                class_243 class_243VarMethod_33571 = Bh.field_1724.method_33571();
                class_243 class_243VarMethod_46558 = pos.method_46558();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(Jt(class_243VarMethod_33571.field_1352 - class_243VarMethod_46558.field_1352, class_2350.field_11039, class_2350.field_11034, false));
                arrayList.addAll(Jt(class_243VarMethod_33571.field_1351 - class_243VarMethod_46558.field_1351, class_2350.field_11033, class_2350.field_11036, true));
                arrayList.addAll(Jt(class_243VarMethod_33571.field_1350 - class_243VarMethod_46558.field_1350, class_2350.field_11043, class_2350.field_11035, false));
                return arrayList.contains(side);
            default:
                return true;
        }
    }

    public static class_2350 Jl(class_2338 pos, class_2350 facing) {
        class_2350 class_2350Var = null;
        double dMethod_1025 = 0.0d;
        for (class_2350 class_2350Var2 : class_2350.values()) {
            if ((facing == null || !pos.method_10093(class_2350Var2).equals(pos.method_10079(facing, -1))) && class_2350Var2 != class_2350.field_11033 && Jk(pos) != null && (class_2350Var == null || Bh.field_1724.method_33571().method_1025(pos.method_10093(class_2350Var2).method_46558()) < dMethod_1025)) {
                class_2350Var = class_2350Var2;
                dMethod_1025 = Bh.field_1724.method_33571().method_1025(pos.method_10093(class_2350Var2).method_46558());
            }
        }
        return class_2350Var;
    }

    @Nullable
    public static class_2350 Jn(class_2338 pos) {
        class_2350 class_2350Var = null;
        if (Bh.field_1724.method_24515().method_10084().equals(pos)) {
            return class_2350.field_11036;
        }
        double d = Double.MAX_VALUE;
        for (class_2350 class_2350Var2 : class_2350.values()) {
            if (Jp(pos, class_2350Var2)) {
                double dMethod_1025 = Bh.field_1724.method_33571().method_1025(pos.method_10093(class_2350Var2).method_46558());
                if (dMethod_1025 <= d) {
                    class_2350Var = class_2350Var2;
                    d = dMethod_1025;
                }
            }
        }
        return class_2350Var;
    }

    public static ArrayList Jw(float range) {
        return Jz(range, Bh.field_1724.method_33571());
    }

    public static native void Je(class_2338 pos, class_2350 side, boolean rotate, boolean packet);

    public static native void FJ(class_2338 pos, class_2350 side, boolean rotate, class_1268 hand, boolean packet);

    public static boolean ja(class_2338 pos, boolean ignoreCrystal, boolean ignoreItem) {
        for (class_1297 class_1297Var : IT(new class_238(pos))) {
            if (class_1297Var.method_5805() && (!ignoreItem || !(class_1297Var instanceof class_1542))) {
                if (!ignoreCrystal || !(class_1297Var instanceof class_1511) || Bh.field_1724.method_33571().method_1022(C0030a.s(class_1297Var)) > Q.Vv.VC.O()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean IY(class_2338 pos, boolean ignoreCrystal) {
        return ja(pos, ignoreCrystal, false);
    }

    private static class_238 Jr(class_2338 pos, class_1937 level) {
        class_265 class_265VarMethod_1096 = level.method_8320(pos).method_26220(level, pos).method_1096(pos.method_10263(), pos.method_10264(), pos.method_10260());
        class_238 class_238Var = new class_238(pos);
        for (class_238 class_238Var2 : class_265VarMethod_1096.method_1090()) {
            class_238Var = new class_238(Math.max(class_238Var2.field_1323, class_238Var.field_1323), Math.max(class_238Var2.field_1322, class_238Var.field_1322), Math.max(class_238Var2.field_1321, class_238Var.field_1321), Math.min(class_238Var2.field_1320, class_238Var.field_1320), Math.min(class_238Var2.field_1325, class_238Var.field_1325), Math.min(class_238Var2.field_1324, class_238Var.field_1324));
        }
        return class_238Var;
    }

    public static boolean cj(class_2338 pos) {
        return IQ(pos, 1000.0d);
    }

    public static native void Ja(class_2338 pos, boolean rotate);

    public static boolean JF(@Nullable class_1297 entity, class_238 box) {
        class_5329 class_5329Var = new class_5329(Bh.field_1687, entity, box, false, (pos, voxelShape) -> {
            return voxelShape;
        });
        while (class_5329Var.hasNext()) {
            if (!((class_265) class_5329Var.next()).method_1110()) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList Jt(double diff, class_2350 negativeSide, class_2350 positiveSide, boolean vertical) {
        ArrayList arrayList = new ArrayList();
        if (vertical) {
            if (diff < -0.5d) {
                arrayList.add(negativeSide);
            }
            if (Q.Vv.VG.u()) {
                if (diff > 0.5d) {
                    arrayList.add(positiveSide);
                }
            } else if (diff > -0.5d) {
                arrayList.add(positiveSide);
            }
        } else {
            if (diff < -0.5d) {
                arrayList.add(negativeSide);
            }
            if (diff > 0.5d) {
                arrayList.add(positiveSide);
            }
        }
        return arrayList;
    }

    public static boolean JD(class_2248 block) {
        return (block instanceof class_2304) || (block instanceof class_2199) || (block instanceof class_2406) || (block instanceof class_3711) || (block instanceof class_3713) || (block instanceof class_3718) || (block instanceof class_2269) || (block instanceof class_2231) || (block instanceof class_2237) || (block instanceof class_2244) || (block instanceof class_2349) || (block instanceof class_2323) || (block instanceof class_2428) || (block instanceof class_2533);
    }

    public static boolean Jo(class_2338 pos, class_2350 side, double reachDistance) {
        if (Math.sqrt(Bh.field_1724.method_33571().method_1025(pos.method_46558().method_1031(((double) side.method_10163().method_10263()) * 0.5d, ((double) side.method_10163().method_10264()) * 0.5d, ((double) side.method_10163().method_10260()) * 0.5d))) > reachDistance) {
            return false;
        }
        return Jp(pos, side);
    }

    public static native void Jb(class_2338 pos, boolean rotate, boolean packet);

    public static native void Jf(class_2338 pos, class_2350 side, boolean rotate, class_1268 hand, a.a.a.b.a.b.a.a swingSide);

    public static List IT(class_238 box) {
        ArrayList arrayList = new ArrayList();
        for (class_1297 class_1297Var : Addon.x.tl()) {
            if (class_1297Var != null && (!(class_1297Var instanceof class_1531) || !Q.Vv.VW.u())) {
                if (class_1297Var.method_5829().method_994(box)) {
                    arrayList.add(class_1297Var);
                }
            }
        }
        return arrayList;
    }

    public static native double Ji(double x, double z, double x2, double z2);
}
