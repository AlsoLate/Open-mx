package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.c.k;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2540;
import net.minecraft.class_2846;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ie.class */
@Mixin({class_2846.class})
public class ie {

    @Shadow
    @Final
    private class_2338 field_12967;

    @Shadow
    @Final
    private class_2350 field_12965;

    @Shadow
    @Final
    private int field_38048;

    @Inject(method = {"write"}, at = {@At("HEAD")}, cancellable = true)
    private void write(class_2540 buf, CallbackInfo ci) {
        if (this == k.Ab) {
            ci.cancel();
            buf.method_10804(7);
            buf.method_10807(this.field_12967);
            buf.method_52997(this.field_12965.method_10146());
            buf.method_10804(this.field_38048);
        }
    }
}
