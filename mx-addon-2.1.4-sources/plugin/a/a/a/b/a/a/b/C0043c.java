package a.a.a.b.a.a.b;

import dev.mx.addon.Addon;
import java.util.Objects;
import net.minecraft.class_1657;
import net.minecraft.class_3966;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/c.class */
public class C0043c extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d f;
    public static C0043c e;
    private final a.a.a.b.a.b.b.h h;
    private final a.a.a.b.a.b.b.h g;
    public static boolean $skidonion$1492275616;

    static {
        ___.___(10, C0043c.class);
        ____.___10_00(C0043c.class);
    }

    private native boolean w(String playerName);

    private native void x(String playerName, boolean added);

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            bl();
            return;
        }
        class_3966 class_3966Var = Bh.field_1765;
        if (class_3966Var instanceof class_3966) {
            class_1657 class_1657VarMethod_17782 = class_3966Var.method_17782();
            if (class_1657VarMethod_17782 instanceof class_1657) {
                class_1657 class_1657Var = class_1657VarMethod_17782;
                String name = class_1657Var.method_7334().getName();
                boolean z = name != null && w(name);
                Addon.p.av(class_1657Var);
                boolean z2 = name != null && w(name);
                if (z != z2) {
                    x(name, z2);
                }
            }
        }
        bl();
    }

    public C0043c() {
        super((String) z((char) 1007616001), a.a.a.b.a.h.eG);
        this.f = bA(new a.a.a.b.a.b.b.d((String) z((char) 1741422594), false)).l((String) z((char) 1124597763));
        String str = (String) z((char) (-2083913724));
        String str2 = (String) z((char) (-1808138235));
        a.a.a.b.a.b.b.d dVar = this.f;
        Objects.requireNonNull(dVar);
        this.g = bx(new a.a.a.b.a.b.b.h(str, str2, dVar::u)).l((String) z((char) (-232718330)));
        String str3 = (String) z((char) 1358168071);
        String str4 = (String) z((char) (-764674040));
        a.a.a.b.a.b.b.d dVar2 = this.f;
        Objects.requireNonNull(dVar2);
        this.h = bx(new a.a.a.b.a.b.b.h(str3, str4, dVar2::u)).l((String) z((char) (-376111095)));
        aU((String) z((char) (-1897988086)));
        e = this;
    }

    private static native Object z(char c);
}
