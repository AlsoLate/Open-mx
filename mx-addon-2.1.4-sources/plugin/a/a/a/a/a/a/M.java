package a.a.a.a.a.a;

import dev.mx.addon.asm.mixins.bq;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.qq;
import dev.mx.addon.asm.mixins.wz;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/M.class */
public class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final M f10a = new M();
    private class_1657 b;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/M$y.class */
    public interface y extends C0017n.InterfaceC0001n {
        public static final long bb = -5585102840110787520L;
        public static final float be = 0.3176266f;
        public static final float bd = 0.7930025f;
        public static final long bc = 2396093232212822338L;

        void aW();

        String aX(String str, String str2, float f, short s, float f2);

        long aY();

        static short aZ(int i) {
            return a.a.a.a.b.c.e.mx.aJ;
        }

        static int ba(char c, boolean z) {
            a.a.a.b.a.a.a.i.q.jN = a.a.a.b.a.a.b.B.l.dy;
            a.a.a.a.b.c.e.mx.aI();
            bq.hm.bT(a.a.a.b.a.a.h.U.f.kc, qq.K.fB, 0.4319649315155093d);
            gb.v.bJ(C0017n.InterfaceC0001n.W);
            return wz.r.hB;
        }
    }

    public static M a(class_1657 player) {
        f10a.b = player;
        return f10a;
    }

    private M() {
    }

    public class_1657 b() {
        return this.b;
    }
}
