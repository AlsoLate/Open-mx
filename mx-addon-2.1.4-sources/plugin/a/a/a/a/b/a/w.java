package a.a.a.a.b.a;

import dev.mx.addon.Addon;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/a/w.class */
public class w implements a.a.a.a.b.a {
    public static float uV(float end, float start, float multiple) {
        float fA = C0030a.a(uU() * multiple, 0.0f, 1.0f);
        return ((1.0f - fA) * end) + (fA * start);
    }

    public static double uW(double current, double endPoint, double speed) {
        if (speed >= 1.0d) {
            return endPoint;
        }
        if (speed == 0.0d) {
            return current;
        }
        boolean z = endPoint > current;
        double dMax = Math.max(endPoint, current) - Math.min(endPoint, current);
        if (Math.abs(dMax) <= 0.001d) {
            return endPoint;
        }
        double d = dMax * speed;
        return current + (z ? d : -d);
    }

    public static float uU() {
        if (Addon.v.b() > 5) {
            return 1.0f / Addon.v.b();
        }
        return 0.016f;
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_WCMV, w.class);
        ____.___235_40(w.class);
    }
}
