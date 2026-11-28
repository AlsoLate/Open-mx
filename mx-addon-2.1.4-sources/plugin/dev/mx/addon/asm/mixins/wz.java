package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0012i;
import a.a.a.a.a.a.P;
import a.a.a.a.b.a;
import a.a.a.a.b.b.m;
import a.a.a.a.b.c.e;
import a.a.a.a.b.l.b;
import a.a.a.b.a.a.c.g;
import a.a.a.b.a.a.f.C0074h;
import a.a.a.b.a.a.g.B;
import a.a.a.b.a.a.h.C0127ao;
import a.a.a.b.a.a.h.C0153t;
import a.a.a.b.a.a.i.R;
import dev.mx.addon.Addon;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/wz.class */
@Mixin({class_1937.class})
public abstract class wz {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/wz$r.class */
    public abstract class r implements P.F {
        public static short hz = 21712;
        public static int hB = -298914314;
        public static int hA = 900121910;
        public static char hC = 21065;
        public static byte hD = -106;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected r() {
        }

        public abstract String hv(char c);

        public abstract int hw(double d, String str);

        public static boolean hy(char c, String str) {
            C0012i.AbstractC0000i.kN();
            B.a.F();
            C0127ao.o.aw(C0074h.aV.ew, e.mx.aN, 0.18197626f);
            a.a.a.b.a.a.c.r.i.fl = 8759617283113751189L;
            return false;
        }

        public static char hx(byte b, short s, String str, short s2, byte b2) {
            m.G.kv = false;
            return (char) 26583;
        }
    }

    @Inject(method = {"getBlockState"}, at = {@At("HEAD")}, cancellable = true)
    public void blockStateHook(class_2338 pos, CallbackInfoReturnable cir) {
        if (a.Bh.field_1687 == null || !a.Bh.field_1687.method_24794(pos)) {
            return;
        }
        if (C0153t.gf.contains(pos)) {
            cir.setReturnValue(class_2246.field_10124.method_9564());
            return;
        }
        if (R.Xp.Xw.u()) {
            return;
        }
        boolean z = b.Ot;
        a.a.a.a.b.l.a aVarDS = b.DS();
        if (!z && aVarDS == null) {
            if (g.kn.kL && a.Bh.field_1687.method_8497(pos.method_10263() >> 4, pos.method_10260() >> 4).method_8320(pos).method_26204() == class_2246.field_9987) {
                cir.setReturnValue(class_2246.field_10124.method_9564());
                return;
            }
            return;
        }
        class_2680 class_2680VarMethod_8320 = a.Bh.field_1687.method_8497(pos.method_10263() >> 4, pos.method_10260() >> 4).method_8320(pos);
        if (aVarDS != null && aVarDS.H() != null && pos.equals(aVarDS.n())) {
            cir.setReturnValue(aVarDS.H());
        } else {
            if (!z || Addon.f.hf(class_2680VarMethod_8320.method_26204())) {
                return;
            }
            cir.setReturnValue(class_2246.field_10124.method_9564());
        }
    }
}
