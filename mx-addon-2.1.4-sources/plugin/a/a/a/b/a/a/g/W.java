package a.a.a.b.a.a.g;

import net.minecraft.class_2246;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/W.class */
public class W extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f MJ;
    private final a.a.a.b.a.b.b.f fE;
    public static boolean $skidonion$1870668107;

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        boolean z = true;
        for (int iMethod_23318 = (int) Bh.field_1724.method_23318(); iMethod_23318 > this.MJ.Q() - 1; iMethod_23318--) {
            if (!Bh.field_1687.method_8320(new a.a.a.a.b.i.b(Bh.field_1724.method_23317(), iMethod_23318, Bh.field_1724.method_23321())).method_26215() && Bh.field_1687.method_8320(new a.a.a.a.b.i.b(Bh.field_1724.method_23317(), iMethod_23318, Bh.field_1724.method_23321())).method_26204() != class_2246.field_10243) {
                z = false;
                break;
            }
        }
        if (Bh.field_1724.method_23318() >= this.fE.O() + this.MJ.O() || !z) {
            return;
        }
        a.a.a.a.b.d.a.af(0.0d);
    }

    static {
        ___.___(334, W.class);
        ____.___334_10(W.class);
    }

    public W() {
        super((String) a((char) (-816840704)), (String) a((char) (-1537409023)), a.a.a.b.a.h.eI);
        this.MJ = bz(new a.a.a.b.a.b.b.f((String) a((char) 102760450), -64.0d, -64.0d, 319.0d, 1.0d));
        this.fE = bz(new a.a.a.b.a.b.b.f((String) a((char) 353304579), 100.0d, -40.0d, 256.0d, 1.0d));
        aU((String) a((char) (-2057109500)));
    }

    private static native Object a(char c);
}
