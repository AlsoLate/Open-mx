package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0012i;
import a.a.a.a.a.a.C0029z;
import a.a.a.a.a.a.aa;
import a.a.a.a.b.a.C;
import a.a.a.a.b.c.e;
import a.a.a.b.a.a.c.f;
import a.a.a.b.a.a.c.r;
import a.a.a.b.a.a.d.t;
import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.f.E;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.c.a;
import a.a.a.c.a.w;
import net.minecraft.class_1534;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_928;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import skidonion.ZZovm.AbstractC0198c;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ho.class */
@Mixin({class_928.class})
public class ho {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ho$d.class */
    public abstract class d extends EnumC0138e.a implements aa.T, t.h {
        public static int gV = 763414812;
        public static char gU = 64223;
        public long gT = -5416386519822945640L;
        public String gS = "And Jacob went out from Beersheba, and went toward Haran.";

        d() {
        }

        public static String gR(double d, double d2, int i) {
            a.D.cZ();
            AbstractC0198c.InterfaceC0003c.bY(false, r.i.fj, 0.04424532067374454d, E.at.ii);
            w.ac.x((byte) -42, 6829446624941918901L, (char) 1265, C0012i.AbstractC0000i.kR);
            f.he.kg();
            return C0012i.AbstractC0000i.kQ;
        }

        public static void gO(float f, String str, byte b, double d) {
        }

        public static float gP(double d) {
            return AbstractC0198c.InterfaceC0003c.cf;
        }

        public static char gQ(String str) {
            C.N.iG = (char) 48693;
            bq.hm.bT(0.7082822752970404d, 0.45863193f, 0.9964880036936687d);
            C0029z.v.jx = "And Samlah died, and Saul of Rehoboth by the river reigned in his stead.";
            a.a.a.a.b.c.f.L.kG(0.36185983812698674d, a.a.a.b.a.a.h.C.H.mA, (short) 1757, e.mx.aN);
            return (char) 32116;
        }
    }

    @Inject(at = {@At("HEAD")}, method = {"render(Lnet/minecraft/entity/decoration/painting/PaintingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, cancellable = true)
    public void render(class_1534 paintingEntity, float f, float g, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i, CallbackInfo ci) {
        if (A.Nb.bb() && A.Nb.Nj.u()) {
            ci.cancel();
        }
    }
}
