package a.a.a.b.a.a.h;

import net.minecraft.class_238;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/o.class */
final class C0148o extends Record {
    private final class_238 j;
    private final long k;
    private final int i;

    static {
        ___.___(78, C0148o.class);
        ____.___78_00(C0148o.class);
    }

    @Override // java.lang.Record
    public final native boolean equals(Object o);

    public native int j();

    public native long l();

    /* JADX INFO: Access modifiers changed from: private */
    C0148o(int entityId, class_238 box, long capturedAt) {
        this.i = entityId;
        this.j = box;
        this.k = capturedAt;
    }

    @Override // java.lang.Record
    public final native String toString();

    @Override // java.lang.Record
    public final native int hashCode();

    public native class_238 k();
}
