package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.Objects;
import net.minecraft.class_2708;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/o.class */
public class C0100o extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f kU;
    private final a.a.a.b.a.b.b.d kT;
    private final C0031b dV;
    private final a.a.a.b.a.b.b.f fE;
    private final a.a.a.b.a.b.b.d kV;
    boolean kW;
    private boolean kX;
    private final a.a.a.b.a.b.b.d kS;
    private final a.a.a.b.a.b.b.i j;
    public static boolean $skidonion$418157418;

    @a.a.a.a.a.b.b
    public void lq(a.a.a.a.a.a.R event) {
        if (bG() || Bh.field_1724.method_24828() || !this.kX) {
            return;
        }
        event.ai(this.kU.P());
    }

    static {
        ___.___(100, C0100o.class);
        ____.___100_10(C0100o.class);
    }

    private native boolean ls();

    private native int lr();

    @a.a.a.a.a.b.b
    public void kV(C0006c event) {
        if (bG() || !(event.o() instanceof class_2708)) {
            return;
        }
        this.dV.a();
    }

    @a.a.a.a.a.b.b(c = -100)
    public void bX(a.a.a.a.a.a.V event) {
        if (!bG() && Bh.field_1724.method_24828() && this.kV.u() && lr() != 0 && lr() <= this.fE.O() && ls()) {
            event.N(event.K() * 0.05d);
            event.P(event.M() * 0.05d);
        }
    }

    public C0100o() {
        super((String) lt((char) (-1600847872)), (String) lt((char) (-2066743295)), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) lt((char) 1097138178), O.iS));
        this.kS = bA(new a.a.a.b.a.b.b.d((String) lt((char) (-1063124989)), true, () -> {
            return this.j.al() == O.iS;
        }));
        this.kT = bA(new a.a.a.b.a.b.b.d((String) lt((char) (-1898250236)), false));
        String str = (String) lt((char) 216203269);
        a.a.a.b.a.b.b.d dVar = this.kT;
        Objects.requireNonNull(dVar);
        this.kU = bz(new a.a.a.b.a.b.b.f(str, 2.5d, 1.0d, 8.0d, 0.1d, dVar::u));
        this.kV = bA(new a.a.a.b.a.b.b.d((String) lt((char) (-1157169146)), true));
        this.fE = bz(new a.a.a.b.a.b.b.f((String) lt((char) (-1703215097)), 10.0d, 1.0d, 20.0d, 0.5d));
        this.dV = new C0031b();
        this.kW = false;
        aU((String) lt((char) (-550305784)));
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.kX = false;
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        if ((this.fE.O() > 0.0d && lr() > this.fE.O()) || Bh.field_1724.method_5757() || Bh.field_1724.method_5869() || Bh.field_1724.method_5771() || Bh.field_1724.method_21754() || !this.dV.h(1000L) || Bh.field_1724.method_6128() || Q.JS.bb() || bG() || Addon.g.iA(Bh.field_1724)) {
            return;
        }
        if (Bh.field_1724.method_24828() && this.j.al() == O.iS) {
            a.a.a.a.b.d.a.af(a.a.a.a.b.d.a.ae() - ((double) (this.kS.u() ? 0.62f : 1.0f)));
        }
        if (!this.kT.u()) {
            this.kX = false;
            return;
        }
        if (Bh.field_1724.method_24828()) {
            this.kX = false;
            a.a.a.a.b.d.a.af(-0.08d);
            this.kW = true;
        } else {
            if (this.kW) {
                this.kX = true;
            }
            if (a.a.a.a.b.d.a.ae() >= 0.0d) {
                this.kX = false;
            }
            this.kW = false;
        }
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((O) this.j.al()).name();
    }

    private static native Object lt(char c);
}
