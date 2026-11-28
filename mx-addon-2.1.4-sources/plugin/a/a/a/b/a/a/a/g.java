package a.a.a.b.a.a.a;

import a.a.a.a.a.a.B;
import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0015l;
import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.ab;
import a.a.a.b.a.a.h.C0123ak;
import dev.mx.addon.asm.accessors.yd;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2743;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/a/g.class */
public class g extends a.a.a.b.a.b {
    public boolean rb;
    private final a.a.a.b.a.b.b.d qZ;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f fE;
    private final a.a.a.b.a.b.b.i ek;
    private final a.a.a.b.a.b.b.f qW;
    private final a.a.a.b.a.b.b.d qV;
    public final a.a.a.b.a.b.b.d qT;
    private final a.a.a.b.a.b.b.d bH;
    private class_2824 ra;
    public final a.a.a.b.a.b.b.f qY;
    boolean eb;
    private final a.a.a.b.a.b.b.d cH;
    private final a.a.a.b.a.b.b.d qU;
    private final a.a.a.b.a.b.b.d qX;
    private final a.a.a.b.a.b.b.d bI;
    private final a.a.a.b.a.b.b.f er;
    public static g qS;
    public static boolean $skidonion$225445637;

    private native boolean oB(C0015l event);

    @a.a.a.a.a.b.b(c = 200)
    public void C(Q event) {
        if (Bh.field_1724 == null || Bh.field_1687 == null || this.rb) {
            return;
        }
        if ((this.j.aq(d.al) || this.j.aq(d.am)) && ((this.ek.aq(a.a.a.b.a.b.a.c.oe) || this.ek.aq(a.a.a.b.a.b.a.c.od)) && oB(event))) {
            class_2824 class_2824VarO = event.o();
            if (class_2824VarO instanceof class_2824) {
                class_2824 class_2824Var = class_2824VarO;
                if (!this.qX.u()) {
                    oC();
                } else if (class_2824Var != this.ra) {
                    this.ra = class_2824Var;
                    event.p();
                }
            }
        }
        if (this.j.aq(d.an) && (event.o() instanceof class_2828)) {
            event.o().setOnGround(false);
        }
        if (!this.qT.u() || event.q() || oE() == -1 || this.eb) {
            return;
        }
        class_2824 class_2824VarO2 = event.o();
        if (class_2824VarO2 instanceof class_2824) {
            class_2824 class_2824Var2 = class_2824VarO2;
            class_2824 class_2824VarMethod_34206 = class_2824Var2;
            if (C0123ak.BZ(class_2824Var2) == class_2824.class_5907.field_29172) {
                if (this.qV.u() && (C0123ak.ox(class_2824VarMethod_34206) instanceof class_1511)) {
                    return;
                }
                if (this.qU.u()) {
                    class_1297 class_1297VarMethod_8469 = Bh.field_1687.method_8469(class_2824VarMethod_34206.field_12870);
                    if (class_1297VarMethod_8469 == null) {
                        return;
                    } else {
                        class_2824VarMethod_34206 = class_2824.method_34206(class_1297VarMethod_8469, Bh.field_1724.method_5715());
                    }
                }
                this.ra = class_2824VarMethod_34206;
                this.eb = true;
                oD();
                this.eb = false;
                event.p();
            }
        }
    }

    @a.a.a.a.a.b.b(c = -100)
    private void oz(B event) {
        if (this.ra == null || !this.qX.u()) {
            return;
        }
        switch (k.f73a[((a.a.a.b.a.b.a.c) this.ek.al()).ordinal()]) {
            case 1:
                oC();
                Bh.method_1562().method_52787(this.ra);
                break;
            case 2:
                Bh.method_1562().method_52787(this.ra);
                oC();
                break;
            case 3:
                oC();
                Bh.method_1562().method_52787(this.ra);
                oC();
                break;
        }
        this.ra = null;
    }

    private native int oE();

    @a.a.a.a.a.b.b(c = 200)
    public void oA(ab event) {
        if (Bh.field_1724 == null || Bh.field_1687 == null || this.rb) {
            return;
        }
        if (this.j.aq(d.al) || this.j.aq(d.am)) {
            if ((this.ek.aq(a.a.a.b.a.b.a.c.of) || this.ek.aq(a.a.a.b.a.b.a.c.od)) && oB(event)) {
                class_2824 class_2824VarO = event.o();
                if (class_2824VarO instanceof class_2824) {
                    class_2824 class_2824Var = class_2824VarO;
                    if (!this.qX.u()) {
                        oC();
                    } else if (class_2824Var != this.ra) {
                        this.ra = class_2824Var;
                        event.p();
                    }
                }
            }
        }
    }

