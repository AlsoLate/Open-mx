package a.a.a.b.a.a.a;

import a.a.a.a.a.a.A;
import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.c.B;
import a.a.a.b.a.a.f.C0078l;
import a.a.a.b.a.a.h.aU;
import dev.mx.addon.asm.mixins.qq;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.class_1297;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2664;
import net.minecraft.class_3417;
import net.minecraft.class_8143;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/i.class */
public class i extends a.a.a.b.a.b {
    private boolean wa;
    private final AtomicLong vQ;
    private final a.a.a.b.a.b.b.f oz;
    private final a.a.a.b.a.b.b.f vF;
    private final C0031b oj;
    private final a.a.a.b.a.b.b.d vL;
    private volatile int vR;
    private boolean vV;
    private final a.a.a.b.a.b.b.f oc;
    private final a.a.a.b.a.b.b.f vG;
    private final a.a.a.b.a.b.b.d vM;
    private int vY;
    private boolean vZ;
    private final a.a.a.b.a.b.b.f vJ;
    private boolean vU;
    private boolean vX;
    private final C0031b cK;
    private final AtomicLong vP;
    private final a.a.a.b.a.b.b.f od;
    private final a.a.a.b.a.b.b.d oe;
    private final a.a.a.b.a.b.b.d vN;
    private final a.a.a.b.a.b.b.f oy;
    private final a.a.a.b.a.b.b.f cy;
    private final a.a.a.b.a.b.b.f vH;
    private final a.a.a.b.a.b.b.f vK;
    private final AtomicReference vO;
    private final a.a.a.b.a.b.b.f oA;
    private final a.a.a.b.a.b.b.d og;
    public static i vE;
    private int vT;
    private boolean vW;
    private final a.a.a.b.a.b.b.f vI;
    private class_1297 vS;
    public static boolean $skidonion$1179386596;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/i$q.class */
    public abstract class q extends a.a.a.b.a.a.b.u.w implements B.g, a.a.a.b.a.a.d.t.h, a.a.a.a.b.c.e.mx {
        public static float jN = 0.6218679f;
        public static int jL = 2096003677;
        public static byte jM = 125;
        public boolean jK = false;

        q() {
        }

        public abstract long jI(double d, char c, byte b);

        public abstract short jH(float f);

        public static String jJ(boolean z, char c, String str) {
            C0014k.a.cw();
            aU.aN.gt = 0.5272568634081551d;
            C0078l.aD.dZ("And Pharaoh spake unto Joseph, saying, Thy father and thy brethren are come unto thee: The land of Egypt is before thee; in the best of the land make thy father and brethren to dwell; in the land of Goshen let them dwell: and if thou knowest any men of activity among them, then make them rulers over my cattle.", 3181014601379515712L, (char) 17031, a.a.a.b.c.a.D.dc, "And he said unto him, Thou knowest how I have served thee, and how thy cattle was with me.");
            qq.K.fx(a.a.a.a.b.h.g.y.nR);
            return "And they slew Hamor and Shechem his son with the edge of the sword, and took Dinah out of Shechem's house, and went out.";
        }
    }

    private native void qp(class_1297 target);

    private native void qr();

    private native int nf();

    private native void qu(double x, double y, double z);

    private native void qm();

    @Override // a.a.a.b.a.b
    public void z() {
        if (this.wa && a.a.a.b.a.a.c.g.kn != null && !a.a.a.b.a.a.c.g.kn.bb()) {
            a.a.a.b.a.a.c.g.kn.bk();
        }
        this.wa = false;
        qt();
        qw();
        qr();
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return String.format((String) qz((char) 64094208), Double.valueOf(this.vF.O()));
    }

    @a.a.a.a.a.b.b(c = avcodec.AV_CODEC_ID_PHOTOCD)
    public void ql(A event) {
        w wVar;
        if (bb() && event.R() && event.h() == Bh.field_1724 && (wVar = (w) this.vO.get()) != null && wVar.ak() <= this.vI.O()) {
            if ((event.K() * event.K()) + (event.M() * event.M()) >= 0.0025d || event.L() > 0.0d) {
                this.vQ.set(System.currentTimeMillis());
                event.O(Math.max(event.L(), this.vK.O()));
            }
        }
    }

