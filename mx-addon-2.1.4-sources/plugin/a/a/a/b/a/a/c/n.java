package a.a.a.b.a.a.c;

import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.U;
import dev.mx.addon.asm.accessors.my;
import java.util.Iterator;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2828;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/n.class */
public class n extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f fB;
    public static boolean $skidonion$1774655625;

    static {
        ___.___(avcodec.AV_CODEC_ID_MOBICLIP, n.class);
        ____.___249_00(n.class);
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (bG() || a.a.a.b.a.a.a.i.mN() || a.a.a.b.a.a.a.f.mN() || a.a.a.b.a.a.a.e.mN() || a.a.a.b.a.a.a.t.mN() || !this.j.aq(q.iH) || !xP()) {
            return;
        }
        Bh.method_1562().method_52787(new class_2828.class_2830(Bh.field_1724.method_23317(), Bh.field_1724.method_23318() + 1.0E-9d, Bh.field_1724.method_23321(), Bh.field_1724.method_36454(), Bh.field_1724.method_36455(), false));
        Bh.field_1724.method_38785();
    }

    private native boolean xP();

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((q) this.j.al()).name();
    }

    @a.a.a.a.a.b.b
    public void C(Q event) {
        if (bG() || a.a.a.b.a.a.a.i.mN() || a.a.a.b.a.a.a.f.mN() || a.a.a.b.a.a.a.e.mN() || a.a.a.b.a.a.a.t.mN()) {
            return;
        }
        Iterator it = Bh.field_1724.method_5661().iterator();
        while (it.hasNext()) {
            if (((class_1799) it.next()).method_7909() == class_1802.field_8833) {
                return;
            }
        }
        if (this.j.aq(q.iG)) {
            my myVarO = event.o();
            if (myVarO instanceof class_2828) {
                my myVar = (class_2828) myVarO;
                if (Bh.field_1724.field_6017 < ((float) this.fB.O()) || a.a.a.b.a.a.d.s.HJ) {
                    return;
                }
                myVar.setOnGround(true);
            }
        }
    }

    public n() {
        super((String) xQ((char) 1156841472), (String) xQ((char) 1855193089), a.a.a.b.a.h.eJ);
        this.j = bB(new a.a.a.b.a.b.b.i((String) xQ((char) (-412090366)), q.iG));
        this.fB = bz(new a.a.a.b.a.b.b.f((String) xQ((char) 2129788931), 3.0d, 0.0d, 8.0d, 0.1d));
        aU((String) xQ((char) (-1512308732)));
    }

    private static native Object xQ(char c);
}