    private /* synthetic */ boolean oG(class_1799 stack) {
        if (stack.method_7909() != class_1802.field_49814) {
            return false;
        }
        if (this.qU.u()) {
            return class_1890.method_57532(stack).method_57534().contains(Bh.field_1687.method_30349().method_30530(class_1893.field_50158.method_58273()).method_40264(class_1893.field_50158).get());
        }
        return true;
    }

    private native void ci(int slot);

    public g() {
        super((String) oH((char) 476250112), a.a.a.b.a.h.eL);
        this.j = bB(new a.a.a.b.a.b.b.i((String) oH((char) (-2009661439)), d.al));
        this.qT = bA(new a.a.a.b.a.b.b.d((String) oH((char) (-90177534)), false)).l((String) oH((char) 978649091)).B();
        String str = (String) oH((char) 1881931780);
        a.a.a.b.a.b.b.d dVar = this.qT;
        Objects.requireNonNull(dVar);
        this.qU = bA(new a.a.a.b.a.b.b.d(str, false, dVar::y)).l((String) oH((char) 1219952645));
        String str2 = (String) oH((char) (-2058944506));
        a.a.a.b.a.b.b.d dVar2 = this.qT;
        Objects.requireNonNull(dVar2);
        this.qV = bA(new a.a.a.b.a.b.b.d(str2, true, dVar2::y));
        String str3 = (String) oH((char) 303038471);
        a.a.a.b.a.b.b.d dVar3 = this.qT;
        Objects.requireNonNull(dVar3);
        this.cH = bA(new a.a.a.b.a.b.b.d(str3, false, dVar3::y));
        this.bI = bA(new a.a.a.b.a.b.b.d((String) oH((char) (-251985912)), true, () -> {
            return this.j.aq(d.al) || this.j.aq(d.am);
        }));
        this.qW = bz(new a.a.a.b.a.b.b.f((String) oH((char) 1195442185), 2.36d, 1.0d, 2.0d, -1.0d, () -> {
            return this.j.aq(d.am);
        })).l((String) oH((char) (-695140342)));
        this.er = bz(new a.a.a.b.a.b.b.f((String) oH((char) (-1531314165)), 0.5d, 0.1d, 1.0d, -1.0d, () -> {
            return this.j.aq(d.am);
        })).l((String) oH((char) 756875276));
        this.bH = bA(new a.a.a.b.a.b.b.d((String) oH((char) 1399783437), false, () -> {
            return this.j.aq(d.am);
        })).l((String) oH((char) (-1751056370)));
        this.qX = bA(new a.a.a.b.a.b.b.d((String) oH((char) 1200881679), false, () -> {
            return this.j.aq(d.am) || this.j.aq(d.al);
        })).l((String) oH((char) (-2064449520)));
        this.ek = bB(new a.a.a.b.a.b.b.i((String) oH((char) (-839385071)), a.a.a.b.a.b.a.c.oe, () -> {
            return this.j.aq(d.am) || this.j.aq(d.al);
        })).l((String) oH((char) (-749862894)));
        this.fE = bz(new a.a.a.b.a.b.b.f((String) oH((char) 1166671891), 25.0d, 0.0d, 2000.0d, 0.1d, () -> {
            return this.j.aq(d.al) || this.j.aq(d.am);
        }));
        this.qY = bz(new a.a.a.b.a.b.b.f((String) oH((char) (-1781530604)), 0.0d, 0.0d, 2.0d, 0.01d)).l((String) oH((char) (-362610667))).X((String) oH((char) 978518038));
        this.qZ = bA(new a.a.a.b.a.b.b.d((String) oH((char) 259653655), true)).l((String) oH((char) (-1071710184)));
        this.eb = false;
        this.ra = null;
        this.rb = false;
        aU((String) oH((char) 667877401));
        qS = this;
    }

    private native void oC();

    private native void oF(double offset);

    @a.a.a.a.a.b.b
    private void t(C0006c event) {
        if (!this.qZ.u() || bG()) {
            return;
        }
        yd ydVarO = event.o();
        if (ydVarO instanceof class_2743) {
            yd ydVar = (class_2743) ydVarO;
            if (ydVar.method_11818() == Bh.field_1724.method_5628()) {
                ydVar.setY((int) (Bh.field_1724.method_18798().method_10214() / 8000.0d));
            }
        }
    }

    private native void oD();

    public static native class_1297 ox(class_2824 packet);

    static {
        ___.___(143, g.class);
        ____.___143_200(g.class);
    }

    public static native j oy(class_2824 packet);

    private static native Object oH(char c);
}
