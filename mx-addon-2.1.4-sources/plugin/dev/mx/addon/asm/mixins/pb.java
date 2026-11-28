package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.f.A;
import net.minecraft.class_332;
import net.minecraft.class_374;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/pb.class */
@Mixin({class_374.class})
public class pb {
    @Inject(method = {"draw"}, at = {@At("HEAD")}, cancellable = true)
    private void hookDraw(class_332 context, CallbackInfo ci) {
        if (A.Nb.NG.u()) {
            ci.cancel();
        }
    }
}
