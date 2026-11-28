package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0022s;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_1536;
import net.minecraft.class_2338;
import net.minecraft.class_2663;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/n.class */
public class C0099n extends a.a.a.b.a.b {
    private boolean jW;
    private final a.a.a.b.a.b.b.f he;
    public final a.a.a.b.a.b.b.d jT;
    public final a.a.a.b.a.b.b.d jL;
    public final a.a.a.b.a.b.b.d jU;
    public final a.a.a.b.a.b.b.d jM;
    public final C0031b jV;
    private final C0031b dW;
    public final a.a.a.b.a.b.b.d jO;
    private final a.a.a.b.a.b.b.f jH;
    private final a.a.a.b.a.b.b.f jN;
    public final a.a.a.b.a.b.b.d jJ;
    private final a.a.a.b.a.b.b.i j;
    public final a.a.a.b.a.b.b.d jQ;
    public final a.a.a.b.a.b.b.d jS;
    static boolean jX;
    public final a.a.a.b.a.b.b.d jP;
    public final a.a.a.b.a.b.b.d jG;
    public final a.a.a.b.a.b.b.d jI;
    public final a.a.a.b.a.b.b.d jR;
    public final a.a.a.b.a.b.b.d jK;
    private final a.a.a.b.a.b.b.f jF;
    public static C0099n jE;
    public static boolean $skidonion$747901820;

    static {
        ___.___(87, C0099n.class);
        ____.___87_00(C0099n.class);
    }

