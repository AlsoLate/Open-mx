package a.a.a.b.a.a.e;

import a.a.a.b.a.a.i.C0173n;
import a.a.a.b.a.a.i.EnumC0161b;
import dev.mx.addon.Addon;
import java.awt.Color;
import net.minecraft.class_1657;
import net.minecraft.class_332;
import net.minecraft.class_746;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/s.class */
public class s extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.f lh;
    public static s Th;
    private final a.a.a.b.a.b.b.a Ti;
    private final a.a.a.b.a.b.b.a lg;
    public static boolean $skidonion$1298271251;

    private int aH() {
        return Addon.A.OY.h();
    }

    private int aI() {
        return Addon.A.OY.i();
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 context, float tickDelta) {
        a.a.a.a.b.b.c.eS(context.method_51448(), aH(), aI(), (float) this.lh.O(), (float) this.lh.O(), (float) C0173n.rD.rH.O());
        if (C0173n.rD.rE.aq(EnumC0161b.at)) {
            a.a.a.a.b.b.c.eM(context.method_51448(), aH(), (float) (((double) aI()) + (this.lh.O() / 2.0d) + 0.25d), (float) (((double) aH()) + this.lh.O()), (float) ((((double) aI()) + (this.lh.O() / 2.0d)) - 0.25d), new Color(1426063359, true));
            a.a.a.a.b.b.c.eM(context.method_51448(), (float) (((double) aH()) + ((this.lh.O() / 2.0d) - 0.25d)), aI() - 0.5f, (float) (((double) aH()) + (this.lh.O() / 2.0d) + 0.25d), (float) ((((double) aI()) + this.lh.O()) - 1.0d), new Color(1426063359, true));
        } else {
            a.a.a.a.b.b.c.eN(context.method_51448(), (float) (((double) aH()) + ((this.lh.O() / 2.0d) - 0.5d)), (float) (((double) aI()) + 3.5d), (float) (((double) aH()) + (this.lh.O() / 2.0d) + 0.2d), (float) ((((double) aI()) + this.lh.O()) - 3.5d), this.lg.a(), this.lg.a(), this.lg.a(), this.lg.a());
            a.a.a.a.b.b.c.eN(context.method_51448(), aH() + 3.5f, (float) (((double) aI()) + ((this.lh.O() / 2.0d) - 0.20000000298023224d)), (float) ((((double) aH()) + this.lh.O()) - 3.5d), (float) (((double) aI()) + (this.lh.O() / 2.0d) + 0.5d), this.lg.a(), this.lg.a(), this.lg.a(), this.lg.a());
        }
        for (class_746 class_746Var : Bh.field_1687.method_18456()) {
            if (class_746Var != Bh.field_1724) {
                float fMethod_23317 = ((float) ((((class_1657) class_746Var).field_6014 + ((((class_1657) class_746Var).field_6014 - class_746Var.method_23317()) * ((double) a.a.a.a.b.b.o.Dz()))) - Bh.field_1724.method_23317())) * 2.0f;
                float fMethod_23321 = ((float) ((((class_1657) class_746Var).field_5969 + ((((class_1657) class_746Var).field_5969 - class_746Var.method_23321()) * ((double) a.a.a.a.b.b.o.Dz()))) - Bh.field_1724.method_23321())) * 2.0f;
                float fCos = (float) Math.cos(((double) Bh.field_1724.method_5705(a.a.a.a.b.b.o.Dz())) * 0.017453292d);
                float fSin = (float) Math.sin(((double) Bh.field_1724.method_5705(a.a.a.a.b.b.o.Dz())) * 0.017453292d);
                float fO = -((fMethod_23321 * fCos) - (fMethod_23317 * fSin));
                float fO2 = -((fMethod_23317 * fCos) + (fMethod_23321 * fSin));
                if (fO > (this.lh.O() / 2.0d) - 6.0d) {
                    fO = (float) ((this.lh.O() / 2.0d) - 6.0d);
                } else if (fO < (-((this.lh.O() / 2.0d) - 8.0d))) {
                    fO = (float) (-((this.lh.O() / 2.0d) - 8.0d));
                }
                if (fO2 > (this.lh.O() / 2.0d) - 5.0d) {
                    fO2 = (float) ((this.lh.O() / 2.0d) - 5.0d);
                } else if (fO2 < (-((this.lh.O() / 2.0d) - 5.0d))) {
                    fO2 = (float) (-((this.lh.O() / 2.0d) - 5.0d));
                }
                a.a.a.a.b.b.c.fw(context.method_51448(), (float) (((((double) aH()) + (this.lh.O() / 2.0d)) + ((double) fO2)) - 2.0d), (float) (((((double) aI()) + (this.lh.O() / 2.0d)) + ((double) fO)) - 2.0d), 4.0f, 4.0f, 2.0f, this.Ti.a());
            }
        }
    }

    public s() {
        super((String) a((char) 1213726720), a.a.a.b.a.h.eN);
        this.lh = bz(new a.a.a.b.a.b.b.f((String) a((char) 558956545), 80, 20, 300));
        this.lg = by(new a.a.a.b.a.b.b.a((String) a((char) 400097282), new Color(-15724528)));
        this.Ti = by(new a.a.a.b.a.b.b.a((String) a((char) (-1511718909)), new Color(-979657829)));
        aU((String) a((char) (-2101936124)));
        Th = this;
    }

    static {
        ___.___(415, s.class);
        ____.___415_40(s.class);
    }

    private static native Object a(char c);
}
