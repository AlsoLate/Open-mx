package a.a.a.c.a;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0023t;
import a.a.a.a.a.a.M;
import dev.mx.addon.Addon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2663;
import net.minecraft.class_742;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/n.class */
public class n implements a.a.a.a.b.a {
    public final HashMap sG = new HashMap();
    private final List sH = new ArrayList();

    public int pe(class_1657 player) {
        return pd(player.method_5477().getString());
    }

    public int pd(String s) {
        return ((Integer) this.sG.getOrDefault(s, 0)).intValue();
    }

    public void pf(class_1657 player) {
        this.sG.remove(player.method_5477().getString());
    }

    @a.a.a.a.a.b.b
    public void t(C0006c event) {
        if (a.a.a.b.a.b.bG()) {
            return;
        }
        class_2663 class_2663VarO = event.o();
        if (class_2663VarO instanceof class_2663) {
            class_2663 class_2663Var = class_2663VarO;
            if (class_2663Var.method_11470() == 35) {
                class_1297 class_1297VarMethod_11469 = class_2663Var.method_11469(Bh.field_1687);
                if (class_1297VarMethod_11469 instanceof class_1657) {
                    pg((class_1657) class_1297VarMethod_11469);
                }
            }
        }
    }

    public void am() {
        if (a.a.a.b.a.b.bG()) {
            return;
        }
        for (class_742 class_742Var : Addon.x.tm()) {
            if (class_742Var == null || !class_742Var.method_29504()) {
                this.sH.remove(class_742Var);
            } else if (!this.sH.contains(class_742Var)) {
                Addon.e.b(M.a(class_742Var));
                pf(class_742Var);
                this.sH.add(class_742Var);
            }
        }
    }

    public void pg(class_1657 player) {
        if (this.sG.containsKey(player.method_5477().getString())) {
            this.sG.put(player.method_5477().getString(), Integer.valueOf(((Integer) this.sG.get(player.method_5477().getString())).intValue() + 1));
        } else {
            this.sG.put(player.method_5477().getString(), 1);
        }
        Addon.e.b(C0023t.a(player));
    }

    public void pc() {
        Addon.e.d(this);
    }

    public n() {
        pc();
    }
}
