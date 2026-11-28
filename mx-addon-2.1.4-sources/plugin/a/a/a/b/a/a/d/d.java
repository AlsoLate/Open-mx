package a.a.a.b.a.a.d;

import a.a.a.a.a.a.Q;
import net.minecraft.class_2828;
import net.minecraft.class_2848;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/d.class */
public class d extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d bx;
    private final a.a.a.b.a.b.b.d by;
    public static d bw;
    public static boolean $skidonion$381694618;

    @a.a.a.a.a.b.b(c = -100)
    public void C(Q event) {
        if (s.HJ || a.a.a.b.a.a.c.u.bP || z.Sc.bb()) {
            return;
        }
        class_2848 class_2848VarO = event.o();
        if (class_2848VarO instanceof class_2848) {
            class_2848 class_2848Var = class_2848VarO;
            if (this.bx.u() && class_2848Var.method_12365() == class_2848.class_2849.field_12981) {
                event.p();
            }
        }
        if (!(event.o() instanceof class_2828) || !this.by.u() || Bh.field_1724.field_6017 > 0.0f || Bh.field_1761.method_2923()) {
            return;
        }
        event.o().setOnGround(false);
    }

    static {
        ___.___(35, d.class);
        ____.___35_10(d.class);
    }

    public d() {
        super((String) a((char) (-573767680)), a.a.a.b.a.h.eK);
        this.bx = bA(new a.a.a.b.a.b.b.d((String) a((char) 1051328513), false));
        this.by = bA(new a.a.a.b.a.b.b.d((String) a((char) (-2013069310)), true));
        aU((String) a((char) (-520880125)));
        bw = this;
    }

    private static native Object a(char c);
}
