package a.a.a.b.a.a.i;

import a.a.a.a.b.a.C0034e;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.i.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/j.class */
public class C0169j extends a.a.a.b.a.b {
    private final boolean lc = false;
    public final a.a.a.b.a.b.b.d gA;
    private Map la;
    public static C0169j kY;
    public final a.a.a.b.a.b.b.h eP;
    public final a.a.a.b.a.b.b.d kZ;
    private final List lb;
    public static boolean $skidonion$312717951;

    private void lu() {
        try {
            this.kZ.w(false);
            Addon.i.Z(this.eP.ab());
        } catch (Exception e) {
        } finally {
            lt(this.eP.ab());
        }
    }

    public boolean ly(class_1792 item) {
        return gk().containsValue(item);
    }

    public Map gk() {
        return this.la;
    }

    public boolean lw(class_1661 dummy, int fromId, class_1799 fromStack) {
        if (fromStack.method_7960() || !gk().containsValue(fromStack.method_7909())) {
            return false;
        }
        if (this.gA.u() && fromStack.method_7909() == class_1802.field_8833) {
            return false;
        }
        for (Map.Entry entry : gk().entrySet()) {
            if (lz((class_1792) entry.getValue(), fromStack.method_7909())) {
                int iIntValue = ((Integer) entry.getKey()).intValue();
                class_1799 class_1799VarMethod_5438 = dummy.method_5438(iIntValue);
                int iIf = a.a.a.a.b.d.e.If(iIntValue);
                if (!lz(class_1799VarMethod_5438.method_7909(), (class_1792) entry.getValue())) {
                    if (class_1799VarMethod_5438.method_7960()) {
                        a.a.a.a.b.d.c.zV(fromId, iIf);
                        dummy.method_5447(iIntValue, fromStack);
                        return true;
                    }
                    if (this.gA.u() && class_1799VarMethod_5438.method_7909() == class_1802.field_8833) {
                        return false;
                    }
                    if (gk().containsValue(class_1799VarMethod_5438.method_7909())) {
                        a.a.a.a.b.d.c.zV(fromId, iIf);
                        dummy.method_5447(iIntValue, fromStack);
                        return true;
                    }
                    a.a.a.a.b.d.c.zY(iIf);
                    dummy.method_5441(iIntValue);
                    return true;
                }
                if (class_1799VarMethod_5438.method_7947() < class_1799VarMethod_5438.method_7914()) {
                    a.a.a.a.b.d.c.zX(fromId);
                    dummy.method_7366(fromStack);
                    return true;
                }
                if (class_1799VarMethod_5438.method_7963() && class_1799VarMethod_5438.method_7919() > fromStack.method_7919()) {
                    if (this.gA.u() && (class_1799VarMethod_5438.method_7909() == class_1802.field_8833 || fromStack.method_7909() == class_1802.field_8833)) {
                        return false;
                    }
                    int iZZ = a.a.a.a.b.d.c.zZ();
                    if (iZZ != -1) {
                        a.a.a.a.b.d.c.zY(iIf);
                        a.a.a.a.b.d.c.zV(fromId, iIf);
                        dummy.method_5447(iIntValue, fromStack);
                        return true;
                    }
                    a.a.a.a.b.d.c.zV(iIf, a.a.a.a.b.d.e.If(iZZ));
                    a.a.a.a.b.d.c.zV(fromId, iIf);
                    dummy.method_5447(iIntValue, fromStack);
                    dummy.method_5447(iZZ, class_1799VarMethod_5438);
                    return true;
                }
            }
        }
        return false;
    }

    static {
        ___.___(101, C0169j.class);
        ____.___101_50(C0169j.class);
    }

    public boolean lz(class_1792 a2, class_1792 b) {
        return Objects.equals(a2 == null ? class_1802.field_8162 : a2, b == null ? class_1802.field_8162 : b);
    }

    public List lv() {
        return this.lb;
    }

    public boolean lx(class_1799 check, int index) {
        return lz(check.method_7909(), (class_1792) gk().get(Integer.valueOf(index)));
    }

    @Override // a.a.a.b.a.b
    public void bu() {
        super.bu();
        lt(this.eP.ab());
    }

    private void lt(String kit) {
        this.la = Addon.i.ab(kit);
        this.lb.clear();
        for (Map.Entry entry : this.la.entrySet()) {
            this.lb.add(new C0034e((Integer) entry.getKey(), (class_1792) entry.getValue()));
        }
    }

    public C0169j() {
        super((String) lB((char) (-1641938944)), a.a.a.b.a.h.eM);
        this.eP = bx(new a.a.a.b.a.b.b.h((String) lB((char) 1233256448), (String) lB((char) (-1141964799)))).af((old, kit) -> {
            lt(kit);
        });
        this.kZ = bA(new a.a.a.b.a.b.b.d((String) lB((char) 139526146), false)).C(this::lu);
        this.gA = bA(new a.a.a.b.a.b.b.d((String) lB((char) (-1544421373)), false)).l((String) lB((char) 2028929028));
        this.la = new HashMap();
        this.lb = new ArrayList();
        this.lc = false;
        kY = this;
    }

    private static native Object lB(char c);
}
