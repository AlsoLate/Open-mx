package a.a.a.b.a.a.i;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.mx.addon.Addon;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.class_1657;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/x.class */
class x {
    public C0175p k;
    public String h;
    public static final String f = null;
    public Map r;
    public String g;
    public int i;
    public boolean q;
    public C0175p j;
    public float l;
    public boolean n;
    public static final String c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f127a = null;
    public boolean m;
    public String p;
    public static final String e = null;
    public static final int b = 0;
    public Map s;
    public boolean o;
    public static final String d = null;
    public static boolean $skidonion$1598971809;

    static {
        ___.___(212, x.class);
        ____.___212_00(x.class);
    }

    private static Map c() {
        try {
            if (K.Rv == null || Addon.r == null || !Addon.r.d() || Addon.r.l().isEmpty()) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : Addon.r.l().keySet()) {
                linkedHashMap.put(str, Boolean.valueOf(Addon.r.k(str)));
            }
            return linkedHashMap;
        } catch (Throwable th) {
            return null;
        }
    }

    public x(String name, String uuid, int worldId, C0175p pos, C0175p prevPos, float health) {
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = null;
        this.q = false;
        this.r = null;
        this.s = null;
        this.g = name;
        this.h = uuid;
        this.i = worldId;
        this.j = pos;
        this.k = prevPos;
        this.l = health;
    }

    public static x e(JsonObject obj) {
        x xVar = new x(obj.get((String) f((char) 1609236485)).getAsString(), obj.get((String) f((char) 334430214)).getAsString(), obj.get((String) f((char) 474284039)).getAsInt(), C0175p.b(obj.getAsJsonObject((String) f((char) 1012793352))), C0175p.b(obj.getAsJsonObject((String) f((char) 601620489))), obj.get((String) f((char) (-1825439734))).getAsFloat());
        xVar.m = obj.has((String) f((char) 1445986308)) && obj.get((String) f((char) (-869269500))).isJsonPrimitive() && obj.get((String) f((char) 1253965828)).getAsInt() == 1;
        xVar.n = obj.has((String) f((char) 644677632)) && obj.get((String) f((char) 88932352)).isJsonPrimitive();
        xVar.o = xVar.n && obj.get((String) f((char) 1418264576)).getAsBoolean();
        xVar.q = obj.has((String) f((char) 956760067)) && obj.get((String) f((char) (-855506941))).isJsonPrimitive();
        if (xVar.q) {
            String asString = obj.get((String) f((char) 550567939)).getAsString();
            xVar.p = asString == null ? (String) f((char) (-176095221)) : asString.trim();
        }
        if (obj.has((String) f((char) 157941762)) && obj.get((String) f((char) 1832714242)).isJsonObject()) {
            xVar.r = new LinkedHashMap();
            for (Map.Entry entry : obj.getAsJsonObject((String) f((char) (-1656422398))).entrySet()) {
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                    xVar.r.put((String) entry.getKey(), jsonElement.getAsString());
                }
            }
        }
        if (obj.has((String) f((char) 1962278913)) && obj.get((String) f((char) 785383425)).isJsonObject()) {
            xVar.s = new LinkedHashMap();
            for (Map.Entry entry2 : obj.getAsJsonObject((String) f((char) 1682636801)).entrySet()) {
                JsonElement jsonElement2 = (JsonElement) entry2.getValue();
                if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                    xVar.s.put((String) entry2.getKey(), Boolean.valueOf(jsonElement2.getAsBoolean()));
                }
            }
        }
        return xVar;
    }

    public x(class_1657 player) {
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = null;
        this.q = false;
        this.r = null;
        this.s = null;
        this.g = player.method_5477().getString();
        this.h = player.method_5667().toString();
        this.i = K.GA();
        this.j = new C0175p(player.method_23317(), player.method_23318(), player.method_23321());
        this.k = new C0175p(player.field_6014, player.field_6036, player.field_5969);
        this.l = player.method_6032() + player.method_6067();
        this.p = a(this.g);
        this.r = b();
        this.s = c();
    }

    private static String a(String name) {
        try {
            if (K.Rv == null || Addon.r == null || name == null || name.isEmpty() || !Addon.r.d()) {
                return null;
            }
            String strF = Addon.r.f(name);
            return strF == null ? (String) f((char) 1148583947) : strF;
        } catch (Throwable th) {
            return null;
        }
    }

    private static Map b() {
        try {
            if (K.Rv == null || Addon.r == null || !Addon.r.d() || K.Rv.RI.isEmpty()) {
                return null;
            }
            return new LinkedHashMap(K.Rv.RI);
        } catch (Throwable th) {
            return null;
        }
    }

    public JsonObject d() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty((String) f((char) 1638465541), this.g);
        jsonObject.addProperty((String) f((char) (-571932666)), this.h);
        jsonObject.addProperty((String) f((char) (-588316665)), Integer.valueOf(this.i));
        jsonObject.add((String) f((char) (-351076344)), this.j.c());
        jsonObject.add((String) f((char) 2139095049), this.k.c());
        jsonObject.addProperty((String) f((char) (-28770294)), Float.valueOf(this.l));
        jsonObject.addProperty((String) f((char) 2064187396), 1);
        jsonObject.addProperty((String) f((char) (-1332871168)), Boolean.valueOf(Addon.r != null && Addon.r.d()));
        if (this.p != null) {
            jsonObject.addProperty((String) f((char) 596508675), this.p);
        }
        if (this.r != null && !this.r.isEmpty()) {
            JsonObject jsonObject2 = new JsonObject();
            for (Map.Entry entry : this.r.entrySet()) {
                if (entry.getKey() != null && !((String) entry.getKey()).isEmpty()) {
                    jsonObject2.addProperty((String) entry.getKey(), (String) (entry.getValue() == null ? f((char) 667222027) : entry.getValue()));
                }
            }
            if (!jsonObject2.isEmpty()) {
                jsonObject.add((String) f((char) 1101070338), jsonObject2);
            }
        }
        if (this.s != null && !this.s.isEmpty()) {
            JsonObject jsonObject3 = new JsonObject();
            for (Map.Entry entry2 : this.s.entrySet()) {
                if (entry2.getKey() != null && !((String) entry2.getKey()).isEmpty()) {
                    jsonObject3.addProperty((String) entry2.getKey(), Boolean.valueOf(Boolean.TRUE.equals(entry2.getValue())));
                }
            }
            if (!jsonObject3.isEmpty()) {
                jsonObject.add((String) f((char) (-967245823)), jsonObject3);
            }
        }
        return jsonObject;
    }

    private static native Object f(char c2);
}
