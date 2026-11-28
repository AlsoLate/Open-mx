package a.a.a.b.a.a.h;

import net.minecraft.class_1309;
import net.minecraft.class_1657;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/v.class */
final class C0155v {
    final class_1309 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final class_1309 f119a;
    final C0144k d;
    final boolean c;

    private C0155v(D d, C0144k pap) {
        this.f119a = pap.f116a;
        this.b = pap.b;
        this.c = true;
        this.d = pap;
    }

    static {
        ___.___(151, C0155v.class);
        ____.___151_10(C0155v.class);
    }

    private C0155v(D d, class_1309 entity) {
        this.f119a = entity;
        this.c = entity instanceof class_1657;
        this.d = this.c ? new C0144k(d, (class_1657) entity) : null;
        this.b = this.c ? this.d.b : entity;
    }
}
