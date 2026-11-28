package dev.mx.addon.asm.accessors;

import net.minecraft.class_2371;
import net.minecraft.class_9288;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/nb.class */
@Mixin({class_9288.class})
public interface nb {
    @Accessor
    class_2371 getStacks();
}
