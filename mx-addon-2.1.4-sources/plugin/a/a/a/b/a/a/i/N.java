package a.a.a.b.a.a.i;

import a.a.a.a.a.a.ac;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/N.class */
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0170k f122a;

    @a.a.a.a.a.b.b(c = -99999)
    public void a(ac event) {
        boolean z = this.f122a.bb() || (this.f122a.mc() && C0173n.rD != null && C0173n.rD.bb() && (a.a.a.a.b.a.Bh.field_1755 instanceof a.a.a.b.c.i));
        boolean z2 = this.f122a.bb() && this.f122a.lt.al() == E.jC;
        if (this.f122a.mE > 0.0d || z2) {
            this.f122a.mE = this.f122a.mF.a(z2 ? 1.0d : 0.0d, Math.max(220, this.f122a.lJ.Q()), a.a.a.a.b.a.t.gO);
        }
        if (!this.f122a.iu.u()) {
            this.f122a.mD = 1.0d;
            return;
        }
        if (this.f122a.mD > 0.0d || z) {
            this.f122a.mD = this.f122a.mG.a(z ? 1.0d : 0.0d, this.f122a.mc() ? 400L : this.f122a.lJ.Q(), this.f122a.mc() ? a.a.a.a.b.a.t.gR : (a.a.a.a.b.a.t) this.f122a.lK.al());
        }
        if (this.f122a.mD <= 0.0d || (a.a.a.a.b.a.Bh.field_1755 instanceof a.a.a.b.c.i)) {
            return;
        }
        event.b.method_51448().method_22903();
        event.b.method_51448().method_46416(0.0f, 0.0f, 5000.0f);
        a.a.a.b.c.i.o().method_25394(event.b, 0, 0, event.c);
        event.b.method_51448().method_22909();
    }

    static {
        ___.___(417, N.class);
        ____.___417_10(N.class);
    }

    public N(final C0170k this$0) {
        this.f122a = this$0;
    }
}
