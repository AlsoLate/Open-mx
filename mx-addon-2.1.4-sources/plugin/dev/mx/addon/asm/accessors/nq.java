package dev.mx.addon.asm.accessors;

import net.minecraft.class_2664;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/nq.class */
@Mixin({class_2664.class})
public interface nq {
    @Accessor("playerVelocityX")
    @Mutable
    void setVelocityX(float f);

    @Accessor("playerVelocityY")
    @Mutable
    void setVelocityY(float f);

    @Accessor("playerVelocityZ")
    @Mutable
    void setVelocityZ(float f);

    @Accessor("playerVelocityX")
    float getX();

    @Accessor("playerVelocityY")
    float getY();

    @Accessor("playerVelocityZ")
    float getZ();
}
