package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.E;
import a.a.a.a.a.a.O;
import a.a.a.a.a.a.X;
import a.a.a.a.a.a.ae;
import a.a.a.a.a.b;
import a.a.a.a.b.b.c;
import a.a.a.a.b.b.f;
import a.a.a.a.b.c.e;
import a.a.a.a.b.i.d;
import a.a.a.b.a.a.c.g;
import a.a.a.b.a.a.c.k;
import a.a.a.b.a.a.h.C0122aj;
import a.a.a.b.a.a.i.R;
import a.a.a.c.a.EnumC0181d;
import a.a.a.c.a.G;
import a.a.a.c.a.l;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import net.minecraft.class_1041;
import net.minecraft.class_1132;
import net.minecraft.class_1268;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4093;
import net.minecraft.class_412;
import net.minecraft.class_434;
import net.minecraft.class_435;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_4587;
import net.minecraft.class_542;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_702;
import net.minecraft.class_746;
import org.bytedeco.ffmpeg.global.avcodec;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/mn.class */
@Mixin({class_310.class})
public abstract class mn extends class_4093 {

    @Shadow
    @Final
    public class_329 field_1705;

    @Shadow
    public int field_1771;

    @Shadow
    public class_746 field_1724;

    @Shadow
    public class_239 field_1765;

    @Shadow
    public class_636 field_1761;

    @Shadow
    @Final
    public class_702 field_1713;

    @Shadow
    public class_638 field_1687;

    @Shadow
    private class_1132 field_1766;

    @Shadow
    public class_437 field_1755;

    @Shadow
    @Final
    private class_1041 field_1704;

    @Unique
    private static long MXStartTs = 0;

    public mn(String string) {
        super(string);
    }

