package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.f.a.b;
import a.a.a.b.a.a.f.a.f;
import a.a.a.b.a.a.f.y;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_758;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/mm.class */
@Mixin({class_758.class})
public class mm {
    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z", ordinal = 0, remap = false), require = 0)
    private static boolean nightVisionHook(class_1309 instance, class_6880 effect) {
        if (y.JC.bb() && y.JC.JN.u()) {
            return true;
        }
        return instance.method_6059(effect);
    }

    @Inject(method = {"applyFog"}, at = {@At("TAIL")})
    private static void onApplyFog(class_4184 camera, class_758.class_4596 fogType, float viewDistance, boolean thickFog, float tickDelta, CallbackInfo info) {
        if (y.JC.bb()) {
            if (y.JC.JG.f) {
                RenderSystem.setShaderFogColor(y.JC.JG.a().getRed() / 255.0f, y.JC.JG.a().getGreen() / 255.0f, y.JC.JG.a().getBlue() / 255.0f, y.JC.JG.a().getAlpha() / 255.0f);
            }
            if (y.JC.JK.u()) {
                RenderSystem.setShaderFogStart(y.JC.JL.P());
                RenderSystem.setShaderFogEnd(y.JC.JM.P());
            }
        }
        if (f.TC != null && f.TC.bb() && f.TC.lt.aq(b.em) && fogType == class_758.class_4596.field_20946) {
            Color colorA = f.TC.TW.a();
            RenderSystem.setShaderFogColor(colorA.getRed() / 255.0f, colorA.getGreen() / 255.0f, colorA.getBlue() / 255.0f, 1.0f);
        }
        if (A.Nb.bb() && A.Nb.Nx.u() && fogType == class_758.class_4596.field_20946) {
            RenderSystem.setShaderFogStart(viewDistance * 4.0f);
            RenderSystem.setShaderFogEnd(viewDistance * 4.25f);
        }
    }

    @Inject(method = {"render"}, at = {@At("HEAD")}, cancellable = true)
    private static void hookRender(class_4184 camera, float tickDelta, class_638 world, int viewDistance, float skyDarkness, CallbackInfo ci) {
        if (y.JC.bb() && y.JC.JJ.f) {
            Color colorA = y.JC.JJ.a();
            ci.cancel();
            RenderSystem.clearColor(colorA.getRed() / 255.0f, colorA.getGreen() / 255.0f, colorA.getBlue() / 255.0f, 0.0f);
        }
    }

    @Inject(method = {"getFogModifier(Lnet/minecraft/entity/Entity;F)Lnet/minecraft/client/render/BackgroundRenderer$StatusEffectFogModifier;"}, at = {@At("HEAD")}, cancellable = true)
    private static void onGetFogModifier(class_1297 entity, float tickDelta, CallbackInfoReturnable info) {
        if (A.Nb.bb() && A.Nb.Nw.u()) {
            info.setReturnValue((Object) null);
        }
    }
}
