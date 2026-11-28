package a.a.a.b.a.a.i;

import java.util.Random;
import net.minecraft.class_1937;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.i.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/q.class */
public class C0176q extends a.a.a.b.a.b {
    private long uj;
    private boolean uo;
    private int um;
    private int ul;
    private boolean un;
    private int uk;
    private long uh;
    public static C0176q uf;
    private final a.a.a.b.a.b.b.f ug;
    private long ui;
    private final Random lp;
    public static boolean $skidonion$563212842;

    @Override // a.a.a.b.a.b
    public void v() {
        if (Bh.field_1724 == null || Bh.field_1687 == null) {
            return;
        }
        this.uo = Bh.field_1687.method_27983().equals(class_1937.field_25180);
        this.uk = Bh.field_1724.method_31477();
        this.ul = Bh.field_1724.method_31478();
        this.um = Bh.field_1724.method_31479();
        long jO = ((long) this.ug.O()) * 1000000;
        this.uh = this.uk + ((this.lp.nextBoolean() ? 1 : -1) * (this.lp.nextInt((int) Math.max(jO, 1L)) + 1));
        this.uj = this.um + ((this.lp.nextBoolean() ? 1 : -1) * (this.lp.nextInt((int) Math.max(jO, 1L)) + 1));
        this.ui = this.ul;
        this.un = this.lp.nextBoolean();
    }

    public C0176q() {
        super((String) pD((char) 1536360448), a.a.a.b.a.h.eM);
        this.ug = bz(new a.a.a.b.a.b.b.f((String) pD((char) 70778881), 10.0d, 1.0d, 100.0d, 1.0d)).l((String) pD((char) 2028339201));
        this.lp = new Random();
        aU((String) pD((char) (-219873278)));
        uf = this;
    }

    static {
        ___.___(164, C0176q.class);
        ____.___164_20(C0176q.class);
    }

    public String pC() {
        int i;
        int i2;
        if (Bh.field_1724 == null || Bh.field_1687 == null) {
            return (String) pD((char) (-1440940029));
        }
        int iMethod_31477 = Bh.field_1724.method_31477() - this.uk;
        int iMethod_31479 = Bh.field_1724.method_31479() - this.um;
        int iMethod_31478 = Bh.field_1724.method_31478() - this.ul;
        if (this.un) {
            i = (int) (this.uh + ((long) iMethod_31479));
            i2 = (int) (this.uj + ((long) iMethod_31477));
        } else {
            i = (int) (this.uh + ((long) iMethod_31477));
            i2 = (int) (this.uj + ((long) iMethod_31479));
        }
        int i3 = (int) (this.ui + ((long) iMethod_31478));
        float f = !this.uo ? 0.125f : 8.0f;
        int i4 = (int) (((double) i) * ((double) f));
        int i5 = (int) (((double) i2) * ((double) f));
        return "XYZ §f" + (this.uo ? i + ", " + i3 + ", " + i2 + " §7[§f" + i4 + ", " + i5 + "§7]§f" : i + ", " + i3 + ", " + i2 + "§7 [§f" + i4 + ", " + i5 + "§7]");
    }

    private static native Object pD(char c);
}
