package dev.mx.addon.asm.mixins;

import a.a.a.a.b.a;
import a.a.a.b.a.a.b.R;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.class_2561;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_8667;
import net.minecraft.class_9112;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/rm.class */
@Mixin({class_419.class})
public abstract class rm extends class_437 {

    @Shadow
    @Final
    private class_8667 field_44552;

    @Unique
    private class_4185 reconnectBtn;

    @Unique
    private double time;

    @Inject(method = {"init"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/DirectionalLayoutWidget;refreshPositions()V", shift = At.Shift.BEFORE)})
    private void addButtons(CallbackInfo ci) {
        if (R.Ve.Vq != null) {
            this.reconnectBtn = new class_4185.class_7840(class_2561.method_43470(getText()), button -> {
                tryConnecting();
            }).method_46431();
            this.field_44552.method_52736(this.reconnectBtn);
        }
    }

    public void method_25393() {
        if (!R.Ve.IJ() || R.Ve.Vq == null) {
            return;
        }
        if (this.time <= 0.0d) {
            tryConnecting();
            return;
        }
        this.time -= 1.0d;
        if (this.reconnectBtn != null) {
            this.reconnectBtn.method_25355(class_2561.method_43470(getText()));
        }
    }

    @Unique
    private String getText() {
        return R.Ve.IJ() ? "Reconnect" + " " + String.format("(%.1f)", Double.valueOf(this.time / 20.0d)) : "Reconnect";
    }

    @Unique
    private void tryConnecting() {
        Pair pair = R.Ve.Vq;
        class_412.method_36877(new class_442(), a.Bh, (class_639) pair.left(), (class_642) pair.right(), false, (class_9112) null);
    }

    protected rm(class_2561 title) {
        super(title);
        this.time = R.Ve.bA.O() * 20.0d;
    }
}
