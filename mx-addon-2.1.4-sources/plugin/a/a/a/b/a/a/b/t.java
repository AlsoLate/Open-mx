package a.a.a.b.a.a.b;

import a.a.a.a.b.a.C0031b;
import java.awt.Color;
import net.minecraft.class_2338;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/t.class */
final class t extends Record {
    private final class_2338 m;
    private final String l;
    private final C0031b h;
    private final Color n;

    @Override // java.lang.Record
    public final native boolean equals(Object o);

    @Override // java.lang.Record
    public final native int hashCode();

    public native Color o();

    public native class_2338 n();

    public native String m();

    public native C0031b i();

    static {
        ___.___(227, t.class);
        ____.___227_60(t.class);
    }

    @Override // java.lang.Record
    public final native String toString();

    /* JADX INFO: Access modifiers changed from: private */
    t(String name, class_2338 pos, Color color, C0031b timer) {
        this.l = name;
        this.m = pos;
        this.n = color;
        this.h = timer;
    }
}
