package a.a.a.a.b.a;

import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/u.class */
final enum u extends t {
    @Override // a.a.a.a.b.a.t
    public double f(double progress) {
        return 1.0d + ((1.70158d + 1.0d) * Math.pow(progress - 1.0d, 3.0d)) + (1.70158d * Math.pow(progress - 1.0d, 2.0d));
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_SVG, u.class);
        ____.___229_10(u.class);
    }

    private u(String str, int i) {
        super(str, i);
    }
}
