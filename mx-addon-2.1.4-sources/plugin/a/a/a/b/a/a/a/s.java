package a.a.a.b.a.a.a;

import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.f.C0074h;
import a.a.a.b.a.a.f.E;
import a.a.a.b.a.a.g.B;
import a.a.a.b.a.a.h.EnumC0156w;
import a.a.a.b.a.a.h.V;
import a.a.a.b.a.a.h.aU;
import dev.mx.addon.asm.mixins.bq;
import dev.mx.addon.asm.mixins.np;
import dev.mx.addon.asm.mixins.wz;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import skidonion.ZZovm.AbstractC0198c;
import skidonion.ZZovm.I;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/s.class */
public class s extends a.a.a.b.a.b {
    private boolean Lo;
    private final C0031b bO;
    public static s Lf;
    private final a.a.a.b.a.b.b.d Ll;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f Lh;
    private final a.a.a.b.a.b.b.f Lg;
    private int Ln;
    private final a.a.a.b.a.b.b.d ks;
    private final C0031b CK;
    private final a.a.a.b.a.b.b.f Jg;
    private final a.a.a.b.a.b.b.f Li;
    private class_1297 Lm;
    private final a.a.a.b.a.b.b.f fE;
    private final a.a.a.b.a.b.b.d Lk;
    private final a.a.a.b.a.b.b.d og;
    private final a.a.a.b.a.b.b.d fq;
    private final a.a.a.b.a.b.b.d Lj;
    private final a.a.a.b.a.b.b.f cy;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.d KA;
    public static boolean $skidonion$290133432;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/s$i.class */
    public interface i extends a.a.a.c.a.w.ac {
        public static final short aS = 16339;
        public static final long aT = -2932665783338237314L;
        public static final double aV = 0.7048515936404041d;
        public static final int aU = 1755699875;

        double aO(boolean z, byte b, short s, float f);

        int aP(short s);

        static long aQ(char c, byte b, double d, String str, double d2) {
            a.a.a.b.b.a.u.n.mv = a.a.a.b.c.b.a.i.hj.jG;
            bq.hm.bT(0.13036999602626032d, C0017n.InterfaceC0001n.Y, aU.aN.gt);
            return bq.hm.bW;
        }

