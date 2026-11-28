package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import net.minecraft.class_1309;
import net.minecraft.class_2692;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/w.class */
public class C0108w extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f rA;
    private final a.a.a.b.a.b.b.f rB;
    private final a.a.a.b.a.b.b.f ad;
    public static C0108w rz;
    private final a.a.a.b.a.b.b.d rC;
    public static boolean $skidonion$768049455;

    @a.a.a.a.a.b.b
    public void oK(a.a.a.a.a.a.G event) {
        if (event.h() instanceof class_1309) {
            class_1309 class_1309VarH = event.h();
            if (class_1309VarH.method_5626(Bh.field_1724)) {
                class_1309 class_1309Var = class_1309VarH;
                class_1309Var.field_6283 = Bh.field_1724.method_36454();
                class_1309Var.field_6241 = Bh.field_1724.method_36454();
                double[] dArrAa = a.a.a.a.b.d.a.aa(this.ad.O());
                double d = dArrAa[0];
                double d2 = dArrAa[1];
                double dO = 0.0d;
                if (Bh.field_1690.field_1903.method_1434()) {
                    dO = 0.0d + (this.rA.O() / 20.0d);
                }
                if (Bh.field_1690.field_1832.method_1434()) {
                    dO -= this.rA.O() / 20.0d;
                }
                if (!Bh.field_1690.field_1903.method_1434() && !Bh.field_1690.field_1832.method_1434()) {
                    dO -= this.rB.O() / 20.0d;
                }
                class_1309Var.method_18798().setX(d);
                class_1309Var.method_18798().setY(dO);
                class_1309Var.method_18798().setZ(d2);
            }
        }
    }

    public C0108w() {
        super((String) oL((char) (-94437376)), a.a.a.b.a.h.eI);
        aU((String) oL((char) (-604569599)));
        this.ad = bz(new a.a.a.b.a.b.b.f((String) oL((char) (-687407102)), 10.0d, 0.0d, 50.0d, 0.1d));
        this.rA = bz(new a.a.a.b.a.b.b.f((String) oL((char) 1312292867), 6.0d, 0.0d, 20.0d, 0.1d));
        this.rB = bz(new a.a.a.b.a.b.b.f((String) oL((char) 2081161220), 0.1d, 0.0d, 20.0d, 0.1d));
        this.rC = bA(new a.a.a.b.a.b.b.d((String) oL((char) (-836304891)), true));
        rz = this;
    }

    static {
        ___.___(147, C0108w.class);
        ____.___147_20(C0108w.class);
    }

    @a.a.a.a.a.b.b
    public void kM(C0006c event) {
        if ((event.o() instanceof class_2692) && this.rC.u()) {
            event.p();
        }
    }

    private static native Object oL(char c);
}
