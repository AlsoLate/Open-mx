package dev.mx.addon.asm.accessors;

import net.minecraft.class_2708;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/po.class */
@Mixin({class_2708.class})
public interface po {
    @Accessor("yaw")
    @Mutable
    void setYaw(float f);

    @Accessor("pitch")
    @Mutable
    void setPitch(float f);
}
