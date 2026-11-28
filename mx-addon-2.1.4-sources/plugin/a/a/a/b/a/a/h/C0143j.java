package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import a.a.a.b.a.a.g.C0099n;
import dev.mx.addon.Addon;
import java.util.Iterator;
import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_742;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/j.class */
public class C0143j extends a.a.a.b.a.b {
    private boolean fx;
    private final a.a.a.b.a.b.b.f et;
    private final a.a.a.b.a.b.b.d fp;
    public final a.a.a.b.a.b.b.i ec;
    private final a.a.a.b.a.b.b.d eq;
    private final a.a.a.b.a.b.b.d fr;
    private final a.a.a.b.a.b.b.d ej;
    public class_243 cO;
    public final a.a.a.b.a.b.b.f ed;
    private final a.a.a.b.a.b.b.d fk;
    private final a.a.a.b.a.b.b.d af;
    double fw;
    int cg;
    private final C0031b O;
    private final a.a.a.b.a.b.b.d ft;
    double fv;
    private final a.a.a.b.a.b.b.f er;
    private final a.a.a.b.a.b.b.f dA;
    private final a.a.a.b.a.b.b.d fq;
    private final a.a.a.b.a.b.b.d bK;
    private final a.a.a.b.a.b.b.d ep;
    private final a.a.a.b.a.b.b.i ek;
    public final a.a.a.b.a.b.b.d fl;
    public final a.a.a.b.a.b.b.d fm;
    private final a.a.a.b.a.b.b.f cf;
    private final a.a.a.b.a.b.b.d es;
    private final a.a.a.b.a.b.b.d fo;
    private final a.a.a.b.a.b.b.d eJ;
    public static C0143j fj;
    private final a.a.a.b.a.b.b.d fs;
    double fu;
    public final a.a.a.b.a.b.b.d fn;
    private final a.a.a.b.a.b.b.d bG;
    public static boolean $skidonion$858245384;

    public static boolean gI(class_2338 pos) {
        Iterator it = Addon.x.tm().iterator();
        while (it.hasNext()) {
            if (((class_742) it.next()).method_5829().method_994(new class_238(pos))) {
                return true;
            }
        }
        return false;
    }

    public class_2338 gO(class_2338 pos) {
        for (class_2350 class_2350Var : class_2350.values()) {
            if (!(this.ej.u() && Addon.n.kW(pos.method_10093(class_2350Var))) && a.a.a.a.b.i.f.Jp(pos.method_10093(class_2350Var), class_2350Var.method_10153()) && a.a.a.a.b.i.f.cj(pos.method_10093(class_2350Var))) {
                return pos.method_10093(class_2350Var);
            }
        }
        return null;
    }

