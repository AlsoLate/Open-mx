package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.C0020q;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C;
import a.a.a.a.b.a.F;
import a.a.a.b.a.a.f.C0074h;
import a.a.a.b.a.a.h.C0127ao;
import a.a.a.b.a.a.i.C0167h;
import a.a.a.b.c.a;
import a.a.a.b.c.b.a.e;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.gs;
import dev.mx.addon.asm.accessors.ib;
import net.minecraft.class_743;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import skidonion.ZZovm.D;
import skidonion.ZZovm.I;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/eb.class */
@Mixin({class_743.class})
public class eb {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/eb$p.class */
    public abstract class p implements gb.v, C0127ao.o, C0025v.b {
        public static short hM = 9187;
        public static boolean hJ = false;
        public static long hL = 4674384727022930702L;
        public static short hK = 5046;
        public short hI = -18565;

        p() {
        }

        public abstract float hE();

        public abstract short hF(int i, boolean z);

        public static short hG() {
            return (short) -18780;
        }

        public static short hH(char c, boolean z, char c2, int i, char c3) {
            a.D.cY(true, (byte) 16, -162203694);
            ib.aL.gH(a.D.dc, false, C0167h.u.nD, 0.23888433365095563d, false);
            C0074h.aV.ev(24340489, D.c.ko, gs.A.cJ, C.N.iG, C0014k.a.cC);
            F.go.lG = I.d.cV;
            return e.b.fu;
        }
    }

    @Inject(method = {"tick"}, at = {@At(value = "FIELD", target = "Lnet/minecraft/client/input/KeyboardInput;sneaking:Z", shift = At.Shift.AFTER)}, cancellable = true)
    private void keyInput(boolean slowDown, float slowDownFactor, CallbackInfo ci) {
        C0020q c0020qY = C0020q.y();
        Addon.e.b(c0020qY);
        if (c0020qY.q()) {
            ci.cancel();
        }
    }
}
