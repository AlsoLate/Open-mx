package a.a.a.a.a.a;

import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_4587;

/* JADX INFO: renamed from: a.a.a.a.a.a.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/b.class */
public class C0005b extends a.a.a.a.a.a {
    private class_4587 f;
    private class_1799 c;
    private float d;
    private class_1268 b;
    private float e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0005b f18a = new C0005b();

    public class_1799 c() {
        return this.c;
    }

    public float d() {
        return this.d;
    }

    public class_4587 f() {
        return this.f;
    }

    private C0005b() {
    }

    public static C0005b a(class_1268 hand, class_1799 item, float equipProgress, float tickDelta, class_4587 stack) {
        f18a.b = hand;
        f18a.c = item;
        f18a.d = equipProgress;
        f18a.e = tickDelta;
        f18a.f = stack;
        return f18a;
    }

    public class_1268 b() {
        return this.b;
    }

    public float e() {
        return this.e;
    }
}
