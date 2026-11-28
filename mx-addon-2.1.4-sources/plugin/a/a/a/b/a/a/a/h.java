package a.a.a.b.a.a.a;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/h.class */
final class h {
    int j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f72a;
    final int b;
    final int c;
    final long d;
    final float e;
    final AtomicInteger f = new AtomicInteger();
    final AtomicInteger g = new AtomicInteger();
    final AtomicLong h = new AtomicLong(-1);
    final AtomicLong i = new AtomicLong(-1);

    h(int sequence, int targetId, int attackerId, long sentAt, float targetHealthBefore) {
        this.f72a = sequence;
        this.b = targetId;
        this.c = attackerId;
        this.d = sentAt;
        this.e = targetHealthBefore;
    }

    static {
        ___.___(148, h.class);
        ____.___148_10(h.class);
    }
}
