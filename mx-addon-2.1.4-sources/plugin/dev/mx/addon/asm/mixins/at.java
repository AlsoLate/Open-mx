package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.f.y;
import java.awt.Color;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_2874;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_765;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/at.class */
@Mixin({class_765.class})
public class at {

    @Shadow
    @Final
    private class_1043 field_4138;

    @Shadow
    @Final
    private class_1011 field_4133;

    @Shadow
    private boolean field_4135;

    @Shadow
    private float field_21528;

    @Shadow
    @Final
    private class_757 field_4134;

    @Shadow
    @Final
    private class_310 field_4137;

    @Shadow
    private static void method_46557(Vector3f vec) {
        vec.set(class_3532.method_15363(vec.x, 0.0f, 1.0f), class_3532.method_15363(vec.y, 0.0f, 1.0f), class_3532.method_15363(vec.z, 0.0f, 1.0f));
    }

    @Shadow
    public static float method_23284(class_2874 type, int lightLevel) {
        float f = lightLevel / 15.0f;
        return class_3532.method_16439(type.comp_656(), f / (4.0f - (3.0f * f)), 1.0f);
    }

    @Redirect(method = {"update"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z", ordinal = 0, remap = false), require = 0)
    private boolean nightVisionHook(class_746 instance, class_6880 registryEntry) {
        if (y.JC.bb() && y.JC.JN.u()) {
            return true;
        }
        return instance.method_6059(registryEntry);
    }

    @Inject(method = {"update"}, at = {@At("HEAD")}, cancellable = true)
    public void updateHook(float delta, CallbackInfo ci) {
        if (y.JC.bb()) {
            if (y.JC.JE.f || y.JC.JP.u()) {
                ci.cancel();
                if (this.field_4135) {
                    this.field_4137.method_16011().method_15396("lightTex");
                    this.field_4135 = false;
                    class_638 class_638Var = this.field_4137.field_1687;
                    if (class_638Var != null) {
                        float fMethod_23783 = class_638Var.method_23783(1.0f);
                        float f = class_638Var.method_23789() > 0 ? 1.0f : (fMethod_23783 * 0.95f) + 0.05f;
                        float fFloatValue = ((Double) this.field_4137.field_1690.method_42472().method_41753()).floatValue();
                        float fMethod_42597 = method_42597(delta) * fFloatValue;
                        float fMethod_42596 = method_42596(this.field_4137.field_1724, fMethod_42597, delta) * fFloatValue;
                        Vector3f vector3fLerp = new Vector3f(fMethod_23783, fMethod_23783, 1.0f).lerp(new Vector3f(1.0f, 1.0f, 1.0f), 0.35f);
                        float f2 = this.field_21528 + 1.5f;
                        Vector3f vector3f = new Vector3f();
                        for (int i = 0; i < 16; i++) {
                            for (int i2 = 0; i2 < 16; i2++) {
                                int iQ = y.JC.JP.u() ? y.JC.JQ.Q() : i2;
                                float fMethod_23284 = method_23284(class_638Var.method_8597(), i) * f;
                                float fMethod_23285 = method_23284(class_638Var.method_8597(), iQ) * f2;
                                vector3f.set(fMethod_23285, fMethod_23285 * ((((fMethod_23285 * 0.6f) + 0.4f) * 0.6f) + 0.4f), fMethod_23285 * ((fMethod_23285 * fMethod_23285 * 0.6f) + 0.4f));
                                boolean zMethod_28114 = class_638Var.method_28103().method_28114();
                                if (zMethod_28114) {
                                    vector3f.lerp(new Vector3f(0.99f, 1.12f, 1.0f), 0.25f);
                                    method_46557(vector3f);
                                } else {
                                    vector3f.add(new Vector3f(vector3fLerp).mul(fMethod_23284));
                                    vector3f.lerp(new Vector3f(0.75f, 0.75f, 0.75f), 0.04f);
                                    if (this.field_4134.method_3195(delta) > 0.0f) {
                                        vector3f.lerp(new Vector3f(vector3f).mul(0.7f, 0.6f, 0.6f), this.field_4134.method_3195(delta));
                                    }
                                }
                                if (Math.max(vector3f.x(), Math.max(vector3f.y(), vector3f.z())) >= 1.0f || !y.JC.JE.f) {
                                    if (!zMethod_28114) {
                                        if (fMethod_42596 > 0.0f) {
                                            vector3f.add(-fMethod_42596, -fMethod_42596, -fMethod_42596);
                                        }
                                        method_46557(vector3f);
                                    }
                                    vector3f.lerp(new Vector3f(method_23795(vector3f.x), method_23795(vector3f.y), method_23795(vector3f.z)), Math.max(0.0f, ((Double) this.field_4137.field_1690.method_42473().method_41753()).floatValue() - fMethod_42597));
                                    vector3f.lerp(new Vector3f(0.75f, 0.75f, 0.75f), 0.04f);
                                    method_46557(vector3f);
                                    vector3f.mul(255.0f);
                                    this.field_4133.method_4305(i2, i, (-16777216) | (((int) vector3f.z()) << 16) | (((int) vector3f.y()) << 8) | ((int) vector3f.x()));
                                } else {
                                    this.field_4133.method_4305(i2, i, new Color(y.JC.JE.a().getBlue(), y.JC.JE.a().getGreen(), y.JC.JE.a().getRed(), y.JC.JE.a().getAlpha()).getRGB());
                                }
                            }
                        }
                        this.field_4138.method_4524();
                        this.field_4137.method_16011().method_15407();
                    }
                }
            }
        }
    }

    @Inject(method = {"getDarknessFactor(F)F"}, at = {@At("HEAD")}, cancellable = true)
    private void getDarknessFactor(float tickDelta, CallbackInfoReturnable info) {
        if (A.Nb.bb() && A.Nb.Ny.u()) {
            info.setReturnValue(Float.valueOf(0.0f));
        }
    }

    @Shadow
    private float method_23795(float x) {
        float f = 1.0f - x;
        return 1.0f - (((f * f) * f) * f);
    }

    @Shadow
    private float method_42597(float delta) {
        class_1293 class_1293VarMethod_6112 = this.field_4137.field_1724.method_6112(class_1294.field_38092);
        if (class_1293VarMethod_6112 != null) {
            return class_1293VarMethod_6112.method_55653(this.field_4137.field_1724, delta);
        }
        return 0.0f;
    }

    @Shadow
    private float method_42596(class_1309 entity, float factor, float delta) {
        return Math.max(0.0f, class_3532.method_15362((entity.field_6012 - delta) * 3.1415927f * 0.025f) * 0.45f * factor);
    }
}
