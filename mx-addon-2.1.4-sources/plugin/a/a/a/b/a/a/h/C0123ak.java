package a.a.a.b.a.a.h;

import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_238;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.h.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/ak.class */
public class C0123ak extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d My;
    private final a.a.a.b.a.b.b.d Mw;
    private final a.a.a.b.a.b.b.d Mx;
    private final a.a.a.b.a.b.b.d Mv;
    public boolean rb;
    public static C0123ak Mt;
    boolean Mz;
    private final a.a.a.b.a.b.b.d Mu;
    public final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.d Dv;
    private final a.a.a.b.a.b.b.d eH;
    public final a.a.a.b.a.b.b.d bI;
    private final a.a.a.b.a.b.b.f kb;
    public static boolean $skidonion$2033771066;

    public static native class_1297 ox(class_2824 packet);

    public native void BX();

    @Override // a.a.a.b.a.b
    public void bt() {
        if (this.j.aq(aR.oL) && this.eH.u()) {
            bl();
        }
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        if (!(a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) && this.j.aq(aR.oL)) {
            if (this.Mx.u() && Bh.field_1724.method_20448()) {
                bl();
                return;
            }
            if (a.a.a.a.b.d.a.V() && this.eH.u()) {
                bl();
                return;
            }
            if (this.My.u() && Bh.field_1724.field_6017 > 0.0f) {
                a.a.a.a.b.d.a.af(0.0d);
                a.a.a.a.b.d.a.ad(0.0d);
                a.a.a.a.b.d.a.ah(0.0d);
                this.Mz = false;
                return;
            }
            if (this.Mv.u() && !a.a.a.a.b.i.f.JF(Bh.field_1724, new class_238(a.a.a.a.b.d.b.zs(true).method_10086(2)))) {
                this.Mz = true;
                return;
            }
            if (Bh.field_1724.method_24828() && this.Dv.u()) {
                if (this.My.u() || this.Mz) {
                    BX();
                    this.Mz = false;
                }
            }
        }
    }

    static {
        ___.___(328, C0123ak.class);
        ____.___328_90(C0123ak.class);
    }

    public C0123ak() {
        super((String) Ca((char) (-2115108864)), a.a.a.b.a.h.eF);
        this.j = bB(new a.a.a.b.a.b.b.i((String) Ca((char) (-1667629055)), aR.oI));
        this.bI = bA(new a.a.a.b.a.b.b.d((String) Ca((char) 1276248066), true, () -> {
            return !this.j.aq(aR.oL);
        }));
        this.Mu = bA(new a.a.a.b.a.b.b.d((String) Ca((char) 1134428163), false, () -> {
            return this.j.aq(aR.oL);
        }));
        this.Mv = bA(new a.a.a.b.a.b.b.d((String) Ca((char) (-624164860)), true, () -> {
            return this.j.aq(aR.oL);
        }));
        this.Dv = bA(new a.a.a.b.a.b.b.d((String) Ca((char) (-214433787)), true, () -> {
            return this.j.aq(aR.oL);
        }).B());
        this.Mw = bA(new a.a.a.b.a.b.b.d((String) Ca((char) (-364642298)), true, () -> {
            return this.j.aq(aR.oL) && this.Dv.y();
        }));
        this.kb = bz(new a.a.a.b.a.b.b.f((String) Ca((char) (-1437270009)), 0.05d, 0.0d, 1.0d, 1.0E-10d, () -> {
            return this.j.aq(aR.oL) && this.Dv.y();
        }));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) Ca((char) (-1188954104)), true, () -> {
            return this.j.aq(aR.oL);
        }));
        this.Mx = bA(new a.a.a.b.a.b.b.d((String) Ca((char) (-1837629431)), true, () -> {
            return this.j.aq(aR.oL);
        }));
        this.My = bA(new a.a.a.b.a.b.b.d((String) Ca((char) (-1313079286)), false, () -> {
            return this.j.aq(aR.oL);
        }));
        this.Mz = false;
        this.rb = false;
        aU((String) Ca((char) (-409272309)));
        Mt = this;
    }

    public native void BY(class_1297 entity);

    @a.a.a.a.a.b.b
    public void C(a.a.a.a.a.a.Q event) {
        if (event.q() || this.rb) {
            return;
        }
        if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
            return;
        }
        if (this.j.aq(aR.oL)) {
            if (a.a.a.b.a.a.d.s.HJ || a.a.a.b.a.a.c.u.bP || a.a.a.b.a.a.d.z.Sc.bb() || !this.Mu.u() || !(event.o() instanceof class_2828)) {
                return;
            }
            event.o().setOnGround(false);
            return;
        }
        class_2824 class_2824VarO = event.o();
        if (class_2824VarO instanceof class_2824) {
            class_2824 class_2824Var = class_2824VarO;
            if (BZ(class_2824Var) == class_2824.class_5907.field_29172) {
                class_1297 class_1297VarOx = ox(class_2824Var);
                if (class_1297VarOx instanceof class_1511) {
                    return;
                }
                if ((this.bI.u() && !Bh.field_1724.method_24828() && !Bh.field_1724.method_31549().field_7479) || Bh.field_1724.method_5771() || Bh.field_1724.method_5799() || class_1297VarOx == null) {
                    return;
                }
                BY(class_1297VarOx);
            }
        }
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((aR) this.j.al()).name();
    }

    public static native class_2824.class_5907 BZ(class_2824 packet);

    @Override // a.a.a.b.a.b
    public void v() {
        if (a.a.a.b.a.a.d.r.FS.bb() && a.a.a.b.a.a.d.r.FS.FV.u()) {
            return;
        }
        this.Mz = true;
        if (this.j.aq(aR.oL)) {
            if (bG()) {
                if (this.eH.u()) {
                    bl();
                    return;
                }
                return;
            }
            if (a.a.a.a.b.d.a.V() && this.eH.u()) {
                bl();
                return;
            }
            if (this.Mx.u() && Bh.field_1724.method_20448()) {
                bl();
                return;
            }
            if (Bh.field_1724.method_24828() && this.Dv.u()) {
                if (!this.Mv.u() || a.a.a.a.b.i.f.JF(Bh.field_1724, new class_238(a.a.a.a.b.d.b.zs(true).method_10086(2)))) {
                    BX();
                }
            }
        }
    }

    private static native Object Ca(char c);
}
