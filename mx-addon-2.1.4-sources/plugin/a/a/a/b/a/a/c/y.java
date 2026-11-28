package a.a.a.b.a.a.c;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.Random;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2664;
import net.minecraft.class_2886;
import net.minecraft.class_3417;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/y.class */
public class y extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d UX;
    private final C0031b Gq;
    private boolean Gr;
    private final a.a.a.b.a.b.b.f PU;
    private final a.a.a.b.a.b.b.d cH;
    private boolean UY;
    private final Random lp;
    private final a.a.a.b.a.b.b.f Gp;
    private final C0031b O;
    private final a.a.a.b.a.b.b.f UW;
    private final a.a.a.b.a.b.b.f jv;
    public static y UV;
    public static boolean $skidonion$203003327;

    @a.a.a.a.a.b.b
    public void u(U event) {
        int iPv;
        class_243 class_243VarNp;
        if (bG() || Bh.method_1562() == null) {
            return;
        }
        if (!(a.a.a.a.b.d.b.zq(Bh.field_1724) <= this.UW.P())) {
            this.UY = false;
            return;
        }
        if (this.UY) {
            return;
        }
        if (this.Gr) {
            if (!this.O.e(1500.0d)) {
                return;
            } else {
                this.Gr = false;
            }
        }
        if (Bh.field_1724.method_7357().method_7904(class_1802.field_49098) || !this.Gq.h(this.Gp.Q()) || (iPv = pv(class_1802.field_49098)) == -1 || (class_243VarNp = np()) == null) {
            return;
        }
        int iAf = a.a.a.a.b.d.c.Af();
        Addon.m.Co(class_243VarNp);
        ig(iPv, iAf);
        bI(id -> {
            return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
        });
        ig(iPv, iAf);
        this.Gr = true;
        this.UY = true;
        this.O.a();
        this.Gq.a();
    }

    private native int pv(class_1792 item);

    @a.a.a.a.a.b.b
    public void kD(C0006c event) {
        if (bG() || !this.Gr) {
            return;
        }
        class_2664 class_2664VarO = event.o();
        if (class_2664VarO instanceof class_2664) {
            class_2664 class_2664Var = class_2664VarO;
            if (class_2664Var.method_55331() == class_3417.field_49044 && Bh.field_1724.method_5649(class_2664Var.method_11475(), class_2664Var.method_11477(), class_2664Var.method_11478()) <= 5.0d) {
                this.Gr = false;
                this.O.a();
                IF();
            }
        }
    }

    private native class_243 IG();

    static {
        ___.___(444, y.class);
        ____.___444_50(y.class);
    }

    private native void ig(int slot, int select);

    private native void IF();

    private native class_243 np();

    @Override // a.a.a.b.a.b
    public void v() {
        this.UY = false;
        this.Gr = false;
        this.O.a();
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.Gr = false;
    }

    public y() {
        super((String) IH((char) 1926627328), (String) IH((char) 1177550849), a.a.a.b.a.h.eJ);
        this.UW = bz(new a.a.a.b.a.b.b.f((String) IH((char) (-1952579582)), 6.0d, 1.0d, 20.0d, 0.5d).l((String) IH((char) (-1621557245))));
        this.jv = bz(new a.a.a.b.a.b.b.f((String) IH((char) (-880017404)), 15.0d, 1.0d, 64.0d, 0.5d).X((String) IH((char) 1604976645)).l((String) IH((char) 1016266758)));
        this.UX = bA(new a.a.a.b.a.b.b.d((String) IH((char) 1489567751), true).l((String) IH((char) (-534249464))));
        this.PU = bz(new a.a.a.b.a.b.b.f((String) IH((char) (-612499447)), 16.0d, 1.0d, 64.0d, 0.5d).X((String) IH((char) (-1109131259))).l((String) IH((char) 1694826506)));
        this.Gp = bz(new a.a.a.b.a.b.b.f((String) IH((char) 1624834059), 0.0d, 0.0d, 1000.0d, 50.0d).X((String) IH((char) 1044905996)).l((String) IH((char) 830668813)));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) IH((char) 1138622478), true).l((String) IH((char) (-568393713))));
        this.O = new C0031b();
        this.Gq = new C0031b();
        this.lp = new Random();
        this.Gr = false;
        this.UY = false;
        aU((String) IH((char) 1316487184));
        UV = this;
    }

    private static native Object IH(char c);
}
