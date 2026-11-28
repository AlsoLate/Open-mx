package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2664;
import net.minecraft.class_2708;
import net.minecraft.class_2743;
import net.minecraft.class_2886;
import net.minecraft.class_3417;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/m.class */
public class C0098m extends a.a.a.b.a.b {
    private boolean hp;
    private boolean jB;
    private final a.a.a.b.a.b.b.f jt;
    private int jD;
    private double jC;
    private final a.a.a.b.a.b.b.d jp;
    private final a.a.a.b.a.b.b.f ha;
    private final C0031b O;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.f jv;
    private final a.a.a.b.a.b.b.d jq;
    private final a.a.a.b.a.b.b.f jn;
    private double hj;
    private final a.a.a.b.a.b.b.f jr;
    private double jx;
    private final a.a.a.b.a.b.b.d gZ;
    private final a.a.a.b.a.b.b.d jw;
    private final a.a.a.b.a.b.b.d ju;
    private final a.a.a.b.a.b.b.d Z;
    private final a.a.a.b.a.b.b.f jo;
    private boolean jy;
    private final a.a.a.b.a.b.b.f jm;
    public static C0098m jk;
    private int hn;
    private final a.a.a.b.a.b.b.d js;
    public final a.a.a.b.a.b.b.i jl;
    private final a.a.a.b.a.b.b.d eH;
    private int jz;
    private int jA;
    private boolean hi;
    public static boolean $skidonion$833906537;

    @Override // a.a.a.b.a.b
    public void z() {
        C0086a.ab = class_243.field_1353;
        if (this.jD != -1) {
            a.a.a.a.b.d.c.zU(this.jD);
        }
    }

