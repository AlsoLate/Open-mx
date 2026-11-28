package a.a.a.b.a.a.b;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.C0018o;
import a.a.a.a.a.a.C0023t;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Objects;
import net.minecraft.class_124;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2708;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/e.class */
public class C0045e extends a.a.a.b.a.b {
    private final C0031b dV;
    private final C0031b dW;
    public static C0045e dC;
    final DecimalFormat dT;
    private final a.a.a.b.a.b.b.f dK;
    public final a.a.a.b.a.b.b.d dQ;
    private final a.a.a.b.a.b.b.i dM;
    public final a.a.a.b.a.b.b.i dS;
    public final a.a.a.b.a.b.b.d dF;
    public final a.a.a.b.a.b.b.d bE;
    public final a.a.a.b.a.b.b.d dD;
    public final a.a.a.b.a.b.b.d dI;
    int dX;
    int dY;
    public final a.a.a.b.a.b.b.d bD;
    private final a.a.a.b.a.b.b.i dP;
    final int dU;
    private final a.a.a.b.a.b.b.i dN;
    public final a.a.a.b.a.b.b.d dH;
    public final a.a.a.b.a.b.b.d dJ;
    public final a.a.a.b.a.b.b.d dL;
    public final a.a.a.b.a.b.b.f dR;
    public final a.a.a.b.a.b.b.d dE;
    private final a.a.a.b.a.b.b.i dO;
    public final a.a.a.b.a.b.b.d dG;
    public static boolean $skidonion$699167418;

    @a.a.a.a.a.b.b
    public void fE(C0018o event) {
        if (this.dD.u() && (event.b() instanceof class_1657) && event.b().method_5476() != null) {
            String string = event.b().method_5476().getString();
            boolean zAt = Addon.p.at(string);
            if ((!zAt || this.dE.u()) && event.b() != Bh.field_1724) {
                a.a.a.c.a.G.HP((zAt ? String.valueOf(class_124.field_1075) + string : String.valueOf(class_124.field_1068) + string) + "§f left your visual range.", event.b().method_5628() + 777);
                Bh.field_1687.method_8396(Bh.field_1724, Bh.field_1724.method_24515(), class_3417.field_14627, class_3419.field_15248, 100.0f, 1.9f);
            }
        }
    }

