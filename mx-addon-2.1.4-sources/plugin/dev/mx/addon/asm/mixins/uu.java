package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.T;
import a.a.a.a.b.a.t;
import a.a.a.a.b.b.c;
import a.a.a.a.b.b.e;
import a.a.a.a.b.b.n;
import a.a.a.a.b.d.b;
import a.a.a.b.a.a.e.d;
import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.f.x;
import a.a.a.b.a.a.i.C0174o;
import a.a.a.b.a.a.i.R;
import a.a.a.c.a.l;
import dev.mx.addon.Addon;
import dev.mx.addon.compat.HudPalette;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_3486;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/uu.class */
@Mixin({class_329.class})
public abstract class uu {

    @Shadow
    @Final
    private class_310 field_2035;

    @Unique
    final Color minColor = new Color(196, 0, 0);

    @Unique
    final Color maxColor = new Color(0, 227, 0);

    @Shadow
    @Final
    private static class_2960 field_2019;

    @Shadow
    private void method_31977(class_332 context, class_2960 identifier, float alpha) {
    }

    @Inject(method = {"renderPortalOverlay"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderPortalOverlay(class_332 context, float nauseaStrength, CallbackInfo ci) {
        if (A.Nb.bb() && A.Nb.Nu.u()) {
            ci.cancel();
        }
    }

    @Inject(method = {"renderStatusEffectOverlay"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderStatusEffectOverlay(CallbackInfo info) {
        if (A.Nb.bb() && A.Nb.Ng.u()) {
            info.cancel();
        }
    }

    @Redirect(method = {"renderMiscOverlays"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameHud;renderOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;F)V"))
    private void onRenderOverlay(class_329 instance, class_332 context, class_2960 identifier, float alpha) {
        if (A.Nb.bb() && A.Nb.Nt.u() && identifier == field_2019) {
            return;
        }
        method_31977(context, identifier, alpha);
    }

    @Inject(method = {"renderMainHud"}, at = {@At("TAIL")})
    private void onRenderMainHud(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        class_1657 class_1657VarMethod_1737;
        if (C0174o.rV.bb() && C0174o.rV.sh.u() && (class_1657VarMethod_1737 = method_1737()) != null) {
            int iMethod_51421 = (context.method_51421() / 2) + 91;
            int iMethod_51443 = (context.method_51443() - 28) - C0174o.rV.si.Q();
            if (this.field_2035.field_1761.method_2908()) {
                iMethod_51443 -= 16;
            }
            int iMethod_1744 = method_1744(method_1734());
            if (iMethod_1744 == 0) {
                iMethod_51443 -= 10;
            }
            int iMethod_5748 = class_1657VarMethod_1737.method_5748();
            int iMin = Math.min(class_1657VarMethod_1737.method_5669(), iMethod_5748);
            if (class_1657VarMethod_1737.method_5777(class_3486.field_15517) || iMin < iMethod_5748) {
                iMethod_51443 += (method_1733(iMethod_1744) - 1) * 10;
            }
            for (class_1799 class_1799Var : this.field_2035.field_1724.method_31548().field_7548) {
                iMethod_51421 -= 20;
                if (!class_1799Var.method_7960()) {
                    context.method_51448().method_22903();
                    int iZo = b.zo(class_1799Var);
                    class_1799 class_1799VarE = e.e(class_1799Var);
                    context.method_51427(class_1799VarE, iMethod_51421, iMethod_51443);
                    context.method_51431(this.field_2035.field_1772, class_1799VarE, iMethod_51421, iMethod_51443);
                    if (C0174o.rV.sj.u()) {
                        if (C0174o.rV.jZ.u()) {
                            l.b.R(context.method_51448(), iZo + "%", iMethod_51421 + 1, iMethod_51443 - (l.b.aa() / 2.0f), a.a.a.a.b.b.l.a(HudPalette.DURABILITY_LOW, HudPalette.DURABILITY_HIGH, iZo / 100.0f).getRGB(), C0174o.rV.aZ.u());
                        } else {
                            Objects.requireNonNull(this.field_2035.field_1772);
                            n.zJ(context, iZo + "%", iMethod_51421 + 2, iMethod_51443 - 2.25f, a.a.a.a.b.b.l.a(HudPalette.DURABILITY_LOW, HudPalette.DURABILITY_HIGH, iZo / 100.0f).getRGB(), 0.5f, C0174o.rV.aZ.u());
                        }
                    }
                    context.method_51448().method_22909();
                }
            }
        }
    }

    @Shadow
    private int method_1733(int t) {
        return 0;
    }

    @Shadow
    private int method_1744(class_1309 livingEntity) {
        return 0;
    }

    @Shadow
    private class_1657 method_1737() {
        return null;
    }

    @Shadow
    private class_1309 method_1734() {
        return null;
    }

    @Shadow
    public abstract void method_1753(class_332 class_332Var, class_9779 class_9779Var);

    @Inject(at = {@At("HEAD")}, method = {"render"})
    public void renderStart(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        Addon.e.b(T.a(context));
        if (c.em()) {
            c.eo(context, 1.0f, c.en());
        }
    }

    @Inject(method = {"renderHotbar"}, at = {@At("HEAD")}, cancellable = true)
    public void renderHotbarCustom(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        if (d.bS.bb()) {
            ci.cancel();
            d.bU(tickCounter.method_60637(true), context);
        }
    }

    @Inject(method = {"renderExperienceBar"}, at = {@At("HEAD")}, cancellable = true)
    public void renderXpBarCustom(class_332 context, int x, CallbackInfo ci) {
        if (d.bS.bb()) {
            ci.cancel();
            d.bW(x, context.method_51448());
        }
    }

    @Inject(at = {@At("TAIL")}, method = {"render"})
    public void renderHook(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        try {
            Addon.j.AX(context);
        } finally {
            c.ep();
        }
    }

    @Inject(method = {"clear"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud;clear(Z)V")}, cancellable = true)
    private void onClear(CallbackInfo info) {
        if (R.Xp.bb() && R.Xp.XS.u()) {
            info.cancel();
        }
    }

    @ModifyArg(method = {"renderHotbar"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lnet/minecraft/util/Identifier;IIII)V", ordinal = 1), index = 1)
    private int selectedSlotX(int x) {
        return R.Xp.KQ() ? (int) R.mG.a(x, R.Xp.XD.Q(), (t) R.Xp.XE.al()) : x;
    }

    @Inject(method = {"renderCrosshair"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderCrosshairBegin(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        if (x.IZ.bb()) {
            x.IZ.yX(context);
            ci.cancel();
        }
    }
}
