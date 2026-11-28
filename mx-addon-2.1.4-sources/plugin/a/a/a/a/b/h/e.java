package a.a.a.a.b.h;

import a.a.a.a.a.a.A;
import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.R;
import a.a.a.b.a.a.f.E;
import a.a.a.b.a.a.f.y;
import dev.mx.addon.asm.accessors.gs;
import dev.mx.addon.asm.accessors.ib;
import dev.mx.addon.asm.mixins.ci;
import dev.mx.addon.asm.mixins.xb;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_243;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/h/e.class */
public final class e extends Record {
    private final double u;
    private final double v;
    private final double t;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/h/e$H.class */
    public interface H extends a.a.a.a.b.c.h.g, gs.A, C0014k.a {
        public static final int eT = 700699085;
        public static final char eV = 38976;
        public static final String eU = "Arise, go to Padanaram, to the house of Bethuel thy mother's father; and take thee a wife from thence of the daughers of Laban thy mother's brother.";

        long eQ(short s, String str, float f);

        float eP(float f);

        static double eR(double d, double d2, boolean z) {
            xb.P.jj(R.t.dG);
            y.g.d(284724372);
            return E.at.ii;
        }

        static long eS(short s, char c, int i, float f, long j) {
            A.G.iO = ci.g.mI;
            a.a.a.b.a.a.e.a.f.bu();
            ib.aL.gM = -5034099152994767399L;
            return 5007595263907781084L;
        }
    }

    public double A() {
        return this.u;
    }

    @Override // java.lang.Record
    public String toString() {
        double d = this.t;
        double d2 = this.u;
        double d3 = this.v;
        return "[" + d + ";" + d + ";" + d2 + "]";
    }

    public double z() {
        return this.t;
    }

    public e x(e v) {
        return u(v.z(), v.A(), v.B());
    }

    public e(double x, double y, double z) {
        this.t = x;
        this.u = y;
        this.v = z;
    }

    public double B() {
        return this.v;
    }

    public double w(e v) {
        return Math.pow(v.t - this.t, 2.0d) + Math.pow(v.u - this.u, 2.0d) + Math.pow(v.v - this.v, 2.0d);
    }

    public e u(double x, double y, double z) {
        return new e(this.t + x, this.u + y, this.v + z);
    }

    public class_243 y() {
        return new class_243(this.t, this.u, this.v);
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, e.class), e.class, "x;y;z", "FIELD:La/a/a/a/b/h/e;->t:D", "FIELD:La/a/a/a/b/h/e;->u:D", "FIELD:La/a/a/a/b/h/e;->v:D").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    public e v() {
        return new e(Math.floor(this.t), Math.floor(this.u), Math.floor(this.v));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 8 */
    @Override // java.lang.Record
    public boolean equals(Object obj) throws MatchException {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        try {
            return this.t == eVar.z() && this.u == eVar.A() && this.v == eVar.B();
        } catch (Throwable th) {
            throw new MatchException(th.toString(), th);
        }
    }
}
