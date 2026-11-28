package a.a.a.b.a.a.f;

import dev.mx.addon.Addon;
import java.awt.Color;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2595;
import net.minecraft.class_2611;
import net.minecraft.class_2627;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/D.class */
public class D extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a OO;
    private final a.a.a.b.a.b.b.a OL;
    private final a.a.a.b.a.b.b.a OM;
    private final a.a.a.b.a.b.b.a OK;
    private final a.a.a.b.a.b.b.a ON;
    private final a.a.a.b.a.b.b.a OJ;
    public static boolean $skidonion$2122732014;

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        Bh.field_1690.method_42448().method_41748(false);
        if (this.OJ.f || this.OK.f) {
            for (class_746 class_746Var : Addon.x.tl()) {
                if ((class_746Var instanceof class_1542) && this.OJ.f) {
                    Ex(class_746Var.method_19538(), this.OJ.a());
                } else if ((class_746Var instanceof class_1657) && this.OK.f && class_746Var != Bh.field_1724) {
                    Ex(class_746Var.method_19538(), this.OK.a());
                }
            }
        }
        for (class_2586 class_2586Var : a.a.a.a.b.i.f.Ju()) {
            if ((class_2586Var instanceof class_2595) && this.OM.f) {
                Ex(class_2586Var.method_11016().method_46558(), this.OM.a());
            } else if ((class_2586Var instanceof class_2611) && this.ON.f) {
                Ex(class_2586Var.method_11016().method_46558(), this.ON.a());
            } else if ((class_2586Var instanceof class_2627) && this.OO.f) {
                Ex(class_2586Var.method_11016().method_46558(), this.OO.a());
            }
        }
    }

    public D() {
        super((String) Ey((char) 1779564544), a.a.a.b.a.h.eH);
        this.OJ = by(new a.a.a.b.a.b.b.a((String) Ey((char) 483459073), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.OK = by(new a.a.a.b.a.b.b.a((String) Ey((char) (-337248254)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.OL = by(new a.a.a.b.a.b.b.a((String) Ey((char) (-1497300989)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 100)).f(true)).l((String) Ey((char) (-1497628668)));
        this.OM = by(new a.a.a.b.a.b.b.a((String) Ey((char) (-1434255355)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(false));
        this.ON = by(new a.a.a.b.a.b.b.a((String) Ey((char) 400556038), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 100, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(false));
        this.OO = by(new a.a.a.b.a.b.b.a((String) Ey((char) (-1893597177)), new Color(15, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(false));
        aU((String) Ey((char) (-499253240)));
    }

    static {
        ___.___(360, D.class);
        ____.___360_20(D.class);
    }

    private void Ex(class_243 pos, Color color) {
        a.a.a.a.b.b.o.Du(pos, Bh.field_1773.method_19418().method_19326().method_1019(class_243.method_1030(Bh.field_1724.method_5695(Bh.method_60646().method_60637(true)), Bh.field_1724.method_5705(Bh.method_60646().method_60637(true))).method_1021(0.2d)), color);
    }

    private static native Object Ey(char c);
}
