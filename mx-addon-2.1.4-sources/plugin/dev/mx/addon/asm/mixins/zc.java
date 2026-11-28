package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.S;
import dev.mx.addon.Addon;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/zc.class */
@Mixin({class_1140.class})
public class zc {
    @Inject(method = {"play(Lnet/minecraft/client/sound/SoundInstance;)V"}, at = {@At("HEAD")}, cancellable = true)
    private void onPlay(class_1113 soundInstance, CallbackInfo info) {
        S sAk = S.ak(soundInstance);
        Addon.e.b(sAk);
        if (sAk.q()) {
            info.cancel();
        }
    }
}
