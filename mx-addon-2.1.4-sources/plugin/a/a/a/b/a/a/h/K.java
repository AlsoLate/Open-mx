package a.a.a.b.a.a.h;

import dev.mx.addon.Addon;
import dev.mx.addon.asm.mixins.ci;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.xb;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_638;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/K.class */
public class K extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.i Au;
    private final a.a.a.b.a.b.b.d Av;
    final double[] At;
    public static K As;
    public boolean Aw;
    public static boolean $skidonion$499522709;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/K$g.class */
    public abstract class g extends xb.P implements a.a.a.b.a.a.b.B.l {
        public static long kD = 333921167776761641L;
        public boolean kB = true;
        public float kC = 0.31146032f;

        g() {
        }

        public abstract short kw(long j, int i, float f);

        public static int kz(long j) {
            a.a.a.a.a.a.S.K.mg("But he refused, and said unto his master's wife, Behold, my master wotteth not what is with me in the house, and he hath committed all that he hath to my hand; There is none greater in this house than I; neither hath he kept back any thing from me but thee, because thou art his wife: how then can I do this great wickedness, and sin against God?  And it came to pass, as she spake to Joseph day by day, that he hearkened not unto her, to lie by her, or to be with her.", a.a.a.b.a.a.c.f.he.kh, a.a.a.a.b.a.F.go.lF, a.a.a.a.b.b.m.G.ku, (byte) -78);
            ci.g.mF(-1761536942, 0.9233146625410819d, (char) 32363, a.a.a.a.a.a.R.t.dH);
            EnumC0138e.a.fF(a.a.a.b.b.a.u.n.mv, a.a.a.a.b.a.F.go.lG, a.a.a.a.b.a.F.go.lF, "These are the sons of Shem, after their families, after their tongues, in their lands, after their nations.", (byte) -67);
            return a.a.a.b.a.a.a.s.i.aU;
        }

        public static double kA(boolean z, char c, long j, double d, float f) {
            C0127ao.o.av(0.6154933628433953d, 0.98888004f, a.a.a.c.a.J.f.fX);
            return 0.23944679480427167d;
        }

        public static float ky(byte b, char c) {
            return 0.62967473f;
        }

        public static String kx(String str, float f, double d, char c, int i) {
            a.a.a.b.b.a.u.n.mv = -1522288505;
            a.a.a.b.a.a.g.R.g.bn((char) 17538, gb.v.bN, 0.35441536f);
            return "And Rachel said, God hath judged me, and hath also heard my voice, and hath given me a son: therefore called she his name Dan.";
        }
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        this.Aw = false;
        if (Bh.field_1724.method_6128()) {
            return;
        }
        if ((this.Au.aq(EnumC0146m.be) && a.a.a.a.b.i.f.py(Bh.field_1724.method_24515()) != class_2246.field_9987) || Bh.field_1724.method_20448() || (this.Au.aq(EnumC0146m.bd) && Addon.n.kW(Bh.field_1724.method_24515()))) {
            for (double d : this.At) {
                for (double d2 : this.At) {
                    a.a.a.a.b.i.b bVar = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + d, Bh.field_1724.method_23318() + 1.2d, Bh.field_1724.method_23321() + d2);
                    if (tZ(bVar)) {
                        a.a.a.b.a.a.c.m.Eu.xm(bVar);
                        this.Aw = true;
                        return;
                    }
                    if (this.Av.u()) {
                        class_638 class_638Var = Bh.field_1687;
                        a.a.a.a.b.i.b bVar2 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + d, Bh.field_1724.method_23318(), Bh.field_1724.method_23321() + d2);
                        if (class_638Var.method_8320(bVar2).method_26204() == class_2246.field_10343 && tZ(bVar2)) {
                            a.a.a.b.a.a.c.m.Eu.xm(bVar2);
                            this.Aw = true;
                            return;
                        }
                    }
                }
            }
        }
    }

    public K() {
        super((String) ua((char) 1539375104), a.a.a.b.a.h.eF);
        this.At = new double[]{0.0d, 0.3d, -0.3d};
        this.Au = bB(new a.a.a.b.a.b.b.i((String) ua((char) (-1754988543)), EnumC0146m.bc));
        this.Av = bA(new a.a.a.b.a.b.b.d((String) ua((char) 1619329026), true));
        this.Aw = false;
        aU((String) ua((char) (-741277693)));
        As = this;
    }

    static {
        ___.___(203, K.class);
        ____.___203_20(K.class);
    }

    private native boolean tZ(class_2338 pos);

    private static native Object ua(char c);
}
