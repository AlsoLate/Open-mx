package a.a.a.b.a.a.e;

import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.awt.Color;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;
import org.lwjgl.opengl.GL11;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/b.class */
public class b extends a.a.a.b.a.b {
    private final class_2960 K;
    private final class_2960 J;
    private int N;
    public final a.a.a.b.a.b.b.a H;
    private float S;
    public static b F;
    private float Q;
    private float V;
    private float R;
    private final class_2960 L;
    private final class_2960 M;
    private float U;
    private float T;
    private final C0031b O;
    private final a.a.a.b.a.b.b.i G;
    private final a.a.a.b.a.b.b.a I;
    private final float P = 2.0f;
    public static boolean $skidonion$1003884053;

    private float E(float start, float end, float progress) {
        return start + ((end - start) * progress);
    }

    private long F() {
        switch (this.N) {
            case 0:
                return 600L;
            case 1:
                return 800L;
            case 2:
                return 800L;
            case 3:
                return 600L;
            default:
                return 1000L;
        }
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        String str;
        int iH = Addon.A.Pa.h();
        int i = Addon.A.Pa.i();
        GL11.glTexParameteri(3553, 10240, 9729);
        if (this.G.al() == o.kC) {
            drawContext.method_25290(this.J, iH, i, 0.0f, 0.0f, 88, 24, 88, 24);
        }
        if (this.G.al() == o.kD) {
            drawContext.method_25290(this.K, iH, i, 0.0f, 0.0f, 190, 48, 190, 48);
        }
        if (this.G.al() == o.kB) {
            boolean z = false;
            if (this.Q >= this.S) {
                str = "FPS: " + Addon.v.b();
            } else {
                str = (String) G((char) 1969946624);
                z = true;
            }
            this.S = Math.max(a.a.a.a.b.c.e.b.k("FPS: " + Addon.v.b()), a.a.a.a.b.c.e.b.k((String) G((char) 1360986112)));
            this.T = a.a.a.a.b.c.e.b.l();
            if (this.O.e(F())) {
                this.N = (this.N + 1) % 4;
                this.O.a();
            }
            float fMin = Math.min(this.O.c() / F(), 1.0f);
            switch (this.N) {
                case 0:
                    this.R = E(this.T, 2.0f, fMin);
                    this.Q = 2.0f;
                    break;
                case 1:
                    this.Q = E(2.0f, this.S, fMin);
                    this.R = 2.0f;
                    break;
                case 2:
                    this.R = E(2.0f, this.T, fMin);
                    this.Q = this.S;
                    break;
                case 3:
                    this.Q = E(this.S, 2.0f, fMin);
                    this.R = this.T;
                    break;
            }
            a.a.a.a.b.b.c.eR(drawContext.method_51448(), iH, i, this.Q, this.R);
            if (!z || str.length() <= 0) {
                a.a.a.a.b.c.e.b.c(drawContext.method_51448(), str, (int) ((iH + (this.S / 2.0f)) - (a.a.a.a.b.c.e.b.k(str) / 2.0f)), i + 2, this.I.a().getRGB());
                return;
            }
            String strSubstring = str.substring(0, 1);
            String strSubstring2 = str.substring(1);
            float fK = a.a.a.a.b.c.e.b.k(strSubstring);
            a.a.a.a.b.c.e.b.c(drawContext.method_51448(), strSubstring, (int) ((iH + (this.S / 2.0f)) - (a.a.a.a.b.c.e.b.k(str) / 2.0f)), i + 2, this.H.a().getRGB());
            a.a.a.a.b.c.e.b.c(drawContext.method_51448(), strSubstring2, (int) (((iH + (this.S / 2.0f)) - (a.a.a.a.b.c.e.b.k(str) / 2.0f)) + fK), i + 2, this.I.a().getRGB());
        }
    }

    public b() {
        super((String) G((char) (-629276671)), a.a.a.b.a.h.eN);
        this.G = bB(new a.a.a.b.a.b.b.i((String) G((char) 2), o.kB));
        this.H = by(new a.a.a.b.a.b.b.a((String) G((char) 1538129923), new Color(-5013249, true)));
        this.I = by(new a.a.a.b.a.b.b.a((String) G((char) (-629932028)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)));
        this.J = class_2960.method_60654((String) G((char) 617807877));
        this.K = class_2960.method_60654((String) G((char) 99811334));
        this.L = class_2960.method_60654((String) G((char) 1594294279));
        this.M = class_2960.method_60654((String) G((char) 802160648));
        this.N = 0;
        this.O = new C0031b();
        this.P = 2.0f;
        aU((String) G((char) (-1493499895)));
        F = this;
    }

    static {
        ___.___(13, b.class);
        ____.___13_40(b.class);
    }

    private static native Object G(char c);
}
