package a.a.a.b.a.a.f;

import a.a.a.a.a.a.C0005b;
import a.a.a.b.a.a.h.aP;
import a.a.a.b.a.a.h.aU;
import dev.mx.addon.asm.accessors.sx;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.zw;
import net.minecraft.class_1268;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import skidonion.ZZovm.AbstractC0198c;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/l.class */
public class C0078l extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.d tC;
    public final a.a.a.b.a.b.b.f ts;
    public final a.a.a.b.a.b.b.f ty;
    public final a.a.a.b.a.b.b.f tp;
    public final a.a.a.b.a.b.b.f tz;
    public final a.a.a.b.a.b.b.f tq;
    public final a.a.a.b.a.b.b.f tA;
    public final a.a.a.b.a.b.b.f tB;
    public final a.a.a.b.a.b.b.f tt;
    public final a.a.a.b.a.b.b.f tl;
    public final a.a.a.b.a.b.b.f tr;
    public final a.a.a.b.a.b.b.f tn;
    public final a.a.a.b.a.b.b.d ti;
    public final a.a.a.b.a.b.b.f tv;
    public final a.a.a.b.a.b.b.f tx;
    public final a.a.a.b.a.b.b.f tD;
    public final a.a.a.b.a.b.b.f tu;
    public final a.a.a.b.a.b.b.f tk;
    public final a.a.a.b.a.b.b.f tm;
    public final a.a.a.b.a.b.b.f tw;
    public final a.a.a.b.a.b.b.f to;
    public final a.a.a.b.a.b.b.d tj;
    public static C0078l th;
    public static boolean $skidonion$1815999788;

    /* JADX INFO: renamed from: a.a.a.b.a.a.f.l$aD */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/l$aD.class */
    public interface aD extends a.a.a.a.a.a.M.y, skidonion.ZZovm.I.d {
        public static final long eb = 5261200207199408646L;
        public static final boolean ed = false;
        public static final short ee = 28062;
        public static final long ec = 3764144934699558387L;

        long dY(boolean z, long j, byte b);

        static float ea() {
            new a.a.a.c.a.C.m().lj(false, -7724216365419498755L);
            aU.aN.gv = a.a.a.a.b.a.x.q.jT;
            sx.v.ga(aP.d.md, skidonion.ZZovm.I.d.cV, a.a.a.a.a.a.S.K.mm, 0.6853240892544616d);
            C0074h.aV.ev(skidonion.ZZovm.D.J.ht, gb.v.bN, AbstractC0198c.InterfaceC0003c.cf, y.g.j, zw.F.dt);
            return 0.38303918f;
        }

        static boolean dZ(String str, long j, char c, boolean z, String str2) {
            return true;
        }
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (!this.ti.u() && Bh.method_1561().method_43336().getEquippedProgressMainHand() <= 1.0f) {
            Bh.method_1561().method_43336().setEquippedProgressMainHand(1.0f);
            Bh.method_1561().method_43336().setItemStackMainHand(Bh.field_1724.method_6047());
        }
        if (this.tj.u() || Bh.method_1561().method_43336().getEquippedProgressOffHand() > 1.0f) {
            return;
        }
        Bh.method_1561().method_43336().setEquippedProgressOffHand(1.0f);
        Bh.method_1561().method_43336().setItemStackOffHand(Bh.field_1724.method_6079());
    }

    public C0078l() {
        super((String) pA((char) (-755302400)), a.a.a.b.a.h.eH);
        this.ti = bA(new a.a.a.b.a.b.b.d((String) pA((char) 1278607361), true));
        this.tj = bA(new a.a.a.b.a.b.b.d((String) pA((char) (-1990328318)), true));
        this.tk = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-1450835965)), 1.0d, 0.10000000149011612d, 5.0d, 0.01d));
        this.tl = bz(new a.a.a.b.a.b.b.f((String) pA((char) 2028601348), 1.0d, 0.10000000149011612d, 5.0d, 0.01d));
        this.tm = bz(new a.a.a.b.a.b.b.f((String) pA((char) 163053573), 1.0d, 0.10000000149011612d, 5.0d, 0.01d));
        this.tn = bz(new a.a.a.b.a.b.b.f((String) pA((char) 1324941318), 0.0d, -3.0d, 3.0d, 0.01d));
        this.to = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-616038393)), 0.0d, -3.0d, 3.0d, 0.01d));
        this.tp = bz(new a.a.a.b.a.b.b.f((String) pA((char) 970981384), 0.0d, -3.0d, 3.0d, 0.01d));
        this.tq = bz(new a.a.a.b.a.b.b.f((String) pA((char) 885129225), 0.0d, -180.0d, 180.0d, 0.01d));
        this.tr = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-21430262)), 0.0d, -180.0d, 180.0d, 0.01d));
        this.ts = bz(new a.a.a.b.a.b.b.f((String) pA((char) 1217265675), 0.0d, -180.0d, 180.0d, 0.01d));
        this.tt = bz(new a.a.a.b.a.b.b.f((String) pA((char) 474742796), 1.0d, 0.10000000149011612d, 5.0d, 0.01d));
        this.tu = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-1093926899)), 1.0d, 0.10000000149011612d, 5.0d, 0.01d));
        this.tv = bz(new a.a.a.b.a.b.b.f((String) pA((char) 1927282702), 1.0d, 0.10000000149011612d, 5.0d, 0.01d));
        this.tw = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-1691418609)), 0.0d, -3.0d, 3.0d, 0.01d));
        this.tx = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-2011037680)), 0.0d, -3.0d, 3.0d, 0.01d));
        this.ty = bz(new a.a.a.b.a.b.b.f((String) pA((char) 1203044369), 0.0d, -3.0d, 3.0d, 0.01d));
        this.tz = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-1209008110)), 0.0d, -180.0d, 180.0d, 0.01d));
        this.tA = bz(new a.a.a.b.a.b.b.f((String) pA((char) 141426707), 0.0d, -180.0d, 180.0d, 0.01d));
        this.tB = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-312016876)), 0.0d, -180.0d, 180.0d, 0.01d));
        this.tC = bA(new a.a.a.b.a.b.b.d((String) pA((char) 1241841685), true));
        this.tD = bz(new a.a.a.b.a.b.b.f((String) pA((char) (-1370226666)), 6, 1, 50));
        aU((String) pA((char) (-1939406825)));
        th = this;
    }

    static {
        ___.___(161, C0078l.class);
        ____.___161_20(C0078l.class);
    }

    @a.a.a.a.a.b.b
    private void pz(C0005b event) {
        if (event.b() == class_1268.field_5808) {
            event.f().method_46416(this.tn.P(), this.to.P(), this.tp.P());
            event.f().method_22905(this.tk.P(), this.tl.P(), this.tm.P());
            event.f().method_22907(class_7833.field_40714.rotationDegrees(this.tq.P()));
            event.f().method_22907(class_7833.field_40716.rotationDegrees(this.tr.P()));
            event.f().method_22907(class_7833.field_40718.rotationDegrees(this.ts.P()));
            return;
        }
        event.f().method_46416(this.tw.P(), this.tx.P(), this.ty.P());
        event.f().method_22905(this.tt.P(), this.tu.P(), this.tv.P());
        event.f().method_22907(class_7833.field_40714.rotationDegrees(this.tz.P()));
        event.f().method_22907(class_7833.field_40716.rotationDegrees(this.tA.P()));
        event.f().method_22907(class_7833.field_40718.rotationDegrees(this.tB.P()));
    }

    private static native Object pA(char c);
}
