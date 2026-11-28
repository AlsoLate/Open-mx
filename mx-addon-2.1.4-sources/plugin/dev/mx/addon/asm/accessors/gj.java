package dev.mx.addon.asm.accessors;

import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_4048;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/gj.class */
@Mixin({class_1297.class})
public interface gj {
    @Accessor("pos")
    @Mutable
    void setPos(class_243 class_243Var);

    @Accessor("dimensions")
    class_4048 getDimensions();
}
