package a.a.a.c.a;

import a.a.a.a.a.a.M;
import a.a.a.a.a.a.R;
import a.a.a.a.a.a.aa;
import a.a.a.b.a.a.d.C0064a;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.a.a.h.Z;
import a.a.a.b.a.a.h.aU;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_276;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/B.class */
public class B extends class_276 {

    /* JADX INFO: renamed from: a.a.a.c.a.B$B, reason: collision with other inner class name */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/B$B.class */
    public interface InterfaceC0002B {
        public static final double cn = 0.23576630034095047d;
        public static final long ck = -7982491290164299221L;

        /* JADX INFO: renamed from: cl, reason: collision with root package name */
        public static final char f185cl = 35473;
        public static final float cm = 0.7391362f;

        long cg(double d, int i, long j, char c);

        static long ch(int i, String str, float f, boolean z) {
            a.a.a.b.a.a.b.G.a.ap(0.5702822398173917d, a.a.a.b.a.l.G.eG, aa.T.dW, (byte) -18);
            return a.a.a.b.a.a.h.C.H.mA;
        }

        static double cj(double d, String str, short s, long j) {
            skidonion.ZZovm.D.J.hr(M.y.be, (short) -30581);
            a.a.a.b.a.a.b.u.sl.mW(R.t.dG, (byte) 71, (char) 55570, C0064a.X.hn, 0.8074938059781295d);
            C0064a.X.hi();
            a.a.a.b.a.a.a.y.A.eh(6818465410137464489L, a.a.a.b.a.a.a.s.i.aU, (short) 18577, (short) 3400);
            return Z.v.fb;
        }

        static String ci(float f) {
            a.a.a.a.b.c.h.g.M();
            EnumC0138e.h.ak(0.05737241656116887d, -5769092999184500815L, aU.aN.gu);
            return a.a.a.b.a.a.e.a.f.bw;
        }
    }

    public B(int width, int height) {
        super(false);
        RenderSystem.assertOnRenderThreadOrInit();
        method_1234(width, height, true);
        method_1236(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
