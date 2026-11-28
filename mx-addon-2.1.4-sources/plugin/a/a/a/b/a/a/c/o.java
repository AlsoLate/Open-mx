package a.a.a.b.a.a.c;

import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2886;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/o.class */
public class o extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f bA;
    public static o Gk;
    private final C0031b O;
    private final a.a.a.b.a.b.b.d cH;
    public static boolean $skidonion$243951371;

    static {
        ___.___(avcodec.AV_CODEC_ID_CRI, o.class);
        ____.___253_00(o.class);
    }

    private native int pv(class_1792 item);

    public native boolean xV();

    public o() {
        super((String) xX((char) 108068864), a.a.a.b.a.h.eJ);
        this.bA = bz(new a.a.a.b.a.b.b.f((String) xX((char) (-1276903423)), 1.5d, 0.0d, 10.0d, 0.01d)).X((String) xX((char) 878706690)).l((String) xX((char) (-1052377085)));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) xX((char) 451084292), true)).l((String) xX((char) (-1341521915)));
        this.O = new C0031b();
        aU((String) xX((char) (-1981480954)));
        Gk = this;
    }

    @Override // a.a.a.b.a.b
    public void am() {
        if (xV()) {
            this.O.a();
            Addon.g.hy = false;
            int iPv = pv(class_1802.field_49098);
            if (iPv == -1) {
                return;
            }
            class_243 class_243VarR = null;
            for (class_2350 class_2350Var : class_2350.values()) {
                class_2338 class_2338VarMethod_10093 = Bh.field_1724.method_24515().method_10093(class_2350Var);
                if (!Bh.field_1687.method_22347(class_2338VarMethod_10093) && Bh.field_1687.method_8320(class_2338VarMethod_10093).method_26234(Bh.field_1687, class_2338VarMethod_10093)) {
                    class_243VarR = C0030a.r(Bh.field_1724.method_33571(), class_2338VarMethod_10093, class_2350Var);
                }
            }
            if (class_243VarR == null) {
                for (class_2350 class_2350Var2 : class_2350.values()) {
                    for (class_2350 class_2350Var3 : class_2350.values()) {
                        class_2338 class_2338VarMethod_10094 = Bh.field_1724.method_24515().method_10093(class_2350Var2).method_10093(class_2350Var3);
                        if (!Bh.field_1687.method_22347(class_2338VarMethod_10094) && Bh.field_1687.method_8320(class_2338VarMethod_10094).method_26234(Bh.field_1687, class_2338VarMethod_10094)) {
                            class_243VarR = C0030a.r(Bh.field_1724.method_33571(), class_2338VarMethod_10094, class_2350Var3);
                        }
                    }
                }
            }
            if (class_243VarR == null) {
                return;
            }
            int iAf = a.a.a.a.b.d.c.Af();
            Addon.m.Co(class_243VarR);
            ig(iPv, iAf);
            bI(id -> {
                return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
            });
            ig(iPv, iAf);
            Addon.g.hy = true;
        }
    }

    private native void ig(int slot, int select);

    private static native Object xX(char c);
}
