package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0018o;
import a.a.a.a.a.a.C0019p;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.lz;
import java.util.Iterator;
import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_1313;
import net.minecraft.class_1671;
import net.minecraft.class_1713;
import net.minecraft.class_1770;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2708;
import net.minecraft.class_2848;
import net.minecraft.class_2886;
import net.minecraft.class_746;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/P.class */
public class P extends a.a.a.b.a.b {
    private int Ep;
    public final a.a.a.b.a.b.b.f DA;
    private final a.a.a.b.a.b.b.d DK;
    public final a.a.a.b.a.b.b.f DG;
    private double DW;
    public final a.a.a.b.a.b.b.d Ds;
    private final a.a.a.b.a.b.b.d DL;
    private static final int El = 0;
    private float Eg;
    public final a.a.a.b.a.b.b.i j;
    public final a.a.a.b.a.b.b.d Dm;
    public final a.a.a.b.a.b.b.d DB;
    public final a.a.a.b.a.b.b.d DF;
    public final a.a.a.b.a.b.b.b Dr;
    public final a.a.a.b.a.b.b.f DE;
    private final a.a.a.b.a.b.b.d bG;
    private final a.a.a.b.a.b.b.d DQ;
    public final a.a.a.b.a.b.b.f DD;
    boolean cP;
    public final a.a.a.b.a.b.b.d DJ;
    public final a.a.a.b.a.b.b.f ad;
    private final a.a.a.b.a.b.b.d Dq;
    private boolean Es;
    public final a.a.a.b.a.b.b.d Du;
    public final a.a.a.b.a.b.b.d DH;
    public final a.a.a.b.a.b.b.f Dy;
    public final a.a.a.b.a.b.b.f DN;
    boolean Ec;
    private final a.a.a.b.a.b.b.f DT;
    private boolean Er;
    private boolean Ea;
    int Ed;
    public final a.a.a.b.a.b.b.f Dz;
    private final a.a.a.b.a.b.b.f zn;
    public final a.a.a.b.a.b.b.f DC;
    private int Eq;
    private final a.a.a.b.a.b.b.f AS;
    private final a.a.a.b.a.b.b.f DO;
    public final a.a.a.b.a.b.b.f DI;
    private static final int Ek = 0;
    private final a.a.a.b.a.b.b.f Do;
    private boolean En;
    public static P JB;
    private double Ei;
    private final C0031b DY;
    public final a.a.a.b.a.b.b.d bK;
    public final C0031b cJ;
    private int Eo;
    float DZ;
    public final a.a.a.b.a.b.b.d Dv;
    public final a.a.a.b.a.b.b.d Dn;
    private boolean Ee;
    private int Et;
    private double Eh;
    private final a.a.a.b.a.b.b.d DM;
    private final C0031b DV;
    public final a.a.a.b.a.b.b.f Dx;
    private boolean DX;
    private final a.a.a.b.a.b.b.d Dp;
    float Eb;
    private final a.a.a.b.a.b.b.d bx;
    private final a.a.a.b.a.b.b.f pd;
    public final a.a.a.b.a.b.b.d DU;
    private boolean Ej;
    float gu;
    private final a.a.a.b.a.b.b.f bA;
    private float Ef;
    private final a.a.a.b.a.b.b.f DS;
    private final a.a.a.b.a.b.b.d DP;
    private static final double Em = 0.0d;
    private final a.a.a.b.a.b.b.f DR;
    public final a.a.a.b.a.b.b.f Dw;
    public final a.a.a.b.a.b.b.d Dt;
    public static boolean $skidonion$1733856377;

    private native void wU(double motionX, double motionZ);

    public static native boolean wp(class_746 player);

    static {
        ___.___(297, P.class);
        ____.___297_30(P.class);
    }

    public static native boolean wv(class_746 player);

    private native void wD();

    private native double tb(double start, double end, double delta);

    private native void wZ();

    protected final native class_243 wH(float pitch, float yaw);

    private native boolean wA();

