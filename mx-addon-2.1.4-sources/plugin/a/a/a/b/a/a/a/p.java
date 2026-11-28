package a.a.a.b.a.a.a;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.h.C0140g;
import a.a.a.b.a.a.h.D;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_2708;
import net.minecraft.class_8143;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/p.class */
public class p extends a.a.a.b.a.b {
    private boolean Jm;
    private boolean Jl;
    private long Jn;
    private final a.a.a.b.a.b.b.d Jd;
    private final a.a.a.b.a.b.b.d vM;
    private int Jj;
    private final a.a.a.b.a.b.b.f od;
    private boolean vZ;
    private final C0031b cK;
    private final a.a.a.b.a.b.b.d Ji;
    private boolean Jk;
    private volatile h Jp;
    private final a.a.a.b.a.b.b.f Jg;
    public static p Jb;
    private final a.a.a.b.a.b.b.d sZ;
    private final a.a.a.b.a.b.b.d cH;
    private final a.a.a.b.a.b.b.d vN;
    private final a.a.a.b.a.b.b.f Je;
    private UUID Jq;
    private boolean Jr;
    private boolean wa;
    private final a.a.a.b.a.b.b.d Jh;
    private final a.a.a.b.a.b.b.f Jf;
    private final a.a.a.b.a.b.b.f oa;
    private final a.a.a.b.a.b.b.f Jc;
    private int Jo;
    private final a.a.a.b.a.b.b.d vL;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f cy;
    public static boolean $skidonion$290263464;

    private native void yZ();

    private native void qv();

    public static native boolean mN();

