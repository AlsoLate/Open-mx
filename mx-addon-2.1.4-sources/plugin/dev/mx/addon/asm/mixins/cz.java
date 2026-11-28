package dev.mx.addon.asm.mixins;

import a.a.a.a.b.a;
import a.a.a.b.a.a.g.T;
import a.a.a.b.a.a.g.V;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2560;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/cz.class */
@Mixin({class_2560.class})
public class cz {
    @Inject(at = {@At("HEAD")}, method = {"onEntityCollision"}, cancellable = true)
    private void onGetVelocityMultiplier(class_2680 state, class_1937 world, class_2338 pos, class_1297 entity, CallbackInfo ci) {
        if (V.Ku.bb()) {
            if (a.Bh.field_1690.field_1832.method_1434() || !V.Ku.Dh.u()) {
                if (V.Ku.j.aq(T.jk)) {
                    ci.cancel();
                    entity.method_38785();
                } else if (V.Ku.j.aq(T.jj)) {
                    ci.cancel();
                    entity.method_5844(state, new class_243(V.Ku.Kw.O() / 100.0d, V.Ku.Kx.O() / 100.0d, V.Ku.Kw.O() / 100.0d));
                }
            }
        }
    }
}
