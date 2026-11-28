package a.a.a.b.a.a.c;

import a.a.a.a.a.a.C0005b;
import a.a.a.a.a.a.C0006c;
import a.a.a.b.a.a.g.C0086a;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2743;
import net.minecraft.class_2846;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_630;
import org.joml.Quaternionf;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/k.class */
public class k extends a.a.a.b.a.b {
    public static class_2846 Ab;
    private final a.a.a.b.a.b.b.d Ac;
    public static k Aa;
    public static boolean $skidonion$639116214;

    public static native void tz(float elapsed, int dir, class_4587 matrices);

    public static native void ty(float swingProgress, class_4587 matrices, int sign);

    private static native class_1306 tC(class_1309 entity);

    public static native void tx();

    public static native float tH(float f);

    public k() {
        super((String) tK((char) (-309919743)), a.a.a.b.a.h.eJ);
        this.Ac = bA(new a.a.a.b.a.b.b.d((String) tK((char) 484966402), false)).l((String) tK((char) 758317059));
        aU((String) tK((char) 1470758916));
        Aa = this;
    }

    public static native float tF(float val, float start, float end);

    static {
        ___.___(200, k.class);
        ____.___200_70(k.class);
    }

    public static native float tG(float f);

    public static native void tA(class_630 arm, class_630 head, boolean right, class_1799 stack, class_1309 entity);

    public static native void tB(class_630 rightArm, class_630 leftArm, class_630 body, class_1309 entity);

    public static native void tJ(class_4587 ms, Quaternionf q, float x, float y, float z);

    public static native float tI(float f);

    private static native String tD();

    @a.a.a.a.a.b.b(c = -200)
    private void kE(C0006c event) {
        if (!this.Ac.u() || Bh.field_1724 == null) {
            return;
        }
        class_2743 class_2743VarO = event.o();
        if (class_2743VarO instanceof class_2743) {
            class_2743 class_2743Var = class_2743VarO;
            if (class_2743Var.method_11818() == Bh.field_1724.method_5628()) {
                C0086a.ab = new class_243(class_2743Var.method_11815(), 0.0d, class_2743Var.method_11819());
            }
        }
    }

    @a.a.a.a.a.b.b(c = 200)
    private void pz(C0005b event) {
        if (!a.a.a.a.b.i.d.a(event.c()) || Bh.field_1724 == null) {
            return;
        }
        float f = Bh.field_1724.field_6229;
        float f2 = Bh.field_1724.field_6251;
        float fMethod_16439 = f2 >= f ? class_3532.method_16439(event.e(), f, f2) : f2;
        if (fMethod_16439 > 0.0f) {
            ty(fMethod_16439, event.f(), event.b() == class_1268.field_5808 ? 1 : -1);
        }
        if (Bh.field_1724.method_6115() && Bh.field_1724.method_6058() == event.b()) {
            tz(event.c().method_7935(Bh.field_1724) - ((Bh.field_1724.method_6014() - event.e()) + 1.0f), (event.b() == class_1268.field_5808 ? Bh.field_1724.method_6068() : Bh.field_1724.method_6068().method_5928()) == class_1306.field_6183 ? 1 : -1, event.f());
        }
    }

    public static native int[] tE(String material);

    private static native Object tK(char c);
}
