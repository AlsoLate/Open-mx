package dev.mx.addon.asm.accessors;

import net.minecraft.class_1087;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_756;
import net.minecraft.class_918;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/tl.class */
@Mixin({class_918.class})
public interface tl {
    @Accessor("builtinModelItemRenderer")
    class_756 hookGetBuiltinModelItemRenderer();

    @Invoker("renderBakedItemModel")
    void hookRenderBakedItemModel(class_1087 class_1087Var, class_1799 class_1799Var, int i, int i2, class_4587 class_4587Var, class_4588 class_4588Var);
}
