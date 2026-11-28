package a.a.a.b.a.a.h;

import net.minecraft.class_2338;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/G.class */
class G {
    final float b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final class_2338 f105a;
    final boolean d;
    final float c;

    G(class_2338 pos, float damage, float selfDamage, boolean needBasePlace) {
        this.f105a = pos;
        this.b = damage;
        this.c = selfDamage;
        this.d = needBasePlace;
    }

    static {
        ___.___(189, G.class);
        ____.___189_10(G.class);
    }

    G(class_2338 pos, float damage, float selfDamage) {
        this(pos, damage, selfDamage, false);
    }
}
