package a.a.a.b.a.a.g;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/F.class */
public class F extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.i j;
    boolean AH;
    public static F AG;
    public static boolean $skidonion$52447927;

    static {
        ___.___(216, F.class);
        ____.___216_00(F.class);
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        if (this.j.aq(L.iD)) {
            Bh.field_1690.field_1894.method_23481(true);
            return;
        }
        if (this.j.aq(L.iE)) {
            if (!this.AH) {
                a.a.a.a.b.h.f.mA();
                this.AH = true;
            } else {
                if (a.a.a.a.b.h.f.mF()) {
                    return;
                }
                bl();
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        a.a.a.a.b.h.f.mE();
    }

    public F() {
        super((String) uf((char) 109707264), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) uf((char) (-920780799)), L.iD));
        this.AH = false;
        aU((String) uf((char) (-2053636094)));
        AG = this;
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.AH = false;
    }

    @Override // a.a.a.b.a.b
    public void bt() {
        bl();
    }

    public native boolean ue();

    private static native Object uf(char c);
}
