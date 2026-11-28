package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.f.A;
import net.minecraft.class_2338;
import net.minecraft.class_3568;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/tg.class */
@Mixin({class_3568.class})
public class tg {
    @Inject(at = {@At("HEAD")}, method = {"checkBlock"}, cancellable = true)
    public void checkBlock(class_2338 pos, CallbackInfo ci) {
        if (A.Nb.bb() && A.Nb.Nj.u()) {
            ci.cancel();
        }
    }

    @Inject(at = {@At("RETURN")}, method = {"doLightUpdates"}, cancellable = true)
    public void doLightUpdates(CallbackInfoReturnable cir) {
        if (A.Nb.bb() && A.Nb.Nj.u()) {
            cir.setReturnValue(0);
        }
    }
}
