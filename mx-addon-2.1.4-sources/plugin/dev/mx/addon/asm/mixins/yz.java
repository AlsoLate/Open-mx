package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.g.C0099n;
import java.util.Iterator;
import net.minecraft.class_3609;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/yz.class */
@Mixin({class_3609.class})
public class yz {
    @Redirect(method = {"getVelocity"}, at = @At(value = "INVOKE", target = "Ljava/util/Iterator;hasNext()Z", ordinal = 0), require = 0)
    private boolean getVelocity_hasNext(Iterator var9) {
        if (C0099n.jE.bb() && C0099n.jE.jR.u()) {
            return false;
        }
        return var9.hasNext();
    }
}
