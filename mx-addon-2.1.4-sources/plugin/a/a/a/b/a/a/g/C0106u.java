package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0022s;
import io.netty.util.internal.ConcurrentSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/u.class */
public class C0106u extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.f pr;
    public class_243 pN;
    public final a.a.a.b.a.b.b.d pu;
    public final a.a.a.b.a.b.b.f pA;
    public final AtomicInteger pM;
    public final a.a.a.b.a.b.b.f pJ;
    public final a.a.a.b.a.b.b.f pw;
    public final a.a.a.b.a.b.b.f pC;
    public final a.a.a.b.a.b.b.d pE;
    public final a.a.a.b.a.b.b.d pv;
    public int pO;
    public final a.a.a.b.a.b.b.i j;
    public final a.a.a.b.a.b.b.d pD;
    public final a.a.a.b.a.b.b.i G;
    public final a.a.a.b.a.b.b.d pG;
    public float pQ;
    public boolean pP;
    public final a.a.a.b.a.b.b.d jI;
    public final a.a.a.b.a.b.b.d pH;
    public final a.a.a.b.a.b.b.d pF;
    public int pR;
    public final a.a.a.b.a.b.b.f py;
    public final a.a.a.b.a.b.b.f pz;
    public static C0106u pq;
    public final Set pL;
    public final a.a.a.b.a.b.b.d pt;
    public final a.a.a.b.a.b.b.f px;
    public final Map pK;
    public final a.a.a.b.a.b.b.d pI;
    public final a.a.a.b.a.b.b.f pB;
    public final a.a.a.b.a.b.b.i ps;
    public static boolean $skidonion$1778653196;

    @a.a.a.a.a.b.b
    public native void ip(a.a.a.a.a.a.V event);

    @a.a.a.a.a.b.b
    public native void im(C0006c event);

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((ac) this.j.al()).toString();
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        this.pK.entrySet().removeIf(entry -> {
            return System.currentTimeMillis() - ((G) entry.getValue()).a() > TimeUnit.SECONDS.toMillis(30L);
        });
    }

    public native void nK(class_243 vec);

    public C0106u() {
        super((String) nN((char) (-601620480)), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) nN((char) 1951465473), ac.me));
        this.pr = bz(new a.a.a.b.a.b.b.f((String) nN((char) (-942145534)), 1.0d, 0.0d, 10.0d));
        this.ps = bB(new a.a.a.b.a.b.b.i((String) nN((char) (-1551761405)), EnumC0093h.ar));
        this.G = bB(new a.a.a.b.a.b.b.i((String) nN((char) (-877133820)), EnumC0087b.s));
        this.pt = bA(new a.a.a.b.a.b.b.d((String) nN((char) (-154533883)), true));
        this.jI = bA(new a.a.a.b.a.b.b.d((String) nN((char) (-985726970)), false));
        this.pu = bA(new a.a.a.b.a.b.b.d((String) nN((char) 311099399), false));
        this.pv = bA(new a.a.a.b.a.b.b.d((String) nN((char) 595263496), false));
        this.pw = bz(new a.a.a.b.a.b.b.f((String) nN((char) (-1775501303)), 1337, 0, 1337));
        this.px = bz(new a.a.a.b.a.b.b.f((String) nN((char) (-1193541622)), 1, 0, 10));
        this.py = bz(new a.a.a.b.a.b.b.f((String) nN((char) 477757451), 1, 0, 10));
        this.pz = bz(new a.a.a.b.a.b.b.f((String) nN((char) (-1495007220)), 0.0d, -256.0d, 256.0d));
        this.pA = bz(new a.a.a.b.a.b.b.f((String) nN((char) (-906559475)), 1.0d, 0.0d, 2.0d));
        this.pB = bz(new a.a.a.b.a.b.b.f((String) nN((char) (-1961426930)), 1.0d, 0.0d, 2.0d));
        this.pC = bz(new a.a.a.b.a.b.b.f((String) nN((char) (-30146545)), 1.0d, 0.0d, 2.0d));
        this.pD = bA(new a.a.a.b.a.b.b.d((String) nN((char) 50331664), false));
        this.pE = bA(new a.a.a.b.a.b.b.d((String) nN((char) 1383858193), false));
        this.pF = bA(new a.a.a.b.a.b.b.d((String) nN((char) (-1207959534)), false));
        this.pG = bA(new a.a.a.b.a.b.b.d((String) nN((char) (-2038628333)), false));
        this.pH = bA(new a.a.a.b.a.b.b.d((String) nN((char) 2060910612), false));
        this.pI = bA(new a.a.a.b.a.b.b.d((String) nN((char) 405209109), true));
        this.pJ = bz(new a.a.a.b.a.b.b.f((String) nN((char) 305594390), 3, 0, 10));
        this.pK = new ConcurrentHashMap();
        this.pL = new ConcurrentSet();
        this.pM = new AtomicInteger();
        this.pR = 0;
        aU((String) nN((char) 1189871639));
        pq = this;
    }

    public native boolean nI(int amount);

    static {
        ___.___(134, C0106u.class);
        ____.___134_70(C0106u.class);
    }

    public native void nJ(double x, double y, double z, boolean confirm);

    @a.a.a.a.a.b.b
    public void la(a.a.a.a.a.a.Q event) {
        class_2828 class_2828VarO = event.o();
        if (class_2828VarO instanceof class_2828) {
            class_2828 class_2828Var = class_2828VarO;
            if (this.j.al() == ac.mh || this.pL.remove(event.o())) {
                return;
            }
            if ((!(class_2828Var instanceof class_2828.class_2831) || this.jI.u()) && this.pu.u()) {
                event.r(true);
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        nG();
        if (Bh.field_1724 == null) {
            bl();
        }
    }

    public native void nL(class_2596 packet);

    public native void nG();

    @Override // a.a.a.b.a.b
    public void bs() {
        bl();
        nG();
    }

    @a.a.a.a.a.b.b
    public native void nF(C0022s event);

    public native boolean nH();

    private static native Object nN(char c);
}