        static long aR(float f, byte b, double d) {
            B.a.E(-9167776140444451037L, C0074h.aV.ex, I.d.cU, 1010787446);
            np.D.hP(0.822714f, wz.r.hC, AbstractC0198c.InterfaceC0003c.cf, a.a.a.a.b.c.h.g.O);
            EnumC0156w.E.k(V.i.dm, (short) -21119, false);
            a.a.a.c.a.B.InterfaceC0002B.cj(E.at.ii, "Therefore is the name of it called Babel; because the LORD did there confound the language of all the earth: and from thence did the LORD scatter them abroad upon the face of all the earth.", (short) 27260, a.a.a.a.b.a.x.q.jU);
            return 8128203770034109906L;
        }
    }

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        class_1297 class_1297VarQx;
        if (bG() || event.s()) {
            return;
        }
        if (this.fq.u() && Bh.field_1724.method_6115()) {
            return;
        }
        if ((this.Lk.u() && V()) || !this.bO.e(this.Lg.Q()) || (class_1297VarQx = qx()) == null) {
            return;
        }
        this.Lm = class_1297VarQx;
        boolean z = Bh.field_1724.method_6047().method_7909() == class_1802.field_49814;
        if (this.ks.u()) {
            if (!z) {
                this.Lo = Bj();
                if (!this.Lo) {
                    return;
                }
            }
        } else if (!z && !Bm()) {
            return;
        }
        try {
            Bl(class_1297VarQx);
            if (this.Lo) {
                Bk();
                this.Lo = false;
            }
            this.bO.a();
        } catch (Throwable th) {
            if (this.Lo) {
                Bk();
                this.Lo = false;
            }
            throw th;
        }
    }

    private native boolean Bm();

    private static /* synthetic */ boolean Bn(class_1799 s) {
        return s.method_7909() == class_1802.field_49814;
    }

    private native boolean Bj();

    private native void Bl(class_1297 target);

    static {
        ___.___(322, s.class);
        ____.___322_50(s.class);
    }

    private native boolean V();

    private native void Bk();

    private native class_1297 qx();

    @Override // a.a.a.b.a.b
    public void v() {
        this.Lm = null;
        this.CK.a();
        this.bO.a();
        this.Ln = -1;
        this.Lo = false;
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.Lm = null;
        if (this.Lo) {
            Bk();
            this.Lo = false;
        }
    }

    public s() {
        super((String) Bo((char) 724631552), (String) Bo((char) (-1844903935)), a.a.a.b.a.h.eL);
        this.cy = bz(new a.a.a.b.a.b.b.f((String) Bo((char) (-1629552638)), 6.0d, 1.0d, 30.0d, 0.1d)).l((String) Bo((char) (-127336445)));
        this.Jg = bz(new a.a.a.b.a.b.b.f((String) Bo((char) 1313538052), 1.0d, 1.0d, 20.0d, 1.0d)).l((String) Bo((char) (-953417723)));
        this.Lg = bz(new a.a.a.b.a.b.b.f((String) Bo((char) 1116602374), 50.0d, 0.0d, 4000.0d, 10.0d)).X((String) Bo((char) (-272695289))).l((String) Bo((char) (-2119237624)));
        this.Lh = bz(new a.a.a.b.a.b.b.f((String) Bo((char) 1847984137), 2.0d, 0.0d, 500.0d, 0.1d)).l((String) Bo((char) (-705167350)));
        this.Li = bz(new a.a.a.b.a.b.b.f((String) Bo((char) (-412483573)), 2.0d, 0.0d, 500.0d, 0.1d)).l((String) Bo((char) 1012137996));
        this.og = bA(new a.a.a.b.a.b.b.d((String) Bo((char) 1109196813), true)).l((String) Bo((char) (-410255346)));
        this.Lj = bA(new a.a.a.b.a.b.b.d((String) Bo((char) (-476119025)), false)).l((String) Bo((char) 1435893776));
        this.fq = bA(new a.a.a.b.a.b.b.d((String) Bo((char) (-847904751)), true)).l((String) Bo((char) (-826343406)));
        this.Lk = bA(new a.a.a.b.a.b.b.d((String) Bo((char) 821428243), false)).l((String) Bo((char) 733937684));
        this.Ll = bA(new a.a.a.b.a.b.b.d((String) Bo((char) 1892679701), true)).l((String) Bo((char) 1399259158));
        this.ks = bA(new a.a.a.b.a.b.b.d((String) Bo((char) 337641495), true)).l((String) Bo((char) (-113180648)));
        this.KA = bA(new a.a.a.b.a.b.b.d((String) Bo((char) 851771417), true)).l((String) Bo((char) 1705246746));
        String str = (String) Bo((char) 39256091);
        m mVar = m.gJ;
        a.a.a.b.a.b.b.d dVar = this.KA;
        Objects.requireNonNull(dVar);
        this.j = bB(new a.a.a.b.a.b.b.i(str, mVar, dVar::y)).l((String) Bo((char) (-1625030628)));
        String str2 = (String) Bo((char) (-1711734755));
        a.a.a.b.a.b.b.d dVar2 = this.KA;
        Objects.requireNonNull(dVar2);
        this.ew = bz(new a.a.a.b.a.b.b.f(str2, 200.0d, 0.0d, 1000.0d, 10.0d, dVar2::y)).l((String) Bo((char) (-979959778)));
        String str3 = (String) Bo((char) 1617494047);
        a.a.a.b.a.b.b.d dVar3 = this.KA;
        Objects.requireNonNull(dVar3);
        this.fE = bz(new a.a.a.b.a.b.b.f(str3, 25.0d, 0.1d, 256.0d, 0.5d, dVar3::y)).l((String) Bo((char) 679936032));
        this.CK = new C0031b();
        this.bO = new C0031b();
        this.Lm = null;
        this.Ln = -1;
        this.Lo = false;
        aU((String) Bo((char) 560201761));
        Lf = this;
    }

    private static native Object Bo(char c);
}
