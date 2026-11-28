package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.g.P;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5601;
import net.minecraft.class_5602;
import net.minecraft.class_572;
import net.minecraft.class_630;
import net.minecraft.class_742;
import net.minecraft.class_8136;
import net.minecraft.class_8685;
import net.minecraft.class_979;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ey.class */
@Mixin({class_979.class})
public abstract class ey {

    @Unique
    private static final class_2960 JIAFEI_NETHERITE_ARMOR = class_2960.method_60656("textures/models/armor/netherite_layer_1.png");

    @Unique
    private class_8136 jiafei$armorModel;

    @Unique
    private class_630 jiafei$armorPart;

    @Unique
    private class_5601 jiafei$armorLayer;

    @Inject(method = {"render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/LivingEntity;FFFFFF)V"}, at = {@At("HEAD")}, cancellable = true)
    private void jiafei$renderNetheriteChestplate(class_4587 matrices, class_4597 vertexConsumers, int light, class_1309 entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch, CallbackInfo ci) {
        class_572 class_572VarJiafei$playerModel;
        class_8136 class_8136VarJiafei$getArmorModel;
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.field_1724 == null || entity != class_310VarMethod_1551.field_1724 || P.JB == null || !P.JB.bb() || !entity.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833) || (class_572VarJiafei$playerModel = jiafei$playerModel()) == null || (class_8136VarJiafei$getArmorModel = jiafei$getArmorModel(class_310VarMethod_1551, entity)) == null) {
            return;
        }
        class_572VarJiafei$playerModel.method_2818(class_8136VarJiafei$getArmorModel);
        class_8136VarJiafei$getArmorModel.method_2805(false);
        class_8136VarJiafei$getArmorModel.field_3391.field_3665 = true;
        class_8136VarJiafei$getArmorModel.field_3401.field_3665 = true;
        class_8136VarJiafei$getArmorModel.field_27433.field_3665 = true;
        class_8136VarJiafei$getArmorModel.method_2828(matrices, vertexConsumers.getBuffer(class_1921.method_25448(JIAFEI_NETHERITE_ARMOR)), light, class_4608.field_21444, -1);
        class_8136VarJiafei$getArmorModel.method_60879(matrices, vertexConsumers.getBuffer(class_1921.method_27949()), light, class_4608.field_21444);
        ci.cancel();
    }

    @Unique
    private class_572 jiafei$playerModel() {
        try {
            class_572 class_572VarMethod_17165 = ((class_3887) this).method_17165();
            if (class_572VarMethod_17165 instanceof class_572) {
                return class_572VarMethod_17165;
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    @Unique
    private class_8136 jiafei$getArmorModel(class_310 client, class_1309 entity) {
        try {
            class_5601 class_5601Var = (entity instanceof class_742) && ((class_742) entity).method_52814().comp_1629() == class_8685.class_7920.field_41122 ? class_5602.field_27583 : class_5602.field_27580;
            class_630 class_630VarMethod_32072 = client.method_31974().method_32072(class_5601Var);
            if (class_630VarMethod_32072 == null) {
                return null;
            }
            if (this.jiafei$armorModel == null || this.jiafei$armorPart != class_630VarMethod_32072 || this.jiafei$armorLayer != class_5601Var) {
                this.jiafei$armorLayer = class_5601Var;
                this.jiafei$armorPart = class_630VarMethod_32072;
                this.jiafei$armorModel = new class_8136(class_630VarMethod_32072);
            }
            return this.jiafei$armorModel;
        } catch (Throwable th) {
            return null;
        }
    }
}
