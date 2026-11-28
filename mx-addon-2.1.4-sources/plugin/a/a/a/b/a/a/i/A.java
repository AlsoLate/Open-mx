package a.a.a.b.a.a.i;

import dev.mx.addon.Addon;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.function.BooleanSupplier;
import net.minecraft.class_332;
import net.minecraft.class_408;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/A.class */
public class A {
    static double i;
    public String c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f121a;
    public boolean f;
    final /* synthetic */ C0174o n;
    public double e;
    static int k;
    static boolean l;
    public final BooleanSupplier d;
    static double j;
    public final a.a.a.a.b.a.o g;
    public final Callable b;
    public final a.a.a.a.b.a.o h;
    static double m;

    static {
        ___.___(280, A.class);
        ____.___280_00(A.class);
    }

    public static void b(List list, boolean sort) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((A) it.next()).c();
        }
        if (sort) {
            list.sort(Comparator.comparingInt(info -> {
                if (info.c == null) {
                    return 0;
                }
                return -C0174o.rV.oO(info.c);
            }));
        }
    }

    public void c() {
        this.f = this.d.getAsBoolean();
        if (this.f) {
            try {
                this.c = this.n.rX.u() ? ((String) this.b.call()).toLowerCase() : (String) this.b.call();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public A(final C0174o this$0, Callable info, BooleanSupplier drawn) {
        this.n = this$0;
        this.f121a = null;
        this.e = 0.0d;
        this.g = new a.a.a.a.b.a.o();
        this.h = new a.a.a.a.b.a.o();
        this.b = info;
        this.d = drawn;
        try {
            this.c = (String) this.b.call();
        } catch (Exception e) {
        }
    }

    public A(final C0174o this$0, Callable info, BooleanSupplier drawn, int color) {
        this(this$0, info, drawn);
        this.f121a = Integer.valueOf(color | (-16777216));
    }

    public static void a(class_332 context, List list, boolean fromUp) {
        double dMethod_4502;
        m = 20.0d;
        l = fromUp;
        i = C0174o.rV.oS();
        if (fromUp) {
            dMethod_4502 = 1.0d + C0174o.rV.sa.O();
        } else {
            dMethod_4502 = (((((double) a.a.a.a.b.a.Bh.method_22683().method_4502()) - i) - 1.0d) - ((!(a.a.a.a.b.a.Bh.field_1755 instanceof class_408) || C0174o.rV.sa.O() >= 12.0d) ? 0.0d : (12.0d - C0174o.rV.sa.O()) + (C0174o.rV.sb.O() / 2.0d))) - C0174o.rV.sa.O();
        }
        j = dMethod_4502;
        k = a.a.a.a.b.a.Bh.method_22683().method_4486();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((A) it.next()).d(context);
        }
    }

    public void d(class_332 context) {
        if (this.e > 0.0d || this.f) {
            this.e = this.g.a(this.f ? this.n.oO(this.c) + 1 : 0.0d, this.f ? this.n.sc.Q() : this.n.sd.Q(), (a.a.a.a.b.a.t) this.n.lK.al());
            double dP = this.e + ((double) this.n.rZ.P());
            double dA = this.h.a(this.f ? 1.0d : 0.0d, this.n.se.Q(), (a.a.a.a.b.a.t) this.n.lK.al());
            if (dA > 0.04d) {
                C0174o c0174o = this.n;
                double d = m + (l ? dA : -dA);
                m = d;
                int iE = a.a.a.a.b.b.l.e(c0174o.oQ(d), (int) (((double) this.n.H.a().getAlpha()) * dA));
                if (this.n.lW.u()) {
                    Addon.u.IK((float) (this.n.lY.O() * dA), (float) ((((double) k) - dP) - ((double) (this.n.sz.P() / 2.0f))), (((float) j) - 1.0f) - (this.n.sb.P() / 2.0f), (((float) dP) + this.n.sz.P()) - this.n.rZ.P(), ((float) i) + this.n.sb.P());
                }
                if (this.n.sy.u()) {
                    a.a.a.a.b.b.c.dH(context.method_51448(), (float) ((((double) k) - dP) - ((double) (this.n.sz.P() / 2.0f))), (((float) j) - 1.0f) - (this.n.sb.P() / 2.0f), (((float) dP) + this.n.sz.P()) - this.n.rZ.P(), ((float) i) + this.n.sb.P(), a.a.a.a.b.b.l.e(this.n.sA.d ? iE : this.n.sA.a().getRGB(), (int) (((double) this.n.sA.a().getAlpha()) * dA)));
                }
                if (this.n.sC.f) {
                    a.a.a.a.b.b.c.dN(context.method_51448(), (float) ((((double) k) - dP) - ((double) (this.n.sz.P() / 2.0f))), (((float) j) - 1.0f) - (this.n.sb.P() / 2.0f), (((float) dP) + this.n.sz.P()) - this.n.rZ.P(), ((float) i) + this.n.sb.P(), a.a.a.a.b.b.l.e(this.n.sC.d ? iE : this.n.sC.a().getRGB(), (int) (((double) this.n.sC.a().getAlpha()) * dA)));
                }
                a.a.a.a.b.b.n.zM(context, this.c, ((double) k) - dP, j + ((double) this.n.lD.P()), this.f121a != null ? this.f121a.intValue() : iE, this.n.jZ.u(), this.n.aZ.u());
                if (this.n.sB.f) {
                    a.a.a.a.b.b.c.dH(context.method_51448(), (k + (this.n.sz.P() / 2.0f)) - this.n.rZ.P(), (((float) j) - 1.0f) - (this.n.sb.P() / 2.0f), 1.0f, ((float) i) + this.n.sb.P(), this.n.sB.d ? iE : a.a.a.a.b.b.l.d(this.n.sB.a(), (int) (((double) this.n.sB.a().getAlpha()) * dA)).getRGB());
                }
                j += l ? (i + this.n.sb.O()) * dA : (-(i + this.n.sb.O())) * dA;
            }
        }
    }
}
