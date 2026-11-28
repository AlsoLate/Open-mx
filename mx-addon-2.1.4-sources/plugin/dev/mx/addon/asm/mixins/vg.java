package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.Q;
import a.a.a.a.b.g.c;
import a.a.a.b.a.a.h.C0122aj;
import a.a.a.b.a.a.i.R;
import a.a.a.c.a.G;
import dev.mx.addon.Addon;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.timeout.TimeoutException;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2548;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_7648;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/vg.class */
@Mixin({class_2535.class})
public class vg {
    @Inject(at = {@At("HEAD")}, method = {"handlePacket"}, cancellable = true)
    private static void onHandlePacket(class_2596 packet, class_2547 listener, CallbackInfo ci) {
        C0006c c0006c = new C0006c(packet);
        Addon.e.b(c0006c);
        if (c0006c.q()) {
            ci.cancel();
        }
    }

    @Inject(method = {"send(Lnet/minecraft/network/packet/Packet;)V"}, at = {@At("HEAD")}, cancellable = true)
    private void onSendPacketPre(class_2596 packet, CallbackInfo info) {
        if ((packet instanceof class_2824) && c.b((class_2824) packet)) {
            info.cancel();
            return;
        }
        Q q = new Q(packet);
        Addon.e.b(q);
        if (q.q()) {
            info.cancel();
        }
    }

    @Inject(method = {"send(Lnet/minecraft/network/packet/Packet;)V"}, at = {@At("RETURN")})
    private void onSendPacketPost(class_2596 packet, CallbackInfo info) {
        Addon.e.b(new a.a.a.a.a.a.ab(packet));
    }

    @Inject(method = {"sendImmediately(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/PacketCallbacks;Z)V"}, at = {@At("HEAD")})
    private void onSendImmediately(class_2596 packet, class_7648 callbacks, boolean flush, CallbackInfo info) {
        C0122aj.Bq(packet);
    }

    @Inject(method = {"exceptionCaught"}, at = {@At("HEAD")}, cancellable = true)
    private void exceptionCaught(ChannelHandlerContext context, Throwable throwable, CallbackInfo ci) {
        if ((throwable instanceof TimeoutException) || (throwable instanceof class_2548) || !R.Xp.XA.u()) {
            return;
        }
        if (R.Xp.XB.u()) {
            G.bm("§4Caught exception §7" + throwable.getMessage());
        }
        ci.cancel();
    }
}
