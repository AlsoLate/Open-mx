package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0010g;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.an, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/an.class */
public class C0126an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ N f111a;

    @a.a.a.a.a.b.b
    public void a(C0010g event) {
        double dUW;
        class_2338 class_2338Var = N.Bj.BI;
        if (class_2338Var != null) {
            this.f111a.iV.a();
            N.xE = class_2338Var.method_46558();
        }
        if (N.xE == null) {
            return;
        }
        N n = this.f111a;
        if (this.f111a.iv.O() >= 1.0d) {
            dUW = this.f111a.iV.h((long) (this.f111a.wK.O() * 1000.0d)) ? 0.0d : 0.5d;
        } else {
            dUW = a.a.a.a.b.a.w.uW(this.f111a.BL, this.f111a.iV.h((long) (this.f111a.wK.O() * 1000.0d)) ? 0.0d : 0.5d, this.f111a.iv.O() / 10.0d);
        }
        n.BL = dUW;
        if (this.f111a.BL == 0.0d) {
            N.xF = null;
            return;
        }
        N.xF = (N.xF == null || this.f111a.nK.O() >= 1.0d) ? N.xE : new class_243(a.a.a.a.b.a.w.uW(N.xF.field_1352, N.xE.field_1352, this.f111a.nK.O() / 10.0d), a.a.a.a.b.a.w.uW(N.xF.field_1351, N.xE.field_1351, this.f111a.nK.O() / 10.0d), a.a.a.a.b.a.w.uW(N.xF.field_1350, N.xE.field_1350, this.f111a.nK.O() / 10.0d));
        if (this.f111a.f106io.u()) {
            class_238 class_238Var = new class_238(N.xF, N.xF);
            class_238 class_238VarMethod_1014 = this.f111a.wI.u() ? class_238Var.method_1014(this.f111a.BL) : class_238Var.method_1014(0.5d);
            if (this.f111a.iq.f) {
                event.c(class_238VarMethod_1014, a.a.a.a.b.b.l.d(this.f111a.iq.a(), (int) (((double) this.f111a.iq.a().getAlpha()) * this.f111a.BL * 2.0d)));
            }
            if (this.f111a.wJ.f) {
                event.b(class_238VarMethod_1014, a.a.a.a.b.b.l.d(this.f111a.wJ.a(), (int) (((double) this.f111a.wJ.a().getAlpha()) * this.f111a.BL * 2.0d)));
            }
        }
    }

    static {
        ___.___(337, C0126an.class);
        ____.___337_10(C0126an.class);
    }

    public C0126an(final N this$0) {
        this.f111a = this$0;
    }
}
