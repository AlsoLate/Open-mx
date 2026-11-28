package a.a.a.b.a.a.b;

import a.a.a.a.a.a.C0017n;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.ib;
import dev.mx.addon.asm.mixins.ci;
import net.minecraft.class_1299;
import net.minecraft.class_2824;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/G.class */
public class G extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f ew;
    public static boolean $skidonion$1646570194;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/G$a.class */
    public interface a {
        public static final int as = -1906241929;
        public static final String at = "But if ye will not hearken unto us, to be circumcised; then will we take our daughter, and we will be gone.";
        public static final long ar = -9214460715102786533L;

        static double ap(double d, short s, char c, byte b) {
            a.a.a.c.a.J.f.fT(false);
            ci.g.mJ = a.a.a.b.a.a.a.i.q.jM;
            return 0.5322502736527339d;
        }

        static double aq(short s) {
            ib.aL.gN = a.a.a.b.a.a.g.B.a.I;
            return 0.6378000969972648d;
        }

        static double ao(float f, char c, int i, long j, float f2) {
            return a.a.a.c.a.B.InterfaceC0002B.cn;
        }
    }

    @a.a.a.a.a.b.b
    public void EJ(C0017n event) {
        if (event.h().method_5864() != class_1299.field_47243 || event.h().method_5858(Bh.field_1724) >= this.ew.O() * this.ew.O()) {
            return;
        }
        Addon.m.Cn(Addon.m.MV + 180.0f, -Addon.m.MW);
        Bh.method_1562().method_52787(class_2824.method_34206(event.h(), Bh.field_1724.method_5715()));
        Bh.method_1562().method_52787(class_2824.method_34206(event.h(), Bh.field_1724.method_5715()));
        Bh.method_1562().method_52787(class_2824.method_34206(event.h(), Bh.field_1724.method_5715()));
    }

    static {
        ___.___(374, G.class);
        ____.___374_10(G.class);
    }

    public G() {
        super((String) EK((char) 1977876480), a.a.a.b.a.h.eG);
        this.ew = bz(new a.a.a.b.a.b.b.f((String) EK((char) (-610467839)), 0.0d, 0.0d, 1.0d, 0.01d));
    }

    private static native Object EK(char c);
}
