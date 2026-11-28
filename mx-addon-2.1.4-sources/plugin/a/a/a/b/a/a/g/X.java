package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0013j;
import a.a.a.a.a.a.C0020q;
import a.a.a.b.a.a.h.C0122aj;
import dev.mx.addon.Addon;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_1268;
import net.minecraft.class_1713;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2596;
import net.minecraft.class_2813;
import net.minecraft.class_2815;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2868;
import net.minecraft.class_2886;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_408;
import net.minecraft.class_9334;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/X.class */
public class X extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.d JW;
    boolean Ol;
    private final a.a.a.b.a.b.b.d Og;
    private final a.a.a.b.a.b.b.d Oi;
    int d;
    private final a.a.a.b.a.b.b.i Ok;
    private final a.a.a.b.a.b.b.d Oh;
    private final a.a.a.b.a.b.b.d Oj;
    final Queue Oe;
    final AtomicBoolean Of;
    public static X Od;
    public static boolean $skidonion$1614178879;

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((ad) this.j.al()).name();
    }

    public native boolean DF();

    @a.a.a.a.a.b.b
    public void DC(C0013j event) {
        if (event.t()) {
            if (event.b == class_1268.field_5808 && C0122aj.Bo()) {
                return;
            }
            if (this.d > 0) {
                Bh.field_1752 = 0;
                event.p();
            } else if (this.j.aq(ad.mY) && Bh.field_1724 != null && Bh.field_1724.method_5998(event.b).method_7909().method_57347().method_57832(class_9334.field_50075)) {
                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 1, 0, class_1713.field_7790, Bh.field_1724);
            }
        }
    }

    private static native float DB(boolean positive, boolean negative);

    static {
        ___.___(346, X.class);
        ____.___346_40(X.class);
    }

    public X() {
        super((String) DJ((char) (-533725184)), a.a.a.b.a.h.eI);
        this.Oe = new LinkedList();
        this.Of = new AtomicBoolean();
        this.j = bB(new a.a.a.b.a.b.b.i((String) DJ((char) (-2119106559)), ad.mV));
        this.Og = bA(new a.a.a.b.a.b.b.d((String) DJ((char) 1909522434), true));
        this.Oh = bA(new a.a.a.b.a.b.b.d((String) DJ((char) (-473300989)), false));
        this.Oi = bA(new a.a.a.b.a.b.b.d((String) DJ((char) (-1300824060)), false));
        this.Oj = bA(new a.a.a.b.a.b.b.d((String) DJ((char) 1897005061), true));
        String str = (String) DJ((char) (-777125882));
        a.a.a.b.a.b.b.d dVar = this.Oj;
        Objects.requireNonNull(dVar);
        this.JW = bA(new a.a.a.b.a.b.b.d(str, false, dVar::u));
        this.Ok = bB(new a.a.a.b.a.b.b.i((String) DJ((char) 363134983), EnumC0089d.S));
        this.Ol = false;
        this.d = 0;
        aU((String) DJ((char) 941359112));
        Od = this;
    }

    @a.a.a.a.a.b.b
    public void C(a.a.a.a.a.a.Q e) {
        if (bG()) {
            return;
        }
        if (this.j.aq(ad.mZ)) {
            class_2886 class_2886VarO = e.o();
            if ((class_2886VarO instanceof class_2886) && class_2886VarO.method_12551() == class_1268.field_5808 && Bh.field_1724.method_6047().method_7909().method_57347().method_57832(class_9334.field_50075)) {
                Bh.method_1562().method_52787(new class_2846(class_2846.class_2847.field_12975, class_2338.field_10980, class_2350.field_11033));
                return;
            }
        }
        if (!a.a.a.a.b.d.a.V() || this.Of.get()) {
            return;
        }
        class_2813 class_2813VarO = e.o();
        if (class_2813VarO instanceof class_2813) {
            class_2813 class_2813Var = class_2813VarO;
            switch (((EnumC0089d) this.Ok.al()).ordinal()) {
                case 1:
                    if (Bh.field_1724.method_24828() && !Bh.field_1687.method_20812(Bh.field_1724, Bh.field_1724.method_5829().method_989(0.0d, 0.0656d, 0.0d)).iterator().hasNext()) {
                        if (Bh.field_1724.method_5624()) {
                            Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12985));
                        }
                        Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 0.0656d, Bh.field_1724.method_23321(), false));
                    }
                    break;
                case 2:
                    if (Bh.field_1724.method_24828() && !Bh.field_1687.method_20812(Bh.field_1724, Bh.field_1724.method_5829().method_989(0.0d, 2.71875E-7d, 0.0d)).iterator().hasNext()) {
                        if (Bh.field_1724.method_5624()) {
                            Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12985));
                        }
                        Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 2.71875E-7d, Bh.field_1724.method_23321(), false));
                    }
                    break;
                case 3:
                    if (class_2813Var.method_12195() != class_1713.field_7790 && class_2813Var.method_12195() != class_1713.field_7793) {
                        Bh.method_1562().method_52787(new class_2815(0));
                    }
                    break;
                case 4:
                    this.Oe.add(class_2813Var);
                    e.p();
                    break;
            }
        }
        if ((e.o() instanceof class_2815) && this.Ok.aq(EnumC0089d.W)) {
            this.Of.set(true);
            while (!this.Oe.isEmpty()) {
                Bh.method_1562().method_52787((class_2596) this.Oe.poll());
            }
            this.Of.set(false);
        }
    }

    public native boolean DE();

    public native boolean DG();

    @a.a.a.a.a.b.b(c = 100)
    public native void ua(C0020q event);

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        this.Ol = a.a.a.a.b.d.b.bH();
        this.d--;
        if (this.Ol) {
            this.d = 2;
        }
        if (this.Ol && !Bh.field_1724.method_3144() && !Bh.field_1724.method_6128()) {
            switch (((ad) this.j.al()).ordinal()) {
                case 1:
                    Bh.method_1562().method_52787(new class_2868(Bh.field_1724.method_31548().field_7545));
                    break;
                case 2:
                    if (Bh.field_1724.method_6058() == class_1268.field_5810) {
                        bI(id -> {
                            return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
                        });
                    } else {
                        bI(id2 -> {
                            return new class_2886(class_1268.field_5810, id2, Addon.m.CM(), Addon.m.CO());
                        });
                    }
                    break;
                case 3:
                    Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 1, 0, class_1713.field_7790, Bh.field_1724);
                    if (Bh.field_1724.method_6058() == class_1268.field_5810) {
                        bI(id3 -> {
                            return new class_2886(class_1268.field_5808, id3, Addon.m.CM(), Addon.m.CO());
                        });
                    } else {
                        bI(id4 -> {
                            return new class_2886(class_1268.field_5810, id4, Addon.m.CM(), Addon.m.CO());
                        });
                    }
                    break;
            }
        }
        if (!this.Oj.u() || (Bh.field_1755 instanceof class_408)) {
            return;
        }
        for (class_304 class_304Var : new class_304[]{Bh.field_1690.field_1881, Bh.field_1690.field_1913, Bh.field_1690.field_1849}) {
            class_304Var.method_23481(class_3675.method_15987(Bh.method_22683().method_4490(), class_3675.method_15981(class_304Var.method_1428()).method_1444()));
        }
        Bh.field_1690.field_1903.method_23481(J.wt() || class_3675.method_15987(Bh.method_22683().method_4490(), class_3675.method_15981(Bh.field_1690.field_1903.method_1428()).method_1444()));
        Bh.field_1690.field_1894.method_23481(F.AG.ue() || class_3675.method_15987(Bh.method_22683().method_4490(), class_3675.method_15981(Bh.field_1690.field_1894.method_1428()).method_1444()));
        Bh.field_1690.field_1867.method_23481((aj.Xf.bb() && !aj.Xf.Kv()) || class_3675.method_15987(Bh.method_22683().method_4490(), class_3675.method_15981(Bh.field_1690.field_1867.method_1428()).method_1444()));
        if (this.JW.u()) {
            Bh.field_1690.field_1832.method_23481(class_3675.method_15987(Bh.method_22683().method_4490(), class_3675.method_15981(Bh.field_1690.field_1832.method_1428()).method_1444()));
        }
    }

    @a.a.a.a.a.b.b
    public void DD(a.a.a.a.a.a.ab e) {
        if ((e.o() instanceof class_2813) && Bh.field_1724.method_5624() && this.Ok.aq(EnumC0089d.T)) {
            Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12981));
        }
    }

    private static native Object DJ(char c);
}
