package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0022s;
import net.minecraft.class_2708;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/aj.class */
public class aj extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.d yk;
    public final a.a.a.b.a.b.b.d Xg;
    public final a.a.a.b.a.b.b.d bG;
    public final a.a.a.b.a.b.b.d Xh;
    public final a.a.a.b.a.b.b.d ym;
    public final a.a.a.b.a.b.b.d Xi;
    boolean Xj;
    public final a.a.a.b.a.b.b.i j;
    public static aj Xf;
    public static boolean $skidonion$1469188999;

    @a.a.a.a.a.b.b
    public void Kw(a.a.a.a.a.a.B event) {
        if (a.a.a.a.b.h.f.mB() || Kv()) {
            return;
        }
        if (this.j.al() == EnumC0092g.ag) {
            Bh.field_1690.field_1867.method_23481(true);
        } else {
            Bh.field_1724.method_5728(Kz());
        }
    }

    static {
        ___.___(474, aj.class);
        ____.___474_10(aj.class);
    }

    private native boolean Kz();

    @a.a.a.a.a.b.b
    public native void Ky(a.a.a.a.a.a.F event);

    @a.a.a.a.a.b.b(c = -100)
    public native void KA(a.a.a.a.a.a.W event);

    @a.a.a.a.a.b.b
    public native void Kx(C0022s event);

    @a.a.a.a.a.b.b
    public void kV(C0006c event) {
        if (this.Xi.u() && (event.o() instanceof class_2708)) {
            this.Xj = true;
        }
    }

    public aj() {
        super((String) KB((char) 1584529408), (String) KB((char) (-1316814847)), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) KB((char) (-1335951358)), EnumC0092g.ah));
        this.Xg = bA(new a.a.a.b.a.b.b.d((String) KB((char) (-1250951165)), true));
        this.yk = bA(new a.a.a.b.a.b.b.d((String) KB((char) (-1992032252)), true));
        this.ym = bA(new a.a.a.b.a.b.b.d((String) KB((char) (-1561722875)), false));
        this.Xh = bA(new a.a.a.b.a.b.b.d((String) KB((char) (-913506298)), false));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) KB((char) 787546119), false));
        this.Xi = bA(new a.a.a.b.a.b.b.d((String) KB((char) (-13434872)), true));
        this.Xj = false;
        aU((String) KB((char) 1042808841));
        Xf = this;
    }

    public static native float Ku(float yaw);

    public native boolean Kv();

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((EnumC0092g) this.j.al()).name();
    }

    private static native Object KB(char c);
}
