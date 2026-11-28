package dev.mx.addon.asm.accessors;

import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/oj.class */
@Mixin({class_1309.class})
public interface oj {
    @Accessor("lastAttackedTicks")
    int getLastAttackedTicks();

    @Accessor("jumpingCooldown")
    int getLastJumpCooldown();

    @Accessor("jumpingCooldown")
    void setLastJumpCooldown(int i);

    @Accessor("leaningPitch")
    float getLeaningPitch();

    @Accessor("leaningPitch")
    void setLeaningPitch(float f);

    @Accessor("lastLeaningPitch")
    void setLastLeaningPitch(float f);
}
