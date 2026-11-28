package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/E.class */
public class E extends a.a.a.b.a.b {
    private int xY;
    private final a.a.a.b.a.b.b.d xT;
    private final a.a.a.b.a.b.b.d xW;
    private final a.a.a.b.a.b.b.d af;
    private final a.a.a.b.a.b.b.d xX;
    private final a.a.a.b.a.b.b.d fp;
    private final a.a.a.b.a.b.b.d ej;
    private final a.a.a.b.a.b.b.d wh;
    private final a.a.a.b.a.b.b.d xU;
    final List xS;
    private final a.a.a.b.a.b.b.d cH;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.i ec;
    private final a.a.a.b.a.b.b.d xV;
    private final a.a.a.b.a.b.b.d fl;
    private class_2338 xZ;
    private final a.a.a.b.a.b.b.d en;
    final List xR;
    private final C0031b O;
    private final a.a.a.b.a.b.b.d el;
    private final a.a.a.b.a.b.b.f cf;
    final List xQ;
    public static E xP;
    public static boolean $skidonion$135925504;

    public native class_2338 rL(class_2338 pos);

    private native void iU(class_2338 pos);

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        this.xS.clear();
        if (!this.cH.u() || a.a.a.a.b.d.b.zk()) {
            if (!(a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) && this.O.e(this.bA.O())) {
                if (this.wh.u() && a.a.a.a.b.d.b.bH()) {
                    return;
                }
                if (a.a.a.b.a.a.c.g.kn.bb() && a.a.a.b.a.a.c.g.kn.kZ()) {
                    return;
                }
                this.xY = 0;
                if (this.xZ != null && !this.xZ.equals(a.a.a.a.b.d.b.zs(true))) {
                    this.xQ.clear();
                    this.xR.clear();
                }
                this.xZ = a.a.a.a.b.d.b.zs(true);
                double[] dArr = {a.a.a.b.a.a.i.Q.IO(), -a.a.a.b.a.a.i.Q.IO(), 0.0d};
                if (this.xT.u()) {
                    for (class_2350 class_2350Var : class_2350.values()) {
                        if (class_2350Var != class_2350.field_11033 && !gT(this.xZ.method_10093(class_2350Var).method_10084())) {
                            class_2338 class_2338VarMethod_10086 = this.xZ.method_10093(class_2350Var).method_10086(2);
                            if (!rM(class_2338VarMethod_10086) && !this.xQ.contains(class_2338VarMethod_10086)) {
                                this.xQ.add(class_2338VarMethod_10086);
                            }
                        }
                    }
                }
                if (this.en.u() && (!this.xW.u() || C0143j.fj.bb() || C0153t.oo.bb())) {
                    for (double d : dArr) {
                        for (double d2 : dArr) {
                            for (class_2350 class_2350Var2 : class_2350.values()) {
                                for (int i = 0; i < 3; i++) {
                                    class_2338 class_2338VarMethod_10084 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + d, Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321() + d2).method_10079(class_2350Var2, 1).method_10084();
                                    class_2338 class_2338VarMethod_10085 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + d, Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321() + d2).method_10079(class_2350Var2, i).method_10084();
                                    if (!rM(class_2338VarMethod_10085) && !this.xQ.contains(class_2338VarMethod_10085) && !Addon.f.he(class_2338VarMethod_10084)) {
                                        this.xQ.add(class_2338VarMethod_10085);
                                    }
                                }
                            }
                        }
                    }
                    if (this.xV.u()) {
                        for (class_2350 class_2350Var3 : class_2350.values()) {
                            if (class_2350Var3 != class_2350.field_11033 && !gT(this.xZ.method_10093(class_2350Var3).method_10084())) {
                                class_2338 class_2338VarMethod_10087 = this.xZ.method_10093(class_2350Var3).method_10086(2);
                                if (!rM(class_2338VarMethod_10087) && !this.xQ.contains(class_2338VarMethod_10087)) {
                                    this.xQ.add(class_2338VarMethod_10087);
                                }
                            }
                        }
                    }
                }
                if (rO() == -1) {
                    return;
                }
                this.xQ.removeIf(pos -> {
                    return !a.a.a.a.b.i.f.IS(pos, true);
                });
                if (this.xU.u()) {
                    for (double d3 : dArr) {
                        for (double d4 : dArr) {
                            a.a.a.a.b.i.b bVar = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + d3, Bh.field_1724.method_23318(), Bh.field_1724.method_23321() + d4);
                            if (!gT(bVar) && Addon.n.kW(bVar)) {
                                class_2350[] class_2350VarArrValues = class_2350.values();
                                int length = class_2350VarArrValues.length;
                                for (class_2350 class_2350Var4 : class_2350VarArrValues) {
                                    if (class_2350Var4 != class_2350.field_11033 && class_2350Var4 != class_2350.field_11036) {
                                        class_2338 class_2338VarMethod_10093 = bVar.method_10093(class_2350Var4);
                                        if (!this.ej.u() || !Addon.n.kW(class_2338VarMethod_10093)) {
                                            if (this.fp.u()) {
                                                a.a.a.a.b.l.b.DV(class_2338VarMethod_10093, this.af.u(), false);
                                            }
                                            if (a.a.a.a.b.i.f.IR(class_2338VarMethod_10093, 6.0d, this.fp.u())) {
                                                this.xR.add(class_2338VarMethod_10093);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (this.el.u() && (!this.xW.u() || C0143j.fj.bb() || C0153t.oo.bb())) {
                    for (double d5 : dArr) {
                        for (double d6 : dArr) {
                            for (class_2350 class_2350Var5 : class_2350.values()) {
                                class_2338 class_2338VarMethod_10094 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + d5, Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321() + d6).method_10093(class_2350Var5);
                                if (!gT(class_2338VarMethod_10094) && Addon.n.kW(class_2338VarMethod_10094)) {
                                    for (class_2350 class_2350Var6 : class_2350.values()) {
                                        class_2338 class_2338VarMethod_10095 = class_2338VarMethod_10094.method_10093(class_2350Var6);
                                        if (!this.ej.u() || !Addon.n.kW(class_2338VarMethod_10095)) {
                                            if (this.fp.u()) {
                                                a.a.a.a.b.l.b.DV(class_2338VarMethod_10095, this.af.u(), false);
                                            }
                                            if (a.a.a.a.b.i.f.IR(class_2338VarMethod_10095, 6.0d, this.fp.u())) {
                                                this.xR.add(class_2338VarMethod_10095);
                                            } else if (a.a.a.a.b.i.f.JA(class_2338VarMethod_10095) && !a.a.a.a.b.i.f.IV(class_2338VarMethod_10095, true) && rL(class_2338VarMethod_10095) != null) {
                                                this.xR.add(rL(class_2338VarMethod_10095));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (this.el.u() && this.fl.u() && (!this.xW.u() || C0143j.fj.bb() || C0153t.oo.bb())) {
                    for (double d7 : dArr) {
                        for (double d8 : dArr) {
                            for (class_2350 class_2350Var7 : class_2350.values()) {
                                if (class_2350Var7 != class_2350.field_11036 && class_2350Var7 != class_2350.field_11033) {
                                    class_2338 class_2338VarMethod_10096 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + d7, Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321() + d8).method_10093(class_2350Var7);
                                    if (!gT(class_2338VarMethod_10096)) {
                                        for (class_2350 class_2350Var8 : class_2350.values()) {
                                            if (class_2350Var8 != class_2350.field_11036 && class_2350Var8 != class_2350.field_11033) {
                                                D d9 = D.wb;
                                                class_2338 class_2338VarMethod_10097 = class_2338VarMethod_10096.method_10093(class_2350Var8);
                                                if (d9.iZ(class_2338VarMethod_10097, true, true) && (!this.ej.u() || !Addon.n.kW(class_2338VarMethod_10097))) {
                                                    if (this.fp.u()) {
                                                        a.a.a.a.b.l.b.DV(class_2338VarMethod_10097, this.af.u(), false);
                                                    }
                                                    if (a.a.a.a.b.i.f.IR(class_2338VarMethod_10097, 6.0d, this.fp.u())) {
                                                        this.xR.add(class_2338VarMethod_10097);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                this.xR.removeIf(pos2 -> {
                    return !a.a.a.a.b.i.f.IS(pos2, true);
                });
                if ((!this.xX.u() || Bh.field_1724.method_24828()) && !this.xR.isEmpty()) {
                    int i2 = Bh.field_1724.method_31548().field_7545;
                    int iRO = rO();
                    if (iRO == -1) {
                        return;
                    }
                    ci(iRO);
                    for (class_2338 class_2338Var : this.xR) {
                        if (a.a.a.a.b.i.f.IR(class_2338Var, 6.0d, this.fp.u())) {
                            iU(class_2338Var);
                        }
                    }
                    if (!this.cH.u()) {
                        ci(i2);
                    } else {
                        ci(iRO);
                        a.a.a.a.b.d.b.zw();
                    }
                }
            }
        }
    }

    private native boolean gT(class_2338 pos);

    static {
        ___.___(179, E.class);
        ____.___179_100(E.class);
    }

    public E() {
        super((String) rS((char) 828637184), a.a.a.b.a.h.eF);
        this.ec = bB(new a.a.a.b.a.b.b.i((String) rS((char) (-9371647)), EnumC0117ae.iJ));
        this.xQ = new ArrayList();
        this.xR = new ArrayList();
        this.xS = new ArrayList();
        this.O = new C0031b();
        this.bA = bz(new a.a.a.b.a.b.b.f((String) rS((char) 1155989506), 50, 0, 500, () -> {
            return this.ec.al() == EnumC0117ae.iJ;
        }));
        this.cf = bz(new a.a.a.b.a.b.b.f((String) rS((char) 1946746883), 1, 1, 8, () -> {
            return this.ec.al() == EnumC0117ae.iJ;
        }));
        this.af = bA(new a.a.a.b.a.b.b.d((String) rS((char) 1820590084), true, () -> {
            return this.ec.al() == EnumC0117ae.iJ;
        }));
        this.fp = bA(new a.a.a.b.a.b.b.d((String) rS((char) 232521733), true, () -> {
            return this.ec.al() == EnumC0117ae.iJ;
        }));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) rS((char) 29097990), true, () -> {
            return this.ec.al() == EnumC0117ae.iJ;
        }));
        this.xT = bA(new a.a.a.b.a.b.b.d((String) rS((char) (-593690617)), true, () -> {
            return this.ec.al() == EnumC0117ae.iK;
        }));
        this.xU = bA(new a.a.a.b.a.b.b.d((String) rS((char) 412483592), true, () -> {
            return this.ec.al() == EnumC0117ae.iK;
        }));
        this.en = bA(new a.a.a.b.a.b.b.d((String) rS((char) (-482541559)), true, () -> {
            return this.ec.al() == EnumC0117ae.iK;
        }).B());
        this.xV = bA(new a.a.a.b.a.b.b.d((String) rS((char) 884342794), false, () -> {
            return this.ec.al() == EnumC0117ae.iK && this.en.y();
        }));
        this.el = bA(new a.a.a.b.a.b.b.d((String) rS((char) (-1312423925)), true, () -> {
            return this.ec.al() == EnumC0117ae.iK;
        }).B());
        this.fl = bA(new a.a.a.b.a.b.b.d((String) rS((char) (-2015559668)), false, () -> {
            return this.ec.al() == EnumC0117ae.iK && this.el.y();
        }));
        this.xW = bA(new a.a.a.b.a.b.b.d((String) rS((char) (-1348468723)), true, () -> {
            return this.ec.al() == EnumC0117ae.iK && this.el.y();
        }));
        this.xX = bA(new a.a.a.b.a.b.b.d((String) rS((char) 227213326), false, () -> {
            return this.ec.al() == EnumC0117ae.iL;
        }));
        this.ej = bA(new a.a.a.b.a.b.b.d((String) rS((char) 644743183), true, () -> {
            return this.ec.al() == EnumC0117ae.iL;
        }));
        this.wh = bA(new a.a.a.b.a.b.b.d((String) rS((char) (-481165296)), true, () -> {
            return this.ec.al() == EnumC0117ae.iL;
        }));
        this.xY = 0;
        aU((String) rS((char) 715784209));
        xP = this;
    }

    private native void rN(class_2338 pos);

    private native int rO();

    private native void ci(int slot);

    private native boolean rM(class_2338 pos);

    private static native Object rS(char c);
}
