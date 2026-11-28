package a.a.a.b.a.a.e;

import a.a.a.b.a.a.i.C0173n;
import a.a.a.b.a.a.i.EnumC0161b;
import java.awt.Color;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/e/d.class */
public class d extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.a I;
    public static d bS;
    public final a.a.a.b.a.b.b.d bU;
    public final a.a.a.b.a.b.b.i bT;
    public static boolean $skidonion$1864588129;

    static {
        ___.___(38, d.class);
        ____.___38_00(d.class);
    }

    public static void bU(float tickDelta, class_332 context) {
        class_746 class_746Var = Bh.field_1724;
        if (class_746Var != null) {
            context.method_51448();
            int iMethod_4486 = Bh.method_22683().method_4486() / 2;
            int iMethod_4502 = (Bh.method_22683().method_4502() - 16) - 3;
            if (!Bh.field_1724.method_6079().method_7960()) {
                if (bS.bT.al() == a.k) {
                    bV(context, iMethod_4486 - 109, iMethod_4502 - 5, class_746Var.method_6079());
                } else {
                    bV(context, iMethod_4486 - 111, iMethod_4502 - 5, class_746Var.method_6079());
                }
            }
            for (int i = 0; i < 9; i++) {
                int i2 = (iMethod_4486 - 90) + (i * 20) + 2;
                if (i == Bh.field_1724.method_31548().field_7545) {
                    bV(context, i2, iMethod_4502 - 7, (class_1799) class_746Var.method_31548().field_7547.get(i));
                } else {
                    bV(context, i2, iMethod_4502 - 5, (class_1799) class_746Var.method_31548().field_7547.get(i));
                }
            }
        }
    }

    private static void bV(class_332 context, int i, int j, class_1799 itemStack) {
        if (itemStack.method_7960()) {
            return;
        }
        context.method_51448().method_22903();
        context.method_51448().method_46416(i + 8, j + 12, 0.0f);
        context.method_51448().method_22905(0.9f, 0.9f, 1.0f);
        context.method_51448().method_46416(-(i + 8), -(j + 12), 0.0f);
        context.method_51427(itemStack, i, j);
        context.method_51431(Bh.field_1772, itemStack, i, j);
        context.method_51448().method_22909();
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 context, float tickDelta) {
        class_746 class_746Var = Bh.field_1724;
        if (class_746Var != null) {
            class_4587 class_4587VarMethod_51448 = context.method_51448();
            int iMethod_4486 = Bh.method_22683().method_4486() / 2;
            if (Bh.field_1724.method_6079().method_7960()) {
                a.a.a.a.b.b.c.eR(class_4587VarMethod_51448, iMethod_4486 - 90, Bh.method_22683().method_4502() - 25, 180.0f, 20.0f);
            } else if (this.bT.al() == a.k) {
                a.a.a.a.b.b.c.eR(class_4587VarMethod_51448, iMethod_4486 - 111, Bh.method_22683().method_4502() - 25, 201.0f, 20.0f);
                if (C0173n.rD.rE.aq(EnumC0161b.at)) {
                    a.a.a.a.b.b.c.dI(context.method_51448(), (iMethod_4486 - 109) + 18, Bh.method_22683().method_4502() - 23, 0.5f, 15.0f, new Color(1157627903, true));
                } else {
                    a.a.a.a.b.b.c.dD(class_4587VarMethod_51448, (iMethod_4486 - 109) + 18, ((Bh.method_22683().method_4502() - 22) + 1) - 4, ((iMethod_4486 - 108) + 18) - 0.5f, ((Bh.method_22683().method_4502() - 11) + 1) - 4, a.a.a.a.b.b.c.fs(this.I.a(), 0), this.I.a());
                    a.a.a.a.b.b.c.dD(class_4587VarMethod_51448, (iMethod_4486 - 109) + 18, (Bh.method_22683().method_4502() - 11) - 4, ((iMethod_4486 - 108) + 18) - 0.5f, Bh.method_22683().method_4502() - 5, this.I.a(), a.a.a.a.b.b.c.fs(this.I.a(), 0));
                }
            } else {
                a.a.a.a.b.b.c.eR(class_4587VarMethod_51448, iMethod_4486 - 90, Bh.method_22683().method_4502() - 25, 180.0f, 20.0f);
                a.a.a.a.b.b.c.eR(class_4587VarMethod_51448, iMethod_4486 - 112.5f, Bh.method_22683().method_4502() - 25, 20.0f, 20.0f);
            }
            Color color = C0173n.rD.rE.aq(EnumC0161b.at) ? new Color(2081756437, true) : new Color(2083467055, true);
            a.a.a.a.b.b.c.eK(class_4587VarMethod_51448, (iMethod_4486 - 88) + (class_746Var.method_31548().field_7545 * 19.8f), Bh.method_22683().method_4502() - 24, 17.0f, 17.0f, 0.7f, color, color, color, color);
        }
    }

    public static void bW(int x, class_4587 matrices) {
        Bh.method_16011().method_15396((String) bX((char) 2139095040));
        Bh.method_16011().method_15407();
        if (Bh.field_1724.field_7520 > 0) {
            Bh.method_16011().method_15396((String) bX((char) 1609433089));
            String str = Bh.field_1724.field_7520;
            a.a.a.a.b.c.e.f53a.c(matrices, str, (int) ((Bh.method_22683().method_4486() - a.a.a.a.b.c.e.f53a.k(str)) / 2.0f), (Bh.method_22683().method_4502() - 31) - 4, 8453920);
            Bh.method_16011().method_15407();
        }
    }

    public d() {
        super((String) bX((char) (-1390804990)), a.a.a.b.a.h.eN);
        this.I = by(new a.a.a.b.a.b.b.a((String) bX((char) 1269235715), new Color(-1, true).getRGB()));
        this.bT = bB(new a.a.a.b.a.b.b.i((String) bX((char) 489291780), a.k));
        this.bU = bA(new a.a.a.b.a.b.b.d((String) bX((char) (-775094267)), false));
        aU((String) bX((char) 61997062));
        bS = this;
    }

    private static native Object bX(char c);
}
