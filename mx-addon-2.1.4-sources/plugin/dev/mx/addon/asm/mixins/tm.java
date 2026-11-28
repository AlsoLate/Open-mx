package dev.mx.addon.asm.mixins;

import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/tm.class */
@Mixin({class_703.class})
public abstract class tm {

    @Shadow
    protected double field_3852;

    @Shadow
    protected double field_3869;

    @Shadow
    protected double field_3850;

    @Shadow
    public abstract void method_3084(float f, float f2, float f3);

    @Shadow
    protected void method_3083(float alpha) {
    }
}
