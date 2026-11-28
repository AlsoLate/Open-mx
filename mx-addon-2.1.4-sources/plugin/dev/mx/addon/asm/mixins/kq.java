package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0027x;
import a.a.a.b.a.a.c.m;
import dev.mx.addon.Addon;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/kq.class */
@Mixin({class_4970.class})
public abstract class kq {
    @Inject(method = {"getAmbientOcclusionLightLevel"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetAmbientOcclusionLightLevel(class_2680 state, class_1922 world, class_2338 pos, CallbackInfoReturnable info) {
        C0027x c0027x = (C0027x) Addon.e.b(C0027x.a());
        if (c0027x.b != -1.0f) {
            info.setReturnValue(Float.valueOf(c0027x.b));
        }
    }

    @Inject(method = {"getCollisionShape"}, at = {@At("HEAD")}, cancellable = true)
    private void onComputeNextCollisionBox(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable cir) {
        if (m.Eu != null && pos.equals(m.xg()) && m.Eu.ED.u() && m.Fu) {
            cir.setReturnValue(class_259.method_1073());
        }
    }
}
