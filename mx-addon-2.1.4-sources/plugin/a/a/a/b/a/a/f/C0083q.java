package a.a.a.b.a.a.f;

import a.a.a.a.a.a.C0023t;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/q.class */
public class C0083q extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f sa;
    private final a.a.a.b.a.b.b.d yD;
    private final a.a.a.b.a.b.b.f yG;
    final CopyOnWriteArrayList yB;
    private final a.a.a.b.a.b.b.f pb;
    public static C0083q yA;
    private final a.a.a.b.a.b.b.f aY;
    private final a.a.a.b.a.b.b.a tJ;
    public final a.a.a.b.a.b.b.i wO;
    private final a.a.a.b.a.b.b.d yC;
    private final a.a.a.b.a.b.b.d yF;
    private final a.a.a.b.a.b.b.a iq;
    private final a.a.a.b.a.b.b.d yE;
    public static boolean $skidonion$736322761;

    @a.a.a.a.a.b.b
    private void iw(C0023t event) {
        if (this.yE.u() && event.b().equals(Bh.field_1724)) {
            return;
        }
        this.yB.add(new H(this, new a.a.a.a.b.j.a(event.b())));
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        RenderSystem.depthMask(false);
        this.yB.removeIf(person -> {
            return person.a(matrixStack);
        });
        RenderSystem.depthMask(true);
    }

    public C0083q() {
        super((String) sn((char) (-2046885888)), a.a.a.b.a.h.eH);
        this.wO = bB(new a.a.a.b.a.b.b.i((String) sn((char) (-1758461951)), a.a.a.a.b.a.t.gR));
        this.iq = by(new a.a.a.b.a.b.b.a((String) sn((char) (-1992425470)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.tJ = by(new a.a.a.b.a.b.b.a((String) sn((char) 1278017539), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.yB = new CopyOnWriteArrayList();
        this.yC = bA(new a.a.a.b.a.b.b.d((String) sn((char) 854786052), true));
        this.yD = bA(new a.a.a.b.a.b.b.d((String) sn((char) (-647495675)), false));
        this.yE = bA(new a.a.a.b.a.b.b.d((String) sn((char) (-1100873722)), true));
        this.yF = bA(new a.a.a.b.a.b.b.d((String) sn((char) 951123975), true));
        this.yG = bz(new a.a.a.b.a.b.b.f((String) sn((char) (-565379064)), 300, 0, 1000));
        this.sa = bz(new a.a.a.b.a.b.b.f((String) sn((char) 1077280777), 0.0d, -10.0d, 10.0d, 0.01d));
        this.aY = bz(new a.a.a.b.a.b.b.f((String) sn((char) 1368457226), 1.0d, 0.0d, 2.0d, 0.01d));
        this.pb = bz(new a.a.a.b.a.b.b.f((String) sn((char) 88145931), 0.0d, 0.0d, 720.0d, 0.01d));
        aU((String) sn((char) 1243152396));
        yA = this;
    }

    static {
        ___.___(188, C0083q.class);
        ____.___188_40(C0083q.class);
    }

    private static native Object sn(char c);
}
