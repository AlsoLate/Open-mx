package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.i.C0169j;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import net.minecraft.class_1268;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1733;
import net.minecraft.class_1738;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2480;
import net.minecraft.class_2815;
import net.minecraft.class_2868;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import net.minecraft.class_437;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/i.class */
public class C0142i extends a.a.a.b.a.b {
    private final C0031b fa;
    private final a.a.a.b.a.b.b.d eF;
    private final a.a.a.b.a.b.b.d eG;
    private boolean fe;
    private EnumC0124al eR;
    private final a.a.a.b.a.b.b.h eP;
    private final a.a.a.b.a.b.b.d eE;
    public class_2338 eS;
    private final a.a.a.b.a.b.b.d eH;
    private class_2338 fd;
    private final a.a.a.b.a.b.b.d eJ;
    private final a.a.a.b.a.b.b.f eA;
    private final a.a.a.b.a.b.b.i eM;
    private final a.a.a.b.a.b.b.d eL;
    private final a.a.a.b.a.b.b.d eK;
    public static C0142i ez;
    private final a.a.a.b.a.b.b.f ed;
    private int fh;
    private int eX;
    public boolean eQ;
    private final C0031b eY;
    private final a.a.a.b.a.b.b.d eO;
    private final a.a.a.b.a.b.b.f eI;
    private double ff;
    private final C0031b fc;
    private final C0031b fi;
    private final a.a.a.b.a.b.b.f eD;
    private boolean eV;
    private boolean fg;
    private final C0031b eZ;
    private final a.a.a.b.a.b.b.i eN;
    private final a.a.a.b.a.b.b.f eC;
    private final a.a.a.b.a.b.b.f eB;
    private boolean eW;
    private final C0031b fb;
    private final a.a.a.b.a.b.b.f ew;
    private boolean eU;
    private class_2338 eT;
    public static boolean $skidonion$580121685;

    private int[] gf(class_1733 h) {
        class_1792 class_1792VarMethod_7909;
        for (int i = 0; i < 27; i++) {
            class_1799 class_1799VarMethod_7677 = h.method_7611(i).method_7677();
            if (!class_1799VarMethod_7677.method_7960() && ((class_1792VarMethod_7909 = class_1799VarMethod_7677.method_7909()) == class_1802.field_8288 || (class_1792VarMethod_7909 instanceof class_1738) || class_1792VarMethod_7909 == class_1802.field_8463 || class_1792VarMethod_7909 == class_1802.field_8367 || class_1792VarMethod_7909 == class_1802.field_8301 || class_1792VarMethod_7909 == class_1802.field_8281 || class_1792VarMethod_7909 == class_1802.field_8287 || class_1792VarMethod_7909 == class_1802.field_8634)) {
                return new int[]{i, -1};
            }
        }
        for (int i2 = 0; i2 < 27; i2++) {
            if (!h.method_7611(i2).method_7677().method_7960()) {
                return new int[]{i2, -1};
            }
        }
        return null;
    }

    private void gc() {
        if (Bh.field_1724.field_7512 instanceof class_1733) {
            this.eV = this.eE.u();
            this.eW = false;
            this.eT = this.eS;
            this.eR = EnumC0124al.jX;
            return;
        }
        if (this.eU || !this.eZ.e(this.eC.O()) || this.eS == null) {
            return;
        }
        this.eU = true;
        if (this.eO.u()) {
            this.eQ = true;
        }
        gw(this.eS);
        if (this.eM.al() == ay.kP) {
            Bh.field_1724.method_6104(class_1268.field_5808);
        }
        this.eZ.a();
        this.fb.a();
    }

    private Integer ge(class_1733 h) {
        int[] iArrGi = gi(h);
        if (iArrGi == null) {
            return null;
        }
        return Integer.valueOf(iArrGi[0]);
    }

