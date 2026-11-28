package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0020q;
import dev.mx.addon.asm.accessors.nq;
import net.minecraft.class_2664;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/S.class */
public class S extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f rA;
    private final a.a.a.b.a.b.b.f Kf;
    private class_2664 Kh;
    private final a.a.a.b.a.b.b.f Kg;
    public static boolean $skidonion$1343814717;

    @a.a.a.a.a.b.b
    public void P(C0020q event) {
        if (!Bh.field_1690.field_1832.method_1434() || this.Kh == null) {
            return;
        }
        Bh.field_1724.field_3913.field_3903 = false;
    }

    @Override // a.a.a.b.a.b
    public void am() {
        if (bG() || this.Kh == null) {
            return;
        }
        nq nqVar = this.Kh;
        double[] dArrAa = a.a.a.a.b.d.a.aa(this.Kf.O());
        nqVar.setVelocityX((float) dArrAa[0]);
        nqVar.setVelocityZ((float) dArrAa[1]);
        if (Bh.field_1690.field_1832.method_1434()) {
            nqVar.setVelocityY(-this.rA.P());
        } else if (Bh.field_1724.field_3913.field_3904) {
            nqVar.setVelocityY(this.rA.P());
        } else {
            nqVar.setVelocityY(this.Kg.P());
        }
        this.Kh.method_11480(Bh.method_1562());
        this.Kh = null;
    }

    @a.a.a.a.a.b.b(c = 200)
    private void qj(C0006c event) {
        nq nqVarO = event.o();
        if (nqVarO instanceof class_2664) {
            nq nqVar = (class_2664) nqVarO;
            nq nqVar2 = nqVar;
            nq nqVar3 = this.Kh;
            if (this.Kh == null || nqVar2.getY() > nqVar3.getY()) {
                this.Kh = nqVar;
                event.p();
            }
        }
    }

    public S() {
        super((String) a((char) 1039925248), a.a.a.b.a.h.eI);
        this.Kf = bz(new a.a.a.b.a.b.b.f((String) a((char) 816644097), 0.5d, 0.1d, 3.0d)).l((String) a((char) (-79757310)));
        this.rA = bz(new a.a.a.b.a.b.b.f((String) a((char) 806748163), 0.5d, 0.1d, 3.0d)).l((String) a((char) 1596260356));
        this.Kg = bz(new a.a.a.b.a.b.b.f((String) a((char) 1085669381), 0.5d, 0.1d, 3.0d)).l((String) a((char) 736493574));
        aU((String) a((char) 781058055));
    }

    static {
        ___.___(303, S.class);
        ____.___303_40(S.class);
    }

    private static native Object a(char c);
}
