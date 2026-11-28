package a.a.a.b.a.a.f;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_265;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/Q.class */
public class Q extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d tH;
    public static Q UT;
    private final a.a.a.b.a.b.b.a UU;
    private final a.a.a.b.a.b.b.a iq;
    public static boolean $skidonion$1599937988;

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        class_265 class_265VarMethod_26218;
        if (Bh.field_1765.method_17783() == class_239.class_240.field_1332) {
            class_3965 class_3965Var = Bh.field_1765;
            if (class_3965Var instanceof class_3965) {
                class_3965 class_3965Var2 = class_3965Var;
                if ((!this.iq.f && !this.UU.f) || (class_265VarMethod_26218 = Bh.field_1687.method_8320(class_3965Var2.method_17777()).method_26218(Bh.field_1687, class_3965Var2.method_17777())) == null || class_265VarMethod_26218.method_1110()) {
                    return;
                }
                class_238 class_238VarMethod_997 = class_265VarMethod_26218.method_1107().method_996(class_3965Var2.method_17777()).method_1014(0.001d).method_997(Bh.field_1773.method_19418().method_19326().method_22882());
                RenderSystem.enableBlend();
                if (this.tH.u()) {
                    RenderSystem.enableDepthTest();
                } else {
                    RenderSystem.disableDepthTest();
                }
                Matrix4f matrix4fMethod_23761 = matrixStack.method_23760().method_23761();
                if (this.iq.f) {
                    Color colorA = this.iq.a();
                    float alpha = colorA.getAlpha() / 255.0f;
                    float red = colorA.getRed() / 255.0f;
                    float green = colorA.getGreen() / 255.0f;
                    float blue = colorA.getBlue() / 255.0f;
                    RenderSystem.setShader(class_757::method_34540);
                    class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red, green, blue, alpha);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red, green, blue, alpha);
                    class_286.method_43433(class_287VarMethod_60827.method_60800());
                }
                if (this.tH.u()) {
                    RenderSystem.disableDepthTest();
                }
                if (this.UU.f) {
                    Color colorA2 = this.UU.a();
                    float alpha2 = colorA2.getAlpha() / 255.0f;
                    float red2 = colorA2.getRed() / 255.0f;
                    float green2 = colorA2.getGreen() / 255.0f;
                    float blue2 = colorA2.getBlue() / 255.0f;
                    RenderSystem.setShader(class_757::method_34540);
                    class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_29344, class_290.field_1576);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1322, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1320, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1324).method_22915(red2, green2, blue2, alpha2);
                    class_287VarMethod_60828.method_22918(matrix4fMethod_23761, (float) class_238VarMethod_997.field_1323, (float) class_238VarMethod_997.field_1325, (float) class_238VarMethod_997.field_1321).method_22915(red2, green2, blue2, alpha2);
                    class_286.method_43433(class_287VarMethod_60828.method_60800());
                }
                RenderSystem.enableDepthTest();
                RenderSystem.disableBlend();
            }
        }
    }

    static {
        ___.___(443, Q.class);
        ____.___443_10(Q.class);
    }

    public Q() {
        super((String) a((char) 2070020096), a.a.a.b.a.h.eH);
        this.tH = bA(new a.a.a.b.a.b.b.d((String) a((char) 1068236801), true));
        this.iq = by(new a.a.a.b.a.b.b.a((String) a((char) 560922626), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 50)).f(true));
        this.UU = by(new a.a.a.b.a.b.b.a((String) a((char) 467337219), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 100)).f(true));
        UT = this;
        aU((String) a((char) (-981729276)));
    }

    private static native Object a(char c);
}
