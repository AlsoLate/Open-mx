package a.a.a.b.a.a.h;

import java.util.UUID;
import net.minecraft.class_238;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/B.class */
final class B extends Record {
    private final class_238 j;
    private final long k;
    private final UUID s;

    static {
        ___.___(168, B.class);
        ____.___168_00(B.class);
    }

    @Override // java.lang.Record
    public final native boolean equals(Object o);

    public native UUID t();

    public native long l();

    /* JADX INFO: Access modifiers changed from: private */
    B(UUID uuid, class_238 box, long capturedAt) {
        this.s = uuid;
        this.j = box;
        this.k = capturedAt;
    }

    @Override // java.lang.Record
    public final native String toString();

    @Override // java.lang.Record
    public final native int hashCode();

    public native class_238 k();
}
