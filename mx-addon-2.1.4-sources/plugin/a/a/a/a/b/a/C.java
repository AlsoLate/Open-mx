package a.a.a.a.b.a;

import a.a.a.a.a.a.P;
import a.a.a.a.a.a.S;
import a.a.a.b.a.a.g.Y;
import dev.mx.addon.asm.mixins.xb;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/C.class */
public final enum C extends t {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/C$N.class */
    public abstract class N implements a.a.a.b.a.a.a.s.i, P.F, skidonion.ZZovm.I.d {
        public static int iF = -1729142219;
        public static char iG = 21481;
        public byte iD = 123;
        public String iE = "And Joseph was thirty years old when he stood before Pharaoh king of Egypt. And Joseph went out from the presence of Pharaoh, and went throughout all the land of Egypt.";

        N() {
        }

        public abstract double iA(boolean z, byte b, short s, char c);

        public abstract float iB(char c, int i, char c2);

        public static void iC() {
            a.a.a.a.b.h.g.y.nO(S.K.mk, false, a.a.a.b.a.a.c.B.g.cv, Y.g.lg, "The children of Dishan are these; Uz, and Aran.");
            xb.P.jl((short) 23668, xb.P.jo);
            a.a.a.b.a.a.a.i.q.jJ(false, (char) 33910, "And he said, Who told thee that thou wast naked? Hast thou eaten of the tree, whereof I commanded thee that thou shouldest not eat? And the man said, The woman whom thou gavest to be with me, she gave me of the tree, and I did eat.");
            a.a.a.a.b.c.f.L.kG(x.B.nf, x.q.jT, (short) 30061, (byte) -40);
        }
    }

    @Override // a.a.a.a.b.a.t
    public double f(double progress) {
        return progress < 0.5d ? 4.0d * Math.pow(progress, 3.0d) : 1.0d - (Math.pow(((-2.0d) * progress) + 2.0d, 3.0d) / 2.0d);
    }

    static {
        ___.___(353, C.class);
        ____.___353_10(C.class);
    }

    private C(String str, int i) {
        super(str, i);
    }
}
