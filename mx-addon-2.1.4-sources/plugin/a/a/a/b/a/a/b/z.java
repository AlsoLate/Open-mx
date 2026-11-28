package a.a.a.b.a.a.b;

import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_3616;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/z.class */
public class z extends a.a.a.b.a.b {
    private final C0031b O;
    int cg;
    private final a.a.a.b.a.b.b.d fo;
    public final a.a.a.b.a.b.b.f ed;
    private final a.a.a.b.a.b.b.d af;
    private final a.a.a.b.a.b.b.d bK;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.f cf;
    private final a.a.a.b.a.b.b.d bG;
    private final a.a.a.b.a.b.b.d ej;
    public static boolean $skidonion$510360178;

    static {
        ___.___(323, z.class);
        ____.___323_00(z.class);
    }

    private native void gN(class_2338 pos);

    private native void ci(int slot);

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.O.h((long) this.ed.O())) {
            if (!this.bK.u() || a.a.a.a.b.d.b.zk()) {
                this.cg = 0;
                if (cl() == -1) {
                    return;
                }
                if (this.bG.u() && a.a.a.a.b.d.b.bH()) {
                    return;
                }
                for (class_2338 class_2338Var : a.a.a.a.b.i.f.Jw(this.ew.P())) {
                    if (Bh.field_1687.method_8320(class_2338Var).method_26204() == class_2246.field_10164 && (Bh.field_1687.method_8320(class_2338Var).method_26227().method_15772() instanceof class_3616.class_3618)) {
                        gN(class_2338Var);
                    }
                }
            }
        }
    }

    private native int cl();

    public z() {
        super((String) a((char) (-734527488)), a.a.a.b.a.h.eG);
        this.ed = bz(new a.a.a.b.a.b.b.f((String) a((char) 403963905), 50, 0, 500).X((String) a((char) (-980615166))));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) a((char) (-116457469)), true));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) a((char) (-502857724)), 5.0d, 0.0d, 8.0d, 0.1d));
        this.cf = bz(new a.a.a.b.a.b.b.f((String) a((char) (-941948923)), 1, 1, 8));
        this.ej = bA(new a.a.a.b.a.b.b.d((String) a((char) (-469434362)), false));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) a((char) 1471217671), true));
        this.af = bA(new a.a.a.b.a.b.b.d((String) a((char) 1775697928), true));
        this.fo = bA(new a.a.a.b.a.b.b.d((String) a((char) (-459997175)), true));
        this.O = new C0031b();
        this.cg = 0;
        aU((String) a((char) 529072138));
    }

    private static native Object a(char c);
}
