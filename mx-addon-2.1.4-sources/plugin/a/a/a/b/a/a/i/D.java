package a.a.a.b.a.a.i;

import dev.mx.addon.Addon;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/D.class */
public class D extends a.a.a.b.a.b {
    public static D Ki;
    private final ArrayList yr;
    public static boolean $skidonion$1981686385;

    static {
        ___.___(305, D.class);
        ____.___305_00(D.class);
    }

    public void rY() {
        this.yr.clear();
        for (a.a.a.a.b.e.b bVar : Addon.q.r.stream().sorted(Comparator.comparing((v0) -> {
            return v0.d();
        })).toList()) {
            a.a.a.b.a.b.b.d dVarB = new a.a.a.b.a.b.b.d(bVar.d(), true).B();
            dVarB.z(false);
            dVarB.x(bVar.b());
            dVarB.C(() -> {
                bVar.a(dVarB.u());
            });
            if (Addon.B) {
                dVarB.l(Addon.y.X("Enemy_" + bVar.d(), bVar.d()));
            }
            this.yr.add(dVarB);
            for (a.a.a.a.b.e.a aVar : bVar.c().stream().sorted(Comparator.comparing((v0) -> {
                return v0.a();
            })).toList()) {
                String strA = aVar.a();
                Objects.requireNonNull(dVarB);
                a.a.a.b.a.b.b.d dVar = new a.a.a.b.a.b.b.d(strA, true, dVarB::y);
                dVar.x(aVar.c());
                dVar.C(() -> {
                    aVar.b(dVar.u());
                });
                if (Addon.B) {
                    dVar.l(Addon.y.X("Enemy_" + aVar.a(), aVar.a()));
                }
                this.yr.add(dVar);
            }
        }
        if (a.a.a.b.c.i.n()) {
            a.a.a.b.c.i.o().u(this);
        }
    }

    @Override // a.a.a.b.a.b
    public List bF() {
        return this.yr;
    }

    public D() {
        super((String) zG((char) (-701562880)), a.a.a.b.a.h.eM);
        this.yr = new ArrayList();
        aU((String) zG((char) (-945684479)));
        Ki = this;
    }

    @Override // a.a.a.b.a.b
    public void bu() {
        rY();
    }

    @Override // a.a.a.b.a.b
    public void bv(PrintWriter options, PrintWriter bindings) {
    }

    private static native Object zG(char c);
}
