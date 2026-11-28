package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0025v;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/a.class */
public class C0112a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f109a = false;
    final /* synthetic */ C0153t b;

    @a.a.a.a.a.b.b
    public void a(C0025v event) {
        if (a.a.a.b.a.b.bG()) {
            return;
        }
        if (this.b.ek.aq(a.a.a.b.a.b.a.c.oe) && event.s()) {
            return;
        }
        if (this.b.ek.aq(a.a.a.b.a.b.a.c.of) && event.t()) {
            return;
        }
        if (!this.b.ou.p()) {
            this.f109a = false;
            return;
        }
        if (this.f109a) {
            return;
        }
        this.f109a = true;
        this.b.cO = null;
        this.b.cg = 0;
        class_2338 class_2338VarZs = a.a.a.a.b.d.b.zs(true);
        if (this.b.cl() == -1) {
            return;
        }
        if (this.b.fn.u() || a.a.a.a.b.a.Bh.field_1724.method_24828()) {
            class_2248 class_2248VarPy = a.a.a.a.b.i.f.py(class_2338VarZs.method_10084());
            if (class_2248VarPy == class_2246.field_10540 || class_2248VarPy == class_2246.field_9987) {
                this.b.mX(class_2338VarZs.method_10086(2));
            } else {
                this.b.gN(class_2338VarZs.method_10086(2));
            }
        }
    }

    static {
        ___.___(15, C0112a.class);
        ____.___15_10(C0112a.class);
    }

    public C0112a(final C0153t this$0) {
        this.b = this$0;
    }
}
