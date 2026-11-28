package a.a.a.b.a.a.i;

import a.a.a.a.a.a.C0025v;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Callable;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1937;
import net.minecraft.class_332;
import net.minecraft.class_408;
import net.minecraft.class_4081;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.i.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/o.class */
public class C0174o extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f mt;
    private final a.a.a.b.a.b.b.a mB;
    public final a.a.a.b.a.b.b.a H;
    public final a.a.a.b.a.b.b.d sk;
    public final a.a.a.b.a.b.b.d aZ;
    public final a.a.a.b.a.b.b.d rW;
    public final a.a.a.b.a.b.b.a sl;
    private final a.a.a.b.a.b.b.f ms;
    public final a.a.a.b.a.b.b.d lW;
    private final a.a.a.b.a.b.b.f mp;
    public final a.a.a.b.a.b.b.f rZ;
    public final a.a.a.b.a.b.b.f sd;
    public final a.a.a.b.a.b.b.d so;
    public final a.a.a.b.a.b.b.d sj;
    public final a.a.a.b.a.b.b.d sf;
    public final a.a.a.b.a.b.b.d sp;
    public final a.a.a.b.a.b.b.f sn;
    public final a.a.a.b.a.b.b.d rX;
    public final a.a.a.b.a.b.b.f sc;
    public final a.a.a.b.a.b.b.f lD;
    public final a.a.a.b.a.b.b.d sq;
    public final a.a.a.b.a.b.b.d sh;
    public final a.a.a.b.a.b.b.d sv;
    private final a.a.a.b.a.b.b.d sy;
    public final a.a.a.b.a.b.b.d jZ;
    public final a.a.a.b.a.b.b.i ec;
    public final a.a.a.b.a.b.b.d st;
    private final a.a.a.b.a.b.b.a sA;
    public final a.a.a.b.a.b.b.i lK;
    private final ArrayList sE;
    public final a.a.a.b.a.b.b.f sa;
    public final a.a.a.b.a.b.b.f sb;
    private final a.a.a.b.a.b.b.a sC;
    private final a.a.a.b.a.b.b.a sB;
    private final a.a.a.b.a.b.b.f mq;
    public final a.a.a.b.a.b.b.h sm;
    public final a.a.a.b.a.b.b.d rY;
    public final a.a.a.b.a.b.b.f lY;
    public final a.a.a.b.a.b.b.d sg;
    private final ArrayList sF;
    private final DecimalFormat sD;
    public final a.a.a.b.a.b.b.f si;
    public final a.a.a.b.a.b.b.d bC;
    public final a.a.a.b.a.b.b.d sw;
    public final a.a.a.b.a.b.b.d ss;
    public static C0174o rV;
    public final a.a.a.b.a.b.b.f se;
    public final a.a.a.b.a.b.b.d sr;
    public final a.a.a.b.a.b.b.d su;
    private final a.a.a.b.a.b.b.i mn;
    private final a.a.a.b.a.b.b.f mo;
    public final a.a.a.b.a.b.b.f sz;
    public final a.a.a.b.a.b.b.d sx;
    public static boolean $skidonion$100320340;

    public int oO(String s) {
        if (this.rX.u()) {
            s = s.toLowerCase();
        }
        return this.jZ.u() ? (int) a.a.a.c.a.l.f189a.Y(s) : Bh.field_1772.method_1727(s);
    }

    private int lj() {
        if (this.jZ.u()) {
            return (int) a.a.a.c.a.l.f189a.aa();
        }
        Objects.requireNonNull(Bh.field_1772);
        return 9;
    }

    private static String oN() {
        if (C0176q.uf != null && C0176q.uf.bb()) {
            return C0176q.uf.pC();
        }
        boolean zEquals = Bh.field_1687.method_27983().equals(class_1937.field_25180);
        int iMethod_31477 = Bh.field_1724.method_31477();
        int iMethod_31478 = Bh.field_1724.method_31478();
        int iMethod_31479 = Bh.field_1724.method_31479();
        float f = !zEquals ? 0.125f : 8.0f;
        int iMethod_23317 = (int) (Bh.field_1724.method_23317() * ((double) f));
        int iMethod_23321 = (int) (Bh.field_1724.method_23321() * ((double) f));
        return "XYZ §f" + (zEquals ? iMethod_31477 + ", " + iMethod_31478 + ", " + iMethod_31479 + " §7[§f" + iMethod_23317 + ", " + iMethod_23321 + "§7]§f" : iMethod_31477 + ", " + iMethod_31478 + ", " + iMethod_31479 + "§7 [§f" + iMethod_23317 + ", " + iMethod_23321 + "§7]");
    }

    public int oQ(double counter) {
        return this.mn.al() != J.ln ? oR(counter).getRGB() : this.H.a().getRGB();
    }

    private void oP(class_332 drawContext, String s, int y) {
        if (this.sx.u()) {
            if (this.rX.u()) {
                s = s.toLowerCase();
            }
            a.a.a.a.b.b.n.zM(drawContext, s, 2.0d, y, oQ(20.0d), this.jZ.u(), this.aZ.u());
        } else if (this.sl.f) {
            a.a.a.a.b.b.n.zO(drawContext, s, 2.0d, y, this.H.a(), this.sl.a(), this.ms.O(), this.mt.Q(), this.jZ.u(), this.aZ.u());
        } else {
            a.a.a.a.b.b.n.zM(drawContext, s, 2.0d, y, this.H.a().getRGB(), this.jZ.u(), this.aZ.u());
        }
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (this.sk.u()) {
            if (this.sl.f) {
                a.a.a.a.b.b.n.zO(drawContext, this.sm.ab().replaceAll((String) pc((char) 1489633285), (String) pc((char) 1495072774)).replaceAll((String) pc((char) (-1192624121)), (String) pc((char) 405864456)), this.sn.Q(), this.sn.Q(), this.H.a(), this.sl.a(), this.ms.O(), this.mt.Q(), this.jZ.u(), this.aZ.u());
            } else {
                a.a.a.a.b.b.n.zM(drawContext, this.sm.ab().replaceAll((String) pc((char) 1494351877), (String) pc((char) 1140457478)).replaceAll((String) pc((char) 1660616711), (String) pc((char) (-641073144))), this.sn.Q(), this.sn.Q(), this.H.a().getRGB(), this.jZ.u(), this.aZ.u());
            }
        }
        int iLj = lj();
        if (this.sw.u()) {
            oP(drawContext, oN(), (Bh.method_22683().method_4502() - iLj) - (Bh.field_1755 instanceof class_408 ? 15 : 0));
        }
        A.a(drawContext, this.sE, this.rW.u());
        if (this.sf.u()) {
            A.a(drawContext, this.sF, !this.rW.u());
        }
    }

    @a.a.a.a.a.b.b(c = -999)
    public void nE(C0025v event) {
        if (!bG() && event.s()) {
            A.b(this.sE, this.rY.u());
            if (this.sf.u()) {
                A.b(this.sF, this.sg.u());
            }
        }
    }

    static {
        ___.___(152, C0174o.class);
        ____.___152_470(C0174o.class);
    }

    public int oS() {
        if (this.jZ.u()) {
            return (int) a.a.a.c.a.l.f189a.aa();
        }
        Objects.requireNonNull(Bh.field_1772);
        return 9;
    }

    private Color oR(double delay) {
        if (this.mn.al() == J.lo) {
            return this.mB.f ? a.a.a.a.b.b.l.f(this.H.a(), this.mB.a(), delay, this.mt.Q(), this.ms.O()) : a.a.a.a.b.b.l.g(this.H.a(), delay, this.mt.Q(), this.ms.O());
        }
        return this.mn.al() == J.lp ? Color.getHSBColor((float) ((Math.ceil(((System.currentTimeMillis() * this.mo.O()) + (delay * this.mq.O())) / 20.0d) % 360.0d) / 360.0d), this.mp.P() / 255.0f, 1.0f) : this.H.a();
    }

    public static String ap(class_1293 pe) {
        if (pe.method_48559()) {
            return (String) pc((char) 1094451211);
        }
        int iMethod_5584 = pe.method_5584();
        return String.format((String) pc((char) 1819017228), Integer.valueOf(iMethod_5584 / 1200), Integer.valueOf((iMethod_5584 % 1200) / 20));
    }

    public C0174o() {
        super((String) pc((char) (-929169395)), a.a.a.b.a.h.eM);
        this.ec = bB(new a.a.a.b.a.b.b.i((String) pc((char) (-1299644402)), F.jL));
        this.rW = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-265027569)), false, () -> {
            return this.ec.aq(F.jL);
        }));
        this.jZ = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-135200752)), true, () -> {
            return this.ec.aq(F.jL);
        }));
        this.aZ = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-356974575)), true, () -> {
            return this.ec.aq(F.jL);
        }));
        this.rX = bA(new a.a.a.b.a.b.b.d((String) pc((char) 1657405458), false, () -> {
            return this.ec.aq(F.jL);
        }));
        this.rY = bA(new a.a.a.b.a.b.b.d((String) pc((char) 644087827), false, () -> {
            return this.ec.aq(F.jL);
        }));
        this.rZ = bz(new a.a.a.b.a.b.b.f((String) pc((char) (-2032533484)), 0.0d, 0.0d, 50.0d, 0.1d, () -> {
            return this.ec.aq(F.jL);
        }));
        this.sa = bz(new a.a.a.b.a.b.b.f((String) pc((char) 1779957781), 0.0d, 0.0d, 50.0d, 0.1d, () -> {
            return this.ec.aq(F.jL);
        }));
        this.lD = bz(new a.a.a.b.a.b.b.f((String) pc((char) 328073238), 0.0d, -10.0d, 10.0d, 0.1d, () -> {
            return this.ec.aq(F.jL);
        }));
        this.sb = bz(new a.a.a.b.a.b.b.f((String) pc((char) (-1104478185)), 0.0d, 0.0d, 15.0d, 0.1d, () -> {
            return this.ec.aq(F.jL);
        }));
        this.sc = bz(new a.a.a.b.a.b.b.f((String) pc((char) (-1976172520)), 200, 0, 1000, () -> {
            return this.ec.aq(F.jL);
        }));
        this.sd = bz(new a.a.a.b.a.b.b.f((String) pc((char) (-2138111975)), 200, 0, 1000, () -> {
            return this.ec.aq(F.jL);
        }));
        this.se = bz(new a.a.a.b.a.b.b.f((String) pc((char) 1833893914), 200, 0, 1000, () -> {
            return this.ec.aq(F.jL);
        }));
        this.lK = bB(new a.a.a.b.a.b.b.i((String) pc((char) 20906011), a.a.a.a.b.a.t.hd, () -> {
            return this.ec.aq(F.jL);
        }));
        this.sf = bA(new a.a.a.b.a.b.b.d((String) pc((char) 132317212), true, () -> {
            return this.ec.aq(F.jM);
        }).B());
        this.sg = bA(new a.a.a.b.a.b.b.d((String) pc((char) 2031091741), true, () -> {
            return this.ec.aq(F.jM) && this.sf.y();
        }));
        this.sh = bA(new a.a.a.b.a.b.b.d((String) pc((char) 279707678), true, () -> {
            return this.ec.aq(F.jM);
        }).B());
        this.si = bz(new a.a.a.b.a.b.b.f((String) pc((char) 1881014303), 1.0d, 0.0d, 100.0d, -1.0d, () -> {
            return this.ec.aq(F.jM) && this.sh.y();
        }));
        this.sj = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-1265762272)), true, () -> {
            return this.ec.aq(F.jM) && this.sh.y();
        }));
        this.sk = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-384827359)), true, () -> {
            return this.ec.aq(F.jM);
        }).B());
        this.sl = by(new a.a.a.b.a.b.b.a((String) pc((char) (-1449000926)), new Color(79, 0, 0), () -> {
            return this.ec.aq(F.jM) && this.sk.y();
        }).f(true));
        this.sm = bx(new a.a.a.b.a.b.b.h((String) pc((char) (-112328669)), (String) pc((char) (-434307036)), () -> {
            return this.ec.aq(F.jM) && this.sk.y();
        }));
        this.sn = bz(new a.a.a.b.a.b.b.f((String) pc((char) (-1519321051)), 1.0d, 0.0d, 100.0d, -1.0d, () -> {
            return this.ec.aq(F.jM) && this.sk.y();
        }));
        this.so = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-1107034074)), true, () -> {
            return this.ec.aq(F.jM);
        }));
        this.sp = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-107544537)), true, () -> {
            return this.ec.aq(F.jM);
        }));
        this.sq = bA(new a.a.a.b.a.b.b.d((String) pc((char) 1223229480), true, () -> {
            return this.ec.aq(F.jM);
        }));
        this.sr = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-955383767)), false, () -> {
            return this.ec.aq(F.jM);
        }));
        this.ss = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-214433750)), false, () -> {
            return this.ec.aq(F.jM);
        }));
        this.bC = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-33750997)), true, () -> {
            return this.ec.aq(F.jM);
        }));
        this.st = bA(new a.a.a.b.a.b.b.d((String) pc((char) 1945698348), false, () -> {
            return this.ec.aq(F.jM);
        }));
        this.su = bA(new a.a.a.b.a.b.b.d((String) pc((char) 26476589), true, () -> {
            return this.ec.aq(F.jM);
        })).B();
        this.sv = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-111345618)), false, () -> {
            return this.ec.aq(F.jM) && this.su.y();
        })).l((String) pc((char) (-1389035473)));
        this.sw = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-1420361680)), true, () -> {
            return this.ec.aq(F.jM);
        }).B());
        this.sx = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-1166081999)), true, () -> {
            return this.ec.aq(F.jM) && this.sw.y();
        }));
        this.mn = bB(new a.a.a.b.a.b.b.i((String) pc((char) 1135345714), J.lo, () -> {
            return this.ec.aq(F.jN);
        }));
        this.H = by(new a.a.a.b.a.b.b.a((String) pc((char) 142540851), new Color(208, 0, 0), () -> {
            return this.ec.aq(F.jN) && this.mn.al() == J.ln;
        }));
        this.mo = bz(new a.a.a.b.a.b.b.f((String) pc((char) (-335478732)), 1.0d, 1.0d, 10.0d, 0.1d, () -> {
            return this.ec.aq(F.jN) && this.mn.al() == J.lp;
        }));
        this.mp = bz(new a.a.a.b.a.b.b.f((String) pc((char) 639696949), 220.0d, 1.0d, 255.0d, () -> {
            return this.ec.aq(F.jN) && this.mn.al() == J.lp;
        }));
        this.mq = bz(new a.a.a.b.a.b.b.f((String) pc((char) (-525402058)), 220, 0, 1000, () -> {
            return this.ec.aq(F.jN) && this.mn.al() == J.lp;
        }));
        this.mB = by(new a.a.a.b.a.b.b.a((String) pc((char) 1120141367), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.ec.aq(F.jN) && this.mn.al() == J.lo;
        }).f(true));
        this.ms = bz(new a.a.a.b.a.b.b.f((String) pc((char) 2016542776), 1.0d, 0.0d, 5.0d, 0.1d, () -> {
            return this.ec.aq(F.jN) && this.mn.al() == J.lo;
        }));
        this.mt = bz(new a.a.a.b.a.b.b.f((String) pc((char) (-829292487)), 10, 1, 50, () -> {
            return this.ec.aq(F.jN) && this.mn.al() == J.lo;
        }));
        this.lW = bA(new a.a.a.b.a.b.b.d((String) pc((char) (-1797586886)), false, () -> {
            return this.ec.aq(F.jN);
        }).B());
        this.lY = bz(new a.a.a.b.a.b.b.f((String) pc((char) 46071867), 10.0d, 0.0d, 100.0d, () -> {
            return this.ec.aq(F.jN) && this.lW.y();
        }));
        this.sy = bA(new a.a.a.b.a.b.b.d((String) pc((char) 1454702652), false, () -> {
            return this.ec.aq(F.jN);
        }).B());
        this.sz = bz(new a.a.a.b.a.b.b.f((String) pc((char) 1945108541), 0.0d, 0.0d, 15.0d, () -> {
            return this.ec.aq(F.jN) && this.sy.y();
        }));
        this.sA = by(new a.a.a.b.a.b.b.a((String) pc((char) 352321598), new Color(0, 0, 0, 100), () -> {
            return this.ec.aq(F.jN) && this.sy.y();
        }));
        this.sB = by(new a.a.a.b.a.b.b.a((String) pc((char) (-2064383937)), new Color(208, 0, 0), () -> {
            return this.ec.aq(F.jN);
        }).f(false));
        this.sC = by(new a.a.a.b.a.b.b.a((String) pc((char) (-1641086912)), new Color(208, 0, 100), () -> {
            return this.ec.aq(F.jN);
        }).f(false));
        this.sD = new DecimalFormat((String) pc((char) (-1224998847)));
        this.sE = new ArrayList();
        this.sF = new ArrayList();
        aU((String) pc((char) 1213595714));
        rV = this;
        Addon.e.d(new y(this));
        for (class_1291 class_1291Var : class_7923.field_41174) {
            try {
                class_6880 class_6880Var = (class_6880) class_7923.field_41174.getValueToEntry().get(class_1291Var);
                this.sE.add(new A(this, () -> {
                    class_1293 class_1293VarMethod_6112 = Bh.field_1724.method_6112(class_6880Var);
                    return class_1293VarMethod_6112 != null ? (class_1291Var.method_5560().getString() + " " + (class_1293VarMethod_6112.method_5578() + 1)) + " §f" + ap(class_1293VarMethod_6112) : (String) pc((char) (-1635713022));
                }, () -> {
                    return Bh.field_1724.method_6059(class_6880Var) && this.su.u() && (!this.sv.u() || class_1291Var.method_18792() == class_4081.field_18272 || class_1291Var.equals(class_1294.field_5906.comp_349()));
                }, class_1291Var.method_5556()));
            } catch (Exception e) {
            }
        }
        ArrayList arrayList = this.sE;
        Callable callable = () -> {
            return "ServerBrand §f" + (Bh.method_1542() ? (String) pc((char) (-1862926336)) : Bh.method_1562().method_52790().replaceAll((String) pc((char) 1023541249), (String) pc((char) (-132448254))));
        };
        a.a.a.b.a.b.b.d dVar = this.st;
        Objects.requireNonNull(dVar);
        arrayList.add(new A(this, callable, dVar::u));
        ArrayList arrayList2 = this.sE;
        Callable callable2 = () -> {
            return "Server §f" + (Bh.method_1542() ? (String) pc((char) (-1484718071)) : Bh.method_1558().field_3761);
        };
        a.a.a.b.a.b.b.d dVar2 = this.sr;
        Objects.requireNonNull(dVar2);
        arrayList2.add(new A(this, callable2, dVar2::u));
        ArrayList arrayList3 = this.sE;
        Callable callable3 = () -> {
            return "TPS §f" + Addon.w.IC() + " [" + Addon.w.ID() + "]";
        };
        a.a.a.b.a.b.b.d dVar3 = this.sq;
        Objects.requireNonNull(dVar3);
        arrayList3.add(new A(this, callable3, dVar3::u));
        ArrayList arrayList4 = this.sE;
        Callable callable4 = () -> {
            double dMethod_23317 = Bh.field_1724.method_23317() - Bh.field_1724.field_6014;
            double dMethod_23321 = Bh.field_1724.method_23321() - Bh.field_1724.field_5969;
            return String.format((String) pc((char) (-1689583606)), this.sD.format(((Math.sqrt((dMethod_23317 * dMethod_23317) + (dMethod_23321 * dMethod_23321)) / 1000.0d) / 1.388888888888889E-5d) * ((double) Addon.s.d())));
        };
        a.a.a.b.a.b.b.d dVar4 = this.bC;
        Objects.requireNonNull(dVar4);
        arrayList4.add(new A(this, callable4, dVar4::u));
        ArrayList arrayList5 = this.sE;
        Callable callable5 = () -> {
            return "Time §f" + new SimpleDateFormat((String) pc((char) (-1246101500)), Locale.ENGLISH).format(new Date());
        };
        a.a.a.b.a.b.b.d dVar5 = this.ss;
        Objects.requireNonNull(dVar5);
        arrayList5.add(new A(this, callable5, dVar5::u));
        ArrayList arrayList6 = this.sE;
        Callable callable6 = () -> {
            class_640 class_640VarMethod_2871 = Bh.method_1562().method_2871(Bh.field_1724.method_5667());
            return "Ping §f" + String.valueOf(class_640VarMethod_2871 == null ? (String) pc((char) 1864695811) : class_640VarMethod_2871.method_2959() + "ms");
        };
        a.a.a.b.a.b.b.d dVar6 = this.sp;
        Objects.requireNonNull(dVar6);
        arrayList6.add(new A(this, callable6, dVar6::u));
        ArrayList arrayList7 = this.sE;
        Callable callable7 = () -> {
            return "FPS §f" + Addon.v.b();
        };
        a.a.a.b.a.b.b.d dVar7 = this.so;
        Objects.requireNonNull(dVar7);
        arrayList7.add(new A(this, callable7, dVar7::u));
    }

    private static native Object pc(char c);
}