    public C0099n() {
        super((String) kR((char) 725090304), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) kR((char) (-1045495807)), M.iN));
        this.jF = bz(new a.a.a.b.a.b.b.f((String) kR((char) (-1697972222)), 50, 0, 500, () -> {
            return this.j.aq(M.iO) || this.j.aq(M.iP);
        }));
        this.jG = bA(new a.a.a.b.a.b.b.d((String) kR((char) 1087897603), true, () -> {
            return this.j.aq(M.iO) || this.j.aq(M.iP);
        }).B());
        this.jH = bz(new a.a.a.b.a.b.b.f((String) kR((char) 1133379588), avcodec.AV_CODEC_ID_PHOTOCD, 0, 1000, () -> {
            return (this.j.aq(M.iO) || this.j.aq(M.iP)) && this.jG.y();
        }));
        this.jI = bA(new a.a.a.b.a.b.b.d((String) kR((char) 923402245), false, () -> {
            return this.j.aq(M.iO) || this.j.aq(M.iP);
        }));
        this.jJ = bA(new a.a.a.b.a.b.b.d((String) kR((char) 2019688454), false, () -> {
            return this.j.aq(M.iO) || this.j.aq(M.iP);
        }).B());
        this.jK = bA(new a.a.a.b.a.b.b.d((String) kR((char) 938082311), false, () -> {
            return (this.j.aq(M.iO) || this.j.aq(M.iP)) && this.jJ.y();
        }));
        this.jL = bA(new a.a.a.b.a.b.b.d((String) kR((char) (-1468792824)), false, () -> {
            return this.j.aq(M.iO);
        }));
        this.jM = bA(new a.a.a.b.a.b.b.d((String) kR((char) (-704643063)), false, () -> {
            return !this.j.aq(M.iQ);
        }));
        this.jN = bz(new a.a.a.b.a.b.b.f((String) kR((char) (-175570934)), 0.0d, 0.0d, 100.0d, 1.0d, () -> {
            return (this.j.aq(M.iQ) || this.jM.u()) ? false : true;
        }));
        this.he = bz(new a.a.a.b.a.b.b.f((String) kR((char) (-421724149)), 0.0d, 0.0d, 100.0d, 1.0d, () -> {
            return (this.j.aq(M.iQ) || this.jM.u()) ? false : true;
        }));
        this.jO = bA(new a.a.a.b.a.b.b.d((String) kR((char) (-1832124404)), false));
        this.jP = bA(new a.a.a.b.a.b.b.d((String) kR((char) 306774029), false));
        this.jQ = bA(new a.a.a.b.a.b.b.d((String) kR((char) 1487339534), false));
        this.jR = bA(new a.a.a.b.a.b.b.d((String) kR((char) (-2082799601)), false));
        this.jS = bA(new a.a.a.b.a.b.b.d((String) kR((char) 1277231120), true));
        this.jT = bA(new a.a.a.b.a.b.b.d((String) kR((char) 1963786257), true));
        this.jU = bA(new a.a.a.b.a.b.b.d((String) kR((char) (-101973998)), true));
        this.jV = new C0031b();
        this.dW = new C0031b();
        aU((String) kR((char) (-196018157)));
        jE = this;
    }

    @a.a.a.a.a.b.b
    public void kL(a.a.a.a.a.a.A event) {
        if (bG() || event.h() != Bh.field_1724 || this.j.aq(M.iQ)) {
            return;
        }
        if (!Bh.field_1724.method_52535() || this.jO.u()) {
            if (!Bh.field_1724.method_6128() || this.jP.u()) {
                switch (((M) this.j.al()).ordinal()) {
                    case 1:
                        if (!this.dW.e(this.jF.O())) {
                            return;
                        }
                        if (!a.a.a.a.b.d.b.zn() && kO() == null && (!this.jL.u() || !a.a.a.a.b.d.a.W())) {
                            return;
                        }
                        if (event.K() != 0.0d || event.M() != 0.0d) {
                            this.jW = true;
                        }
                        break;
                        break;
                    case 2:
                        if (!this.dW.e(this.jF.O()) || !a.a.a.a.b.d.b.zn()) {
                            return;
                        }
                        if (event.K() != 0.0d || event.M() != 0.0d) {
                            this.jW = true;
                        }
                        break;
                        break;
                }
                if (this.jM.u()) {
                    event.p();
                    return;
                }
                double dQ = ((double) this.jN.Q()) / 100.0d;
                double dQ2 = ((double) this.he.Q()) / 100.0d;
                event.N(event.K() * dQ);
                event.P(event.M() * dQ);
                event.O(event.L() * dQ2);
            }
        }
    }

    public native boolean kK();

    @a.a.a.a.a.b.b
    public void L(a.a.a.a.a.a.W event) {
        if (kK()) {
            event.g(Addon.m.MU, 89.0f);
        }
    }

    @a.a.a.a.a.b.b
    public void kM(C0006c event) {
        if ((event.o() instanceof class_2708) && (!this.jG.u() || this.jV.h(this.jH.Q()))) {
            this.dW.a();
        }
        if (bG()) {
            return;
        }
        if ((!Bh.field_1724.method_52535() || this.jO.u()) && this.jU.u() && (event.o() instanceof class_2663)) {
            class_2663 class_2663VarO = event.o();
            if (class_2663VarO.method_11470() == 31) {
                class_1536 class_1536VarMethod_11469 = class_2663VarO.method_11469(Bh.field_1687);
                if ((class_1536VarMethod_11469 instanceof class_1536) && class_1536VarMethod_11469.method_26957() == Bh.field_1724) {
                    event.r(true);
                }
            }
        }
    }

    private static native boolean kQ(class_2338 pos);

    @a.a.a.a.a.b.b
    public void kN(C0022s event) {
        if (bG() || event.s()) {
            return;
        }
        if (!Bh.field_1724.method_52535() || this.jO.u()) {
            if (this.jJ.u()) {
                jX = false;
                kP(Bh.field_1724.method_23317() - (((double) Bh.field_1724.method_17681()) * 0.35d), Bh.field_1724.method_23321() + (((double) Bh.field_1724.method_17681()) * 0.35d));
                kP(Bh.field_1724.method_23317() - (((double) Bh.field_1724.method_17681()) * 0.35d), Bh.field_1724.method_23321() - (((double) Bh.field_1724.method_17681()) * 0.35d));
                kP(Bh.field_1724.method_23317() + (((double) Bh.field_1724.method_17681()) * 0.35d), Bh.field_1724.method_23321() - (((double) Bh.field_1724.method_17681()) * 0.35d));
                kP(Bh.field_1724.method_23317() + (((double) Bh.field_1724.method_17681()) * 0.35d), Bh.field_1724.method_23321() + (((double) Bh.field_1724.method_17681()) * 0.35d));
            }
            if (!(a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) && this.jW) {
                if (this.dW.e(this.jF.O()) && ((this.jJ.u() && (!jX || this.jK.u())) || !a.a.a.a.b.d.b.zn())) {
                    Bh.method_1562().method_52787(new class_2828.class_2830(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), Addon.m.MU, Addon.m.Eb, Bh.field_1724.method_24828()));
                    class_2338 class_2338VarKO = kO();
                    if (class_2338VarKO != null) {
                        Bh.method_1562().method_52787(new class_2846(class_2846.class_2847.field_12973, class_2338VarKO, Bh.field_1724.method_5735().method_10153()));
                    }
                }
                this.jW = false;
            }
        }
    }

    private static native void kP(double x, double z);

    public native class_2338 kO();

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.j.aq(M.iQ)) {
            return null;
        }
        return ((M) this.j.al()).name() + ", " + (this.jM.u() ? (String) kR((char) (-1788674028)) : this.jN.Q() + "%, " + this.he.Q() + "%");
    }

    private static native Object kR(char c);
}
