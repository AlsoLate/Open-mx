package a.a.a.b.a.a.f;

import a.a.a.a.b.a.C0031b;
import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1299;
import net.minecraft.class_1495;
import net.minecraft.class_2824;
import net.minecraft.class_4587;
import net.minecraft.class_9334;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/c.class */
public class C0069c extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.f ew;
    public static C0069c ev;
    private class_1495 ey;
    private final Map ex;
    public static boolean $skidonion$1615891572;

    static {
        ___.___(52, C0069c.class);
        ____.___52_10(C0069c.class);
    }

    public C0069c() {
        super((String) fY((char) 1565261824), a.a.a.b.a.h.eH);
        this.ew = bz(new a.a.a.b.a.b.b.f((String) fY((char) (-346750975)), 50.0d, 0.0d, 1000.0d, 1.0d));
        this.ex = new HashMap();
        aU((String) fY((char) (-279183358)));
        ev = this;
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.ey = null;
        this.ex.clear();
    }

    @a.a.a.a.a.b.b
    private void fS(a.a.a.a.a.a.Q event) {
        class_2824 class_2824VarO = event.o();
        if (class_2824VarO instanceof class_2824) {
            class_2824 class_2824Var = class_2824VarO;
            if (class_2824Var.field_12871 == class_2824.field_29170 || Bh.field_1724.method_6047().method_57824(class_9334.field_50075) == null) {
                return;
            }
            try {
                class_1495 class_1495VarMethod_8469 = Bh.field_1687.method_8469(class_2824Var.field_12870);
                if (class_1495VarMethod_8469 != null && (class_1495VarMethod_8469 instanceof class_1495)) {
                    class_1495 class_1495Var = class_1495VarMethod_8469;
                    if (!class_1495Var.method_6109() && class_1495Var.method_6727() && class_1495Var.method_5805() && this.ex.containsKey(class_1495Var.method_5667()) && !this.ex.entrySet().stream().anyMatch(x -> {
                        return ((UUID) x.getKey()).equals(class_1495VarMethod_8469.method_5667()) && x.getValue() != null;
                    })) {
                        if (this.ey != null && !this.ex.containsKey(this.ey.method_5667())) {
                            this.ey = null;
                        }
                        if (this.ey == class_1495Var) {
                            return;
                        }
                        if (this.ey == null) {
                            this.ey = class_1495Var;
                            return;
                        }
                        this.ex.put(class_1495Var.method_5667(), new C0031b());
                        this.ex.put(this.ey.method_5667(), new C0031b());
                        this.ey = null;
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        String str;
        Color color;
        if (bG()) {
            return;
        }
        List<class_1495> listMethod_18023 = Bh.field_1687.method_18023(class_1299.field_6067, Bh.field_1724.method_5829().method_1014(this.ew.O() / 2.0d), e -> {
            return !e.method_6109() && e.method_5805() && e.method_6727();
        });
        for (class_1495 class_1495Var : listMethod_18023) {
            if (!this.ex.containsKey(class_1495Var.method_5667())) {
                this.ex.put(class_1495Var.method_5667(), null);
            }
        }
        this.ex.keySet().removeIf(x -> {
            return listMethod_18023.stream().noneMatch(y -> {
                return y.method_5667().equals(x);
            });
        });
        for (class_1495 class_1495Var2 : listMethod_18023) {
            C0031b c0031b = (C0031b) this.ex.get(class_1495Var2.method_5667());
            if (c0031b == null || c0031b.d(305.0d)) {
                this.ex.put(class_1495Var2.method_5667(), null);
                str = (String) fY((char) (-1619656701));
                color = Color.green;
            } else {
                str = (305 - (c0031b.b() / 1000)) + "s";
                color = Color.WHITE;
            }
            a.a.a.a.b.b.o.Di(str, class_1495Var2.method_19538().method_1031(0.0d, 1.5d, 0.0d), color);
        }
    }

    public boolean fT(class_1495 entity) {
        return (!this.ex.containsKey(entity.method_5667()) || this.ex.get(entity.method_5667()) == null || ((C0031b) this.ex.get(entity.method_5667())).d(305.0d)) ? false : true;
    }

    private static native Object fY(char c);
}
