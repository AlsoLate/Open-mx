package a.a.a.a.a.a;

import dev.mx.addon.asm.mixins.vh;
import net.minecraft.class_1297;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/A.class */
public class A extends a.a.a.a.a.a {
    private boolean K;
    private double H;
    private double I;
    private class_1297 h;
    private double J;
    private static final A G = new A();

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/A$G.class */
    public abstract class G extends vh.g implements a.a.a.b.a.a.g.R.g, a.a.a.a.b.c.h.g, P.F {
        public static long iP = -5327951203286193124L;
        public static int iO = 497756464;
        public static boolean iN = true;
        public static int iQ = 1280097450;
        public float iM = 0.15193081f;

        G() {
        }

        public abstract char iJ(boolean z, double d, boolean z2, boolean z3);

        public abstract void iI(short s, short s2, int i);

        public abstract long iK(byte b);

        public abstract int iH(byte b, double d, int i, short s, short s2);

        public static long iL() {
            return a.a.a.b.a.a.a.s.i.aT;
        }
    }

    public double L() {
        return this.I;
    }

    public class_1297 h() {
        return this.h;
    }

    public boolean R() {
        return this.K;
    }

    public double M() {
        return this.J;
    }

    public void O(double y) {
        this.I = y;
    }

    public void Q(class_1297 entity) {
        this.h = entity;
    }

    public void N(double x) {
        this.H = x;
    }

    public void P(double z) {
        this.J = z;
    }

    public static A J(class_1297 entity, double x, double y, double z, boolean explosion) {
        G.h = entity;
        G.H = x;
        G.I = y;
        G.J = z;
        G.K = explosion;
        G.r(false);
        return G;
    }

    public double K() {
        return this.H;
    }

    private A() {
    }
}
