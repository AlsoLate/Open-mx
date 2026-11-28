package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.R;
import a.a.a.a.a.a.S;
import a.a.a.a.a.b.c;
import a.a.a.a.b.a.q;
import a.a.a.a.b.c.e;
import a.a.a.b.a.a.a.s;
import a.a.a.b.a.a.e.a;
import a.a.a.b.a.a.e.n;
import a.a.a.b.a.a.f.A;
import a.a.a.b.a.a.g.B;
import a.a.a.b.a.a.h.aP;
import a.a.a.b.a.a.i.C0167h;
import a.a.a.b.c.b.a.i;
import a.a.a.c.a.C;
import dev.mx.addon.asm.accessors.sx;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_572;
import net.minecraft.class_6880;
import net.minecraft.class_8053;
import net.minecraft.class_970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ci.class */
@Mixin({class_970.class})
public class ci {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/ci$g.class */
    public class g {
        public static boolean mG = true;
        public static int mI = 1010105350;
        public static char mK = 65109;
        public static short mH = -3296;
        public static byte mJ = -44;

        public static short mF(int i, double d, char c, String str) {
            c.P.mP(aP.d.md, 0.6910976f, i.hj.jF, "And my master made me swear, saying, Thou shalt not take a wife to my son of the daughters of the Canaanites, in whose land I dwell: But thou shalt go unto my father's house, and to my kindred, and take a wife unto my son.");
            C.o.gp = mH;
            a.f.bt();
            return (short) -30062;
        }

        public static char mD(int i, byte b, double d, byte b2, char c) {
            q.K.lt = C0014k.a.cB;
            S.K.ml = e.mx.aN;
            R.t.dF((short) -15110, sx.v.gh, (byte) -106);
            xb.P.jk(C0017n.InterfaceC0001n.X);
            return a.a.a.a.b.h.e.H.eV;
        }

        public static String mE() {
            B.a.E(7056533176212989539L, "And it came to pass, when they had eaten up the corn which they had brought out of Egypt, their father said unto them, Go again, buy us a little food.", a.a.a.a.b.h.e.H.eT, s.i.aU);
            a.f.bu();
            bq.hm.bT(C0167h.u.nD, 0.1800965f, B.a.J);
            n.v.bB();
            return "And Jacob journeyed to Succoth, and built him an house, and made booths for his cattle: therefore the name of the place is called Succoth.";
        }

        public double mC(boolean z, char c, double d, int i, double d2) {
            return 0.35937556637610857d;
        }
    }

    @Inject(method = {"renderArmorParts"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderArmorParts(class_4587 matrices, class_4597 vertexConsumers, int light, class_572 model, int i, class_2960 identifier, CallbackInfo ci) {
        if (A.Nb.bb() && A.Nb.Nm.u()) {
            ci.cancel();
        }
    }

    @Inject(method = {"renderTrim"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderArmorTrim(class_6880 armorMaterial, class_4587 matrices, class_4597 vertexConsumers, int light, class_8053 trim, class_572 model, boolean leggings, CallbackInfo ci) {
        if (A.Nb.bb() && A.Nb.Nn.u()) {
            ci.cancel();
        }
    }

    @Inject(method = {"renderGlint"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderArmorGlint(class_4587 matrices, class_4597 vertexConsumers, int light, class_572 model, CallbackInfo ci) {
        if (A.Nb.bb() && A.Nb.No.u()) {
            ci.cancel();
        }
    }
}
