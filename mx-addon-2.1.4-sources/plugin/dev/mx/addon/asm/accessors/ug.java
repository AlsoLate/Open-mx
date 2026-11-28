package dev.mx.addon.asm.accessors;

import net.minecraft.class_1268;
import net.minecraft.class_2886;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/ug.class */
@Mixin({class_2886.class})
public interface ug {
    @Accessor("hand")
    class_1268 getHand();
}
