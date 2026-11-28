package dev.mx.addon.asm.accessors;

import net.minecraft.class_1703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/qu.class */
@Mixin({class_1703.class})
public interface qu {
    @Accessor("revision")
    int getRevision();

    @Accessor("revision")
    void setRevision(int i);
}
