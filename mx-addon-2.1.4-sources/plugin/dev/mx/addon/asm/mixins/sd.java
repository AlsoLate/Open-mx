package dev.mx.addon.asm.mixins;

import a.a.a.a.b.b.e;
import a.a.a.b.a.a.f.C0080n;
import a.a.a.b.a.a.i.K;
import dev.mx.addon.Addon;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1007;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import net.minecraft.class_7923;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/sd.class */
@Mixin({class_1007.class})
public abstract class sd {

    @Unique
    private final Map modelSwapEntities = new HashMap();

    @Unique
    private class_1937 modelSwapWorld;

    @Redirect(method = {"setupTransforms(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/util/math/MatrixStack;FFFF)V"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;getLeaningPitch(F)F"), require = 1)
    private float addon$jiafeiUprightLeaningPitch(class_742 player, float tickDelta) {
        if (e.b(player)) {
            return 0.0f;
        }
        return player.method_6024(tickDelta);
    }

    @Redirect(method = {"setupTransforms(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/util/math/MatrixStack;FFFF)V"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;isFallFlying()Z"), require = 1)
    private boolean addon$jiafeiUprightTransforms(class_742 player) {
        return !e.b(player) && player.method_6128();
    }

    @Inject(method = {"render(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, at = {@At("HEAD")}, cancellable = true)
    private void renderModelSwap(class_742 player, float yaw, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, int light, CallbackInfo ci) {
        String strAb;
        class_1297 replacement;
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (C0080n.up == null || !C0080n.up.bb() || player == class_310VarMethod_1551.field_1724 || Addon.p == null || Addon.q == null) {
            return;
        }
        class_1937 class_1937VarMethod_37908 = player.method_37908();
        if (this.modelSwapWorld != class_1937VarMethod_37908) {
            this.modelSwapWorld = class_1937VarMethod_37908;
            this.modelSwapEntities.clear();
        }
        String name = player.method_7334().getName();
        if (Addon.p.at(name)) {
            strAb = C0080n.up.uq.ab();
        } else {
            strAb = Addon.q.L(name) ? C0080n.up.ur.ab() : C0080n.up.us.ab();
        }
        if (strAb == null || strAb.trim().isEmpty() || strAb.trim().equalsIgnoreCase("player") || (replacement = getReplacement(class_1937VarMethod_37908, strAb)) == null) {
            return;
        }
        copyPlayerPose(player, replacement);
        renderReplacement(class_310VarMethod_1551, replacement, yaw, tickDelta, matrices, vertexConsumers, light);
        ci.cancel();
    }

    @ModifyVariable(method = {"renderLabelIfPresent(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IF)V"}, at = @At("HEAD"), argsOnly = true, index = 2, require = 0)
    private class_2561 mxUserLabel(class_2561 text, class_742 player) {
        if (text == null || player == null) {
            return text;
        }
        if (K.Rv == null) {
            return text;
        }
        String strGk = K.Rv.Gk(player.method_5477().getString());
        return strGk.isEmpty() ? text : class_2561.method_43470(strGk).method_10852(text);
    }

    @Unique
    private class_1297 getReplacement(class_1937 world, String modelId) {
        String lowerCase = modelId == null ? "pig" : modelId.trim().toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = "pig";
        }
        if (lowerCase.startsWith("minecraft:")) {
            lowerCase = lowerCase.substring("minecraft:".length());
        }
        if ("sniff".equals(lowerCase)) {
            lowerCase = "sniffer";
        }
        return (class_1297) this.modelSwapEntities.computeIfAbsent(lowerCase, key -> {
            try {
                class_1299 class_1299Var = (class_1299) class_7923.field_41177.method_10223(class_2960.method_60656(key));
                if (class_1299Var == null) {
                    return null;
                }
                return class_1299Var.method_5883(world);
            } catch (Exception e) {
                return null;
            }
        });
    }

    @Unique
    private static void renderReplacement(class_310 client, class_1297 entity, float yaw, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, int light) {
        client.method_1561().method_3953(entity).method_3936(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Unique
    private static void copyPlayerPose(class_742 player, class_1297 replacement) {
        replacement.field_6014 = replacement.method_23317();
        replacement.field_6036 = replacement.method_23318();
        replacement.field_5969 = replacement.method_23321();
        replacement.method_23327(player.method_23317(), player.method_23318(), player.method_23321());
        replacement.field_6012 = player.field_6012;
        replacement.method_24830(player.method_24828());
        replacement.method_18799(player.method_18798());
        if (replacement instanceof class_1309) {
            class_1309 class_1309Var = (class_1309) replacement;
            class_1309Var.field_5982 = class_1309Var.method_36454();
            class_1309Var.field_6004 = class_1309Var.method_36455();
            class_1309Var.field_6220 = class_1309Var.field_6283;
            class_1309Var.field_6259 = class_1309Var.field_6241;
            class_1309Var.method_36456(player.method_36454());
            class_1309Var.method_36457(player.method_36455());
            class_1309Var.field_6283 = player.field_6283;
            class_1309Var.field_6241 = player.field_6241;
            class_1309Var.method_5660(player.method_5715());
            class_1309Var.method_5728(player.method_5624());
            class_1309Var.field_6017 = player.field_6017;
            class_1309Var.field_6235 = player.field_6235;
            class_1309Var.field_6213 = player.field_6213;
            class_1309Var.field_42108.method_48567(player.field_42108.method_48566());
            class_1309Var.field_42108.field_42111 = player.field_42108.method_48569();
            class_1309Var.field_6252 = player.field_6252;
            class_1309Var.field_6251 = player.field_6251;
            class_1309Var.field_6279 = player.field_6279;
        }
    }
}
