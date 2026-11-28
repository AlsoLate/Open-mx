package a.a.a.b.a.a.i;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2665;
import net.minecraft.class_332;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/B.class */
public class B extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d yu;
    private final class_1799 IV;
    private final class_1799 IM;
    private final a.a.a.b.a.b.b.f rZ;
    private final class_1799 IL;
    class_332 IY;
    private final class_1799 IX;
    private final a.a.a.b.a.b.b.f ef;
    private final a.a.a.b.a.b.b.f sa;
    private final a.a.a.b.a.b.b.d IF;
    private final a.a.a.b.a.b.b.d tF;
    private final a.a.a.b.a.b.b.d IH;
    private final a.a.a.b.a.b.b.d IJ;
    private final a.a.a.b.a.b.b.d ID;
    private final a.a.a.b.a.b.b.d Dq;
    private final class_1799 IK;
    private final class_1799 IU;
    int yL;
    private final class_1799 IS;
    int yK;
    private final a.a.a.b.a.b.b.d IG;
    private final a.a.a.b.a.b.b.d II;
    private final a.a.a.b.a.b.b.d vx;
    private final class_1799 IQ;
    private final class_1799 IO;
    private final a.a.a.b.a.b.b.d eJ;
    private final a.a.a.b.a.b.b.d dQ;
    private final class_1799 IR;
    private final a.a.a.b.a.b.b.d kV;
    private final class_1799 IP;
    private final class_1799 IW;
    private final class_1799 IN;
    private final class_1799 IT;
    private final a.a.a.b.a.b.b.d IE;
    private final a.a.a.b.a.b.b.d Av;
    public static B IC;
    public static boolean $skidonion$1785729887;

    private int yV(class_1792 item) {
        int iYV = a.a.a.a.b.d.c.yV(item);
        if (this.ID.u() && iYV == 0) {
            return 0;
        }
        this.yK += this.ef.Q();
        return Math.max(iYV, 1);
    }

    private void yW(class_1799 itemStack) {
        this.IY.method_51427(itemStack, this.yK, this.yL);
        this.IY.method_51431(Bh.field_1772, itemStack, this.yK, this.yL);
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        int iAg;
        this.IY = drawContext;
        this.yK = this.rZ.Q() - this.ef.Q();
        this.yL = this.sa.Q();
        if (this.tF.u()) {
            this.IK.method_7939(yV(class_1802.field_8301));
            yW(this.IK);
        }
        if (this.IE.u()) {
            this.IL.method_7939(yV(class_1802.field_8287));
            yW(this.IL);
        }
        if (this.vx.u()) {
            this.IM.method_7939(yV(class_1802.field_8634));
            yW(this.IM);
        }
        if (this.yu.u()) {
            this.IN.method_7939(yV(class_1802.field_8281));
            yW(this.IN);
        }
        if (this.IF.u()) {
            this.IO.method_7939(yV(class_1802.field_8367));
            yW(this.IO);
        }
        if (this.IG.u()) {
            this.IP.method_7939(yV(class_1802.field_8463));
            yW(this.IP);
        }
        if (this.dQ.u()) {
            this.IQ.method_7939(yV(class_1802.field_8288));
            yW(this.IQ);
        }
        if (this.Av.u()) {
            this.IR.method_7939(yV(class_1802.field_8786));
            yW(this.IR);
        }
        if (this.kV.u()) {
            this.IS.method_7939(yV(class_1802.field_23141));
            yW(this.IS);
        }
        if (this.IH.u()) {
            this.IT.method_7939(yV(class_1802.field_8801));
            yW(this.IT);
        }
        if (this.II.u() && ((iAg = a.a.a.a.b.d.c.Ag(class_2665.class)) > 0 || !this.ID.u())) {
            this.yK += this.ef.Q();
            this.IU.method_7939(Math.max(1, iAg));
            yW(this.IU);
        }
        if (this.IJ.u()) {
            this.IV.method_7939(yV(class_1802.field_8793));
            yW(this.IV);
        }
        if (this.eJ.u()) {
            this.IW.method_7939(yV(class_1802.field_8466));
            yW(this.IW);
        }
        if (this.Dq.u()) {
            this.IX.method_7939(yV(class_1802.field_8639));
            yW(this.IX);
        }
    }

    public B() {
        super((String) yX((char) (-1911488512)), a.a.a.b.a.h.eM);
        this.ID = bA(new a.a.a.b.a.b.b.d((String) yX((char) 2080636929), true));
        this.tF = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-1057882110)), true));
        this.IE = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-1720254461)), true));
        this.vx = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-277282812)), true));
        this.yu = bA(new a.a.a.b.a.b.b.d((String) yX((char) 1078001669), true));
        this.IF = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-1389363194)), true));
        this.IG = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-1235943417)), true));
        this.dQ = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-1492254712)), true));
        this.Av = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-1524695031)), true));
        this.kV = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-1143341046)), true));
        this.IH = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-2026635253)), true));
        this.II = bA(new a.a.a.b.a.b.b.d((String) yX((char) 266993676), true));
        this.IJ = bA(new a.a.a.b.a.b.b.d((String) yX((char) 1642463245), true));
        this.eJ = bA(new a.a.a.b.a.b.b.d((String) yX((char) (-1743388658)), true));
        this.Dq = bA(new a.a.a.b.a.b.b.d((String) yX((char) 1787494415), true));
        this.rZ = bz(new a.a.a.b.a.b.b.f((String) yX((char) (-1500839920)), 100, 0, 1500));
        this.sa = bz(new a.a.a.b.a.b.b.f((String) yX((char) 182386705), 100, 0, 1000));
        this.ef = bz(new a.a.a.b.a.b.b.f((String) yX((char) (-495517678)), 18, 0, 30));
        this.IK = new class_1799(class_1802.field_8301);
        this.IL = new class_1799(class_1802.field_8287);
        this.IM = new class_1799(class_1802.field_8634);
        this.IN = new class_1799(class_1802.field_8281);
        this.IO = new class_1799(class_1802.field_8367);
        this.IP = new class_1799(class_1802.field_8463);
        this.IQ = new class_1799(class_1802.field_8288);
        this.IR = new class_1799(class_1802.field_8786);
        this.IS = new class_1799(class_1802.field_23141);
        this.IT = new class_1799(class_1802.field_8801);
        this.IU = new class_1799(class_1802.field_8249);
        this.IV = new class_1799(class_1802.field_8793);
        this.IW = new class_1799(class_1802.field_8466);
        this.IX = new class_1799(class_1802.field_8639);
        aU((String) yX((char) 847970323));
        IC = this;
    }

    static {
        ___.___(290, B.class);
        ____.___290_40(B.class);
    }

    private static native Object yX(char c);
}
