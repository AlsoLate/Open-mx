package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.R;
import dev.mx.addon.Addon;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/dm.class */
@Mixin({class_9779.class_9781.class})
public class dm {

    @Shadow
    private float field_51958;

    @Shadow
    private float field_51959;

    @Shadow
    private long field_51962;

    @Shadow
    @Final
    private float field_51964;

    @Inject(method = {"beginRenderTick(J)I"}, at = {@At("HEAD")}, cancellable = true)
    private void beginRenderTickHook(long timeMillis, CallbackInfoReturnable cir) {
        R rAg = R.ag();
        Addon.e.b(rAg);
        if (rAg.q()) {
            return;
        }
        float fAh = rAg.aj() ? rAg.ah() : Addon.s.d();
        if (fAh == 1.0f) {
            return;
        }
        this.field_51958 = ((timeMillis - this.field_51962) / this.field_51964) * fAh;
        this.field_51962 = timeMillis;
        this.field_51959 += this.field_51958;
        int i = (int) this.field_51959;
        this.field_51959 -= i;
        cir.setReturnValue(Integer.valueOf(i));
    }
}
