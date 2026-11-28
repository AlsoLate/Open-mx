package dev.mx.addon.asm.accessors;

import a.a.a.a.a.a.C0017n;
import a.a.a.a.b.a.F;
import a.a.a.b.a.a.b.B;
import a.a.a.b.a.a.c.m;
import a.a.a.b.a.a.c.r;
import a.a.a.b.a.a.d.C0064a;
import a.a.a.b.a.a.d.t;
import a.a.a.b.a.a.g.R;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.a.a.h.U;
import a.a.a.b.a.a.h.aO;
import a.a.a.b.a.a.h.aU;
import dev.mx.addon.asm.mixins.bq;
import dev.mx.addon.asm.mixins.ci;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.oi;
import dev.mx.addon.asm.mixins.qq;
import dev.mx.addon.asm.mixins.vh;
import dev.mx.addon.asm.mixins.wz;
import dev.mx.addon.asm.mixins.xb;
import net.minecraft.class_1761;
import net.minecraft.class_481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import skidonion.ZZovm.D;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/gp.class */
@Mixin({class_481.class})
public interface gp {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/gp$kp.class */
    public abstract class kp extends C0064a.X implements B.l, aO.s, EnumC0138e.h {
        public static String ir = "And God saw the light, that it was good: and God divided the light from the darkness.";
        public static char is = 28455;

        /* JADX INFO: renamed from: io, reason: collision with root package name */
        public boolean f193io = true;
        public long iq = -1760938966910993207L;
        public int ip = -1993102436;

        kp() {
        }

        public abstract void ij(char c, String str, short s, float f);

        public static byte in(byte b, double d) {
            bq.hm.bT(0.7025044379992598d, 0.44967115f, 0.3674569250498285d);
            R.g.bo(oi.aj.ag, (char) 5255);
            xb.P.jq = 0.509486f;
            wz.r.hB = 659151468;
            return aU.aN.gu;
        }

        public static float ik() {
            qq.K.fx(true);
            m.r.nF(vh.g.ic, 0.6646895967952996d, (short) 11105, -1963383959);
            return 0.30265874f;
        }

        public static char im(char c, char c2, String str, float f) {
            t.h.eK();
            D.c.kn = gb.v.bM;
            in((byte) 30, U.f.kc);
            a.a.a.b.a.a.c.B.g.cs(C0017n.InterfaceC0001n.Y, aU.aN.gt);
            return ci.g.mK;
        }

        public static String il(short s, long j, double d, short s2, boolean z) {
            F.go.lF = -68428828;
            return r.i.fk;
        }
    }

    @Accessor("selectedTab")
    static class_1761 getSelectedTab() {
        return null;
    }
}