    private void fZ() {
        class_2338 class_2338VarGq;
        class_2338 class_2338VarGp = gp();
        if (class_2338VarGp != null) {
            this.eS = class_2338VarGp;
            this.eR = EnumC0124al.jW;
            return;
        }
        if (gr() != -1) {
            this.eR = EnumC0124al.jV;
            return;
        }
        if (this.eJ.u() && !this.fg && this.fh < 1 && ((class_2338VarGq = gq()) != null || gs() != -1)) {
            this.fh++;
            this.eS = class_2338VarGq;
            this.eR = class_2338VarGq == null ? EnumC0124al.jY : EnumC0124al.jZ;
        } else if (gq() != null || gs() != -1) {
            this.eR = EnumC0124al.jU;
        } else {
            bm((String) gH((char) (-1319501824)));
            bl();
        }
    }

    private void gC(int handlerSlot, int old) {
        switch (((EnumC0119ag) this.eN.al()).ordinal()) {
            case 1:
                if (handlerSlot >= 36 && handlerSlot <= 44) {
                    Bh.field_1724.method_31548().field_7545 = old;
                    Bh.field_1724.field_3944.method_52787(new class_2868(old));
                } else {
                    a.a.a.a.b.d.c.zS(handlerSlot, Bh.field_1724.method_31548().field_7545);
                    a.a.a.a.b.d.b.zw();
                }
                break;
            case 2:
            case 3:
                a.a.a.a.b.d.c.zS(handlerSlot, Bh.field_1724.method_31548().field_7545);
                a.a.a.a.b.d.b.zw();
                break;
        }
    }

    private void gb(class_2338 pos) {
        class_2338 class_2338VarMethod_10074 = pos.method_10074();
        if (!Bh.field_1687.method_8320(class_2338VarMethod_10074).method_26215() && !Bh.field_1687.method_8320(class_2338VarMethod_10074).method_45474()) {
            class_3965 class_3965Var = new class_3965(class_2338VarMethod_10074.method_46558().method_1031(0.0d, 0.5d, 0.0d), class_2350.field_11036, class_2338VarMethod_10074, false);
            a.a.a.b.a.b.bI(id -> {
                return new class_2885(class_1268.field_5808, class_3965Var, id);
            });
            if (this.eM.al() == ay.kP) {
                Bh.field_1724.method_6104(class_1268.field_5808);
                return;
            }
            return;
        }
        class_2350 class_2350VarJm = a.a.a.a.b.i.f.Jm(pos, this.ew.O());
        if (class_2350VarJm == null) {
            class_2350VarJm = a.a.a.a.b.i.f.Jk(pos);
        }
        if (class_2350VarJm == null) {
            return;
        }
        class_3965 class_3965Var2 = new class_3965(pos.method_46558().method_43206(class_2350VarJm, 0.5d), class_2350VarJm.method_10153(), pos.method_10093(class_2350VarJm), false);
        a.a.a.b.a.b.bI(id2 -> {
            return new class_2885(class_1268.field_5808, class_3965Var2, id2);
        });
        if (this.eM.al() == ay.kP) {
            Bh.field_1724.method_6104(class_1268.field_5808);
        }
    }

    private class_2338 gp() {
        double dO = this.ew.O();
        for (class_2338 class_2338Var : class_2338.method_25996(Bh.field_1724.method_24515(), (int) dO, (int) dO, (int) dO)) {
            if ((Bh.field_1687.method_8320(class_2338Var).method_26204() instanceof class_2480) && Bh.field_1724.method_33571().method_1025(class_2338Var.method_46558()) <= dO * dO) {
                return class_2338Var.method_10062();
            }
        }
        return null;
    }

