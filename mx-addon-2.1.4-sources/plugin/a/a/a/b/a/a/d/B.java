package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.U;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_2670;
import net.minecraft.class_4587;
import net.minecraft.class_6373;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/B.class */
public class B extends a.a.a.b.a.b {
    final CopyOnWriteArrayList UZ;
    private final a.a.a.b.a.b.b.f Va;
    public static boolean $skidonion$314362318;

    static {
        ___.___(449, B.class);
        ____.___449_00(B.class);
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        ce();
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        ce();
    }

    private native void ce();

    public B() {
        super((String) a((char) 1468137472), a.a.a.b.a.h.eK);
        this.UZ = new CopyOnWriteArrayList();
        this.Va = bz(new a.a.a.b.a.b.b.f((String) a((char) (-40894463)), 500.0d, 0.0d, 5000.0d, 1.0d).X((String) a((char) 30736386)));
        aU((String) a((char) (-1006829565)));
    }

    @Override // a.a.a.b.a.b
    public void bt() {
        this.UZ.clear();
    }

    @a.a.a.a.a.b.b
    public void t(C0006c event) {
        if (bG()) {
            return;
        }
        if ((event.o() instanceof class_6373) || (event.o() instanceof class_2670)) {
            this.UZ.add(new t(this, event.o()));
            event.p();
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (bG()) {
            this.UZ.clear();
            return;
        }
        Iterator it = this.UZ.iterator();
        while (it.hasNext()) {
            ((t) it.next()).b();
        }
    }

    private static native Object a(char c);
}
