package a.a.a.a.a.a;

import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/I.class */
public class I extends a.a.a.a.a.a {
    public class_1309 Q;
    private static final I P = new I();
    public float S;
    public float R;

    public static I Y(class_1309 shooter, float yaw, float pitch) {
        P.Q = shooter;
        P.S = yaw;
        P.R = pitch;
        P.r(false);
        return P;
    }

    private I() {
    }

    public final class_243 Z() {
        float f = this.R * 0.017453292f;
        float f2 = (-this.S) * 0.017453292f;
        float fMethod_15362 = class_3532.method_15362(f2);
        float fMethod_15374 = class_3532.method_15374(f2);
        float fMethod_15363 = class_3532.method_15362(f);
        return new class_243(fMethod_15374 * fMethod_15363, -class_3532.method_15374(f), fMethod_15362 * fMethod_15363);
    }
}
