package a.a.a.b.a.a.i;

import a.a.a.a.a.a.C0004a;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.Objects;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/y.class */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0174o f128a;

    @a.a.a.a.a.b.b
    public void a(C0004a event) {
        for (a.a.a.b.a.b bVar : Addon.j.AU()) {
            ArrayList arrayList = this.f128a.sF;
            C0174o c0174o = this.f128a;
            Objects.requireNonNull(bVar);
            arrayList.add(new A(c0174o, bVar::aV, () -> {
                return bVar.bb() && bVar.bp.u();
            }));
        }
        Addon.e.j(this);
    }

    public y(final C0174o this$0) {
        this.f128a = this$0;
    }

    static {
        ___.___(214, y.class);
        ____.___214_20(y.class);
    }
}
