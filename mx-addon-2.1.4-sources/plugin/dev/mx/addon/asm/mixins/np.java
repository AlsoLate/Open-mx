package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0012i;
import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.C0018o;
import a.a.a.a.a.a.C0029z;
import a.a.a.a.a.a.S;
import a.a.a.a.b.a.x;
import a.a.a.a.b.c.f;
import a.a.a.b.a.a.b.G;
import a.a.a.b.a.a.c.r;
import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.f.y;
import a.a.a.b.a.a.g.R;
import a.a.a.b.a.a.h.aU;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2791;
import net.minecraft.class_5269;
import net.minecraft.class_5294;
import net.minecraft.class_5321;
import net.minecraft.class_5455;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/np.class */
@Mixin({class_638.class})
public abstract class np extends class_1937 {

    @Unique
    private final class_5294 overworld;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/np$D.class */
    public abstract class D implements C0014k.a {
        public static short hS = -16607;
        public static char hU = 4384;
        public static char hR = 47705;
        public static String hT = "And Abram was fourscore and six years old, when Hagar bare Ishmael to Abram.";

        D() {
        }

        public abstract byte hO();

        public abstract char hN(boolean z, int i, short s, char c);

        public static void hP(float f, char c, float f2, short s) {
        }

        public static short hQ(long j, byte b, char c, int i, byte b2) {
            x.B.ne = R.g.br;
            f.L.kG(0.7920935977323424d, G.a.ar, S.K.mk, aU.aN.gw);
            R.g.bo((char) 4407, S.K.mm);
            r.i.fk = C0012i.AbstractC0000i.kQ;
            return (short) -28085;
        }
    }

    @Inject(method = {"tickEntity"}, at = {@At("HEAD")}, cancellable = true)
    public void onTickEntity(class_1297 entity, CallbackInfo ci) {
        a.a.a.a.a.a.G gX = a.a.a.a.a.a.G.X(entity);
        Addon.e.b(gX);
        if (gX.q()) {
            ci.cancel();
        }
    }

    @Inject(method = {"addEntity"}, at = {@At("HEAD")}, cancellable = true)
    public void onAddEntity(class_1297 entity, CallbackInfo ci) {
        C0017n c0017nV = C0017n.v(entity);
        Addon.e.b(c0017nV);
        if (c0017nV.q()) {
            ci.cancel();
        }
    }

    @Inject(method = {"removeEntity"}, at = {@At("HEAD")})
    private void hookRemoveEntity(int entityId, class_1297.class_5529 removalReason, CallbackInfo ci) {
        class_1297 class_1297VarMethod_8469 = method_8469(entityId);
        if (class_1297VarMethod_8469 == null) {
            return;
        }
        Addon.e.b(C0018o.a(class_1297VarMethod_8469, removalReason));
    }

    @Inject(method = {"addEntity"}, at = {@At("TAIL")})
    public void onAddEntityTail(class_1297 entity, CallbackInfo ci) {
        Addon.e.b(C0029z.a(entity));
    }

    @Inject(method = {"getSkyColor"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetSkyColor(class_243 cameraPos, float tickDelta, CallbackInfoReturnable info) {
        if (y.JC.bb() && y.JC.JH.f) {
            Color colorA = y.JC.JH.a();
            info.setReturnValue(new class_243(((double) colorA.getRed()) / 255.0d, ((double) colorA.getGreen()) / 255.0d, ((double) colorA.getBlue()) / 255.0d));
        }
    }

    @Inject(method = {"getCloudsColor"}, at = {@At("HEAD")}, cancellable = true)
    private void hookGetCloudsColor(float tickDelta, CallbackInfoReturnable cir) {
        if (y.JC.bb() && y.JC.JI.f) {
            Color colorA = y.JC.JI.a();
            cir.setReturnValue(new class_243(((double) colorA.getRed()) / 255.0d, ((double) colorA.getGreen()) / 255.0d, ((double) colorA.getBlue()) / 255.0d));
        }
    }

    @Inject(method = {"getDimensionEffects"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetSkyProperties(CallbackInfoReturnable info) {
        if (y.JC.bb() && y.JC.JO.u()) {
            info.setReturnValue(this.overworld);
        }
    }

    public float method_8430(float delta) {
        if (A.Nb.bb() && A.Nb.Nh.u()) {
            return 0.0f;
        }
        return super.method_8430(delta);
    }

    public float method_8478(float delta) {
        if (A.Nb.bb() && A.Nb.Nh.u()) {
            return 0.0f;
        }
        return super.method_8478(delta);
    }

    public /* bridge */ /* synthetic */ class_2791 method_8392(int i, int i2) {
        return super.method_8497(i, i2);
    }

    protected np(class_5269 properties, class_5321 registryRef, class_5455 registryManager, class_6880 dimensionEntry, Supplier profiler, boolean isClient, boolean debugWorld, long biomeAccess, int maxChainedNeighborUpdates) {
        super(properties, registryRef, registryManager, dimensionEntry, profiler, isClient, debugWorld, biomeAccess, maxChainedNeighborUpdates);
        this.overworld = new class_5294.class_5297();
    }
}
