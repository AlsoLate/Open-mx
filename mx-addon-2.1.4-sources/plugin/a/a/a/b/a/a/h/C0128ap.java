package a.a.a.b.a.a.h;

import net.minecraft.class_2338;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/ap.class */
final class C0128ap extends Record {
    private final class_2338 C;
    private final class_2338 m;
    private final float E;
    private final C0155v D;

    @Override // java.lang.Record
    public final native boolean equals(Object o);

    @Override // java.lang.Record
    public final native int hashCode();

    public native C0155v J();

    public native class_2338 I();

    public native class_2338 n();

    public native float K();

    static {
        ___.___(342, C0128ap.class);
        ____.___342_60(C0128ap.class);
    }

    @Override // java.lang.Record
    public final native String toString();

    private C0128ap(class_2338 pos, class_2338 basePos, C0155v pap, float damage) {
        this.m = pos;
        this.C = basePos;
        this.D = pap;
        this.E = damage;
    }
}
