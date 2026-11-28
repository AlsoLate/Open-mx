package a.a.a.b.a.a.g;

import dev.mx.addon.Addon;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2846;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/V.class */
public class V extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.d rp;
    public final a.a.a.b.a.b.b.d Dh;
    public final a.a.a.b.a.b.b.f Kx;
    public final a.a.a.b.a.b.b.f Kw;
    public final a.a.a.b.a.b.b.d Kv;
    private final a.a.a.b.a.b.b.f Ky;
    private boolean Aw;
    public final a.a.a.b.a.b.b.i j;
    public static V Ku;
    public static boolean $skidonion$1676040487;

    @a.a.a.a.a.b.b(c = -100)
    public void lq(a.a.a.a.a.a.R event) {
        if (this.Aw && this.j.al() == T.ji) {
            event.ai(this.Ky.P());
        }
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        this.Aw = !Bh.field_1724.method_24828() && (Bh.field_1690.field_1832.method_1434() || !this.Dh.u()) && Addon.g.iA(Bh.field_1724);
        if (this.Aw && this.j.aq(T.jh)) {
            a.a.a.a.b.d.a.af(-this.Ky.O());
        }
        if (this.rp.u()) {
            if (Bh.field_1690.field_1832.method_1434() || !this.Dh.u()) {
                for (class_2338 class_2338Var : AE()) {
                    if (this.Kv.u()) {
                        Bh.method_1562().method_52787(new class_2846(class_2846.class_2847.field_12971, class_2338Var, class_2350.field_11033));
                    }
                    Bh.method_1562().method_52787(new class_2846(class_2846.class_2847.field_12973, class_2338Var, class_2350.field_11033));
                }
            }
        }
    }

    public native List AE();

    static {
        ___.___(315, V.class);
        ____.___315_60(V.class);
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((T) this.j.al()).name();
    }

    public V() {
        super((String) AF((char) (-1600520192)), (String) AF((char) (-780206079)), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) AF((char) (-250937342)), T.jh));
        this.Dh = bA(new a.a.a.b.a.b.b.d((String) AF((char) 2093940739), true));
        this.rp = bA(new a.a.a.b.a.b.b.d((String) AF((char) (-2020147196)), false).B());
        String str = (String) AF((char) 1356201989);
        a.a.a.b.a.b.b.d dVar = this.rp;
        Objects.requireNonNull(dVar);
        this.Kv = bA(new a.a.a.b.a.b.b.d(str, true, dVar::y));
        this.Kw = bz(new a.a.a.b.a.b.b.f((String) AF((char) (-2072051706)), 25.0d, 0.0d, 100.0d, 0.1d, () -> {
            return this.j.al() == T.jj;
        }).X((String) AF((char) (-852361209))));
        this.Kx = bz(new a.a.a.b.a.b.b.f((String) AF((char) 384303112), 100.0d, 0.0d, 100.0d, 0.1d, () -> {
            return this.j.al() == T.jj;
        }).X((String) AF((char) 489226247)));
        this.Ky = bz(new a.a.a.b.a.b.b.f((String) AF((char) (-694353911)), 3.0d, 0.0d, 8.0d, () -> {
            return this.j.al() == T.jh || this.j.al() == T.ji;
        }));
        this.Aw = false;
        aU((String) AF((char) (-986972150)));
        Ku = this;
    }

    private static native Object AF(char c);
}
