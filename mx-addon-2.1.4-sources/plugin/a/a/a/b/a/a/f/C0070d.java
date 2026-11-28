package a.a.a.b.a.a.f;

import a.a.a.a.b.a.C0031b;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_4587;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/d.class */
public class C0070d {
    public final C0031b c = new C0031b();
    public boolean d = true;
    public final class_2338 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.a.a.a.b.a.I f96a;
    final /* synthetic */ S e;

    public boolean a(class_4587 matrixStack) {
        if (this.d) {
            if (!this.e.Xd.u() && a.a.a.a.b.a.Bh.field_1687.method_22347(this.b)) {
                if (this.c.e(this.e.zn.O())) {
                    return false;
                }
                this.f96a.a();
                class_238 class_238Var = new class_238(this.b);
                if (this.e.Xc.f) {
                    a.a.a.a.b.b.o.Dn(matrixStack, class_238Var, this.e.Xc.a());
                }
                if (!this.e.Xb.f) {
                    return false;
                }
                a.a.a.a.b.b.o.Do(matrixStack, class_238Var, this.e.Xb.a());
                return false;
            }
            this.d = false;
        }
        double dG = this.f96a.g((a.a.a.a.b.a.t) this.e.wO.al());
        if (dG == 1.0d) {
            return true;
        }
        double d = (this.e.j.al() == G.lj || this.e.j.al() == G.ll) ? 1.0d - dG : 1.0d;
        double d2 = (this.e.j.al() == G.lk || this.e.j.al() == G.ll) ? dG : 0.0d;
        class_238 class_238VarMethod_1009 = new class_238(this.b).method_1009((-d2) * 0.5d, (-d2) * 0.5d, (-d2) * 0.5d);
        if (this.e.iq.f) {
            a.a.a.a.b.b.o.Dn(matrixStack, class_238VarMethod_1009, a.a.a.a.b.b.l.d(this.e.iq.a(), (int) (((double) this.e.iq.a().getAlpha()) * d)));
        }
        if (!this.e.wJ.f) {
            return false;
        }
        a.a.a.a.b.b.o.Do(matrixStack, class_238VarMethod_1009, a.a.a.a.b.b.l.d(this.e.wJ.a(), (int) (((double) this.e.wJ.a().getAlpha()) * d)));
        return false;
    }

    static {
        ___.___(59, C0070d.class);
        ____.___59_10(C0070d.class);
    }

    public C0070d(final S this$0, class_2338 placePos) {
        this.e = this$0;
        this.f96a = new a.a.a.a.b.a.I((long) this$0.yG.O());
        this.b = placePos;
    }
}
