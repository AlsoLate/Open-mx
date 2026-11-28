package dev.mx.addon.asm.mixins;

import a.a.a.a.b.b.m;
import a.a.a.b.a.a.f.C0079m;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_1511;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5617;
import net.minecraft.class_5944;
import net.minecraft.class_630;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_892;
import net.minecraft.class_895;
import net.minecraft.class_897;
import net.minecraft.class_918;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/uq.class */
@Mixin({class_892.class})
public abstract class uq extends class_897 {

    @Mutable
    @Shadow
    @Final
    private static class_1921 field_21736;

    @Shadow
    @Final
    private static float field_21002;

    @Shadow
    @Final
    private class_630 field_21003;

    @Shadow
    @Final
    private class_630 field_21004;

    @Shadow
    @Final
    private class_630 field_21005;

    @Unique
    private static final class_2960 BLANK = class_2960.method_60654("textures/blank.png");

    @Unique
    private static final class_1921 END_CRYSTAL_BLANK = class_1921.method_23580(BLANK);

    @Shadow
    @Final
    private static class_2960 field_4663;

    @Unique
    private static final class_1921 END_CRYSTAL_CUSTOM = class_1921.method_23580(field_4663);

    protected uq(class_5617.class_5618 ctx) {
        super(ctx);
    }

    @Unique
    private float yOffset(int age, float tickDelta, C0079m module) {
        float fMethod_15374 = (class_3532.method_15374(((age + tickDelta) * module.tU.P()) * 0.2f) / 2.0f) + 0.5f;
        return (((((fMethod_15374 * fMethod_15374) + fMethod_15374) * 0.4f) * module.tT.P()) - 1.4f) + module.tV.P();
    }

    @Inject(method = {"render(Lnet/minecraft/entity/decoration/EndCrystalEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, at = {@At("HEAD")}, cancellable = true)
    public void render(class_1511 endCrystalEntity, float f, float g, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i, CallbackInfo ci) {
        C0079m c0079m = C0079m.tE;
        if (c0079m.pA()) {
            ci.cancel();
            int i2 = c0079m.tR.u() ? c0079m.ue : endCrystalEntity.field_7034;
            float fYOffset = yOffset(i2, g, c0079m);
            float fP = (i2 + g) * 3.0f * c0079m.tS.P();
            matrixStack.method_22903();
            if (c0079m.tG.u()) {
                class_5944 shader = RenderSystem.getShader();
                boolean zU = c0079m.tH.u();
                if (zU) {
                    RenderSystem.enableDepthTest();
                }
                RenderSystem.enableBlend();
                if (c0079m.tI.u()) {
                    RenderSystem.setShaderTexture(0, field_4663);
                    RenderSystem.setShader(class_757::method_34543);
                } else {
                    RenderSystem.setShader(class_757::method_34540);
                }
                matrixStack.method_22903();
                matrixStack.method_22905(2.0f * c0079m.aY.P(), 2.0f * c0079m.aY.P(), 2.0f * c0079m.aY.P());
                matrixStack.method_46416(0.0f, -0.5f, 0.0f);
                matrixStack.method_22907(class_7833.field_40716.rotationDegrees(fP));
                matrixStack.method_46416(0.0f, 1.5f + (fYOffset / 2.0f), 0.0f);
                matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
                if (c0079m.tN.f) {
                    m.f(matrixStack, this.field_21004, c0079m.iq, c0079m.tJ, c0079m.sz.P(), 1.0d, c0079m.tI.u());
                }
                matrixStack.method_22905(0.875f, 0.875f, 0.875f);
                matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
                matrixStack.method_22907(class_7833.field_40716.rotationDegrees(fP));
                if (c0079m.tO.f) {
                    m.f(matrixStack, this.field_21004, c0079m.iq, c0079m.tJ, c0079m.sz.P(), 1.0d, c0079m.tI.u());
                }
                matrixStack.method_22905(0.875f, 0.875f, 0.875f);
                matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
                matrixStack.method_22907(class_7833.field_40716.rotationDegrees(fP));
                if (c0079m.tK.f) {
                    matrixStack.method_22903();
                    float fP2 = c0079m.tM.P();
                    matrixStack.method_22905(fP2, fP2, fP2);
                    m.f(matrixStack, this.field_21003, c0079m.tK, c0079m.tL, c0079m.sz.P(), 1.0d, c0079m.tI.u());
                    matrixStack.method_22909();
                }
                matrixStack.method_22909();
                RenderSystem.setShader(() -> {
                    return shader;
                });
                RenderSystem.disableBlend();
                if (zU) {
                    RenderSystem.disableDepthTest();
                }
            }
            class_4588 class_4588VarMethod_23181 = class_918.method_23181(vertexConsumerProvider, c0079m.tQ.u() ? END_CRYSTAL_CUSTOM : END_CRYSTAL_BLANK, false, c0079m.tP.u());
            matrixStack.method_22903();
            matrixStack.method_22905(2.0f * c0079m.aY.P(), 2.0f * c0079m.aY.P(), 2.0f * c0079m.aY.P());
            matrixStack.method_46416(0.0f, -0.5f, 0.0f);
            int i3 = class_4608.field_21444;
            if (endCrystalEntity.method_6836()) {
                this.field_21005.method_22698(matrixStack, class_4588VarMethod_23181, i, i3);
            }
            matrixStack.method_22907(class_7833.field_40716.rotationDegrees(fP));
            matrixStack.method_46416(0.0f, 1.5f + (fYOffset / 2.0f), 0.0f);
            matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
            if (c0079m.tN.f) {
                this.field_21004.method_22699(matrixStack, class_4588VarMethod_23181, i, i3, c0079m.tN.a().getRGB());
            }
            matrixStack.method_22905(0.875f, 0.875f, 0.875f);
            matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
            matrixStack.method_22907(class_7833.field_40716.rotationDegrees(fP));
            if (c0079m.tO.f) {
                this.field_21004.method_22699(matrixStack, class_4588VarMethod_23181, i, i3, c0079m.tO.a().getRGB());
            }
            matrixStack.method_22905(0.875f, 0.875f, 0.875f);
            matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
            matrixStack.method_22907(class_7833.field_40716.rotationDegrees(fP));
            if (c0079m.tK.f) {
                this.field_21003.method_22699(matrixStack, class_4588VarMethod_23181, i, i3, c0079m.tK.a().getRGB());
            }
            matrixStack.method_22909();
            matrixStack.method_22909();
            class_2338 class_2338VarMethod_6838 = endCrystalEntity.method_6838();
            if (class_2338VarMethod_6838 != null) {
                float fMethod_10263 = class_2338VarMethod_6838.method_10263() + 0.5f;
                float fMethod_10264 = class_2338VarMethod_6838.method_10264() + 0.5f;
                float fMethod_10260 = class_2338VarMethod_6838.method_10260() + 0.5f;
                float fMethod_23317 = (float) (((double) fMethod_10263) - endCrystalEntity.method_23317());
                float fMethod_23318 = (float) (((double) fMethod_10264) - endCrystalEntity.method_23318());
                float fMethod_23321 = (float) (((double) fMethod_10260) - endCrystalEntity.method_23321());
                matrixStack.method_46416(fMethod_23317, fMethod_23318, fMethod_23321);
                class_895.method_3917(-fMethod_23317, (-fMethod_23318) + fYOffset, -fMethod_23321, g, endCrystalEntity.field_7034, matrixStack, vertexConsumerProvider, i);
            }
            super.method_3936(endCrystalEntity, f, g, matrixStack, vertexConsumerProvider, i);
        }
    }
}
