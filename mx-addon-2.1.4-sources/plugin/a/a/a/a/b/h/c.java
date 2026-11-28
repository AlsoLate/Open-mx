package a.a.a.a.b.h;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1304;
import net.minecraft.class_1713;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_2848;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/h/c.class */
public class c implements a.a.a.a.b.a {
    public static void sg(class_243 newPos) {
        Bh.field_1724.field_3944.method_52787(new class_2828.class_2829(newPos.field_1352, newPos.field_1351, newPos.field_1350, false));
        Bh.field_1724.method_5814(newPos.method_10216(), newPos.method_10214(), newPos.method_10215());
    }

    public static void sb(class_243 newPos, b type, Runnable runnable) {
        switch (type.ordinal()) {
            case 0:
                sc(newPos, runnable);
                break;
            case 1:
                sd(newPos, runnable);
                break;
        }
    }

    public static void sc(class_243 newPos, Runnable runnable) {
        ArrayList arrayListML = a.mL(newPos);
        arrayListML.removeFirst();
        arrayListML.forEach(vec3 -> {
            Bh.field_1724.field_3944.method_52787(new class_2828.class_2829(vec3.z(), vec3.A(), vec3.B(), false));
        });
        runnable.run();
        List listReverse = Lists.reverse(arrayListML);
        listReverse.removeFirst();
        listReverse.forEach(vec4 -> {
            Bh.field_1724.field_3944.method_52787(new class_2828.class_2829(vec4.z(), vec4.A(), vec4.B(), false));
        });
        Bh.field_1724.field_3944.method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), false));
    }

    public static void sd(class_243 newPos, Runnable runnable) {
        int iCeil = ((int) Math.ceil(Bh.field_1724.method_19538().method_1022(newPos) / 10.0d)) - 1;
        for (int i = 0; i < iCeil; i++) {
            Bh.field_1724.field_3944.method_52787(new class_2828.class_5911(true));
        }
        Bh.field_1724.field_3944.method_52787(new class_2828.class_2829(newPos.field_1352, newPos.field_1351, newPos.field_1350, true));
        runnable.run();
        for (int i2 = 0; i2 < iCeil; i2++) {
            Bh.field_1724.field_3944.method_52787(new class_2828.class_5911(true));
        }
        Bh.field_1724.field_3944.method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), Bh.field_1724.method_23318(), Bh.field_1724.method_23321(), false));
    }

    public static void sf() {
        int iXO = a.a.a.a.b.d.c.xO(class_1802.field_8833);
        if (iXO != -1 || Bh.field_1724.method_6118(class_1304.field_6174).method_7909() == class_1802.field_8833) {
            if (iXO != -1) {
                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, iXO, 0, class_1713.field_7790, Bh.field_1724);
                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, 6, 0, class_1713.field_7790, Bh.field_1724);
                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, iXO, 0, class_1713.field_7790, Bh.field_1724);
            }
            Bh.method_1562().method_52787(new class_2828.class_5911(true));
            Bh.method_1562().method_52787(new class_2828.class_2829(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 0.5d, Bh.field_1724.method_23321(), false));
            Bh.method_1562().method_52787(new class_2848(Bh.field_1724, class_2848.class_2849.field_12982));
            Bh.field_1724.method_23669();
        }
    }

    public static void se(class_243 newPos) {
        int iMin = Math.min(((int) Math.ceil(Bh.field_1724.method_19538().method_1022(newPos) / 10.0d)) - 1, 20);
        for (int i = 0; i < iMin; i++) {
            Bh.field_1724.field_3944.method_52787(new class_2828.class_5911(true));
        }
        Bh.field_1724.field_3944.method_52787(new class_2828.class_2829(newPos.field_1352, newPos.field_1351, newPos.field_1350, true));
    }
}
