package a.a.a.b.a.a.i;

import dev.mx.addon.Addon;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/t.class */
public class t extends a.a.a.b.a.b {
    public static t yq;
    private final ArrayList yr;
    public static boolean $skidonion$394398739;

    static {
        ___.___(184, t.class);
        ____.___184_00(t.class);
    }

    public void rY() {
        this.yr.clear();
        for (a.a.a.a.b.g.b bVar : Addon.p.B.stream().sorted(Comparator.comparing((v0) -> {
            return v0.e();
        })).toList()) {
            a.a.a.b.a.b.b.d dVarB = new a.a.a.b.a.b.b.d(bVar.e(), true).B();
            dVarB.z(false);
            dVarB.x(bVar.c());
            dVarB.C(() -> {
                bVar.b(dVarB.u());
            });
            if (Addon.B) {
                dVarB.l(Addon.y.X("Friend_" + bVar.e(), bVar.e()));
            }
            this.yr.add(dVarB);
            for (a.a.a.a.b.g.d dVar : bVar.d().stream().sorted(Comparator.comparing((v0) -> {
                return v0.a();
            })).toList()) {
                String strA = dVar.a();
                Objects.requireNonNull(dVarB);
                a.a.a.b.a.b.b.d dVar2 = new a.a.a.b.a.b.b.d(strA, true, dVarB::y);
                dVar2.x(dVar.c());
                dVar2.C(() -> {
                    dVar.b(dVar2.u());
                });
                if (Addon.B) {
                    dVar2.l(Addon.y.X("Friend_" + dVar.a(), dVar.a()));
                }
                this.yr.add(dVar2);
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

    public t() {
        super((String) sb((char) (-780402688)), a.a.a.b.a.h.eM);
        this.yr = new ArrayList();
        aU((String) sb((char) 1582891009));
        yq = this;
    }

    @Override // a.a.a.b.a.b
    public void bu() {
        rY();
    }

    @Override // a.a.a.b.a.b
    public void bv(PrintWriter options, PrintWriter bindings) {
    }

    private static native Object sb(char c);
}
