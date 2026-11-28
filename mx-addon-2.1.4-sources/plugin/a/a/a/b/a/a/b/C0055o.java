package a.a.a.b.a.a.b;

import a.a.a.a.a.a.C0023t;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import java.util.Objects;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/o.class */
public class C0055o extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.h rU;
    private final a.a.a.b.a.b.b.f rS;
    private final a.a.a.b.a.b.b.d rT;
    private final a.a.a.b.a.b.b.d rQ;
    private final C0031b oj;
    public static boolean rN;
    private final a.a.a.b.a.b.b.f od;
    private final a.a.a.b.a.b.b.d rP;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.d rR;
    private final a.a.a.b.a.b.b.d eH;
    private final a.a.a.b.a.b.b.d rO;
    private final a.a.a.b.a.b.b.f pg;
    public static boolean $skidonion$1030335405;

    @a.a.a.a.a.b.b
    public void oL(C0023t event) {
        if (this.rP.u() && event.b() == Bh.field_1724) {
            oM((String) oN((char) 170196992));
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.rR.u()) {
            int iYV = a.a.a.a.b.d.c.yV(class_1802.field_8288);
            if (iYV <= this.rS.O() && a.a.a.a.b.d.b.zq(Bh.field_1724) < this.pg.O()) {
                oM("You have too few totems (" + iYV + ").");
                return;
            }
        }
        if (this.rQ.u()) {
            for (class_1799 class_1799Var : Bh.field_1724.method_31548().field_7548) {
                if (!class_1799Var.method_7960() && a.a.a.a.b.d.b.zo(class_1799Var) < 5) {
                    oM((String) oN((char) 504496129));
                    return;
                }
            }
        }
    }

    private native void oM(String reason);

    @Override // a.a.a.b.a.b
    public void bt() {
        if (this.eH.u()) {
            bl();
        }
    }

    static {
        ___.___(150, C0055o.class);
        ____.___150_60(C0055o.class);
    }

    @Override // a.a.a.b.a.b
    public void v() {
        if (this.rO.u()) {
            oM((String) oN((char) (-381288446)));
        }
    }

    public C0055o() {
        super((String) oN((char) (-573243389)), a.a.a.b.a.h.eG);
        this.j = bB(new a.a.a.b.a.b.b.i((String) oN((char) 1914241028), EnumC0056p.gh)).l((String) oN((char) (-1954021371)));
        this.rO = bA(new a.a.a.b.a.b.b.d((String) oN((char) (-1573060602)), false));
        this.rP = bA(new a.a.a.b.a.b.b.d((String) oN((char) (-956039161)), true));
        this.rQ = bA(new a.a.a.b.a.b.b.d((String) oN((char) (-1509556216)), true));
        this.rR = bA(new a.a.a.b.a.b.b.d((String) oN((char) 475529225), true).B());
        String str = (String) oN((char) (-168296438));
        a.a.a.b.a.b.b.d dVar = this.rR;
        Objects.requireNonNull(dVar);
        this.rS = bz(new a.a.a.b.a.b.b.f(str, 2.0d, 0.0d, 20.0d, 1.0d, dVar::y));
        this.pg = bz(new a.a.a.b.a.b.b.f((String) oN((char) 2019229707), 36, 0, 36)).l((String) oN((char) (-2088370164)));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) oN((char) (-620756979)), true));
        this.rT = bA(new a.a.a.b.a.b.b.d((String) oN((char) 1705836558), false));
        this.rU = bx(new a.a.a.b.a.b.b.h((String) oN((char) 121962511), (String) oN((char) (-489553904)), () -> {
            return this.j.aq(EnumC0056p.gi);
        }).l((String) oN((char) (-1438056431))));
        this.od = bz(new a.a.a.b.a.b.b.f((String) oN((char) 1662976018), 1000.0d, 100.0d, 5000.0d, 1.0d, () -> {
            return this.j.aq(EnumC0056p.gh);
        }).l((String) oN((char) (-305463277))));
        this.oj = new C0031b();
        aU((String) oN((char) 272957460));
    }

    private static native Object oN(char c);
}