    public static native boolean mN();

    private native void qq();

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (event.s() || !bb() || bG() || Bh.method_1562() == null) {
            return;
        }
        this.vR = Bh.field_1724.method_5628();
        if (this.vU) {
            return;
        }
        if (this.vS != null) {
            qm();
            return;
        }
        w wVar = (w) this.vO.get();
        if (wVar == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (wVar.ak() > this.vI.O()) {
            this.vO.compareAndSet(wVar, null);
            this.vP.set(0L);
            this.vQ.set(0L);
            return;
        }
        if (Bh.field_1724.method_5707(wVar.al()) > Math.pow(this.vH.O(), 2.0d)) {
            this.vO.compareAndSet(wVar, null);
            return;
        }
        long j = this.vP.get();
        long j2 = this.vQ.get();
        if ((j > 0 && ((double) (jCurrentTimeMillis - j)) <= this.vI.O()) && jCurrentTimeMillis - Math.max(wVar.s(), Math.max(j, j2)) >= this.vJ.O()) {
            if (!this.oj.e(this.od.O())) {
                this.vO.compareAndSet(wVar, null);
                return;
            }
            class_1297 class_1297VarQx = qx();
            if (class_1297VarQx == null) {
                return;
            }
            if (this.vL.u()) {
                qv();
            }
            if (this.oe.u() && Bh.field_1724.method_6047().method_7909() != class_1802.field_49814) {
                qw();
                return;
            }
            if (qy(class_1297VarQx) > this.cy.O()) {
                qw();
                return;
            }
            this.vO.compareAndSet(wVar, null);
            this.vP.set(0L);
            this.vQ.set(0L);
            this.oj.a();
            this.vS = class_1297VarQx;
            this.vT = Math.max(1, this.oc.Q());
            this.cK.a();
            qn(class_1297VarQx);
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (!bG()) {
            this.vR = Bh.field_1724.method_5628();
        }
        qr();
        this.vY = -1;
        this.vZ = false;
        this.wa = false;
        this.oj.a();
        this.cK.a();
        if (this.vN.u() && a.a.a.b.a.a.c.g.kn != null && a.a.a.b.a.a.c.g.kn.bb()) {
            a.a.a.b.a.a.c.g.kn.bl();
            this.wa = true;
        }
    }

    private native void qs();

    private native void qv();

    private native void qo();

    @a.a.a.a.a.b.b(c = avcodec.AV_CODEC_ID_PHOTOCD)
    public void qk(C0006c event) {
        w wVar;
        class_8143 class_8143VarO = event.o();
        if (!(class_8143VarO instanceof class_8143) || class_8143VarO.comp_1267() != this.vR || (wVar = (w) this.vO.get()) == null || wVar.ak() > this.vI.O()) {
            return;
        }
        this.vP.set(System.currentTimeMillis());
    }

    private native double qy(class_1297 target);

    static {
        ___.___(176, i.class);
        ____.___176_170(i.class);
    }

    private native void qn(class_1297 target);

    private native class_1297 qx();

    private native void qt();

    private native void qw();

    @a.a.a.a.a.b.b(c = avcodec.AV_CODEC_ID_PHOTOCD)
    public void qj(C0006c event) {
        if (bb()) {
            class_2664 class_2664VarO = event.o();
            if (class_2664VarO instanceof class_2664) {
                class_2664 class_2664Var = class_2664VarO;
                if (class_2664Var.method_55331() != class_3417.field_15152) {
                    return;
                }
                this.vO.set(new w(new class_243(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()), System.currentTimeMillis()));
            }
        }
    }

    public i() {
        super((String) qz((char) 851509249), (String) qz((char) 355205122), a.a.a.b.a.h.eL);
        this.vF = bz(new a.a.a.b.a.b.b.f((String) qz((char) 2088566787), 12.0d, 2.0d, 60.0d, 1.0d)).X((String) qz((char) (-1249837052))).l((String) qz((char) (-838598651)));
        this.oc = bz(new a.a.a.b.a.b.b.f((String) qz((char) (-834732026)), 1.0d, 1.0d, 10.0d, 1.0d)).l((String) qz((char) (-968818681)));
        this.vG = bz(new a.a.a.b.a.b.b.f((String) qz((char) 764477448), 350.0d, 50.0d, 2000.0d, 10.0d)).X((String) qz((char) (-1998979063))).l((String) qz((char) (-901185526)));
        this.cy = bz(new a.a.a.b.a.b.b.f((String) qz((char) 1201995787), 3.9d, 1.0d, 4.0d, 0.1d)).X((String) qz((char) (-936771580))).l((String) qz((char) 963313676));
        this.vH = bz(new a.a.a.b.a.b.b.f((String) qz((char) (-1615265779)), 3.0d, 1.0d, 6.0d, 0.1d)).X((String) qz((char) (-689307644))).l((String) qz((char) 908001294));
        this.vI = bz(new a.a.a.b.a.b.b.f((String) qz((char) (-1907294193)), 500.0d, 50.0d, 1500.0d, 10.0d)).X((String) qz((char) 1192230921)).l((String) qz((char) 292945936));
        this.vJ = bz(new a.a.a.b.a.b.b.f((String) qz((char) 818479121), 50.0d, 0.0d, 500.0d, 10.0d)).X((String) qz((char) (-2070675447))).l((String) qz((char) 2079457298));
        this.vK = bz(new a.a.a.b.a.b.b.f((String) qz((char) (-1982529517)), 0.8d, 0.0d, 2.0d, 0.05d)).X((String) qz((char) (-2086731756))).l((String) qz((char) (-695599083)));
        this.oA = bz(new a.a.a.b.a.b.b.f((String) qz((char) (-555155434)), 2.0d, 1.6d, 30.0d, 0.1d)).X((String) qz((char) (-614137852))).l((String) qz((char) 1329790999));
        this.oy = bz(new a.a.a.b.a.b.b.f((String) qz((char) 445317144), 2.0d, 0.5d, 10.0d, 0.5d)).X((String) qz((char) (-1989541884))).l((String) qz((char) (-82837479)));
        this.oz = bz(new a.a.a.b.a.b.b.f((String) qz((char) (-743047142)), 0.1d, 0.0d, 0.5d, 0.01d)).X((String) qz((char) 1935343620)).l((String) qz((char) (-1571028965)));
        this.od = bz(new a.a.a.b.a.b.b.f((String) qz((char) 873660444), 250.0d, 0.0d, 5000.0d, 10.0d)).X((String) qz((char) (-237895671))).l((String) qz((char) 1599995933));
        this.vL = bA(new a.a.a.b.a.b.b.d((String) qz((char) 1324548126), true)).l((String) qz((char) (-1984954337)));
        this.oe = bA(new a.a.a.b.a.b.b.d((String) qz((char) (-1313406944)), true)).l((String) qz((char) 863764513));
        this.og = bA(new a.a.a.b.a.b.b.d((String) qz((char) 1931280418), true)).l((String) qz((char) 1326841891));
        this.vM = bA(new a.a.a.b.a.b.b.d((String) qz((char) (-860159964)), false)).l((String) qz((char) 398458917));
        this.vN = bA(new a.a.a.b.a.b.b.d((String) qz((char) 561250342), true)).l((String) qz((char) (-1247412185)));
        this.oj = new C0031b();
        this.cK = new C0031b();
        this.vO = new AtomicReference();
        this.vP = new AtomicLong();
        this.vQ = new AtomicLong();
        this.vR = -1;
        this.vY = -1;
        aU((String) qz((char) (-1729363928)));
        vE = this;
    }

    private static native Object qz(char c);
}
