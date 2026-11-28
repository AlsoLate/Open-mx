package dev.mx.addon.asm.accessors;

import net.minecraft.class_1268;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/qw.class */
@Mixin({class_2885.class})
public interface qw {
    @Accessor("blockHitResult")
    class_3965 getBlockHitResult();

    @Accessor("hand")
    class_1268 getHand();
}
