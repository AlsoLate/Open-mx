package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0013j;
import a.a.a.a.a.a.C0024u;
import a.a.a.a.a.a.P;
import a.a.a.b.a.a.c.g;
import dev.mx.addon.Addon;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/jg.class */
@Mixin({class_636.class})
public class jg {

    @Shadow
    private class_1799 field_3718;

    @ModifyVariable(method = {"isCurrentlyBreaking"}, at = @At("STORE"))
    private class_1799 stack(class_1799 stack) {
        return g.kn.ld() ? this.field_3718 : stack;
    }

    @ModifyConstant(method = {"updateBlockBreakingProgress"}, constant = {@Constant(intValue = 5)})
    private int MiningCooldownFix(int value) {
        if (g.kn.le()) {
            return 0;
        }
        return value;
    }

    @Inject(method = {"interactItem"}, at = {@At("HEAD")}, cancellable = true)
    private void hookInteractItem(class_1657 player, class_1268 hand, CallbackInfoReturnable cir) {
        C0013j c0013jM = C0013j.m(hand);
        Addon.e.b(c0013jM);
        if (c0013jM.q()) {
            cir.setReturnValue(class_1269.field_5811);
        }
    }

    @Inject(method = {"interactItem"}, at = {@At("RETURN")})
    private void hookInteractItemReturn(class_1657 player, class_1268 hand, CallbackInfoReturnable cir) {
        Addon.e.b(C0013j.n(hand));
    }

    @Inject(method = {"interactBlock"}, at = {@At("HEAD")}, cancellable = true)
    private void hookInteractBlock(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable cir) {
        P pAe = P.ae(hand);
        Addon.e.b(pAe);
        if (pAe.q()) {
            cir.setReturnValue(class_1269.field_5811);
        }
    }

    @Inject(method = {"interactBlock"}, at = {@At("RETURN")})
    private void hookInteractBlockReturn(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable cir) {
        Addon.e.b(P.af(hand));
    }

    @Inject(method = {"cancelBlockBreaking"}, at = {@At("HEAD")}, cancellable = true)
    private void hookCancelBlockBreaking(CallbackInfo callbackInfo) {
        if (g.kn.lc()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = {"attackBlock"}, at = {@At("HEAD")}, cancellable = true)
    private void onAttackBlock(class_2338 pos, class_2350 direction, CallbackInfoReturnable cir) {
        C0024u c0024uF = C0024u.F(pos, direction);
        Addon.e.b(c0024uF);
        if (c0024uF.q()) {
            cir.setReturnValue(false);
        }
    }
}
