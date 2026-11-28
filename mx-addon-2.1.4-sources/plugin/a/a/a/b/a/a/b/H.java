package a.a.a.b.a.a.b;

import a.a.a.a.a.a.U;
import java.util.Iterator;
import net.minecraft.class_1713;
import net.minecraft.class_1714;
import net.minecraft.class_1748;
import net.minecraft.class_516;
import net.minecraft.class_8786;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/H.class */
public class H extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d af;
    public static H Pr;
    private final a.a.a.b.a.b.b.d Ps;
    private final a.a.a.b.a.b.b.f ew;
    public static boolean $skidonion$1368353522;

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (EK() == 0) {
            if (Bh.field_1724.field_7512 instanceof class_1714) {
                Bh.field_1724.method_7346();
            }
            if (this.Ps.u()) {
                bl();
                return;
            }
            return;
        }
        if (!(Bh.field_1724.field_7512 instanceof class_1714)) {
            EL();
            return;
        }
        boolean z = false;
        Iterator it = Bh.field_1724.method_3130().method_1393().iterator();
        while (it.hasNext()) {
            for (class_8786 class_8786Var : ((class_516) it.next()).method_2648(true)) {
                if (class_8786Var.comp_1933().method_8110(Bh.field_1687.method_30349()).method_7909() instanceof class_1748) {
                    for (int i = 0; i < EK(); i++) {
                        z = true;
                        Bh.field_1761.method_2912(Bh.field_1724.field_7512.field_7763, class_8786Var, false);
                        Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 0, 1, class_1713.field_7794, Bh.field_1724);
                    }
                    break;
                }
            }
        }
        if (z) {
            return;
        }
        if (Bh.field_1724.field_7512 instanceof class_1714) {
            Bh.field_1724.method_7346();
        }
        if (this.Ps.u()) {
            bl();
        }
    }

    private native void EL();

    public static native int EK();

    public H() {
        super((String) EM((char) 859045888), a.a.a.b.a.h.eG);
        this.af = bA(new a.a.a.b.a.b.b.d((String) EM((char) (-431882239)), false));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) EM((char) (-1309540350)), 5, 0, 8));
        this.Ps = bA(new a.a.a.b.a.b.b.d((String) EM((char) (-1656750077)), true));
        aU((String) EM((char) (-299106300)));
        Pr = this;
    }

    static {
        ___.___(378, H.class);
        ____.___378_40(H.class);
    }

    private static native Object EM(char c);
}
