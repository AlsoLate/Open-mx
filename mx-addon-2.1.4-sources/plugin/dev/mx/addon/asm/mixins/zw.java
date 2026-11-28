package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.C0016m;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.M;
import a.a.a.a.a.a.S;
import a.a.a.a.b.a.x;
import a.a.a.a.b.c.d;
import a.a.a.b.a.a.a.y;
import a.a.a.b.a.a.b.G;
import a.a.a.b.a.a.h.C;
import a.a.a.b.a.a.h.C0127ao;
import a.a.a.b.a.a.h.EnumC0156w;
import a.a.a.b.a.a.h.K;
import a.a.a.b.a.a.h.aP;
import a.a.a.c.a.B;
import a.a.a.c.a.J;
import a.a.a.c.a.w;
import dev.mx.addon.Addon;
import net.minecraft.class_2338;
import net.minecraft.class_852;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/zw.class */
@Mixin({class_852.class})
public abstract class zw {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/zw$F.class */
    public interface F extends C0127ao.o, w.ac {
        public static final short ds = -30324;
        public static final boolean du = false;
        public static final float dt = 0.42976964f;

        static int dp(int i, float f, short s) {
            C.H.my(y.A.ek, x.q.jU, S.K.mm, S.K.mk);
            new d.E().lQ(C0025v.b.dN, 0.54942876f, "And Bela died, and Jobab the son of Zerah of Bozrah reigned in his stead.");
            C0025v.b.dM(B.InterfaceC0002B.ck, a.a.a.b.a.a.b.B.l.dB, (char) 39007, (short) 23057, (short) 15540);
            w.ac.w(J.f.fY, 0.7660627298653484d, (byte) 123, (byte) 106);
            return -1508035952;
        }

        static float dq(short s) {
            aP.d.md = eb.p.hK;
            return 0.4192971f;
        }

        static float dr() {
            K.g.kD = -6564500104434506681L;
            C.H.mA = M.y.bc;
            xb.P.jq = 0.9261268f;
            return dt;
        }

        /* JADX INFO: renamed from: do, reason: not valid java name */
        static float m866do(double d, float f, short s) {
            G.a.ao(0.63688326f, (char) 25476, EnumC0156w.E.s, -8531032568415637480L, 0.21375877f);
            a.a.a.a.b.a.C.N.iC();
            a.a.a.b.a.a.f.y.g.d(wz.r.hA);
            return 0.84763277f;
        }

        static boolean dn(String str, byte b) {
            B.InterfaceC0002B.ch(426887841, np.D.hT, C0014k.a.cC, false);
            wz.r.hy((char) 16225, "And now thy two sons, Ephraim and Manasseh, which were born unto thee in the land of Egypt before I came unto thee into Egypt, are mine; as Reuben and Simeon, they shall be mine.");
            return a.a.a.b.a.a.c.B.g.ct;
        }
    }

    @Inject(method = {"markClosed"}, at = {@At("HEAD")}, cancellable = true)
    private void onMarkClosed(class_2338 pos, CallbackInfo info) {
        if (((C0016m) Addon.e.b(C0016m.u())).q()) {
            info.cancel();
        }
    }
}
