package a.a.a.b.a.a.b;

import net.minecraft.class_1268;
import net.minecraft.class_2824;
import net.minecraft.class_8836;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/v.class */
public class v extends a.a.a.b.a.b {
    private class_8836 Im;
    public static boolean $skidonion$1648657231;

    @Override // a.a.a.b.a.b
    public void v() {
        this.Im = null;
    }

    public v() {
        super((String) a((char) 994902016), a.a.a.b.a.h.eG);
        aU((String) a((char) 1764753409));
    }

    static {
        ___.___(284, v.class);
        ____.___284_20(v.class);
    }

    @Override // a.a.a.b.a.b
    public void am() {
        if (Bh.field_1690.field_1832.method_1434()) {
            this.Im = null;
            return;
        }
        if (Bh.field_1724.method_5765()) {
            class_8836 class_8836VarMethod_5854 = Bh.field_1724.method_5854();
            if (class_8836VarMethod_5854 instanceof class_8836) {
                this.Im = class_8836VarMethod_5854;
            }
        }
        if (Bh.field_1724.method_5765() || this.Im == null) {
            return;
        }
        Bh.method_1562().method_52787(class_2824.method_34207(this.Im, false, class_1268.field_5808));
    }

    private static native Object a(char c);
}
