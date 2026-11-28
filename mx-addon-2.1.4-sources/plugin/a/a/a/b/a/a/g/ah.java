package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0025v;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/ah.class */
public class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f101a;
    final /* synthetic */ P b;

    @a.a.a.a.a.b.b
    public void a(C0025v event) {
        if (a.a.a.b.a.b.bG() || event.s()) {
            return;
        }
        if (!this.b.bK.u() || a.a.a.a.b.d.b.zk()) {
            if (a.a.a.a.b.a.Bh.field_1755 != null) {
                this.f101a = false;
                return;
            }
            if (!this.b.Dr.p()) {
                this.f101a = false;
                return;
            }
            if (!this.f101a && this.b.cJ.h(this.b.bA.Q()) && ((!a.a.a.a.b.d.b.bH() || !this.b.bG.u()) && this.b.xc())) {
                this.b.wo();
                this.b.cJ.a();
            }
            this.f101a = true;
        }
    }

    static {
        ___.___(464, ah.class);
        ____.___464_10(ah.class);
    }

    public ah(final P this$0) {
        this.b = this$0;
    }
}
