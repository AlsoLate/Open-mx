package dev.mx.addon.asm.mixins;

import a.a.a.a.b.a;
import a.a.a.a.b.b.h;
import a.a.a.a.b.i.d;
import a.a.a.b.a.a.c.k;
import a.a.a.b.a.a.f.A;
import net.minecraft.class_1087;
import net.minecraft.class_1091;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import net.minecraft.class_918;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/bw.class */
@Mixin({class_918.class})
public class bw implements a {

    @Unique
    private final h flattenedModel = new h();

    @Unique
    private class_811 renderMode;

    @Inject(method = {"renderItem*"}, at = {@At("HEAD")})
    private void getRenderType(class_1799 itemStack, class_811 transformationMode, boolean leftHand, class_4587 matrices, class_4597 vertexConsumers, int light, int overlay, class_1087 model, CallbackInfo ci) {
        this.renderMode = transformationMode;
    }

    @ModifyVariable(method = {"renderItem(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IILnet/minecraft/client/render/model/BakedModel;)V"}, at = @At("HEAD"), index = 8, argsOnly = true, require = 0)
    private class_1087 replaceSpearModel(class_1087 model, class_1799 stack, class_811 mode, boolean leftHand, class_4587 matrices, class_4597 vertexConsumers, int light, int overlay, class_1087 arg) {
        String strB;
        if (k.Aa.bb() && d.a(stack) && (strB = d.b(stack)) != null) {
            class_1087 class_1087VarMethod_4742 = Bh.method_1554().method_4742(new class_1091(class_2960.method_60656(strB + (mode == class_811.field_4317 || mode == class_811.field_4318 || mode == class_811.field_4319 ? "_spear" : "_spear_in_hand")), "inventory"));
            if (class_1087VarMethod_4742 != null) {
                return class_1087VarMethod_4742;
            }
        }
        return model;
    }

    @ModifyVariable(method = {"renderBakedItemModel"}, at = @At("HEAD"), index = 1, argsOnly = true, require = 0)
    private class_1087 replaceItemModelClass(class_1087 model, class_1087 arg, class_1799 stack, int light, int overlay, class_4587 matrices, class_4588 vertices) {
        if (!A.Nb.bb() || !A.Nb.Nd.u() || A.Nb.Nf.u() || stack.method_7960() || model.method_4712() || this.renderMode != class_811.field_4318) {
            return model;
        }
        this.flattenedModel.a(model);
        return this.flattenedModel;
    }
}
