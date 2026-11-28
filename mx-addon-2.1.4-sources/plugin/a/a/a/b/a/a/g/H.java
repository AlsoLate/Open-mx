package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0025v;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/H.class */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f100a;
    final /* synthetic */ J b;

    @a.a.a.a.a.b.b
    public void a(C0025v event) {
        if (a.a.a.b.a.b.bG() || event.s()) {
            return;
        }
        if (!this.b.bK.u() || a.a.a.a.b.d.b.zk()) {
            if (a.a.a.a.b.a.Bh.field_1755 != null) {
                this.f100a = false;
                return;
            }
            if (!this.b.Dr.p()) {
                this.f100a = false;
                return;
            }
            if (!this.f100a && this.b.cJ.h(this.b.bA.Q()) && ((!a.a.a.a.b.d.b.bH() || !this.b.bG.u()) && this.b.xc())) {
                this.b.wo();
                this.b.cJ.a();
            }
            this.f100a = true;
        }
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_LSCR, H.class);
        ____.___240_10(H.class);
    }

    public H(final J this$0) {
        this.b = this$0;
    }
}