    @Inject(method = {"onResolutionChanged"}, at = {@At("TAIL")})
    private void captureResize(CallbackInfo ci) {
        Addon.e.b(new X(this.field_1704));
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;limitDisplayFPS(I)V"), require = 0)
    public void fpsHook(int fps) {
        if (R.Xp.Xt.u()) {
            return;
        }
        RenderSystem.limitDisplayFPS(fps);
    }

    @Inject(method = {"<init>"}, at = {@At("TAIL")})
    void postWindowInit(class_542 args, CallbackInfo ci) {
        l.c();
        try {
            e.b(8.0f);
            e.f = e.c("calibri", 1, 11.0f);
        } catch (Exception e) {
            e.printStackTrace();
        }
        MXStartTs = System.currentTimeMillis();
    }

    @Inject(method = {"setScreen"}, at = {@At("HEAD")}, cancellable = true)
    private void onSetScreen(class_437 screen, CallbackInfo info) {
        O oAd = O.ad(screen);
        Addon.e.b(oAd);
        if (oAd.q()) {
            info.cancel();
        }
    }

    @Inject(method = {"render"}, at = {@At("TAIL")})
    private void mxMagentaOverlay(CallbackInfo ci) {
        class_437 class_437Var = this.field_1755;
        if (class_437Var == null) {
            return;
        }
        boolean z = class_437Var instanceof class_442;
        boolean z2 = (class_437Var instanceof class_435) || (class_437Var instanceof class_434) || (class_437Var instanceof class_412);
        if ((!z && !z2) || Addon.t.pR()) {
            return;
        }
        float fMethod_4486 = this.field_1704.method_4486();
        float fMethod_4502 = this.field_1704.method_4502();
        float fCurrentTimeMillis = (System.currentTimeMillis() % 100000) / 1000.0f;
        ManagedShaderEffect managedShaderEffectPM = Addon.t.pM(EnumC0181d.aW);
        managedShaderEffectPM.setUniformValue("alpha2", 0.85f);
        managedShaderEffectPM.setUniformValue("rgb", 0.78f, 0.05f, 0.59f);
        managedShaderEffectPM.setUniformValue("rgb1", 0.56f, 0.06f, 0.68f);
        managedShaderEffectPM.setUniformValue("rgb2", 0.93f, 0.12f, 0.63f);
        managedShaderEffectPM.setUniformValue("rgb3", 0.64f, 0.0f, 0.64f);
        managedShaderEffectPM.setUniformValue("step", 180.0f);
        managedShaderEffectPM.setUniformValue("radius", 2.0f);
        managedShaderEffectPM.setUniformValue("quality", 1.0f);
        managedShaderEffectPM.setUniformValue("divider", 150.0f);
        managedShaderEffectPM.setUniformValue("maxSample", 10.0f);
        managedShaderEffectPM.setUniformValue("resolution", fMethod_4486, fMethod_4502);
        managedShaderEffectPM.setUniformValue("time", fCurrentTimeMillis * 300.0f);
        managedShaderEffectPM.render(((class_310) this).method_60646().method_60637(true));
        class_4587 class_4587Var = new class_4587();
        float fMethod_4487 = this.field_1704.method_4486();
        float fMethod_4503 = this.field_1704.method_4502();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - MXStartTs;
        if (j < 2400) {
            float fMax = Math.max(0.0f, Math.min(1.0f, j / 2400.0f));
            int iSin = (int) (180.0d * Math.sin(((double) fMax) * 3.141592653589793d));
            c.dD(class_4587Var, 0.0f, 0.0f, fMethod_4487, fMethod_4503, new Color(28, 60, 110, iSin), new Color(190, 50, 160, iSin));
            float fMin = Math.min(fMethod_4487, fMethod_4503) * (0.12f + (0.18f * fMax));
            c.dO(class_4587Var, fMethod_4487 / 2.0f, fMethod_4503 / 2.0f, fMin, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (70.0f * fMax)), 80);
            c.dO(class_4587Var, fMethod_4487 / 2.0f, fMethod_4503 / 2.0f, fMin * 1.2f, new Color(120, 220, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (50.0f * fMax)), 80);
            return;
        }
        float f = (jCurrentTimeMillis % 6000) / 6000.0f;
        float fTan = ((float) Math.tan(0.523599f)) * fMethod_4503;
        float f2 = -fMethod_4503;
        float f3 = f * 28.0f * 5.2f;
        int rgb = new Color(avcodec.AV_CODEC_ID_GDV, 60, 170, 64).getRGB();
        int rgb2 = new Color(160, 40, 130, 48).getRGB();
        int rgb3 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 42).getRGB();
        float f4 = f2;
        while (true) {
            float f5 = f4;
            if (f5 >= fMethod_4487) {
                break;
            }
            float f6 = f5 + f3;
            c.dF(class_4587Var, f6, 0.0f, f6 + fTan, fMethod_4503, rgb);
            c.dO(class_4587Var, f6 + (fTan * 0.25f), fMethod_4503 * 0.25f, 2.5f, new Color(rgb3, true), 32);
            f4 = f5 + 28.0f;
        }
        float f7 = f2;
        float f8 = 28.0f / 2.0f;
        while (true) {
            float f9 = f7 + f8;
            if (f9 >= fMethod_4487) {
                return;
            }
            float f10 = f9 + (f3 * 0.85f);
            c.dF(class_4587Var, f10, 0.0f, f10 + fTan, fMethod_4503, rgb2);
            c.dO(class_4587Var, f10 + (fTan * 0.65f), fMethod_4503 * 0.6f, 2.0f, new Color(rgb3, true), 28);
            f7 = f9;
            f8 = 28.0f;
        }
    }

    @Inject(method = {"doAttack"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/util/hit/HitResult;getType()Lnet/minecraft/util/hit/HitResult$Type;", shift = At.Shift.BEFORE)})
    public void onAttack(CallbackInfoReturnable cir) {
        Addon.e.b(E.S());
    }

    @Inject(method = {"doAttack"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;swingHand(Lnet/minecraft/util/Hand;)V", shift = At.Shift.AFTER)})
    public void onAttackPost(CallbackInfoReturnable cir) {
        Addon.e.b(E.T());
    }

    @Inject(method = {"doAttack"}, at = {@At("HEAD")}, cancellable = true)
    public void doAttackSpearJab(CallbackInfoReturnable cir) {
        if (this.field_1724 == null || !d.a(this.field_1724.method_6047())) {
            return;
        }
        cir.setReturnValue(false);
        k.tx();
        this.field_1724.method_6104(class_1268.field_5808);
    }

    @Inject(method = {"doAttack"}, at = {@At("HEAD")}, cancellable = true)
    public void doAttackHook(CallbackInfoReturnable cir) {
        E e = new E();
        Addon.e.b(e);
        if (e.q()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = {"doAttack"}, at = {@At("HEAD")}, cancellable = true)
    public void friendlyDoAttack(CallbackInfoReturnable cir) {
        class_3966 class_3966Var = this.field_1765;
        if ((class_3966Var instanceof class_3966) && a.a.a.a.b.g.c.a(class_3966Var.method_17782())) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = {"doItemUse"}, at = {@At("HEAD")}, cancellable = true)
    private void onDoItemUse(CallbackInfo ci) {
        if (this.field_1724 == null || !d.a(this.field_1724.method_6047())) {
            return;
        }
        if (C0122aj.Bo()) {
            ci.cancel();
            if (C0122aj.Bp()) {
                this.field_1761.method_2919(this.field_1724, class_1268.field_5808);
                return;
            }
            return;
        }
        if (this.field_1765 == null || this.field_1765.method_17783() != class_239.class_240.field_1332) {
            return;
        }
        ci.cancel();
        this.field_1761.method_2919(this.field_1724, class_1268.field_5808);
    }

    @Inject(method = {"disconnect(Lnet/minecraft/client/gui/screen/Screen;)V"}, at = {@At("HEAD")})
    private void onDisconnect(class_437 screen, CallbackInfo info) {
        Addon.e.b(ae.f17a);
        if (Addon.j != null) {
            Addon.j.bt();
        }
    }

    @Inject(method = {"disconnect(Lnet/minecraft/client/gui/screen/Screen;)V"}, at = {@At("HEAD")})
    private void clearTitleMixin(class_437 screen, CallbackInfo info) {
        if (R.Xp.Xs.u()) {
            this.field_1705.method_34003();
            this.field_1705.method_1742();
        }
    }

    @Inject(method = {"handleBlockBreaking"}, at = {@At("HEAD")}, cancellable = true)
    private void handleBlockBreaking(boolean breaking, CallbackInfo ci) {
        if (this.field_1771 <= 0 && this.field_1724.method_6115() && g.kn.lf()) {
            if (breaking && this.field_1765 != null && this.field_1765.method_17783() == class_239.class_240.field_1332) {
                class_3965 class_3965Var = this.field_1765;
                class_2338 class_2338VarMethod_17777 = class_3965Var.method_17777();
                if (!this.field_1687.method_8320(class_2338VarMethod_17777).method_26215()) {
                    class_636 class_636Var = this.field_1761;
                    class_2350 class_2350VarMethod_17780 = class_3965Var.method_17780();
                    if (class_636Var.method_2902(class_2338VarMethod_17777, class_2350VarMethod_17780)) {
                        this.field_1713.method_3054(class_2338VarMethod_17777, class_2350VarMethod_17780);
                        this.field_1724.method_6104(class_1268.field_5808);
                    }
                }
            } else {
                this.field_1761.method_2925();
            }
            ci.cancel();
        }
    }

    @Inject(at = {@At("HEAD")}, method = {"tick()V"})
    public void tickHead(CallbackInfo info) {
        try {
            Addon.e.b(C0025v.G(b.ev));
        } catch (Exception e) {
            e.printStackTrace();
            if (R.Xp.sZ.u()) {
                G.bm("§4An error has occurred (MinecraftClient.tick() [HEAD]) Message: [" + e.getMessage() + "]");
            }
        }
    }

    @Inject(at = {@At("TAIL")}, method = {"tick()V"})
    public void tickTail(CallbackInfo info) {
        try {
            Addon.e.b(C0025v.G(b.ew));
        } catch (Exception e) {
            e.printStackTrace();
            if (R.Xp.sZ.u()) {
                G.bm("§4An error has occurred (MinecraftClient.tick() [TAIL]) Message: [" + e.getMessage() + "]");
            }
        }
    }

    @Overwrite
    private String method_24287() {
        return f.a((class_310) this);
    }

    @Shadow
    public class_634 method_1562() {
        return null;
    }

    @Shadow
    public class_642 method_1558() {
        return null;
    }

    public /* bridge */ /* synthetic */ void method_16901(Object obj) {
        super.method_18858((Runnable) obj);
    }
}
