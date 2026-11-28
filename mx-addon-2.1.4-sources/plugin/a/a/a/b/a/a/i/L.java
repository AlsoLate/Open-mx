package a.a.a.b.a.a.i;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/L.class */
public class L extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.d aZ;
    public final a.a.a.b.a.b.b.i lt;
    public final a.a.a.b.a.b.b.f lh;
    public final a.a.a.b.a.b.b.f RR;
    public static L RN;
    public final a.a.a.b.a.b.b.h RO;
    public final a.a.a.b.a.b.b.h RP;
    public final a.a.a.b.a.b.b.f RQ;
    public static boolean $skidonion$1917537825;

    @Override // a.a.a.b.a.b
    public void z() {
        a.a.a.c.a.l.c();
    }

    public void GC() {
        if (bb()) {
            try {
                if (a.a.a.c.a.l.f189a != null) {
                    a.a.a.c.a.l.f189a.close();
                }
                if (a.a.a.c.a.l.b != null) {
                    a.a.a.c.a.l.b.close();
                }
                if (this.RO.ab().equals((String) GD((char) 577568768))) {
                    if (this.RP.ab().equals((String) GD((char) 499712001))) {
                        a.a.a.c.a.l.f189a = a.a.a.c.a.l.f(this.lh.Q(), this.RO.ab(), ((EnumC0164e) this.lt.al()).t());
                        a.a.a.c.a.l.b = a.a.a.c.a.l.f(6.0f, this.RO.ab(), ((EnumC0164e) this.lt.al()).t());
                    } else {
                        a.a.a.c.a.l.f189a = a.a.a.c.a.l.d(this.lh.Q(), this.RO.ab(), ((EnumC0164e) this.lt.al()).t(), this.RP.ab());
                        a.a.a.c.a.l.b = a.a.a.c.a.l.d(6.0f, this.RO.ab(), ((EnumC0164e) this.lt.al()).t(), this.RP.ab());
                    }
                } else if (this.RP.ab().equals((String) GD((char) 1088749569))) {
                    a.a.a.c.a.l.f189a = a.a.a.c.a.l.h(this.lh.Q(), this.RO.ab(), ((EnumC0164e) this.lt.al()).t());
                    a.a.a.c.a.l.b = a.a.a.c.a.l.h(6, this.RO.ab(), ((EnumC0164e) this.lt.al()).t());
                } else {
                    a.a.a.c.a.l.f189a = a.a.a.c.a.l.g(this.lh.Q(), this.RO.ab(), ((EnumC0164e) this.lt.al()).t(), this.RP.ab());
                    a.a.a.c.a.l.b = a.a.a.c.a.l.g(6, this.RO.ab(), ((EnumC0164e) this.lt.al()).t(), this.RP.ab());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        GC();
    }

    public L() {
        super((String) GD((char) (-210305022)), a.a.a.b.a.h.eM);
        this.RO = bx(new a.a.a.b.a.b.b.h((String) GD((char) 759562243), (String) GD((char) (-1818427392))).ag(this::GC));
        this.RP = bx(new a.a.a.b.a.b.b.h((String) GD((char) 1009057796), (String) GD((char) 829095941)).ag(this::GC));
        this.lt = bB(new a.a.a.b.a.b.b.i((String) GD((char) 275382278), EnumC0164e.bp).ao(this::GC));
        this.lh = bz(new a.a.a.b.a.b.b.f((String) GD((char) 1224671239), 8.0d, 1.0d, 15.0d, 1.0d).Y(this::GC));
        this.RQ = bz(new a.a.a.b.a.b.b.f((String) GD((char) 82706440), 0.0d, -10.0d, 10.0d, 1.0d).Y(this::GC));
        this.RR = bz(new a.a.a.b.a.b.b.f((String) GD((char) 1061421065), 0.0d, -10.0d, 10.0d, 1.0d).Y(this::GC));
        this.aZ = bA(new a.a.a.b.a.b.b.d((String) GD((char) (-612237302)), true));
        aU((String) GD((char) (-1401552885)));
        RN = this;
    }

    static {
        ___.___(392, L.class);
        ____.___392_40(L.class);
    }

    private static native Object GD(char c);
}
