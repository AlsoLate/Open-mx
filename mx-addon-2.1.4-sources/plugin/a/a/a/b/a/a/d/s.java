package a.a.a.b.a.a.d;

import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.U;
import a.a.a.a.a.a.W;
import a.a.a.a.b.a.C0031b;
import a.a.a.a.b.a.C0040k;
import java.util.Random;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/s.class */
public class s extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d HO;
    private final Random lp;
    public static boolean HJ;
    private final a.a.a.b.a.b.b.f bJ;
    boolean HS;
    private final a.a.a.b.a.b.b.d HL;
    private final a.a.a.b.a.b.b.f HP;
    private final a.a.a.b.a.b.b.d HQ;
    private final C0031b bO;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.d HM;
    private final a.a.a.b.a.b.b.i HK;
    private final a.a.a.b.a.b.b.f HN;
    private final C0031b HR;
    public static boolean $skidonion$81017913;

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (a.a.a.a.b.d.b.bH() && Bh.field_1724.method_6030().method_7909() == class_1802.field_8102) {
            this.HS = true;
        } else {
            this.HR.a();
            this.HS = false;
        }
    }

    private native class_1657 wa();

    private native void yJ(double x, double y, double z, boolean ground);

    @a.a.a.a.a.b.b
    protected void C(Q event) {
        if (!bG() && this.bO.h((long) (this.bA.O() * 1000.0d)) && this.HR.h((long) (this.HP.O() * 1000.0d)) && this.HS) {
            class_2846 class_2846VarO = event.o();
            if ((class_2846VarO instanceof class_2846) && class_2846VarO.method_12363() == class_2846.class_2847.field_12974) {
                HJ = true;
                if (this.HQ.u()) {
                    bm((String) yL((char) 877920256));
                }
                Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12981));
                if (this.HK.al() == q.hn) {
                    for (int i = 0; i < yK(); i++) {
                        yJ(Bh.field_1724.method_23317(), this.HO.u() ? Bh.field_1724.method_23318() : Bh.field_1724.method_23318() - 1.0E-10d, Bh.field_1724.method_23321(), true);
                        yJ(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 1.0E-10d, Bh.field_1724.method_23321(), false);
                    }
                }
                if (this.HK.al() == q.hm) {
                    for (int i2 = 0; i2 < yK(); i2++) {
                        yJ(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 1.0E-10d, Bh.field_1724.method_23321(), false);
                        yJ(Bh.field_1724.method_23317(), this.HO.u() ? Bh.field_1724.method_23318() : Bh.field_1724.method_23318() - 1.0E-10d, Bh.field_1724.method_23321(), true);
                    }
                }
                if (this.HK.al() == q.hp) {
                    for (int i3 = 0; i3 < yK(); i3++) {
                        yJ(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 1.3E-13d, Bh.field_1724.method_23321(), true);
                        yJ(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 2.7E-13d, Bh.field_1724.method_23321(), false);
                    }
                }
                if (this.HK.al() == q.ho) {
                    double[] dArr = {100.0d * (-Math.sin(Math.toRadians(Bh.field_1724.method_36454()))), 100.0d * Math.cos(Math.toRadians(Bh.field_1724.method_36454()))};
                    for (int i4 = 0; i4 < yK(); i4++) {
                        if (this.lp.nextBoolean()) {
                            yJ(Bh.field_1724.method_23317() - dArr[0], Bh.field_1724.method_23318(), Bh.field_1724.method_23321() - dArr[1], false);
                        } else {
                            yJ(Bh.field_1724.method_23317() + dArr[0], Bh.field_1724.method_23318(), Bh.field_1724.method_23321() + dArr[1], true);
                        }
                    }
                }
                HJ = false;
                this.bO.a();
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        HJ = false;
    }

    private native int yK();

    static {
        ___.___(281, s.class);
        ____.___281_60(s.class);
    }

    @a.a.a.a.a.b.b
    public void yI(W event) {
        class_1657 class_1657VarWa;
        if (a.a.a.a.b.d.b.bH() && Bh.field_1724.method_6030().method_7909() == class_1802.field_8102 && this.HL.u() && (class_1657VarWa = wa()) != null) {
            float[] fArrCF = a.a.a.c.a.x.CF(C0040k.lm(class_1657VarWa, this.bJ.Q()).method_1031(0.0d, class_1657VarWa.method_18381(class_1657VarWa.method_18376()), 0.0d));
            event.g(fArrCF[0], fArrCF[1]);
        }
    }

    public s() {
        super((String) yL((char) 399245313), (String) yL((char) 718209026), a.a.a.b.a.h.eK);
        this.HK = bB(new a.a.a.b.a.b.b.i((String) yL((char) 143785987), q.hm));
        this.lp = new Random();
        this.bO = new C0031b();
        this.HL = bA(new a.a.a.b.a.b.b.d((String) yL((char) (-872939516)), true));
        this.bJ = bz(new a.a.a.b.a.b.b.f((String) yL((char) (-1607401467)), 3.0d, 0.0d, 10.0d, 0.1d));
        this.HM = bA(new a.a.a.b.a.b.b.d((String) yL((char) (-627376122)), false));
        this.HN = bz(new a.a.a.b.a.b.b.f((String) yL((char) (-619905017)), 50.0d, 0.0d, 200.0d, 1.0d));
        this.HO = bA(new a.a.a.b.a.b.b.d((String) yL((char) (-666173432)), false));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) yL((char) 1553727497), 5.0d, 0.0d, 10.0d).X((String) yL((char) 1943470090)));
        this.HP = bz(new a.a.a.b.a.b.b.f((String) yL((char) 1070202891), 0.4000000059604645d, 0.0d, 3.0d, 0.01d).X((String) yL((char) (-1117650934))));
        this.HQ = bA(new a.a.a.b.a.b.b.d((String) yL((char) (-2016280564)), true));
        this.HR = new C0031b();
        this.HS = false;
        aU((String) yL((char) (-981467123)));
    }

    private static native Object yL(char c);
}
