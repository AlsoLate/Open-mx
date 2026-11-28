package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.L;
import a.a.a.a.a.a.Q;
import a.a.a.a.b.a.C0031b;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1671;
import net.minecraft.class_2708;
import net.minecraft.class_2716;
import net.minecraft.class_6374;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/n.class */
public class n extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f zb;
    private boolean zc;
    private final C0031b za;
    final List yZ;
    private class_1671 zd;
    public static boolean $skidonion$1183685709;

    static {
        ___.___(190, n.class);
        ____.___190_00(n.class);
    }

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (!bG() && this.zc) {
            if (!Bh.field_1724.method_6128() || Bh.field_1724.method_24828() || this.za.d(this.zb.O())) {
                this.zc = false;
                if (this.zd != null) {
                    this.zd.hookExplodeAndRemove();
                    this.zd = null;
                }
                Iterator it = this.yZ.iterator();
                while (it.hasNext()) {
                    Bh.method_1562().method_52787((class_6374) it.next());
                }
                this.yZ.clear();
            }
        }
    }

    @a.a.a.a.a.b.b
    public void sU(Q event) {
        if (Bh.field_1724 == null || Bh.field_1687 == null) {
            return;
        }
        class_6374 class_6374VarO = event.o();
        if (class_6374VarO instanceof class_6374) {
            class_6374 class_6374Var = class_6374VarO;
            if (this.zc && Bh.field_1724.method_6128()) {
                event.p();
                this.yZ.add(class_6374Var);
            }
        }
    }

    public n() {
        super((String) sW((char) (-1866792960)), a.a.a.b.a.h.eK);
        this.yZ = new ArrayList();
        this.za = new C0031b();
        this.zb = bz(new a.a.a.b.a.b.b.f((String) sW((char) 1265893377), 10.0d, 0.0d, 50.0d, 0.1d));
        aU((String) sW((char) (-182714366)));
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (this.zd != null) {
            this.zd.hookExplodeAndRemove();
        }
        this.zd = null;
        this.zc = false;
        Iterator it = this.yZ.iterator();
        while (it.hasNext()) {
            Bh.method_1562().method_52787((class_6374) it.next());
        }
        this.yZ.clear();
    }

    @a.a.a.a.a.b.b
    public void sT(L event) {
        if (Bh.field_1724 != null && Bh.field_1724.method_6128() && this.zd != event.ac() && event.ac().hookWasShotByEntity() && event.ac().getShooter() == Bh.field_1724) {
            this.zc = true;
            event.p();
            this.zd = event.ac();
            this.za.a();
        }
    }

    @a.a.a.a.a.b.b
    public void sV(C0006c event) {
        if (!bG() && Bh.field_1724.method_6128() && this.zc) {
            class_2716 class_2716VarO = event.o();
            if (class_2716VarO instanceof class_2716) {
                class_2716 class_2716Var = class_2716VarO;
                if (this.zd != null) {
                    IntListIterator it = class_2716Var.method_36548().iterator();
                    while (it.hasNext()) {
                        if (((Integer) it.next()).intValue() == this.zd.method_5628()) {
                            event.p();
                            return;
                        }
                    }
                }
            }
            if (event.o() instanceof class_2708) {
                this.zc = false;
                if (this.zd != null) {
                    this.zd.hookExplodeAndRemove();
                    this.zd = null;
                }
                Iterator it2 = this.yZ.iterator();
                while (it2.hasNext()) {
                    Bh.method_1562().method_52787((class_6374) it2.next());
                }
                this.yZ.clear();
            }
        }
    }

    private static native Object sW(char c);
}
