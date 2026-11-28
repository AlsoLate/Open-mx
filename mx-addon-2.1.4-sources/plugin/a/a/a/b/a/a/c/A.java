package a.a.a.b.a.a.c;

import a.a.a.a.a.a.S;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0030a;
import java.awt.event.KeyEvent;
import java.util.Objects;
import net.minecraft.class_1113;
import net.minecraft.class_1536;
import net.minecraft.class_2338;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/A.class */
public class A extends a.a.a.b.a.b {
    private boolean Wx;
    private final a.a.a.b.a.b.b.d Wr;
    private final a.a.a.b.a.b.b.d eG;
    private final a.a.a.b.a.b.b.f Wu;
    private int WC;
    private final a.a.a.b.a.b.b.f Wt;
    private int Wz;
    private int WA;
    private final a.a.a.b.a.b.b.f Ws;
    private int Wy;
    private final a.a.a.b.a.b.b.d Wv;
    private final a.a.a.b.a.b.b.d Wq;
    private final a.a.a.b.a.b.b.f Ww;
    private boolean WB;
    public static boolean $skidonion$1519557716;

    @Override // a.a.a.b.a.b
    public void v() {
        this.Wx = false;
        this.WB = false;
        this.WC = 0;
    }

    public native void JX();

    @a.a.a.a.a.b.b
    private void JZ(KeyEvent event) {
        if (Bh.field_1690.field_1904.method_1434()) {
            this.Wx = false;
        }
    }

    public native void JY();

    @a.a.a.a.a.b.b
    private void zi(S event) {
        if (!bG() && this.Wq.u()) {
            class_1113 class_1113Var = event.ad;
            class_1536 class_1536Var = Bh.field_1724.field_7513;
            if (class_1536Var != null && class_1113Var.method_4775().method_12832().equals((String) Ka((char) (-425197568)))) {
                if (!this.Wv.u() || C0030a.n(class_1536Var.method_23317(), class_1536Var.method_23318(), class_1536Var.method_23321(), class_1113Var.method_4784(), class_1113Var.method_4779(), class_1113Var.method_4778()) <= this.Ww.O()) {
                    this.Wx = true;
                    this.Wy = this.Wt.Q();
                    this.Wz = 0;
                }
            }
        }
    }

    public static native int xC(class_2338 pos);

    static {
        ___.___(462, A.class);
        ____.___462_60(A.class);
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        JY();
        JX();
    }

    public A() {
        super((String) Ka((char) (-1421279231)), a.a.a.b.a.h.eJ);
        this.eG = bA(new a.a.a.b.a.b.b.d((String) Ka((char) (-1193803774)), true));
        this.Wq = bA(new a.a.a.b.a.b.b.d((String) Ka((char) 733478915), true).B());
        String str = (String) Ka((char) (-1842806780));
        a.a.a.b.a.b.b.d dVar = this.Wq;
        Objects.requireNonNull(dVar);
        this.Wr = bA(new a.a.a.b.a.b.b.d(str, true, dVar::y));
        String str2 = (String) Ka((char) 1967980549);
        a.a.a.b.a.b.b.d dVar2 = this.Wq;
        Objects.requireNonNull(dVar2);
        this.Ws = bz(new a.a.a.b.a.b.b.f(str2, 10, 0, 60, dVar2::y));
        String str3 = (String) Ka((char) 185401350);
        a.a.a.b.a.b.b.d dVar3 = this.Wq;
        Objects.requireNonNull(dVar3);
        this.Wt = bz(new a.a.a.b.a.b.b.f(str3, 6, 0, 60, dVar3::y));
        String str4 = (String) Ka((char) 172490759);
        a.a.a.b.a.b.b.d dVar4 = this.Wq;
        Objects.requireNonNull(dVar4);
        this.Wu = bz(new a.a.a.b.a.b.b.f(str4, 14, 0, 60, dVar4::y));
        String str5 = (String) Ka((char) 1684078600);
        a.a.a.b.a.b.b.d dVar5 = this.Wq;
        Objects.requireNonNull(dVar5);
        this.Wv = bA(new a.a.a.b.a.b.b.d(str5, false, dVar5::y));
        String str6 = (String) Ka((char) (-2125266935));
        a.a.a.b.a.b.b.d dVar6 = this.Wq;
        Objects.requireNonNull(dVar6);
        this.Ww = bz(new a.a.a.b.a.b.b.f(str6, 10, 0, 60, dVar6::y));
        aU((String) Ka((char) 1084817418));
    }

    private static native Object Ka(char c);
}
