package a.a.a.b.a.a.b;

import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/i.class */
public class C0049i extends a.a.a.b.a.b {
    final a.a.a.b.a.b.b.h nB;
    public static C0049i nA;
    final C0031b O;
    boolean nC;
    public static boolean $skidonion$1030336539;

    @a.a.a.a.a.b.b
    public void mG(a.a.a.a.a.a.M event) {
        if (event.b() == Bh.field_1724) {
            this.nC = true;
            this.O.a();
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.nC && this.O.d(2.0d)) {
            this.nC = false;
            Bh.field_1724.field_3944.method_45731(this.nB.ab());
        }
    }

    @Override // a.a.a.b.a.b
    public void bs() {
        this.nC = true;
        this.O.a();
    }

    public C0049i() {
        super((String) mH((char) 209190912), a.a.a.b.a.h.eG);
        this.nB = bx(new a.a.a.b.a.b.b.h((String) mH((char) (-1591869439)), (String) mH((char) (-778436606))));
        this.nC = false;
        this.O = new C0031b();
        aU((String) mH((char) 2039087107));
        nA = this;
    }

    static {
        ___.___(111, C0049i.class);
        ____.___111_40(C0049i.class);
    }

    private static native Object mH(char c);
}
