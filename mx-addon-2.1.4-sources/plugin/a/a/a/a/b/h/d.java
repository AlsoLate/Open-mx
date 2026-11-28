package a.a.a.a.b.h;

import java.util.ArrayList;
import net.minecraft.class_2266;
import net.minecraft.class_2281;
import net.minecraft.class_2336;
import net.minecraft.class_2338;
import net.minecraft.class_2354;
import net.minecraft.class_2389;
import net.minecraft.class_2482;
import net.minecraft.class_2484;
import net.minecraft.class_2506;
import net.minecraft.class_2510;
import net.minecraft.class_2533;
import net.minecraft.class_2544;
import net.minecraft.class_2665;
import net.minecraft.class_2667;
import net.minecraft.class_2671;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/h/d.class */
public class d implements a.a.a.a.b.a {
    private final e AN;
    private final e AM;
    private static final e[] AL = {new e(1.0d, 0.0d, 0.0d), new e(-1.0d, 0.0d, 0.0d), new e(0.0d, 0.0d, 1.0d), new e(0.0d, 0.0d, -1.0d)};
    private final ArrayList AO = new ArrayList();
    private final ArrayList AP = new ArrayList();
    private ArrayList cS = new ArrayList();

    public ArrayList up() {
        return this.cS;
    }

    public h us(e loc) {
        for (h hVar : this.AO) {
            if (hVar.a().z() == loc.z() && hVar.a().A() == loc.A() && hVar.a().B() == loc.B()) {
                return hVar;
            }
        }
        for (h hVar2 : this.AP) {
            if (hVar2.a().z() == loc.z() && hVar2.a().A() == loc.A() && hVar2.a().B() == loc.B()) {
                return hVar2;
            }
        }
        return null;
    }

    public void ur(int loops, int depth) {
        this.cS.clear();
        this.AP.clear();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.AM);
        this.AP.add(new h(this.AM, null, arrayList, this.AM.w(this.AN), 0.0d, 0.0d));
        loop0: for (int i = 0; i < loops; i++) {
            this.AP.sort(new g());
            int i2 = 0;
            if (this.AP.isEmpty()) {
                break;
            }
            for (h hVar : new ArrayList(this.AP)) {
                i2++;
                if (i2 <= depth) {
                    this.AP.remove(hVar);
                    this.AO.add(hVar);
                    for (e eVar : AL) {
                        e eVarV = hVar.a().x(eVar).v();
                        if (ul(eVarV, false) && ut(hVar, eVarV, 0.0d)) {
                            break loop0;
                        }
                    }
                    e eVarV2 = hVar.a().u(0.0d, 1.0d, 0.0d).v();
                    if (!ul(eVarV2, false) || !ut(hVar, eVarV2, 0.0d)) {
                        e eVarV3 = hVar.a().u(0.0d, -1.0d, 0.0d).v();
                        if (ul(eVarV3, false) && ut(hVar, eVarV3, 0.0d)) {
                            break loop0;
                        }
                    } else {
                        break loop0;
                    }
                }
            }
        }
        this.AO.sort(new g());
        this.cS = ((h) this.AO.getFirst()).e();
    }

    public boolean ut(h parent, e loc, double cost) {
        h hVarUs = us(loc);
        double dK = cost;
        if (parent != null) {
            dK = cost + parent.k();
        }
        if (hVarUs != null) {
            if (hVarUs.i() <= cost) {
                return false;
            }
            ArrayList arrayList = new ArrayList(parent.e());
            arrayList.add(loc);
            hVarUs.b(loc);
            hVarUs.d(parent);
            hVarUs.f(arrayList);
            hVarUs.h(loc.w(this.AN));
            hVarUs.j(cost);
            hVarUs.l(dK);
            return false;
        }
        if (!(loc.z() == this.AN.z() && loc.A() == this.AN.A() && loc.B() == this.AN.B()) && loc.w(this.AN) > 9.0d) {
            ArrayList arrayList2 = new ArrayList(parent.e());
            arrayList2.add(loc);
            this.AP.add(new h(loc, parent, arrayList2, loc.w(this.AN), cost, dK));
            return false;
        }
        this.cS.clear();
        this.cS = parent.e();
        this.cS.add(loc);
        return true;
    }

    public void uq() {
        ur(1000, 4);
    }

    private static boolean un(class_2338 block) {
        return (Bh.field_1687.method_8320(block).field_23166 != null && Bh.field_1687.method_8320(block).field_23166.field_20337) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2482) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2510) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2266) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2281) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2336) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2484) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2389) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2354) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2544) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2506) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2665) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2667) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2671) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2506) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2533);
    }

    public d(e startVec3, e endVec3) {
        this.AM = startVec3.u(0.0d, 0.0d, 0.0d).v();
        this.AN = endVec3.u(0.0d, 0.0d, 0.0d).v();
    }

    public static boolean ul(e loc, boolean checkGround) {
        return um((int) loc.z(), (int) loc.A(), (int) loc.B(), checkGround);
    }

    private static boolean uo(class_2338 block) {
        return ((Bh.field_1687.method_8320(block).method_26204() instanceof class_2354) || (Bh.field_1687.method_8320(block).method_26204() instanceof class_2544)) ? false : true;
    }

    public static boolean um(int x, int y, int z, boolean checkGround) {
        class_2338 class_2338Var = new class_2338(x, y, z);
        class_2338 class_2338Var2 = new class_2338(x, y + 1, z);
        class_2338 class_2338Var3 = new class_2338(x, y - 1, z);
        return (un(class_2338Var) || un(class_2338Var2) || (!un(class_2338Var3) && checkGround) || !uo(class_2338Var3)) ? false : true;
    }
}
