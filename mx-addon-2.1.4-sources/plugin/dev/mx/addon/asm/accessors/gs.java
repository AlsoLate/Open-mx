package dev.mx.addon.asm.accessors;

import a.a.a.a.a.a.C0012i;
import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.P;
import a.a.a.a.b.a.C;
import a.a.a.a.b.a.F;
import a.a.a.a.b.a.x;
import a.a.a.a.b.c.e;
import a.a.a.a.b.c.h;
import a.a.a.b.a.a.a.s;
import a.a.a.b.a.a.b.G;
import a.a.a.b.a.a.d.t;
import a.a.a.b.a.a.f.C0078l;
import a.a.a.b.a.a.f.E;
import a.a.a.b.a.a.h.U;
import a.a.a.b.b.a.u;
import a.a.a.b.c.b.a.i;
import a.a.a.c.a.B;
import a.a.a.c.a.J;
import dev.mx.addon.asm.mixins.hh;
import dev.mx.addon.asm.mixins.xb;
import net.minecraft.class_1268;
import net.minecraft.class_2879;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/gs.class */
@Mixin({class_2879.class})
public interface gs {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/gs$A.class */
    public interface A extends G.a, h.g {
        public static final float cK = 0.019608319f;
        public static final char cI = 48106;
        public static final char cL = 61568;
        public static final float cJ = 0.35258228f;

        void cE(int i, String str, short s, String str2, short s2);

        static int cF(String str, byte b, double d) {
            e.mx.aH(C0078l.aD.ed);
            a.a.a.a.a.a.A.G.iP = -7054290617617252825L;
            t.h.eK();
            C0078l.aD.dZ(C0012i.AbstractC0000i.kQ, s.i.aT, (char) 49233, hh.a.jg, "And Pharaoh said unto Joseph, In my dream, behold, I stood upon the bank of the river: And, behold, there came up out of the river seven kine, fatfleshed and well favoured; and they fed in a meadow: And, behold, seven other kine came up after them, poor and very ill favoured and leanfleshed, such as I never saw in all the land of Egypt for badness: And the lean and the ill favoured kine did eat up the first seven fat kine: And when they had eaten them up, it could not be known that they had eaten them; but they were still ill favoured, as at the beginning. So I awoke.");
            return 30536268;
        }

        static int cH(boolean z, String str) {
            i.hj.jB(C0012i.AbstractC0000i.kR, E.at.ig, s.i.aS);
            xb.P.jm = (short) 10346;
            B.InterfaceC0002B.cj(x.B.nf, J.f.fY, C0014k.a.cD, 9091792530848762528L);
            h.g.M();
            return P.F.bk;
        }

        static char cG(short s, int i, short s2, String str, float f) {
            U.f.kc = 0.8016377296473324d;
            C0014k.a.cw();
            new F.go().lx();
            new u.n().mq(C.N.iF);
            return B.InterfaceC0002B.f185cl;
        }
    }

    @Accessor("hand")
    class_1268 getHand();
}
