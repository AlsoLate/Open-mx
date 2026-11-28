package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0019p;
import a.a.a.a.a.a.J;
import a.a.a.a.a.b;
import a.a.a.a.b.a;
import a.a.a.b.a.a.c.g;
import dev.mx.addon.Addon;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_4050;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/dg.class */
@Mixin({class_1657.class})
public class dg implements a {
    @Inject(method = {"canChangeIntoPose"}, at = {@At("RETURN")}, cancellable = true)
    private void poseNotCollide(class_4050 pose, CallbackInfoReturnable cir) {
    }

    @Inject(method = {"getBlockInteractionRange"}, at = {@At("HEAD")}, cancellable = true)
    public void getBlockInteractionRangeHook(CallbackInfoReturnable cir) {
        if (g.kn.lb()) {
            cir.setReturnValue(Double.valueOf(g.kn.kJ.O()));
        }
    }

    @Inject(method = {"getEntityInteractionRange"}, at = {@At("HEAD")}, cancellable = true)
    public void getEntityInteractionRangeHook(CallbackInfoReturnable cir) {
        if (g.kn.lb()) {
            cir.setReturnValue(Double.valueOf(g.kn.kK.O()));
        }
    }

    @Inject(method = {"jump"}, at = {@At("HEAD")})
    private void onJumpPre(CallbackInfo ci) {
        Addon.e.b(J.aa(b.ev));
    }

    @Inject(method = {"jump"}, at = {@At("RETURN")})
    private void onJumpPost(CallbackInfo ci) {
        Addon.e.b(J.aa(b.ew));
    }

    @Inject(method = {"travel"}, at = {@At("HEAD")}, cancellable = true)
    private void onTravelPre(class_243 movementInput, CallbackInfo ci) {
        class_746 class_746Var = (class_1657) class_1657.class.cast(this);
        if (class_746Var != Bh.field_1724) {
            return;
        }
        C0019p c0019pW = C0019p.w(b.ev, class_746Var);
        Addon.e.b(c0019pW);
        if (c0019pW.q()) {
            ci.cancel();
            Addon.e.b(C0019p.w(b.ew, class_746Var));
        }
    }

    @Inject(method = {"travel"}, at = {@At("RETURN")})
    private void onTravelPost(class_243 movementInput, CallbackInfo ci) {
        class_746 class_746Var = (class_1657) class_1657.class.cast(this);
        if (class_746Var != Bh.field_1724) {
            return;
        }
        Addon.e.b(C0019p.w(b.ew, class_746Var));
    }
}
