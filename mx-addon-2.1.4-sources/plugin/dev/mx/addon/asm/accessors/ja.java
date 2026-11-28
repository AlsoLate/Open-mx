package dev.mx.addon.asm.accessors;

import java.util.List;
import java.util.Map;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/ja.class */
@Mixin({class_630.class})
public interface ja {
    @Accessor("cuboids")
    List getCuboids();

    @Accessor("children")
    Map getChildren();
}
