package dev.mx.addon.asm.accessors;

import net.minecraft.class_2815;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/go.class */
@Mixin({class_2815.class})
public interface go {
    @Accessor("syncId")
    int getSyncId();
}
