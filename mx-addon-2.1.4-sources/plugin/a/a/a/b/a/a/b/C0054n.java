package a.a.a.b.a.a.b;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0035f;
import a.a.a.b.a.a.h.C0123ak;
import a.a.a.b.a.a.h.aR;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import net.minecraft.class_2663;
import net.minecraft.class_2664;
import net.minecraft.class_2824;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/n.class */
public class C0054n extends a.a.a.b.a.b {
    int rk;
    boolean rl;
    final List rj;
    public static C0054n rc;
    public final a.a.a.b.a.b.b.d ri;
    public static P rd;
    final a.a.a.b.a.b.b.h re;
    private final a.a.a.b.a.b.b.d rf;
    public final a.a.a.b.a.b.b.d rh;
    private final a.a.a.b.a.b.b.d rg;
    public static boolean $skidonion$757809000;

    static {
        ___.___(145, C0054n.class);
        ____.___145_00(C0054n.class);
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (rd == null || rd.field_17892 != Bh.field_1687) {
            bl();
            return;
        }
        if (this.rg.u()) {
            if (rd.method_6079().method_7909() != class_1802.field_8288) {
                rd.method_6122(class_1268.field_5810, new class_1799(class_1802.field_8288));
            }
            if (rd.method_6047().method_7909() != class_1802.field_8288) {
                rd.method_6122(class_1268.field_5808, new class_1799(class_1802.field_8288));
            }
        }
        if (this.rh.u() != this.rl && this.rh.u()) {
            this.rj.clear();
        }
        this.rl = this.rh.u();
        if (this.rh.u()) {
            this.rj.add(new y(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), Bh.field_1724.method_36454(), Bh.field_1724.method_36455()));
        }
        if (!this.ri.u() || this.rj.isEmpty()) {
            return;
        }
        this.rk++;
        if (this.rk >= this.rj.size()) {
            this.rk = 0;
        }
        y yVar = (y) this.rj.get(this.rk);
        rd.method_36456(yVar.x);
        rd.method_36457(yVar.y);
        rd.method_5847(yVar.x);
        rd.method_43391(yVar.t, yVar.u, yVar.v);
        rd.method_5759(yVar.t, yVar.u, yVar.v, yVar.x, yVar.y, 3);
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (rd == null) {
            return;
        }
        if (a.a.a.b.a.a.i.K.Rv.bb()) {
            a.a.a.b.a.a.i.K.Rv.FV(rd.method_5477().getString());
        }
        rd.method_5768();
        rd.method_31745(class_1297.class_5529.field_26998);
        rd.method_36209();
        rd = null;
    }

    @a.a.a.a.a.b.b
    public void t(C0006c event) {
        if (!this.rf.u() || rd == null || rd.field_6235 > 0) {
            return;
        }
        class_2664 class_2664VarO = event.o();
        if (class_2664VarO instanceof class_2664) {
            class_2664 class_2664Var = class_2664VarO;
            if (class_2664Var.method_55331() != class_3417.field_49044 && Math.sqrt(new class_243(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()).method_1025(rd.method_19538())) <= 10.0d) {
                float fUC = a.a.a.a.b.i.f.py(new a.a.a.a.b.i.b(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478())) == class_2246.field_23152 ? (float) a.a.a.b.a.a.h.N.Bj.uC(new a.a.a.a.b.i.b(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()), rd, rd) : a.a.a.b.a.a.h.D.wb.qS(new class_243(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()), rd, rd);
                rd.method_48922(Bh.field_1687.method_48963().method_48830());
                if (rd.method_6067() >= fUC) {
                    rd.method_6073(rd.method_6067() - fUC);
                } else {
                    float fMethod_6067 = fUC - rd.method_6067();
                    rd.method_6073(0.0f);
                    rd.method_6033(rd.method_6032() - fMethod_6067);
                }
                if (rd.method_29504()) {
                    Addon.o.pg(rd);
                    if (rd.method_6095(Bh.field_1687.method_48963().method_48830())) {
                        rd.method_6033(10.0f);
                        new class_2663(rd, (byte) 35).method_11471(Bh.method_1562());
                    }
                }
            }
        }
    }

    public C0054n() {
        super((String) oI((char) 100139008), a.a.a.b.a.h.eG);
        this.re = bx(new a.a.a.b.a.b.b.h((String) oI((char) (-943259647)), (String) oI((char) (-443940862))));
        this.rf = bA(new a.a.a.b.a.b.b.d((String) oI((char) 2132934659), true));
        this.rg = bA(new a.a.a.b.a.b.b.d((String) oI((char) (-240517116)), true));
        this.rh = bA(new a.a.a.b.a.b.b.d((String) oI((char) (-1662975995)), false));
        this.ri = bA(new a.a.a.b.a.b.b.d((String) oI((char) 2087387142), false));
        this.rj = new ArrayList();
        this.rl = false;
        aU((String) oI((char) 1364525063));
        rc = this;
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return this.re.ab();
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            bl();
        } else {
            rd = new P(Bh.field_1724, this.re.ab());
            Bh.field_1687.method_53875(rd);
        }
    }

    @a.a.a.a.a.b.b
    public void oH(a.a.a.a.a.a.Q event) {
        class_2824 class_2824VarO = event.o();
        if (class_2824VarO instanceof class_2824) {
            class_2824 class_2824Var = class_2824VarO;
            if (C0123ak.BZ(class_2824Var) == class_2824.class_5907.field_29172 && C0123ak.ox(class_2824Var) == rd) {
                Bh.field_1687.method_43128(Bh.field_1724, rd.method_23317(), rd.method_23318(), rd.method_23321(), class_3417.field_15115, class_3419.field_15248, 1.0f, 1.0f);
                float fI = C0035f.i(Bh.field_1724, rd);
                if ((Bh.field_1724.field_6017 > 0.0f || (C0123ak.Mt.bb() && !C0123ak.Mt.j.aq(aR.oL) && (Bh.field_1724.method_24828() || !C0123ak.Mt.bI.u()))) && ((!Bh.field_1724.method_24828() || (C0123ak.Mt.bb() && !C0123ak.Mt.j.aq(aR.oL))) && !Bh.field_1724.method_6101() && !Bh.field_1724.method_5799() && !Bh.field_1724.method_6059(class_1294.field_5919) && !Bh.field_1724.method_5765())) {
                    Bh.field_1687.method_43128(Bh.field_1724, rd.method_23317(), rd.method_23318(), rd.method_23321(), class_3417.field_15016, class_3419.field_15248, 1.0f, 1.0f);
                    Bh.field_1724.method_7277(rd);
                }
                if (rd.field_6235 <= 0) {
                    rd.method_48922(Bh.field_1687.method_48963().method_48830());
                    if (rd.method_6067() >= fI) {
                        rd.method_6073(rd.method_6067() - fI);
                    } else {
                        float fMethod_6067 = fI - rd.method_6067();
                        rd.method_6073(0.0f);
                        rd.method_6033(rd.method_6032() - fMethod_6067);
                    }
                    if (rd.method_29504()) {
                        Addon.o.pg(rd);
                        if (rd.method_6095(Bh.field_1687.method_48963().method_48830())) {
                            rd.method_6033(10.0f);
                            new class_2663(rd, (byte) 35).method_11471(Bh.method_1562());
                        }
                    }
                }
            }
        }
    }

    private static native Object oI(char c);
}
