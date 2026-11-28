package a.a.a.b.a.a.i;

import java.awt.Color;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/H.class */
public class H extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.f mo;
    public final a.a.a.b.a.b.b.f mp;
    public final a.a.a.b.a.b.b.i mn;
    public static H MH;
    public final a.a.a.b.a.b.b.f mq;
    public static boolean $skidonion$1933951295;

    static {
        ___.___(329, H.class);
        ____.___329_10(H.class);
    }

    public H() {
        super((String) a((char) 1773469696), a.a.a.b.a.h.eM);
        this.mn = bB(new a.a.a.b.a.b.b.i((String) a((char) 661127169), P.oh));
        this.mo = bz(new a.a.a.b.a.b.b.f((String) a((char) 2082209794), 4.0d, 1.0d, 10.0d, 0.1d, () -> {
            return this.mn.al() == P.oi;
        }));
        this.mp = bz(new a.a.a.b.a.b.b.f((String) a((char) 2081685507), 130.0d, 1.0d, 255.0d, () -> {
            return this.mn.al() == P.oi;
        }));
        this.mq = bz(new a.a.a.b.a.b.b.f((String) a((char) (-405733372)), 350, 0, 1000, () -> {
            return this.mn.al() == P.oi;
        }));
        aU((String) a((char) (-41025531)));
        MH = this;
    }

    @Override // a.a.a.b.a.b
    public void bk() {
        this.bu = true;
    }

    @Override // a.a.a.b.a.b
    public void bl() {
        this.bu = true;
    }

    @Override // a.a.a.b.a.b
    public boolean bb() {
        return true;
    }

    public Color lV(double delay) {
        return this.mn.al() == P.oi ? Color.getHSBColor((float) ((Math.ceil(((System.currentTimeMillis() * this.mo.O()) + (delay * this.mq.O())) / 20.0d) % 360.0d) / 360.0d), this.mp.P() / 255.0f, 1.0f) : new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0);
    }

    public Color lU() {
        return lV(0.0d);
    }

    private static native Object a(char c);
}
