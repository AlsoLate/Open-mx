package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0028y;
import dev.mx.addon.Addon;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/tr.class */
@Mixin({class_702.class})
public class tr {
    @Inject(at = {@At("HEAD")}, method = {"addParticle(Lnet/minecraft/client/particle/Particle;)V"}, cancellable = true)
    public void onAddParticle(class_703 particle, CallbackInfo ci) {
        C0028y c0028yI = C0028y.I(particle);
        Addon.e.b(c0028yI);
        if (c0028yI.q()) {
            ci.cancel();
        }
    }
}
