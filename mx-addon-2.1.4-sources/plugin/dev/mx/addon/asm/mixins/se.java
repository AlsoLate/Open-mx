package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.F;
import a.a.a.a.a.a.K;
import a.a.a.b.a.a.c.C0063d;
import a.a.a.b.a.a.f.C0078l;
import a.a.a.b.a.a.g.J;
import a.a.a.b.a.a.g.X;
import dev.mx.addon.Addon;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_5131;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/se.class */
@Mixin({class_1309.class})
public abstract class se extends class_1297 {

    @Shadow
    @Final
    private static class_1322 field_6231;

    @Unique
    private boolean previousElytra;

    @Unique
    private long lastLerp;

    @Shadow
    @Nullable
    public class_1324 method_5996(class_6880 attribute) {
        return method_6127().method_45329(attribute);
    }

    @Shadow
    public class_5131 method_6127() {
        return null;
    }

    @Shadow
    public abstract void method_5650(class_1297.class_5529 class_5529Var);

    @Inject(method = {"getHandSwingDuration"}, at = {@At("HEAD")}, cancellable = true)
    private void getArmSwingAnimationEnd(CallbackInfoReturnable info) {
        if (C0078l.th.bb() && C0078l.th.tC.u()) {
            info.setReturnValue(Integer.valueOf(C0078l.th.tD.Q()));
        }
    }

    @Inject(method = {"isFallFlying"}, at = {@At("TAIL")}, cancellable = true)
    public void recastOnLand(CallbackInfoReturnable cir) {
        boolean zBooleanValue = ((Boolean) cir.getReturnValue()).booleanValue();
        if (this.previousElytra && !zBooleanValue) {
            cir.setReturnValue(Boolean.valueOf(J.wu(class_310.method_1551().field_1724)));
        }
        this.previousElytra = zBooleanValue;
    }

    @Redirect(method = {"travel"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z"), require = 0)
    private boolean travelEffectHook(class_1309 instance, class_6880 effect) {
        if (C0063d.bh.bb()) {
            if (effect == class_1294.field_5906 && C0063d.bh.bj.u()) {
                return false;
            }
            if (effect == class_1294.field_5902 && C0063d.bh.bi.u()) {
                return false;
            }
        }
        return instance.method_6059(effect);
    }

    @Redirect(method = {"applyMovementInput"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isClimbing()Z"), require = 0)
    public boolean climbingHook(class_1309 instance) {
        return instance.method_6101();
    }

    @Redirect(method = {"applyClimbingSpeed"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isClimbing()Z"), require = 0)
    public boolean climbingHook2(class_1309 instance) {
        X.Od.DG();
        return instance.method_6101();
    }

    @Inject(method = {"updateTrackedPositionAndAngles"}, at = {@At("HEAD")})
    private void lerpToHook(double x, double y, double z, float yRot, float xRot, int steps, CallbackInfo ci) {
        Addon.e.b(K.a((class_1309) this, x, y, z, yRot, xRot, this.lastLerp));
        this.lastLerp = System.currentTimeMillis();
    }

    @Inject(method = {"setSprinting"}, at = {@At("HEAD")}, cancellable = true)
    public void setSprintingHook(CallbackInfo ci) {
        if (this == class_310.method_1551().field_1724) {
            F fU = F.U();
            Addon.e.b(fU);
            if (fU.q()) {
                ci.cancel();
                boolean zV = fU.V();
                super.method_5728(zV);
                class_1324 class_1324VarMethod_5996 = method_5996(class_5134.field_23719);
                class_1324VarMethod_5996.method_6200(field_6231.comp_2447());
                if (zV) {
                    class_1324VarMethod_5996.method_26835(field_6231);
                }
            }
        }
    }

    public se(class_1299 type, class_1937 world) {
        super(type, world);
        this.previousElytra = false;
        this.lastLerp = 0L;
    }
}
