package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.M;
import a.a.a.a.a.a.aa;
import a.a.a.a.b.h.e;
import a.a.a.a.b.h.g;
import a.a.a.b.a.a.a.s;
import a.a.a.b.a.a.b.G;
import a.a.a.b.a.a.f.C0074h;
import a.a.a.b.a.a.f.y;
import a.a.a.b.a.a.h.V;
import a.a.a.c.a.C;
import dev.mx.addon.asm.accessors.gs;
import net.minecraft.class_4763;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import skidonion.ZZovm.D;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/qq.class */
@Mixin({class_4763.class})
public class qq {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/qq$K.class */
    public abstract class K {
        public static float fB = 0.7856519f;
        public static short fA = 28930;
        public static float fC = 0.6829042f;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected K() {
        }

        public abstract long fv(long j, float f, float f2, short s);

        public static long fx(boolean z) {
            np.D.hU = C.m.lo;
            ho.d.gR(aa.T.dX, 0.6527327318552234d, e.H.eT);
            return s.i.aT;
        }

        public static float fz(double d, long j, String str) {
            C0074h.aV.ev(G.a.as, y.g.g, 0.17462617f, V.i.dj, 0.03405094f);
            gs.A.cH(g.y.nR, "Then Jacob went on his journey, and came into the land of the people of the east.");
            D.J.hu = gs.A.cI;
            return 0.8624541f;
        }

        public static byte fy(boolean z, float f) {
            return (byte) -98;
        }

        public static void fw(boolean z, float f, float f2) {
            M.y.aZ(-1347766171);
        }
    }

    @Inject(method = {"getSkyColor"}, at = {@At("HEAD")}, cancellable = true)
    private void hookGetSkyColor(CallbackInfoReturnable cir) {
        if (y.JC.bb() && y.JC.JH.f) {
            cir.setReturnValue(Integer.valueOf(y.JC.JH.a().getRGB()));
        }
    }
}
