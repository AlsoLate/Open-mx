package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0025v;
import a.a.a.a.b.a.C0031b;
import net.minecraft.class_1304;
import net.minecraft.class_1770;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/q.class */
public class C0102q extends a.a.a.b.a.b {
    private int nV;
    private final a.a.a.b.a.b.b.f nT;
    private final a.a.a.b.a.b.b.f nU;
    private final a.a.a.b.a.b.b.f nS;
    private final C0031b O;
    public static C0102q nR;
    public static boolean $skidonion$764525948;

    static {
        ___.___(118, C0102q.class);
        ____.___118_00(C0102q.class);
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.nV = 0;
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return String.format((String) a((char) (-183959552)), Integer.valueOf(this.nS.Q()));
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.nV = 0;
    }

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (bG() || event.s()) {
            return;
        }
        if (this.nV > 0) {
            if (this.O.e(this.nU.O())) {
                Bh.field_1690.field_1903.method_23481(true);
                this.nV--;
                this.O.a();
                return;
            }
            return;
        }
        if (Bh.field_1724.method_6128()) {
            class_1799 class_1799VarMethod_6118 = Bh.field_1724.method_6118(class_1304.field_6174);
            if (class_1799VarMethod_6118.method_31574(class_1802.field_8833) && class_1770.method_7804(class_1799VarMethod_6118) && class_1799VarMethod_6118.method_7936() - class_1799VarMethod_6118.method_7919() <= this.nS.Q()) {
                this.nV = this.nT.Q();
                this.O.a();
            }
        }
    }

    public C0102q() {
        super((String) a((char) 1696727041), (String) a((char) 1769472002), a.a.a.b.a.h.eI);
        this.nS = bz(new a.a.a.b.a.b.b.f((String) a((char) 256835587), 10.0d, 1.0d, 50.0d, 1.0d).l((String) a((char) (-1503789052))));
        this.nT = bz(new a.a.a.b.a.b.b.f((String) a((char) 2035548165), 1.0d, 0.0d, 10.0d, 1.0d).l((String) a((char) (-179437562))));
        this.nU = bz(new a.a.a.b.a.b.b.f((String) a((char) (-1789198329)), 50.0d, 0.0d, 500.0d, 10.0d).X((String) a((char) 1880948744)).l((String) a((char) 1847525385)));
        this.O = new C0031b();
        aU((String) a((char) 1414791178));
        nR = this;
    }

    private static native Object a(char c);
}
