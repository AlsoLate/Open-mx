package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.g.X;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/bp.class */
@Mixin({class_2248.class})
public abstract class bp implements class_1935 {
    @Inject(at = {@At("HEAD")}, method = {"getVelocityMultiplier()F"}, cancellable = true)
    private void onGetVelocityMultiplier(CallbackInfoReturnable cir) {
        if (!X.Od.DF() || cir.getReturnValueF() >= 1.0f) {
            return;
        }
        cir.setReturnValue(Float.valueOf(1.0f));
    }
}
