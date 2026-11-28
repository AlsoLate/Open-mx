package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.M;
import a.a.a.b.a.a.e.n;
import a.a.a.b.a.a.f.y;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.a.a.h.U;
import a.a.a.c.a.B;
import a.a.a.c.a.z;
import net.minecraft.class_1959;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/hh.class */
@Mixin({class_1959.class})
public class hh {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/hh$a.class */
    public abstract class a extends eb.p {
        public static boolean jg = false;
        public static int jf = 1150579296;
        public static int je = 711101444;
        public static boolean jh = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected a() {
        }

        public static String jb(float f) {
            return "These are the sons of Bilhah, which Laban gave unto Rachel his daughter, and she bare these unto Jacob: all the souls were seven.";
        }

        public static double jc() {
            EnumC0138e.a.fJ = U.f.ka;
            z.K.nr((short) -21283);
            vh.g.hX(n.v.bF);
            return B.InterfaceC0002B.cn;
        }

        public static long jd(int i, int i2, boolean z, boolean z2, double d) {
            return M.y.bc;
        }

        public static void ja(char c, int i, byte b, long j, boolean z) {
        }
    }

    @Inject(method = {"getFogColor"}, at = {@At("HEAD")}, cancellable = true)
    private void hookGetFogColor(CallbackInfoReturnable cir) {
        if (y.JC.bb() && y.JC.JJ.f) {
            cir.setReturnValue(Integer.valueOf(y.JC.JJ.a().getRGB()));
        }
    }
}
