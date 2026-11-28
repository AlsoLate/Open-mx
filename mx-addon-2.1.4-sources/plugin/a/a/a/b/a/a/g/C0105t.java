package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1684;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2664;
import net.minecraft.class_2886;
import net.minecraft.class_3417;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/t.class */
public class C0105t extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f ph;
    private boolean pl;
    private class_243 pj;
    private final C0031b pi;
    private final Set pk;
    private final a.a.a.b.a.b.b.f jv;
    private final a.a.a.b.a.b.b.f ew;
    public static C0105t pf;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.f pg;
    public static boolean $skidonion$807139121;

    private native float[] nt(class_243 eye, float baseYaw, class_243 landing);

    private native void nv(float yaw, float pitch);

    private static /* synthetic */ class_2596 ny(float yaw, float pitch, int id) {
        return new class_2886(class_1268.field_5810, id, yaw, pitch);
    }

    private native class_243 nq(class_1684 pearl);

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        class_1657 class_1657Var;
        class_243 class_243VarNq;
        if (!bG() && Bh.field_1724.method_6032() > this.pg.P() && this.pi.h(this.bA.Q())) {
            class_243 class_243VarMethod_19538 = Bh.field_1724.method_19538();
            double dO = this.ew.O();
            List<class_1684> listMethod_8390 = Bh.field_1687.method_8390(class_1684.class, new class_238(class_243VarMethod_19538.field_1352 - dO, class_243VarMethod_19538.field_1351 - dO, class_243VarMethod_19538.field_1350 - dO, class_243VarMethod_19538.field_1352 + dO, class_243VarMethod_19538.field_1351 + dO, class_243VarMethod_19538.field_1350 + dO), e -> {
                return (e == null || !e.method_5805() || e.method_18798().equals(class_243.field_1353)) ? false : true;
            });
            if (listMethod_8390.isEmpty()) {
                return;
            }
            for (class_1684 class_1684Var : listMethod_8390) {
                if (!this.pk.contains(Integer.valueOf(class_1684Var.method_5628()))) {
                    class_1657 class_1657VarMethod_24921 = class_1684Var.method_24921();
                    if ((class_1657VarMethod_24921 instanceof class_1657) && (class_1657Var = class_1657VarMethod_24921) != Bh.field_1724 && !Addon.p.au(class_1657Var) && (class_243VarNq = nq(class_1684Var)) != null && Bh.field_1724.method_5707(class_243VarNq) >= 1.0d) {
                        this.pj = class_243VarNq;
                        this.pi.a();
                        this.pk.add(Integer.valueOf(class_1684Var.method_5628()));
                        break;
                    }
                }
            }
            if (this.j.al() == A.fx) {
                nm();
            } else {
                nn();
            }
            this.pk.removeIf(id -> {
                class_1297 class_1297VarMethod_8469 = Bh.field_1687.method_8469(id.intValue());
                return class_1297VarMethod_8469 == null || !class_1297VarMethod_8469.method_5805();
            });
        }
    }

    private native void nm();

    private native void no(class_243 target);

    @Override // a.a.a.b.a.b
    public void v() {
        this.pj = null;
        this.pk.clear();
        this.pl = false;
    }

    private native C0094i nu(class_243 start, float yaw, float pitch);

    private native class_243 np();

    @Override // a.a.a.b.a.b
    public void z() {
        this.pj = null;
        this.pk.clear();
        this.pl = false;
    }

    private static /* synthetic */ class_2596 nw(float yaw, float pitch, int id) {
        return new class_2886(class_1268.field_5808, id, yaw, pitch);
    }

    private static /* synthetic */ class_2596 nz(float yaw, float pitch, int id) {
        return new class_2886(class_1268.field_5808, id, yaw, pitch);
    }

    private native float[] ns(class_243 eye, float yaw, class_243 landing);

    @a.a.a.a.a.b.b
    public void kD(C0006c event) {
        if (!bG() && this.pl && this.j.al() == A.fy) {
            class_2664 class_2664VarO = event.o();
            if (class_2664VarO instanceof class_2664) {
                class_2664 class_2664Var = class_2664VarO;
                if (class_2664Var.method_55331() == class_3417.field_49044 && Bh.field_1724.method_5649(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()) <= 5.0d) {
                    this.pl = false;
                    if (this.pj == null) {
                        return;
                    }
                    class_243 class_243Var = this.pj;
                    this.pj = null;
                    this.pi.a();
                    no(class_243Var);
                }
            }
        }
    }

    static {
        ___.___(131, C0105t.class);
        ____.___131_170(C0105t.class);
    }

    private native void nr(class_243 landing);

    private static /* synthetic */ class_2596 nx(float yaw, float pitch, int id) {
        return new class_2886(class_1268.field_5808, id, yaw, pitch);
    }

    private static /* synthetic */ class_2596 nA(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    private native void nn();

    public C0105t() {
        super((String) nD((char) 451084288), (String) nD((char) (-137560063)), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) nD((char) 883621890), A.fx)).l((String) nD((char) 1805713411));
        this.pg = bz(new a.a.a.b.a.b.b.f((String) nD((char) (-648675324)), 10.0d, 0.0d, 36.0d, 0.5d).X((String) nD((char) 821690373)));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) nD((char) 1470169094), 30.0d, 0.0d, 64.0d, 0.5d).X((String) nD((char) (-2117402617))));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) nD((char) (-1905983480)), 150, 0, 1000).X((String) nD((char) (-1267073015))));
        this.ph = bz(new a.a.a.b.a.b.b.f((String) nD((char) 1394671626), 4.0d, 1.0d, 32.0d, 0.5d).X((String) nD((char) 1845100551)));
        this.jv = bz(new a.a.a.b.a.b.b.f((String) nD((char) 730857483), 15.0d, 0.0d, 100.0d, 0.5d, () -> {
            return this.j.al() == A.fy;
        }).X((String) nD((char) (-2073886713)))).l((String) nD((char) 792330252));
        this.pi = new C0031b();
        this.pj = null;
        this.pk = new HashSet();
        this.pl = false;
        aU((String) nD((char) 1437007873));
        pf = this;
    }

    private static native Object nD(char c);
}