    @a.a.a.a.a.b.b
    private void bX(a.a.a.a.a.a.V event) {
        switch (((I) this.jl.al()).ordinal()) {
            case 0:
                if (a.a.a.a.b.d.a.V() && Bh.field_1690.field_1903.method_1434()) {
                    double dKG = kG();
                    double dCos = Math.cos(Math.toRadians(dKG + 90.0d));
                    double dSin = Math.sin(Math.toRadians(dKG + 90.0d));
                    if (!Bh.field_1687.method_18026(Bh.field_1724.method_5829().method_989(0.0d, Bh.field_1724.method_18798().field_1351, 0.0d)) || Bh.field_1724.field_5992) {
                        event.N(dCos * 0.29d);
                        event.P(dSin * 0.29d);
                    }
                    if (event.L() == 0.33319999363422365d) {
                        event.N(dCos * this.jm.O());
                        event.P(dSin * this.jm.O());
                    }
                    break;
                }
                break;
            case 1:
                if (this.hn != 0 && !Bh.field_1724.method_24828() && this.eH.u()) {
                    this.jy = true;
                }
                if (this.jy && Bh.field_1724.method_23318() - ((double) ((int) Bh.field_1724.method_23318())) < 0.01d) {
                    this.jy = false;
                    bl();
                }
                if (!this.jp.u() || Bh.field_1724.method_24828() || this.hn != 0) {
                    double dMethod_23317 = Bh.field_1724.method_23317() - Bh.field_1724.field_6014;
                    double dMethod_23321 = Bh.field_1724.method_23321() - Bh.field_1724.field_5969;
                    double dSqrt = Math.sqrt((dMethod_23317 * dMethod_23317) + (dMethod_23321 * dMethod_23321));
                    if (a.a.a.a.b.d.a.V()) {
                        if ((!this.jq.u() || Bh.field_1690.field_1903.method_1434()) && !Bh.field_1724.method_5771() && !Bh.field_1724.method_5799()) {
                            if (this.hn == 0) {
                                this.jx = kH() * this.jn.O();
                            } else if (this.hn == 1) {
                                event.O(0.42d);
                                this.jx *= this.jo.O();
                            } else if (this.hn == 2) {
                                this.jx = dSqrt - (dSqrt - kH());
                            } else {
                                this.jx = dSqrt - (dSqrt / 159.0d);
                            }
                            double dMax = Math.max(kH(), this.jx);
                            this.jx = dMax;
                            kI(event, dMax);
                            if (!Bh.field_1724.field_5992 && !Bh.field_1687.method_18026(Bh.field_1724.method_5829().method_989(0.0d, Bh.field_1724.method_18798().field_1351, 0.0d)) && !Bh.field_1687.method_18026(Bh.field_1724.method_5829().method_989(0.0d, -0.4d, 0.0d))) {
                                event.O(-0.001d);
                            }
                            this.hn++;
                        }
                    }
                }
                break;
            case 3:
                double dMethod_23318 = Bh.field_1724.method_23317() - Bh.field_1724.field_6014;
                double dMethod_23322 = Bh.field_1724.method_23321() - Bh.field_1724.field_5969;
                this.jC = Math.sqrt((dMethod_23318 * dMethod_23318) + (dMethod_23322 * dMethod_23322));
                if (!a.a.a.a.b.d.a.V() && this.Z.u()) {
                    a.a.a.a.b.d.a.ad(0.0d);
                    a.a.a.a.b.d.a.ah(0.0d);
                }
                if (!Bh.field_1724.method_3144() && !Bh.field_1724.method_21754() && !Bh.field_1724.method_31549().field_7479 && !Bh.field_1724.method_6128() && a.a.a.a.b.d.a.V()) {
                    if (!this.hi) {
                        if (this.hn == 1) {
                            this.hj = (1.35d * a.a.a.a.b.d.a.aj(false, this.ha.O())) - 0.01d;
                        } else if (this.hn == 2 && Bh.field_1724.method_24828() && (Bh.field_1690.field_1903.method_1434() || this.gZ.u())) {
                            double dZ = 0.3999d + a.a.a.a.b.d.a.Z();
                            a.a.a.a.b.d.a.af(dZ);
                            event.O(dZ);
                            this.hj *= this.hp ? 1.6835d : 1.395d;
                        } else if (this.hn == 3) {
                            this.hj = this.jC - (0.66d * (this.jC - a.a.a.a.b.d.a.aj(false, this.ha.O())));
                            this.hp = !this.hp;
                        } else {
                            if ((Bh.field_1687.method_39454(Bh.field_1724, Bh.field_1724.method_5829().method_989(0.0d, a.a.a.a.b.d.a.ae(), 0.0d)) || Bh.field_1724.field_34927) && this.hn > 0) {
                                this.hn = 1;
                            }
                            this.hj = this.jC - (this.jC / 159.0d);
                        }
                        this.hj = Math.min(this.hj, 10.0d);
                        this.hj = Math.max(this.hj, a.a.a.a.b.d.a.aj(false, this.ha.O()));
                        double dSin2 = Bh.field_1724.field_3913.field_3905;
                        double dCos2 = Bh.field_1724.field_3913.field_3907;
                        double dMethod_36454 = Bh.field_1724.method_36454();
                        if (dSin2 == 0.0d && dCos2 == 0.0d) {
                            event.N(0.0d);
                            event.P(0.0d);
                        } else if (dSin2 != 0.0d && dCos2 != 0.0d) {
                            dSin2 *= Math.sin(0.7853981633974483d);
                            dCos2 *= Math.cos(0.7853981633974483d);
                        }
                        event.N(((dSin2 * this.hj * (-Math.sin(Math.toRadians(dMethod_36454)))) + (dCos2 * this.hj * Math.cos(Math.toRadians(dMethod_36454)))) * 0.99d);
                        event.P((((dSin2 * this.hj) * Math.cos(Math.toRadians(dMethod_36454))) - ((dCos2 * this.hj) * (-Math.sin(Math.toRadians(dMethod_36454))))) * 0.99d);
                        this.hn++;
                    } else {
                        this.hi = false;
                    }
                    break;
                }
                break;
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.hn = 0;
        this.jy = false;
        this.jz = 0;
        this.jA = -5;
        this.jD = -1;
        if (Bh.field_1724 != null) {
            this.hj = a.a.a.a.b.d.a.ai(false);
            this.jC = a.a.a.a.b.d.a.Y();
        }
        if (this.jl.aq(I.hu)) {
            this.hn = 4;
        }
    }

    @a.a.a.a.a.b.b
    private void kD(C0006c event) {
        class_2338 class_2338VarMethod_17777;
        class_2338 class_2338Var;
        if (!this.jl.aq(I.hw) || Bh.field_1724 == null) {
            return;
        }
        class_2664 class_2664VarO = event.o();
        if (class_2664VarO instanceof class_2664) {
            class_2664 class_2664Var = class_2664VarO;
            if (class_2664Var.method_55331() != class_3417.field_49044 || Bh.field_1724.method_5649(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()) > 5.0d) {
                return;
            }
            class_243 class_243VarMethod_5828 = Bh.field_1719.method_5828(1.0f);
            class_3965 class_3965VarMethod_17742 = Bh.field_1687.method_17742(new class_3959(Bh.field_1724.method_33571(), Bh.field_1724.method_33571().method_1019(class_243VarMethod_5828.method_1021(this.jv.O())), class_3959.class_3960.field_17559, class_3959.class_242.field_1348, Bh.field_1724));
            if (class_3965VarMethod_17742.method_17783() == class_239.class_240.field_1333) {
                class_243 class_243VarMethod_1019 = Bh.field_1724.method_33571().method_1019(class_243VarMethod_5828.method_1021(this.jv.O()));
                if (class_243VarMethod_1019.method_10214() <= Bh.field_1724.method_23318()) {
                    return;
                } else {
                    class_2338VarMethod_17777 = new a.a.a.a.b.i.b(class_243VarMethod_1019);
                }
            } else {
                class_2338VarMethod_17777 = class_3965VarMethod_17742.method_17777();
            }
            while (true) {
                class_2338Var = class_2338VarMethod_17777;
                if (class_2338Var.method_10264() <= -64 || !Bh.field_1687.method_22347(class_2338Var)) {
                    break;
                } else {
                    class_2338VarMethod_17777 = class_2338Var.method_10074();
                }
            }
            double dMethod_10263 = ((double) class_2338Var.method_10263()) + 0.5d;
            double dMethod_10264 = ((double) class_2338Var.method_10264()) + 1.0d;
            double dMethod_10260 = ((double) class_2338Var.method_10260()) + 0.5d;
            a.a.a.a.b.h.c.se(new class_243(dMethod_10263, dMethod_10264, dMethod_10260));
            Bh.field_1724.method_5814(dMethod_10263, dMethod_10264, dMethod_10260);
            if (this.eH.u()) {
                bl();
            }
        }
    }

    static {
        ___.___(86, C0098m.class);
        ____.___86_100(C0098m.class);
    }

    private native double kG();

    public C0098m() {
        super((String) kK((char) 2074279936), a.a.a.b.a.h.eI);
        this.jl = bB(new a.a.a.b.a.b.b.i((String) kK((char) 350093313), I.ht)).l((String) kK((char) 1957363714));
        this.jm = bz(new a.a.a.b.a.b.b.f((String) kK((char) (-1339359229)), 1.261d, 0.0d, 5.0d, 0.01d, () -> {
            return this.jl.aq(I.hr);
        }).l((String) kK((char) 96272388)));
        this.jn = bz(new a.a.a.b.a.b.b.f((String) kK((char) (-801308667)), 6.0d, 0.0d, 20.0d, 0.1d, () -> {
            return this.jl.aq(I.hs);
        }).l((String) kK((char) (-506986490))));
        this.jo = bz(new a.a.a.b.a.b.b.f((String) kK((char) 1408565255), 2.149d, 0.0d, 20.0d, 0.01d, () -> {
            return this.jl.aq(I.hs);
        }).l((String) kK((char) 77594632)));
        this.jp = bA(new a.a.a.b.a.b.b.d((String) kK((char) (-635437047)), false, () -> {
            return this.jl.aq(I.hs);
        }).l((String) kK((char) 960823306)));
        this.jq = bA(new a.a.a.b.a.b.b.d((String) kK((char) 1520435211), false, () -> {
            return this.jl.aq(I.hs);
        }).l((String) kK((char) 2003697676)));
        this.jr = bz(new a.a.a.b.a.b.b.f((String) kK((char) 1713766413), 1.0d, 0.0d, 5.0d, 0.01d, () -> {
            return this.jl.aq(I.ht);
        }).l((String) kK((char) 1834418190)));
        this.gZ = bA(new a.a.a.b.a.b.b.d((String) kK((char) 881065999), true, () -> {
            return this.jl.aq(I.hu);
        }).l((String) kK((char) 2098397200)));
        this.ha = bz(new a.a.a.b.a.b.b.f((String) kK((char) 1947205649), 0.2873d, 0.0d, 1.0d, 1.0E-4d, () -> {
            return this.jl.aq(I.hu);
        }).l((String) kK((char) 1059782674)));
        this.Z = bA(new a.a.a.b.a.b.b.d((String) kK((char) 1888485395), true, () -> {
            return this.jl.aq(I.hu);
        }).l((String) kK((char) 643235860)));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) kK((char) 1983578133), 50, 0, 1000, () -> {
            return this.jl.aq(I.hv);
        })).l((String) kK((char) 501678102));
        this.js = bA(new a.a.a.b.a.b.b.d((String) kK((char) (-473104361)), false, () -> {
            return this.jl.aq(I.hv);
        })).l((String) kK((char) (-444530664)));
        this.jt = bz(new a.a.a.b.a.b.b.f((String) kK((char) (-8781799)), 1.0d, 0.0d, 10.0d, 0.01d, () -> {
            return this.jl.aq(I.hv);
        })).l((String) kK((char) (-1143930854)));
        this.ju = bA(new a.a.a.b.a.b.b.d((String) kK((char) 16187419), true, () -> {
            return this.jl.aq(I.hv);
        })).l((String) kK((char) (-1853161444)));
        this.jv = bz(new a.a.a.b.a.b.b.f((String) kK((char) 248709149), 15, 0, 100, () -> {
            return this.jl.aq(I.hw);
        })).X((String) kK((char) 238485534)).l((String) kK((char) (-1976172513)));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) kK((char) (-514064352)), true).l((String) kK((char) 2017853473)));
        this.jw = bA(new a.a.a.b.a.b.b.d((String) kK((char) 1013907490), true).l((String) kK((char) 1920270371)));
        this.jy = false;
        this.jB = false;
        this.O = new C0031b();
        aU((String) kK((char) (-568197084)));
        jk = this;
    }

    private native void kI(a.a.a.a.a.a.V event, double speed);

    @Override // a.a.a.b.a.b
    public void am() {
        switch (((I) this.jl.al()).ordinal()) {
            case 2:
                if (a.a.a.a.b.d.a.V()) {
                    float fMethod_36454 = Bh.field_1724.method_36454() + 90.0f;
                    double d = Bh.field_1724.field_6250 != 0.0f ? Bh.field_1724.field_6250 > 0.0f ? 1 : -1 : 0;
                    float[] fArr = {0.4206065f, 0.4179245f, 0.41525924f, 0.41261f, 0.409978f, 0.407361f, 0.404761f, 0.402178f, 0.399611f, 0.39706f, 0.394525f, 0.392f, 0.3894f, 0.38644f, 0.383655f, 0.381105f, 0.37867f, 0.37625f, 0.37384f, 0.37145f, 0.369f, 0.3666f, 0.3642f, 0.3618f, 0.35945f, 0.357f, 0.354f, 0.351f, 0.348f, 0.345f, 0.342f, 0.339f, 0.336f, 0.333f, 0.33f, 0.327f, 0.324f, 0.321f, 0.318f, 0.315f, 0.312f, 0.309f, 0.307f, 0.305f, 0.303f, 0.3f, 0.297f, 0.295f, 0.293f, 0.291f, 0.289f, 0.287f, 0.285f, 0.283f, 0.281f, 0.279f, 0.277f, 0.275f, 0.273f, 0.271f, 0.269f, 0.267f, 0.265f, 0.263f, 0.261f, 0.259f, 0.257f, 0.255f, 0.253f, 0.251f, 0.249f, 0.247f, 0.245f, 0.243f, 0.241f, 0.239f, 0.237f};
                    float[] fArr2 = {0.3425f, 0.5445f, 0.65425f, 0.685f, 0.675f, 0.2f, 0.895f, 0.719f, 0.76f};
                    double dCos = Math.cos(Math.toRadians(fMethod_36454));
                    double dSin = Math.sin(Math.toRadians(fMethod_36454));
                    if (Bh.field_1724.field_5992 || Bh.field_1724.method_24828()) {
                        if (this.eH.u() && this.jB) {
                            this.jB = false;
                            bl();
                        }
                        this.jz = 0;
                        this.jA++;
                        if (this.jA <= 2) {
                            Bh.field_1724.method_18800(d * 0.009999999776482582d * dCos * this.jr.O(), Bh.field_1724.method_18798().field_1351, d * 0.009999999776482582d * dSin * this.jr.O());
                        } else {
                            Bh.field_1724.method_18800(d * 0.30000001192092896d * dCos * this.jr.O(), 0.42399999499320984d, d * 0.30000001192092896d * dSin * this.jr.O());
                        }
                    } else {
                        this.jB = true;
                        this.jz++;
                        this.jA = -5;
                        double d2 = Bh.field_1724.method_18798().field_1351;
                        if (this.jz - 6 >= 0 && this.jz - 6 < fArr2.length) {
                            kF(d2 * ((double) fArr2[this.jz - 6]) * this.jr.O());
                        }
                        if (d2 < -0.2d && d2 > -0.24d) {
                            kF(d2 * 0.7d * this.jr.O());
                        } else if (d2 < -0.25d && d2 > -0.32d) {
                            kF(d2 * 0.8d * this.jr.O());
                        } else if (d2 < -0.35d && d2 > -0.8d) {
                            kF(d2 * 0.98d * this.jr.O());
                        }
                        if (this.jz - 1 < 0 || this.jz - 1 >= fArr.length) {
                            Bh.field_1724.method_18800(0.0d, Bh.field_1724.method_18798().field_1351, 0.0d);
                        } else {
                            Bh.field_1724.method_18800(d * ((double) fArr[this.jz - 1]) * 3.0d * dCos * this.jr.O(), Bh.field_1724.method_18798().field_1351, d * ((double) fArr[this.jz - 1]) * 3.0d * dSin * this.jr.O());
                        }
                    }
                    break;
                }
                break;
            case 4:
                if (this.eH.u() && !a.a.a.a.b.d.a.V()) {
                    bl();
                } else {
                    this.jD = a.a.a.a.b.d.c.Af();
                    int iAd = a.a.a.a.b.d.c.Ad(a.a.a.a.b.i.d::a);
                    if (this.ju.u()) {
                        if (iAd == -1) {
                            bl();
                        } else {
                            a.a.a.a.b.d.c.zU(iAd);
                        }
                    }
                    if (!this.ju.u() && !a.a.a.a.b.i.d.a(Bh.field_1724.method_6047())) {
                        bl();
                        break;
                    } else {
                        if (this.O.e(this.bA.O())) {
                            a.a.a.b.a.a.c.k.tx();
                            this.O.a();
                        }
                        if (this.js.u() && Bh.field_1724.method_7344().method_7586() > 6 && Bh.field_1724.method_7261(0.0f) >= 0.99d) {
                            double dKG = kG();
                            double dCos2 = Math.cos(Math.toRadians(dKG + 90.0d)) * this.jt.O();
                            double dSin2 = Math.sin(Math.toRadians(dKG + 90.0d)) * this.jt.O();
                            if (C0086a.W.bb()) {
                                C0086a.ab = C0086a.ab.method_1031(dCos2, 0.0d, dSin2);
                            } else {
                                Bh.field_1724.method_5762(dCos2, 0.0d, dSin2);
                            }
                            break;
                        }
                    }
                }
                break;
            case 5:
                int iXO = a.a.a.a.b.d.c.xO(class_1802.field_49098);
                if (iXO == -1) {
                    a.a.a.c.a.G.bm(String.valueOf(class_124.field_1061) + "No wind chagres!");
                    bl();
                    break;
                } else {
                    class_243 class_243VarR = null;
                    for (class_2350 class_2350Var : class_2350.values()) {
                        class_2338 class_2338VarMethod_10093 = Bh.field_1724.method_24515().method_10093(class_2350Var);
                        if (!Bh.field_1687.method_22347(class_2338VarMethod_10093) && Bh.field_1687.method_8320(class_2338VarMethod_10093).method_26234(Bh.field_1687, class_2338VarMethod_10093)) {
                            class_243VarR = C0030a.r(Bh.field_1724.method_33571(), class_2338VarMethod_10093, class_2350Var);
                        }
                    }
                    if (class_243VarR == null) {
                        for (class_2350 class_2350Var2 : class_2350.values()) {
                            for (class_2350 class_2350Var3 : class_2350.values()) {
                                class_2338 class_2338VarMethod_10094 = Bh.field_1724.method_24515().method_10093(class_2350Var2).method_10093(class_2350Var3);
                                if (!Bh.field_1687.method_22347(class_2338VarMethod_10094) && Bh.field_1687.method_8320(class_2338VarMethod_10094).method_26234(Bh.field_1687, class_2338VarMethod_10094)) {
                                    class_243VarR = C0030a.r(Bh.field_1724.method_33571(), class_2338VarMethod_10094, class_2350Var3);
                                }
                            }
                        }
                    }
                    if (class_243VarR != null) {
                        int iAf = a.a.a.a.b.d.c.Af();
                        Addon.m.Co(class_243VarR);
                        a.a.a.a.b.d.c.zS(iXO, iAf);
                        bI(id -> {
                            return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
                        });
                        a.a.a.a.b.d.c.zS(iXO, iAf);
                        break;
                    }
                }
                break;
        }
    }

    private native void kF(double amount);

    @a.a.a.a.a.b.b(c = 100)
    private void kE(C0006c event) {
        if (!this.jl.aq(I.hv) || this.js.u() || Bh.field_1724 == null) {
            return;
        }
        class_2743 class_2743VarO = event.o();
        if ((class_2743VarO instanceof class_2743) && class_2743VarO.method_11818() == Bh.field_1724.method_5628()) {
            event.p();
        }
    }

    private native double kH();

    @a.a.a.a.a.b.b
    private void t(C0006c event) {
        if ((event.o() instanceof class_2708) && this.jw.u()) {
            bl();
        }
    }

    private static native Object kK(char c);
}
