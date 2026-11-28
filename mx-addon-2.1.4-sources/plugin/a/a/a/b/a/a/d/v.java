package a.a.a.b.a.a.d;

import a.a.a.a.a.a.Q;
import a.a.a.a.b.a.C0031b;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2815;
import net.minecraft.class_408;
import net.minecraft.class_433;
import net.minecraft.class_437;
import net.minecraft.class_490;
import org.jetbrains.annotations.NotNull;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/v.class */
public class v extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f bA;
    private final C0031b KB;
    private final a.a.a.b.a.b.b.d KA;
    public static v Kz;
    class_437 KC;
    public static boolean $skidonion$245300248;

    public native class_1799 AH(int slot);

    static {
        ___.___(316, v.class);
        ____.___316_10(v.class);
    }

    public native int Ad(Predicate predicate);

    public native int pv(@NotNull class_1792 item);

    private static /* synthetic */ boolean AD(class_1792 item, class_1799 itemStack) {
        return itemStack.method_7909() == item;
    }

    public native int zZ();

    public native boolean AF();

    public v() {
        super((String) AI((char) 572325888), a.a.a.b.a.h.eK);
        this.KA = bA(new a.a.a.b.a.b.b.d((String) AI((char) 654245889), false)).l((String) AI((char) 900333570));
        String str = (String) AI((char) (-1112997885));
        a.a.a.b.a.b.b.d dVar = this.KA;
        Objects.requireNonNull(dVar);
        this.bA = bz(new a.a.a.b.a.b.b.f(str, 100.0d, 0.0d, 200.0d, 1.0d, dVar::y)).l((String) AI((char) 1423572996));
        this.KB = new C0031b();
        this.KC = null;
        aU((String) AI((char) 359071749));
        Kz = this;
    }

    @Override // a.a.a.b.a.b
    public void am() {
        if (Bh.field_1755 != null && !(Bh.field_1755 instanceof class_433) && !(Bh.field_1755 instanceof class_408) && !(Bh.field_1755 instanceof a.a.a.b.c.i)) {
            this.KC = Bh.field_1755;
        }
        if (Bh.field_1755 == null && !(this.KC instanceof class_490)) {
            this.KC = new class_490(Bh.field_1724);
            Bh.method_1507(this.KC);
            Bh.field_1755.method_25419();
        }
        if (this.KA.u() && this.KB.e(this.bA.O()) && !(this.KC instanceof class_490)) {
            this.KB.a();
            class_437 class_437Var = this.KC;
            class_437Var.method_25419();
            this.KC = new class_490(Bh.field_1724);
            Bh.method_1507(this.KC);
            Bh.method_1507(class_437Var);
        }
    }

    public native List AG();

    @a.a.a.a.a.b.b
    public void C(Q event) {
        if ((this.KC instanceof class_490) && (event.o() instanceof class_2815)) {
            event.p();
        }
    }

    private static native Object AI(char c);
}
