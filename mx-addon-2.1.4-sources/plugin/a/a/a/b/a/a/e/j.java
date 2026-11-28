package a.a.a.b.a.a.e;

import a.a.a.b.a.a.i.C0173n;
import dev.mx.addon.Addon;
import java.awt.Color;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/j.class */
public class j extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a I;
    private final a.a.a.b.a.b.b.d tg;
    public static j tf;
    public static boolean $skidonion$904351064;

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (bG()) {
            return;
        }
        class_4587 class_4587VarMethod_51448 = drawContext.method_51448();
        class_4587VarMethod_51448.method_22903();
        float fH = Addon.A.OW.h();
        float fI = Addon.A.OW.i();
        a.a.a.a.b.b.c.eR(class_4587VarMethod_51448, fH, fI, 200.0f, 80.0f);
        a.a.a.a.b.b.c.eR(class_4587VarMethod_51448, fH, fI, 200.0f, a.a.a.a.b.c.e.g.l());
        a.a.a.a.b.c.e.g.c(class_4587VarMethod_51448, (String) a((char) (-942669824)), (float) (((double) fH) + C0173n.rD.rH.O() + 2.0d), (float) (((double) fI) + 2.0d), Color.WHITE.getRGB());
        drawContext.method_25293(Bh.field_1724.method_52814().comp_1626(), (int) (fH + 10.0f), (int) (fI + 25.0f), 40, 40, 8.0f, 8.0f, 8, 8, 64, 64);
        if (this.tg.u()) {
            a.a.a.a.b.c.e.b.o(class_4587VarMethod_51448, Bh.field_1724.method_5477().getString(), (float) (((double) fH) + (((double) (200.0f - a.a.a.a.b.c.e.b.k(Bh.field_1724.method_5477().getString()))) / 2.0d)), fI + 15.0f, this.I.a().getRGB(), false);
        } else {
            a.a.a.a.b.b.n.zL(drawContext, Bh.field_1724.method_5477().getString(), (float) (((double) fH) + (((double) (200.0f - a.a.a.a.b.c.e.b.k(Bh.field_1724.method_5477().getString()))) / 2.0d)), fI + 15.0f, this.I.a().getRGB(), false);
        }
        a.a.a.a.b.b.n.zL(drawContext, "Pos: " + Bh.field_1724.method_24515().method_10263() + " " + Bh.field_1724.method_24515().method_10264() + " " + Bh.field_1724.method_24515().method_10260(), fH + 65.0f, fI + 30.0f, this.I.a().getRGB(), this.tg.u());
        a.a.a.a.b.b.n.zL(drawContext, "NetherPos: " + (Bh.field_1724.method_24515().method_10263() / 8) + " " + (Bh.field_1724.method_24515().method_10264() / 8) + " " + (Bh.field_1724.method_24515().method_10260() / 8), fH + 65.0f, fI + 40.0f, this.I.a().getRGB(), this.tg.u());
        a.a.a.a.b.b.n.zL(drawContext, "Pop: " + Addon.o.pd(Bh.field_1724.method_5477().getString()), fH + 65.0f, fI + 50.0f, this.I.a().getRGB(), this.tg.u());
        class_4587VarMethod_51448.method_22909();
    }

    static {
        ___.___(159, j.class);
        ____.___159_10(j.class);
    }

    public j() {
        super((String) a((char) 550895617), a.a.a.b.a.h.eN);
        this.I = by(new a.a.a.b.a.b.b.a((String) a((char) 1411448834), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)));
        this.tg = bA(new a.a.a.b.a.b.b.d((String) a((char) (-497614845)), true));
        aU((String) a((char) (-2057371644)));
        tf = this;
    }

    private static native Object a(char c);
}
