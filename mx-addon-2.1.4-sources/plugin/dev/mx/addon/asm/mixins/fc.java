package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.I;
import a.a.a.a.a.a.L;
import a.a.a.a.b.a;
import dev.mx.addon.Addon;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1671;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/fc.class */
@Mixin({class_1671.class})
public class fc implements a {

    @Shadow
    private int field_7613;

    @Inject(method = {"tick"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/entity/projectile/FireworkRocketEntity;updateRotation()V", shift = At.Shift.AFTER)}, cancellable = true)
    private void hookTickPre(CallbackInfo ci) {
        class_1671 class_1671Var = (class_1671) class_1671.class.cast(this);
        L lAb = L.ab(class_1671Var);
        Addon.e.b(lAb);
        if (lAb.q()) {
            ci.cancel();
            if (this.field_7613 == 0 && !class_1671Var.method_5701()) {
                Bh.field_1687.method_43128((class_1657) null, class_1671Var.method_23317(), class_1671Var.method_23318(), class_1671Var.method_23321(), class_3417.field_14702, class_3419.field_15256, 3.0f, 1.0f);
            }
            this.field_7613++;
            if (Bh.field_1687.field_9236) {
                Bh.field_1687.method_8406(class_2398.field_11248, class_1671Var.method_23317(), class_1671Var.method_23318(), class_1671Var.method_23321(), Bh.field_1687.field_9229.method_43059() * 0.05d, (-class_1671Var.method_18798().field_1351) * 0.5d, Bh.field_1687.field_9229.method_43059() * 0.05d);
            }
        }
    }

    @Redirect(method = {"tick"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;"), require = 0)
    public class_243 hook(class_1309 instance) {
        I iY = I.Y(instance, instance.method_36454(), instance.method_36455());
        Addon.e.b(iY);
        return iY.q() ? iY.Z() : instance.method_5720();
    }
}
