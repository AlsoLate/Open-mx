package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.a.c;
import a.a.a.b.a.a.c.C0061b;
import a.a.a.b.a.a.c.D;
import a.a.a.b.a.a.f.C0077k;
import a.a.a.b.a.a.f.J;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/et.class */
@Mixin({class_4184.class})
public abstract class et {

    @Shadow
    private boolean field_18719;

    @Shadow
    protected abstract float method_19318(float f);

    @ModifyArgs(method = {"update"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;moveBy(FFF)V", ordinal = 0))
    private void modifyCameraDistance(Args args) {
        if (J.Rq.bb()) {
            args.set(0, Float.valueOf(-method_19318((float) J.Rq.FQ())));
        }
    }

    @Inject(method = {"clipToSpace"}, at = {@At("HEAD")}, cancellable = true)
    private void onClipToSpace(float f, CallbackInfoReturnable cir) {
        if (J.Rq.bb()) {
            cir.setReturnValue(Float.valueOf((float) J.Rq.FQ()));
        }
    }

    @Inject(method = {"update"}, at = {@At("TAIL")})
    private void updateHook(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (C0061b.ac.bb()) {
            this.field_18719 = true;
        }
    }

    @ModifyArgs(method = {"update"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
    private void setRotationHook(Args args) {
        if (C0061b.ac.bb()) {
            args.setAll(new Object[]{Float.valueOf(C0061b.ac.Q()), Float.valueOf(C0061b.ac.R())});
        } else if (D.Xe.bb()) {
            args.setAll(new Object[]{Float.valueOf(D.Xe.Q()), Float.valueOf(D.Xe.R())});
        }
    }

    @ModifyArgs(method = {"update"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V"))
    private void setPosHook(Args args) {
        if (C0061b.ac.bb()) {
            args.setAll(new Object[]{Double.valueOf(C0061b.ac.S()), Double.valueOf(C0061b.ac.T()), Double.valueOf(C0061b.ac.U())});
            return;
        }
        if (C0077k.pn.nD()) {
            args.setAll(new Object[]{Double.valueOf(C0077k.pn.S()), Double.valueOf(C0077k.pn.T()), Double.valueOf(C0077k.pn.U())});
        } else {
            if (c.ch == null || !c.ch.cv()) {
                return;
            }
            args.setAll(new Object[]{Double.valueOf(c.ch.cx()), Double.valueOf(c.ch.cw()), Double.valueOf(c.ch.cy())});
        }
    }
}
