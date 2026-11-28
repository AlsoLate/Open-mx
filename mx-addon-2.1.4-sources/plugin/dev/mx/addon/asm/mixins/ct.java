package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.R;
import a.a.a.b.c.a.a;
import a.a.a.b.c.a.c;
import java.awt.Color;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_364;
import net.minecraft.class_437;
import net.minecraft.class_8030;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ct.class */
@Mixin({class_437.class})
public class ct {

    @Shadow
    public int field_22789;

    @Shadow
    public int field_22790;

    @Shadow
    protected class_310 field_22787;

    @Inject(method = {"renderBackground"}, at = {@At("HEAD")}, cancellable = true)
    public void renderInGameBackgroundHook(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ci.cancel();
        if (this.field_22787.field_1687 != null) {
            if (R.Xp.XF.u()) {
                method_57735(context);
            }
            if (this.field_22787.field_1687 == null || !C0170k.lH().mA.f) {
                return;
            }
            context.method_25296(0, 0, this.field_22789, this.field_22790, C0170k.lH().mA.a().getRGB(), C0170k.lH().mB.a().getRGB());
            return;
        }
        a aVarA = a.a("submenu");
        if (!aVarA.g() && !aVarA.h() && !aVarA.i()) {
            aVarA.b("/assets/mx-addon/videos/submenu.mp4");
        }
        if (aVarA.i() || !(aVarA.g() || aVarA.h())) {
            c cVarA = c.a();
            cVarA.b();
            cVarA.c(0);
        } else {
            aVarA.d(context, this.field_22789, this.field_22790);
        }
        a.a.a.a.b.b.c.dD(context.method_51448(), 0.0f, 0.0f, this.field_22789, this.field_22790, new Color(0, 0, 0, 80), new Color(0, 0, 0, 40));
    }

    @Shadow
    protected void method_57728(class_332 context, float delta) {
    }

    @Shadow
    protected void method_57735(class_332 context) {
    }

    @Shadow
    public void method_25419() {
    }

    @Shadow
    public class_8030 method_48202() {
        return null;
    }

    @Shadow
    protected class_364 method_37063(class_364 drawableElement) {
        return null;
    }
}
