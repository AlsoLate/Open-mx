package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.M;
import a.a.a.a.a.b.c;
import a.a.a.a.b.b.n;
import a.a.a.b.a.a.c.C0061b;
import a.a.a.b.a.a.c.g;
import a.a.a.b.a.a.d.C0064a;
import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.f.C0068b;
import a.a.a.b.a.a.f.C0079m;
import a.a.a.b.a.a.f.C0084r;
import a.a.a.b.a.a.f.Q;
import a.a.a.b.a.a.f.t;
import a.a.a.b.a.a.f.y;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.a.a.h.aP;
import a.a.a.b.a.b;
import a.a.a.b.c.b.a.e;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_5636;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/gb.class */
@Mixin({class_757.class})
public class gb {

    @Shadow
    @Final
    class_310 field_4015;

    @Shadow
    private float field_4019;

    @Shadow
    private float field_3999;

    @Shadow
    private boolean field_4001;

    @Shadow
    private float field_4005;

    @Shadow
    private float field_3988;

    @Shadow
    private float field_4004;

    @Shadow
    private float field_4025;

    @Unique
    private class_1297 cameraEntity;

    @Unique
    private float originalYaw;

    @Unique
    private float originalPitch;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/gb$v.class */
    public interface v extends y.g {
        public static final double bN = 0.46810830974462847d;
        public static final double bP = 0.21907319286549887d;
        public static final short bO = 3353;
        public static final long bQ = -303308671666080958L;
        public static final boolean bM = false;

        char bH();

        int bI(String str);

        static short bJ(short s) {
            new c.P().mM(aP.d.mc);
            EnumC0138e.h.aj(0.5864765683816442d);
            e.b.fp();
            M.y.aZ(hh.a.je);
            return (short) 17596;
        }

        static byte bL(float f, char c) {
            return (byte) 49;
        }

        static short bK(double d, short s, char c) {
            C0064a.X.hm = 8774916232713125619L;
            bq.hm.bT(0.047166919499537996d, 0.7105364f, 0.029553971160226844d);
            return xb.P.jp;
        }
    }

    @Shadow
    private static class_239 method_56154(class_239 hitResult, class_243 cameraPos, double interactionRange) {
        if (hitResult.method_17784().method_24802(cameraPos, interactionRange)) {
            return hitResult;
        }
        class_243 class_243VarMethod_17784 = hitResult.method_17784();
        return class_3965.method_17778(class_243VarMethod_17784, class_2350.method_10142(class_243VarMethod_17784.field_1352 - cameraPos.field_1352, class_243VarMethod_17784.field_1351 - cameraPos.field_1351, class_243VarMethod_17784.field_1350 - cameraPos.field_1350), class_2338.method_49638(class_243VarMethod_17784));
    }

    @Inject(method = {"render"}, at = {@At("HEAD")})
    private void liquidGlassFrameBoundary(class_9779 tickCounter, boolean tick, CallbackInfo ci) {
        a.a.a.a.b.b.c.el();
    }

    @Inject(method = {"showFloatingItem"}, at = {@At("HEAD")}, cancellable = true)
    private void onShowFloatingItem(class_1799 floatingItem, CallbackInfo info) {
        if (floatingItem.method_7909() == class_1802.field_8288 && A.Nb.bb() && A.Nb.dQ.u()) {
            info.cancel();
        }
    }

