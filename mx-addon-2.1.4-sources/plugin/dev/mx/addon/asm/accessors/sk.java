package dev.mx.addon.asm.accessors;

import net.minecraft.class_4184;
import net.minecraft.class_757;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/sk.class */
@Mixin({class_757.class})
public interface sk {
    @Invoker("renderHand")
    void IRenderHand(class_4184 class_4184Var, float f, Matrix4f matrix4f);
}
