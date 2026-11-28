package a.a.a.b.a.a.a;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.aa;
import a.a.a.b.a.a.h.C0123ak;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2824;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/f.class */
public class f extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f cA;
    private boolean oI;
    private final a.a.a.b.a.b.b.f dA;
    private final a.a.a.b.a.b.b.f fE;
    private final a.a.a.b.a.b.b.f cy;
    private class_1297 oJ;
    private final a.a.a.b.a.b.b.f oz;
    private final a.a.a.b.a.b.b.d oD;
    public static f ow;
    private long oH;
    private final a.a.a.b.a.b.b.f oA;
    private final a.a.a.b.a.b.b.d oE;
    private final a.a.a.b.a.b.b.d af;
    private final a.a.a.b.a.b.b.d oe;
    private final a.a.a.b.a.b.b.f oB;
    private l oF;
    private final a.a.a.b.a.b.b.d og;
    private long oG;
    private final a.a.a.b.a.b.b.f ox;
    private final a.a.a.b.a.b.b.d ep;
    private class_243 cO;
    private final a.a.a.b.a.b.b.f oy;
    private final a.a.a.b.a.b.b.d es;
    private final a.a.a.b.a.b.b.f er;
    private final a.a.a.b.a.b.b.d oC;
    private final a.a.a.b.a.b.b.f et;
    private final a.a.a.b.a.b.b.d of;
    public static boolean $skidonion$519528380;

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (bG() || event.s() || !mY()) {
            return;
        }
        if (this.oF != l.gD) {
            mZ();
        } else {
            if (System.currentTimeMillis() - this.oH < ((long) this.oB.O())) {
                return;
            }
            this.oJ = nc();
            if (this.oJ == null) {
                return;
            }
            this.oF = l.gE;
        }
    }

    private native boolean nd();

    public static native boolean mN();

    @a.a.a.a.a.b.b(c = avcodec.AV_CODEC_ID_PHOTOCD)
    public void C(Q event) {
        if (bG() || this.oI || !this.oD.u()) {
            return;
        }
        class_2824 class_2824VarO = event.o();
        if (class_2824VarO instanceof class_2824) {
            class_2824 class_2824Var = class_2824VarO;
            if (C0123ak.BZ(class_2824Var) != class_2824.class_5907.field_29172) {
                return;
            }
            class_1297 class_1297VarOx = C0123ak.ox(class_2824Var);
            class_1297 class_1297VarLC = lC();
            if (class_1297VarOx == null || class_1297VarOx != class_1297VarLC) {
                return;
            }
            event.p();
        }
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return String.format((String) ng((char) (-1880293376)), Double.valueOf(this.fE.O()));
    }

    private native class_1297 lC();

    public f() {
        super((String) ng((char) 2115108865), (String) ng((char) (-1646723070)), a.a.a.b.a.h.eL);
        this.fE = bz(new a.a.a.b.a.b.b.f((String) ng((char) (-1768554493)), 8.0d, 3.0d, 15.0d, 0.5d).X((String) ng((char) 2055929860)).l((String) ng((char) 398196741)));
        this.ox = bz(new a.a.a.b.a.b.b.f((String) ng((char) 402259974), 1.0d, 0.5d, 4.0d, 0.1d).l((String) ng((char) 1216610311)));
        this.oy = bz(new a.a.a.b.a.b.b.f((String) ng((char) (-52166648)), 2.0d, 0.5d, 6.0d, 0.1d).l((String) ng((char) (-1095499767))));
        this.oz = bz(new a.a.a.b.a.b.b.f((String) ng((char) 285868042), 0.1d, 0.0d, 0.5d, 0.01d).X((String) ng((char) (-348782588))).l((String) ng((char) 2129788939)));
        this.cy = bz(new a.a.a.b.a.b.b.f((String) ng((char) 1370882060), 6.0d, 1.0d, 7.0d, 0.1d).X((String) ng((char) 2082406404)).l((String) ng((char) (-1916338163))));
        this.oA = bz(new a.a.a.b.a.b.b.f((String) ng((char) (-376307698)), 1.5d, 0.0d, 6.0d, 0.1d).X((String) ng((char) (-1002307580))).l((String) ng((char) 1758920719)));
        this.cA = bz(new a.a.a.b.a.b.b.f((String) ng((char) (-1923350512)), 0.0d, 0.0d, 1000.0d, 10.0d).X((String) ng((char) 1830420497)).l((String) ng((char) 1464729618)));
        this.oB = bz(new a.a.a.b.a.b.b.f((String) ng((char) (-476184557)), 0.0d, 0.0d, 1000.0d, 10.0d).X((String) ng((char) 1712259089)).l((String) ng((char) 1336344596)));
        this.of = bA(new a.a.a.b.a.b.b.d((String) ng((char) 1885208597), true).l((String) ng((char) 428736534)));
        this.oe = bA(new a.a.a.b.a.b.b.d((String) ng((char) (-212860905)), true).l((String) ng((char) (-1043464168))));
        this.oC = bA(new a.a.a.b.a.b.b.d((String) ng((char) (-1355087847)), false, () -> {
            return this.oe.u();
        }).l((String) ng((char) 587464730)));
        this.oD = bA(new a.a.a.b.a.b.b.d((String) ng((char) 94109723), true).l((String) ng((char) 1157103644)));
        this.oE = bA(new a.a.a.b.a.b.b.d((String) ng((char) 797376541), true).l((String) ng((char) (-287965154))));
        this.og = bA(new a.a.a.b.a.b.b.d((String) ng((char) (-1158807521)), true).l((String) ng((char) 1933049888)));
        this.af = bA(new a.a.a.b.a.b.b.d((String) ng((char) 1956446241), true).B().l((String) ng((char) (-1266810846))));
        String str = (String) ng((char) 2103050275);
        a.a.a.b.a.b.b.d dVar = this.af;
        Objects.requireNonNull(dVar);
        this.ep = bA(new a.a.a.b.a.b.b.d(str, false, dVar::y).l((String) ng((char) 349700132)));
        this.es = bA(new a.a.a.b.a.b.b.d((String) ng((char) (-963903451)), true, () -> {
            return this.af.y() && this.ep.u();
        }).l((String) ng((char) 1440677926)));
        this.dA = bz(new a.a.a.b.a.b.b.f((String) ng((char) 1601044519), 35.0d, 0.0d, 180.0d, 1.0d, () -> {
            return this.af.y() && this.ep.u() && this.es.u();
        }).l((String) ng((char) (-1057619928))));
        this.er = bz(new a.a.a.b.a.b.b.f((String) ng((char) 1597702185), 0.2d, 0.01d, 1.0d, 0.01d, () -> {
            return this.af.y() && this.ep.u();
        }).l((String) ng((char) (-292683734))));
        this.et = bz(new a.a.a.b.a.b.b.f((String) ng((char) 1277100075), 80.0d, 0.0d, 100.0d, 1.0d, () -> {
            return this.af.y() && this.ep.u();
        }).l((String) ng((char) (-1921122260))));
        this.oF = l.gD;
        aU((String) ng((char) (-1677524947)));
        ow = this;
    }

    @a.a.a.a.a.b.b
    public void al(aa event) {
        class_1297 class_1297VarLC = lC();
        if (class_1297VarLC != null && this.af.u() && this.ep.u()) {
            this.cO = mW(class_1297VarLC);
            event.g(this.cO, this.er.P(), this.et.P());
        }
    }

    private native class_1297 nc();

    private native double mV(class_1297 target);

    private native void na();

    private native boolean mY();

    private native boolean mU(class_1297 target);

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            bl();
            return;
        }
        this.oG = 0L;
        this.oH = 0L;
        this.oI = false;
        this.oJ = null;
        this.cO = null;
        this.oF = l.gD;
    }

    private native class_243 mW(class_1297 target);

    static {
        ___.___(126, f.class);
        ____.___126_200(f.class);
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.oF = l.gD;
        this.oJ = null;
        this.cO = null;
    }

    private native boolean fP(class_243 vec);

    private native void ne(int slot);

    private native void nb(double x, double y, double z, double offset);

    private native int nf();

    private native void mZ();

    private static native Object ng(char c);
}
