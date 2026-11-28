package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1511;
import net.minecraft.class_1799;
import net.minecraft.class_2824;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/aC.class */
public class aC extends a.a.a.b.a.b {
    private class_2824 ra;
    private final a.a.a.b.a.b.b.d Sn;
    private final C0031b bO;
    private final a.a.a.b.a.b.b.f bA;
    boolean eb;
    private final a.a.a.b.a.b.b.i FR;
    public static boolean $skidonion$261564340;

    static {
        ___.___(401, aC.class);
        ____.___401_00(aC.class);
    }

    private native void He(double minDamage);

    /* JADX INFO: renamed from: Hf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public native boolean Hg(class_1799 stack, double minDamage);

    public aC() {
        super((String) Hi((char) (-1488650240)), a.a.a.b.a.h.eF);
        this.FR = bB(new a.a.a.b.a.b.b.i((String) Hi((char) 1361182721), aT.oQ));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) Hi((char) 1818361858), 100, 0, 500).X((String) Hi((char) (-916652029))));
        this.Sn = bA(new a.a.a.b.a.b.b.d((String) Hi((char) 236191748), true));
        this.bO = new C0031b();
        this.eb = false;
        this.ra = null;
        aU((String) Hi((char) (-1619132411)));
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((aT) this.FR.al()).name();
    }

    @a.a.a.a.a.b.b(c = 200)
    public void C(a.a.a.a.a.a.Q event) {
        class_1293 class_1293VarMethod_6112;
        if (bG() || event.q() || this.eb || (class_1293VarMethod_6112 = Bh.field_1724.method_6112(class_1294.field_5911)) == null) {
            return;
        }
        double dMethod_5578 = ((double) (class_1293VarMethod_6112.method_5578() + 1)) * 4.0d;
        if (!Hg(Bh.field_1724.method_6047(), dMethod_5578) && this.bO.e(this.bA.O())) {
            class_2824 class_2824VarO = event.o();
            if (class_2824VarO instanceof class_2824) {
                class_2824 class_2824Var = class_2824VarO;
                if (C0123ak.BZ(class_2824Var) == class_2824.class_5907.field_29172) {
                    if (!this.Sn.u() || (C0123ak.ox(class_2824Var) instanceof class_1511)) {
                        this.ra = class_2824Var;
                        this.bO.a();
                        this.eb = true;
                        He(dMethod_5578);
                        this.eb = false;
                        event.p();
                    }
                }
            }
        }
    }

    private static native Object Hi(char c);
}
