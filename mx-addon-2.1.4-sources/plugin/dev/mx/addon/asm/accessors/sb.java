package dev.mx.addon.asm.accessors;

import java.util.Map;
import net.minecraft.class_2370;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/sb.class */
@Mixin({class_2370.class})
public interface sb {
    @Accessor("valueToEntry")
    Map getValueToEntry();
}
