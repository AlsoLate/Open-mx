package a.a.a.b.a.a.f;

import net.minecraft.class_4587;
import net.minecraft.class_5498;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/J.class */
public class J extends a.a.a.b.a.b {
    boolean Ru;
    private final a.a.a.b.a.b.b.i wO;
    final a.a.a.a.b.a.I Rs;
    public static J Rq;
    public final a.a.a.b.a.b.b.f fB;
    public final a.a.a.b.a.b.b.f Rr;
    private final a.a.a.b.a.b.b.d Rt;
    public static boolean $skidonion$487731053;

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (Bh.field_1690.method_31044() == class_5498.field_26666 && this.Rt.u()) {
            Bh.field_1690.method_31043(class_5498.field_26664);
        }
        this.Rs.d(this.Rr.Q());
        if (Bh.field_1690.method_31044() == class_5498.field_26664) {
            if (this.Ru) {
                return;
            }
            this.Ru = true;
            this.Rs.a();
            return;
        }
        if (this.Ru) {
            this.Ru = false;
            this.Rs.a();
        }
    }

    public J() {
        super((String) FR((char) (-1662386176)), a.a.a.b.a.h.eH);
        this.fB = bz(new a.a.a.b.a.b.b.f((String) FR((char) 164560897), 4.0d, 1.0d, 20.0d));
        this.Rr = bz(new a.a.a.b.a.b.b.f((String) FR((char) (-854917118)), 200, 0, 1000));
        this.wO = bB(new a.a.a.b.a.b.b.i((String) FR((char) (-1430781949)), a.a.a.a.b.a.t.gR));
        this.Rs = new a.a.a.a.b.a.I(300L);
        this.Rt = bA(new a.a.a.b.a.b.b.d((String) FR((char) 2032074756), false));
        this.Ru = false;
        aU((String) FR((char) (-1727791099)));
        Rq = this;
    }

    static {
        ___.___(388, J.class);
        ____.___388_20(J.class);
    }

    public double FQ() {
        return ((this.fB.O() * (Bh.field_1690.method_31044() == class_5498.field_26664 ? 1.0d - this.Rs.g((a.a.a.a.b.a.t) this.wO.al()) : this.Rs.g((a.a.a.a.b.a.t) this.wO.al()))) - 1.0d) + 1.0d;
    }

    private static native Object FR(char c);
}
