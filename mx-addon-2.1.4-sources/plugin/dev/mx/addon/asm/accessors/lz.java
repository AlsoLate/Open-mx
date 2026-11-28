package dev.mx.addon.asm.accessors;

import net.minecraft.class_1309;
import net.minecraft.class_1671;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/lz.class */
@Mixin({class_1671.class})
public interface lz {
    @Accessor("shooter")
    class_1309 getShooter();

    @Invoker("wasShotByEntity")
    boolean hookWasShotByEntity();

    @Invoker("explodeAndRemove")
    void hookExplodeAndRemove();
}
