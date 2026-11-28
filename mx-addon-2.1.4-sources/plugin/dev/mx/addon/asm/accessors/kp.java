package dev.mx.addon.asm.accessors;

import java.util.List;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/kp.class */
@Mixin({class_437.class})
public interface kp {
    @Accessor("drawables")
    List getDrawables();
}
