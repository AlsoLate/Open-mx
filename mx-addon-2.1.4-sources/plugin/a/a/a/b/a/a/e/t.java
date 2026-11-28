package a.a.a.b.a.a.e;

import dev.mx.addon.Addon;
import net.minecraft.class_308;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_898;
import org.joml.Quaternionf;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/t.class */
public class t extends a.a.a.b.a.b {
    public static t UG;
    public static boolean $skidonion$904498875;

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (bG()) {
            return;
        }
        float fH = Addon.A.Pb.h();
        float fI = Addon.A.Pb.i();
        float fK = Addon.A.Pb.k();
        float fJ = Addon.A.Pb.j();
        float fMax = Math.max(fJ * 0.7f, 10.0f) / 1.8f;
        float f = fH + (fK / 2.0f);
        float f2 = fI + (fJ / 2.0f);
        class_4587 class_4587VarMethod_51448 = drawContext.method_51448();
        class_4587VarMethod_51448.method_22903();
        class_4587VarMethod_51448.method_22904(f, f2, 50.0d);
        class_4587VarMethod_51448.method_22905(fMax, fMax, -fMax);
        class_4587VarMethod_51448.method_46416(0.0f, 0.9f, 0.0f);
        class_4587VarMethod_51448.method_22907(new Quaternionf().rotateZ(3.1415927f));
        class_308.method_34742();
        class_898 class_898VarMethod_1561 = Bh.method_1561();
        class_898VarMethod_1561.method_24196(new Quaternionf().rotateZ(3.1415927f).rotateY(3.1415927f));
        class_898VarMethod_1561.method_3948(false);
        class_898VarMethod_1561.method_3954(Bh.field_1724, 0.0d, 0.0d, 0.0d, 0.0f, tickDelta, class_4587VarMethod_51448, drawContext.method_51450(), 15728880);
        drawContext.method_51452();
        class_898VarMethod_1561.method_3948(true);
        class_4587VarMethod_51448.method_22909();
        class_308.method_24211();
    }

    static {
        ___.___(433, t.class);
        ____.___433_10(t.class);
    }

    public t() {
        super((String) a((char) 1081999360), a.a.a.b.a.h.eN);
        aU((String) a((char) 2118320129));
        UG = this;
    }

    private static native Object a(char c);
}
