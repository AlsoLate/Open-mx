package dev.mx.addon.asm.accessors;

import net.minecraft.class_2743;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/yd.class */
@Mixin({class_2743.class})
public interface yd {
    @Accessor("velocityX")
    @Mutable
    void setX(int i);

    @Accessor("velocityY")
    @Mutable
    void setY(int i);

    @Accessor("velocityZ")
    @Mutable
    void setZ(int i);

    @Accessor("velocityX")
    int getX();

    @Accessor("velocityY")
    int getY();

    @Accessor("velocityZ")
    int getZ();
}
