package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0023t;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import java.util.Objects;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1810;
import net.minecraft.class_1829;
import net.minecraft.class_2838;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/R.class */
public class R extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d FJ;
    private final a.a.a.b.a.b.b.d FI;
    private final a.a.a.b.a.b.b.d FM;
    private final a.a.a.b.a.b.b.f FG;
    private final a.a.a.b.a.b.b.i FR;
    private final a.a.a.b.a.b.b.i FE;
    private final a.a.a.b.a.b.b.d FP;
    private final C0031b O;
    private final a.a.a.b.a.b.b.d FQ;
    private final a.a.a.b.a.b.b.d FK;
    private final a.a.a.b.a.b.b.d FL;
    private final a.a.a.b.a.b.b.i ek;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.d FN;
    private final a.a.a.b.a.b.b.d FF;
    private final a.a.a.b.a.b.b.d FH;
    private final a.a.a.b.a.b.b.f FO;
    public static boolean $skidonion$1663226524;

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        int iPv;
        int iXO;
        if (bG()) {
            return;
        }
        if (this.ek.aq(a.a.a.b.a.b.a.c.oe) && event.s()) {
            return;
        }
        if (!(this.ek.aq(a.a.a.b.a.b.a.c.of) && event.t()) && this.O.h(this.bA.Q()) && a.a.a.a.b.d.b.zk()) {
            boolean z = Bh.field_1724.method_6079().method_7909() != class_1802.field_8288 || this.FQ.u();
            boolean z2 = ((double) a.a.a.a.b.d.b.zq(Bh.field_1724)) < this.FG.O() || xL();
            if (this.FN.u() && (iXO = a.a.a.a.b.d.c.xO(class_1802.field_8288)) != -1 && Bh.field_1724.method_31548().method_5438(this.FO.Q() - 1).method_7909() != class_1802.field_8288) {
                switch (((EnumC0115ac) this.FR.al()).ordinal()) {
                    case 0:
                        Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, iXO, 0, class_1713.field_7790, Bh.field_1724);
                        Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, (this.FO.Q() - 1) + 36, 0, class_1713.field_7790, Bh.field_1724);
                        Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, iXO, 0, class_1713.field_7790, Bh.field_1724);
                        a.a.a.a.b.d.b.zw();
                        break;
                    case 1:
                        Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, iXO, this.FO.Q() - 1, class_1713.field_7791, Bh.field_1724);
                        a.a.a.a.b.d.b.zw();
                        break;
                    case 2:
                        int i = Bh.field_1724.method_31548().field_7545;
                        a.a.a.a.b.d.c.zU(this.FO.Q() - 1);
                        Bh.method_1562().method_52787(new class_2838(iXO));
                        a.a.a.a.b.d.c.zU(i);
                        break;
                }
                if (z && ((!this.FF.u() || z2) && (this.FO.Q() - 1 != Bh.field_1724.method_31548().field_7545 || this.FP.u()))) {
                    a.a.a.a.b.d.c.zU(this.FO.Q() - 1);
                }
                this.O.a();
                return;
            }
            if (this.FF.u()) {
                if (z2) {
                    if (!this.FN.u() || !z) {
                        xM(class_1802.field_8288);
                        this.O.a();
                        return;
                    } else {
                        int iPv2 = a.a.a.a.b.d.c.pv(class_1802.field_8288);
                        if (iPv2 != -1 && (iPv2 != Bh.field_1724.method_31548().field_7545 || this.FP.u())) {
                            a.a.a.a.b.d.c.zU(iPv2);
                        }
                    }
                }
            } else if (this.FN.u() && z && (iPv = a.a.a.a.b.d.c.pv(class_1802.field_8288)) != -1 && (iPv != Bh.field_1724.method_31548().field_7545 || this.FP.u())) {
                a.a.a.a.b.d.c.zU(iPv);
            }
            if (((this.FL.u() && (((Bh.field_1724.method_6047().method_7909() instanceof class_1829) || Bh.field_1724.method_6047().method_7909() == class_1802.field_49814) && !a.a.a.a.b.i.d.a(Bh.field_1724.method_6047()))) || ((this.FJ.u() && Bh.field_1724.method_6047().method_7909() != class_1802.field_8463 && Bh.field_1724.method_6047().method_7909() != class_1802.field_8367) || ((this.FM.u() && (Bh.field_1724.method_6047().method_7909() instanceof class_1810)) || (this.FK.u() && Bh.field_1724.method_6047().method_7909() == class_1802.field_8288)))) && Bh.field_1690.field_1904.method_1434() && this.FI.u()) {
                xM(class_1802.field_8463);
                this.O.a();
                return;
            }
            S s = (S) this.FE.al();
            if (s == S.hM) {
                xM(class_1802.field_8255);
                this.O.a();
                return;
            }
            if (s == S.hN) {
                xM(class_1802.field_8233);
                this.O.a();
                return;
            }
            if (s == S.hK) {
                xM(class_1802.field_8301);
                this.O.a();
            } else if (s == S.hJ) {
                xM(class_1802.field_8288);
                this.O.a();
            } else if (s == S.hL) {
                xM(class_1802.field_8463);
                this.O.a();
            }
        }
    }

    private native boolean xL();

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((S) this.FE.al()).name();
    }

    private native int xN();

    private native void xM(class_1792 item);

    public native int xO(class_1792 item);

    static {
        ___.___(avcodec.AV_CODEC_ID_PFM, R.class);
        ____.___248_60(R.class);
    }

    @a.a.a.a.a.b.b
    public native void xK(C0023t event);

    public R() {
        super((String) xP((char) 1242038272), a.a.a.b.a.h.eF);
        this.FE = bB(new a.a.a.b.a.b.b.i((String) xP((char) (-1451687935)), S.hJ));
        this.FF = bA(new a.a.a.b.a.b.b.d((String) xP((char) (-1508179966)), true).B());
        String str = (String) xP((char) (-2043609085));
        a.a.a.b.a.b.b.d dVar = this.FF;
        Objects.requireNonNull(dVar);
        this.FG = bz(new a.a.a.b.a.b.b.f(str, 16.0d, 0.0d, 36.0d, 0.1d, dVar::y));
        String str2 = (String) xP((char) 739704836);
        a.a.a.b.a.b.b.d dVar2 = this.FF;
        Objects.requireNonNull(dVar2);
        this.FH = bA(new a.a.a.b.a.b.b.d(str2, true, dVar2::y));
        this.FI = bA(new a.a.a.b.a.b.b.d((String) xP((char) 1860435973), true).B());
        String str3 = (String) xP((char) 2133524486);
        a.a.a.b.a.b.b.d dVar3 = this.FI;
        Objects.requireNonNull(dVar3);
        this.FJ = bA(new a.a.a.b.a.b.b.d(str3, false, dVar3::y));
        String str4 = (String) xP((char) (-2112684025));
        a.a.a.b.a.b.b.d dVar4 = this.FI;
        Objects.requireNonNull(dVar4);
        this.FK = bA(new a.a.a.b.a.b.b.d(str4, false, dVar4::y));
        String str5 = (String) xP((char) 726794248);
        a.a.a.b.a.b.b.d dVar5 = this.FI;
        Objects.requireNonNull(dVar5);
        this.FL = bA(new a.a.a.b.a.b.b.d(str5, true, dVar5::y));
        String str6 = (String) xP((char) 2057699337);
        a.a.a.b.a.b.b.d dVar6 = this.FI;
        Objects.requireNonNull(dVar6);
        this.FM = bA(new a.a.a.b.a.b.b.d(str6, false, dVar6::y));
        this.FN = bA(new a.a.a.b.a.b.b.d((String) xP((char) (-1260584950)), false).B());
        String str7 = (String) xP((char) 1661665291);
        a.a.a.b.a.b.b.d dVar7 = this.FN;
        Objects.requireNonNull(dVar7);
        this.FO = bz(new a.a.a.b.a.b.b.f(str7, 1.0d, 1.0d, 9.0d, 1.0d, dVar7::y));
        String str8 = (String) xP((char) 1758068748);
        a.a.a.b.a.b.b.d dVar8 = this.FN;
        Objects.requireNonNull(dVar8);
        this.FP = bA(new a.a.a.b.a.b.b.d(str8, false, dVar8::y));
        String str9 = (String) xP((char) 246218765);
        a.a.a.b.a.b.b.d dVar9 = this.FN;
        Objects.requireNonNull(dVar9);
        this.FQ = bA(new a.a.a.b.a.b.b.d(str9, false, dVar9::y));
        this.FR = bB(new a.a.a.b.a.b.b.i((String) xP((char) (-304414706)), EnumC0115ac.iA));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) xP((char) (-1181614065)), 50.0d, 0.0d, 500.0d, 1.0d));
        this.ek = bB(new a.a.a.b.a.b.b.i((String) xP((char) 673710096), a.a.a.b.a.b.a.c.od));
        this.O = new C0031b();
        aU((String) xP((char) (-1147666415)));
    }

    private static native Object xP(char c);
}
