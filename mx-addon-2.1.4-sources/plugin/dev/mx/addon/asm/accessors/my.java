package dev.mx.addon.asm.accessors;

import net.minecraft.class_2828;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/my.class */
@Mixin({class_2828.class})
public interface my {
    @Accessor("onGround")
    @Mutable
    void setOnGround(boolean z);

    @Accessor("pitch")
    @Mutable
    void setPitch(float f);

    @Accessor("yaw")
    @Mutable
    void setYaw(float f);

    @Accessor("x")
    @Mutable
    void setX(double d);

    @Accessor("z")
    @Mutable
    void setZ(double d);

    @Accessor("y")
    @Mutable
    void setY(double d);
}
