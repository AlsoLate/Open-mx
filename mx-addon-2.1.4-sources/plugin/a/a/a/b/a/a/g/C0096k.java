package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0007d;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import net.minecraft.class_1297;
import net.minecraft.class_1690;
import net.minecraft.class_238;
import net.minecraft.class_241;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/k.class */
public class C0096k extends a.a.a.b.a.b {
    private int hn;
    private double hj;
    private final a.a.a.b.a.b.b.f ha;
    private boolean hp;
    private int hm;
    public final a.a.a.b.a.b.b.f gT;
    private final a.a.a.b.a.b.b.d gX;
    private double ho;
    private final a.a.a.b.a.b.b.f gY;
    private final a.a.a.b.a.b.b.d hc;
    public final a.a.a.b.a.b.b.f gU;
    private final a.a.a.b.a.b.b.d gR;
    private int hl;
    public final a.a.a.b.a.b.b.f gV;
    private final a.a.a.b.a.b.b.d hg;
    private final a.a.a.b.a.b.b.d gW;
    private final a.a.a.b.a.b.b.f he;
    private final a.a.a.b.a.b.b.d hb;
    private final a.a.a.b.a.b.b.d Z;
    private final a.a.a.b.a.b.b.d gS;
    private final C0031b hh;
    public final a.a.a.b.a.b.b.f gQ;
    public static C0096k gP;
    private final a.a.a.b.a.b.b.f hf;
    private final a.a.a.b.a.b.b.d gZ;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f hd;
    private final C0031b dV;
    private boolean hi;
    private double hk;
    public static boolean $skidonion$229688840;

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        if (this.j.aq(D.gy) && a.a.a.a.b.d.a.V()) {
            int i = 0;
            class_238 class_238VarMethod_5829 = this.gR.u() ? Bh.field_1724.method_5829() : Bh.field_1724.method_5829().method_1014(1.0d);
            for (class_1297 class_1297Var : Addon.x.tl()) {
                class_238 class_238VarMethod_58210 = class_1297Var.method_5829();
                if (this.gS.u() && Bh.field_1724.method_24828() && (class_1297Var instanceof class_1690) && class_238VarMethod_5829.method_994(class_238VarMethod_58210.method_1014(this.gT.O()))) {
                    double radians = Math.toRadians(aj.Ku(Bh.field_1724.method_36454()));
                    double dO = this.gU.O();
                    Bh.field_1724.method_18800((-Math.sin(radians)) * dO, this.gV.O(), Math.cos(radians) * dO);
                    return;
                } else if (class_238VarMethod_5829.method_994(class_238VarMethod_58210) && io(class_1297Var)) {
                    i++;
                }
            }
            double radians2 = Math.toRadians(aj.Ku(Bh.field_1724.method_36454()));
            double dO2 = this.gQ.O() * ((double) i);
            Bh.field_1724.method_5762((-Math.sin(radians2)) * dO2, 0.0d, Math.cos(radians2) * dO2);
        }
    }

    public native void ir();

    public native class_241 iq(float speed);

    public C0096k() {
        super((String) is((char) (-1833238528)), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) is((char) (-645398527)), D.gw));
        this.gQ = bz(new a.a.a.b.a.b.b.f((String) is((char) 559284226), 0.08d, 0.0d, 0.08d, 0.01d, () -> {
            return this.j.aq(D.gy);
        }));
        this.gR = bA(new a.a.a.b.a.b.b.d((String) is((char) (-1665728509)), true, () -> {
            return this.j.aq(D.gy);
        }));
        this.gS = bA(new a.a.a.b.a.b.b.d((String) is((char) 695205892), true, () -> {
            return this.j.aq(D.gy);
        }));
        this.gT = bz(new a.a.a.b.a.b.b.f((String) is((char) 1354891269), 0.2d, 0.0d, 1.0d, 0.01d, () -> {
            return this.j.aq(D.gy);
        }));
        this.gU = bz(new a.a.a.b.a.b.b.f((String) is((char) 518127622), 0.2d, -2.0d, 2.0d, 0.01d, () -> {
            return this.j.aq(D.gy);
        }));
        this.gV = bz(new a.a.a.b.a.b.b.f((String) is((char) (-685375481)), 0.2d, 0.0d, 2.0d, 0.01d, () -> {
            return this.j.aq(D.gy);
        }));
        this.gW = bA(new a.a.a.b.a.b.b.d((String) is((char) (-1191641080)), false, () -> {
            return !this.j.aq(D.gy);
        }));
        this.gX = bA(new a.a.a.b.a.b.b.d((String) is((char) 1804468233), false, () -> {
            return !this.j.aq(D.gy);
        }));
        this.Z = bA(new a.a.a.b.a.b.b.d((String) is((char) (-1453785078)), false, () -> {
            return !this.j.aq(D.gy);
        }));
        this.gY = bz(new a.a.a.b.a.b.b.f((String) is((char) 1499070475), 500.0d, 0.0d, 1000.0d, 1.0d, () -> {
            return !this.j.aq(D.gy);
        }));
        this.gZ = bA(new a.a.a.b.a.b.b.d((String) is((char) (-931528692)), true, () -> {
            return this.j.aq(D.gw);
        }));
        this.ha = bz(new a.a.a.b.a.b.b.f((String) is((char) 400162816), 0.2873d, 0.0d, 1.0d, 1.0E-4d, () -> {
            return this.j.aq(D.gw);
        }));
        this.hb = bA(new a.a.a.b.a.b.b.d((String) is((char) (-563478515)), false, () -> {
            return this.j.aq(D.gw);
        }));
        this.hc = bA(new a.a.a.b.a.b.b.d((String) is((char) 1843265550), true, () -> {
            return this.j.aq(D.gw);
        }));
        this.hd = bz(new a.a.a.b.a.b.b.f((String) is((char) 1298071567), 1.0d, 0.0d, 5.0d, 0.01d, () -> {
            return this.j.aq(D.gw);
        }));
        this.he = bz(new a.a.a.b.a.b.b.f((String) is((char) 668598288), 1.0d, 0.0d, 5.0d, 0.01d, () -> {
            return this.j.aq(D.gw);
        }));
        this.hf = bz(new a.a.a.b.a.b.b.f((String) is((char) 297664529), 1000.0d, 0.0d, 5000.0d, 1.0d, () -> {
            return this.j.aq(D.gw);
        }));
        this.hg = bA(new a.a.a.b.a.b.b.d((String) is((char) 1693777938), false, () -> {
            return this.j.aq(D.gw);
        }));
        this.hh = new C0031b();
        this.dV = new C0031b();
        this.hm = 4;
        aU((String) is((char) 2135949331));
        gP = this;
    }

    private native boolean io(class_1297 entity);

    static {
        ___.___(75, C0096k.class);
        ____.___75_190(C0096k.class);
    }

    @a.a.a.a.a.b.b
    public native void ip(a.a.a.a.a.a.V event);

    @a.a.a.a.a.b.b(c = 100)
    public native void im(C0006c event);

    @a.a.a.a.a.b.b
    public void in(C0007d event) {
        if (bG()) {
            return;
        }
        double dMethod_23317 = Bh.field_1724.method_23317() - Bh.field_1724.field_6014;
        double dMethod_23321 = Bh.field_1724.method_23321() - Bh.field_1724.field_5969;
        this.hk = Math.sqrt((dMethod_23317 * dMethod_23317) + (dMethod_23321 * dMethod_23321));
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (Bh.field_1724 != null) {
            this.hj = a.a.a.a.b.d.a.ai(false);
            this.hk = a.a.a.a.b.d.a.Y();
        }
        this.hn = 4;
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((D) this.j.al()).name();
    }

    private static native Object is(char c);
}
