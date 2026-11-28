package a.a.a.a.a.a;

import a.a.a.b.a.a.d.C0064a;
import a.a.a.b.a.a.h.aN;
import a.a.a.b.a.a.h.aU;
import dev.mx.addon.asm.mixins.np;
import dev.mx.addon.asm.mixins.zw;
import net.minecraft.class_1297;

/* JADX INFO: renamed from: a.a.a.a.a.a.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/n.class */
public class C0017n extends a.a.a.a.a.a {
    private static final C0017n s = new C0017n();
    private class_1297 h;

    /* JADX INFO: renamed from: a.a.a.a.a.a.n$n, reason: collision with other inner class name */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/n$n.class */
    public interface InterfaceC0001n extends a.a.a.a.b.c.h.g, a.a.a.b.a.a.f.y.g, a.a.a.c.a.w.ac {
        public static final float Y = 0.7982546f;
        public static final char X = 3799;
        public static final short W = -10988;
        public static final double V = 0.994539087003071d;

        int R();

        void S(String str, double d, String str2);

        boolean T();

        static long U(int i, int i2, float f) {
            C0064a.X.hl = aU.aN.gx;
            P.F.bh(np.D.hR);
            np.D.hP(a.a.a.a.b.b.h.K.kW, aN.d.nm, zw.F.dt, (short) -30914);
            return a.a.a.a.b.a.x.q.jU;
        }
    }

    public static C0017n v(class_1297 entity) {
        s.h = entity;
        s.r(false);
        return s;
    }

    private C0017n() {
    }

    public class_1297 h() {
        return this.h;
    }
}
