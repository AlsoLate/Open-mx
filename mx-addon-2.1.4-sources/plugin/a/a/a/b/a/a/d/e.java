package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.V;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/e.class */
public class e extends a.a.a.b.a.b {
    private class_2338 ca;
    private final a.a.a.b.a.b.b.d bX;
    private final List bY;
    private final a.a.a.b.a.b.b.f bV;
    private final a.a.a.b.a.b.b.f bW;
    private final a.a.a.b.a.b.b.f ad;
    public boolean bZ;
    public static boolean $skidonion$967988826;

    public native void bY();

    static {
        ___.___(39, e.class);
        ____.___39_10(e.class);
    }

    private native class_243 cb(class_243 vec, class_2350 dir, double dist);

    private native class_2350 ca(class_243 pos);

    private static /* synthetic */ int cc(class_2338 a2, class_2338 b) {
        return (int) (Bh.field_1724.method_5707(a2.method_46558()) - Bh.field_1724.method_5707(b.method_46558()));
    }

    private native ArrayList bZ();

    @Override // a.a.a.b.a.b
    public void am() {
        if (Bh.field_1690.field_1894.method_1434() || Bh.field_1690.field_1881.method_1434() || Bh.field_1690.field_1913.method_1434() || Bh.field_1690.field_1849.method_1434() || Bh.field_1690.field_1903.method_1434()) {
            this.bZ = false;
            this.bY.clear();
            return;
        }
        if (this.bZ) {
            return;
        }
        ArrayList arrayListBZ = bZ();
        if (arrayListBZ.isEmpty()) {
            return;
        }
        class_2338 class_2338Var = (class_2338) arrayListBZ.get(0);
        if (this.ca != class_2338Var) {
            bY();
            this.ca = class_2338Var;
            this.bZ = false;
        }
        if (this.bY.isEmpty()) {
            this.bZ = true;
            return;
        }
        class_2828 class_2828Var = (class_2828) this.bY.remove(0);
        Bh.field_1724.method_5814(class_2828Var.method_12269(0.0d), class_2828Var.method_12268(0.0d), class_2828Var.method_12274(0.0d));
        Bh.field_1724.field_3944.method_52787(class_2828Var);
    }

    public e() {
        super((String) cd((char) (-2037514240)), a.a.a.b.a.h.eK);
        this.bV = bz(new a.a.a.b.a.b.b.f((String) cd((char) 15138817), 0.5d, 0.0d, 1.0d, 0.01d).l((String) cd((char) (-1698168831))));
        this.bW = bz(new a.a.a.b.a.b.b.f((String) cd((char) (-260046846)), 0.5d, 0.0d, 0.0d, 0.01d).l((String) cd((char) 526909443)));
        this.ad = bz(new a.a.a.b.a.b.b.f((String) cd((char) (-1041104892)), 1.0d, 1.0d, 20.0d, 1.0d).X((String) cd((char) (-238223355))).l((String) cd((char) 1606483974)));
        this.bX = bA(new a.a.a.b.a.b.b.d((String) cd((char) 983040007), true).l((String) cd((char) (-978976760))));
        this.bY = new LinkedList();
        this.bZ = false;
        aU((String) cd((char) 279379977));
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.bZ = true;
        this.ca = null;
        this.bY.clear();
    }

    @a.a.a.a.a.b.b
    private void t(C0006c event) {
        if (event.o() instanceof class_2708) {
            this.bY.clear();
        }
    }

    @a.a.a.a.a.b.b
    private void bX(V event) {
        if (this.bX.u()) {
            class_243 class_243VarMethod_1019 = new class_243(event.K(), event.L(), 0.0d).method_1021(1.01d).method_1031(0.0d, 0.5d, 0.0d).method_1019(Bh.field_1724.method_19538());
            class_243 class_243VarMethod_10110 = new class_243(0.0d, event.L(), event.M()).method_1021(1.01d).method_1031(0.0d, 0.5d, 0.0d).method_1019(Bh.field_1724.method_19538());
            a.a.a.a.b.i.b bVar = new a.a.a.a.b.i.b(class_243VarMethod_1019, true);
            a.a.a.a.b.i.b bVar2 = new a.a.a.a.b.i.b(class_243VarMethod_10110, true);
            if (a.a.a.a.b.i.f.py(bVar) == class_2246.field_9987 || a.a.a.a.b.i.f.py(bVar.method_10084()) == class_2246.field_9987) {
                event.N(0.0d);
            }
            if (a.a.a.a.b.i.f.py(bVar2) == class_2246.field_9987 || a.a.a.a.b.i.f.py(bVar2.method_10084()) == class_2246.field_9987) {
                event.P(0.0d);
            }
        }
    }

    private static native Object cd(char c);
}
