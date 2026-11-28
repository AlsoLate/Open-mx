package a.a.a.b.a.a.b;

import a.a.a.a.b.a.C0031b;
import java.util.Objects;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/S.class */
class S {
    final String b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final class_1799 f75a;
    final /* synthetic */ C d;
    private final C0031b c = new C0031b();

    public boolean a(class_332 context) {
        if (this.c.d(this.d.Mr.O())) {
            return true;
        }
        C.BR(context, this.d.rZ.Q() - 8, this.d.sa.Q() + C.Mm, this.f75a);
        class_327 class_327Var = a.a.a.a.b.a.Bh.field_1772;
        int iQ = this.d.rZ.Q();
        int iQ2 = this.d.sa.Q() + C.Mm;
        Objects.requireNonNull(a.a.a.a.b.a.Bh.field_1772);
        context.method_51433(class_327Var, this.b, iQ, (iQ2 - 9) - 82, -1, true);
        C.Mm += this.d.Ms.Q();
        return false;
    }

    public S(final C this$0, class_1799 itemStack, String name) {
        this.d = this$0;
        this.f75a = itemStack;
        this.b = name;
    }
}
