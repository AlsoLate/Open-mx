package dev.mx.addon.asm.mixins;

import a.a.a.a.b.a;
import a.a.a.b.a.a.i.R;
import a.a.a.c.a.G;
import dev.mx.addon.Addon;
import net.minecraft.class_124;
import net.minecraft.class_309;
import net.minecraft.class_333;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/vn.class */
@Mixin({class_309.class})
public class vn implements a {
    @Inject(method = {"onKey"}, at = {@At("HEAD")})
    private void onKey(long windowPointer, int key, int scanCode, int action, int modifiers, CallbackInfo ci) {
        if (action == 1) {
            try {
                Addon.j.ok(key);
            } catch (Exception e) {
                e.printStackTrace();
                if (R.Xp.sZ.u()) {
                    G.bm(String.valueOf(class_124.field_1079) + "[ERROR] onKey " + e.getMessage());
                    return;
                }
                return;
            }
        }
        if (action == 0) {
            Addon.j.AV(key);
        }
    }

    @Redirect(method = {"onKey"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/NarratorManager;isActive()Z"), require = 0)
    public boolean hook(class_333 instance) {
        return false;
    }
}
