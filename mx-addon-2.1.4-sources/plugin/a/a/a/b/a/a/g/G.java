package a.a.a.b.a.a.g;

import net.minecraft.class_243;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/G.class */
public class G extends class_243 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f99a;

    public G(double xIn, double yIn, double zIn, long time) {
        super(xIn, yIn, zIn);
        this.f99a = time;
    }

    public G(class_243 vec3d) {
        this(vec3d.field_1352, vec3d.field_1351, vec3d.field_1350, System.currentTimeMillis());
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_MWSC, G.class);
        ____.___234_20(G.class);
    }

    public native long a();
}
