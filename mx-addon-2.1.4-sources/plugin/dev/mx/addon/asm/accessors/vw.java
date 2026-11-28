package dev.mx.addon.asm.accessors;

import net.minecraft.class_2868;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/vw.class */
@Mixin({class_2868.class})
public interface vw {
    @Accessor("selectedSlot")
    int getSelectedSlot();
}
