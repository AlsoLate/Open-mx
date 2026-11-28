package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0014k;
import a.a.a.a.a.a.C0022s;
import a.a.a.a.a.a.C0026w;
import a.a.a.a.a.a.K;
import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.ad;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2649;
import net.minecraft.class_2653;
import net.minecraft.class_2735;
import net.minecraft.class_2813;
import net.minecraft.class_2868;
import net.minecraft.class_2879;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/o.class */
public class o extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.d zg;
    public final a.a.a.b.a.b.b.f zn;
    public final a.a.a.b.a.b.b.d zj;
    public final a.a.a.b.a.b.b.d zf;
    class_2813 zs;
    public static o ze;
    public final a.a.a.b.a.b.b.d zk;
    public final a.a.a.b.a.b.b.d zm;
    public final a.a.a.b.a.b.b.d zo;
    public final a.a.a.b.a.b.b.d zi;
    public final a.a.a.b.a.b.b.d zh;
    private final C0031b zq;
    private final C0031b zp;
    public final a.a.a.b.a.b.b.d zl;
    private final C0031b zr;
    public final a.a.a.b.a.b.b.f bA;
    public static boolean $skidonion$591933551;

    @a.a.a.a.a.b.b
    public void C(Q event) {
        class_2813 class_2813VarO = event.o();
        if ((class_2813VarO instanceof class_2813) && class_2813VarO != this.zs) {
            this.zq.a();
            this.zr.a();
        }
        if ((class_2813VarO instanceof class_2879) && this.zm.u()) {
            event.p();
        }
    }

    static {
        ___.___(192, o.class);
        ____.___192_10(o.class);
    }

    @a.a.a.a.a.b.b
    public void t(C0006c event) {
        if (!this.zp.h(1000L) || bG()) {
            return;
        }
        if (this.zh.u()) {
            class_2735 class_2735VarO = event.o();
            if (class_2735VarO instanceof class_2735) {
                event.r(true);
                Addon.w.UN = -1;
                Bh.method_1562().method_52787(new class_2868(class_2735VarO.method_11803()));
                Addon.w.UN = -1;
                Bh.method_1562().method_52787(new class_2868(Bh.field_1724.method_31548().field_7545));
                return;
            }
        }
        if (this.zl.u() && (event.o() instanceof class_2653) && a.a.a.b.a.a.c.f.gw.bc() && !Bh.field_1724.method_7337()) {
            event.p();
        }
    }

    @a.a.a.a.a.b.b
    public void sZ(ad event) {
        class_2649 class_2649Var = event.ao;
        if (this.zl.u() && a.a.a.b.a.a.c.f.gw.bc() && !Bh.field_1724.method_7337()) {
            List listMethod_11441 = class_2649Var.method_11441();
            boolean zH = this.zq.h(this.zn.Q());
            for (int i = 0; i < listMethod_11441.size(); i++) {
                class_1799 class_1799Var = (class_1799) listMethod_11441.get(i);
                class_1735 class_1735VarMethod_7611 = Bh.field_1724.field_7498.method_7611(i);
                class_1799 class_1799VarMethod_7677 = class_1735VarMethod_7611.method_7677();
                if (zH || class_1799VarMethod_7677.method_7909() == class_1799Var.method_7909() || (class_1799Var.method_7960() && class_1799VarMethod_7677.method_7946())) {
                    class_1735VarMethod_7611.method_7673(class_1799Var);
                }
            }
            if (zH) {
                Bh.field_1724.field_7498.method_34254(class_2649Var.method_37437());
                Bh.field_1724.field_7498.setRevision(class_2649Var.method_37438());
                this.zq.a();
            }
            event.p();
        }
    }

    @a.a.a.a.a.b.b
    public void sY(C0022s event) {
        if (event.t() && this.zl.u() && !Bh.field_1724.method_7337() && a.a.a.b.a.a.c.f.gw.bc() && this.zo.u() && this.zq.h(this.zn.Q()) && this.zr.h(this.bA.Q())) {
            this.zs = new class_2813(Bh.field_1724.field_7498.field_7763, Bh.field_1724.field_7498.method_37421(), -1, 0, class_1713.field_7790, Bh.field_1724.field_7498.method_34255().method_7972(), new Int2ObjectArrayMap());
            Bh.method_1562().method_52787(this.zs);
            this.zr.a();
        }
    }

    @a.a.a.a.a.b.b
    public void sW(C0026w event) {
        if (this.zk.u() && a.a.a.a.b.d.b.zk()) {
            event.p();
        }
    }

    public o() {
        super((String) ta((char) (-2019491840)), a.a.a.b.a.h.eK);
        this.zf = bA(new a.a.a.b.a.b.b.d((String) ta((char) (-1954676735)), true));
        this.zg = bA(new a.a.a.b.a.b.b.d((String) ta((char) (-1546387454)), false));
        this.zh = bA(new a.a.a.b.a.b.b.d((String) ta((char) (-389152765)), true));
        this.zi = bA(new a.a.a.b.a.b.b.d((String) ta((char) (-562495484)), true).B());
        String str = (String) ta((char) (-1431371771));
        a.a.a.b.a.b.b.d dVar = this.zi;
        Objects.requireNonNull(dVar);
        this.zj = bA(new a.a.a.b.a.b.b.d(str, true, dVar::y));
        this.zk = bA(new a.a.a.b.a.b.b.d((String) ta((char) (-315949050)), true));
        this.zl = bA(new a.a.a.b.a.b.b.d((String) ta((char) 1059323911), false).B());
        this.zm = bA(new a.a.a.b.a.b.b.d((String) ta((char) (-261226488)), false));
        String str2 = (String) ta((char) (-283574263));
        a.a.a.b.a.b.b.d dVar2 = this.zl;
        Objects.requireNonNull(dVar2);
        this.zn = bz(new a.a.a.b.a.b.b.f(str2, 500, 0, 1000, dVar2::y));
        String str3 = (String) ta((char) 1355087882);
        a.a.a.b.a.b.b.d dVar3 = this.zl;
        Objects.requireNonNull(dVar3);
        this.zo = bA(new a.a.a.b.a.b.b.d(str3, false, dVar3::y).B());
        this.bA = bz(new a.a.a.b.a.b.b.f((String) ta((char) 336920587), 2000, 0, 5000, () -> {
            return this.zl.y() && this.zo.y();
        }));
        this.zp = new C0031b();
        this.zq = new C0031b();
        this.zr = new C0031b();
        aU((String) ta((char) (-278527988)));
        ze = this;
    }

    @a.a.a.a.a.b.b
    public void kU(C0014k event) {
        this.zp.a();
    }

    @a.a.a.a.a.b.b
    public void sX(K event) {
        if (this.zg.u()) {
            event.e().method_23327(event.b(), event.c(), event.d());
            event.e().method_36457(event.g());
            event.e().method_36456(event.f());
        }
    }

    @Override // a.a.a.b.a.b
    public void bs() {
        this.zp.a();
    }

    private static native Object ta(char c);
}
