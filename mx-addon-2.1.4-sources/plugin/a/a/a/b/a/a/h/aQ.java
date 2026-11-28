package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/aQ.class */
public class aQ extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d WT;
    private final a.a.a.b.a.b.b.f cf;
    public final a.a.a.b.a.b.b.f bJ;
    private final a.a.a.b.a.b.b.d bG;
    private final a.a.a.b.a.b.b.d WN;
    private final a.a.a.b.a.b.b.d fl;
    private final a.a.a.b.a.b.b.f eg;
    private final a.a.a.b.a.b.b.d os;
    private final a.a.a.b.a.b.b.d af;
    private final a.a.a.b.a.b.b.d fp;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.i WF;
    private final a.a.a.b.a.b.b.d bK;
    private final a.a.a.b.a.b.b.d WJ;
    private final a.a.a.b.a.b.b.d cd;
    public static aQ WE;
    final ArrayList WI;
    public class_1657 jc;
    private final a.a.a.b.a.b.b.d bI;
    private final a.a.a.b.a.b.b.d WM;
    private final a.a.a.b.a.b.b.d WR;
    private final a.a.a.b.a.b.b.d WL;
    private final a.a.a.b.a.b.b.d eH;
    private final a.a.a.b.a.b.b.d WV;
    private final a.a.a.b.a.b.b.d WU;
    int cg;
    private final C0031b O;
    private final a.a.a.b.a.b.b.d WQ;
    private final a.a.a.b.a.b.b.e eu;
    private final a.a.a.b.a.b.b.d WS;
    private final a.a.a.b.a.b.b.d WK;
    final ArrayList WH;
    private final a.a.a.b.a.b.b.i WG;
    private final a.a.a.b.a.b.b.d ot;
    private final a.a.a.b.a.b.b.d eo;
    public final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.d WP;
    private final a.a.a.b.a.b.b.d WO;
    public static boolean $skidonion$2110380234;

    private native void Ka(class_1657 target);

    private native void rN(class_2338 pos);

    public native class_2338 rL(class_2338 pos);

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        this.WH.clear();
        this.WI.clear();
        this.cg = 0;
        this.jc = null;
        if (!this.WV.u() || Bh.field_1724.method_24828()) {
            if (!this.bK.u() || a.a.a.a.b.d.b.zk()) {
                if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
                    return;
                }
                if (this.bG.u() && a.a.a.a.b.d.b.bH()) {
                    return;
                }
                if (!(a.a.a.b.a.a.c.g.kn.bb() && a.a.a.b.a.a.c.g.kn.kZ()) && this.O.h((long) this.bA.O())) {
                    if (this.WF.al() == aU.pj) {
                        this.jc = a.a.a.a.b.l.b.Ec(this.ew.O());
                        if (this.jc != null) {
                            Ka(this.jc);
                            return;
                        } else {
                            if (this.eH.u()) {
                                bl();
                                return;
                            }
                            return;
                        }
                    }
                    if (this.WF.al() == aU.pk) {
                        boolean z = false;
                        Iterator it = a.a.a.a.b.l.b.DT(this.ew.O()).iterator();
                        while (it.hasNext()) {
                            z = true;
                            this.jc = (class_1657) it.next();
                            Ka(this.jc);
                        }
                        if (z) {
                            return;
                        }
                        if (this.eH.u()) {
                            bl();
                        }
                        this.jc = null;
                    }
                }
            }
        }
    }

    static {
        ___.___(465, aQ.class);
        ____.___465_40(aQ.class);
    }

    public aQ() {
        super((String) Ki((char) (-2035482624)), a.a.a.b.a.h.eF);
        this.bA = bz(new a.a.a.b.a.b.b.f((String) Ki((char) 1034616833), 100, 0, 500).X((String) Ki((char) 1000144898)));
        this.WF = bB(new a.a.a.b.a.b.b.i((String) Ki((char) 1740111875), aU.pj));
        this.WG = bB(new a.a.a.b.a.b.b.i((String) Ki((char) (-768016380)), EnumC0138e.Z));
        this.WH = new ArrayList();
        this.WI = new ArrayList();
        this.O = new C0031b();
        this.eg = bz(new a.a.a.b.a.b.b.f((String) Ki((char) 1958477829), 4.0d, 1.0d, 6.0d).X((String) Ki((char) 1098514438)));
        this.cf = bz(new a.a.a.b.a.b.b.f((String) Ki((char) 1733230599), 1, 1, 8));
        this.bJ = bz(new a.a.a.b.a.b.b.f((String) Ki((char) 257753096), 2.0d, 0.0d, 50.0d, 1.0d));
        this.af = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-1270743031)), true));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) Ki((char) 1919614986), true));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) Ki((char) (-1569718261)), 5.0d, 1.0d, 8.0d).X((String) Ki((char) (-824180730))));
        this.cd = bA(new a.a.a.b.a.b.b.d((String) Ki((char) 1128792076), false));
        this.WJ = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-909180915)), true));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) Ki((char) 595132430), true));
        this.WK = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-718995441)), false));
        this.WL = bA(new a.a.a.b.a.b.b.d((String) Ki((char) 1644953616), false));
        this.fl = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-847839215)), true));
        this.WM = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-1483472878)), false));
        String str = (String) Ki((char) 213647379);
        a.a.a.b.a.b.b.d dVar = this.WM;
        Objects.requireNonNull(dVar);
        this.WN = bA(new a.a.a.b.a.b.b.d(str, false, dVar::u));
        this.os = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-656867308)), true));
        this.WO = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-552927211)), true));
        this.WP = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-1711669226)), true));
        String str2 = (String) Ki((char) 568786967);
        a.a.a.b.a.b.b.d dVar2 = this.WP;
        Objects.requireNonNull(dVar2);
        this.WQ = bA(new a.a.a.b.a.b.b.d(str2, false, dVar2::u));
        this.ot = bA(new a.a.a.b.a.b.b.d((String) Ki((char) 1437007896), true));
        String str3 = (String) Ki((char) 105119769);
        a.a.a.b.a.b.b.d dVar3 = this.ot;
        Objects.requireNonNull(dVar3);
        this.bI = bA(new a.a.a.b.a.b.b.d(str3, false, dVar3::u));
        String str4 = (String) Ki((char) (-2085814246));
        a.a.a.b.a.b.b.d dVar4 = this.ot;
        Objects.requireNonNull(dVar4);
        this.WR = bA(new a.a.a.b.a.b.b.d(str4, false, dVar4::u));
        this.WS = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-1021575141)), false));
        this.WT = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-792395748)), true));
        this.eo = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-996147171)), false));
        this.WU = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-1424621538)), false));
        this.fp = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-328466401)), true));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) Ki((char) 2135359520), true));
        this.WV = bA(new a.a.a.b.a.b.b.d((String) Ki((char) (-181338079)), true));
        this.eu = bD(new a.a.a.b.a.b.b.e((String) Ki((char) 1217265698), -1).l((String) Ki((char) (-1703149533))));
        this.cg = 0;
        aU((String) Ki((char) (-1500708828)));
        WE = this;
    }

    public native class_2338 Kc(class_2338 pos, class_2350 ignore);

    private native void Ke(class_2338 pos, boolean anchor, boolean sand, boolean web);

    private native void ci(int slot);

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.jc != null) {
            return this.jc.method_5477().getString();
        }
        return null;
    }

    private native void Kb(class_1657 player, class_2338 pos);

    private native int Kg();

    private native int Kf();

    private native boolean Kd(class_2338 pos);

    private native int Kh();

    private native int cl();

    private static native Object Ki(char c);
}
