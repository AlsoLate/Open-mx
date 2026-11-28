package a.a.a.b.a.a.a;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.b.a.C0031b;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/e.class */
public class e extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f nZ;
    private final a.a.a.b.a.b.b.d of;
    private final a.a.a.b.a.b.b.f oc;
    private final a.a.a.b.a.b.b.f nY;
    private final C0031b ol;
    public static e nX;
    private final a.a.a.b.a.b.b.f od;
    private final a.a.a.b.a.b.b.d oe;
    private final a.a.a.b.a.b.b.d og;
    private final a.a.a.b.a.b.b.f ob;
    private final a.a.a.b.a.b.b.f oa;
    private final C0031b oj;
    private int oi;
    private final a.a.a.b.a.b.b.f cy;
    private final C0031b ok;
    private x oh;
    public static boolean $skidonion$564263522;

    static {
        ___.___(122, e.class);
        ____.___122_00(e.class);
    }

    private native boolean mU(class_1297 entity);

    public static native boolean mN();

    private native boolean mT();

    private native void mS(double x, double y, double z);

    private native void mO();

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.oh == x.ox) {
            return this.oi + "/" + ((int) ((this.nY.O() * 50.0d) / this.nZ.O()));
        }
        if (this.oh == x.ow) {
            return null;
        }
        return this.oh.name();
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.oh = x.ow;
        this.oi = 0;
        this.oj.a();
        this.ok.a();
        this.ol.a();
    }

    private native void mQ();

    private native class_243 mW(class_1297 target);

    private native class_1297 lC();

    private native double mV(class_1297 target);

    @a.a.a.a.a.b.b
    public void t(C0006c event) {
        if (!bG() && bb() && (event.o() instanceof class_2708)) {
            this.oh = x.ow;
            this.oi = 0;
            this.oj.a();
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.oh = x.ow;
        this.oi = 0;
    }

    private native void mR();

    @Override // a.a.a.b.a.b
    public void bq() {
        if (bG() || !bb()) {
            return;
        }
        switch (this.oh.ordinal()) {
            case 0:
                mO();
                break;
            case 1:
                mP();
                break;
            case 2:
                mQ();
                break;
        }
    }

    private native void mP();

    public e() {
        super((String) mX((char) 2053898240), a.a.a.b.a.h.eL);
        this.nY = bz(new a.a.a.b.a.b.b.f((String) mX((char) 1596588033), 10.0d, 1.0d, 100.0d, 1.0d).X((String) mX((char) (-486146046))).l((String) mX((char) (-44105725))));
        this.nZ = bz(new a.a.a.b.a.b.b.f((String) mX((char) (-1160314876)), 50.0d, 1.0d, 1000.0d, 1.0d).X((String) mX((char) 856555525)).l((String) mX((char) (-1185939450))));
        this.oa = bz(new a.a.a.b.a.b.b.f((String) mX((char) 742785031), -70.0d, -128.0d, 0.0d, 1.0d).X((String) mX((char) 48431112)).l((String) mX((char) (-1261043703))));
        this.ob = bz(new a.a.a.b.a.b.b.f((String) mX((char) (-739246070)), 10.0d, 0.0d, 100.0d, 1.0d).X((String) mX((char) 732561416)).l((String) mX((char) 2027814923)));
        this.oc = bz(new a.a.a.b.a.b.b.f((String) mX((char) (-976289780)), 3.0d, 1.0d, 10.0d, 1.0d).l((String) mX((char) (-1700331507))));
        this.od = bz(new a.a.a.b.a.b.b.f((String) mX((char) (-2040004594)), 0.0d, 0.0d, 5000.0d, 10.0d).X((String) mX((char) 1911554053)).l((String) mX((char) (-898891761))));
        this.cy = bz(new a.a.a.b.a.b.b.f((String) mX((char) (-293928944)), 6.0d, 1.0d, 10.0d, 0.1d).X((String) mX((char) (-1385299960))).l((String) mX((char) (-1071120367))));
        this.oe = bA(new a.a.a.b.a.b.b.d((String) mX((char) 81264658), true).l((String) mX((char) 1905459219)));
        this.of = bA(new a.a.a.b.a.b.b.d((String) mX((char) (-1240793068)), true).l((String) mX((char) (-1973551083))));
        this.og = bA(new a.a.a.b.a.b.b.d((String) mX((char) 984088598), true).l((String) mX((char) 1828257815)));
        this.oh = x.ow;
        this.oj = new C0031b();
        this.ok = new C0031b();
        this.ol = new C0031b();
        aU((String) mX((char) 485097496));
        nX = this;
    }

    private static native Object mX(char c);
}
