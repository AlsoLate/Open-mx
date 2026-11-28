package a.a.a.b.a.a.c;

import a.a.a.a.a.a.C0012i;
import a.a.a.a.a.a.U;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/h.class */
public class h extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d pe;
    private final a.a.a.b.a.b.b.f pb;
    private final a.a.a.b.a.b.b.d pc;
    public static h oZ;
    private final a.a.a.b.a.b.b.d pa;
    private final a.a.a.b.a.b.b.d bH;
    private final a.a.a.b.a.b.b.f pd;
    public static boolean $skidonion$1093743074;

    @a.a.a.a.a.b.b
    public void nl(C0012i event) {
        if (this.pe.u()) {
            event.p();
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.pa.u()) {
            Bh.field_1724.method_36456(this.bH.u() ? Math.round((Bh.field_1724.method_36454() + 1.0f) / 45.0f) * 45.0f : this.pb.P());
        }
        if (this.pc.u()) {
            Bh.field_1724.method_36457(this.pd.P());
        }
    }

    public h() {
        super((String) nm((char) 1008599040), a.a.a.b.a.h.eJ);
        this.pa = bA(new a.a.a.b.a.b.b.d((String) nm((char) (-1347158015)), true));
        this.bH = bA(new a.a.a.b.a.b.b.d((String) nm((char) 1318060034), true));
        this.pb = bz(new a.a.a.b.a.b.b.f((String) nm((char) (-1353973760)), 0.0d, -180.0d, 180.0d, 0.1d, () -> {
            return !this.bH.u();
        }));
        this.pc = bA(new a.a.a.b.a.b.b.d((String) nm((char) (-1653014525)), true));
        this.pd = bz(new a.a.a.b.a.b.b.f((String) nm((char) (-697368572)), 0.0d, -90.0d, 90.0d, 0.1d));
        this.pe = bA(new a.a.a.b.a.b.b.d((String) nm((char) (-584384507)), true));
        aU((String) nm((char) 1414529030));
        oZ = this;
    }

    static {
        ___.___(129, h.class);
        ____.___129_40(h.class);
    }

    private static native Object nm(char c);
}
