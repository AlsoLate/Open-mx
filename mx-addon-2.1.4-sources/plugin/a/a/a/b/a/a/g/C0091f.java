package a.a.a.b.a.a.g;

import a.a.a.a.b.a.C0031b;
import net.minecraft.class_2338;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/f.class */
public class C0091f extends a.a.a.b.a.b {
    private final C0031b O;
    int cg;
    private final a.a.a.b.a.b.b.f bA;
    public static C0091f cc;
    private final a.a.a.b.a.b.b.f cf;
    private final a.a.a.b.a.b.b.d af;
    private final a.a.a.b.a.b.b.d cd;
    private final a.a.a.b.a.b.b.d bK;
    private final a.a.a.b.a.b.b.d ce;
    private final a.a.a.b.a.b.b.d bG;
    public static boolean $skidonion$1377715323;

    static {
        ___.___(41, C0091f.class);
        ____.___41_00(C0091f.class);
    }

    private native void ci(int slot);

    private native boolean cj(class_2338 pos);

    private native int cl();

    public C0091f() {
        super((String) cm((char) 834469888), a.a.a.b.a.h.eI);
        this.af = bA(new a.a.a.b.a.b.b.d((String) cm((char) 133300225), true));
        this.cd = bA(new a.a.a.b.a.b.b.d((String) cm((char) 1338703874), true));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) cm((char) 1429667843), true));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) cm((char) (-441843708)), true));
        this.ce = bA(new a.a.a.b.a.b.b.d((String) cm((char) (-1700659195)), false));
        this.cf = bz(new a.a.a.b.a.b.b.f((String) cm((char) (-1374683130)), 2, 1, 8));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) cm((char) 1577058311), 100, 0, 1000));
        this.O = new C0031b();
        this.cg = 0;
        aU((String) cm((char) 18350088));
        cc = this;
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        this.cg = 0;
        if (!this.bK.u() || a.a.a.a.b.d.b.zk()) {
            if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
                return;
            }
            if (!(this.bG.u() && a.a.a.a.b.d.b.bH()) && Bh.field_1724.method_24828() && this.O.h(this.bA.Q())) {
                int i = Bh.field_1724.method_31548().field_7545;
                int iCl = cl();
                if (iCl != -1 && a.a.a.a.b.d.b.zn()) {
                    class_2338 class_2338VarMethod_10074 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + 0.5d, Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321() + 0.5d).method_10074();
                    class_2338 class_2338VarMethod_10075 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() - 0.5d, Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321() + 0.5d).method_10074();
                    class_2338 class_2338VarMethod_10076 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() + 0.5d, Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321() - 0.5d).method_10074();
                    class_2338 class_2338VarMethod_10077 = new a.a.a.a.b.i.b(Bh.field_1724.method_23317() - 0.5d, Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321() - 0.5d).method_10074();
                    if (cj(class_2338VarMethod_10074) || cj(class_2338VarMethod_10075) || cj(class_2338VarMethod_10076) || cj(class_2338VarMethod_10077)) {
                        a.a.a.a.b.l.b.DV(class_2338VarMethod_10074, this.af.u(), this.bG.u());
                        a.a.a.a.b.l.b.DV(class_2338VarMethod_10075, this.af.u(), this.bG.u());
                        a.a.a.a.b.l.b.DV(class_2338VarMethod_10076, this.af.u(), this.bG.u());
                        a.a.a.a.b.l.b.DV(class_2338VarMethod_10077, this.af.u(), this.bG.u());
                        ci(iCl);
                        ch(class_2338VarMethod_10074, this.af.u());
                        ch(class_2338VarMethod_10075, this.af.u());
                        ch(class_2338VarMethod_10076, this.af.u());
                        ch(class_2338VarMethod_10077, this.af.u());
                        if (!this.bK.u()) {
                            ci(i);
                        } else {
                            ci(iCl);
                            a.a.a.a.b.d.b.zw();
                        }
                    }
                }
            }
        }
    }

    private native void ch(class_2338 pos, boolean rotate);

    private native boolean ck(class_2338 pos);

    private static native Object cm(char c);
}
