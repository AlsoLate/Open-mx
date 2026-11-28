package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.f.A;
import net.minecraft.class_1087;
import net.minecraft.class_1309;
import net.minecraft.class_1542;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5617;
import net.minecraft.class_5819;
import net.minecraft.class_811;
import net.minecraft.class_897;
import net.minecraft.class_916;
import net.minecraft.class_918;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/bk.class */
@Mixin({class_916.class})
public abstract class bk extends class_897 {

    @Shadow
    @Final
    private class_918 field_4726;

    @Shadow
    @Final
    private class_5819 field_4725;

    protected bk(class_5617.class_5618 ctx) {
        super(ctx);
    }

    @Unique
    private static int getRenderedAmount(class_1799 stackSize) {
        int iMethod_7947 = stackSize.method_7947();
        if (iMethod_7947 <= 1) {
            return 1;
        }
        if (iMethod_7947 <= 16) {
            return 2;
        }
        if (iMethod_7947 <= 32) {
            return 3;
        }
        return iMethod_7947 <= 48 ? 4 : 5;
    }

    @Inject(method = {"render*"}, at = {@At("HEAD")}, cancellable = true)
    public void render(class_1542 itemEntity, float f, float g, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i, CallbackInfo ci) {
        if (A.Nb.bb() && A.Nb.Nd.u()) {
            matrixStack.method_22903();
            class_1799 class_1799VarMethod_6983 = itemEntity.method_6983();
            this.field_4725.method_43052(class_1799VarMethod_6983.method_7960() ? 187L : class_1792.method_7880(class_1799VarMethod_6983.method_7909()) + class_1799VarMethod_6983.method_7919());
            class_1087 class_1087VarMethod_4019 = this.field_4726.method_4019(class_1799VarMethod_6983, itemEntity.method_37908(), (class_1309) null, itemEntity.method_5628());
            boolean zMethod_4712 = class_1087VarMethod_4019.method_4712();
            this.field_4673 = A.Nb.Ne.u() ? 0.15f : 0.0f;
            matrixStack.method_46416(0.0f, (class_3532.method_15374(((itemEntity.method_6985() + g) / 10.0f) + itemEntity.field_7203) * 0.1f) + 0.1f + (0.25f * class_1087VarMethod_4019.method_4709().method_3503(class_811.field_4318).field_4285.y()), 0.0f);
            matrixStack.method_22907(this.field_4676.method_24197());
            float fX = class_1087VarMethod_4019.method_4709().field_4303.field_4285.x();
            float fY = class_1087VarMethod_4019.method_4709().field_4303.field_4285.y();
            float fZ = class_1087VarMethod_4019.method_4709().field_4303.field_4285.z();
            int renderedAmount = getRenderedAmount(class_1799VarMethod_6983);
            if (!zMethod_4712) {
                matrixStack.method_46416((-0.0f) * (renderedAmount - 1) * 0.5f * fX, (-0.0f) * (renderedAmount - 1) * 0.5f * fY, (-0.09375f) * (renderedAmount - 1) * 0.5f * fZ);
            }
            for (int i2 = 0; i2 < renderedAmount; i2++) {
                matrixStack.method_22903();
                if (i2 > 0) {
                    if (zMethod_4712) {
                        matrixStack.method_46416(((this.field_4725.method_43057() * 2.0f) - 1.0f) * 0.15f, ((this.field_4725.method_43057() * 2.0f) - 1.0f) * 0.15f, ((this.field_4725.method_43057() * 2.0f) - 1.0f) * 0.15f);
                    } else {
                        matrixStack.method_46416(((this.field_4725.method_43057() * 2.0f) - 1.0f) * 0.15f * 0.5f, ((this.field_4725.method_43057() * 2.0f) - 1.0f) * 0.15f * 0.5f, 0.0f);
                    }
                }
                this.field_4726.method_23179(class_1799VarMethod_6983, class_811.field_4318, false, matrixStack, vertexConsumerProvider, i, class_4608.field_21444, class_1087VarMethod_4019);
                matrixStack.method_22909();
                if (!zMethod_4712) {
                    matrixStack.method_46416(0.0f * fX, 0.0f * fY, 0.0425f * fZ);
                }
            }
            matrixStack.method_22909();
            super.method_3936(itemEntity, f, g, matrixStack, vertexConsumerProvider, i);
            ci.cancel();
        }
    }
}
