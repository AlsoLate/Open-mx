package dev.mx.addon.asm.mixins;

import a.a.a.b.a.a.d.o;
import net.minecraft.class_2505;
import net.minecraft.class_2540;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/wt.class */
@Mixin({class_2540.class})
public abstract class wt {
    @ModifyArg(method = {"readNbt(Lio/netty/buffer/ByteBuf;)Lnet/minecraft/nbt/NbtCompound;"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/network/PacketByteBuf;readNbt(Lio/netty/buffer/ByteBuf;Lnet/minecraft/nbt/NbtSizeTracker;)Lnet/minecraft/nbt/NbtElement;"))
    private static class_2505 xlPackets(class_2505 sizeTracker) {
        return (o.ze.bb() && o.ze.zf.u()) ? class_2505.method_53898() : sizeTracker;
    }
}
