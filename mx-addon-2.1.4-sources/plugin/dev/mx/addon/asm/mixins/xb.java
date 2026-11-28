package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0009f;
import a.a.a.a.a.b.c;
import a.a.a.b.a.a.c.B;
import a.a.a.b.a.a.g.R;
import a.a.a.b.a.a.h.aO;
import a.a.a.b.a.b;
import a.a.a.b.c.b.a.e;
import dev.mx.addon.Addon;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_2680;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/xb.class */
@Mixin({class_1747.class})
public class xb {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/xb$P.class */
    public abstract class P implements aO.s {
        public static double jo = 0.5703906452753847d;
        public static int jn = 154292764;
        public static short jp = 30947;
        public static short jm = 23345;
        public static float jq = 0.7190714f;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected P() {
        }

        public abstract String ji(long j);

        public static double jj(boolean z) {
            return R.g.bp;
        }

        public static double jk(char c) {
            hh.a.jd(B.g.cv, 156687377, true, true, 0.3190178201863173d);
            c.P.mP(e.b.fu, 0.30650878f, 6796589677598354567L, "And when money failed in the land of Egypt, and in the land of Canaan, all the Egyptians came unto Joseph, and said, Give us bread: for why should we die in thy presence? for the money faileth.");
            a.a.a.a.b.c.e.mx.aI();
            return 0.693033837704187d;
        }

        public static char jl(short s, double d) {
            return a.a.a.c.a.B.InterfaceC0002B.f185cl;
        }
    }

    @Inject(method = {"place(Lnet/minecraft/item/ItemPlacementContext;Lnet/minecraft/block/BlockState;)Z"}, at = {@At("RETURN")})
    private void onPlace(@NotNull class_1750 context, class_2680 state, CallbackInfoReturnable info) {
        if (!b.bG() && context.method_8045().field_9236) {
            Addon.e.b(C0009f.a(context.method_8037(), state.method_26204()));
        }
    }
}