    public native void fJ(String message, int id);

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (this.dH.u() && this.dV.d(1.4d)) {
            String str = "Server not responding (" + this.dT.format(this.dV.b() / 1000.0d) + "s)";
            class_327 class_327Var = Bh.field_1772;
            int iMethod_4486 = (Bh.method_22683().method_4486() / 2) - (Bh.field_1772.method_1727(str) / 2);
            Objects.requireNonNull(Bh.field_1772);
            drawContext.method_51433(class_327Var, str, iMethod_4486, 19, this.dU, true);
        }
        if (this.dI.u() && !this.dW.d(1.5d)) {
            String str2 = "Lagback (" + this.dT.format((1500 - this.dW.b()) / 1000.0d) + "s)";
            class_327 class_327Var2 = Bh.field_1772;
            int iMethod_4487 = (Bh.method_22683().method_4486() / 2) - (Bh.field_1772.method_1727(str2) / 2);
            Objects.requireNonNull(Bh.field_1772);
            drawContext.method_51433(class_327Var2, str2, iMethod_4487, 28, this.dU, true);
        }
        if (this.dJ.u()) {
            StringBuilder sb = new StringBuilder();
            if (this.bD.u()) {
                fG(sb, class_1294.field_5907, this.dX, this.dL.u(), (class_124) this.dM.al(), (class_124) this.dN.al());
            }
            if (this.bE.u()) {
                fG(sb, class_1294.field_5910, this.dY, false, (class_124) this.dO.al(), (class_124) this.dP.al());
            }
            class_327 class_327Var3 = Bh.field_1772;
            String string = sb.toString();
            int iMethod_4488 = (Bh.method_22683().method_4486() / 2) - (Bh.field_1772.method_1727(sb.toString()) / 2);
            int iMethod_4502 = Bh.method_22683().method_4502() / 2;
            Objects.requireNonNull(Bh.field_1772);
            drawContext.method_51433(class_327Var3, string, iMethod_4488, (iMethod_4502 + 9) - this.dK.Q(), -1, true);
        }
        if (this.dQ.u()) {
            class_327 class_327Var4 = Bh.field_1772;
            String str3 = this.dS.al().toString() + a.a.a.a.b.d.c.yV(class_1802.field_8288);
            int iMethod_4489 = (Bh.method_22683().method_4486() / 2) - (Bh.field_1772.method_1727(str3) / 2);
            int iMethod_4503 = Bh.method_22683().method_4502() / 2;
            Objects.requireNonNull(Bh.field_1772);
            drawContext.method_51433(class_327Var4, str3, iMethod_4489, (iMethod_4503 + 9) - this.dR.Q(), -1, true);
        }
    }

    @a.a.a.a.a.b.b
    public void fD(C0017n event) {
        if (this.dD.u() && (event.h() instanceof class_1657) && event.h().method_5476() != null) {
            String string = event.h().method_5476().getString();
            boolean zAt = Addon.p.at(string);
            if ((!zAt || this.dE.u()) && event.h() != Bh.field_1724) {
                a.a.a.c.a.G.HP((zAt ? String.valueOf(class_124.field_1075) + string : String.valueOf(class_124.field_1068) + string) + "§f entered your visual range.", event.h().method_5628() + 777);
                Bh.field_1687.method_8396(Bh.field_1724, Bh.field_1724.method_24515(), class_3417.field_14627, class_3419.field_15248, 100.0f, 1.9f);
            }
        }
    }

    static {
        ___.___(48, C0045e.class);
        ____.___48_40(C0045e.class);
    }

    public C0045e() {
        super((String) fK((char) 229376000), a.a.a.b.a.h.eG);
        this.dD = bA(new a.a.a.b.a.b.b.d((String) fK((char) 470482945), false).B());
        String str = (String) fK((char) 1869086722);
        a.a.a.b.a.b.b.d dVar = this.dD;
        Objects.requireNonNull(dVar);
        this.dE = bA(new a.a.a.b.a.b.b.d(str, false, dVar::y));
        this.dF = bA(new a.a.a.b.a.b.b.d((String) fK((char) (-2100756477)), true));
        this.dG = bA(new a.a.a.b.a.b.b.d((String) fK((char) (-2068119548)), true));
        this.dH = bA(new a.a.a.b.a.b.b.d((String) fK((char) 878837765), true));
        this.dI = bA(new a.a.a.b.a.b.b.d((String) fK((char) 815464454), true));
        this.dJ = bA(new a.a.a.b.a.b.b.d((String) fK((char) 1563164679), true).B());
        String str2 = (String) fK((char) (-1427439608));
        a.a.a.b.a.b.b.d dVar2 = this.dJ;
        Objects.requireNonNull(dVar2);
        this.dK = bz(new a.a.a.b.a.b.b.f(str2, 0, -200, 200, dVar2::y)).l((String) fK((char) (-1034092535)));
        String str3 = (String) fK((char) 381681674);
        a.a.a.b.a.b.b.d dVar3 = this.dJ;
        Objects.requireNonNull(dVar3);
        this.bD = bA(new a.a.a.b.a.b.b.d(str3, true, dVar3::y).B()).l((String) fK((char) (-2066350069)));
        this.dL = bA(new a.a.a.b.a.b.b.d((String) fK((char) (-299237364)), true, () -> {
            return this.dJ.y() && this.bD.y();
        }));
        this.dM = bB(new a.a.a.b.a.b.b.i((String) fK((char) 1707933709), class_124.field_1054, () -> {
            return this.dJ.y() && this.bD.y();
        })).l((String) fK((char) 737869838));
        this.dN = bB(new a.a.a.b.a.b.b.i((String) fK((char) 1881866255), class_124.field_1078, () -> {
            return this.dJ.y() && this.bD.y();
        })).l((String) fK((char) 1487405072));
        String str4 = (String) fK((char) (-1796472815));
        a.a.a.b.a.b.b.d dVar4 = this.dJ;
        Objects.requireNonNull(dVar4);
        this.bE = bA(new a.a.a.b.a.b.b.d(str4, true, dVar4::y).B()).l((String) fK((char) 167378962));
        this.dO = bB(new a.a.a.b.a.b.b.i((String) fK((char) 1916600339), class_124.field_1061, () -> {
            return this.dJ.y() && this.bE.y();
        })).l((String) fK((char) 384892948));
        this.dP = bB(new a.a.a.b.a.b.b.i((String) fK((char) (-1064304619)), class_124.field_1079, () -> {
            return this.dJ.y() && this.bE.y();
        })).l((String) fK((char) 1951268886));
        this.dQ = bA(new a.a.a.b.a.b.b.d((String) fK((char) (-1096089577)), true)).B().l((String) fK((char) (-1879310312)));
        String str5 = (String) fK((char) 805961753);
        a.a.a.b.a.b.b.d dVar5 = this.dQ;
        Objects.requireNonNull(dVar5);
        this.dR = bz(new a.a.a.b.a.b.b.f(str5, -11.5d, -200.0d, 200.0d, dVar5::y)).l((String) fK((char) (-1658847223)));
        String str6 = (String) fK((char) (-1381760998));
        class_124 class_124Var = class_124.field_1068;
        a.a.a.b.a.b.b.d dVar6 = this.dQ;
        Objects.requireNonNull(dVar6);
        this.dS = bB(new a.a.a.b.a.b.b.i(str6, class_124Var, dVar6::y)).l((String) fK((char) 884277275));
        this.dT = new DecimalFormat((String) fK((char) 212467740));
        this.dU = new Color(190, 0, 0).getRGB();
        this.dV = new C0031b();
        this.dW = new C0031b();
        this.dX = 0;
        this.dY = 0;
        aU((String) fK((char) (-1431240675)));
        dC = this;
    }

    private native void fG(StringBuilder stringBuilder, class_6880 effect, int potionCount, boolean levelCheck, class_124 remainColor, class_124 timerColor);

    @a.a.a.a.a.b.b
    public void fI(C0023t event) {
        if (this.dF.u()) {
            class_1657 class_1657VarB = event.b();
            int iIntValue = 1;
            if (Addon.o.sG.containsKey(class_1657VarB.method_5477().getString())) {
                iIntValue = ((Integer) Addon.o.sG.get(class_1657VarB.method_5477().getString())).intValue();
            }
            if (iIntValue == 1) {
                if (class_1657VarB.equals(Bh.field_1724)) {
                    fJ("§fYou§r popped §f" + iIntValue + "§r totem.", class_1657VarB.method_5628());
                    return;
                } else {
                    fJ("§f" + class_1657VarB.method_5477().getString() + " §rpopped §f" + iIntValue + "§r totems.", class_1657VarB.method_5628());
                    return;
                }
            }
            if (class_1657VarB.equals(Bh.field_1724)) {
                fJ("§fYou§r popped §f" + iIntValue + "§r totem.", class_1657VarB.method_5628());
            } else {
                fJ("§f" + class_1657VarB.method_5477().getString() + " §rhas popped §f" + iIntValue + "§r totems.", class_1657VarB.method_5628());
            }
        }
    }

    @a.a.a.a.a.b.b
    public void fF(C0006c event) {
        this.dV.a();
        if (event.o() instanceof class_2708) {
            this.dW.a();
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.dJ.u()) {
            if (this.bD.u()) {
                this.dX = a.a.a.a.b.d.c.Ah((class_1291) class_1294.field_5907.comp_349());
            }
            if (this.bE.u()) {
                this.dY = a.a.a.a.b.d.c.Ah((class_1291) class_1294.field_5910.comp_349());
            }
        }
    }

    @a.a.a.a.a.b.b
    public void fH(a.a.a.a.a.a.M event) {
        class_746 class_746VarB = event.b();
        if (this.dF.u()) {
            if (Addon.o.sG.containsKey(class_746VarB.method_5477().getString())) {
                int iIntValue = ((Integer) Addon.o.sG.get(class_746VarB.method_5477().getString())).intValue();
                if (iIntValue == 1) {
                    if (class_746VarB.equals(Bh.field_1724)) {
                        fJ("§fYou§r died after popping §f" + iIntValue + "§r totem.", class_746VarB.method_5628());
                    } else {
                        fJ("§f" + class_746VarB.method_5477().getString() + "§r died after popping §f" + iIntValue + "§r totem.", class_746VarB.method_5628());
                    }
                } else if (class_746VarB.equals(Bh.field_1724)) {
                    fJ("§fYou§r died after popping §f" + iIntValue + "§r totems.", class_746VarB.method_5628());
                } else {
                    fJ("§f" + class_746VarB.method_5477().getString() + "§r died after popping §f" + iIntValue + "§r totems.", class_746VarB.method_5628());
                }
            } else if (class_746VarB.equals(Bh.field_1724)) {
                fJ((String) fK((char) (-1306132449)), class_746VarB.method_5628());
            } else {
                fJ("§f" + class_746VarB.method_5477().getString() + "§r died.", class_746VarB.method_5628());
            }
        }
        if (this.dG.u() && class_746VarB == Bh.field_1724) {
            bm("§4You died at " + class_746VarB.method_31477() + ", " + class_746VarB.method_31478() + ", " + class_746VarB.method_31479());
        }
    }

    private static native Object fK(char c);
}
