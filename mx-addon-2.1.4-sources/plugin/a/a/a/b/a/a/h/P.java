package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0017n;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1293;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1667;
import net.minecraft.class_1764;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2846;
import net.minecraft.class_2886;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/P.class */
public class P extends a.a.a.b.a.b {
    private class_2338 Dj;
    private final a.a.a.b.a.b.b.d Dc;
    private final a.a.a.b.a.b.b.d os;
    private final a.a.a.b.a.b.b.i Da;
    private final a.a.a.b.a.b.b.d Dg;
    private final a.a.a.b.a.b.b.d Db;
    private final a.a.a.b.a.b.b.d Dh;
    private int Di;
    private final a.a.a.b.a.b.b.d Dd;
    private final a.a.a.b.a.b.b.f pW;
    private final a.a.a.b.a.b.b.f bJ;
    private final a.a.a.b.a.b.b.d bG;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.d tF;
    private final a.a.a.b.a.b.b.d Df;
    private final C0031b Dk;
    private final a.a.a.b.a.b.b.d De;
    private final a.a.a.b.a.b.b.d CX;
    private final a.a.a.b.a.b.b.d CY;
    private final a.a.a.b.a.b.b.f hM;
    private final a.a.a.b.a.b.b.d CZ;
    private final a.a.a.b.a.b.b.d CW;
    private final a.a.a.b.a.b.b.i ec;
    public static boolean $skidonion$997544537;

    private native Iterable vZ();

    private native ArrayList vW();

    @Override // a.a.a.b.a.b
    public void am() {
        int iAp;
        if (this.CW.u() && (iAp = a.a.a.a.b.d.c.Ap(item -> {
            return item.method_7909() == class_1802.field_8399 && class_1764.method_7781(item);
        })) != -1 && this.CX.u()) {
            if (!(this.bG.u() && Bh.field_1724.method_6115()) && this.Dk.e(this.pW.O())) {
                this.Dk.a();
                float[] fArrWd = wd(-1);
                if (fArrWd == null) {
                    return;
                }
                int i = Bh.field_1724.method_31548().field_7545;
                a.a.a.a.b.d.c.zS(iAp, i);
                Addon.m.Cn(fArrWd[0], fArrWd[1]);
                bI(id -> {
                    return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
                });
                a.a.a.a.b.d.c.zS(iAp, i);
                if (!this.CY.u() || a.a.a.a.b.d.c.yV(class_1802.field_8399) <= 1) {
                    return;
                }
                a.a.a.a.b.d.c.zY(iAp);
            }
        }
    }

    private static /* synthetic */ boolean wl(class_1667 x) {
        return x.field_7578 < 1000;
    }

    private native class_1657 wa();

    private static /* synthetic */ boolean wk(class_1657 player) {
        return Math.abs(player.method_23318() - Bh.field_1724.method_23318()) <= 4.0d;
    }

    private native boolean pk(class_2338 pos);

    @Override // a.a.a.b.a.b
    public void v() {
        this.Di = 0;
        this.Dj = null;
    }

    private native List vY();

    private native float[] wd(int mode_id);

    private static /* synthetic */ boolean wh(class_1657 player) {
        return Math.abs(player.method_23318() - Bh.field_1724.method_23318()) <= 4.0d;
    }

    private static /* synthetic */ double wj(Iterable crossbowEffects, class_1657 player) {
        if (crossbowEffects == null) {
            return 0.0d;
        }
        int iMethod_5584 = 100000;
        Iterator it = crossbowEffects.iterator();
        while (it.hasNext()) {
            class_1293 class_1293VarMethod_6112 = player.method_6112(((class_1293) it.next()).method_5579());
            if (class_1293VarMethod_6112 == null) {
                return -1.0d;
            }
            if (iMethod_5584 > class_1293VarMethod_6112.method_5584()) {
                iMethod_5584 = class_1293VarMethod_6112.method_5584();
            }
        }
        return iMethod_5584;
    }

    public native class_1799 wb(class_1799 crossbowStack);

    private native void vV();

    private native boolean vX(class_2338 pos);

    @a.a.a.a.a.b.b
    private void C(a.a.a.a.a.a.Q event) {
        if (!bG() && this.Dc.u()) {
            class_2846 class_2846VarO = event.o();
            if ((class_2846VarO instanceof class_2846) && class_2846VarO.method_12363() == class_2846.class_2847.field_12974) {
                if (Bh.field_1724.method_6030().method_7909() == class_1802.field_8102 || Bh.field_1724.method_6047().method_7909() == class_1802.field_8399) {
                    vV();
                }
            }
        }
    }

    @a.a.a.a.a.b.b
    private void vU(C0017n event) {
        if (this.tF.u() && (event.h() instanceof class_1511)) {
            boolean zPk = pk(event.h().method_24515());
            boolean z = !pk(this.Dj);
            boolean z2 = this.Dj == null || Bh.field_1724.method_5858(event.h()) < Bh.field_1724.method_5707(this.Dj.method_46558());
            if (zPk) {
                if (z || z2) {
                    this.Dj = event.h().method_24515();
                }
            }
        }
    }

    private native C we();

    static {
        ___.___(avcodec.AV_CODEC_ID_ARBC, P.class);
        ____.___238_350(P.class);
    }

