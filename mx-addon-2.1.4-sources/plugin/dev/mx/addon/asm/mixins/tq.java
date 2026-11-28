package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.f.y;
import java.awt.Color;
import net.minecraft.class_5294;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/tq.class */
@Mixin({class_5294.class})
public class tq {
    @Inject(method = {"getFogColorOverride"}, at = {@At("HEAD")}, cancellable = true)
    private void hookGetFogColorOverride(float skyAngle, float tickDelta, CallbackInfoReturnable cir) {
        if (y.JC.bb() && y.JC.JJ.f) {
            Color colorA = y.JC.JJ.a();
            cir.setReturnValue(new float[]{colorA.getRed() / 255.0f, colorA.getGreen() / 255.0f, colorA.getBlue() / 255.0f, 1.0f});
        }
    }
}
