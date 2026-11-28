package a.a.a.b.a.a.f;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.T;
import a.a.a.a.a.a.U;
import a.a.a.b.a.a.h.C0127ao;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.a.a.h.aO;
import a.a.a.b.a.a.h.aP;
import dev.mx.addon.asm.accessors.gs;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.qq;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_2761;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/y.class */
public class y extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.a JG;
    public final a.a.a.b.a.b.b.f zb;
    public final a.a.a.b.a.b.b.a JJ;
    public final a.a.a.b.a.b.b.a JE;
    public final a.a.a.b.a.b.b.d JO;
    public static y JC;
    public final a.a.a.b.a.b.b.f JM;
    long JR;
    public final a.a.a.b.a.b.b.d JN;
    public final a.a.a.b.a.b.b.a JH;
    public final a.a.a.b.a.b.b.a JI;
    public final a.a.a.b.a.b.b.f JQ;
    public final a.a.a.b.a.b.b.d JP;
    public final a.a.a.b.a.b.b.d JK;
    public final a.a.a.b.a.b.b.a JD;
    public final a.a.a.b.a.b.b.d JF;
    public final a.a.a.b.a.b.b.f JL;
    public static boolean $skidonion$1776827370;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/y$g.class */
    public interface g {
        public static final double i = 0.6006323897946781d;
        public static final long f = -6945927034955025830L;
        public static final double g = 0.5403802463975227d;
        public static final int h = 1847303734;
        public static final char j = 33809;

        float a(float f2, int i2, int i3, byte b);

        static boolean c() {
            skidonion.ZZovm.D.c.kp = a.a.a.c.a.w.ac.A;
            a.a.a.b.a.a.b.u.sl.mW(a.a.a.a.b.a.x.q.jS, (byte) 16, a.a.a.b.a.a.c.m.r.nK, -905940795, 0.35121373791975086d);
            aO.s.eo(C0025v.b.dP, a.a.a.c.a.w.ac.A, false, a.a.a.b.a.a.c.m.r.nJ, a.a.a.c.a.C.o.gp);
            a.a.a.b.a.a.b.u.w.fO = C0127ao.o.aA;
            return false;
        }

        static char e(long j2, char c, short s, short s2, short s3) {
            a.a.a.b.a.a.g.R.g.bo(a.a.a.a.a.b.c.P.mR, (char) 20589);
            return gs.A.cL;
        }

        static byte d(int i2) {
            qq.K.fz(i, 4183998694923362886L, a.a.a.a.b.h.e.H.eU);
            return aP.d.mc;
        }

        static boolean b(double d) {
            a.a.a.b.a.a.d.t.h.eK();
            EnumC0138e.h.ak(gb.v.bP, -5985405039500924390L, (byte) 38);
            a.a.a.a.b.b.m.G.ku = a.a.a.a.b.a.F.go.lG;
            return true;
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            return;
        }
        this.JR = Bh.field_1687.method_8532();
        if (this.JF.u()) {
            Bh.field_1687.method_8435((long) this.zb.O());
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.JF.u()) {
            Bh.field_1687.method_8435((long) this.zb.O());
        }
    }

    @a.a.a.a.a.b.b
    public void kM(C0006c event) {
        if ((event.o() instanceof class_2761) && this.JF.u()) {
            this.JR = event.o().method_11871();
            event.p();
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (bG()) {
            return;
        }
        Bh.field_1687.method_8435(this.JR);
    }

    static {
        ___.___(299, y.class);
        ____.___299_60(y.class);
    }

    @a.a.a.a.a.b.b
    public void zx(T event) {
        if (this.JD.f) {
            event.b.method_25294(0, 0, Bh.method_22683().method_4486(), Bh.method_22683().method_4502(), this.JD.a().getRGB());
        }
    }

    public y() {
        super((String) zA((char) (-1769078784)), (String) zA((char) 1235222529), a.a.a.b.a.h.eH);
        this.JD = by(new a.a.a.b.a.b.b.a((String) zA((char) (-1981677566)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 20)).f(false));
        this.JE = by(new a.a.a.b.a.b.b.a((String) zA((char) (-2098003965)), new Color(-1, true)).f(true));
        this.JF = bA(new a.a.a.b.a.b.b.d((String) zA((char) (-1235091452)), false).B());
        String str = (String) zA((char) 2112552965);
        a.a.a.b.a.b.b.d dVar = this.JF;
        Objects.requireNonNull(dVar);
        this.zb = bz(new a.a.a.b.a.b.b.f(str, 0, 0, 24000, dVar::y));
        this.JG = by(new a.a.a.b.a.b.b.a((String) zA((char) 1236992006), new Color(13401557)).f(false));
        this.JH = by(new a.a.a.b.a.b.b.a((String) zA((char) (-256311289)), new Color(0)).f(false));
        this.JI = by(new a.a.a.b.a.b.b.a((String) zA((char) 90046472), new Color(0)).f(false));
        this.JJ = by(new a.a.a.b.a.b.b.a((String) zA((char) (-1459945463)), new Color(0)).f(false));
        this.JK = bA(new a.a.a.b.a.b.b.d((String) zA((char) (-424280054)), false).B());
        String str2 = (String) zA((char) (-1399980021));
        a.a.a.b.a.b.b.d dVar2 = this.JK;
        Objects.requireNonNull(dVar2);
        this.JL = bz(new a.a.a.b.a.b.b.f(str2, 50, 0, 1000, dVar2::y));
        String str3 = (String) zA((char) 1737818124);
        a.a.a.b.a.b.b.d dVar3 = this.JK;
        Objects.requireNonNull(dVar3);
        this.JM = bz(new a.a.a.b.a.b.b.f(str3, 100, 0, 1000, dVar3::y));
        this.JN = bA(new a.a.a.b.a.b.b.d((String) zA((char) 1283915789), false));
        this.JO = bA(new a.a.a.b.a.b.b.d((String) zA((char) 1579155470), false));
        this.JP = bA(new a.a.a.b.a.b.b.d((String) zA((char) 658964495), false).B().C(() -> {
            if (bG()) {
                return;
            }
            Bh.field_1769.method_3279();
        }));
        String str4 = (String) zA((char) (-1295187952));
        a.a.a.b.a.b.b.d dVar4 = this.JP;
        Objects.requireNonNull(dVar4);
        this.JQ = bz(new a.a.a.b.a.b.b.f(str4, 15, 0, 15, dVar4::y).Y(() -> {
            if (bG() || !this.JP.u()) {
                return;
            }
            Bh.field_1769.method_3279();
        }));
        aU((String) zA((char) 1030946833));
        JC = this;
    }

    private static native Object zA(char c);
}
