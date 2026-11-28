package a.a.a.b.a.a.h;

import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2596;
import net.minecraft.class_2886;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/aG.class */
public class aG extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d bI;
    private final a.a.a.b.a.b.b.d EF;
    public static aG Td;
    private final a.a.a.b.a.b.b.d bK;
    private boolean bP;
    private final a.a.a.b.a.b.b.f bA;
    private final C0031b bO;
    boolean Tf;
    public final a.a.a.b.a.b.b.d Te;
    public final a.a.a.b.a.b.b.d eH;
    public final a.a.a.b.a.b.b.i Pn;
    public final a.a.a.b.a.b.b.d HM;
    private final a.a.a.b.a.b.b.d bG;
    int Tg;
    public static boolean $skidonion$2110600873;

    @Override // a.a.a.b.a.b
    public void v() {
        this.Tf = !this.HM.u() || this.EF.u();
        if (bG()) {
            bl();
        } else {
            this.Tg = a.a.a.a.b.d.c.yV(class_1802.field_8287);
        }
    }

    public native boolean HC();

    private static /* synthetic */ class_2596 HE(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return String.valueOf(this.Tg);
    }

    @a.a.a.a.a.b.b(c = -200)
    public native void HB(a.a.a.a.a.a.W event);

    static {
        ___.___(414, aG.class);
        ____.___414_50(aG.class);
    }

    private static /* synthetic */ class_2596 HD(int id) {
        return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
    }

    public native void HA();

    public native boolean bN();

    @Override // a.a.a.b.a.b
    public void z() {
        this.bP = false;
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        this.bP = HC();
        if (!this.bK.u() || a.a.a.a.b.d.b.zk()) {
            if (this.Tf && bN() && this.bO.h(((long) this.bA.Q()) * 20) && (!this.bI.u() || Bh.field_1724.method_24828())) {
                this.Tg = a.a.a.a.b.d.c.yV(class_1802.field_8287) - 1;
                if (this.HM.u() && this.EF.u()) {
                    Addon.m.Cn(Addon.m.MU, 88.0f);
                }
                HA();
                if (this.HM.u() && this.EF.u()) {
                    Addon.m.Ck();
                }
            }
            if (!this.eH.u() || bN()) {
                return;
            }
            bl();
        }
    }

    public aG() {
        super((String) HF((char) 1284898816), a.a.a.b.a.h.eF);
        this.HM = bA(new a.a.a.b.a.b.b.d((String) HF((char) (-2084044799)), true).B());
        String str = (String) HF((char) 228589570);
        a.a.a.b.a.b.b.d dVar = this.HM;
        Objects.requireNonNull(dVar);
        this.EF = bA(new a.a.a.b.a.b.b.d(str, false, dVar::y));
        this.Te = bA(new a.a.a.b.a.b.b.d((String) HF((char) 1262813187), true));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) HF((char) (-1009451004)), 3, 0, 5));
        this.bK = bA(new a.a.a.b.a.b.b.d((String) HF((char) (-395247611)), true));
        this.Pn = bB(new a.a.a.b.a.b.b.i((String) HF((char) 1867186182), a.a.a.b.a.b.a.a.ax));
        this.bG = bA(new a.a.a.b.a.b.b.d((String) HF((char) 244776967), true));
        this.bI = bA(new a.a.a.b.a.b.b.d((String) HF((char) (-756416504)), true));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) HF((char) 423034889), true));
        this.bO = new C0031b();
        this.Tf = false;
        this.Tg = 0;
        this.bP = false;
        aU((String) HF((char) (-26279926)));
        Td = this;
    }

    private static native Object HF(char c);
}
