package a.a.a.b.a.a.g;

import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_1304;
import net.minecraft.class_1770;
import net.minecraft.class_1802;
import net.minecraft.class_2350;
import net.minecraft.class_2848;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/y.class */
public class C0110y extends a.a.a.b.a.b {
    private int ye;
    private final a.a.a.b.a.b.b.f yc;
    private final C0031b O;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f ya;
    private final a.a.a.b.a.b.b.f yb;
    private int yd;
    public static boolean $skidonion$539263237;

    static {
        ___.___(181, C0110y.class);
        ____.___181_10(C0110y.class);
    }

    public C0110y() {
        super((String) rU((char) 2074935296), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) rU((char) (-1073151999)), aa.lh)).l((String) rU((char) 2102132738));
        this.ya = bz(new a.a.a.b.a.b.b.f((String) rU((char) 1561198595), 0.01d, 0.01d, 0.1d, -1.0d, () -> {
            return this.j.aq(aa.lh);
        })).l((String) rU((char) (-1679097852)));
        this.yb = bz(new a.a.a.b.a.b.b.f((String) rU((char) 769261573), 5, 0, 20, () -> {
            return this.j.aq(aa.lh);
        })).l((String) rU((char) (-941293562)));
        this.yc = bz(new a.a.a.b.a.b.b.f((String) rU((char) 236519431), 3, 1, 20, () -> {
            return this.j.aq(aa.lh);
        })).l((String) rU((char) 285212680));
        this.O = new C0031b();
        this.yd = -1;
        aU((String) rU((char) (-1157496823)));
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.yd = -1;
        this.ye = 0;
    }

    @Override // a.a.a.b.a.b
    public void am() {
        if (this.j.aq(aa.lg)) {
            if (!rS() || a.a.a.a.b.d.b.zn() || J.wq()) {
                if (this.yd != -1) {
                    rT(6);
                    rT(this.yd);
                    rT(6);
                    this.yd = -1;
                    return;
                }
                return;
            }
            Addon.m.Cm(Bh.field_1724.method_24515().method_10087(10), class_2350.field_11036);
            if (this.yd == -1) {
                this.yd = a.a.a.a.b.d.c.xO(class_1802.field_8833);
                if (this.yd == -1) {
                    return;
                }
                rT(6);
                rT(this.yd);
                rT(6);
            }
            if (Bh.field_1724.method_6118(class_1304.field_6174).method_7909() instanceof class_1770) {
                Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12982));
                Bh.field_1724.method_23669();
            }
        }
    }

    @a.a.a.a.a.b.b(c = 200)
    private void bX(a.a.a.a.a.a.V event) {
        if (rS() && a.a.a.a.b.d.b.zn() && !Bh.field_1690.field_1903.method_1434()) {
            if (!this.O.f(this.yb.Q()) || this.ye >= this.yc.Q()) {
                this.ye = 0;
                this.O.a();
            } else {
                event.O(this.ya.O());
                this.ye++;
            }
        }
    }

    private native void rT(int slotId);

    private native boolean rS();

    private static native Object rU(char c);
}
