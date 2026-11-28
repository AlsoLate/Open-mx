package dev.mx.addon.asm.mixins;

import a.a.a.a.b.b.e;
import a.a.a.a.b.i.d;
import a.a.a.b.a.a.c.k;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_572;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/af.class */
@Mixin({class_572.class})
public abstract class af {

    @Shadow
    @Final
    public class_630 field_3401;

    @Shadow
    @Final
    public class_630 field_27433;

    @Shadow
    @Final
    public class_630 field_3398;

    @Shadow
    @Final
    public class_630 field_3391;

    @Redirect(method = {"animateModel(Lnet/minecraft/entity/LivingEntity;FFF)V"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getLeaningPitch(F)F"), require = 1)
    private float addon$jiafeiUprightLeaningPitch(class_1309 entity, float tickDelta) {
        if (e.b(entity)) {
            return 0.0f;
        }
        return entity.method_6024(tickDelta);
    }

    @Redirect(method = {"setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getFallFlyingTicks()I"), require = 1)
    private int addon$jiafeiUprightFallFlyingTicks(class_1309 entity) {
        if (e.b(entity)) {
            return 0;
        }
        return entity.method_6003();
    }

    @Inject(method = {"setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V"}, at = {@At("TAIL")})
    private void addon$spearArmAngles(class_1309 entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch, CallbackInfo ci) {
        if (k.Aa.bb()) {
            class_1799 class_1799VarMethod_6047 = entity.method_6047();
            if (d.a(class_1799VarMethod_6047)) {
                k.tA(this.field_3401, this.field_3398, true, class_1799VarMethod_6047, entity);
            }
            class_1799 class_1799VarMethod_6079 = entity.method_6079();
            if (d.a(class_1799VarMethod_6079)) {
                k.tA(this.field_27433, this.field_3398, false, class_1799VarMethod_6079, entity);
            }
            if (entity.field_6251 <= 0.0f || !d.a(class_1799VarMethod_6047)) {
                return;
            }
            k.tB(this.field_3401, this.field_27433, this.field_3391, entity);
        }
    }
}
