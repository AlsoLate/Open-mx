package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.P;
import a.a.a.a.b.a;
import a.a.a.a.b.a.F;
import a.a.a.b.a.a.c.C0061b;
import a.a.a.b.a.a.f.C0079m;
import a.a.a.b.a.a.f.a.b;
import a.a.a.b.a.a.f.a.f;
import a.a.a.b.a.a.f.y;
import a.a.a.b.a.a.g.R;
import a.a.a.b.a.a.h.V;
import a.a.a.c.a.EnumC0181d;
import a.a.a.c.a.w;
import dev.mx.addon.Addon;
import net.minecraft.class_1297;
import net.minecraft.class_279;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_758;
import net.minecraft.class_761;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import skidonion.ZZovm.D;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/vh.class */
@Mixin({class_761.class})
public abstract class vh {

    @Unique
    boolean renderingChams = false;

    @Unique
    boolean renderingEntity = false;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/vh$g.class */
    public abstract class g extends D.J implements P.F, y.g, w.ac {
        public static boolean ib = false;
        public static String ic = "And Abimelech said, I wot not who hath done this thing; neither didst thou tell me, neither yet heard I of it, but to day.";
        public short hZ = -27206;
        public float ia = 0.16867107f;
        public long hY = 2840351362962579257L;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected g() {
        }

        public abstract int hW(String str, char c, byte b, int i);

        public abstract int hV(byte b, String str, boolean z, long j, char c);

        public static byte hX(byte b) {
            V.i.dh(458363982, 0.11707467f, F.go.lG);
            return R.g.br;
        }
    }

    @Inject(method = {"renderEntity"}, at = {@At("HEAD")})
    private void injectChamsForEntity(class_1297 entity, double cameraX, double cameraY, double cameraZ, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, CallbackInfo ci) {
        if (C0079m.tE.bb() && C0079m.tE.tW.u()) {
            if (!C0079m.tE.pB(entity)) {
                this.renderingEntity = true;
                return;
            }
            if (this.renderingEntity) {
                a.Bh.method_22940().method_23000().method_22993();
                this.renderingEntity = false;
            }
            GL11.glEnable(32823);
            GL11.glPolygonOffset(1.0f, -1000000.0f);
            this.renderingChams = true;
        }
    }

    @Inject(method = {"renderEntity"}, at = {@At("RETURN")})
    private void injectChamsForEntityPost(class_1297 entity, double cameraX, double cameraY, double cameraZ, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, CallbackInfo ci) {
        if (C0079m.tE.bb() && C0079m.tE.tW.u() && this.renderingChams) {
            a.Bh.method_22940().method_23000().method_22993();
            GL11.glPolygonOffset(1.0f, 1000000.0f);
            GL11.glDisable(32823);
            this.renderingChams = false;
        }
    }

    @Inject(method = {"renderSky(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/render/Camera;ZLjava/lang/Runnable;)V"}, at = {@At("HEAD")}, cancellable = true)
    private void renderSkyHead(Matrix4f matrices, Matrix4f projectionMatrix, float tickDelta, class_4184 camera, boolean bl, Runnable runnable, CallbackInfo info) {
        if (f.TC == null || !f.TC.bb()) {
            return;
        }
        if (!f.TC.lt.aq(b.em)) {
            runnable.run();
        }
        class_758.method_3212();
        f.TC.HO(matrices, projectionMatrix, tickDelta);
        class_758.method_23792();
        info.cancel();
    }

    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gl/PostEffectProcessor;render(F)V", ordinal = 0), require = 0)
    void replaceShaderHook(class_279 instance, float tickDelta) {
        EnumC0181d enumC0181d = (EnumC0181d) a.a.a.b.a.a.f.w.HT.j.al();
        if (!a.a.a.b.a.a.f.w.HT.bb() || a.Bh.field_1687 == null) {
            instance.method_1258(tickDelta);
        } else {
            Addon.t.pO(enumC0181d, Addon.t.pN(enumC0181d));
        }
    }

    @ModifyArg(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/WorldRenderer;setupTerrain(Lnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/Frustum;ZZ)V"), index = 3)
    private boolean renderSetupTerrainModifyArg(boolean spectator) {
        return C0061b.ac.bb() || spectator;
    }
}