    @a.a.a.a.a.b.b
    public void yY(C0006c event) {
        h hVar = this.Jp;
        if (!this.sZ.u() || hVar == null || System.currentTimeMillis() - hVar.d > 1200) {
            return;
        }
        class_8143 class_8143VarO = event.o();
        if (!(class_8143VarO instanceof class_8143)) {
            if (event.o() instanceof class_2708) {
                hVar.g.incrementAndGet();
                hVar.i.compareAndSet(-1L, System.currentTimeMillis() - hVar.d);
                return;
            }
            return;
        }
        class_8143 class_8143Var = class_8143VarO;
        if (class_8143Var.comp_1267() == hVar.b) {
            if (class_8143Var.comp_1269() == hVar.c || class_8143Var.comp_1270() == hVar.c) {
                hVar.f.incrementAndGet();
                hVar.h.compareAndSet(-1L, System.currentTimeMillis() - hVar.d);
            }
        }
    }

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (!event.s()) {
            mZ();
            return;
        }
        if (!this.sZ.u()) {
            this.Jp = null;
        } else {
            if (this.Jp == null || System.currentTimeMillis() - this.Jp.d < 1000) {
                return;
            }
            zg();
        }
    }

    private native void ze(class_1297 target, double destinationY);

    public p() {
        super((String) zi((char) (-1140391936)), (String) zi((char) (-1180237823)), a.a.a.b.a.h.eL);
        this.cy = bz(new a.a.a.b.a.b.b.f((String) zi((char) 1180303362), 6.0d, 1.0d, 20.0d, 0.1d)).l((String) zi((char) 585433091));
        this.j = bB(new a.a.a.b.a.b.b.i((String) zi((char) 648871940), u.mr)).l((String) zi((char) (-1469841403)));
        this.oa = bz(new a.a.a.b.a.b.b.f((String) zi((char) 1288175622), -70.0d, -500.0d, 320.0d, 1.0d, () -> {
            return this.j.aq(u.mr);
        })).l((String) zi((char) (-1939537913)));
        this.Jc = bz(new a.a.a.b.a.b.b.f((String) zi((char) (-945356792)), 60.0d, 1.0d, 500.0d, 1.0d, () -> {
            return this.j.aq(u.ms);
        }).X((String) zi((char) (-1890975735)))).l((String) zi((char) 1743716362));
        this.Jd = bA(new a.a.a.b.a.b.b.d((String) zi((char) (-1620246517)), true)).l((String) zi((char) (-1105133556)));
        this.Je = bz(new a.a.a.b.a.b.b.f((String) zi((char) 1292632077), 13.0d, 1.0d, 500.0d, 1.0d, () -> {
            return this.Jd.u();
        }).X((String) zi((char) (-405929975)))).l((String) zi((char) 395182094));
        this.Jf = bz(new a.a.a.b.a.b.b.f((String) zi((char) 999096335), 95.0d, 1.0d, 500.0d, 1.0d, () -> {
            return this.Jd.u();
        }).X((String) zi((char) 244711433))).l((String) zi((char) 1848115216));
        this.Jg = bz(new a.a.a.b.a.b.b.f((String) zi((char) 1656356881), 1.0d, 1.0d, 20.0d, 1.0d)).l((String) zi((char) (-1653276654)));
        this.od = bz(new a.a.a.b.a.b.b.f((String) zi((char) 677969939), 1.0d, 0.1d, 30.0d, 0.1d).X((String) zi((char) (-37683180)))).l((String) zi((char) 1312555029));
        this.vL = bA(new a.a.a.b.a.b.b.d((String) zi((char) (-2052521962)), true)).l((String) zi((char) (-974192617)));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) zi((char) (-2061631464)), false)).l((String) zi((char) (-352780263)));
        this.vM = bA(new a.a.a.b.a.b.b.d((String) zi((char) 1804730394), false)).l((String) zi((char) 701431835));
        this.vN = bA(new a.a.a.b.a.b.b.d((String) zi((char) (-1126105060)), true)).l((String) zi((char) (-1398079459)));
        this.Jh = bA(new a.a.a.b.a.b.b.d((String) zi((char) (-634060770)), false)).l((String) zi((char) (-135987169)));
        this.Ji = bA(new a.a.a.b.a.b.b.d((String) zi((char) (-1506607072)), false)).l((String) zi((char) 1132068897));
        this.sZ = bA(new a.a.a.b.a.b.b.d((String) zi((char) (-229375966)), false)).l((String) zi((char) 1034485795));
        this.Jj = -1;
        this.vZ = false;
        this.wa = false;
        this.Jk = false;
        this.Jl = false;
        this.cK = new C0031b();
        this.Jm = false;
        aU((String) zi((char) (-1815216092)));
        Jb = this;
    }

    private native void mZ();

    private native void qp(class_1297 target);

    private native void zg();

    private native double zc();

    private native void za();

    private native class_1297 qx();

    private native void zf(class_1297 target, int maceSlot, String swapPath, double destinationY);

    @Override // a.a.a.b.a.b
    public void v() {
        this.vZ = false;
        this.Jj = -1;
        this.Jm = false;
        this.Jn = 0L;
        this.Jp = null;
        za();
        this.Jk = false;
        this.Jl = false;
        yZ();
        if (this.vN.u() && a.a.a.b.a.a.c.g.kn != null && a.a.a.b.a.a.c.g.kn.bb()) {
            a.a.a.b.a.a.c.g.kn.bl();
            this.wa = true;
        }
        if (this.cH.u()) {
            mZ();
        }
    }

    private static native String zh(long millis);

    static {
        ___.___(294, p.class);
        ____.___294_200(p.class);
    }

    @Override // a.a.a.b.a.b
    public void z() {
        zg();
        za();
        if (this.wa && a.a.a.b.a.a.c.g.kn != null && !a.a.a.b.a.a.c.g.kn.bb()) {
            a.a.a.b.a.a.c.g.kn.bk();
        }
        this.wa = false;
        boolean z = this.Jk;
        boolean z2 = this.Jl;
        this.Jk = false;
        this.Jl = false;
        qw();
        if (z && D.wb != null && !D.wb.bb()) {
            D.wb.bk();
        }
        if (!z2 || C0140g.dZ == null || C0140g.dZ.bb()) {
            return;
        }
        C0140g.dZ.bk();
    }

    private native void qu(double x, double y, double z);

    private native void qw();

    private native boolean zd(class_1297 target, double destinationY);

    private native int nf();

    private native void zb(class_1297 target);

    private static native Object zi(char c);
}
