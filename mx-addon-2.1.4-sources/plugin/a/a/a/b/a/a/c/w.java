package a.a.a.b.a.a.c;

import a.a.a.a.a.a.U;
import a.a.a.b.a.a.g.J;
import dev.mx.addon.Addon;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1713;
import net.minecraft.class_1738;
import net.minecraft.class_1770;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2838;
import net.minecraft.class_2886;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/w.class */
public class w extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.i Su;
    private final a.a.a.b.a.b.b.d Sy;
    private final a.a.a.b.a.b.b.i SA;
    private final a.a.a.b.a.b.b.i Sv;
    private final a.a.a.b.a.b.b.d Sx;
    private int SB;
    private final a.a.a.b.a.b.b.i Sz;
    private final a.a.a.b.a.b.b.d Sw;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.i Ss;
    private final a.a.a.b.a.b.b.i St;
    public static w Sr;
    public static boolean $skidonion$155810301;

    static {
        ___.___(409, w.class);
        ____.___409_00(w.class);
    }

    private native int Hj(class_1799 is);

    public w() {
        super((String) Hk((char) (-294912000)), a.a.a.b.a.h.eJ);
        this.Ss = bB(new a.a.a.b.a.b.b.i((String) Hk((char) (-1474035711)), p.iu));
        this.St = bB(new a.a.a.b.a.b.b.i((String) Hk((char) (-1465122814)), p.iu));
        this.Su = bB(new a.a.a.b.a.b.b.i((String) Hk((char) (-464322557)), p.iu));
        this.Sv = bB(new a.a.a.b.a.b.b.i((String) Hk((char) 1630076932), p.iu));
        this.Sw = bA(new a.a.a.b.a.b.b.d((String) Hk((char) (-553123835)), true));
        this.Sx = bA(new a.a.a.b.a.b.b.d((String) Hk((char) (-607518714)), false));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) Hk((char) 1909653511), 3.0d, 0.0d, 10.0d, 1.0d));
        this.Sy = bA(new a.a.a.b.a.b.b.d((String) Hk((char) (-127533048)), true));
        this.Sz = bB(new a.a.a.b.a.b.b.i((String) Hk((char) (-12910583)), j.eT));
        this.SA = bB(new a.a.a.b.a.b.b.i((String) Hk((char) (-1768357878)), x.mK));
        this.SB = 0;
        aU((String) Hk((char) 2005532683));
        Sr = this;
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (a.a.a.a.b.d.b.zk() && Bh.field_1724.field_7498 == Bh.field_1724.field_7512) {
            if (a.a.a.a.b.d.a.V() && this.Sx.u()) {
                return;
            }
            if (this.SB > 0) {
                this.SB--;
                return;
            }
            this.SB = this.bA.Q();
            HashMap map = new HashMap(4);
            map.put(class_1304.field_6166, new int[]{36, Hj(Bh.field_1724.method_31548().method_5438(36)), -1, -1});
            map.put(class_1304.field_6172, new int[]{37, Hj(Bh.field_1724.method_31548().method_5438(37)), -1, -1});
            map.put(class_1304.field_6174, new int[]{38, Hj(Bh.field_1724.method_31548().method_5438(38)), -1, -1});
            map.put(class_1304.field_6169, new int[]{39, Hj(Bh.field_1724.method_31548().method_5438(39)), -1, -1});
            for (int i = 0; i < 36; i++) {
                if (((Bh.field_1724.method_31548().method_5438(i).method_7909() instanceof class_1738) || Bh.field_1724.method_31548().method_5438(i).method_7909() == class_1802.field_8833) && (Bh.field_1724.method_31548().method_5438(i).method_7909() != class_1802.field_8833 || ((cT() || !this.Sy.u()) && !J.ws()))) {
                    int iHj = Hj(Bh.field_1724.method_31548().method_5438(i));
                    class_1304 class_1304VarMethod_7685 = Bh.field_1724.method_31548().method_5438(i).method_7909() instanceof class_1770 ? class_1304.field_6174 : Bh.field_1724.method_31548().method_5438(i).method_7909().method_7685();
                    for (Map.Entry entry : map.entrySet()) {
                        if (this.Sy.u() && cT() && entry.getKey() == class_1304.field_6174) {
                            if (Bh.field_1724.method_31548().method_5438(38).method_7960() || !(Bh.field_1724.method_31548().method_5438(38).method_7909() instanceof class_1770) || !class_1770.method_7804(Bh.field_1724.method_31548().method_5438(38))) {
                                if (((int[]) entry.getValue())[2] == -1 || Bh.field_1724.method_31548().method_5438(((int[]) entry.getValue())[2]).method_7960() || !(Bh.field_1724.method_31548().method_5438(((int[]) entry.getValue())[2]).method_7909() instanceof class_1770) || !class_1770.method_7804(Bh.field_1724.method_31548().method_5438(((int[]) entry.getValue())[2]))) {
                                    if (!Bh.field_1724.method_31548().method_5438(i).method_7960() && (Bh.field_1724.method_31548().method_5438(i).method_7909() instanceof class_1770) && class_1770.method_7804(Bh.field_1724.method_31548().method_5438(i))) {
                                        ((int[]) entry.getValue())[2] = i;
                                    }
                                }
                            }
                        } else if (iHj > 0 && entry.getKey() == class_1304VarMethod_7685 && iHj > ((int[]) entry.getValue())[1] && iHj > ((int[]) entry.getValue())[3]) {
                            ((int[]) entry.getValue())[2] = i;
                            ((int[]) entry.getValue())[3] = iHj;
                        }
                    }
                }
            }
            for (Map.Entry entry2 : map.entrySet()) {
                if (((int[]) entry2.getValue())[2] != -1) {
                    if (((int[]) entry2.getValue())[2] < 9) {
                        switch (((j) this.Sz.al()).ordinal()) {
                            case 0:
                                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 44 - ((int[]) entry2.getValue())[0], ((int[]) entry2.getValue())[2], class_1713.field_7791, Bh.field_1724);
                                a.a.a.a.b.d.b.zw();
                                break;
                            case 1:
                                int i2 = Bh.field_1724.method_31548().field_7545;
                                a.a.a.a.b.d.c.zU(((int[]) entry2.getValue())[2]);
                                bI(id -> {
                                    return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
                                });
                                a.a.a.a.b.d.c.zU(i2);
                                break;
                        }
                        return;
                    }
                    if (Bh.field_1724.field_7498 == Bh.field_1724.field_7512) {
                        int i3 = 44 - ((int[]) entry2.getValue())[0];
                        int i4 = ((int[]) entry2.getValue())[2];
                        switch (((x) this.SA.al()).ordinal()) {
                            case 0:
                                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, i4, 0, class_1713.field_7790, Bh.field_1724);
                                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, i3, 0, class_1713.field_7790, Bh.field_1724);
                                if (((int[]) entry2.getValue())[1] != -1) {
                                    Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, i4, 0, class_1713.field_7790, Bh.field_1724);
                                }
                                break;
                            case 1:
                                Bh.method_1562().method_52787(new class_2838(i4));
                                bI(id2 -> {
                                    return new class_2886(class_1268.field_5808, id2, Addon.m.CM(), Addon.m.CO());
                                });
                                Bh.method_1562().method_52787(new class_2838(i4));
                                break;
                        }
                        a.a.a.a.b.d.b.zw();
                        return;
                    }
                    return;
                }
            }
        }
    }

    private native boolean cT();

    private static native Object Hk(char c);
}
