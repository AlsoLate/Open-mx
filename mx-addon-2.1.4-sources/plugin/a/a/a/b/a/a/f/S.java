package a.a.a.b.a.a.f;

import java.awt.Color;
import java.util.HashMap;
import net.minecraft.class_2338;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/S.class */
public class S extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a iq;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.d Xd;
    private final a.a.a.b.a.b.b.a Xc;
    private final a.a.a.b.a.b.b.i wO;
    private final a.a.a.b.a.b.b.a Xb;
    public final a.a.a.b.a.b.b.f zn;
    public static final HashMap WZ = null;
    public static S Xa;
    private final a.a.a.b.a.b.b.a wJ;
    public final a.a.a.b.a.b.b.f yG;
    public static boolean $skidonion$160915749;

    static {
        ___.___(470, S.class);
        ____.___470_00(S.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        WZ.values().removeIf(v -> {
            return v.a(matrixStack);
        });
    }

    public void Ks(class_2338 pos) {
        WZ.put(pos, new C0070d(this, pos));
    }

    @Override // a.a.a.b.a.b
    public void z() {
        WZ.clear();
    }

    public S() {
        super((String) Ku((char) 1927479296), a.a.a.b.a.h.eH);
        this.yG = bz(new a.a.a.b.a.b.b.f((String) Ku((char) (-93126655)), 500, 0, 3000));
        this.zn = bz(new a.a.a.b.a.b.b.f((String) Ku((char) (-1719599102)), 500, 0, 3000));
        this.wJ = by(new a.a.a.b.a.b.b.a((String) Ku((char) 28901379), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.iq = by(new a.a.a.b.a.b.b.a((String) Ku((char) 1786707972), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.Xb = by(new a.a.a.b.a.b.b.a((String) Ku((char) 1381695493), new Color(178, 178, 178, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.Xc = by(new a.a.a.b.a.b.b.a((String) Ku((char) (-1053360122)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 119, 119, 157)).f(true));
        this.Xd = bA(new a.a.a.b.a.b.b.d((String) Ku((char) 49938439), false));
        this.wO = bB(new a.a.a.b.a.b.b.i((String) Ku((char) (-1476984824)), a.a.a.a.b.a.t.gR));
        this.j = bB(new a.a.a.b.a.b.b.i((String) Ku((char) 1937178633), G.ll));
        aU((String) Ku((char) (-2048262134)));
        bk();
        Xa = this;
    }

    private static native Object Ku(char c);
}
