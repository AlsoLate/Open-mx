package a.a.a.b.a.a.c;

import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1802;
import net.minecraft.class_2350;
import net.minecraft.class_2596;
import net.minecraft.class_2886;
import net.minecraft.class_6880;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/e.class */
public class e extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f bJ;
    private final a.a.a.b.a.b.b.d bG;
    private final a.a.a.b.a.b.b.d bE;
    private boolean bQ;
    private final a.a.a.b.a.b.b.f bF;
    private final a.a.a.b.a.b.b.d bH;
    private boolean bP;
    private final a.a.a.b.a.b.b.d bI;
    private final a.a.a.b.a.b.b.d bK;
    private final a.a.a.b.a.b.b.b bM;
    private final a.a.a.b.a.b.b.f bB;
    public static e bz;
    private final a.a.a.b.a.b.b.b bL;
    private final C0031b bO;
    private final a.a.a.b.a.b.b.d bD;
    private final a.a.a.b.a.b.b.f bA;
    private class_2350 bR;
    private final a.a.a.b.a.b.b.b bN;
    private final a.a.a.b.a.b.b.d bC;
    public static boolean $skidonion$741750809;

    @Override // a.a.a.b.a.b
    public String ak() {
        return String.valueOf(a.a.a.a.b.d.c.yV(class_1802.field_8436));
    }

    public native boolean bP(class_6880 targetEffect);

    private native boolean bL(class_6880 targetEffect);

    @Override // a.a.a.b.a.b
    public void z() {
        this.bP = false;
    }

    static {
        ___.___(37, e.class);
        ____.___37_40(e.class);
    }

    public e() {
        super((String) bU((char) (-1040580608)), a.a.a.b.a.h.eJ);
        this.bA = bz(new a.a.a.b.a.b.b.f((String) bU((char) (-1204289535)), 5.0d, 0.0d, 10.0d, 0.1d).X((String) bU((char) (-2147352574))));
        this.bB = bz(new a.a.a.b.a.b.b.f((String) bU((char) 1453850627), 8.0d, 1.0d, 100.0d, 0.1d).X((String) bU((char) 1641218052)).l((String) bU((char) 511246341)));
        this.bC = bA(new a.a.a.b.a.b.b.d((String) bU((char) 2129199110), true));
        this.bD = bA(new a.a.a.b.a.b.b.d((String) bU((char) (-33030137)), true));
        this.bE = bA(new a.a.a.b.a.b.b.d((String) bU((char) (-1667104760)), false)).l((String) bU((char) (-1413283831)));
        this.bF = bz(new a.a.a.b.a.b.b.f((String) bU((char) (-349437942)), 2.0d, 0.0d, 60.0d, 0.1d).X((String) bU((char) 1211826178)).l((String) bU((char) (-1058078709))));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) bU((char) 360710156), true));
        this.bH = bA(new a.a.a.b.a.b.b.d((String) bU((char) 617611277), false)).l((String) bU((char) 52428814));
        this.bI = bA(new a.a.a.b.a.b.b.d((String) bU((char) (-1511194609)), true, () -> {
            return !this.bH.u();
        }));
        this.bJ = bz(new a.a.a.b.a.b.b.f((String) bU((char) 1476591632), 1.0d, 0.0d, 10.0d, 1.0d).X((String) bU((char) (-2050686959))).l((String) bU((char) (-1370685422))));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) bU((char) (-2147418093)), true));
        this.bL = bC(new a.a.a.b.a.b.b.b((String) bU((char) (-87883756)), -1));
        this.bM = bC(new a.a.a.b.a.b.b.b((String) bU((char) 1207566357), -1));
        this.bN = bC(new a.a.a.b.a.b.b.b((String) bU((char) 261881878), -1));
        this.bO = new C0031b();
        this.bP = false;
        this.bQ = false;
        this.bR = class_2350.field_11033;
        aU((String) bU((char) 1656553495));
        bz = this;
        Addon.e.d(new C(this));
    }

    public native void bM(class_6880 targetEffect);

    public native boolean bO();

    public static native int bQ(class_6880 targetEffect);

    private native boolean bK();

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (bG() || a.a.a.a.b.l.b.Ec(this.bB.O()) == null) {
            return;
        }
        boolean z = false;
        if (bK()) {
            if (this.bC.u() && bL(class_1294.field_5904)) {
                this.bP = bP(class_1294.field_5904);
                if (bN()) {
                    z = true;
                }
                if (bN() && this.bO.e(this.bA.O() * 1000.0d)) {
                    bM(class_1294.field_5904);
                    return;
                }
            }
            if (this.bE.u() && bL(class_1294.field_5904)) {
                this.bP = bP(class_1294.field_5910);
                if (bN()) {
                    z = true;
                }
                if (bN() && this.bO.e(this.bA.O() * 1000.0d)) {
                    bM(class_1294.field_5910);
                    return;
                }
            }
            if (this.bD.u() && (bL(class_1294.field_5907) || Bh.field_1724.method_6112(class_1294.field_5907).method_5578() < 2)) {
                this.bP = bP(class_1294.field_5907);
                if (bN()) {
                    z = true;
                }
                if (bN() && this.bO.e(this.bA.O() * 1000.0d)) {
                    bM(class_1294.field_5907);
                    return;
                }
            }
        }
        this.bQ = z;
    }

    private static /* synthetic */ class_2596 bT(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    private static /* synthetic */ class_2596 bS(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    public native boolean bN();

    public static native int bR(class_6880 targetEffect);

    private static native Object bU(char c);
}
