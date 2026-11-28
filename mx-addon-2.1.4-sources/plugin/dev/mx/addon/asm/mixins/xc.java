package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.B;
import a.a.a.a.a.a.C0007d;
import a.a.a.a.a.a.C0022s;
import a.a.a.a.a.a.D;
import a.a.a.a.a.a.V;
import a.a.a.a.a.b;
import a.a.a.b.a.a.d.h;
import a.a.a.b.a.a.g.C0099n;
import a.a.a.b.a.a.g.X;
import a.a.a.b.a.a.i.Q;
import a.a.a.b.a.a.i.R;
import a.a.a.c.a.G;
import a.a.a.c.a.x;
import com.mojang.authlib.GameProfile;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.mx;
import net.minecraft.class_1313;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/xc.class */
@Mixin({class_746.class})
public abstract class xc extends class_742 {

    @Shadow
    public class_744 field_3913;

    @Shadow
    @Final
    protected class_310 field_3937;

    @Unique
    private float preYaw;

    @Unique
    private float prePitch;

    @Unique
    private boolean rotation;

    @Shadow
    private double field_3926;

    @Shadow
    private double field_3940;

    @Shadow
    private double field_3924;

    @Shadow
    private int field_3923;

    @Shadow
    private float field_3941;

    @Shadow
    private float field_3925;

    @Inject(method = {"pushOutOfBlocks"}, at = {@At("HEAD")}, cancellable = true)
    private void onPushOutOfBlocksHook(double x, double d, CallbackInfo info) {
        if (C0099n.jE.bb() && C0099n.jE.jT.u()) {
            info.cancel();
        }
    }

    @Redirect(method = {"tickMovement"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"), require = 0)
    private boolean tickMovementHook(class_746 player) {
        if (X.Od.DE()) {
            return false;
        }
        return player.method_6115();
    }

    @Inject(at = {@At("HEAD")}, method = {"tickNausea"}, cancellable = true)
    private void updateNausea(CallbackInfo ci) {
        if (R.Xp.KP()) {
            ci.cancel();
        }
    }

    @Inject(method = {"move"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V")}, cancellable = true)
    public void onMoveHook(class_1313 movementType, class_243 movement, CallbackInfo ci) {
        V vAl = V.al(movement.field_1352, movement.field_1351, movement.field_1350);
        Addon.e.b(vAl);
        if (vAl.q()) {
            ci.cancel();
        } else if (vAl.af) {
            ci.cancel();
            super.method_5784(movementType, new class_243(vAl.K(), vAl.L(), vAl.M()));
            Addon.e.b(C0007d.f19a);
        }
    }

    @Inject(method = {"move"}, at = {@At("TAIL")})
    public void onMoveReturnHook(class_1313 movementType, class_243 movement, CallbackInfo ci) {
        Addon.e.b(C0007d.f19a);
    }

    @Shadow
    public abstract float method_5695(float f);

    @Shadow
    public abstract float method_5705(float f);

    @Inject(method = {"tick"}, at = {@At("HEAD")})
    private void tickHead(CallbackInfo ci) {
        try {
            Addon.e.b(C0022s.C(b.ev));
        } catch (Exception e) {
            e.printStackTrace();
            if (R.Xp.sZ.u()) {
                G.bm("§4An error has occurred (ClientPlayerEntity.tick() [HEAD]) Message: [" + e.getMessage() + "]");
            }
        }
    }

    @Inject(method = {"tick"}, at = {@At("RETURN")})
    private void tickReturn(CallbackInfo ci) {
        try {
            Addon.e.b(C0022s.C(b.ew));
        } catch (Exception e) {
            e.printStackTrace();
            if (R.Xp.sZ.u()) {
                G.bm("§4An error has occurred (ClientPlayerEntity.tick() [RETURN]) Message: [" + e.getMessage() + "]");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Inject(method = {"sendMovementPackets"}, at = {@At("HEAD")})
    private void onSendMovementPacketsHead(CallbackInfo info) {
        rotation();
        if (h.gi.bb() && h.gi.gm.u() && this.field_3923 >= h.gi.gn.Q() - 1) {
            ((mx) this).setTicksSinceLastPositionPacketSent(50);
        }
        if (x.ML) {
            ((mx) this).setTicksSinceLastPositionPacketSent(50);
            ((mx) this).setLastYaw(999.0f);
            x.ML = false;
        } else if (Q.Vv.VO.u()) {
            double dMethod_23317 = method_23317() - this.field_3926;
            double dMethod_23318 = method_23318() - this.field_3940;
            double dMethod_23321 = method_23321() - this.field_3924;
            boolean z = (((double) (method_36454() - this.field_3941)) == 0.0d && ((double) (method_36455() - this.field_3925)) == 0.0d) ? false : true;
            if (Q.Vv.VP.u() || ((class_3532.method_41190(dMethod_23317, dMethod_23318, dMethod_23321) <= class_3532.method_33723(2.0E-4d) && this.field_3923 >= 19) || z)) {
                ((mx) this).setTicksSinceLastPositionPacketSent(50);
                ((mx) this).setLastYaw(999.0f);
            }
        }
    }

    @Inject(method = {"tick"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V", ordinal = 0)})
    private void onTickHasVehicleBeforeSendPackets(CallbackInfo info) {
        rotation();
    }

    @Unique
    private void rotation() {
        this.rotation = true;
        this.preYaw = method_36454();
        this.prePitch = method_36455();
        D dA = D.a(method_36454(), method_36455());
        Addon.e.b(dA);
        Addon.m.MU = dA.b();
        Addon.m.Eb = dA.d();
        method_36456(dA.b());
        method_36457(dA.d());
    }

    @Inject(method = {"sendMovementPackets"}, at = {@At("TAIL")})
    private void onSendMovementPacketsTail(CallbackInfo info) {
        if (this.rotation) {
            method_36456(this.preYaw);
            method_36457(this.prePitch);
            this.rotation = false;
        }
    }

    @Inject(method = {"tick"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V", ordinal = 1, shift = At.Shift.AFTER)})
    private void onTickHasVehicleAfterSendPackets(CallbackInfo info) {
        if (this.rotation) {
            method_36456(this.preYaw);
            method_36457(this.prePitch);
            this.rotation = false;
        }
    }

    @Inject(method = {"tickMovement"}, at = {@At("HEAD")})
    private void tickMovement(CallbackInfo ci) {
        Addon.e.b(B.f5a);
    }

    public xc(class_638 world, GameProfile profile) {
        super(world, profile);
        this.rotation = false;
    }
}
