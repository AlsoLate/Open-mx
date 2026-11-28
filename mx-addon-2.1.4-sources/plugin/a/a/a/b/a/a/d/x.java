package a.a.a.b.a.a.d;

import dev.mx.addon.Addon;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2886;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/x.class */
public class x extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f bA;
    public static boolean $skidonion$1476097176;

    @Override // a.a.a.b.a.b
    public void am() {
        if (Bh.field_1724.method_6115() && Bh.field_1724.method_6058() == class_1268.field_5808 && Bh.field_1724.method_6047().method_7909() == class_1802.field_8399 && Bh.field_1724.method_6048() >= this.bA.O()) {
            Bh.field_1724.method_6075();
            bI(id -> {
                return new class_2886(class_1268.field_5808, id, Addon.m.MV, Addon.m.MW);
            });
        }
    }

    public x() {
        super((String) a((char) 227672064), a.a.a.b.a.h.eK);
        this.bA = bz(new a.a.a.b.a.b.b.f((String) a((char) (-482148351)), 1, 0, 40)).l((String) a((char) (-936771582)));
        aU((String) a((char) (-169541629)));
    }

    static {
        ___.___(394, x.class);
        ____.___394_20(x.class);
    }

    private static native Object a(char c);
}
