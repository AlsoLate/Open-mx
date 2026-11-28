package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.A;
import a.a.a.a.a.a.C;
import a.a.a.a.a.a.C0026w;
import a.a.a.a.a.a.Y;
import a.a.a.a.a.a.ad;
import a.a.a.a.a.a.ae;
import a.a.a.b.a.a.d.o;
import dev.mx.addon.Addon;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2600;
import net.minecraft.class_2645;
import net.minecraft.class_2649;
import net.minecraft.class_2678;
import net.minecraft.class_2708;
import net.minecraft.class_2709;
import net.minecraft.class_2793;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8588;
import net.minecraft.class_8673;
import net.minecraft.class_8675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/od.class */
@Mixin({class_634.class})
public abstract class od extends class_8673 {

    @Shadow
    private class_638 field_3699;

    @Unique
    private boolean mx$worldNotNull;

    @Unique
    private boolean ignore;

    protected od(class_310 client, class_2535 connection, class_8675 connectionState) {
        super(client, connection, connectionState);
    }

    @Inject(method = {"onEnterReconfiguration"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V", shift = At.Shift.AFTER)})
    private void onEnterReconfiguration(class_8588 packet, CallbackInfo info) {
        Addon.e.b(ae.f17a);
    }

    @Inject(method = {"onGameJoin"}, at = {@At("HEAD")})
    private void onGameJoinHead(class_2678 packet, CallbackInfo info) {
        this.mx$worldNotNull = this.field_3699 != null;
    }

    @Inject(method = {"onGameJoin"}, at = {@At("TAIL")})
    private void onGameJoinTail(class_2678 packet, CallbackInfo info) {
        if (this.mx$worldNotNull) {
            Addon.e.b(ae.f17a);
        }
    }

    @Shadow
    public abstract void method_45729(String str);

    @Inject(method = {"onInventory"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V", shift = At.Shift.AFTER)}, cancellable = true)
    public void onInventoryS2CPacket(class_2649 packet, CallbackInfo ci) {
        ad adVarAo = ad.ao(packet);
        Addon.e.b(adVarAo);
        if (adVarAo.q()) {
            ci.cancel();
        }
    }

    @Inject(method = {"sendChatMessage"}, at = {@At("HEAD")}, cancellable = true)
    private void onSendChatMessage(String message, CallbackInfo ci) {
        if (this.ignore) {
            return;
        }
        if (message.startsWith(Addon.a())) {
            Addon.k.HV(message.split(" "));
            ci.cancel();
            return;
        }
        Y yAm = Y.am(message);
        Addon.e.b(yAm);
        if (yAm.q()) {
            ci.cancel();
        } else {
            if (yAm.w.equals(yAm.ah)) {
                return;
            }
            this.ignore = true;
            method_45729(yAm.w);
            this.ignore = false;
            ci.cancel();
        }
    }

    @Inject(method = {"onCloseScreen"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V", shift = At.Shift.AFTER)}, cancellable = true)
    public void onCloseScreen(class_2645 packet, CallbackInfo ci) {
        C0026w c0026wH = C0026w.H();
        Addon.e.b(c0026wH);
        if (c0026wH.q()) {
            ci.cancel();
        }
    }

    @Redirect(method = {"onEntityVelocityUpdate"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;setVelocityClient(DDD)V"), require = 0)
    private void velocityHook(class_1297 instance, double x, double y, double z) {
        A aJ = A.J(instance, x, y, z, false);
        Addon.e.b(aJ);
        if (aJ.q()) {
            return;
        }
        instance.method_5750(aJ.K(), aJ.L(), aJ.M());
    }

    @Redirect(method = {"onExplosion"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/Vec3d;add(DDD)Lnet/minecraft/util/math/Vec3d;"), require = 0)
    private class_243 velocityHook2(class_243 instance, double x, double y, double z) {
        A aJ = A.J(this.field_45588.field_1724, x, y, z, true);
        Addon.e.b(aJ);
        return !aJ.q() ? instance.method_1031(aJ.K(), aJ.L(), aJ.M()) : instance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [net.minecraft.class_746] */
    /* JADX WARN: Type inference failed for: r1v14, types: [double] */
    /* JADX WARN: Type inference failed for: r25v0, types: [double] */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r29v0, types: [double] */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r2v8, types: [double] */
    /* JADX WARN: Type inference failed for: r33v0, types: [double] */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r3v0, types: [double] */
    @Inject(method = {"onPlayerPositionLook"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V", shift = At.Shift.AFTER)}, cancellable = true)
    public void onPlayerPositionLook(class_2708 class_2708Var, CallbackInfo callbackInfo) {
        double dMethod_10216;
        ?? Method_23317;
        double dMethod_10214;
        ?? Method_23318;
        double dMethod_10215;
        ?? Method_23321;
        if (o.ze.bb() && o.ze.zi.u() && Addon.w.UM.d(0.25d)) {
            callbackInfo.cancel();
            class_2600.method_11074(class_2708Var, this, this.field_45588);
            ?? r0 = this.field_45588.field_1724;
            class_243 class_243VarMethod_18798 = r0.method_18798();
            boolean zContains = class_2708Var.method_11733().contains(class_2709.field_12400);
            boolean zContains2 = class_2708Var.method_11733().contains(class_2709.field_12398);
            boolean zContains3 = class_2708Var.method_11733().contains(class_2709.field_12403);
            if (zContains) {
                dMethod_10216 = class_243VarMethod_18798.method_10216();
                Method_23317 = r0.method_23317() + class_2708Var.method_11734();
                ((class_746) r0).field_6038 += class_2708Var.method_11734();
                ((class_746) r0).field_6014 += class_2708Var.method_11734();
            } else {
                dMethod_10216 = 0.0d;
                ?? r25 = r0;
                ((class_746) r0).field_6038 = class_2708Var.method_11734();
                ((class_746) r0).field_6014 = r25;
                Method_23317 = r25;
            }
            if (zContains2) {
                dMethod_10214 = class_243VarMethod_18798.method_10214();
                Method_23318 = r0.method_23318() + class_2708Var.method_11735();
                ((class_746) r0).field_5971 += class_2708Var.method_11735();
                ((class_746) r0).field_6036 += class_2708Var.method_11735();
            } else {
                dMethod_10214 = 0.0d;
                ?? r29 = r0;
                ((class_746) r0).field_5971 = class_2708Var.method_11735();
                ((class_746) r0).field_6036 = r29;
                Method_23318 = r29;
            }
            if (zContains3) {
                dMethod_10215 = class_243VarMethod_18798.method_10215();
                Method_23321 = r0.method_23321() + class_2708Var.method_11738();
                ((class_746) r0).field_5989 += class_2708Var.method_11738();
                ((class_746) r0).field_5969 += class_2708Var.method_11738();
            } else {
                dMethod_10215 = 0.0d;
                ?? r33 = r0;
                ((class_746) r0).field_5989 = class_2708Var.method_11738();
                ((class_746) r0).field_5969 = r33;
                Method_23321 = r33;
            }
            r0.method_5814((double) Method_23317, (double) Method_23318, (double) Method_23321);
            r0.method_18800(dMethod_10216, dMethod_10214, dMethod_10215);
            if (o.ze.zj.u()) {
                float fMethod_11736 = class_2708Var.method_11736();
                float fMethod_11739 = class_2708Var.method_11739();
                if (class_2708Var.method_11733().contains(class_2709.field_12397)) {
                    fMethod_11739 += Addon.m.CO();
                }
                if (class_2708Var.method_11733().contains(class_2709.field_12401)) {
                    fMethod_11736 += Addon.m.CM();
                }
                this.field_45589.method_10743(new class_2793(class_2708Var.method_11737()));
                this.field_45589.method_10743(new class_2828.class_2830(r0.method_23317(), r0.method_23318(), r0.method_23321(), fMethod_11736, fMethod_11739, false));
            } else {
                this.field_45589.method_10743(new class_2793(class_2708Var.method_11737()));
                this.field_45589.method_10743(new class_2828.class_2830(r0.method_23317(), r0.method_23318(), r0.method_23321(), Addon.m.CM(), Addon.m.CO(), false));
            }
            Addon.e.b(new C(class_2708Var.method_11734(), class_2708Var.method_11735(), class_2708Var.method_11738()));
        }
    }
}
