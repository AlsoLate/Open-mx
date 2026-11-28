package a.a.a.b.a.a.d;

import a.a.a.a.a.a.D;
import a.a.a.a.a.a.Q;
import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.C0031b;
import java.util.Objects;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/h.class */
public class h extends a.a.a.b.a.b {
    private final C0031b gq;
    private final a.a.a.b.a.b.b.f gk;
    public static h gi;
    public final a.a.a.b.a.b.b.f gn;
    private float gv;
    public final a.a.a.b.a.b.b.d gm;
    private int gs;
    private int gt;
    private final a.a.a.b.a.b.b.f gl;
    public boolean gr;
    private final C0031b go;
    private final a.a.a.b.a.b.b.d gj;
    private final C0031b gp;
    private float gu;
    public static boolean $skidonion$1297663056;

    @a.a.a.a.a.b.b(c = -999)
    public void gY(D event) {
        if (a.a.a.a.b.d.a.V() && this.gj.u()) {
            if (this.gr) {
                this.gu = class_3532.method_15393(event.b() + C0030a.e(-2.0f, 2.0f));
                this.gv = C0030a.a(event.d() + C0030a.e(-2.0f, 2.0f), -90.0f, 90.0f);
            }
            event.c(this.gu);
            event.e(this.gv);
        }
    }

    public h() {
        super((String) gZ((char) (-2024603648)), a.a.a.b.a.h.eK);
        this.gj = bA(new a.a.a.b.a.b.b.d((String) gZ((char) (-1339031551)), true).B());
        String str = (String) gZ((char) 394723330);
        a.a.a.b.a.b.b.d dVar = this.gj;
        Objects.requireNonNull(dVar);
        this.gk = bz(new a.a.a.b.a.b.b.f(str, 15, 1, 50, dVar::y));
        String str2 = (String) gZ((char) (-1468858365));
        a.a.a.b.a.b.b.d dVar2 = this.gj;
        Objects.requireNonNull(dVar2);
        this.gl = bz(new a.a.a.b.a.b.b.f(str2, 15, 1, 50, dVar2::y));
        this.gm = bA(new a.a.a.b.a.b.b.d((String) gZ((char) 602341380), true).B());
        String str3 = (String) gZ((char) (-1910898683));
        a.a.a.b.a.b.b.d dVar3 = this.gm;
        Objects.requireNonNull(dVar3);
        this.gn = bz(new a.a.a.b.a.b.b.f(str3, 20, 0, 40, dVar3::y).X((String) gZ((char) 1923809286)));
        this.go = new C0031b();
        this.gp = new C0031b();
        this.gq = new C0031b();
        this.gr = true;
        aU((String) gZ((char) 1132855303));
        gi = this;
    }

    static {
        ___.___(64, h.class);
        ____.___64_20(h.class);
    }

    @a.a.a.a.a.b.b
    public void C(Q event) {
        class_2828 class_2828VarO = event.o();
        if (class_2828VarO instanceof class_2828) {
            class_2828 class_2828Var = class_2828VarO;
            if (class_2828Var.method_36171()) {
                this.gq.a();
            }
            if (class_2828Var.method_36172()) {
                this.gp.a();
            }
            this.go.a();
            if ((class_2828Var instanceof class_2828.class_2829) && !this.gr) {
                this.gt++;
                if (this.gt >= this.gl.O()) {
                    this.gt = 0;
                    this.gr = true;
                    return;
                }
                return;
            }
            if ((class_2828Var instanceof class_2828.class_2830) && this.gr) {
                this.gs++;
                if (this.gs >= this.gk.O()) {
                    this.gs = 0;
                    this.gr = false;
                }
            }
        }
    }

    private static native Object gZ(char c);
}
