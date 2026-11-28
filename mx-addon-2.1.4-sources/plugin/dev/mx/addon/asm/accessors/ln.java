package dev.mx.addon.asm.accessors;

import net.minecraft.class_1799;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/ln.class */
@Mixin({class_759.class})
public interface ln {
    @Accessor("equipProgressMainHand")
    float getEquippedProgressMainHand();

    @Accessor("equipProgressMainHand")
    void setEquippedProgressMainHand(float f);

    @Accessor("equipProgressOffHand")
    float getEquippedProgressOffHand();

    @Accessor("equipProgressOffHand")
    void setEquippedProgressOffHand(float f);

    @Accessor("mainHand")
    void setItemStackMainHand(class_1799 class_1799Var);

    @Accessor("offHand")
    void setItemStackOffHand(class_1799 class_1799Var);
}
