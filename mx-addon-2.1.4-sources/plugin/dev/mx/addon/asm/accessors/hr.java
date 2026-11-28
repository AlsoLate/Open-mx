package dev.mx.addon.asm.accessors;

import net.minecraft.class_310;
import net.minecraft.class_320;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/hr.class */
@Mixin({class_310.class})
public interface hr {
    @Accessor("session")
    @Mutable
    void setSession(class_320 class_320Var);

    @Invoker("doItemUse")
    void invokeDoItemUse();
}
