package dev.mx.addon.asm.mixins;

import a.a.a.a.b.b.f;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import okhttp3.HttpUrl;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/qa.class */
@Mixin({class_1041.class})
public abstract class qa {

    @Shadow
    @Final
    private long field_5187;

    @Overwrite
    public void method_24286(String title) {
        String strA = f.a(class_310.method_1551());
        GLFW.glfwSetWindowTitle(this.field_5187, strA == null ? HttpUrl.FRAGMENT_ENCODE_SET : strA);
    }
}
