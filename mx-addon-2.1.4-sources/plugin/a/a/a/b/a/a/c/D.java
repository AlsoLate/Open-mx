package a.a.a.b.a.a.c;

import a.a.a.a.a.a.C0012i;
import net.minecraft.class_4587;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/D.class */
public class D extends a.a.a.b.a.b {
    private float ah;
    private float ai;
    private float ag;
    public static D Xe;
    private float aj;
    public static boolean $skidonion$1457747048;

    static {
        ___.___(471, D.class);
        ____.___471_00(D.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        this.ai = this.ag;
        this.aj = this.ah;
    }

    public native float Q();

    public D() {
        super((String) a((char) (-1148715008)), a.a.a.b.a.h.eJ);
        aU((String) a((char) 1299644417));
        Xe = this;
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            bl();
            return;
        }
        this.ah = Bh.field_1724.method_36455();
        this.ag = Bh.field_1724.method_36454();
        this.aj = this.ah;
        this.ai = this.ag;
    }

    @a.a.a.a.a.b.b
    public void nl(C0012i event) {
        this.ag += ((float) event.k()) * 0.15f;
        this.ah += ((float) event.l()) * 0.15f;
        event.p();
    }

    public native float R();

    private static native Object a(char c);
}
