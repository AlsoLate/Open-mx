package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.M;
import a.a.a.a.b.a;
import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.b.m;
import a.a.a.b.a.a.b.G;
import a.a.a.b.a.a.d.t;
import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.f.C0078l;
import a.a.a.b.a.a.g.R;
import a.a.a.b.a.a.g.Y;
import a.a.a.b.a.a.h.aU;
import a.a.a.c.a.x;
import dev.mx.addon.asm.accessors.gs;
import java.awt.Color;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import skidonion.ZZovm.D;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/bq.class */
@Mixin({class_922.class})
public abstract class bq {

    @Unique
    private class_1309 lastEntity;

    @Unique
    private float originalYaw;

    @Unique
    private float originalHeadYaw;

    @Unique
    private float originalBodyYaw;

    @Unique
    private float originalPitch;

    @Unique
    private float originalPrevYaw;

    @Unique
    private float originalPrevHeadYaw;

    @Unique
    private float originalPrevBodyYaw;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/bq$hm.class */
    public interface hm extends R.g, G.a, M.y {
        public static final float bU = 0.27448952f;
        public static final long bW = 2867394838096671768L;
        public static final short bV = -23132;
        public static final byte bX = -109;

        long bS(float f, long j, int i, int i2);

        short bR(byte b, String str, int i, float f);

        static char bT(double d, float f, double d2) {
            C0078l.aD.dZ("And Laban called it Jegarsahadutha: but Jacob called it Galeed.", 724348595216727221L, gs.A.cI, true, "And the damsel ran, and told them of her mother's house these things.");
            aU.aN.gr(t.h.eO, 0.22493630178768265d, m.G.ku, D.c.ko, Y.g.lg);
            return (char) 37385;
        }
    }

    @Inject(method = {"render*"}, at = {@At("HEAD")})
    public void onRenderPre(class_1309 livingEntity, float f, float g, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i, CallbackInfo ci) {
        if (class_310.method_1551().field_1724 != null && livingEntity == class_310.method_1551().field_1724 && a.a.a.b.a.a.i.R.Xp.Xr.u()) {
            this.originalYaw = livingEntity.method_36454();
            this.originalHeadYaw = livingEntity.field_6241;
            this.originalBodyYaw = livingEntity.field_6283;
            this.originalPitch = livingEntity.method_36455();
            this.originalPrevYaw = livingEntity.field_5982;
            this.originalPrevHeadYaw = livingEntity.field_6259;
            this.originalPrevBodyYaw = livingEntity.field_6220;
            livingEntity.method_36456(x.CI());
            livingEntity.field_6241 = x.CH();
            livingEntity.field_6283 = x.CI();
            livingEntity.method_36457(x.CG());
            livingEntity.field_5982 = x.CL();
            livingEntity.field_6259 = x.CK();
            livingEntity.field_6220 = x.CL();
            livingEntity.field_6004 = x.CJ();
        }
        this.lastEntity = livingEntity;
    }

    @Inject(method = {"render*"}, at = {@At("TAIL")})
    public void onRenderPost(class_1309 livingEntity, float f, float g, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i, CallbackInfo ci) {
        if (class_310.method_1551().field_1724 != null && livingEntity == class_310.method_1551().field_1724 && a.a.a.b.a.a.i.R.Xp.Xr.u()) {
            livingEntity.method_36456(this.originalYaw);
            livingEntity.field_6241 = this.originalHeadYaw;
            livingEntity.field_6283 = this.originalBodyYaw;
            livingEntity.method_36457(this.originalPitch);
            livingEntity.field_5982 = this.originalPrevYaw;
            livingEntity.field_6259 = this.originalPrevHeadYaw;
            livingEntity.field_6220 = this.originalPrevBodyYaw;
            livingEntity.field_6004 = this.originalPitch;
        }
    }

    @ModifyArgs(method = {"render*"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V"))
    private void renderHook(Args args) {
        float fA = -1.0f;
        if (A.Nb.bb() && A.Nb.NB.u() && this.lastEntity != a.Bh.field_1724) {
            class_1309 class_1309Var = this.lastEntity;
            if ((class_1309Var instanceof class_1657) && !class_1309Var.method_5767()) {
                fA = C0030a.a(((float) (a.Bh.field_1724.method_5707(this.lastEntity.method_19538()) / 3.0d)) + 0.2f, 0.0f, 1.0f);
            }
        }
        if (fA != -1.0f) {
            args.set(4, Integer.valueOf(applyOpacity(fA)));
        }
    }

    @Unique
    int applyOpacity(float opacity) {
        float fMin = Math.min(1.0f, Math.max(0.0f, opacity));
        Color color = new Color(654311423);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int) (color.getAlpha() * fMin)).getRGB();
    }
}
