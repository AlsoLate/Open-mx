package a.a.a.b.a.a.b;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import it.unimi.dsi.fastutil.Pair;
import java.util.HashMap;
import net.minecraft.class_1268;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2886;
import net.minecraft.class_476;
import net.minecraft.class_7439;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/R.class */
public class R extends a.a.a.b.a.b {
    public static final HashMap Vt = null;
    public Pair Vq;
    public final a.a.a.b.a.b.b.d Vf;
    private final C0031b Vp;
    private final C0031b Vo;
    final a.a.a.b.a.b.b.h Vk;
    public final a.a.a.b.a.b.b.f Vh;
    public final a.a.a.b.a.b.b.f bA;
    public static boolean Vm;
    final String[] Vs;
    private final C0031b O;
    private boolean Vr;
    public final a.a.a.b.a.b.b.d Vi;
    public final a.a.a.b.a.b.b.d Vg;
    private boolean Vn;
    public final a.a.a.b.a.b.b.f Vj;
    public final a.a.a.b.a.b.b.d Vl;
    public static R Ve;
    public static boolean $skidonion$118359334;

    public native boolean IJ();

    @Override // a.a.a.b.a.b
    public void bs() {
        if (this.Vg.u()) {
            this.Vr = true;
            this.O.a();
        }
    }

    @a.a.a.a.a.b.b
    public void t(C0006c e) {
        if (bG()) {
            return;
        }
        class_7439 class_7439VarO = e.o();
        String string = null;
        if (class_7439VarO instanceof class_7439) {
            string = class_7439VarO.comp_763().getString();
            if (string.toLowerCase().contains((String) IK((char) 875429888))) {
                this.Vn = true;
            }
        }
        if (this.Vl.u() && Vm && string != null) {
            for (String str : Vt.keySet()) {
                if (string.contains(str)) {
                    for (String str2 : this.Vs) {
                        if (string.contains(str2 + "." + ((String) Vt.get(str)))) {
                            Bh.method_1562().method_45729(str2.toLowerCase());
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        Vm = false;
        this.Vn = false;
    }

    @Override // a.a.a.b.a.b
    public void bt() {
        Vm = false;
        this.Vn = false;
    }

    static {
        ___.___(451, R.class);
        ____.___451_60(R.class);
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        class_1707 class_1707VarMethod_17577;
        int i;
        class_1799 class_1799VarMethod_5438;
        if (this.Vr && this.O.d(this.Vh.O())) {
            Bh.method_1562().method_45730("login " + this.Vk.ab());
            this.Vr = false;
        }
        if (this.Vi.u() && !this.Vn && a.a.a.a.b.d.c.pv(class_1802.field_8251) != -1 && this.Vo.d(this.Vj.O())) {
            a.a.a.a.b.d.c.zU(a.a.a.a.b.d.c.pv(class_1802.field_8251));
            bI(id -> {
                return new class_2886(class_1268.field_5808, id, Addon.m.CM(), Addon.m.CO());
            });
            this.Vo.a();
        }
        if (bG()) {
            Vm = false;
            this.Vn = false;
            return;
        }
        if (this.Vi.u() && !this.Vn && (Bh.field_1755 instanceof class_476) && this.Vp.d(this.Vj.O()) && (class_1707VarMethod_17577 = Bh.field_1755.method_17577()) != null && Bh.field_1724.field_7512.method_34255().method_7960()) {
            int iMethod_5439 = class_1707VarMethod_17577.method_7629().method_5439();
            if (iMethod_5439 == 9) {
                i = 4;
            } else {
                i = iMethod_5439 == 5 ? 2 : -1;
            }
            int i2 = i;
            if (i2 != -1 && (class_1799VarMethod_5438 = class_1707VarMethod_17577.method_7629().method_5438(i2)) != null && class_1799VarMethod_5438.method_7909() == class_1802.field_8251) {
                Bh.field_1761.method_2906(class_1707VarMethod_17577.field_7763, i2, 0, class_1713.field_7790, Bh.field_1724);
                this.Vp.a();
            }
        }
        Vm = a.a.a.a.b.d.c.pv(class_1802.field_8251) != -1;
    }

    public R() {
        super((String) IK((char) 1145503745), a.a.a.b.a.h.eG);
        this.Vf = bA(new a.a.a.b.a.b.b.d((String) IK((char) (-415891454)), true));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) IK((char) 163184643), 5.0d, 0.0d, 20.0d, 0.1d).X((String) IK((char) (-642449404))));
        this.Vg = bA(new a.a.a.b.a.b.b.d((String) IK((char) (-289734651)), true));
        this.Vh = bz(new a.a.a.b.a.b.b.f((String) IK((char) (-769851386)), 3.0d, 0.0d, 10.0d, 0.1d).X((String) IK((char) (-528482300))));
        this.Vi = bA(new a.a.a.b.a.b.b.d((String) IK((char) 2109079559), true));
        this.Vj = bz(new a.a.a.b.a.b.b.f((String) IK((char) (-788987896)), 3.0d, 0.0d, 10.0d, 0.1d).X((String) IK((char) (-297664508))));
        this.Vk = bx(new a.a.a.b.a.b.b.h((String) IK((char) (-1433993207)), (String) IK((char) 1764884490)));
        this.Vl = bA(new a.a.a.b.a.b.b.d((String) IK((char) (-1969422325)), true));
        this.Vo = new C0031b();
        this.Vp = new C0031b();
        this.O = new C0031b();
        this.Vr = false;
        this.Vs = new String[]{(String) IK((char) 1237057548), (String) IK((char) (-1504116723)), (String) IK((char) (-667680754))};
        aU((String) IK((char) 1264451599));
        Ve = this;
        Addon.e.d(new C0041a(this));
    }

    private static native Object IK(char c);
}