    private native boolean wy();

    private static /* synthetic */ class_2596 xd(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    private native double wM();

    private native boolean wE();

    private native void wC();

    private native double wO();

    private native void wG();

    private native void wN(double f);

    private native boolean wB();

    private native double wY();

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        if (bG()) {
            return;
        }
        wV();
        wD();
        wG();
        if (wB()) {
            Bh.field_1724.method_36457(-45.0f);
        }
        xb();
        this.Ec = false;
        if (this.Dn.u()) {
            this.Ea = a.a.a.a.b.d.c.xO(class_1802.field_8833) != -1;
        } else {
            this.Ea = false;
            Iterator it = Bh.field_1724.method_5661().iterator();
            while (it.hasNext()) {
                if (((class_1799) it.next()).method_7909() instanceof class_1770) {
                    this.Ea = true;
                    break;
                }
            }
            if (this.Dm.u() && !Bh.field_1724.method_24828() && this.Ea) {
                this.Ec = true;
                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 6, 0, class_1713.field_7790, Bh.field_1724);
                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 6, 0, class_1713.field_7790, Bh.field_1724);
                Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12982));
                if (this.Dp.u()) {
                    Bh.field_1724.method_23669();
                }
            }
            if (this.j.aq(Z.la)) {
                Bh.field_1724.setLastJumpCooldown(0);
                return;
            }
        }
        double dMethod_23317 = Bh.field_1724.method_23317() - Bh.field_1724.field_6014;
        double dMethod_23318 = Bh.field_1724.method_23318() - Bh.field_1724.field_6036;
        double dMethod_23321 = Bh.field_1724.method_23321() - Bh.field_1724.field_5969;
        double dSqrt = ((Math.sqrt(((dMethod_23317 * dMethod_23317) + (dMethod_23321 * dMethod_23321)) + (dMethod_23318 * dMethod_23318)) / 1000.0d) / 1.388888888888889E-5d) * ((double) Addon.s.d());
        if (this.j.al() == Z.kZ) {
            wx();
        }
        if (!this.Dn.u()) {
            if (wz()) {
                wo();
                this.cJ.a();
            }
            if (xc() || !this.Ea) {
                return;
            }
            this.cJ.g(99999999L);
            if (Bh.field_1724.method_24828() || !this.DL.u() || Bh.field_1724.method_18798().method_10214() >= 0.0d || this.Dm.u() || !this.DV.h((long) (1000.0d * this.zn.O()))) {
                return;
            }
            this.DV.a();
            Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12982));
            if (this.Dp.u()) {
                Bh.field_1724.method_23669();
                return;
            }
            return;
        }
        if (Bh.field_1724.method_24828()) {
            return;
        }
        this.Ed++;
        if (this.Ed <= this.Do.O()) {
            return;
        }
        int iPv = a.a.a.a.b.d.c.pv(class_1802.field_8833);
        if (iPv != -1) {
            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 6, iPv, class_1713.field_7791, Bh.field_1724);
            Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12982));
            Bh.field_1724.method_23669();
            if (wz()) {
                wo();
                this.cJ.a();
            }
            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 6, iPv, class_1713.field_7791, Bh.field_1724);
            this.Ed = 0;
            return;
        }
        int iXO = a.a.a.a.b.d.c.xO(class_1802.field_8833);
        if (iXO != -1) {
            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, iXO, 0, class_1713.field_7790, Bh.field_1724);
            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 6, 0, class_1713.field_7790, Bh.field_1724);
            Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12982));
            Bh.field_1724.method_23669();
            if (wz()) {
                wo();
                this.cJ.a();
            }
            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 6, 0, class_1713.field_7790, Bh.field_1724);
            Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, iXO, 0, class_1713.field_7790, Bh.field_1724);
            this.Ed = 0;
        }
    }

    private native void wx();

    private static native boolean ww(class_746 player);

    @a.a.a.a.a.b.b
    private void G(C0025v event) {
        if (!bG() && this.j.aq(Z.la) && this.Ea) {
            if (this.Dv.u()) {
                Bh.field_1690.field_1903.method_23481(true);
            }
            if (!event.s()) {
                if (wv(Bh.field_1724) && this.bx.u()) {
                    Bh.field_1724.method_5728(true);
                    return;
                }
                return;
            }
            if (!xc()) {
                Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12982));
            }
            if (!wv(Bh.field_1724) || this.bx.u()) {
                return;
            }
            if (xc()) {
                Bh.field_1724.method_5728(Bh.field_1724.method_24828());
            } else {
                Bh.field_1724.method_5728(true);
            }
        }
    }

    private native void wP(double f);

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((Z) this.j.al()).name();
    }

    private native void wR(double f);

    private native boolean wS();

    private native boolean wz();

    @Override // a.a.a.b.a.b
    public void z() {
        wZ();
        wW();
        wC();
        if (!bG() && this.DU.u()) {
            Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12984));
        }
    }

    private native double wX();

    @a.a.a.a.a.b.b
    public void fE(C0018o event) {
        if (this.Eq == -1 || event.b().method_5628() != this.Eq) {
            return;
        }
        wC();
    }

    @a.a.a.a.a.b.b
    private void t(C0006c event) {
        if (bG()) {
            return;
        }
        if (this.j.aq(Z.la) && this.Ea && (event.o() instanceof class_2708)) {
            Bh.field_1724.method_23670();
        }
        if (this.j.al() == Z.kY && this.DB.u() && (event.o() instanceof class_2708)) {
            this.Es = true;
            this.Et = 3;
        }
    }

    public native boolean xc();

    @a.a.a.a.a.b.b
    public void oK(a.a.a.a.a.a.G event) {
        if (bG() || !wE()) {
            return;
        }
        lz lzVarH = event.h();
        if (lzVarH instanceof class_1671) {
            lz lzVar = (class_1671) lzVarH;
            if (lzVar.getShooter() == Bh.field_1724 && lzVar.method_18798().field_1351 > 0.05d) {
                this.Eq = lzVar.method_5628();
                this.Er = true;
            }
        }
    }

    private native void xb();

    public native class_243 wI(float tickDelta);

    @a.a.a.a.a.b.b(c = -9999)
    public void wF(a.a.a.a.a.a.W event) {
        if (bG()) {
            return;
        }
        if (wB()) {
            event.e(-45.0f);
            return;
        }
        if (!this.j.aq(Z.ld)) {
            if (this.j.aq(Z.le)) {
                if (xc()) {
                    event.e(this.Eg);
                    return;
                }
                return;
            } else {
                if (this.j.aq(Z.la) && xc()) {
                    event.e(this.pd.P());
                    return;
                }
                return;
            }
        }
        if (xc()) {
            if (a.a.a.a.b.d.a.V()) {
                if (Bh.field_1690.field_1903.method_1434()) {
                    this.Eb = -45.0f;
                } else if (Bh.field_1690.field_1832.method_1434()) {
                    this.Eb = 45.0f;
                } else {
                    this.Eb = -1.9f;
                    if (this.DQ.u()) {
                        wP(0.0d);
                    }
                }
            } else if (Bh.field_1690.field_1903.method_1434()) {
                this.Eb = -89.0f;
            } else if (Bh.field_1690.field_1832.method_1434()) {
                this.Eb = 89.0f;
            } else if (this.DQ.u()) {
                wP(0.0d);
            }
            if (Bh.field_1690.field_1894.method_1434() || Bh.field_1690.field_1881.method_1434() || Bh.field_1690.field_1913.method_1434() || Bh.field_1690.field_1849.method_1434()) {
                this.gu = aj.Ku(Bh.field_1724.method_36454());
            } else if (this.DQ.u()) {
                wN(0.0d);
                wR(0.0d);
            }
            event.c(this.gu);
            event.e(this.Eb);
        }
    }

    private static /* synthetic */ class_2596 xf(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    private native void xa();

    private native void wW();

    @a.a.a.a.a.b.b
    private void C(a.a.a.a.a.a.Q event) {
        if (!bG() && this.j.aq(Z.la) && this.Ea && (event.o() instanceof class_2848) && event.o().method_12365().equals(class_2848.class_2849.field_12982) && !this.bx.u()) {
            Bh.field_1724.method_5728(true);
        }
    }

    @a.a.a.a.a.b.b
    public void wL(C0019p event) {
        if (bG() || !this.Ea || !xc() || event.s()) {
            return;
        }
        if (this.Dn.u() && wA()) {
            if (!(Bh.field_1690.field_1894.method_1434() || Bh.field_1690.field_1881.method_1434() || Bh.field_1690.field_1913.method_1434() || Bh.field_1690.field_1849.method_1434() || Bh.field_1690.field_1903.method_1434() || Bh.field_1690.field_1832.method_1434())) {
                Bh.field_1724.method_18800(0.0d, Bh.field_1724.method_18798().field_1351, 0.0d);
                event.p();
                return;
            }
        }
        if ((this.j.aq(Z.lb) || (this.j.aq(Z.ld) && this.DP.u())) && !a.a.a.a.b.d.a.V() && !Bh.field_1690.field_1903.method_1434() && !Bh.field_1690.field_1832.method_1434()) {
            event.p();
            return;
        }
        if (this.j.al() == Z.kY) {
            if (this.DB.u() && wS()) {
                event.p();
                Bh.field_1724.method_5784(class_1313.field_6308, Bh.field_1724.method_18798());
                return;
            }
            double dWX = wX();
            if (this.Dq.u()) {
                if (Bh.field_1690.field_1832.method_1434() && Bh.field_1724.field_3913.field_3904) {
                    wP(0.0d);
                } else if (Bh.field_1690.field_1832.method_1434()) {
                    wP(-this.DO.O());
                } else if (Bh.field_1724.field_3913.field_3904) {
                    wP(this.Dy.O());
                } else {
                    wP((-3.0E-11d) * this.Dz.O());
                }
                double[] dArrAa = a.a.a.a.b.d.a.aa(dWX);
                wN(dArrAa[0]);
                wR(dArrAa[1]);
                return;
            }
            class_243 class_243VarWI = wI(Bh.method_60646().method_60637(true));
            double dSqrt = Math.sqrt((class_243VarWI.field_1352 * class_243VarWI.field_1352) + (class_243VarWI.field_1350 * class_243VarWI.field_1350));
            double dSqrt2 = Math.sqrt((wM() * wM()) + (wQ() * wQ()));
            if (Bh.field_1724.field_3913.field_3903) {
                wP(-this.DO.O());
            } else if (!Bh.field_1724.field_3913.field_3904) {
                wP((-3.0E-11d) * this.Dz.O());
            }
            if (Bh.field_1724.field_3913.field_3904) {
                if (dSqrt2 > this.Dx.O() / this.Dx.T()) {
                    double d = dSqrt2 * 0.01325d;
                    wP(wO() + (d * this.Dy.O()));
                    wN(wM() - ((class_243VarWI.field_1352 * d) / dSqrt));
                    wR(wQ() - ((class_243VarWI.field_1350 * d) / dSqrt));
                } else {
                    double[] dArrAa2 = a.a.a.a.b.d.a.aa(dWX);
                    wN(dArrAa2[0]);
                    wR(dArrAa2[1]);
                }
            }
            if (dSqrt > 0.0d) {
                wN(wM() + ((((class_243VarWI.field_1352 / dSqrt) * dSqrt2) - wM()) * 0.1d));
                wR(wQ() + ((((class_243VarWI.field_1350 / dSqrt) * dSqrt2) - wQ()) * 0.1d));
            }
            if (!Bh.field_1724.field_3913.field_3904) {
                double[] dArrAa3 = a.a.a.a.b.d.a.aa(dWX);
                wN(dArrAa3[0]);
                wR(dArrAa3[1]);
            }
            if (a.a.a.b.a.a.h.Y.Hq.bb() && a.a.a.b.a.a.h.Y.Hq.yu()) {
                class_241 class_241VarYv = a.a.a.b.a.a.h.Y.Hq.yv();
                wN(((double) class_241VarYv.field_1343) * dWX);
                wR(((double) class_241VarYv.field_1342) * dWX);
                float fYw = a.a.a.b.a.a.h.Y.Hq.yw();
                if (fYw > 0.0f) {
                    wP(((double) fYw) * this.Dy.O());
                } else if (fYw < 0.0f) {
                    wP(((double) fYw) * this.Dz.O());
                }
            }
            if (!this.DJ.u()) {
                if (this.DH.u()) {
                    xa();
                } else {
                    wP(wO() * 0.9900000095367432d);
                    wN(wM() * 0.9800000190734863d);
                    wR(wQ() * 0.9900000095367432d);
                }
            }
            double dSqrt3 = Math.sqrt((wM() * wM()) + (wQ() * wQ()));
            if (this.DF.u() && dSqrt3 > this.DG.O()) {
                wN((wM() * this.DG.O()) / dSqrt3);
                wR((wQ() * this.DG.O()) / dSqrt3);
            }
            event.p();
            Bh.field_1724.method_5784(class_1313.field_6308, Bh.field_1724.method_18798());
        }
    }

    @a.a.a.a.a.b.b
    public native void wK(C0019p event);

    private native double wQ();

    public P() {
        super((String) a((char) 1059258368), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) a((char) 646250497), Z.kY)).l((String) a((char) (-381485054)));
        this.Dm = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1373306877)), false)).l((String) a((char) 313393156));
        this.Dn = bA(new a.a.a.b.a.b.b.d((String) a((char) 1405747205), false).B()).l((String) a((char) (-1459748858)));
        String str = (String) a((char) (-250609657));
        a.a.a.b.a.b.b.d dVar = this.Dn;
        Objects.requireNonNull(dVar);
        this.Do = bz(new a.a.a.b.a.b.b.f(str, 0.0d, 0.0d, 20.0d, 1.0d, dVar::y)).l((String) a((char) 537329672));
        this.Dp = bA(new a.a.a.b.a.b.b.d((String) a((char) (-29425655)), false, () -> {
            return !this.j.aq(Z.la);
        })).l((String) a((char) 163053578));
        this.Dq = bA(new a.a.a.b.a.b.b.d((String) a((char) 511967243), false).B()).l((String) a((char) (-1997144052)));
        String str2 = (String) a((char) (-1572077555));
        a.a.a.b.a.b.b.d dVar2 = this.Dq;
        Objects.requireNonNull(dVar2);
        this.Dr = bC(new a.a.a.b.a.b.b.b(str2, -1, dVar2::y)).l((String) a((char) 1383268366));
        String str3 = (String) a((char) (-1321009137));
        a.a.a.b.a.b.b.d dVar3 = this.Dq;
        Objects.requireNonNull(dVar3);
        this.Ds = bA(new a.a.a.b.a.b.b.d(str3, true, dVar3::y)).l((String) a((char) 594083856));
        String str4 = (String) a((char) (-1382809583));
        a.a.a.b.a.b.b.d dVar4 = this.Dq;
        Objects.requireNonNull(dVar4);
        this.bK = bA(new a.a.a.b.a.b.b.d(str4, true, dVar4::y)).l((String) a((char) 1130364946));
        String str5 = (String) a((char) 1953562643);
        a.a.a.b.a.b.b.d dVar5 = this.Dq;
        Objects.requireNonNull(dVar5);
        this.Dt = bA(new a.a.a.b.a.b.b.d(str5, true, dVar5::y)).l((String) a((char) (-1634074604)));
        String str6 = (String) a((char) 554762261);
        a.a.a.b.a.b.b.d dVar6 = this.Dq;
        Objects.requireNonNull(dVar6);
        this.bG = bA(new a.a.a.b.a.b.b.d(str6, true, dVar6::y)).l((String) a((char) 1523449878));
        this.Du = bA(new a.a.a.b.a.b.b.d((String) a((char) 1375731735), true)).l((String) a((char) (-1365573608)));
        this.Dv = bA(new a.a.a.b.a.b.b.d((String) a((char) 1376190489), true, () -> {
            return this.j.aq(Z.la);
        })).l((String) a((char) (-1139605478)));
        this.Dw = bz(new a.a.a.b.a.b.b.f((String) a((char) 1113849883), 0.0d, 0.0d, 90.0d, 1.0E-4d, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) (-829947876)));
        this.Dx = bz(new a.a.a.b.a.b.b.f((String) a((char) 701693981), 1.0d, 0.0d, 10.0d, 1.0E-4d, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) (-721944546)));
        this.Dy = bz(new a.a.a.b.a.b.b.f((String) a((char) 2097414175), 3.2d, 0.1d, 10.0d, 1.0E-4d, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) (-2006450144)));
        this.Dz = bz(new a.a.a.b.a.b.b.f((String) a((char) 90964001), 1.0d, 0.0d, 10.0d, 1.0E-4d, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) (-945684446)));
        this.ad = bz(new a.a.a.b.a.b.b.f((String) a((char) (-672661469)), 1.0d, 0.10000000149011612d, 10.0d, 1.0E-4d, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) 68550692));
        this.DA = bz(new a.a.a.b.a.b.b.f((String) a((char) 1646788645), 0.0d, 0.0d, 1.0d, 1.0E-4d, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) (-969277402)));
        this.DB = bA(new a.a.a.b.a.b.b.d((String) a((char) 1315242023), false, () -> {
            return this.j.al() == Z.kY;
        }).B()).l((String) a((char) (-1585381336)));
        this.DC = bz(new a.a.a.b.a.b.b.f((String) a((char) (-1744306135)), 1.8d, 0.0d, 10.0d, 0.01d, () -> {
            return this.j.al() == Z.kY && this.DB.u();
        })).l((String) a((char) 136249386));
        this.DD = bz(new a.a.a.b.a.b.b.f((String) a((char) 1524891691), 0.5d, 0.0d, 10.0d, 0.01d, () -> {
            return this.j.al() == Z.kY && this.DB.u();
        })).l((String) a((char) 1504444460));
        this.DE = bz(new a.a.a.b.a.b.b.f((String) a((char) 259457069), 2.5d, 0.0d, 10.0d, 0.01d, () -> {
            return this.j.al() == Z.kY && this.DB.u();
        })).l((String) a((char) 1693712430));
        this.DF = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1501822929)), true, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) (-1484652496)));
        this.DG = bz(new a.a.a.b.a.b.b.f((String) a((char) 1478623281), 2.5d, 0.10000000149011612d, 10.0d, 1.0E-4d, () -> {
            return this.DF.u() && this.j.al() == Z.kY;
        })).l((String) a((char) (-767623118)));
        this.DH = bA(new a.a.a.b.a.b.b.d((String) a((char) 269353011), false, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) (-1176436684)));
        this.DI = bz(new a.a.a.b.a.b.b.f((String) a((char) 1303117877), 0.7d, 0.0d, 1.0d, 0.01d, () -> {
            return this.j.al() == Z.kY && this.DH.u();
        })).l((String) a((char) (-91226058)));
        this.DJ = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1179975625)), false, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) 2081226808));
        this.cJ = new C0031b();
        this.DK = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1352794055)), true)).l((String) a((char) (-1523908550)));
        this.bx = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1807744965)), true, () -> {
            return this.j.aq(Z.la);
        })).l((String) a((char) (-269156292)));
        this.pd = bz(new a.a.a.b.a.b.b.f((String) a((char) (-1824194499)), 88.0d, -90.0d, 90.0d, 0.1d, () -> {
            return this.j.aq(Z.la);
        })).l((String) a((char) 1771438142));
        this.DL = bA(new a.a.a.b.a.b.b.d((String) a((char) 718078015), true, () -> {
            return !this.j.aq(Z.la);
        })).l((String) a((char) 2056323136));
        this.DM = bA(new a.a.a.b.a.b.b.d((String) a((char) (-104202175)), false, () -> {
            return !this.j.aq(Z.la);
        })).l((String) a((char) (-1831796670)));
        this.DN = bz(new a.a.a.b.a.b.b.f((String) a((char) (-222953405)), 70.0d, 0.1d, 200.0d, () -> {
            return !this.j.aq(Z.la);
        })).l((String) a((char) (-1094057916)));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) a((char) (-322437051)), 1000.0d, 0.0d, 20000.0d, 50.0d, () -> {
            return !this.j.aq(Z.la);
        })).l((String) a((char) (-1829765050)));
        this.zn = bz(new a.a.a.b.a.b.b.f((String) a((char) 1675886663), 0.0d, 0.1d, 1.0d, 0.1d, () -> {
            return !this.j.aq(Z.la);
        })).l((String) a((char) 1422393416));
        this.DO = bz(new a.a.a.b.a.b.b.f((String) a((char) (-164888503)), 1.0d, 0.1d, 10.0d, () -> {
            return this.j.al() == Z.kY;
        })).l((String) a((char) (-1574043574)));
        this.AS = bz(new a.a.a.b.a.b.b.f((String) a((char) 1517748299), 1.0d, 0.1d, 4.0d, () -> {
            return this.j.al() == Z.kZ;
        })).l((String) a((char) 391839820));
        this.DP = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1961295795)), false, () -> {
            return this.j.aq(Z.ld);
        })).l((String) a((char) 1739849806));
        this.DQ = bA(new a.a.a.b.a.b.b.d((String) a((char) 1941176399), false, () -> {
            return this.j.aq(Z.ld);
        })).l((String) a((char) (-1418919856)));
        this.DR = bz(new a.a.a.b.a.b.b.f((String) a((char) (-2112552879)), 150.0d, 50.0d, 170.0d, () -> {
            return this.j.al() == Z.le;
        })).l((String) a((char) (-1452539822)));
        this.DS = bz(new a.a.a.b.a.b.b.f((String) a((char) (-1866923949)), 25.0d, 10.0d, 70.0d, () -> {
            return this.j.al() == Z.le;
        })).l((String) a((char) 1923678292));
        this.DT = bz(new a.a.a.b.a.b.b.f((String) a((char) (-1360265131)), 200, -50, 360, () -> {
            return this.j.al() == Z.le;
        })).l((String) a((char) 1109065814));
        this.DU = bA(new a.a.a.b.a.b.b.d((String) a((char) 1713307735), false)).l((String) a((char) (-144375720)));
        this.DV = new C0031b();
        this.DY = new C0031b();
        this.Ea = false;
        this.gu = 0.0f;
        this.Eb = 0.0f;
        this.Ec = false;
        this.Ed = 0;
        this.Eq = -1;
        aU((String) a((char) (-1546256295)));
        JB = this;
        Addon.e.d(new ah(this));
    }

    private native void wV();

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            return;
        }
        this.Ea = false;
        this.gu = Bh.field_1724.method_36454();
        this.Eb = Bh.field_1724.method_36455();
        wZ();
        wW();
    }

    private native boolean wT(double motionX, double motionZ, double currentSpeed);

    private static /* synthetic */ class_2596 xe(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    public native void wo();

    @a.a.a.a.a.b.b
    private void wJ(a.a.a.a.a.a.V event) {
        if (this.DK.u() && xc()) {
            if (Bh.field_1687.method_2935().method_12123((int) (Bh.field_1724.method_23317() / 16.0d), (int) (Bh.field_1724.method_23321() / 16.0d))) {
                return;
            }
            event.p();
        }
    }

    private static native Object a(char c);
}
