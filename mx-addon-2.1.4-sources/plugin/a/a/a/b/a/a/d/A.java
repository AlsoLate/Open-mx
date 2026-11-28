package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.U;
import a.a.a.a.a.a.ae;
import dev.mx.addon.Addon;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Iterator;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1533;
import net.minecraft.class_1690;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1714;
import net.minecraft.class_1735;
import net.minecraft.class_1738;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2670;
import net.minecraft.class_2805;
import net.minecraft.class_2813;
import net.minecraft.class_2824;
import net.minecraft.class_2827;
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import net.minecraft.class_2836;
import net.minecraft.class_2840;
import net.minecraft.class_2846;
import net.minecraft.class_2868;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_3935;
import net.minecraft.class_3965;
import net.minecraft.class_516;
import net.minecraft.class_8786;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/A.class */
public class A extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f Ut;
    private final a.a.a.b.a.b.b.f Uq;
    private final a.a.a.b.a.b.b.f Uo;
    int Ux;
    private final a.a.a.b.a.b.b.f Up;
    private final a.a.a.b.a.b.b.f Ur;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.f Us;
    private final a.a.a.b.a.b.b.f Uu;
    private final a.a.a.b.a.b.b.d Uv;
    private final a.a.a.b.a.b.b.f Ul;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f lJ;
    private final a.a.a.b.a.b.b.d Uw;
    private final a.a.a.b.a.b.b.f Un;
    private final a.a.a.b.a.b.b.f Uk;
    private long Uy;
    private final a.a.a.b.a.b.b.d eH;
    private final a.a.a.b.a.b.b.f Um;
    public static boolean $skidonion$1078913610;

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((y) this.j.al()).name();
    }

    public static native double HZ(double rad);

    private native class_243 Ib();

    public native double Ia(double rad);

    public A() {
        super((String) If((char) (-1020919808)), a.a.a.b.a.h.eK);
        this.j = bB(new a.a.a.b.a.b.b.i((String) If((char) (-1802174463)), y.lU));
        this.Uk = bz(new a.a.a.b.a.b.b.f((String) If((char) 992935938), 1000.0d, 1.0d, 10000.0d, 1.0d, () -> {
            return this.j.al() == y.lB;
        }));
        this.Ul = bz(new a.a.a.b.a.b.b.f((String) If((char) (-952172541)), 6.0d, 2.0d, 12.0d, 1.0d, () -> {
            return this.j.al() == y.lZ;
        }));
        this.Um = bz(new a.a.a.b.a.b.b.f((String) If((char) 1786904580), 1000.0d, 1.0d, 10000.0d, 1.0d, () -> {
            return this.j.al() == y.lS || this.j.al() == y.lW || this.j.al() == y.lX;
        }));
        this.Un = bz(new a.a.a.b.a.b.b.f((String) If((char) 1863778309), 2000.0d, 100.0d, 10000.0d, 1.0d, () -> {
            return this.j.al() == y.lY || this.j.al() == y.lC;
        }));
        this.Uo = bz(new a.a.a.b.a.b.b.f((String) If((char) (-1310714)), 5000.0d, 1.0d, 10000.0d, 1.0d, () -> {
            return this.j.al() == y.lz || this.j.al() == y.lA || this.j.al() == y.lQ;
        }));
        this.Up = bz(new a.a.a.b.a.b.b.f((String) If((char) 540278791), 15.0d, 1.0d, 100.0d, 1.0d, () -> {
            return this.j.al() == y.lM;
        }));
        this.Uq = bz(new a.a.a.b.a.b.b.f((String) If((char) 240254984), 15.0d, 1.0d, 100.0d, 1.0d, () -> {
            return this.j.al() == y.lK || this.j.al() == y.lJ;
        }));
        this.Ur = bz(new a.a.a.b.a.b.b.f((String) If((char) (-904134647)), 2000.0d, 1.0d, 10000.0d, 1.0d, () -> {
            return this.j.al() == y.lO;
        }));
        this.Us = bz(new a.a.a.b.a.b.b.f((String) If((char) 459800586), 3.0d, 1.0d, 100.0d, 1.0d, () -> {
            return this.j.al() == y.lF;
        }));
        this.Ut = bz(new a.a.a.b.a.b.b.f((String) If((char) 2072182795), 200.0d, 50.0d, 2000.0d, 1.0d, () -> {
            return this.j.al() == y.lI;
        }));
        this.Uu = bz(new a.a.a.b.a.b.b.f((String) If((char) 935788556), 3.0d, 1.0d, 5.0d, 1.0d, () -> {
            return this.j.al() == y.lU;
        }));
        this.lJ = bz(new a.a.a.b.a.b.b.f((String) If((char) (-185532403)), 2032.0d, 1000.0d, 3000.0d, 1.0d, () -> {
            return this.j.al() == y.lU;
        }));
        this.Uv = bA(new a.a.a.b.a.b.b.d((String) If((char) (-696319986)), true, () -> {
            return this.j.aq(y.lV);
        }));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) If((char) 1354760207), true));
        this.Uw = bA(new a.a.a.b.a.b.b.d((String) If((char) (-1042481136)), true));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) If((char) (-1494482927)), 1.0d, 0.0d, 100.0d, 1.0d).X((String) If((char) (-1852178414))));
        this.Ux = 0;
        aU((String) If((char) (-1440874477)));
    }

    private native String Ic(int levels);

    @a.a.a.a.a.b.b
    public void is(ae event) {
        if (this.eH.u()) {
            bl();
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.Ux = 999;
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (bG()) {
            if (this.eH.u()) {
                bl();
            }
            return;
        }
        this.Ux++;
        if (this.Ux <= this.bA.O()) {
            return;
        }
        this.Ux = 0;
        switch (((y) this.j.al()).ordinal()) {
            case 0:
                double d = 0.0d;
                while (true) {
                    double d2 = d;
                    if (d2 < this.Uo.O()) {
                        Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317() + (9412.0d * d2), Bh.field_1724.method_23318() + (9412.0d * d2), Bh.field_1724.method_23321() + (9412.0d * d2), true));
                        d = d2 + 1.0d;
                    } else if (this.Uw.u()) {
                        bl();
                        break;
                    }
                }
                break;
            case 1:
                double d3 = 0.0d;
                while (true) {
                    double d4 = d3;
                    if (d4 < this.Uo.O()) {
                        Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317() + (500000.0d * d4), Bh.field_1724.method_23318() + (500000.0d * d4), Bh.field_1724.method_23321() + (500000.0d * d4), true));
                        d3 = d4 + 1.0d;
                    } else if (this.Uw.u()) {
                        bl();
                        break;
                    }
                }
                break;
            case 2:
                for (int i = 0; i < this.Uk.Q(); i++) {
                    if (Bh.field_1724.method_31548().method_5438(38).method_7909() != class_1802.field_8162) {
                        Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 6, 0, class_1713.field_7791, Bh.field_1724);
                    }
                    if ((Bh.field_1724.method_6047().method_7909() instanceof class_1738) || Bh.field_1724.method_6047().method_7909() == class_1802.field_8833) {
                        Bh.field_1761.method_2919(Bh.field_1724, class_1268.field_5808);
                    }
                }
                break;
            case 3:
                class_1297 class_1297VarMethod_5854 = Bh.field_1724.method_5854();
                if (class_1297VarMethod_5854 != null) {
                    if (!(class_1297VarMethod_5854 instanceof class_1690) && this.Uw.u()) {
                        bl();
                    }
                    for (int i2 = 0; i2 < this.Un.O(); i2++) {
                        Bh.method_1562().method_52787(new class_2836(true, true));
                    }
                } else if (this.Uw.u()) {
                    bl();
                }
                break;
            case 4:
                for (int i3 = 0; i3 < 5; i3++) {
                    long j = this.Uy;
                    this.Uy = j + 1;
                    try {
                        Bh.method_1562().method_52787(new class_2827(j));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                break;
            case 5:
                double dMethod_23318 = Bh.field_1724.method_23318();
                while (true) {
                    double d5 = dMethod_23318;
                    if (d5 >= 255.0d) {
                        double d6 = 0.0d;
                        while (true) {
                            double d7 = d6;
                            if (d7 < 6685.0d) {
                                Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317() + d7, 255.0d, Bh.field_1724.method_23321() + d7, true));
                                d6 = d7 + 5.0d;
                            }
                        }
                    } else {
                        Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), d5, Bh.field_1724.method_23321(), true));
                        dMethod_23318 = d5 + 5.0d;
                    }
                    break;
                }
                break;
            case 6:
                if ((Bh.field_1724.field_7512 instanceof class_1714) && Bh.method_1562() != null) {
                    try {
                        Iterator it = Bh.field_1724.method_3130().method_1393().iterator();
                        while (it.hasNext()) {
                            for (class_8786 class_8786Var : ((class_516) it.next()).method_2648(true)) {
                                for (int i4 = 0; i4 < this.Us.O(); i4++) {
                                    Bh.method_1562().method_52787(new class_2840(Bh.field_1724.field_7512.field_7763, class_8786Var, true));
                                }
                            }
                        }
                    } catch (Exception e2) {
                        bm("§4" + e2.getMessage());
                        e2.printStackTrace();
                        if (this.Uw.u()) {
                            bl();
                            return;
                        }
                        return;
                    }
                    break;
                }
                break;
            case 7:
                Bh.method_1562().method_45730((String) If((char) (-44105703)));
                if (this.Uw.u()) {
                    bl();
                    break;
                }
                break;
            case 8:
                Bh.method_1562().method_45730((String) If((char) 1409810454));
                if (this.Uw.u()) {
                    bl();
                    break;
                }
                break;
            case 9:
                class_3965 class_3965VarMethod_5745 = Bh.method_1560().method_5745(256.0d, 0.0f, false);
                if (class_3965VarMethod_5745 instanceof class_3965) {
                    class_243 class_243VarMethod_17784 = class_3965VarMethod_5745.method_17784();
                    class_3965 class_3965Var = new class_3965(class_243VarMethod_17784, class_2350.field_11033, class_2338.method_49638(class_243VarMethod_17784), false);
                    for (int i5 = 0; i5 < this.Ut.O(); i5++) {
                        Bh.method_1562().method_52787(new class_2885(class_1268.field_5808, class_3965Var, -1));
                    }
                }
                break;
            case 10:
                for (int i6 = 0; i6 < this.Uq.O(); i6++) {
                    bI(id -> {
                        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
                    });
                }
                break;
            case 11:
                for (int i7 = 0; i7 < this.Uq.O(); i7++) {
                    class_243 class_243VarIb = Ib();
                    Bh.method_1562().method_52787(new class_2885(class_1268.field_5808, new class_3965(class_243VarIb, class_2350.field_11033, class_2338.method_49638(class_243VarIb), false), 0));
                }
                break;
            case 12:
                class_243 class_243Var = new class_243(Double.POSITIVE_INFINITY, 255.0d, Double.NEGATIVE_INFINITY);
                Bh.method_1562().method_52787(new class_2885(class_1268.field_5808, new class_3965(class_243Var, class_2350.field_11033, class_2338.method_49638(class_243Var), false), 0));
                break;
            case 13:
                Int2ObjectArrayMap int2ObjectArrayMap = new Int2ObjectArrayMap();
                int2ObjectArrayMap.put(0, new class_1799(class_1802.field_8264, 1));
                for (int i8 = 0; i8 < this.Up.O(); i8++) {
                    Bh.method_1562().method_52787(new class_2813(Bh.field_1724.field_7512.field_7763, 123344, 2957234, 2859623, class_1713.field_7790, new class_1799(class_1802.field_8162, -1), int2ObjectArrayMap));
                }
                break;
            case 14:
                if (Bh.field_1755 instanceof class_3935) {
                    Bh.method_1562().method_52787(new class_2813(Bh.field_1724.field_7512.field_7763, Bh.field_1724.field_7512.method_37421(), 0, 0, class_1713.field_7794, Bh.field_1724.field_7512.method_34255().method_7972(), Int2ObjectMaps.emptyMap()));
                    if (this.Uw.u()) {
                        bl();
                        break;
                    }
                }
                break;
            case 15:
                if (Bh.method_1562() != null) {
                    try {
                        class_243 class_243VarMethod_19538 = Bh.field_1724.method_19538();
                        for (int i9 = 0; i9 < this.Ur.O(); i9++) {
                            Bh.method_1562().method_52787(new class_2828.class_2830(class_243VarMethod_19538.field_1352 + Ia(1.0d), class_243VarMethod_19538.field_1351 + Ia(1.0d), class_243VarMethod_19538.field_1350 + Ia(1.0d), (float) HZ(90.0d), (float) HZ(180.0d), true));
                        }
                    } catch (Exception e3) {
                        bm("§4" + e3.getMessage());
                        e3.printStackTrace();
                        if (this.Uw.u()) {
                            bl();
                            return;
                        }
                        return;
                    }
                    break;
                }
                break;
            case 16:
                Bh.method_1562().method_45730((String) If((char) (-470482920)));
                if (this.Uw.u()) {
                    bl();
                    break;
                }
                break;
            case 17:
                double d8 = 0.0d;
                while (true) {
                    double d9 = d8;
                    if (d9 < this.Uo.O()) {
                        Bh.method_1562().method_52787(new class_2828.class_2829(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, true));
                        d8 = d9 + 1.0d;
                    } else if (this.Uw.u()) {
                        bl();
                        break;
                    }
                }
                break;
            case 18:
                for (int i10 = 0; i10 < 100; i10++) {
                    try {
                        Bh.method_1562().method_52787(new class_2813(0, 69, Bh.field_1724.field_7512.method_37421(), 1, class_1713.field_7794, new class_1799(Bh.field_1724.method_6047().method_7909()), new Int2ObjectOpenHashMap()));
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                break;
            case 19:
                for (int i11 = 0; i11 < this.Um.O(); i11++) {
                    Bh.method_1562().method_52787(new class_2846(class_2846.class_2847.field_12969, class_2338.field_10980, class_2350.field_11036));
                }
                break;
            case 20:
                Bh.method_1562().method_45730((String) If((char) (-1929510886)));
                if (this.Uw.u()) {
                    bl();
                    break;
                }
                break;
            case 21:
                String strReplace = ((String) If((char) 494993428)).replace((String) If((char) (-1746599915)), Ic(this.lJ.Q()));
                for (int i12 = 0; i12 < this.Uu.O(); i12++) {
                    Bh.method_1562().method_52787(new class_2805(0, strReplace));
                }
                if (this.Uw.u()) {
                    bl();
                    break;
                }
                break;
            case 22:
                boolean z = false;
                class_1707 class_1707Var = Bh.field_1724.field_7512;
                if (class_1707Var instanceof class_1707) {
                    class_1707 class_1707Var2 = class_1707Var;
                    for (int i13 = 0; i13 < class_1707Var2.method_7629().method_5439(); i13++) {
                        class_1735 class_1735VarMethod_7611 = class_1707Var2.method_7611(i13);
                        if (class_1735VarMethod_7611.method_7681() && class_1735VarMethod_7611.method_7677().method_7909() == class_1802.field_8573) {
                            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, class_1735VarMethod_7611.field_7874, 1, class_1713.field_7795, Bh.field_1724);
                        }
                        break;
                    }
                    for (int i14 = 0; i14 < class_1707Var2.method_7629().method_5439(); i14++) {
                        if ((class_1707Var2.method_7611(i14).method_7681() || this.Uv.u()) && i14 < 45) {
                            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, i14, 1, class_1713.field_7795, Bh.field_1724);
                            z = true;
                        }
                        if (i14 == 51) {
                            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, i14, 0, class_1713.field_7790, Bh.field_1724);
                        }
                    }
                }
                if (!z) {
                    for (class_1533 class_1533Var : Addon.x.tl()) {
                        if (class_1533Var instanceof class_1533) {
                            class_1533 class_1533Var2 = class_1533Var;
                            if (Bh.field_1724.method_33571().method_1022(class_1533Var2.method_19538()) < 3.0d) {
                                Bh.method_1562().method_52787(class_2824.method_34208(class_1533Var2, Bh.field_1724.method_5715(), class_1268.field_5808, class_1533Var2.method_19538()));
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 23:
                for (int i15 = 0; i15 < this.Um.O(); i15++) {
                    Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 45, Bh.field_1724.method_31548().field_7545, class_1713.field_7791, Bh.field_1724);
                }
                break;
            case 24:
                for (int i16 = 0; i16 < this.Um.O(); i16++) {
                    Bh.field_1724.field_3944.method_52787(new class_2868(0));
                    Bh.field_1724.field_3944.method_52787(new class_2868(1));
                }
                break;
            case 25:
                class_1297 class_1297VarMethod_5855 = Bh.field_1724.method_5854();
                if (class_1297VarMethod_5855 != null) {
                    class_2338 class_2338VarMethod_24515 = Bh.field_1724.method_24515();
                    class_243 class_243Var2 = new class_243(((double) class_2338VarMethod_24515.method_10263()) + 0.5d, class_2338VarMethod_24515.method_10264() + 1, ((double) class_2338VarMethod_24515.method_10260()) + 0.5d);
                    class_1297VarMethod_5855.method_30634(class_243Var2.field_1352, class_243Var2.field_1351 - 1.0d, class_243Var2.field_1350);
                    for (int i17 = 0; i17 < this.Un.O(); i17++) {
                        Bh.method_1562().method_52787(new class_2833(class_1297VarMethod_5855));
                    }
                } else if (this.Uw.u()) {
                    bl();
                }
                break;
            case 26:
                class_1703 class_1703Var = Bh.field_1724.field_7512;
                Int2ObjectArrayMap int2ObjectArrayMap2 = new Int2ObjectArrayMap();
                int2ObjectArrayMap2.put(0, new class_1799(class_1802.field_8094, 1));
                for (int i18 = 0; i18 < this.Ul.O() + 1.0d; i18++) {
                    Bh.method_1562().method_52787(new class_2813(class_1703Var.field_7763, class_1703Var.method_37421(), 36, -1, class_1713.field_7791, class_1703Var.method_34255().method_7972(), int2ObjectArrayMap2));
                }
                break;
            case 27:
                Bh.method_1562().method_45730((String) If((char) 1609039895));
                if (this.Uw.u()) {
                    bl();
                    break;
                }
                break;
        }
    }

    static {
        ___.___(428, A.class);
        ____.___428_200(A.class);
    }

    @a.a.a.a.a.b.b
    public void sV(C0006c event) {
        if (Bh.field_1724 == null || Bh.field_1687 == null) {
            return;
        }
        class_2670 class_2670VarO = event.o();
        if (class_2670VarO instanceof class_2670) {
            this.Uy = class_2670VarO.method_11517();
        }
    }

    private static /* synthetic */ String Id(int i) {
        return (String) If((char) (-2081947621));
    }

    @Override // a.a.a.b.a.b
    public void bs() {
        if (this.eH.u()) {
            bl();
        }
    }

    private static native Object If(char c);
}
