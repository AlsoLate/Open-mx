package a.a.a.b.a.a.e;

import a.a.a.a.a.a.P;
import a.a.a.b.a.a.c.B;
import a.a.a.b.a.a.h.aP;
import a.a.a.b.a.a.h.aU;
import a.a.a.c.a.J;
import dev.mx.addon.asm.accessors.sx;
import java.awt.Color;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import skidonion.ZZovm.AbstractC0198c;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/n.class */
public class n {
    public float f;
    public float i;
    public Color c;
    public float n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public class_1293 f84a;
    public boolean l;
    private static int q;
    public long m;
    public float g;
    public float h;
    public int p;
    public float o;
    public float j;
    public class_1291 b;
    public int k;
    public static boolean $skidonion$581802439;
    public String d = (String) b((char) (-1379794944));
    public String e = (String) b((char) 826998784);

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/n$v.class */
    public interface v extends P.F {
        public static final float bG = 0.6830364f;
        public static final byte bF = 53;
        public static final boolean bE = false;
        public static final long bD = -3511555215208735813L;

        int bA();

        String bz(double d, int i, String str);

        static long bB() {
            aP.d.ma((byte) -126, a.a.a.b.a.a.b.u.sl.mZ);
            AbstractC0198c.InterfaceC0003c.bZ(aU.aN.gv);
            a.a.a.b.c.a.D.cY(B.g.ct, aP.d.mc, -1859253715);
            a.a.a.c.a.B.InterfaceC0002B.ch(1762904014, J.f.fY, a.a.a.b.a.a.g.B.a.I, a.a.a.b.a.a.f.a.g.a.iz);
            return a.a.a.b.c.b.a.i.hj.jF;
        }

        static float bC() {
            B.g.cr(a.f.by, sx.v.gg);
            return 0.5578562f;
        }
    }

    public long a() {
        return System.currentTimeMillis() - this.m;
    }

    static {
        ___.___(338, n.class);
        ____.___338_10(n.class);
    }

    public n(class_1293 instance) {
        this.c = Color.WHITE;
        this.f84a = instance;
        this.b = (class_1291) instance.method_5579().comp_349();
        this.c = c.as(instance);
        this.k = instance.method_5584();
        int i = q;
        q = i + 1;
        this.p = i;
        this.m = System.currentTimeMillis();
        this.n = 0.0f;
        this.o = 1.0f;
        this.h = 0.0f;
        this.i = 1.0f;
    }

    private static native Object b(char c);
}
