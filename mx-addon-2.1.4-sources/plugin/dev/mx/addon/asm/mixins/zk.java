package dev.mx.addon.asm.mixins;

import a.a.a.a.b.a;
import a.a.a.b.a.a.b.C;
import a.a.a.b.a.a.h.C0142i;
import dev.mx.addon.Addon;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3936;
import net.minecraft.class_437;
import net.minecraft.class_465;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/zk.class */
@Mixin({class_465.class})
public abstract class zk extends class_437 implements class_3936 {

    @Unique
    private static final class_1799[] ITEMS = new class_1799[27];

    @Shadow
    @Nullable
    protected class_1735 field_2787;

    @Shadow
    protected int field_2776;

    @Shadow
    protected int field_2800;

    protected zk(class_2561 title) {
        super(title);
    }

    @Inject(method = {"mouseClicked"}, at = {@At("HEAD")}, cancellable = true)
    private void mouseClicked(double mouseX, double mouseY, int button, CallbackInfoReturnable cir) {
        if (button == 2 && this.field_2787 != null && !this.field_2787.method_7677().method_7960() && a.Bh.field_1724.field_7512.method_34255().method_7960() && C.Ml.bb()) {
            class_1799 class_1799VarMethod_7677 = this.field_2787.method_7677();
            if (C.BT(class_1799VarMethod_7677) || (class_1799VarMethod_7677.method_7909() == class_1802.field_8466 && Addon.g.hw)) {
                cir.setReturnValue(Boolean.valueOf(C.BV(this.field_2787.method_7677(), ITEMS, false)));
            }
        }
    }

    @Inject(method = {"render"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderHead(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (C0142i.ez != null && C0142i.ez.bb() && C0142i.ez.eQ) {
            ci.cancel();
        }
        if (C0142i.ez != null && C0142i.ez.bb() && C0142i.ez.eQ) {
            ci.cancel();
        }
    }

    @Inject(method = {"render"}, at = {@At("RETURN")})
    private void onRender(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (C.Ml.bb() && C.Ml.Mn.u() && this.field_2787 != null && !this.field_2787.method_7677().method_7960() && this.field_22787.field_1724.field_7498.method_34255().method_7960()) {
            if (C.BT(this.field_2787.method_7677()) || (this.field_2787.method_7677().method_7909() == class_1802.field_8466 && Addon.g.hw)) {
                C.BR(context, mouseX, mouseY, this.field_2787.method_7677());
            }
        }
    }

    @Shadow
    public abstract void method_25420(class_332 class_332Var, int i, int i2, float f);
}
