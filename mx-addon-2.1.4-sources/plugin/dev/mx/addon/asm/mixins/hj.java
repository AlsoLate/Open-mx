package dev.mx.addon.asm.mixins;

import a.a.a.a.c.b;
import a.a.a.b.a.a.h.C0142i;
import dev.mx.addon.Addon;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/hj.class */
@Mixin({class_312.class})
public class hj implements b {

    @Shadow
    private boolean field_1783;

    @Shadow
    @Final
    private class_310 field_1779;

    @Shadow
    private double field_1795;

    @Shadow
    private double field_1794;

    @Inject(method = {"onMouseButton"}, at = {@At("HEAD")})
    private void onMouse(long window, int button, int action, int mods, CallbackInfo ci) {
        int i = -(button + 2);
        if (action == 1) {
            Addon.j.ok(i);
        }
        if (action == 0) {
            Addon.j.AV(i);
        }
    }

    @Override // a.a.a.a.c.b
    public void mxClient$lock() {
        if (!this.field_1779.method_1569() || this.field_1783) {
            return;
        }
        if (!class_310.field_1703) {
            class_304.method_1424();
        }
        this.field_1783 = true;
        this.field_1795 = ((double) this.field_1779.method_22683().method_4480()) / 2.0d;
        this.field_1794 = ((double) this.field_1779.method_22683().method_4507()) / 2.0d;
        class_3675.method_15984(this.field_1779.method_22683().method_4490(), 212995, this.field_1795, this.field_1794);
    }

    private static boolean lalaSilent() {
        C0142i c0142i = C0142i.ez;
        return c0142i != null && c0142i.bb() && c0142i.eQ;
    }

    @Inject(method = {"onCursorPos"}, at = {@At("HEAD")})
    private void mxClient$keepCursorLocked(long window, double mouseX, double mouseY, CallbackInfo ci) {
        if (((C0142i.ez != null && C0142i.ez.bb() && C0142i.ez.eQ) || lalaSilent()) && this.field_1779.field_1724 != null && this.field_1779.method_1569() && !this.field_1783) {
            this.field_1783 = true;
            this.field_1795 = ((double) this.field_1779.method_22683().method_4480()) / 2.0d;
            this.field_1794 = ((double) this.field_1779.method_22683().method_4507()) / 2.0d;
            class_3675.method_15984(this.field_1779.method_22683().method_4490(), 212995, this.field_1795, this.field_1794);
        }
    }

    @Inject(method = {"unlockCursor"}, at = {@At("HEAD")}, cancellable = true)
    private void mxClient$blockUnlockCursor(CallbackInfo ci) {
        if ((C0142i.ez != null && C0142i.ez.bb() && C0142i.ez.eQ) || lalaSilent()) {
            if (!this.field_1783 && this.field_1779.method_1569()) {
                this.field_1783 = true;
                this.field_1795 = ((double) this.field_1779.method_22683().method_4480()) / 2.0d;
                this.field_1794 = ((double) this.field_1779.method_22683().method_4507()) / 2.0d;
                class_3675.method_15984(this.field_1779.method_22683().method_4490(), 212995, this.field_1795, this.field_1794);
            }
            ci.cancel();
        }
    }
}
