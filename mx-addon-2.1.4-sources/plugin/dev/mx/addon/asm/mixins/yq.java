package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.b.C;
import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_2480;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/yq.class */
@Mixin({class_2480.class})
public class yq {
    @Inject(method = {"appendTooltip"}, at = {@At("HEAD")}, cancellable = true)
    private void onAppendTooltip(class_1799 stack, class_1792.class_9635 context, List tooltip, class_1836 options, CallbackInfo ci) {
        if (C.Ml.bb() && C.Ml.Mn.u()) {
            ci.cancel();
        }
    }
}
