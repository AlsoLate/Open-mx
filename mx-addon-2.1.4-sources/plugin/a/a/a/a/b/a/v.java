package a.a.a.a.b.a;

import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/v.class */
final enum v extends t {
    @Override // a.a.a.a.b.a.t
    public double f(double progress) {
        return progress < 0.5d ? (Math.pow(2.0d * progress, 2.0d) * ((7.189819d * progress) - 2.5949095d)) / 2.0d : ((Math.pow((2.0d * progress) - 2.0d, 2.0d) * ((3.5949095d * ((progress * 2.0d) - 2.0d)) + 2.5949095d)) + 2.0d) / 2.0d;
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_PROSUMER, v.class);
        ____.___233_10(v.class);
    }

    private v(String str, int i) {
        super(str, i);
    }
}
