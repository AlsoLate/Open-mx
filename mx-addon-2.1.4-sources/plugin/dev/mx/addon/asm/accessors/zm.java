package dev.mx.addon.asm.accessors;

import net.minecraft.class_2824;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/zm.class */
@Mixin({class_2824.class})
public interface zm {
    @Accessor("entityId")
    int getEntityId();

    @Accessor("entityId")
    @Mutable
    void setEntityId(int i);
}
