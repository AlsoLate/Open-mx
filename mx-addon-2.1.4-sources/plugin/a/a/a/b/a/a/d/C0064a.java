package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.a.U;
import a.a.a.a.a.a.aa;
import a.a.a.b.a.a.b.G;
import a.a.a.b.a.a.f.C0074h;
import a.a.a.b.a.a.h.EnumC0114ab;
import a.a.a.b.a.a.h.EnumC0156w;
import a.a.a.b.a.a.h.Z;
import a.a.a.b.a.a.h.aO;
import a.a.a.b.a.a.h.aP;
import a.a.a.c.a.J;
import dev.mx.addon.asm.mixins.hh;
import dev.mx.addon.asm.mixins.np;
import dev.mx.addon.asm.mixins.xb;
import net.minecraft.class_2720;
import net.minecraft.class_2856;
import skidonion.ZZovm.D;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.d.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/a.class */
public class C0064a extends a.a.a.b.a.b {
    private boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C0064a f81a;
    private int d;
    private boolean c;
    public static boolean $skidonion$892991245;

    /* JADX INFO: renamed from: a.a.a.b.a.a.d.a$X */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/a$X.class */
    public abstract class X extends J.f implements a.a.a.b.a.a.e.n.v, C0074h.aV {
        public static int hn = 515244073;
        public static long hm = -7244970271253656384L;
        public static short hl = -18438;
        public double hj = 0.39872912479731726d;
        public byte hk = 57;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected X() {
        }

        public abstract long he(float f);

        public abstract char hg(String str, long j, char c, short s);

        public abstract short hf(boolean z, long j);

        public static short hi() {
            a.a.a.b.c.a.D.cX("And the LORD said, Shall I hide from Abraham that thing which I do; Seeing that Abraham shall surely become a great and mighty nation, and all the nations of the earth shall be blessed in him? For I know him, that he will command his children and his household after him, and they shall keep the way of the LORD, to do justice and judgment; that the LORD may bring upon Abraham that which he hath spoken of him.", false, -1309476706, a.a.a.b.c.b.a.e.b.fu);
            Z.v.eY((char) 27483, 1425458161209492888L, G.a.at, a.a.a.b.a.a.f.y.g.i);
            a.a.a.b.c.a.D.cY(D.c.kn, (byte) 81, EnumC0156w.E.q);
            EnumC0114ab.d.lK(Z.v.fb);
            return aP.d.md;
        }

        public static float hh(String str, long j) {
            xb.P.jn = 1965349893;
            new a.a.a.a.a.b.c.P().mL(aO.s.es, aa.T.dW, hh.a.je, 597125469);
            hh(np.D.hT, a.a.a.b.a.a.f.y.g.f);
            C0010g.y.gz((byte) 88, 984632127);
            return 0.7716742f;
        }
    }

    @a.a.a.a.a.b.b
    public void t(C0006c e) {
        if (e.o() instanceof class_2720) {
            this.b = true;
            this.c = false;
            this.d = 0;
            e.p();
        }
    }

    public C0064a() {
        super((String) v((char) 1751777280), a.a.a.b.a.h.eK);
        aU((String) v((char) (-1478426623)));
        f81a = this;
    }

    static {
        ___.___(4, C0064a.class);
        ____.___4_20(C0064a.class);
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.b) {
            this.d++;
            if (this.d > 15 && !this.c) {
                Bh.method_1562().method_52787(new class_2856(Bh.field_1724.method_5667(), class_2856.class_2857.field_13016));
                this.c = true;
            }
            if (this.d > 40) {
                Bh.method_1562().method_52787(new class_2856(Bh.field_1724.method_5667(), class_2856.class_2857.field_13017));
                this.b = false;
            }
        }
    }

    private static native Object v(char c);
}
