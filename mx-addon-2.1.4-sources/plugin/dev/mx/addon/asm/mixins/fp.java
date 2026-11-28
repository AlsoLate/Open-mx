package dev.mx.addon.asm.mixins;

import a.a.a.a.b.a;
import a.a.a.b.a.a.b.N;
import a.a.a.b.a.a.i.K;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_355;
import net.minecraft.class_4587;
import net.minecraft.class_640;
import net.minecraft.class_7532;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/fp.class */
@Mixin({class_355.class})
public abstract class fp {

    @Shadow
    @Final
    private static Comparator field_2156;
    private int mxLastColumns = 1;

    @Shadow
    protected abstract List method_48213();

    @Inject(method = {"collectPlayerEntries"}, at = {@At("HEAD")}, cancellable = true)
    private void collectPlayerEntriesHook(CallbackInfoReturnable cir) {
        if (N.Tv.bb()) {
            cir.setReturnValue(a.Bh.field_1724.field_3944.method_45732().stream().sorted(field_2156).limit(N.Tv.lh.Q()).toList());
        }
    }

    @Inject(method = {"getPlayerName"}, at = {@At("RETURN")}, cancellable = true)
    private void mxUserPlayerName(class_640 entry, CallbackInfoReturnable cir) {
        class_2561 class_2561Var = (class_2561) cir.getReturnValue();
        if (class_2561Var == null || entry == null || K.Rv == null) {
            return;
        }
        String strGk = K.Rv.Gk(entry.method_2966().getName());
        if (strGk.isEmpty()) {
            return;
        }
        cir.setReturnValue(class_2561.method_43470(strGk).method_10852(class_2561Var));
    }

    @Inject(method = {"render"}, at = {@At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I", shift = At.Shift.BEFORE)})
    private void hookRender(CallbackInfo ci, @Local(ordinal = 5) LocalIntRef o, @Local(ordinal = 6) LocalIntRef p) {
        int size = method_48213().size();
        int i = 1;
        while (true) {
            int i2 = ((size + i) - 1) / i;
            if (i2 <= N.Tv.Tw.Q()) {
                o.set(i2);
                p.set(i);
                this.mxLastColumns = Math.max(1, i);
                return;
            }
            i++;
        }
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"))
    private int redirectLayoutWidth(int a2, int b) {
        int iMin = Math.min(a2, b);
        if (N.Tv == null || !N.Tv.bb()) {
            return iMin;
        }
        int i = this.mxLastColumns;
        if (i <= 0) {
            return iMin;
        }
        int i2 = iMin / i;
        int iQ = ((b / i) - 13) + N.Tv.Tx.Q() + mxPingTextReserve();
        int i3 = a2 / i;
        if (iQ > i3) {
            iQ = i3;
        }
        if (iQ < 1) {
            iQ = 1;
        }
        return iQ * i;
    }

    private int mxPingTextReserve() {
        if (N.Tv == null || !N.Tv.bb() || !N.Tv.TB.u()) {
            return 0;
        }
        class_327 class_327Var = a.Bh != null ? a.Bh.field_1772 : null;
        if (class_327Var == null) {
            return 0;
        }
        return class_327Var.method_1727("9999ms") + 5;
    }

    @ModifyConstant(method = {"render"}, slice = {@Slice(from = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"))}, constant = {@Constant(intValue = 9, ordinal = 3)})
    private int modifyRowHeight(int original) {
        return (N.Tv == null || !N.Tv.bb()) ? original : N.Tv.Ty.Q();
    }

    @ModifyConstant(method = {"render"}, slice = {@Slice(from = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"))}, constant = {@Constant(intValue = 8, ordinal = 0)})
    private int modifyEntryBoxHeight(int original) {
        return mxEntryHeight(original);
    }

    @ModifyConstant(method = {"render"}, slice = {@Slice(from = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"))}, constant = {@Constant(intValue = 8, ordinal = 1)})
    private int modifyAvatarSize(int original) {
        return mxEntryHeight(original);
    }

    private int mxEntryHeight(int original) {
        return (N.Tv == null || !N.Tv.bb()) ? original : Math.max(4, Math.round(original * (N.Tv.Ty.Q() / 9.0f)));
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_7532;method_44445(Lnet/minecraft/class_332;Lnet/minecraft/class_2960;IIIZZ)V"))
    private void redirectSkinHead(class_332 context, class_2960 texture, int x, int y, int size, boolean hatVisible, boolean flip) {
        if (N.Tv == null || !N.Tv.bb() || !N.Tv.Tz.u()) {
            class_7532.method_44445(context, texture, x, y, size, hatVisible, flip);
            return;
        }
        float fO = (float) N.Tv.TA.O();
        if (fO <= 1.0f) {
            class_7532.method_44445(context, texture, x, y, size, true, flip);
            return;
        }
        float f = x + (size / 2.0f);
        float f2 = y + (size / 2.0f);
        class_4587 class_4587VarMethod_51448 = context.method_51448();
        class_4587VarMethod_51448.method_22903();
        class_4587VarMethod_51448.method_46416(f, f2, 0.0f);
        class_4587VarMethod_51448.method_22905(fO, fO, 1.0f);
        class_4587VarMethod_51448.method_46416(-f, -f2, 0.0f);
        class_7532.method_44445(context, texture, x, y, size, true, flip);
        class_4587VarMethod_51448.method_22909();
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_355;method_1923(Lnet/minecraft/class_332;IIILnet/minecraft/class_640;)V"))
    private void redirectLatencyIcon(class_355 self, class_332 context, int width, int x, int y, class_640 entry) {
        int i;
        if (N.Tv == null || !N.Tv.bb() || !N.Tv.TB.u() || entry == null) {
            method_1923(context, width, x, y, entry);
            return;
        }
        int iMethod_2959 = entry.method_2959();
        if (iMethod_2959 < 0) {
            method_1923(context, width, x, y, entry);
            return;
        }
        String str = iMethod_2959 + "ms";
        class_327 class_327Var = a.Bh.field_1772;
        int iMethod_1727 = (((x - 9) + width) - class_327Var.method_1727(str)) - 2;
        int i2 = x + 2;
        if (iMethod_1727 < i2) {
            iMethod_1727 = i2;
        }
        if (iMethod_2959 < 150) {
            i = -11141291;
        } else if (iMethod_2959 < 300) {
            i = -171;
        } else {
            i = iMethod_2959 < 600 ? -22016 : -43691;
        }
        context.method_25303(class_327Var, str, iMethod_1727, y, i);
    }

    @Shadow
    protected abstract void method_1923(class_332 class_332Var, int i, int i2, int i3, class_640 class_640Var);
}
