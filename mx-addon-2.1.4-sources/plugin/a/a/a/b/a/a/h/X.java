package a.a.a.b.a.a.h;

import dev.mx.addon.Addon;
import net.minecraft.class_1753;
import net.minecraft.class_1802;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/h/X.class */
public class X extends a.a.a.b.a.b {
    int Hp;
    private final a.a.a.b.a.b.b.b Hl;
    boolean Hm;
    boolean Ho;
    private final a.a.a.b.a.b.b.d EF;
    private final a.a.a.b.a.b.b.f zb;
    private final a.a.a.b.a.b.b.d Hk;
    boolean Hn;
    public static boolean $skidonion$259533064;

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        int iPv;
        if (!this.Hl.p()) {
            this.Hn = false;
        } else if (!this.Hn && !this.Ho && (iPv = a.a.a.a.b.d.c.pv(class_1802.field_8102)) != -1) {
            this.Hp = Bh.field_1724.method_31548().field_7545;
            a.a.a.a.b.d.c.zU(iPv);
            Bh.field_1690.field_1904.method_23481(true);
            this.Ho = true;
            this.Hn = true;
        }
        if (this.Ho && (!Bh.field_1690.field_1904.method_1434() || (a.a.a.a.b.d.b.bH() && Bh.field_1724.method_6030().method_7909() != class_1802.field_8102))) {
            a.a.a.a.b.d.c.zU(this.Hp);
            this.Ho = false;
        }
        if (this.Hm) {
            if ((!this.Hk.u() || this.Ho) && class_1753.method_7722(Bh.field_1724.method_6048()) >= this.zb.O()) {
                if (this.EF.u()) {
                    Addon.m.Cn(Addon.m.MU, -90.0f);
                }
                Bh.field_1690.field_1904.method_23481(false);
                Bh.field_1761.method_2897(Bh.field_1724);
                if (this.EF.u()) {
                    Addon.m.Ck();
                }
            }
        }
    }

    @a.a.a.a.a.b.b
    public void L(a.a.a.a.a.a.W event) {
        if (!this.Hm || this.EF.u()) {
            return;
        }
        event.e(-90.0f);
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.Hm = false;
    }

    public X() {
        super((String) a((char) 1637875712), a.a.a.b.a.h.eF);
        this.EF = bA(new a.a.a.b.a.b.b.d((String) a((char) 123076609), true));
        this.zb = bz(new a.a.a.b.a.b.b.f((String) a((char) (-971374590)), 0.10999999940395355d, 0.0d, 1.0d, 0.01d));
        this.Hk = bA(new a.a.a.b.a.b.b.d((String) a((char) (-938409981)), false));
        this.Hl = bC(new a.a.a.b.a.b.b.b((String) a((char) 1008795652), -1));
        this.Hm = false;
        this.Hn = false;
        this.Ho = false;
        aU((String) a((char) 377094149));
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_WBMP, X.class);
        ____.___262_40(X.class);
    }

    private static native Object a(char c);
}
