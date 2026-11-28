package a.a.a.a.b.h;

import java.util.ArrayList;
import net.minecraft.class_1309;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2261;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2551;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/h/a.class */
public class a implements a.a.a.a.b.a {
    public static final double nW = 9.0d;

    public static ArrayList mK(class_1309 fromEntity, class_1309 toEntity) {
        return mM(new e(fromEntity.method_23317(), fromEntity.method_23318(), fromEntity.method_23321()), new e(toEntity.method_23317(), toEntity.method_23318(), toEntity.method_23321()));
    }

    public static ArrayList mL(class_243 vec3d) {
        return mM(new e(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321()), new e(vec3d.field_1352, vec3d.field_1351, vec3d.field_1350));
    }

    private static boolean mJ(class_2338 pos) {
        class_2248 class_2248VarMethod_26204 = Bh.field_1687.method_8320(new class_2338(pos.method_10263(), pos.method_10264(), pos.method_10260())).method_26204();
        return class_2248VarMethod_26204 == class_2246.field_10124 || (class_2248VarMethod_26204 instanceof class_2261) || class_2248VarMethod_26204 == class_2246.field_10597 || class_2248VarMethod_26204 == class_2246.field_9983 || class_2248VarMethod_26204 == class_2246.field_10382 || class_2248VarMethod_26204 == class_2246.field_27097 || (class_2248VarMethod_26204 instanceof class_2551);
    }

    public static ArrayList mM(e topFrom, e to) {
        if (!mJ(new a.a.a.a.b.i.b(topFrom.y()))) {
            topFrom = topFrom.u(0.0d, 1.0d, 0.0d);
        }
        d dVar = new d(topFrom, to);
        dVar.uq();
        int i = 0;
        e eVar = null;
        e eVar2 = null;
        ArrayList arrayList = new ArrayList();
        ArrayList<e> arrayListUp = dVar.up();
        for (e eVar3 : arrayListUp) {
            if (i == 0 || i == arrayListUp.size() - 1) {
                if (eVar != null && !arrayList.contains(eVar.u(0.5d, 0.0d, 0.5d))) {
                    arrayList.add(eVar.u(0.5d, 0.0d, 0.5d));
                }
                if (!arrayList.contains(eVar3.u(0.5d, 0.0d, 0.5d))) {
                    arrayList.add(eVar3.u(0.5d, 0.0d, 0.5d));
                }
                eVar2 = eVar3;
            } else {
                boolean z = true;
                if (eVar3.w(eVar2) > 9.0d) {
                    z = false;
                } else {
                    double dMin = Math.min(eVar2.z(), eVar3.z());
                    double dMin2 = Math.min(eVar2.A(), eVar3.A());
                    double dMin3 = Math.min(eVar2.B(), eVar3.B());
                    double dMax = Math.max(eVar2.z(), eVar3.z());
                    double dMax2 = Math.max(eVar2.A(), eVar3.A());
                    double dMax3 = Math.max(eVar2.B(), eVar3.B());
                    for (int i2 = (int) dMin; i2 <= dMax; i2++) {
                        for (int i3 = (int) dMin2; i3 <= dMax2; i3++) {
                            for (int i4 = (int) dMin3; i4 <= dMax3; i4++) {
                                if (!d.um(i2, i3, i4, false)) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (!z) {
                    if (!arrayList.contains(eVar.u(0.5d, 0.0d, 0.5d))) {
                        arrayList.add(eVar.u(0.5d, 0.0d, 0.5d));
                    }
                    eVar2 = eVar;
                }
            }
            eVar = eVar3;
            i++;
        }
        return arrayList;
    }
}
