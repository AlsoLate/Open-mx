package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0012i;
import a.a.a.a.a.a.F;
import a.a.a.a.b.a;
import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.f.w;
import a.a.a.b.a.a.g.C0099n;
import dev.mx.addon.Addon;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ab.class */
@Mixin({class_1297.class})
public abstract class ab {

    @Shadow
    private static final int field_29976 = 3;

    @Inject(method = {"changeLookDirection"}, at = {@At("HEAD")}, cancellable = true)
    private void hookChangeLookDirection(double cursorDeltaX, double cursorDeltaY, CallbackInfo ci) {
        if (class_1297.class.cast(this) == a.Bh.field_1724) {
            C0012i c0012iJ = C0012i.j((class_1297) class_1297.class.cast(this), cursorDeltaX, cursorDeltaY);
            Addon.e.b(c0012iJ);
            if (c0012iJ.q()) {
                ci.cancel();
            }
        }
    }

    @Inject(at = {@At("HEAD")}, method = {"isInvisibleTo(Lnet/minecraft/entity/player/PlayerEntity;)Z"}, cancellable = true)
    private void onIsInvisibleCheck(class_1657 message, CallbackInfoReturnable cir) {
        if (A.Nb.bb() && A.Nb.Ni.u()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = {"isGlowing"}, at = {@At("HEAD")}, cancellable = true)
    void isGlowingHook(CallbackInfoReturnable cir) {
        if (w.HT.bb()) {
            cir.setReturnValue(Boolean.valueOf(w.HT.yL((class_1297) class_1297.class.cast(this))));
        }
    }

    @Inject(method = {"pushAwayFrom"}, at = {@At("HEAD")}, cancellable = true)
    private void pushAwayFromHook(class_1297 entity, CallbackInfo ci) {
        if (C0099n.jE.bb() && C0099n.jE.jS.u() && class_1297.class.cast(this) == class_310.method_1551().field_1724) {
            ci.cancel();
        }
    }

    @Inject(method = {"isOnFire"}, at = {@At("HEAD")}, cancellable = true)
    void isOnFireHook(CallbackInfoReturnable cir) {
        if (A.Nb.bb() && A.Nb.Nz.u()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = {"setSprinting"}, at = {@At("HEAD")}, cancellable = true)
    public void setSprintingHook(CallbackInfo ci) {
        if (class_1297.class.cast(this) == class_310.method_1551().field_1724) {
            F fU = F.U();
            Addon.e.b(fU);
            if (fU.q()) {
                ci.cancel();
                method_5729(3, fU.V());
            }
        }
    }

    @Shadow
    protected void method_5729(int index, boolean value) {
    }
}
