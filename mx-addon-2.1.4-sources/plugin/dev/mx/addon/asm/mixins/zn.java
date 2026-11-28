package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.g.B;
import net.minecraft.class_1299;
import net.minecraft.class_1429;
import net.minecraft.class_1496;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/zn.class */
@Mixin({class_1496.class})
public abstract class zn extends class_1429 {
    protected zn(class_1299 entityType, class_1937 world) {
        super(entityType, world);
    }

    @Inject(method = {"isSaddled"}, at = {@At("HEAD")}, cancellable = true)
    public void onIsSaddled(CallbackInfoReturnable cir) {
        if (B.Ax.bb()) {
            cir.setReturnValue(true);
        }
    }
}
