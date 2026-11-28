package dev.mx.addon.asm.accessors;

import net.minecraft.class_1011;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/vv.class */
@Mixin({class_1011.class})
public interface vv {
    @Accessor("pointer")
    long getPointer();
}
