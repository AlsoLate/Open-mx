package dev.mx.addon.asm.accessors;

import net.minecraft.class_276;
import net.minecraft.class_283;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/ke.class */
@Mixin({class_283.class})
public interface ke {
    @Accessor("input")
    @Mutable
    void setInput(class_276 class_276Var);

    @Accessor("output")
    @Mutable
    void setOutput(class_276 class_276Var);
}
