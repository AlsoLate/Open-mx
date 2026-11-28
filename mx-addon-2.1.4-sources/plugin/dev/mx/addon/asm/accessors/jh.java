package dev.mx.addon.asm.accessors;

import net.minecraft.class_6374;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/jh.class */
@Mixin({class_6374.class})
public interface jh {
    @Accessor("parameter")
    int getParameter();
}
