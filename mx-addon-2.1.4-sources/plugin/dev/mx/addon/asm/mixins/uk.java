package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0008e;
import dev.mx.addon.Addon;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/uk.class */
@Mixin({class_898.class})
public class uk {
    @Inject(method = {"render"}, at = {@At("HEAD")}, cancellable = true)
    public void onRender(class_1297 entity, double x, double y, double z, float yaw, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, int light, CallbackInfo ci) {
        C0008e c0008eG = C0008e.g(entity);
        Addon.e.b(c0008eG);
        if (c0008eG.q()) {
            ci.cancel();
        }
    }
}