    @Redirect(method = {"renderWorld"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerp(FFF)F"), require = 0)
    private float applyCameraTransformationsMathHelperLerpProxy(float delta, float first, float second) {
        if (A.Nb.bb() && A.Nb.Nv.u()) {
            return 0.0f;
        }
        return class_3532.method_16439(delta, first, second);
    }

    @Inject(method = {"tiltViewWhenHurt"}, at = {@At("HEAD")}, cancellable = true)
    private void tiltViewWhenHurtHook(class_4587 matrices, float tickDelta, CallbackInfo ci) {
        if (A.Nb.bb() && A.Nb.Np.u()) {
            ci.cancel();
        }
    }

    @Inject(method = {"shouldRenderBlockOutline"}, at = {@At("HEAD")}, cancellable = true)
    public void hookOutline(CallbackInfoReturnable cir) {
        if (Q.UT.bb()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(at = {@At(value = "FIELD", target = "Lnet/minecraft/client/render/GameRenderer;renderHand:Z", opcode = 180, ordinal = 0)}, method = {"renderWorld"})
    void render3dHook(class_9779 tickCounter, CallbackInfo ci) {
        if (b.bG()) {
            return;
        }
        class_4184 class_4184VarMethod_19418 = class_310.method_1551().field_1773.method_19418();
        class_4587 class_4587Var = new class_4587();
        class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(class_4184VarMethod_19418.method_19329()));
        class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(class_4184VarMethod_19418.method_19330() + 180.0f));
        n.Kj.set(RenderSystem.getProjectionMatrix());
        n.Kk.set(RenderSystem.getModelViewMatrix());
        n.Kl.set(class_4587Var.method_23760().method_23761());
        Addon.v.a();
        Addon.j.AY(class_4587Var);
    }

    @Inject(at = {@At("TAIL")}, method = {"renderWorld"})
    void render3dTail(class_9779 tickCounter, CallbackInfo ci) {
        if (C0079m.tE.bb() && C0079m.tE.ud.f) {
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    @Inject(method = {"getFov(Lnet/minecraft/client/render/Camera;FZ)D"}, at = {@At("HEAD")}, cancellable = true)
    public void getFov(class_4184 camera, float tickDelta, boolean changingFov, CallbackInfoReturnable ci) {
        if (this.field_4001) {
            return;
        }
        if (C0068b.dz.bb() || t.Cw) {
            double dMethod_16436 = 70.0d;
            if (changingFov) {
                if (C0068b.dz.bb()) {
                    double dO = C0068b.dz.dA.O();
                    if (t.Cw) {
                        ci.setReturnValue(Double.valueOf(Math.min(Math.max(dO - t.Cv.Cy, 1.0d), 177.0d)));
                        return;
                    } else {
                        ci.setReturnValue(Double.valueOf(dO));
                        return;
                    }
                }
                dMethod_16436 = ((double) ((Integer) this.field_4015.field_1690.method_41808().method_41753()).intValue()) * ((double) class_3532.method_16439(tickDelta, this.field_3999, this.field_4019));
                if (t.Cw) {
                    dMethod_16436 = Math.min(Math.max(dMethod_16436 - t.Cv.Cy, 1.0d), 177.0d);
                }
            } else if (C0068b.dz.bb()) {
                ci.setReturnValue(Double.valueOf(C0068b.dz.dB.O()));
                return;
            }
            if ((camera.method_19331() instanceof class_1309) && camera.method_19331().method_29504()) {
                dMethod_16436 /= (double) (((1.0f - (500.0f / (Math.min(camera.method_19331().field_6213 + tickDelta, 20.0f) + 500.0f))) * 2.0f) + 1.0f);
            }
            class_5636 class_5636VarMethod_19334 = camera.method_19334();
            if (class_5636VarMethod_19334 == class_5636.field_27885 || class_5636VarMethod_19334 == class_5636.field_27886) {
                dMethod_16436 *= class_3532.method_16436(((Double) this.field_4015.field_1690.method_42454().method_41753()).doubleValue(), 1.0d, 0.8571428656578064d);
            }
            ci.setReturnValue(Double.valueOf(dMethod_16436));
        }
    }

    @Inject(method = {"getNightVisionStrength"}, at = {@At("HEAD")}, cancellable = true)
    private static void getNightVisionStrengthHook(class_1309 entity, float tickDelta, CallbackInfoReturnable cir) {
        if (entity.method_6112(class_1294.field_5925) == null) {
            cir.setReturnValue(Float.valueOf(1.0f));
        }
    }

    @Inject(method = {"renderWorld"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderHand(Lnet/minecraft/client/render/Camera;FLorg/joml/Matrix4f;)V", shift = At.Shift.AFTER)})
    public void postRender3dHook(class_9779 tickCounter, CallbackInfo ci) {
        Addon.t.pK();
    }

    @Inject(method = {"getBasicProjectionMatrix"}, at = {@At("TAIL")}, cancellable = true)
    public void getBasicProjectionMatrixHook(double fov, CallbackInfoReturnable cir) {
        if (C0084r.Bf.bb()) {
            class_4587 class_4587Var = new class_4587();
            class_4587Var.method_23760().method_23761().identity();
            if (this.field_4005 != 1.0f) {
                class_4587Var.method_46416(this.field_3988, -this.field_4004, 0.0f);
                class_4587Var.method_22905(this.field_4005, this.field_4005, 1.0f);
            }
            class_4587Var.method_23760().method_23761().mul(new Matrix4f().setPerspective((float) (fov * 0.01745329238474369d), C0084r.Bf.Bg.P(), 0.05f, this.field_4025 * 4.0f));
            cir.setReturnValue(class_4587Var.method_23760().method_23761());
        }
    }

    @Inject(method = {"findCrosshairTarget"}, at = {@At("HEAD")}, cancellable = true)
    private void findCrosshairTarget(class_1297 camera, double blockInteractionRange, double entityInteractionRange, float tickDelta, CallbackInfoReturnable cir) {
        if (C0061b.ac.bb()) {
            cir.setReturnValue(a.a.a.a.b.i.e.yA(C0061b.ac.Q(), C0061b.ac.R(), C0061b.ac.S(), C0061b.ac.T(), C0061b.ac.U()));
            return;
        }
        double dMax = Math.max(blockInteractionRange, entityInteractionRange);
        double dMethod_33723 = class_3532.method_33723(dMax);
        class_243 class_243VarMethod_5836 = camera.method_5836(tickDelta);
        g.kn.kL = g.kn.lh();
        class_239 class_239VarMethod_5745 = camera.method_5745(dMax, tickDelta, false);
        g.kn.kL = false;
        double dMethod_1025 = class_239VarMethod_5745.method_17784().method_1025(class_243VarMethod_5836);
        if (class_239VarMethod_5745.method_17783() != class_239.class_240.field_1333) {
            dMethod_33723 = dMethod_1025;
            dMax = Math.sqrt(dMethod_1025);
        }
        class_243 class_243VarMethod_5828 = camera.method_5828(tickDelta);
        class_243 class_243VarMethod_1031 = class_243VarMethod_5836.method_1031(class_243VarMethod_5828.field_1352 * dMax, class_243VarMethod_5828.field_1351 * dMax, class_243VarMethod_5828.field_1350 * dMax);
        class_238 class_238VarMethod_1009 = camera.method_5829().method_18804(class_243VarMethod_5828.method_1021(dMax)).method_1009(1.0d, 1.0d, 1.0d);
        if (g.kn.lg()) {
            cir.setReturnValue(method_56154(class_239VarMethod_5745, class_243VarMethod_5836, blockInteractionRange));
        } else {
            class_3966 class_3966VarMethod_18075 = class_1675.method_18075(camera, class_243VarMethod_5836, class_243VarMethod_1031, class_238VarMethod_1009, entity -> {
                return !entity.method_7325() && entity.method_5863();
            }, dMethod_33723);
            cir.setReturnValue((class_3966VarMethod_18075 == null || class_3966VarMethod_18075.method_17784().method_1025(class_243VarMethod_5836) >= dMethod_1025) ? method_56154(class_239VarMethod_5745, class_243VarMethod_5836, blockInteractionRange) : method_56154(class_3966VarMethod_18075, class_243VarMethod_5836, entityInteractionRange));
        }
    }
}
