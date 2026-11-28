package a.a.a.a.b.g;

import a.a.a.c.a.C;
import dev.mx.addon.asm.accessors.zm;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2824;
import net.minecraft.class_310;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/g/c.class */
public final class c {
    public static boolean a(class_1297 entity) {
        String name;
        if (!(entity instanceof class_1657) || (name = ((class_1657) entity).method_7334().getName()) == null || name.isEmpty()) {
            return false;
        }
        return C.am(name);
    }

    private c() {
    }

    public static boolean b(class_2824 packet) {
        class_310 class_310VarMethod_1551;
        if (packet == null || (class_310VarMethod_1551 = class_310.method_1551()) == null || class_310VarMethod_1551.field_1687 == null) {
            return false;
        }
        class_1297 class_1297VarMethod_8469 = class_310VarMethod_1551.field_1687.method_8469(((zm) packet).getEntityId());
        if (!(class_1297VarMethod_8469 instanceof class_1657)) {
            return false;
        }
        boolean[] zArr = {false};
        packet.method_34209(new a(zArr));
        return zArr[0] && a(class_1297VarMethod_8469);
    }
}
