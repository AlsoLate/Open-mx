package a.a.a.b.a.a.f;

import net.minecraft.class_1657;
import net.minecraft.class_4587;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/H.class */
class H {
    final a.a.a.a.b.a.o b = new a.a.a.a.b.a.o();
    final /* synthetic */ C0083q c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.a.a.a.b.b.m f89a;

    public boolean a(class_4587 matrixStack) {
        double dA = this.b.a(1.0d, this.c.yG.Q(), (a.a.a.a.b.a.t) this.c.wO.al());
        if (dA >= 1.0d) {
            return true;
        }
        this.f89a.c(matrixStack, this.c.iq, this.c.tJ, this.c.yC.u() ? 1.0d - dA : 1.0d, this.c.sa.O() * dA, 1.0d + ((this.c.aY.O() - 1.0d) * dA), this.c.pb.O() * dA, this.c.yF.u(), this.c.yD.u());
        return false;
    }

    static {
        ___.___(376, H.class);
        ____.___376_10(H.class);
    }

    public H(C0083q c0083q, class_1657 player) {
        this.c = c0083q;
        this.f89a = new a.a.a.a.b.b.m(player);
    }
}