    public C0142i() {
        super((String) gH((char) 583467009), (String) gH((char) 1565196290), a.a.a.b.a.h.eF);
        this.ew = bz(new a.a.a.b.a.b.b.f((String) gH((char) (-1882914813)), 4.0d, 1.0d, 6.0d, 0.1d)).l((String) gH((char) (-1027801084)));
        this.eA = bz(new a.a.a.b.a.b.b.f((String) gH((char) (-1570504699)), 50.0d, 0.0d, 1000.0d, 1.0d).X((String) gH((char) 773586950))).l((String) gH((char) (-1461583865)));
        this.eB = bz(new a.a.a.b.a.b.b.f((String) gH((char) 804651016), 5.0d, 1.0d, 10.0d, 1.0d)).l((String) gH((char) (-1748172791)));
        this.eC = bz(new a.a.a.b.a.b.b.f((String) gH((char) 1306918922), 100.0d, 0.0d, 500.0d, 1.0d).X((String) gH((char) (-230424570)))).l((String) gH((char) 466092043));
        this.ed = bz(new a.a.a.b.a.b.b.f((String) gH((char) 45088780), 100.0d, 0.0d, 500.0d, 1.0d).X((String) gH((char) (-2138374138)))).l((String) gH((char) 140312589));
        this.eD = bz(new a.a.a.b.a.b.b.f((String) gH((char) (-1568210930)), 100.0d, 0.0d, 500.0d, 1.0d).X((String) gH((char) 175833094))).l((String) gH((char) 1073217551));
        this.eE = bA(new a.a.a.b.a.b.b.d((String) gH((char) (-1968701424)), true)).l((String) gH((char) 769064977));
        this.eF = bA(new a.a.a.b.a.b.b.d((String) gH((char) 2120482834), true)).l((String) gH((char) 916455443));
        this.eG = bA(new a.a.a.b.a.b.b.d((String) gH((char) (-1090453484)), true)).l((String) gH((char) 119472149));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) gH((char) (-1409875946)), true)).l((String) gH((char) 857210903));
        this.eI = bz(new a.a.a.b.a.b.b.f((String) gH((char) (-1111752680)), 500.0d, 0.0d, 2000.0d, 1.0d, () -> {
            return this.eH.u();
        }).X((String) gH((char) (-573964282)))).l((String) gH((char) 1062207513));
        this.eJ = bA(new a.a.a.b.a.b.b.d((String) gH((char) 1250361370), true)).l((String) gH((char) 1192755227));
        this.eK = bA(new a.a.a.b.a.b.b.d((String) gH((char) (-1134034916)), false, () -> {
            return this.eJ.u();
        })).l((String) gH((char) (-1613627363)));
        this.eL = bA(new a.a.a.b.a.b.b.d((String) gH((char) (-177405922)), true)).l((String) gH((char) 1600258079));
        this.eM = bB(new a.a.a.b.a.b.b.i((String) gH((char) 2039676960), ay.kR)).l((String) gH((char) 1842872353));
        this.eN = bB(new a.a.a.b.a.b.b.i((String) gH((char) 400621602), EnumC0119ag.jf)).l((String) gH((char) 919142435));
        this.eO = bA(new a.a.a.b.a.b.b.d((String) gH((char) 156237860), true)).l((String) gH((char) 2117206053));
        this.eP = bx(new a.a.a.b.a.b.b.h((String) gH((char) (-336199642)), (String) gH((char) (-1963917273)))).l((String) gH((char) (-1920204760)));
        this.eQ = false;
        this.eR = EnumC0124al.jU;
        this.eX = 0;
        this.eY = new C0031b();
        this.eZ = new C0031b();
        this.fa = new C0031b();
        this.fb = new C0031b();
        this.fc = new C0031b();
        this.fe = false;
        this.ff = 50.0d;
        this.fg = false;
        this.fh = 0;
        this.fi = new C0031b();
        aU((String) gH((char) 1706033193));
        ez = this;
    }

    private class_2338 gt() {
        double dO = this.ew.O();
        class_2338 class_2338VarMethod_24515 = Bh.field_1724.method_24515();
        if (gu(class_2338VarMethod_24515, dO)) {
            return class_2338VarMethod_24515;
        }
        ArrayList arrayList = new ArrayList();
        for (class_2338 class_2338Var : class_2338.method_25996(class_2338VarMethod_24515, (int) dO, (int) dO, (int) dO)) {
            if (!class_2338Var.equals(class_2338VarMethod_24515) && !class_2338Var.equals(class_2338VarMethod_24515.method_10084()) && !class_2338Var.equals(class_2338VarMethod_24515.method_10086(2)) && gu(class_2338Var, dO)) {
                arrayList.add(class_2338Var.method_10062());
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        arrayList.sort(Comparator.comparingDouble(p -> {
            return gv(class_2338VarMethod_24515, p);
        }));
        return (class_2338) arrayList.get(0);
    }

    private void go() {
        if (Bh.field_1755 != null) {
            this.eQ = false;
            Bh.method_1507((class_437) null);
        } else {
            this.eQ = false;
        }
        if (Bh.field_1724.field_7512 != null && Bh.field_1724.field_7512 != Bh.field_1724.field_7498) {
            Bh.field_1724.field_3944.method_52787(new class_2815(Bh.field_1724.field_7512.field_7763));
            Bh.field_1724.field_7512 = Bh.field_1724.field_7498;
        }
        if (this.eG.u() && this.eT != null) {
            gx(this.eT);
        }
        this.eT = null;
        this.eS = null;
        this.eU = false;
        this.eR = this.eH.u() ? EnumC0124al.kb : EnumC0124al.jU;
        if (this.eR == EnumC0124al.kb) {
            if (this.eI.O() <= 0.0d) {
                bl();
            } else {
                this.fi.a();
                this.eR = EnumC0124al.kc;
            }
        }
    }

    private void gm() {
        if (this.eF.u()) {
            class_1703 class_1703Var = Bh.field_1724.field_7512;
            if (class_1703Var instanceof class_1733) {
                Map mapGk = gk();
                for (int i = 27; i < 36; i++) {
                    class_1799 class_1799VarMethod_7677 = class_1703Var.method_7611(i).method_7677();
                    if (!class_1799VarMethod_7677.method_7960() && ((mapGk == null || !mapGk.containsValue(class_1799VarMethod_7677.method_7909())) && class_1799VarMethod_7677.method_7909() != class_1802.field_8288)) {
                        Bh.field_1761.method_2906(class_1703Var.field_7763, i, 0, class_1713.field_7794, Bh.field_1724);
                        return;
                    }
                }
            }
        }
    }

    private void gy() {
        if (!this.fe || this.fd == null) {
            return;
        }
        if (Bh.field_1687 == null || Bh.field_1687.method_22347(this.fd)) {
            this.fe = false;
            this.fd = null;
        } else if (this.fc.e(this.ff * 0.61d)) {
            class_2338 class_2338Var = this.fd;
            class_2350 class_2350VarGz = gz(class_2338Var);
            Bh.field_1761.method_2910(class_2338Var, class_2350VarGz);
            Bh.field_1761.method_2902(class_2338Var, class_2350VarGz);
            this.fe = false;
            this.fd = null;
        }
    }

    private class_2338 gq() {
        double dO = this.ew.O();
        for (class_2338 class_2338Var : class_2338.method_25996(Bh.field_1724.method_24515(), (int) dO, (int) dO, (int) dO)) {
            if (Bh.field_1687.method_8320(class_2338Var).method_27852(class_2246.field_10443) && Bh.field_1724.method_33571().method_1025(class_2338Var.method_46558()) <= dO * dO) {
                return class_2338Var.method_10062();
            }
        }
        return null;
    }

    @Override // a.a.a.b.a.b
    public void am() {
        if (bG() || Bh.field_1761 == null) {
            return;
        }
        gy();
        switch (this.eR.ordinal()) {
            case 0:
                fZ();
                break;
            case 1:
                ga();
                break;
            case 2:
                gc();
                break;
            case 3:
                gd();
                break;
            case 4:
            case 5:
            case 6:
                gg();
                break;
            case 8:
                if (this.fi.e(this.eI.O())) {
                    bl();
                }
                break;
        }
    }

    private boolean gl() {
        Map mapGk = gk();
        if (mapGk == null || mapGk.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : mapGk.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if (iIntValue >= 0 && iIntValue <= 40) {
                if (!(iIntValue >= 36 ? Bh.field_1724.method_31548().method_5438(iIntValue - 36) : Bh.field_1724.method_31548().method_5438(iIntValue)).method_31574((class_1792) entry.getValue())) {
                    return false;
                }
            }
        }
        return true;
    }

    private int gr() {
        int i = 0;
        while (i < 36) {
            class_1799 class_1799VarMethod_5438 = Bh.field_1724.method_31548().method_5438(i);
            if ((class_1799VarMethod_5438.method_7909() instanceof class_1747) && (class_1799VarMethod_5438.method_7909().method_7711() instanceof class_2480)) {
                return i < 9 ? 36 + i : i;
            }
            i++;
        }
        return -1;
    }

    private Map gk() {
        String strAb = this.eP.ab();
        if (strAb == null || strAb.isEmpty()) {
            return null;
        }
        try {
            return Addon.i.ab(strAb);
        } catch (Exception e) {
            return null;
        }
    }

    static {
        ___.___(53, C0142i.class);
        ____.___53_190(C0142i.class);
    }

    private int gj(class_1733 h) {
        class_1792 class_1792VarMethod_7909;
        Map mapGk = gk();
        if (mapGk == null || mapGk.isEmpty()) {
            for (int i = 0; i < 27; i++) {
                class_1799 class_1799VarMethod_7677 = h.method_7611(i).method_7677();
                if (!class_1799VarMethod_7677.method_7960() && ((class_1792VarMethod_7909 = class_1799VarMethod_7677.method_7909()) == class_1802.field_8288 || (class_1792VarMethod_7909 instanceof class_1738) || class_1792VarMethod_7909 == class_1802.field_8463 || class_1792VarMethod_7909 == class_1802.field_8367 || class_1792VarMethod_7909 == class_1802.field_8281 || class_1792VarMethod_7909 == class_1802.field_8301)) {
                    return i;
                }
            }
            return -1;
        }
        for (Map.Entry entry : mapGk.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if (iIntValue >= 0 && iIntValue <= 40) {
                class_1799 class_1799VarMethod_5438 = iIntValue >= 36 ? Bh.field_1724.method_31548().method_5438(iIntValue - 36) : Bh.field_1724.method_31548().method_5438(iIntValue);
                if (class_1799VarMethod_5438.method_7960() || !class_1799VarMethod_5438.method_31574((class_1792) entry.getValue())) {
                    for (int i2 = 0; i2 < 27; i2++) {
                        if (h.method_7611(i2).method_7677().method_31574((class_1792) entry.getValue())) {
                            return i2;
                        }
                    }
                }
            }
        }
        return -1;
    }

    private void gw(class_2338 pos) {
        class_3965 class_3965Var = new class_3965(pos.method_46558().method_1031(0.0d, 0.5d, 0.0d), class_2350.field_11036, pos, false);
        a.a.a.b.a.b.bI(id -> {
            return new class_2885(class_1268.field_5808, class_3965Var, id);
        });
    }

    private int gh() {
        for (int i = 0; i < 36; i++) {
            if (Bh.field_1724.method_31548().method_5438(i).method_7960()) {
                return i;
            }
        }
        return -1;
    }

    private void gd() {
        if (!(Bh.field_1724.field_7512 instanceof class_1733)) {
            if (this.fb.e(1500.0d)) {
                if (this.eS != null) {
                    if (this.eO.u()) {
                        this.eQ = true;
                    }
                    gw(this.eS);
                }
                this.fb.a();
                if (this.eS == null) {
                    go();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.eV) {
            gm();
            go();
            return;
        }
        if (this.fa.e(this.eA.O())) {
            if (this.eH.u() && !this.eW && gl()) {
                gm();
                go();
                return;
            }
            this.eW = true;
            class_1733 class_1733Var = (class_1733) Bh.field_1724.field_7512;
            int iO = (int) this.eB.O();
            int i = 0;
            for (int i2 = 0; i2 < iO; i2++) {
                int[] iArrGi = gi(class_1733Var);
                if (iArrGi == null) {
                    gm();
                    go();
                    return;
                }
                boolean zLw = false;
                C0169j c0169j = C0169j.kY;
                if (c0169j != null && !gk().isEmpty()) {
                    zLw = c0169j.lw(Bh.field_1724.method_31548(), iArrGi[0], class_1733Var.method_7611(iArrGi[0]).method_7677().method_7972());
                }
                if (!zLw) {
                    int iMethod_7947 = class_1733Var.method_7611(0).method_7677().method_7947() + class_1733Var.method_7611(iArrGi[0]).method_7677().method_7947();
                    Bh.field_1761.method_2906(class_1733Var.field_7763, iArrGi[0], 0, class_1713.field_7794, Bh.field_1724);
                    if (class_1733Var.method_7611(0).method_7677().method_7947() + class_1733Var.method_7611(iArrGi[0]).method_7677().method_7947() != iMethod_7947) {
                        zLw = true;
                    }
                }
                if (zLw) {
                    i++;
                }
            }
            if (i == 0) {
                this.eX++;
                if (this.eX >= 3) {
                    gm();
                    go();
                    return;
                }
            } else {
                this.eX = 0;
            }
            this.fa.a();
        }
    }

    private double gv(class_2338 a2, class_2338 b) {
        double dMethod_10263 = a2.method_10263() - b.method_10263();
        double dMethod_10260 = a2.method_10260() - b.method_10260();
        return (dMethod_10263 * dMethod_10263) + (dMethod_10260 * dMethod_10260);
    }

    private void fY() {
        this.eR = EnumC0124al.jU;
        this.eS = null;
        this.eT = null;
        this.eU = false;
        this.eV = false;
        this.eW = false;
        this.eX = 0;
        this.fg = false;
        this.fh = 0;
        this.fe = false;
        this.fd = null;
        this.eY.a();
        this.eZ.a();
        this.fa.a();
        this.fb.a();
    }

    private int[] gi(class_1733 h) {
        class_1792 class_1792VarMethod_7909;
        Map mapGk = gk();
        if (mapGk != null && !mapGk.isEmpty()) {
            for (Map.Entry entry : mapGk.entrySet()) {
                int iIntValue = ((Integer) entry.getKey()).intValue();
                if (iIntValue >= 0 && iIntValue <= 35) {
                    class_1799 class_1799VarMethod_5438 = Bh.field_1724.method_31548().method_5438(iIntValue);
                    if (class_1799VarMethod_5438.method_7960() || !class_1799VarMethod_5438.method_31574((class_1792) entry.getValue()) || class_1799VarMethod_5438.method_7947() < class_1799VarMethod_5438.method_7914()) {
                        for (int i = 0; i < 27; i++) {
                            if (h.method_7611(i).method_7677().method_31574((class_1792) entry.getValue())) {
                                return new int[]{i, iIntValue};
                            }
                        }
                    }
                }
            }
            return null;
        }
        for (int i2 = 0; i2 < 27; i2++) {
            class_1799 class_1799VarMethod_7677 = h.method_7611(i2).method_7677();
            if (!class_1799VarMethod_7677.method_7960() && ((class_1792VarMethod_7909 = class_1799VarMethod_7677.method_7909()) == class_1802.field_8288 || (class_1792VarMethod_7909 instanceof class_1738) || class_1792VarMethod_7909 == class_1802.field_8463 || class_1792VarMethod_7909 == class_1802.field_8367 || class_1792VarMethod_7909 == class_1802.field_8301 || class_1792VarMethod_7909 == class_1802.field_8281 || class_1792VarMethod_7909 == class_1802.field_8287 || class_1792VarMethod_7909 == class_1802.field_8634)) {
                return new int[]{i2, -1};
            }
        }
        for (int i3 = 0; i3 < 27; i3++) {
            if (!h.method_7611(i3).method_7677().method_7960()) {
                return new int[]{i3, -1};
            }
        }
        return null;
    }

    private class_2350 gz(class_2338 pos) {
        try {
            class_2350 class_2350VarGz = a.a.a.a.b.i.f.gz(pos);
            if (class_2350VarGz != null) {
                return class_2350VarGz;
            }
        } catch (Exception e) {
        }
        return class_2350.field_11036;
    }

    private double gA(class_2338 pos) {
        try {
            return a.a.a.b.a.a.c.m.xv(pos);
        } catch (Exception e) {
            return 50.0d;
        }
    }

    private void ga() {
        if (this.eY.e(this.ed.O())) {
            class_2338 class_2338VarGp = gp();
            if (class_2338VarGp != null) {
                this.eS = class_2338VarGp;
                this.eR = EnumC0124al.jW;
                return;
            }
            int iGr = gr();
            if (iGr == -1) {
                this.eR = EnumC0124al.jU;
                return;
            }
            class_2338 class_2338VarGt = gt();
            if (class_2338VarGt == null) {
                return;
            }
            int i = Bh.field_1724.method_31548().field_7545;
            gB(iGr);
            gb(class_2338VarGt);
            gC(iGr, i);
            this.eY.a();
            this.eS = class_2338VarGt;
        }
    }

    private int gs() {
        int i = 0;
        while (i < 36) {
            if (Bh.field_1724.method_31548().method_5438(i).method_31574(class_1802.field_8466)) {
                return i < 9 ? 36 + i : i;
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x0201  */
    private void gg() {
        switch (this.eR.ordinal()) {
            case 4:
                class_2338 class_2338VarGq = gq();
                if (class_2338VarGq != null) {
                    this.eS = class_2338VarGq;
                    this.eR = EnumC0124al.jZ;
                    break;
                } else if (this.eY.e(this.ed.O())) {
                    int iGs = gs();
                    if (iGs == -1) {
                        this.eR = EnumC0124al.jU;
                        break;
                    } else {
                        class_2338 class_2338VarGt = gt();
                        if (class_2338VarGt != null) {
                            int i = Bh.field_1724.method_31548().field_7545;
                            gB(iGs);
                            gb(class_2338VarGt);
                            gC(iGs, i);
                            this.eY.a();
                            this.eS = class_2338VarGt;
                            this.eR = EnumC0124al.jZ;
                            break;
                        }
                    }
                }
                break;
            case 5:
                if (Bh.field_1724.field_7512 instanceof class_1707) {
                    this.eV = this.eE.u();
                    this.eW = false;
                    this.eR = EnumC0124al.ka;
                    break;
                } else if (!this.eU && this.eZ.e(this.eD.O()) && this.eS != null) {
                    this.eU = true;
                    if (this.eO.u()) {
                        this.eQ = true;
                    }
                    gw(this.eS);
                    if (this.eM.al() == ay.kP) {
                        Bh.field_1724.method_6104(class_1268.field_5808);
                    }
                    this.eZ.a();
                    this.fb.a();
                    break;
                }
                break;
            case 6:
                if (!(Bh.field_1724.field_7512 instanceof class_1707)) {
                    if (this.fb.e(3000.0d)) {
                        go();
                        break;
                    }
                } else if (this.fa.e(this.eA.O())) {
                    class_1703 class_1703Var = Bh.field_1724.field_7512;
                    int i2 = -1;
                    for (int i3 = 0; i3 < 27; i3++) {
                        class_1799 class_1799VarMethod_7677 = class_1703Var.method_7611(i3).method_7677();
                        if ((class_1799VarMethod_7677.method_7909() instanceof class_1747) && (class_1799VarMethod_7677.method_7909().method_7711() instanceof class_2480)) {
                            i2 = i3;
                            if (i2 != -1) {
                                go();
                            } else if (gh() == -1) {
                                go();
                                bl();
                            } else {
                                Bh.field_1761.method_2906(class_1703Var.field_7763, i2, 0, class_1713.field_7794, Bh.field_1724);
                                this.fg = true;
                                if (this.eK.u()) {
                                    gn();
                                    this.eR = EnumC0124al.jU;
                                    this.eT = null;
                                    this.eS = null;
                                    this.eU = false;
                                } else {
                                    go();
                                }
                            }
                        }
                        break;
                    }
                    if (i2 != -1) {
                        go();
                    } else if (gh() == -1) {
                        go();
                        bl();
                    } else {
                        Bh.field_1761.method_2906(class_1703Var.field_7763, i2, 0, class_1713.field_7794, Bh.field_1724);
                        this.fg = true;
                        if (this.eK.u()) {
                            gn();
                            this.eR = EnumC0124al.jU;
                            this.eT = null;
                            this.eS = null;
                            this.eU = false;
                        } else {
                            go();
                        }
                    }
                    break;
                }
                break;
        }
    }

    private void gB(int handlerSlot) {
        switch (((EnumC0119ag) this.eN.al()).ordinal()) {
            case 1:
                if (handlerSlot >= 36 && handlerSlot <= 44) {
                    int i = handlerSlot - 36;
                    Bh.field_1724.method_31548().field_7545 = i;
                    Bh.field_1724.field_3944.method_52787(new class_2868(i));
                } else {
                    a.a.a.a.b.d.c.zS(handlerSlot, Bh.field_1724.method_31548().field_7545);
                }
                break;
            case 2:
            case 3:
                a.a.a.a.b.d.c.zS(handlerSlot, Bh.field_1724.method_31548().field_7545);
                break;
        }
    }

    private void gx(class_2338 pos) {
        if (pos == null || Bh.field_1687 == null || Bh.field_1687.method_22347(pos)) {
            return;
        }
        this.fe = true;
        this.fd = pos.method_10062();
        this.fc.a();
        this.ff = gA(pos);
    }

    @Override // a.a.a.b.a.b
    public void v() {
        fY();
        fZ();
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return this.eR.name();
    }

    private void gn() {
        if (Bh.field_1755 != null) {
            this.eQ = false;
            Bh.method_1507((class_437) null);
        } else {
            this.eQ = false;
        }
        if (Bh.field_1724.field_7512 == null || Bh.field_1724.field_7512 == Bh.field_1724.field_7498) {
            return;
        }
        Bh.field_1724.field_3944.method_52787(new class_2815(Bh.field_1724.field_7512.field_7763));
        Bh.field_1724.field_7512 = Bh.field_1724.field_7498;
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.eQ = false;
        fY();
    }

    private boolean gu(class_2338 pos, double range) {
        if (!a.a.a.a.b.i.f.IQ(pos, range) || !Bh.field_1687.method_8320(pos.method_10084()).method_26215() || !Bh.field_1687.method_8320(pos.method_10086(2)).method_26215()) {
            return false;
        }
        int i = 0;
        for (class_2350 class_2350Var : new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11034, class_2350.field_11039}) {
            if (Bh.field_1687.method_8320(pos.method_10093(class_2350Var)).method_26215() && Bh.field_1687.method_8320(pos.method_10093(class_2350Var).method_10084()).method_26215()) {
                i++;
            }
        }
        return i >= 1;
    }

    private static native Object gH(char c);
}
