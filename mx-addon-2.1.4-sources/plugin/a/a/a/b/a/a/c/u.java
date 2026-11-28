package a.a.a.b.a.a.c;

import a.a.a.a.a.a.C0022s;
import a.a.a.a.a.a.aa;
import dev.mx.addon.Addon;
import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2596;
import net.minecraft.class_2886;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/u.class */
public class u extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f et;
    private final a.a.a.b.a.b.b.f er;
    private final a.a.a.b.a.b.b.d wH;
    private boolean Pq;
    public final a.a.a.b.a.b.b.i Pn;
    private final a.a.a.b.a.b.b.d Po;
    private final a.a.a.b.a.b.b.d HM;
    private final a.a.a.b.a.b.b.d ep;
    public static u Pm;
    private final a.a.a.b.a.b.b.f dA;
    public static boolean bP;
    private final a.a.a.b.a.b.b.b Pp;
    private final a.a.a.b.a.b.b.i ek;
    public final a.a.a.b.a.b.b.d bK;
    private final a.a.a.b.a.b.b.d eq;
    public static boolean $skidonion$142356214;

    @a.a.a.a.a.b.b
    public void kN(C0022s event) {
        int iAn;
        if (bG()) {
            return;
        }
        if (this.ek.aq(a.a.a.b.a.b.a.c.oe) && event.s()) {
            return;
        }
        if (this.ek.aq(a.a.a.b.a.b.a.c.of) && event.t()) {
            return;
        }
        if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
            return;
        }
        if (this.Po.u()) {
            if (this.Pp.p()) {
                this.Pq = true;
                return;
            } else {
                if (this.Pq) {
                    this.Pq = false;
                    if (EG()) {
                        nv(Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (!fK()) {
            nv(Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
            bl();
            return;
        }
        if (Addon.m.Cr(Bh.field_1724.method_36454(), Bh.field_1724.method_36455(), this.dA.P())) {
            if (this.wH.u()) {
                nv(Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
            } else {
                bP = true;
                if (Bh.field_1724.method_6047().method_7909() == class_1802.field_8634) {
                    bI(id -> {
                        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
                    });
                    a.a.a.a.b.d.b.zv(class_1268.field_5808, (a.a.a.b.a.b.a.a) this.Pn.al());
                } else if (!this.bK.u() || (iAn = a.a.a.a.b.d.c.An(class_1802.field_8634)) == -1) {
                    int iPv = a.a.a.a.b.d.c.pv(class_1802.field_8634);
                    if (iPv != -1) {
                        int i = Bh.field_1724.method_31548().field_7545;
                        a.a.a.a.b.d.c.zU(iPv);
                        bI(id2 -> {
                            return new class_2886(class_1268.field_5808, id2, Addon.m.CM(), Addon.m.CO());
                        });
                        a.a.a.a.b.d.b.zv(class_1268.field_5808, (a.a.a.b.a.b.a.a) this.Pn.al());
                        a.a.a.a.b.d.c.zU(i);
                    }
                } else {
                    a.a.a.a.b.d.c.zS(iAn, Bh.field_1724.method_31548().field_7545);
                    bI(id3 -> {
                        return new class_2886(class_1268.field_5808, id3, Addon.m.CM(), Addon.m.CO());
                    });
                    a.a.a.a.b.d.b.zv(class_1268.field_5808, (a.a.a.b.a.b.a.a) this.Pn.al());
                    a.a.a.a.b.d.c.zS(iAn, Bh.field_1724.method_31548().field_7545);
                    a.a.a.a.b.d.b.zw();
                }
                bP = false;
            }
            bl();
        }
    }

    private static /* synthetic */ class_2596 ny(float yaw, float pitch, int id) {
        return new class_2886(class_1268.field_5808, id, yaw, pitch);
    }

    private native boolean EG();

    @Override // a.a.a.b.a.b
    public void v() {
        if (this.Po.u()) {
            this.Pq = false;
            return;
        }
        if (bG()) {
            bl();
            return;
        }
        if (Pm.bK.u()) {
            if (a.a.a.a.b.d.c.An(class_1802.field_8634) == -1) {
                bl();
                return;
            }
        } else if (a.a.a.a.b.d.c.pv(class_1802.field_8634) == -1) {
            bl();
            return;
        }
        if (fK()) {
            return;
        }
        if (!this.bK.u() || a.a.a.a.b.d.b.zk()) {
            if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
                return;
            }
            nv(Bh.field_1724.method_36454(), Bh.field_1724.method_36455());
            bl();
        }
    }

    static {
        ___.___(370, u.class);
        ____.___370_40(u.class);
    }

    public u() {
        super((String) EJ((char) (-903806976)), a.a.a.b.a.h.eJ);
        this.bK = bA(new a.a.a.b.a.b.b.d((String) EJ((char) (-820772863)), true));
        this.ek = bB(new a.a.a.b.a.b.b.i((String) EJ((char) 855638018), a.a.a.b.a.b.a.c.od));
        this.Pn = bB(new a.a.a.b.a.b.b.i((String) EJ((char) (-613416957)), a.a.a.b.a.b.a.a.ax));
        this.HM = bA(new a.a.a.b.a.b.b.d((String) EJ((char) (-732626940)), true));
        this.Po = bA(new a.a.a.b.a.b.b.d((String) EJ((char) (-527499259)), false).l((String) EJ((char) (-1764032506))));
        String str = (String) EJ((char) 2490375);
        a.a.a.b.a.b.b.d dVar = this.Po;
        Objects.requireNonNull(dVar);
        this.Pp = bC(new a.a.a.b.a.b.b.b(str, -1, dVar::u)).l((String) EJ((char) 1928790024));
        this.ep = bA(new a.a.a.b.a.b.b.d((String) EJ((char) 85524489), false).B());
        String str2 = (String) EJ((char) 128385034);
        a.a.a.b.a.b.b.d dVar2 = this.ep;
        Objects.requireNonNull(dVar2);
        this.eq = bA(new a.a.a.b.a.b.b.d(str2, true, dVar2::y));
        String str3 = (String) EJ((char) 54067211);
        a.a.a.b.a.b.b.d dVar3 = this.ep;
        Objects.requireNonNull(dVar3);
        this.er = bz(new a.a.a.b.a.b.b.f(str3, 0.05d, 0.0d, 1.0d, 0.01d, dVar3::y));
        String str4 = (String) EJ((char) 489291788);
        a.a.a.b.a.b.b.d dVar4 = this.ep;
        Objects.requireNonNull(dVar4);
        this.dA = bz(new a.a.a.b.a.b.b.f(str4, 20.0d, 0.0d, 360.0d, 0.1d, dVar4::y));
        String str5 = (String) EJ((char) 782237709);
        a.a.a.b.a.b.b.d dVar5 = this.ep;
        Objects.requireNonNull(dVar5);
        this.et = bz(new a.a.a.b.a.b.b.f(str5, 100, 0, 100, dVar5::y));
        String str6 = (String) EJ((char) 138149902);
        a.a.a.b.a.b.b.d dVar6 = this.ep;
        Objects.requireNonNull(dVar6);
        this.wH = bA(new a.a.a.b.a.b.b.d(str6, true, dVar6::y));
        this.Pq = false;
        aU((String) EJ((char) 1694695439));
        Pm = this;
    }

    public native boolean EH();

    public native void nv(float yaw, float pitch);

    private static /* synthetic */ class_2596 nz(float yaw, float pitch, int id) {
        return new class_2886(class_1268.field_5808, id, yaw, pitch);
    }

    @a.a.a.a.a.b.b
    public void al(aa event) {
        if (fK()) {
            event.h(Bh.field_1724.method_36454(), Bh.field_1724.method_36455(), this.er.P(), this.et.P());
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.Pq = false;
    }

    private native boolean fK();

    private static /* synthetic */ class_2596 EI(float yaw, float pitch, int id) {
        return new class_2886(class_1268.field_5808, id, yaw, pitch);
    }

    private static native Object EJ(char c);
}
