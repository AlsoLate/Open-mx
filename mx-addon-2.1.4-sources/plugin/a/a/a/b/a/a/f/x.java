package a.a.a.b.a.a.f;

import net.minecraft.class_332;
import net.minecraft.class_4587;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/x.class */
public class x extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.f Ja;
    public final a.a.a.b.a.b.b.f sb;
    public final a.a.a.b.a.b.b.f lJ;
    public static x IZ;
    private final a.a.a.b.a.b.b.a H;
    public static boolean $skidonion$508788170;

    public void yX(class_332 context) {
        class_4587 class_4587VarMethod_51448 = context.method_51448();
        float fMethod_4486 = Bh.method_22683().method_4486() / 2.0f;
        float fMethod_4502 = Bh.method_22683().method_4502() / 2.0f;
        a.a.a.a.b.b.c.dI(class_4587VarMethod_51448, fMethod_4486 - (this.Ja.P() / 2.0f), (fMethod_4502 - this.lJ.P()) - this.sb.P(), this.Ja.P(), this.lJ.P(), this.H.a());
        a.a.a.a.b.b.c.dI(class_4587VarMethod_51448, fMethod_4486 - (this.Ja.P() / 2.0f), fMethod_4502 + this.sb.P(), this.Ja.P(), this.lJ.P(), this.H.a());
        a.a.a.a.b.b.c.dI(class_4587VarMethod_51448, fMethod_4486 + this.sb.P(), fMethod_4502 - (this.Ja.P() / 2.0f), this.lJ.P(), this.Ja.P(), this.H.a());
        a.a.a.a.b.b.c.dI(class_4587VarMethod_51448, (fMethod_4486 - this.sb.P()) - this.lJ.P(), fMethod_4502 - (this.Ja.P() / 2.0f), this.lJ.P(), this.Ja.P(), this.H.a());
    }

    static {
        ___.___(292, x.class);
        ____.___292_10(x.class);
    }

    public x() {
        super((String) yY((char) 1366753280), a.a.a.b.a.h.eH);
        this.lJ = bz(new a.a.a.b.a.b.b.f((String) yY((char) 1654063105), 1.4d, 0.0d, 20.0d, 0.1d));
        this.Ja = bz(new a.a.a.b.a.b.b.f((String) yY((char) 1506869250), 0.8d, 0.0d, 20.0d, 0.1d));
        this.sb = bz(new a.a.a.b.a.b.b.f((String) yY((char) 810483715), 1.0d, 0.0d, 20.0d, 0.1d));
        this.H = by(new a.a.a.b.a.b.b.a((String) yY((char) (-2044919804))));
        aU((String) yY((char) 653524997));
        IZ = this;
    }

    private static native Object yY(char c);
}
