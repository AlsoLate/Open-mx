package skidonion.ZZovm;

import a.a.a.a.a.a.C0025v;
import a.a.a.b.a.a.f.C0074h;
import a.a.a.b.a.a.f.C0078l;
import a.a.a.b.a.a.g.R;
import a.a.a.b.a.a.h.aU;
import dev.mx.addon.asm.accessors.gp;
import dev.mx.addon.asm.accessors.ib;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.oi;
import skidonion.ZZovm.___.____;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/I.class */
public class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f197a;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/I$d.class */
    public interface d extends R.g, a.a.a.b.a.a.e.n.v, a.a.a.c.a.B.InterfaceC0002B {
        public static final double cR = 0.4092483144209492d;
        public static final long cS = 5940599808792014180L;
        public static final int cU = -1582182735;
        public static final long cT = 5778057342766607750L;
        public static final byte cV = -24;

        String cM(char c, long j);

        double cN(float f);

        static long cO() {
            oi.aj.Z(0.3127758947004604d, C0025v.b.dO, -300850135, a.a.a.b.a.a.a.i.q.jM, (byte) 37);
            a.a.a.b.a.a.c.m.r.nF("And his concubine, whose name was Reumah, she bare also Tebah, and Gaham, and Thahash, and Maachah.", 0.6245144740861333d, (short) -11774, a.a.a.b.c.b.a.i.hj.jG);
            return C0078l.aD.ec;
        }

        static void cP(float f) {
            ib.aL.gM = aU.aN.gv;
            C0074h.aV.ev(a.a.a.b.c.b.a.i.hj.jG, 0.3583164392771947d, 0.50341105f, gp.kp.is, 0.19429374f);
            a.a.a.b.a.a.h.C.H.my(a.a.a.c.a.J.f.fY, a.a.a.a.b.c.d.E.lX, (char) 4560, gb.v.bO);
        }

        static float cQ() {
            return 0.59663385f;
        }
    }

    I() {
        this.f197a = new byte[32];
    }

    I(I i) {
        this.f197a = new byte[32];
        System.arraycopy(i.f197a, 0, this.f197a, 0, this.f197a.length);
    }

    native void a(String str, int i);

    native void b(int i);

    native int c(Object obj);

    private native int d(Object obj);

    static {
        ___.___(488, I.class);
        ____.___488_60(I.class);
    }
}
