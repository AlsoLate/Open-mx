package a.a.a.b.a.a.d;

import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/m.class */
public class m extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f yt;
    private final C0031b O;
    private int yp;
    private final a.a.a.b.a.b.b.d yu;
    private final a.a.a.b.a.b.b.d yw;
    private static final double yz = 0.0d;
    private boolean yy;
    private final a.a.a.b.a.b.b.d yv;
    private final a.a.a.b.a.b.b.d yx;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f bA;
    public static m ys;
    public static boolean $skidonion$827655947;

    @Override // a.a.a.b.a.b
    public String ak() {
        return this.j.aq(EnumC0065b.Q) ? String.valueOf(this.O.b()) : String.valueOf(this.yp);
    }

    private native class_243 sj(class_243 keyCodec, class_2350 facing);

    @Override // a.a.a.b.a.b
    public void z() {
        this.yp = 0;
    }

    static {
        ___.___(187, m.class);
        ____.___187_40(m.class);
    }

    public m() {
        super((String) sm((char) 1072889856), a.a.a.b.a.h.eK);
        this.j = bB(new a.a.a.b.a.b.b.i((String) sm((char) (-779681791)), EnumC0065b.P));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) sm((char) (-1224146942)), 5, 1, 10, () -> {
            return this.j.aq(EnumC0065b.P);
        }));
        this.yt = bz(new a.a.a.b.a.b.b.f((String) sm((char) (-1509490685)), 100, 0, 500, () -> {
            return this.j.aq(EnumC0065b.Q);
        }));
        this.yu = bA(new a.a.a.b.a.b.b.d((String) sm((char) 76349444), false, () -> {
            return this.j.aq(EnumC0065b.Q);
        }));
        this.yv = bA(new a.a.a.b.a.b.b.d((String) sm((char) 1048581), true, () -> {
            return this.j.aq(EnumC0065b.Q);
        }));
        this.yw = bA(new a.a.a.b.a.b.b.d((String) sm((char) 637140998), true, () -> {
            return this.j.aq(EnumC0065b.Q) && this.yv.y();
        }));
        this.yx = bA(new a.a.a.b.a.b.b.d((String) sm((char) 1288241159), true, () -> {
            return this.j.aq(EnumC0065b.Q);
        }));
        this.O = new C0031b();
        this.yy = true;
        aU((String) sm((char) (-2099707896)));
        ys = this;
    }

    @a.a.a.a.a.b.b
    public void la(Q event) {
        if (!bG() && this.j.aq(EnumC0065b.Q) && this.yy) {
            class_2828 class_2828VarO = event.o();
            if (class_2828VarO instanceof class_2828) {
                class_2828 class_2828Var = class_2828VarO;
                if (sk()) {
                    if (this.yv.u()) {
                        bl();
                        return;
                    }
                    return;
                }
                if (class_2828Var.method_36172() && this.O.e(this.yt.O())) {
                    float fMethod_12271 = class_2828Var.method_12271(0.0f);
                    float fMethod_12270 = class_2828Var.method_12270(0.0f);
                    this.yy = false;
                    if (this.yx.u()) {
                        Bh.method_1562().method_52787(new class_2828.class_2830(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 1337.0d, Bh.field_1724.method_23321(), fMethod_12271, fMethod_12270, false));
                        Bh.method_1562().method_52787(new class_2828.class_2830(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() - 1337.0d, Bh.field_1724.method_23321(), fMethod_12271, fMethod_12270, false));
                    } else {
                        Bh.method_1562().method_52787(new class_2828.class_2830(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 2.0d, Bh.field_1724.method_23321(), fMethod_12271, fMethod_12270, false));
                        Bh.method_1562().method_52787(new class_2828.class_2830(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() - 2.0d, Bh.field_1724.method_23321(), fMethod_12271, fMethod_12270, false));
                    }
                    this.yy = true;
                    this.O.a();
                }
                event.p();
            }
        }
    }

    private native double sl(double num, double low, double high);

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.j.aq(EnumC0065b.Q)) {
            if (sk() && this.yv.u()) {
                bl();
                return;
            }
            return;
        }
        if (!this.j.aq(EnumC0065b.P)) {
            if (this.j.aq(EnumC0065b.O)) {
                class_2350 class_2350VarMethod_5735 = Bh.field_1724.method_5735();
                class_243 class_243VarSj = sj(new a.a.a.a.b.i.b(Bh.field_1724.method_5829().method_1005()).method_46558().method_1031(0.0d, -0.5d, 0.0d).method_1019(new class_243(class_2350VarMethod_5735.method_23955()).method_1021(0.20000996883537d)), class_2350VarMethod_5735);
                Bh.field_1724.method_5814(class_243VarSj.field_1352 == 0.0d ? Bh.field_1724.method_23317() : class_243VarSj.field_1352, Bh.field_1724.method_23318(), class_243VarSj.field_1350 == 0.0d ? Bh.field_1724.method_23321() : class_243VarSj.field_1350);
                bl();
                return;
            }
            return;
        }
        if (a.a.a.a.b.d.a.V()) {
            this.yp = 0;
        } else if (((double) Bh.field_1724.field_6012) % this.bA.O() == 0.0d) {
            Bh.field_1724.method_5814(Bh.field_1724.method_23317() + class_3532.method_15350(sl(Bh.field_1724.method_23317(), Math.floor(Bh.field_1724.method_23317()) + 0.241d, Math.floor(Bh.field_1724.method_23317()) + 0.759d) - Bh.field_1724.method_23317(), -0.03d, 0.03d), Bh.field_1724.method_23318(), Bh.field_1724.method_23321() + class_3532.method_15350(sl(Bh.field_1724.method_23321(), Math.floor(Bh.field_1724.method_23321()) + 0.241d, Math.floor(Bh.field_1724.method_23321()) + 0.759d) - Bh.field_1724.method_23321(), -0.03d, 0.03d));
            Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), true));
            Bh.method_1562().method_52787(new class_2828.class_2829(sl(Bh.field_1724.method_23317(), Math.floor(Bh.field_1724.method_23317()) + 0.23d, Math.floor(Bh.field_1724.method_23317()) + 0.77d), Bh.field_1724.method_23318(), sl(Bh.field_1724.method_23321(), Math.floor(Bh.field_1724.method_23321()) + 0.23d, Math.floor(Bh.field_1724.method_23321()) + 0.77d), true));
            this.yp++;
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (!bG() && this.j.aq(EnumC0065b.Q) && this.yv.u()) {
            this.yy = false;
            if (this.yw.u()) {
                class_2350 class_2350VarMethod_5735 = Bh.field_1724.method_5735();
                Bh.field_1724.method_5814(Bh.field_1724.method_23317() + (((double) class_2350VarMethod_5735.method_10148()) * 0.5d), Bh.field_1724.method_23318(), Bh.field_1724.method_23321() + (((double) class_2350VarMethod_5735.method_10165()) * 0.5d));
                Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), true));
            } else {
                Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), true));
                Bh.field_1724.method_5814(sl(Bh.field_1724.method_23317(), Math.floor(Bh.field_1724.method_23317()) + 0.23d, Math.floor(Bh.field_1724.method_23317()) + 0.77d), Bh.field_1724.method_23318(), sl(Bh.field_1724.method_23321(), Math.floor(Bh.field_1724.method_23321()) + 0.23d, Math.floor(Bh.field_1724.method_23321()) + 0.77d));
                Bh.method_1562().method_52787(new class_2828.class_2829(sl(Bh.field_1724.method_23317(), Math.floor(Bh.field_1724.method_23317()) + 0.23d, Math.floor(Bh.field_1724.method_23317()) + 0.77d), Bh.field_1724.method_23318(), sl(Bh.field_1724.method_23321(), Math.floor(Bh.field_1724.method_23321()) + 0.23d, Math.floor(Bh.field_1724.method_23321()) + 0.77d), true));
            }
            this.yy = true;
        }
    }

    public native boolean sk();

    private static native Object sm(char c);
}