    private static class_241 gK(class_243 vec) {
        double dHypot = Math.hypot(vec.field_1352, vec.field_1350);
        return new class_241((float) gL(Math.toDegrees(Math.atan2(vec.field_1350, vec.field_1352)) - 90.0d), (float) gL(Math.toDegrees(-Math.atan2(vec.field_1351, dHypot))));
    }

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (bG()) {
            return;
        }
        if (!this.bK.u() || a.a.a.a.b.d.b.zk()) {
            if (this.ek.aq(a.a.a.b.a.b.a.c.oe) && event.s()) {
                return;
            }
            if (!(this.ek.aq(a.a.a.b.a.b.a.c.of) && event.t()) && this.O.h((long) this.ed.O())) {
                this.cO = null;
                this.cg = 0;
                if (!a.a.a.a.b.d.a.V() && !Bh.field_1690.field_1903.method_1434()) {
                    this.fu = Bh.field_1724.method_23317();
                    this.fv = Bh.field_1724.method_23318();
                    this.fw = Bh.field_1724.method_23321();
                }
                double dMethod_15355 = class_3532.method_15355((float) Bh.field_1724.method_5649(this.fu, this.fv, this.fw));
                if (cl() == -1) {
                    a.a.a.c.a.G.HP((String) gP((char) 588185600), hashCode() - 1);
                    bl();
                    return;
                }
                if ((this.fs.u() && dMethod_15355 > 1.0d) || (this.ft.u() && Bh.field_1724.field_3913.field_3904)) {
                    bl();
                    return;
                }
                if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
                    return;
                }
                if (this.bG.u() && a.a.a.a.b.d.b.bH()) {
                    return;
                }
                if (a.a.a.b.a.a.c.g.kn.bb() && a.a.a.b.a.a.c.g.kn.kZ()) {
                    return;
                }
                if (this.fn.u() || Bh.field_1724.method_24828()) {
                    gM(new a.a.a.a.b.i.b(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321()));
                    gM(new a.a.a.a.b.i.b(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 0.8d, Bh.field_1724.method_23321()));
                }
            }
        }
    }

    private int cl() {
        if (this.bK.u()) {
            return (a.a.a.a.b.d.c.Al(class_2246.field_10540) == -1 && this.eJ.u()) ? a.a.a.a.b.d.c.Al(class_2246.field_10443) : a.a.a.a.b.d.c.Al(class_2246.field_10540);
        }
        return (a.a.a.a.b.d.c.pw(class_2246.field_10540) == -1 && this.eJ.u()) ? a.a.a.a.b.d.c.pw(class_2246.field_10443) : a.a.a.a.b.d.c.pw(class_2246.field_10540);
    }

    private void ci(int slot) {
        if (this.bK.u()) {
            a.a.a.a.b.d.c.zS(slot, Bh.field_1724.method_31548().field_7545);
        } else {
            a.a.a.a.b.d.c.zU(slot);
        }
    }

    public C0143j() {
        super((String) gP((char) (-1926561791)), (String) gP((char) 704708610), a.a.a.b.a.h.eF);
        this.ec = bB(new a.a.a.b.a.b.b.i((String) gP((char) 1114832899), EnumC0118af.iY));
        this.ed = bz(new a.a.a.b.a.b.b.f((String) gP((char) (-1460797436)), 50, 0, 500, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }));
        this.fk = bA(new a.a.a.b.a.b.b.d((String) gP((char) 1650655237), false, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }));
        this.fl = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-870449146)), true, () -> {
            return this.ec.aq(EnumC0118af.iY);
        })).B();
        this.fm = bA(new a.a.a.b.a.b.b.d((String) gP((char) 87621639), false, () -> {
            return this.ec.aq(EnumC0118af.iY) && this.fl.y();
        }));
        this.fn = bA(new a.a.a.b.a.b.b.d((String) gP((char) 2089222152), true, () -> {
            return this.ec.aq(EnumC0118af.ja);
        }));
        this.O = new C0031b();
        this.cf = bz(new a.a.a.b.a.b.b.f((String) gP((char) (-1660420087)), 1, 1, 8, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }));
        this.fo = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-1259536374)), true, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }));
        this.ek = bB(new a.a.a.b.a.b.b.i((String) gP((char) 2039414795), a.a.a.b.a.b.a.c.od, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }));
        this.fp = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-1765277684)), true, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }).B());
        this.fq = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-520814579)), true, () -> {
            return this.ec.aq(EnumC0118af.iY) && this.fp.y();
        }));
        this.fr = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-102563826)), true, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-1231093745)), true, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }));
        this.eJ = bA(new a.a.a.b.a.b.b.d((String) gP((char) 1087307792), true, () -> {
            return this.ec.aq(EnumC0118af.iY);
        }));
        this.af = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-532807663)), true, () -> {
            return this.ec.al() == EnumC0118af.iZ;
        }));
        this.ep = bA(new a.a.a.b.a.b.b.d((String) gP((char) 474873874), false, () -> {
            return this.af.y() && this.ec.al() == EnumC0118af.iZ;
        }).B());
        this.eq = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-152633325)), true, () -> {
            return this.af.y() && this.ep.y() && this.ec.al() == EnumC0118af.iZ;
        }));
        this.er = bz(new a.a.a.b.a.b.b.f((String) gP((char) (-1632174060)), 0.05d, 0.0d, 1.0d, 0.01d, () -> {
            return this.ec.al() == EnumC0118af.iZ && this.ep.y();
        }));
        this.es = bA(new a.a.a.b.a.b.b.d((String) gP((char) 1746403349), true, () -> {
            return this.ec.al() == EnumC0118af.iZ && this.ep.y();
        }).B());
        this.dA = bz(new a.a.a.b.a.b.b.f((String) gP((char) 1785921558), 20.0d, 0.0d, 360.0d, 0.1d, () -> {
            return this.es.y() && this.ec.al() == EnumC0118af.iZ && this.ep.y();
        }));
        this.et = bz(new a.a.a.b.a.b.b.f((String) gP((char) 2097610775), 10, 0, 100, () -> {
            return this.ec.al() == EnumC0118af.iZ && this.ep.y();
        }));
        this.ej = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-800980968)), false, () -> {
            return this.ec.aq(EnumC0118af.ja);
        }));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) gP((char) 1475149849), true, () -> {
            return this.ec.aq(EnumC0118af.ja);
        }));
        this.fs = bA(new a.a.a.b.a.b.b.d((String) gP((char) 986972186), true, () -> {
            return this.ec.aq(EnumC0118af.ja);
        }));
        this.ft = bA(new a.a.a.b.a.b.b.d((String) gP((char) (-1854078949)), true, () -> {
            return this.ec.aq(EnumC0118af.ja);
        }));
        this.cO = null;
        this.fu = 0.0d;
        this.fv = 0.0d;
        this.fw = 0.0d;
        this.cg = 0;
        this.fx = true;
        aU((String) gP((char) (-1248460772)));
        fj = this;
    }

    public static class_241 gJ(class_243 posFrom, class_243 posTo) {
        return gK(posTo.method_1020(posFrom));
    }

    private boolean fP(class_243 directionVec) {
        if (fK()) {
            this.cO = directionVec;
            return Addon.m.Cq(directionVec, this.dA.P()) || !this.es.u();
        }
        Addon.m.Cl(directionVec);
        return true;
    }

    public void gM(class_2338 pos) {
        for (class_2350 class_2350Var : class_2350.values()) {
            if (class_2350Var != class_2350.field_11036) {
                class_2338 class_2338VarMethod_10093 = pos.method_10093(class_2350Var);
                if (a.a.a.a.b.i.f.Jk(class_2338VarMethod_10093) != null) {
                    gN(class_2338VarMethod_10093);
                } else if (a.a.a.a.b.i.f.JA(class_2338VarMethod_10093)) {
                    gN(gO(class_2338VarMethod_10093));
                }
                if ((gH(class_2338VarMethod_10093) || (!this.fm.u() && gI(class_2338VarMethod_10093))) && this.fl.u()) {
                    for (class_2350 class_2350Var2 : class_2350.values()) {
                        if (class_2350Var2 != class_2350.field_11036) {
                            class_2338 class_2338VarMethod_10094 = class_2338VarMethod_10093.method_10093(class_2350Var2);
                            if (gH(class_2338VarMethod_10094) || (!this.fm.u() && gI(class_2338VarMethod_10094))) {
                                for (class_2350 class_2350Var3 : class_2350.values()) {
                                    if (class_2350Var3 != class_2350.field_11036) {
                                        gN(class_2338VarMethod_10094);
                                        class_2338 class_2338VarMethod_10095 = class_2338VarMethod_10094.method_10093(class_2350Var3);
                                        gN((a.a.a.a.b.i.f.Jk(class_2338VarMethod_10095) == null && a.a.a.a.b.i.f.JA(class_2338VarMethod_10095)) ? gO(class_2338VarMethod_10095) : class_2338VarMethod_10095);
                                    }
                                }
                            }
                            gN((a.a.a.a.b.i.f.Jk(class_2338VarMethod_10094) == null && a.a.a.a.b.i.f.JA(class_2338VarMethod_10094)) ? gO(class_2338VarMethod_10094) : class_2338VarMethod_10094);
                        }
                    }
                }
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            if (this.fs.u() || this.ft.u()) {
                bl();
                return;
            }
            return;
        }
        this.fu = Bh.field_1724.method_23317();
        this.fv = Bh.field_1724.method_23318();
        this.fw = Bh.field_1724.method_23321();
        this.fx = true;
    }

    @a.a.a.a.a.b.b(c = -1)
    public void bX(a.a.a.a.a.a.V event) {
        if (bG() || !this.fr.u() || Bh.field_1724.method_6128()) {
            return;
        }
        class_2338 class_2338VarZs = a.a.a.a.b.d.b.zs(true);
        if ((Bh.field_1724.method_23317() - ((double) class_2338VarZs.method_10263())) - 0.5d <= 0.2d && (Bh.field_1724.method_23317() - ((double) class_2338VarZs.method_10263())) - 0.5d >= -0.2d && (Bh.field_1724.method_23321() - ((double) class_2338VarZs.method_10260())) - 0.5d <= 0.2d && (Bh.field_1724.method_23321() - 0.5d) - ((double) class_2338VarZs.method_10260()) >= -0.2d) {
            if (this.fx) {
                if (Bh.field_1724.method_24828() || a.a.a.a.b.d.a.V()) {
                    event.N(0.0d);
                    event.P(0.0d);
                    this.fx = false;
                    return;
                }
                return;
            }
            return;
        }
        if (this.fx) {
            class_243 class_243VarMethod_46558 = a.a.a.a.b.d.b.zs(true).method_46558();
            float f = (gJ(Bh.field_1724.method_19538(), class_243VarMethod_46558).field_1343 / 180.0f) * 3.1415927f;
            double dMin = Math.min(0.2873d, Bh.field_1724.method_19538().method_1022(new class_243(class_243VarMethod_46558.field_1352, Bh.field_1724.method_23318(), class_243VarMethod_46558.field_1350)));
            double d = ((double) (-((float) Math.sin(f)))) * dMin;
            double dCos = ((double) ((float) Math.cos(f))) * dMin;
            event.N(d);
            event.P(dCos);
        }
    }

    private boolean fK() {
        return (this.eq.u() || !(Bh.field_1724.method_6128() || a.a.a.b.a.a.g.J.wr())) && this.ep.u() && !C0099n.jE.kK();
    }

    @a.a.a.a.a.b.b
    public void al(a.a.a.a.a.a.aa event) {
        if (this.cO != null && this.af.u() && fK()) {
            event.g(this.cO, this.er.P(), this.et.P());
        }
    }

    static {
        ___.___(56, C0143j.class);
        ____.___56_360(C0143j.class);
    }

    private static double gL(double angleIn) {
        double d = angleIn % 360.0d;
        if (d >= 180.0d) {
            d -= 360.0d;
        }
        if (d < -180.0d) {
            d += 360.0d;
        }
        return d;
    }

    public static boolean gH(class_2338 pos) {
        return Bh.field_1724.method_5829().method_994(new class_238(pos));
    }

    private void gN(class_2338 pos) {
        int iCl;
        class_2350 class_2350VarJk;
        if (pos == null) {
            return;
        }
        if (!(this.ej.u() && Addon.n.kW(pos)) && this.cg < this.cf.O()) {
            class_2338 class_2338VarZs = a.a.a.a.b.d.b.zs(true);
            if ((this.fk.u() && Objects.equals(a.a.a.b.a.a.c.m.xg(), class_2338VarZs.method_10074()) && Objects.equals(a.a.a.b.a.a.c.m.xg(), pos)) || (iCl = cl()) == -1 || (class_2350VarJk = a.a.a.a.b.i.f.Jk(pos)) == null) {
                return;
            }
            class_243 class_243VarR = C0030a.r(Bh.field_1724.method_33571(), pos, class_2350VarJk);
            if (a.a.a.a.b.i.f.IR(pos, 6.0d, true)) {
                if (!this.af.u() || fP(class_243VarR)) {
                    if (this.fp.u()) {
                        a.a.a.a.b.l.b.DV(pos, this.af.u(), this.fq.u());
                    } else if (a.a.a.a.b.i.f.IV(pos, false)) {
                        return;
                    }
                    int i = Bh.field_1724.method_31548().field_7545;
                    ci(iCl);
                    a.a.a.a.b.i.f.VY.add(pos);
                    if (a.a.a.a.b.i.f.JG()) {
                        a.a.a.a.b.i.f.Jh(pos, false, class_1268.field_5808, this.fo.u());
                    } else {
                        a.a.a.a.b.i.f.FJ(pos.method_10093(class_2350VarJk), class_2350VarJk.method_10153(), false, class_1268.field_5808, this.fo.u());
                    }
                    this.O.a();
                    if (this.bK.u()) {
                        ci(iCl);
                        a.a.a.a.b.d.b.zw();
                    } else {
                        ci(i);
                    }
                    if (this.af.u() && !fK()) {
                        Addon.m.Ck();
                    }
                    this.cg++;
                }
            }
        }
    }

    private static native Object gP(char c);
}
