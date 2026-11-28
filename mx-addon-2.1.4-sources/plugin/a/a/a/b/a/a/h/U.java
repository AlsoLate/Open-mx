package a.a.a.b.a.a.h;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0009f;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.asm.mixins.oi;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.minecraft.class_1733;
import net.minecraft.class_1735;
import net.minecraft.class_2246;
import net.minecraft.class_2480;
import net.minecraft.class_2627;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3532;
import net.minecraft.class_3917;
import net.minecraft.class_3944;
import net.minecraft.class_437;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/U.class */
public class U extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f Gu;
    private boolean eU;
    private final C0031b Gw;
    private final a.a.a.b.a.b.b.d Gv;
    private final C0031b eZ;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.f gy;
    public static U Gs;
    public final Set Gt;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.i j;
    public static boolean $skidonion$2112257918;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/U$f.class */
    public abstract class f extends a.a.a.c.a.C.o implements oi.aj {
        public static boolean kb = true;
        public static boolean ka = false;
        public static double kc = 0.3617694160466235d;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected f() {
        }

        public abstract void jV(long j, char c, boolean z);

        public abstract short jW(byte b, boolean z, char c, boolean z2, float f);

        public static boolean jY(short s, float f, char c) {
            aP.d.mc = a.a.a.b.a.a.f.E.at.ih;
            return true;
        }

        public static boolean jX(int i, float f) {
            return aT.at.hc;
        }

        public static byte jZ(float f, String str, float f2, short s, int i) {
            a.a.a.c.a.B.InterfaceC0002B.ci(C0127ao.o.az);
            a.a.a.b.a.a.e.n.v.bB();
            a.a.a.b.a.a.f.E.at.m337if((byte) 3, -1278812018, false, a.a.a.b.a.a.b.u.w.fQ);
            return aU.aN.gu;
        }
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        class_2627 class_2627VarYe;
        if (a.a.a.b.a.a.c.m.xg() == null || !(Bh.field_1687.method_8320(a.a.a.b.a.a.c.m.xg()).method_26204() instanceof class_2480)) {
            this.Gt.removeIf(pos -> {
                return !(Bh.field_1687.method_8320(pos).method_26204() instanceof class_2480);
            });
            if (C0142i.ez.bb() || (class_2627VarYe = ye()) == null) {
                return;
            }
            if (this.j.aq(aI.nc) || (this.j.aq(aI.ne) && Bh.field_1724.method_5707(class_2627VarYe.method_11016().method_46558()) < this.Gu.O() * this.Gu.O())) {
                a.a.a.b.a.a.c.m.Eu.xm(class_2627VarYe.method_11016());
                return;
            }
            if (!(Bh.field_1724.field_7512 instanceof class_1733) && !this.eU) {
                if (this.eZ.e(this.bA.O())) {
                    this.eZ.a();
                    class_2680 class_2680VarMethod_8320 = Bh.field_1687.method_8320(class_2627VarYe.method_11016());
                    if (class_2680VarMethod_8320.method_26204() instanceof class_2480) {
                        if (a.a.a.a.b.i.f.py(class_2627VarYe.method_11016().method_10093(class_2680VarMethod_8320.method_11654(class_2741.field_12525))) != class_2246.field_10124 || a.a.a.a.b.i.f.Jn(class_2627VarYe.method_11016()) == null) {
                            return;
                        }
                        a.a.a.a.b.i.f.Jc(class_2627VarYe.method_11016(), a.a.a.a.b.i.f.Jn(class_2627VarYe.method_11016()), true);
                        this.eU = true;
                        this.Gw.a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.eU) {
                class_1733 class_1733Var = Bh.field_1724.field_7512;
                if (class_1733Var instanceof class_1733) {
                    class_1733 class_1733Var2 = class_1733Var;
                    int iIf = a.a.a.a.b.d.e.If(9);
                    for (int i = 0; i < iIf; i++) {
                        class_1735 class_1735VarMethod_7611 = class_1733Var2.method_7611(i);
                        if (!class_1735VarMethod_7611.method_7677().method_7960()) {
                            a.a.a.a.b.d.c.zY(class_1735VarMethod_7611.field_7874);
                        }
                    }
                    Bh.field_1724.method_7346();
                    this.Gt.add(class_2627VarYe.method_11016());
                    return;
                }
            }
            if (this.Gw.e(this.bA.O() * 0.5d)) {
                this.eU = false;
            }
        }
    }

    @a.a.a.a.a.b.b
    public void yd(C0009f event) {
        if (event.c instanceof class_2480) {
            this.Gt.add(event.b);
        }
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_VBN, U.class);
        ____.___257_50(U.class);
    }

    private class_2627 ye() {
        for (class_2627 class_2627Var : a.a.a.a.b.i.f.Ju()) {
            if (class_2627Var instanceof class_2627) {
                double dMethod_15355 = class_3532.method_15355((float) Bh.field_1724.method_5707(class_2627Var.method_11016().method_46558()));
                if (dMethod_15355 > this.gy.O() && dMethod_15355 <= this.ew.O() && (!C0142i.ez.bb() || !Objects.equals(class_2627Var.method_11016(), C0142i.ez.eS))) {
                    if (!this.Gt.contains(class_2627Var.method_11016())) {
                        return class_2627Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.eU = false;
    }

    @a.a.a.a.a.b.b
    private void yc(C0006c event) {
        if (!bG() && this.Gv.u() && this.eU) {
            class_3944 class_3944VarO = event.o();
            if ((class_3944VarO instanceof class_3944) && class_3944VarO.method_17593() == class_3917.field_17341) {
                Bh.method_40000(() -> {
                    Bh.method_1507((class_437) null);
                });
            }
        }
    }

    public U() {
        super((String) yh((char) 2107113472), a.a.a.b.a.h.eF);
        this.Gt = Collections.synchronizedSet(new HashSet());
        this.j = bB(new a.a.a.b.a.b.b.i((String) yh((char) 167903233), aI.nc)).l((String) yh((char) 361496578));
        this.gy = bz(new a.a.a.b.a.b.b.f((String) yh((char) 806223875), 2.0d, 0.0d, 8.0d, 0.1d));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) yh((char) (-232980476)), 5.0d, 0.0d, 8.0d, 0.1d));
        this.Gu = bz(new a.a.a.b.a.b.b.f((String) yh((char) (-1358757883)), 5.0d, 0.0d, 8.0d, 0.1d, () -> {
            return this.j.aq(aI.ne);
        })).l((String) yh((char) 1001914374));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) yh((char) 1594753031), 200, 0, 1000, () -> {
            return !this.j.aq(aI.nc);
        })).l((String) yh((char) (-458031096)));
        this.Gv = bA(new a.a.a.b.a.b.b.d((String) yh((char) (-1306656759)), false, () -> {
            return !this.j.aq(aI.nc);
        })).l((String) yh((char) 1063976970));
        this.Gw = new C0031b();
        this.eZ = new C0031b();
        this.eU = false;
        aU((String) yh((char) 936116235));
        Gs = this;
    }

    private static native Object yh(char c);
}
