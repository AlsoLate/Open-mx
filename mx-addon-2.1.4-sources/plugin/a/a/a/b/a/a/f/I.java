package a.a.a.b.a.a.f;

import a.a.a.a.b.a.C0030a;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1667;
import net.minecraft.class_1683;
import net.minecraft.class_1684;
import net.minecraft.class_1753;
import net.minecraft.class_1764;
import net.minecraft.class_1771;
import net.minecraft.class_1776;
import net.minecraft.class_1779;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1803;
import net.minecraft.class_1823;
import net.minecraft.class_1828;
import net.minecraft.class_1835;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_6880;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/I.class */
public class I extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a QO;
    private final a.a.a.b.a.b.b.a QP;
    private final a.a.a.b.a.b.b.a ud;
    static class_4587 qk;
    private final a.a.a.b.a.b.b.a QQ;
    public static boolean $skidonion$1884140989;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [double] */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4, types: [double] */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r3v0, types: [double] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0, types: [double] */
    /* JADX WARN: Type inference failed for: r4v4, types: [double] */
    /* JADX WARN: Type inference failed for: r5v3, types: [double] */
    private void FC(class_1792 class_1792Var, float f, double d, double d2, double d3) {
        double dMethod_15362;
        double dMethod_15374;
        double d4;
        ?? Method_18381 = (d2 + ((double) Bh.field_1724.method_18381(Bh.field_1724.method_18376()))) - 0.1000000014901161d;
        if (class_1792Var == Bh.field_1724.method_6047().method_7909()) {
            dMethod_15362 = d - ((double) (class_3532.method_15362((f / 180.0f) * 3.1415927f) * 0.16f));
            dMethod_15374 = d3 - ((double) (class_3532.method_15374((f / 180.0f) * 3.1415927f) * 0.16f));
        } else {
            dMethod_15362 = d + ((double) (class_3532.method_15362((f / 180.0f) * 3.1415927f) * 0.16f));
            dMethod_15374 = d3 + ((double) (class_3532.method_15374((f / 180.0f) * 3.1415927f) * 0.16f));
        }
        float fFE = FE(class_1792Var);
        double dMethod_15363 = (-class_3532.method_15374((f / 180.0f) * 3.1415927f)) * class_3532.method_15362((Bh.field_1724.method_36455() / 180.0f) * 3.1415927f) * fFE;
        double d5 = (-class_3532.method_15374(((Bh.field_1724.method_36455() - FG(class_1792Var)) / 180.0f) * 3.141593f)) * fFE;
        double dMethod_15364 = class_3532.method_15362((f / 180.0f) * 3.1415927f) * class_3532.method_15362((Bh.field_1724.method_36455() / 180.0f) * 3.1415927f) * fFE;
        float fMethod_6048 = Bh.field_1724.method_6048() / 20.0f;
        float f2 = ((fMethod_6048 * fMethod_6048) + (fMethod_6048 * 2.0f)) / 3.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float fMethod_15355 = class_3532.method_15355((float) ((dMethod_15363 * dMethod_15363) + (d5 * d5) + (dMethod_15364 * dMethod_15364)));
        double d6 = dMethod_15363 / ((double) fMethod_15355);
        double d7 = d5 / ((double) fMethod_15355);
        double d8 = dMethod_15364 / ((double) fMethod_15355);
        float fFF = (class_1792Var instanceof class_1753 ? f2 * 2.0f : class_1792Var instanceof class_1764 ? 2.2f : 1.0f) * FF(class_1792Var);
        double dMethod_10216 = (d6 * ((double) fFF)) + Bh.field_1724.method_18798().method_10216();
        double dMethod_10214 = (d7 * ((double) fFF)) + Bh.field_1724.method_18798().method_10214();
        double dMethod_10215 = (d8 * ((double) fFF)) + Bh.field_1724.method_18798().method_10215();
        int i = 0;
        ?? r25 = dMethod_15374;
        while (i < 300) {
            class_243 class_243Var = new class_243(dMethod_15362, (double) Method_18381, (double) r25);
            double d9 = dMethod_15362 + dMethod_10216;
            dMethod_15362 = d9;
            ?? r3 = (int) d9;
            double d10 = Method_18381 + dMethod_10214;
            ?? r23 = r3;
            double d11 = r25 + dMethod_10215;
            ?? r26 = r3;
            if (Bh.field_1687.method_8320(new class_2338((int) r3, (int) d10, (int) d11)).method_26204() == class_2246.field_10382) {
                dMethod_10216 *= 0.8d;
                d4 = dMethod_10214 * 0.8d;
                dMethod_10215 *= 0.8d;
            } else {
                dMethod_10216 *= 0.99d;
                d4 = dMethod_10214 * 0.99d;
                dMethod_10215 *= 0.99d;
            }
            double d12 = ((class_1792Var instanceof class_1753) || (Bh.field_1724.method_6047().method_7909() instanceof class_1764)) ? d4 - 0.05000000074505806d : d4 - 0.029999999329447746d;
            dMethod_10214 = d12;
            class_243 class_243Var2 = new class_243(dMethod_15362, (double) r23, (double) r26);
            for (class_1297 class_1297Var : Addon.x.tl()) {
                if (!(class_1297Var instanceof class_1667) && !class_1297Var.equals(Bh.field_1724) && class_1297Var.method_5829().method_994(new class_238(dMethod_15362 - 0.3d, r23 - 0.3d, r26 - 0.3d, dMethod_15362 + 0.3d, r23 + 0.3d, r26 + 0.3d))) {
                    a.a.a.a.b.b.o.Do(qk, class_1297Var.method_5829(), this.ud.a());
                    break;
                }
            }
            class_3965 class_3965VarMethod_17742 = Bh.field_1687.method_17742(new class_3959(class_243Var, class_243Var2, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, Bh.field_1724));
            if (class_3965VarMethod_17742 != null && class_3965VarMethod_17742.method_17783() == class_239.class_240.field_1332) {
                a.a.a.a.b.b.o.Do(qk, new class_238(class_3965VarMethod_17742.method_17777()), this.ud.a());
                return;
            }
            if (r23 <= -65.0d) {
                return;
            }
            if (dMethod_10216 != 0.0d || dMethod_10214 != 0.0d || dMethod_10215 != 0.0d) {
                a.a.a.a.b.b.o.Du(class_243Var, class_243Var2, this.ud.a());
            }
            i++;
            Method_18381 = r23;
            r25 = r26;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [double] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [double] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r3v0, types: [double] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0, types: [double] */
    /* JADX WARN: Type inference failed for: r4v4, types: [double] */
    /* JADX WARN: Type inference failed for: r5v3, types: [double] */
    private void FB(class_1297 class_1297Var, Color color) {
        double d;
        double d2 = class_1297Var.method_18798().field_1352;
        double d3 = class_1297Var.method_18798().field_1351;
        double d4 = class_1297Var.method_18798().field_1350;
        if (d2 == 0.0d && d3 == 0.0d && d4 == 0.0d) {
            return;
        }
        double dMethod_23317 = class_1297Var.method_23317();
        ?? Method_23318 = class_1297Var.method_23318();
        ?? Method_23321 = class_1297Var.method_23321();
        int i = 0;
        while (i < 300) {
            class_243 class_243Var = new class_243(dMethod_23317, (double) Method_23318, (double) Method_23321);
            double d5 = dMethod_23317 + d2;
            dMethod_23317 = d5;
            ?? r3 = (int) d5;
            double d6 = Method_23318 + d3;
            ?? r21 = r3;
            double d7 = Method_23321 + d4;
            ?? r23 = r3;
            if (Bh.field_1687.method_8320(new class_2338((int) r3, (int) d6, (int) d7)).method_26204() == class_2246.field_10382) {
                d2 *= 0.8d;
                d = d3 * 0.8d;
                d4 *= 0.8d;
            } else {
                d2 *= 0.99d;
                d = d3 * 0.99d;
                d4 *= 0.99d;
            }
            d3 = class_1297Var instanceof class_1667 ? d - 0.05000000074505806d : d - 0.029999999329447746d;
            class_243 class_243Var2 = new class_243(dMethod_23317, (double) r21, (double) r23);
            if ((Bh.field_1687.method_17742(new class_3959(class_243Var, class_243Var2, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, Bh.field_1724)) != null && (Bh.field_1687.method_17742(new class_3959(class_243Var, class_243Var2, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, Bh.field_1724)).method_17783() == class_239.class_240.field_1331 || Bh.field_1687.method_17742(new class_3959(class_243Var, class_243Var2, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, Bh.field_1724)).method_17783() == class_239.class_240.field_1332)) || r21 <= -65.0d) {
                return;
            }
            a.a.a.a.b.b.o.Du(class_243Var, class_243Var2, a.a.a.a.b.b.l.d(color, (int) C0030a.a(255.0f * ((i + 1) / 10.0f), 0.0f, 255.0f)));
            i++;
            Method_23318 = r21;
            Method_23321 = r23;
        }
    }

    private float FF(class_1792 item) {
        if ((item instanceof class_1828) || (item instanceof class_1803)) {
            return 0.5f;
        }
        if (item instanceof class_1779) {
            return 0.59f;
        }
        return item instanceof class_1835 ? 2.0f : 1.5f;
    }

    private float FE(class_1792 item) {
        return item instanceof class_1753 ? 1.0f : 0.4f;
    }

    private boolean FD(class_1792 item) {
        return (item instanceof class_1776) || (item instanceof class_1835) || (item instanceof class_1779) || (item instanceof class_1823) || (item instanceof class_1771) || (item instanceof class_1828) || (item instanceof class_1803);
    }

    private int FG(class_1792 item) {
        return ((item instanceof class_1828) || (item instanceof class_1803) || (item instanceof class_1779)) ? 20 : 0;
    }

    static {
        ___.___(386, I.class);
        ____.___386_60(I.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        class_1268 class_1268Var;
        if (bG()) {
            return;
        }
        qk = matrixStack;
        if (this.QO.f || this.QP.f || this.QQ.f) {
            RenderSystem.disableDepthTest();
            for (class_1297 class_1297Var : Addon.x.tl()) {
                if ((class_1297Var instanceof class_1684) && this.QO.f) {
                    FB(class_1297Var, this.QO.a());
                }
                if ((class_1297Var instanceof class_1667) && this.QP.f) {
                    FB(class_1297Var, this.QP.a());
                }
                if ((class_1297Var instanceof class_1683) && this.QQ.f) {
                    FB(class_1297Var, this.QQ.a());
                }
            }
            RenderSystem.enableDepthTest();
        }
        if (this.ud.f && Bh.field_1690.method_31044().method_31034()) {
            class_1799 class_1799VarMethod_6047 = Bh.field_1724.method_6047();
            class_1799 class_1799VarMethod_6079 = Bh.field_1724.method_6079();
            if ((class_1799VarMethod_6047.method_7909() instanceof class_1753) || (class_1799VarMethod_6047.method_7909() instanceof class_1764) || FD(class_1799VarMethod_6047.method_7909()) || a.a.a.b.a.a.c.u.Pm.EH()) {
                class_1268Var = class_1268.field_5808;
            } else if (!(class_1799VarMethod_6079.method_7909() instanceof class_1753) && !(class_1799VarMethod_6079.method_7909() instanceof class_1764) && !FD(class_1799VarMethod_6079.method_7909())) {
                return;
            } else {
                class_1268Var = class_1268.field_5810;
            }
            RenderSystem.disableDepthTest();
            boolean zBooleanValue = ((Boolean) Bh.field_1690.method_42448().method_41753()).booleanValue();
            Bh.field_1690.method_42448().method_41748(false);
            double dH = C0030a.h(Bh.field_1724.field_6014, Bh.field_1724.method_23317(), Bh.method_60646().method_60637(true));
            double dH2 = C0030a.h(Bh.field_1724.field_6036, Bh.field_1724.method_23318(), Bh.method_60646().method_60637(true));
            double dH3 = C0030a.h(Bh.field_1724.field_5969, Bh.field_1724.method_23321(), Bh.method_60646().method_60637(true));
            if ((!(class_1799VarMethod_6079.method_7909() instanceof class_1764) || class_1890.method_8225((class_6880) Bh.field_1687.method_30349().method_30530(class_1893.field_9108.method_58273()).method_40264(class_1893.field_9108).get(), class_1799VarMethod_6079) == 0) && (!(class_1799VarMethod_6047.method_7909() instanceof class_1764) || class_1890.method_8225((class_6880) Bh.field_1687.method_30349().method_30530(class_1893.field_9108.method_58273()).method_40264(class_1893.field_9108).get(), class_1799VarMethod_6047) == 0)) {
                FC(class_1268Var == class_1268.field_5810 ? class_1799VarMethod_6079.method_7909() : class_1799VarMethod_6047.method_7909(), Bh.field_1724.method_36454(), dH, dH2, dH3);
            } else {
                FC(class_1268Var == class_1268.field_5810 ? class_1799VarMethod_6079.method_7909() : class_1799VarMethod_6047.method_7909(), Bh.field_1724.method_36454() - 10.0f, dH, dH2, dH3);
                FC(class_1268Var == class_1268.field_5810 ? class_1799VarMethod_6079.method_7909() : class_1799VarMethod_6047.method_7909(), Bh.field_1724.method_36454(), dH, dH2, dH3);
                FC(class_1268Var == class_1268.field_5810 ? class_1799VarMethod_6079.method_7909() : class_1799VarMethod_6047.method_7909(), Bh.field_1724.method_36454() + 10.0f, dH, dH2, dH3);
            }
            Bh.field_1690.method_42448().method_41748(Boolean.valueOf(zBooleanValue));
            RenderSystem.enableDepthTest();
        }
    }

    public I() {
        super((String) FH((char) (-1939931136)), a.a.a.b.a.h.eH);
        this.ud = by(new a.a.a.b.a.b.b.a((String) FH((char) (-351076351)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.QO = by(new a.a.a.b.a.b.b.a((String) FH((char) (-667287550)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.QP = by(new a.a.a.b.a.b.b.a((String) FH((char) (-372441085)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.QQ = by(new a.a.a.b.a.b.b.a((String) FH((char) (-114098172)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        aU((String) FH((char) 889585669));
    }

    private static native Object FH(char c);
}
