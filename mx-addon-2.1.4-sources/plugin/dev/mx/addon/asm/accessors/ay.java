package dev.mx.addon.asm.accessors;

import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/ay.class */
@Mixin({class_630.class_628.class})
public interface ay {
    @Accessor("sides")
    class_630.class_593[] getSides();
}
