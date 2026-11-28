package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0005b;
import a.a.a.a.b.i.d;
import dev.mx.addon.Addon;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/qk.class */
@Mixin({class_759.class})
public abstract class qk {
    @ModifyVariable(method = {"renderFirstPersonItem"}, at = @At("HEAD"), index = 5, argsOnly = true, require = 0)
    private float addon$zeroSwing(float swing, class_742 p, float a2, float b, class_1268 c, float d, class_1799 item, float e, class_4587 f, class_4597 g, int h) {
        if (d.a(item)) {
            return 0.0f;
        }
        return swing;
    }

    @Inject(method = {"renderFirstPersonItem"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V")})
    private void onRenderItem(class_742 player, float tickDelta, float pitch, class_1268 hand, float swingProgress, class_1799 item, float equipProgress, class_4587 matrices, class_4597 vertexConsumers, int light, CallbackInfo ci) {
        Addon.e.b(C0005b.a(hand, item, equipProgress, tickDelta, matrices));
    }
}
