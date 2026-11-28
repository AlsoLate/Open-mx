package a.a.a.b.a.a.i;

import com.google.gson.JsonObject;
import net.minecraft.class_243;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.i.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/p.class */
class C0175p {
    public double b;
    public double c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f125a;
    public static boolean $skidonion$1543449862;

    public static C0175p b(JsonObject obj) {
        return new C0175p(obj.get((String) d((char) (-287309824))).getAsDouble(), obj.get((String) d((char) (-90177535))).getAsDouble(), obj.get((String) d((char) (-286130174))).getAsDouble());
    }

    public JsonObject c() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty((String) d((char) (-1854406656)), Double.valueOf(this.f125a));
        jsonObject.addProperty((String) d((char) 333185025), Double.valueOf(this.b));
        jsonObject.addProperty((String) d((char) (-1522466814)), Double.valueOf(this.c));
        return jsonObject;
    }

    public class_243 a() {
        return new class_243(this.f125a, this.b, this.c);
    }

    public C0175p(double x, double y, double z) {
        this.f125a = x;
        this.b = y;
        this.c = z;
    }

    static {
        ___.___(158, C0175p.class);
        ____.___158_40(C0175p.class);
    }

    private static native Object d(char c);
}
