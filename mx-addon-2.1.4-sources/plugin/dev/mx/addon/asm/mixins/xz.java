package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.Z;
import dev.mx.addon.Addon;
import java.awt.Color;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_734;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/xz.class */
@Mixin({class_734.class})
public abstract class xz extends tm {
    @Inject(method = {"<init>"}, at = {@At("TAIL")})
    private void hookInit(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_4002 spriteProvider, CallbackInfo ci) {
        Z zAn = Z.an(velocityX, velocityY, velocityZ);
        Addon.e.b(zAn);
        if (zAn.q()) {
            this.field_3852 = zAn.aj;
            this.field_3869 = zAn.ak;
            this.field_3850 = zAn.al;
            Color color = zAn.am;
            if (color != null) {
                method_3084(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f);
                method_3083(color.getAlpha() / 255.0f);
            }
        }
    }
}
