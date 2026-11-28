package dev.mx.addon.asm.mixins;

import a.a.a.b.c.a;
import a.a.a.b.c.c;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_442;
import net.minecraft.class_8020;
import net.minecraft.class_8519;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/he.class */
@Mixin({class_442.class})
public class he {
    @Inject(method = {"init"}, at = {@At("HEAD")}, cancellable = true)
    private void replaceTitleScreen(CallbackInfo ci) {
        if ((this instanceof a) || (this instanceof c)) {
            return;
        }
        a.a.a.b.c.a.a aVarA = a.a.a.b.c.a.a.a("mainmenu");
        if (aVarA.g() || aVarA.i()) {
            class_310.method_1551().method_1507(new a());
        } else {
            class_310.method_1551().method_1507(new c());
        }
        ci.cancel();
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/LogoDrawer;draw(Lnet/minecraft/client/gui/DrawContext;IF)V"))
    private void disableLogo(class_8020 instance, class_332 context, int i, float f) {
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Ljava/lang/String;III)I"))
    private int disableVersionText(class_332 instance, class_327 textRenderer, String text, int x, int y, int color) {
        return 0;
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/SplashTextRenderer;render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/client/font/TextRenderer;I)V"))
    private void disableSplash(class_8519 instance, class_332 context, int i, class_327 textRenderer, int alpha) {
    }
}
