package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0025v;
import net.minecraft.class_243;
import org.jetbrains.annotations.NotNull;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/a.class */
public class C0086a extends a.a.a.b.a.b {

    @NotNull
    public static class_243 ab;
    private final a.a.a.b.a.b.b.f Y;
    private final a.a.a.b.a.b.b.d Z;
    private final a.a.a.b.a.b.b.f X;
    private final a.a.a.b.a.b.b.d aa;
    public static C0086a W;
    public static boolean $skidonion$1465502866;

    @a.a.a.a.a.b.b
    public void H(a.a.a.a.a.a.V event) {
        if (a.a.a.a.b.h.f.mF() || Q.JS.bb() || C0107v.rm.bb() || C0096k.gP.bb()) {
            return;
        }
        if ((C0098m.jk.bb() && C0098m.jk.jl.al() != I.hv && C0098m.jk.jl.al() != I.hw) || Bh.field_1724.method_6128() || a.a.a.a.b.d.b.zn() || Bh.field_1724.method_5771() || Bh.field_1724.method_5799() || Bh.field_1724.method_31549().field_7479) {
            return;
        }
        if (a.a.a.a.b.d.a.V()) {
            double[] dArrAa = a.a.a.a.b.d.a.aa(I());
            event.N(dArrAa[0] + ab.method_10216());
            event.P(dArrAa[1] + ab.method_10215());
        } else if (this.Z.u()) {
            a.a.a.a.b.d.a.ad(ab.method_10216());
            a.a.a.a.b.d.a.ah(ab.method_10215());
        }
    }

    public native double I();

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (!event.s() || Bh.field_1724 == null || Bh.field_1724.method_18798().method_1033() >= 0.1d) {
            return;
        }
        ab = class_243.field_1353;
    }

    public C0086a() {
        super((String) J((char) (-388038656)), (String) J((char) 263979009), a.a.a.b.a.h.eI);
        this.X = bz(new a.a.a.b.a.b.b.f((String) J((char) (-394133502)), 0.2873d, 0.0d, 1.0d, 1.0E-4d)).l((String) J((char) (-1091108861)));
        this.Y = bz(new a.a.a.b.a.b.b.f((String) J((char) 585826308), 0.20110999999999998d, 0.0d, 1.0d, 1.0E-4d)).l((String) J((char) (-1561985019)));
        this.Z = bA(new a.a.a.b.a.b.b.d((String) J((char) 1271988230), true));
        this.aa = bA(new a.a.a.b.a.b.b.d((String) J((char) (-1517813753)), true));
        aU((String) J((char) (-1328676856)));
        W = this;
    }

    static {
        ___.___(14, C0086a.class);
        ____.___14_40(C0086a.class);
    }

    private static native Object J(char c);
}
