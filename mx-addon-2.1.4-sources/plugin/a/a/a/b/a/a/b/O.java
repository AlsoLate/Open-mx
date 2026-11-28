package a.a.a.b.a.a.b;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/O.class */
public class O extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d UK;
    private final a.a.a.b.a.b.b.d UJ;
    private final a.a.a.b.a.b.b.d UL;
    private final a.a.a.b.a.b.b.d Jx;
    private final a.a.a.b.a.b.b.d Db;
    private final a.a.a.b.a.b.b.d dJ;
    private final a.a.a.b.a.b.b.d pD;
    public static O UI;
    static final ArrayList UH = null;
    public static boolean $skidonion$1715066124;

    @a.a.a.a.a.b.b
    public void zi(a.a.a.a.a.a.S event) {
        if (this.UJ.u()) {
            Iterator it = UH.iterator();
            while (it.hasNext()) {
                if (event.ad.method_4775() == ((class_3414) it.next()).method_14833()) {
                    event.p();
                    return;
                }
            }
        }
        if (this.UK.u() && (event.ad.method_4775() == ((class_3414) class_3417.field_15152.comp_349()).method_14833() || event.ad.method_4775() == class_3417.field_14803.method_14833())) {
            event.p();
            return;
        }
        if (this.Db.u() && (event.ad.method_4775() == class_3417.field_14625.method_14833() || event.ad.method_4775() == class_3417.field_14999.method_14833() || event.ad.method_4775() == class_3417.field_14840.method_14833())) {
            event.p();
        }
        if (this.Jx.u() && event.ad.method_4775() == class_3417.field_46945.method_14833()) {
            event.p();
        }
        if (this.dJ.u() && event.ad.method_4775() == class_3417.field_14839.method_14833()) {
            event.p();
        }
        if (this.pD.u() && event.ad.method_4775() == class_3417.field_14572.method_14833()) {
            event.p();
        }
        if (this.UL.u()) {
            if (event.ad.method_4775() == class_3417.field_14757.method_14833() || event.ad.method_4775() == class_3417.field_15012.method_14833() || event.ad.method_4775() == class_3417.field_14637.method_14833() || event.ad.method_4775() == class_3417.field_14873.method_14833() || event.ad.method_4775() == class_3417.field_14910.method_14833()) {
                event.p();
            }
        }
    }

    static {
        ___.___(434, O.class);
        ____.___434_10(O.class);
    }

    public O() {
        super((String) a((char) (-579993600)), a.a.a.b.a.h.eG);
        this.UJ = bA(new a.a.a.b.a.b.b.d((String) a((char) 1876099073), true));
        this.UK = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1476526078)), true));
        this.Db = bA(new a.a.a.b.a.b.b.d((String) a((char) (-2015559677)), true));
        this.Jx = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1146290172)), true));
        this.UL = bA(new a.a.a.b.a.b.b.d((String) a((char) (-595132411)), true));
        this.dJ = bA(new a.a.a.b.a.b.b.d((String) a((char) 645922822), true));
        this.pD = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1052966905)), true));
        aU((String) a((char) 920518664));
        UI = this;
    }

    private static native Object a(char c);
}
