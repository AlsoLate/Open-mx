package dev.mx.addon.asm.accessors;

import net.minecraft.class_1496;
import net.minecraft.class_1724;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/ht.class */
@Mixin({class_1724.class})
public interface ht {
    @Accessor("entity")
    class_1496 getEntity();
}
