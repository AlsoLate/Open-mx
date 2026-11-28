package dev.mx.addon.asm.accessors;

import java.util.List;
import net.minecraft.class_338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/oa.class */
@Mixin({class_338.class})
public interface oa {
    @Accessor("visibleMessages")
    @Mutable
    void setVisibleMessages(List list);

    @Accessor("messages")
    @Mutable
    void setMessages(List list);
}
