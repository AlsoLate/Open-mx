package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0010g;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/aJ.class */
class aJ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ D f110a;

    @a.a.a.a.a.b.b
    public void a(C0010g event) {
        class_2338 class_2338Var = (!this.f110a.wH.u() || D.ja == null) ? D.ja : this.f110a.iZ;
        if (class_2338Var != null) {
            this.f110a.xE = class_2338Var.method_10074().method_46558();
        }
        if (this.f110a.xE == null) {
            return;
        }
        if (this.f110a.iv.O() >= 1.0d) {
            this.f110a.jg = this.f110a.iV.e((double) ((long) (this.f110a.wK.O() * 1000.0d))) ? 0.0d : 0.5d;
        } else {
            this.f110a.jg = a.a.a.a.b.a.w.uW(this.f110a.jg, this.f110a.iV.e((double) ((long) (this.f110a.wK.O() * 1000.0d))) ? 0.0d : 0.5d, this.f110a.iv.O() / 10.0d);
        }
        if (this.f110a.jg == 0.0d) {
            this.f110a.xF = null;
            return;
        }
        if (this.f110a.xF == null || this.f110a.nK.O() >= 1.0d) {
            this.f110a.xF = this.f110a.xE;
        } else {
            this.f110a.xF = new class_243(a.a.a.a.b.a.w.uW(this.f110a.xF.field_1352, this.f110a.xE.field_1352, this.f110a.nK.O() / 10.0d), a.a.a.a.b.a.w.uW(this.f110a.xF.field_1351, this.f110a.xE.field_1351, this.f110a.nK.O() / 10.0d), a.a.a.a.b.a.w.uW(this.f110a.xF.field_1350, this.f110a.xE.field_1350, this.f110a.nK.O() / 10.0d));
        }
        if (this.f110a.f104io.u()) {
            class_238 class_238Var = new class_238(this.f110a.xF, this.f110a.xF);
            class_238 class_238VarMethod_1014 = this.f110a.wI.u() ? class_238Var.method_1014(this.f110a.jg) : class_238Var.method_1014(0.5d);
            class_4587 class_4587Var = event.b;
            if (this.f110a.iq.f) {
                a.a.a.a.b.b.o.Dn(class_4587Var, class_238VarMethod_1014, a.a.a.a.b.b.l.d(this.f110a.iq.a(), (int) (((double) this.f110a.iq.a().getAlpha()) * this.f110a.jg * 2.0d)));
            }
            if (this.f110a.wJ.f) {
                a.a.a.a.b.b.o.Dp(class_4587Var, class_238VarMethod_1014, a.a.a.a.b.b.l.d(this.f110a.wJ.a(), (int) (((double) this.f110a.wJ.a().getAlpha()) * this.f110a.jg * 2.0d)), this.f110a.is.P());
            }
        }
        if (!this.f110a.vw.f || this.f110a.jd <= 0.0f || this.f110a.iV.e((long) (this.f110a.wK.O() * 1000.0d))) {
            return;
        }
        a.a.a.a.b.b.o.Di(this.f110a.dT.format(this.f110a.jd), this.f110a.xF, this.f110a.vw.a());
    }

    static {
        ___.___(437, aJ.class);
        ____.___437_10(aJ.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    aJ(D d) {
        this.f110a = d;
    }
}
