package a.a.a.b.a.a.f;

import a.a.a.a.a.a.Z;
import java.awt.Color;
import java.util.Random;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/z.class */
public class z extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a lg;
    public final a.a.a.b.a.b.b.f Le;
    final Random lp;
    public final a.a.a.b.a.b.b.f Ld;
    private final a.a.a.b.a.b.b.a H;
    public static z Lc;
    public static boolean $skidonion$831549681;

    @a.a.a.a.a.b.b
    public void Bi(Z event) {
        event.p();
        event.al *= this.Ld.O() / 100.0d;
        event.aj *= this.Ld.O() / 100.0d;
        event.ak *= this.Le.O() / 100.0d;
        event.am = a.a.a.a.b.b.l.a(this.H.a(), this.lg.a(), this.lp.nextDouble());
    }

    static {
        ___.___(319, z.class);
        ____.___319_10(z.class);
    }

    public z() {
        super((String) Bj((char) 551682048), a.a.a.b.a.h.eH);
        this.Ld = bz(new a.a.a.b.a.b.b.f((String) Bj((char) 630325249), 100.0d, 0.0d, 500.0d, 1.0d).X((String) Bj((char) (-1474297854))));
        this.Le = bz(new a.a.a.b.a.b.b.f((String) Bj((char) 1555890179), 100.0d, 0.0d, 500.0d, 1.0d).X((String) Bj((char) 1566375938)));
        this.lp = new Random();
        this.H = by(new a.a.a.b.a.b.b.a((String) Bj((char) (-1123221500)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)));
        this.lg = by(new a.a.a.b.a.b.b.a((String) Bj((char) (-478871547)), new Color(0, 0, 0, avcodec.AV_CODEC_ID_SGA_VIDEO)));
        aU((String) Bj((char) (-109182970)));
        Lc = this;
    }

    private static native Object Bj(char c);
}
