package a.a.a.b.a.a.c;

import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.U;
import dev.mx.addon.Addon;
import net.minecraft.class_2846;
import net.minecraft.class_2886;
import net.minecraft.class_9334;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/z.class */
public class z extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d Wh;
    private final a.a.a.b.a.b.b.d Wi;
    public static z Wg;
    public static boolean $skidonion$16765667;

    @a.a.a.a.a.b.b
    public void la(Q event) {
        if (this.Wi.u()) {
            class_2846 class_2846VarO = event.o();
            if ((class_2846VarO instanceof class_2846) && class_2846VarO.method_12363() == class_2846.class_2847.field_12974 && Bh.field_1724.method_6030().method_7909().method_57347().method_57832(class_9334.field_50075)) {
                event.p();
            }
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.Wh.u() && a.a.a.a.b.d.b.bH() && Bh.field_1724.method_6030().method_7909().method_57347().method_57832(class_9334.field_50075)) {
            a.a.a.b.a.b.bI(id -> {
                return new class_2886(Bh.field_1724.method_6058(), id, Addon.m.CM(), Addon.m.CO());
            });
        }
    }

    public z() {
        super((String) a((char) (-1740570624)), a.a.a.b.a.h.eJ);
        this.Wh = bA(new a.a.a.b.a.b.b.d((String) a((char) (-730267647)), false));
        this.Wi = bA(new a.a.a.b.a.b.b.d((String) a((char) (-474021886)), true));
        aU((String) a((char) (-580780029)));
        Wg = this;
    }

    static {
        ___.___(458, z.class);
        ____.___458_40(z.class);
    }

    private static native Object a(char c);
}
