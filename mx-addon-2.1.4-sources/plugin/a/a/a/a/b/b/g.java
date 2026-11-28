package a.a.a.a.b.b;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_1297;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/g.class */
public class g implements a.a.a.a.b.a {
    private static float qE;
    private static float qF;

    public static void oo() {
        qE = qF;
        qF += 0.15f;
    }

    private static double op(double input) {
        return Math.abs(1.0d + Math.sin(input)) / 2.0d;
    }

    public static void on(class_4587 matrix, class_1297 target, Color color) {
        double dMethod_60637 = qE + ((qF - qE) * Bh.method_60646().method_60637(true));
        double dOp = op(dMethod_60637 - 0.44999998807907104d);
        double dOp2 = op(dMethod_60637);
        double dMethod_23317 = (target.field_6014 + ((target.method_23317() - target.field_6014) * ((double) Bh.method_60646().method_60637(true)))) - Bh.method_1561().field_4686.method_19326().method_10216();
        double dMethod_23318 = ((target.field_6036 + ((target.method_23318() - target.field_6036) * ((double) Bh.method_60646().method_60637(true)))) - Bh.method_1561().field_4686.method_19326().method_10214()) + (dOp * ((double) target.method_17682()));
        double dMethod_23321 = (target.field_5969 + ((target.method_23321() - target.field_5969) * ((double) Bh.method_60646().method_60637(true)))) - Bh.method_1561().field_4686.method_19326().method_10215();
        double dMethod_23319 = ((target.field_6036 + ((target.method_23318() - target.field_6036) * ((double) Bh.method_60646().method_60637(true)))) - Bh.method_1561().field_4686.method_19326().method_10214()) + (dOp2 * ((double) target.method_17682()));
        matrix.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        RenderSystem.setShader(class_757::method_34540);
        for (int i = 0; i <= 30; i++) {
            float fCos = (float) (dMethod_23317 + (Math.cos((((double) i) * 6.28d) / 30.0d) * ((target.method_5829().field_1320 - target.method_5829().field_1323) + (target.method_5829().field_1324 - target.method_5829().field_1321)) * 0.5d));
            float fSin = (float) (dMethod_23321 + (Math.sin((((double) i) * 6.28d) / 30.0d) * ((target.method_5829().field_1320 - target.method_5829().field_1323) + (target.method_5829().field_1324 - target.method_5829().field_1321)) * 0.5d));
            class_287VarMethod_60827.method_22918(matrix.method_23760().method_23761(), fCos, (float) dMethod_23319, fSin).method_39415(color.getRGB());
            class_287VarMethod_60827.method_22918(matrix.method_23760().method_23761(), fCos, (float) dMethod_23318, fSin).method_39415(l.d(color, 0).getRGB());
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        matrix.method_22909();
    }

    static {
        ___.___(141, g.class);
        ____.___141_40(g.class);
    }
}
