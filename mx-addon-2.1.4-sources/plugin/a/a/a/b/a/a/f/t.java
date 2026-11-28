package a.a.a.b.a.a.f;

import dev.mx.addon.Addon;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/t.class */
public class t extends a.a.a.b.a.b {
    public double Cy;
    final a.a.a.b.a.b.b.f dA;
    final a.a.a.a.b.a.o mG;
    public static t Cv;
    public static boolean Cw;
    public final a.a.a.b.a.b.b.i wO;
    private final a.a.a.b.a.b.b.f Cx;
    public static boolean $skidonion$1656616235;

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            bl();
        }
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_FITS, t.class);
        ____.___231_10(t.class);
    }

    public t() {
        super((String) a((char) 1782120448), a.a.a.b.a.h.eH);
        this.wO = bB(new a.a.a.b.a.b.b.i((String) a((char) (-1262288895)), a.a.a.a.b.a.t.gR));
        this.dA = bz(new a.a.a.b.a.b.b.f((String) a((char) 853737474), 60.0d, 0.0d, 130.0d, 1.0d));
        this.mG = new a.a.a.a.b.a.o();
        this.Cx = bz(new a.a.a.b.a.b.b.f((String) a((char) 642187267), 300, 0, 1000));
        aU((String) a((char) 1663107076));
        Cv = this;
        Addon.e.d(new E(this));
    }

    private static native Object a(char c);
}
