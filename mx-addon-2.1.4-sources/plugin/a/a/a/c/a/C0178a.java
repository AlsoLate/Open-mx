package a.a.a.c.a;

import java.nio.file.Files;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.c.a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/a.class */
public class C0178a extends a.a.a.c.a {
    private static final String c = null;
    public static final String[] b = null;
    public static boolean $skidonion$952036150;
    private final Map d = new ConcurrentHashMap();
    private final Set e = ConcurrentHashMap.newKeySet();

    public void j(String name) {
        if (name == null || name.isEmpty()) {
            return;
        }
        this.e.remove(name);
    }

    public boolean u(String name, String title, boolean hasAdminField, boolean admin) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        String strTrim = title == null ? (String) x((char) 802619392) : title.trim();
        String str = (String) this.d.get(name);
        boolean z = hasAdminField && v(name, admin);
        if (strTrim.isEmpty()) {
            return (str != null && this.d.remove(name) != null) || z;
        }
        if (strTrim.equals(str)) {
            return z;
        }
        this.d.put(name, strTrim);
        return true;
    }

    public boolean t(String name, String title, boolean admin) {
        return u(name, title, true, admin);
    }

    public void r(String name, String title, boolean hasAdminField, boolean admin) {
        o(name, title, hasAdminField, admin);
    }

    public boolean h(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (this.e.contains(name)) {
            return true;
        }
        return d() && f184a.field_1724 != null && name.equals(f184a.field_1724.method_5477().getString());
    }

    public String f(String name) {
        String str;
        if (name == null || name.isEmpty() || (str = (String) this.d.get(name)) == null || str.isEmpty()) {
            return null;
        }
        return str;
    }

    public void n(String name, String title, boolean admin) {
        o(name, title, true, admin);
    }

    public String g(String name) {
        String strF = f(name);
        if (strF == null) {
            return (String) x((char) (-2061697024));
        }
        return (h(name) ? (String) x((char) 1870135297) : (String) x((char) (-1041039358))) + "[" + strF + "]§r ";
    }

    public void q(String name, String title, boolean admin) {
        r(name, title, true, admin);
    }

    public void p(String name, String title) {
        r(name, title, false, false);
    }

    public void m(String name, String title) {
        if (name == null || name.isEmpty()) {
            return;
        }
        String strTrim = title == null ? (String) x((char) (-1120337920)) : title.trim();
        if (strTrim.isEmpty()) {
            this.d.remove(name);
        } else {
            this.d.put(name, strTrim);
        }
    }

    public C0178a() {
        a.a.a.a.b.k.a.b();
        w();
    }

    public boolean k(String name) {
        return name != null && this.e.contains(name);
    }

    public void o(String name, String title, boolean hasAdminField, boolean admin) {
        if (name == null || name.isEmpty()) {
            return;
        }
        String strTrim = title == null ? (String) x((char) 1746075648) : title.trim();
        if (strTrim.isEmpty()) {
            this.d.remove(name);
        } else {
            this.d.put(name, strTrim);
        }
        if (hasAdminField) {
            i(name, admin);
        }
    }

    public void i(String name, boolean admin) {
        if (name == null || name.isEmpty()) {
            return;
        }
        if (admin) {
            this.e.add(name);
        } else {
            this.e.remove(name);
        }
    }

    private void w() {
        try {
            Files.deleteIfExists(a((String) x((char) (-477888509))).toPath());
        } catch (Exception e) {
        }
    }

    public Map l() {
        return this.d;
    }

    private boolean v(String name, boolean admin) {
        return admin ? this.e.add(name) : this.e.remove(name);
    }

    public boolean s(String name, String title) {
        return u(name, title, false, false);
    }

    public boolean d() {
        return e(a.a.a.a.b.k.a.a());
    }

    static {
        ___.___(46, C0178a.class);
        ____.___46_200(C0178a.class);
    }

    public static native boolean e(String hwid);

    private static native Object x(char c2);
}
