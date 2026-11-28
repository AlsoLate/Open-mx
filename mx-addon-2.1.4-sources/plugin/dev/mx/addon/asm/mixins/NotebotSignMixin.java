package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.b.E;
import net.minecraft.class_2596;
import net.minecraft.class_2877;
import net.minecraft.class_634;
import net.minecraft.class_7743;
import okhttp3.HttpUrl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/NotebotSignMixin.class */
@Mixin(value = {class_7743.class}, priority = 1100)
public class NotebotSignMixin {
    @Redirect(method = {"removed"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V"))
    private void notebotReplaceSignPacket(class_634 handler, class_2596 packet) {
        E e = E.OA;
        if (e == null || e.bc() || !(packet instanceof class_2877)) {
            handler.method_52787(packet);
            return;
        }
        class_2877 class_2877Var = (class_2877) packet;
        String[] strArrMethod_12508 = class_2877Var.method_12508();
        if (strArrMethod_12508 == null || strArrMethod_12508.length < 4) {
            handler.method_52787(packet);
            return;
        }
        String[] strArrEp = e.Ep(strArrMethod_12508);
        if (strArrEp == null || strArrEp.length < 4 || strArrEp == strArrMethod_12508) {
            handler.method_52787(packet);
            return;
        }
        try {
            handler.method_52787(new class_2877(class_2877Var.method_12510(), class_2877Var.method_49751(), safe(strArrEp[0]), safe(strArrEp[1]), safe(strArrEp[2]), safe(strArrEp[3])));
        } finally {
            e.Eq();
        }
    }

    private static String safe(String value) {
        return value == null ? HttpUrl.FRAGMENT_ENCODE_SET : value;
    }
}