    public native boolean wf(class_2338 pos);

    @a.a.a.a.a.b.b
    public void vT(a.a.a.a.a.a.aa event) {
        C cWe;
        if (this.CZ.u() && (cWe = we()) != null) {
            boolean z = Bh.field_1724.method_6047().method_7909() == class_1802.field_8399 && class_1764.method_7781(Bh.field_1724.method_6047()) && (!this.CX.u() || cWe == C.fc);
            boolean z2 = Bh.field_1724.method_6030().method_7909() == class_1802.field_8102;
            if (z || z2) {
                float[] fArrWd = wd(cWe == C.fb ? 0 : 1);
                if (fArrWd == null) {
                    return;
                }
                event.h(fArrWd[0], fArrWd[1], 0.05f, 1.0f);
            }
        }
    }

    private native float[] wc(class_1657 target);

    public P() {
        super((String) wo((char) 729481216), a.a.a.b.a.h.eF);
        this.ec = bB(new a.a.a.b.a.b.b.i((String) wo((char) (-560070655)), EnumC0147n.bg));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) wo((char) (-1823604734)), 4.0d, 1.0d, 6.0d, 0.5d, () -> {
            return this.ec.aq(EnumC0147n.bg);
        })).l((String) wo((char) (-62980093)));
        this.CW = bA(new a.a.a.b.a.b.b.d((String) wo((char) 1600978948), true, () -> {
            return this.ec.aq(EnumC0147n.bg);
        })).B().l((String) wo((char) (-228327419)));
        this.CX = bA(new a.a.a.b.a.b.b.d((String) wo((char) 1794244614), true, () -> {
            return this.ec.aq(EnumC0147n.bg) && this.CW.y();
        })).l((String) wo((char) 937033735)).B();
        this.pW = bz(new a.a.a.b.a.b.b.f((String) wo((char) 267780104), 100.0d, 0.0d, 1000.0d, 1.0d, () -> {
            return this.ec.aq(EnumC0147n.bg) && this.CX.y();
        })).l((String) wo((char) (-478281719))).X((String) wo((char) 1855913994));
        this.CY = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-1444020213)), false, () -> {
            return this.ec.aq(EnumC0147n.bg) && this.CX.y();
        })).l((String) wo((char) 1257439244));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-88932339)), true, () -> {
            return this.ec.aq(EnumC0147n.bg);
        })).l((String) wo((char) 1151729678));
        this.CZ = bA(new a.a.a.b.a.b.b.d((String) wo((char) 275775503), true, () -> {
            return this.ec.aq(EnumC0147n.bg);
        })).B().l((String) wo((char) (-344522736)));
        this.Da = bB(new a.a.a.b.a.b.b.i((String) wo((char) (-336920559)), C.fc, () -> {
            return this.ec.aq(EnumC0147n.bg);
        })).l((String) wo((char) (-637206510)));
        this.Db = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-284884973)), true, () -> {
            return this.ec.aq(EnumC0147n.bh);
        })).l((String) wo((char) 1326579732));
        this.bJ = bz(new a.a.a.b.a.b.b.f((String) wo((char) 1350828053), 8.0d, 0.0d, 20.0d, 1.0d, () -> {
            return this.ec.aq(EnumC0147n.bh);
        })).l((String) wo((char) (-743571434)));
        this.Dc = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-1333788649)), true, () -> {
            return this.ec.aq(EnumC0147n.bh);
        })).l((String) wo((char) (-593493992)));
        this.Dd = bA(new a.a.a.b.a.b.b.d((String) wo((char) 71958553), true, () -> {
            return this.ec.aq(EnumC0147n.bh);
        })).l((String) wo((char) (-1881735142)));
        this.De = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-1264254949)), true, () -> {
            return this.ec.aq(EnumC0147n.bi);
        })).l((String) wo((char) (-2064056292)));
        this.tF = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-662831075)), true, () -> {
            return this.ec.aq(EnumC0147n.bi);
        })).l((String) wo((char) 1494548510)).B();
        this.hM = bz(new a.a.a.b.a.b.b.f((String) wo((char) 925368351), 8.0d, 0.0d, 30.0d, 0.5d, () -> {
            return this.ec.aq(EnumC0147n.bi) && this.tF.y();
        })).l((String) wo((char) 1542324256));
        this.Df = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-22020063)), true, () -> {
            return this.ec.aq(EnumC0147n.bi);
        })).l((String) wo((char) 1215496226));
        this.os = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-1638006749)), true, () -> {
            return this.ec.aq(EnumC0147n.bi);
        })).l((String) wo((char) 1554579492));
        this.Dg = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-1004601307)), true, () -> {
            return this.ec.aq(EnumC0147n.bi);
        })).l((String) wo((char) (-815398874)));
        this.Dh = bA(new a.a.a.b.a.b.b.d((String) wo((char) (-1866727385)), true, () -> {
            return this.ec.aq(EnumC0147n.bi);
        })).l((String) wo((char) (-737476568)));
        this.Di = 0;
        this.Dj = null;
        this.Dk = new C0031b();
        aU((String) wo((char) (-1270611927)));
    }

    private static native Object wo(char c);
}
