package a.a.a.b.a.a.f;

import a.a.a.a.a.a.C0010g;
import a.a.a.a.b.a.C0030a;
import a.a.a.b.a.a.i.C0167h;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1087;
import net.minecraft.class_124;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_243;
import net.minecraft.class_308;
import net.minecraft.class_327;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_9304;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/N.class */
public class N extends a.a.a.b.a.b {
    final a.a.a.b.a.b.b.a SJ;
    final a.a.a.b.a.b.b.f Ta;
    final a.a.a.b.a.b.b.d SU;
    final a.a.a.b.a.b.b.a SD;
    final a.a.a.b.a.b.b.a SH;
    final a.a.a.b.a.b.b.f Tb;
    final a.a.a.b.a.b.b.a SG;
    final a.a.a.b.a.b.b.d SO;
    public static N SC;
    final a.a.a.b.a.b.b.f SZ;
    final a.a.a.b.a.b.b.a SI;
    final a.a.a.b.a.b.b.d SP;
    final a.a.a.b.a.b.b.d SR;
    final a.a.a.b.a.b.b.f SM;
    final a.a.a.b.a.b.b.d SK;
    final a.a.a.b.a.b.b.f SX;
    final a.a.a.b.a.b.b.d SQ;
    final a.a.a.b.a.b.b.d SY;
    final a.a.a.b.a.b.b.a SE;
    final a.a.a.b.a.b.b.d SS;
    final DecimalFormat dT;
    final a.a.a.b.a.b.b.a SF;
    final a.a.a.b.a.b.b.d ST;
    final a.a.a.b.a.b.b.d SV;
    final a.a.a.b.a.b.b.d SN;
    final a.a.a.b.a.b.b.d SW;
    final a.a.a.b.a.b.b.d SL;
    public static boolean $skidonion$1950435996;

    private void Hk(String info, float width, class_1657 entity, double x, double y, double z, class_4184 camera, class_4587 matrices) {
        class_243 class_243VarMethod_19326 = camera.method_19326();
        double dMethod_17682 = y + ((double) entity.method_17682()) + ((double) (entity.method_5715() ? 0.4f : 0.43f)) + ((double) this.Tb.P());
        float fP = (float) (((double) ((-0.025f) * this.SX.P())) + ((!this.SY.u() || class_243VarMethod_19326.method_1028(x, dMethod_17682, z) <= ((double) (this.Ta.P() * this.Ta.P()))) ? 0.0d : (Math.sqrt(class_243VarMethod_19326.method_1028(x, dMethod_17682, z)) - ((double) this.Ta.P())) * (-0.0024999999441206455d) * ((double) this.SZ.P())));
        matrices.method_22903();
        matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
        matrices.method_22907(class_7833.field_40716.rotationDegrees(camera.method_19330() + 180.0f));
        matrices.method_22904(x - class_243VarMethod_19326.method_10216(), (dMethod_17682 - class_243VarMethod_19326.method_10214()) + ((double) (((fP / (-0.025f)) - 1.0f) / 4.0f)), z - class_243VarMethod_19326.method_10215());
        matrices.method_22907(class_7833.field_40716.rotationDegrees(-camera.method_19330()));
        matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
        matrices.method_22905(fP, fP, -1.0f);
        if (this.SJ.f) {
            Objects.requireNonNull(Bh.field_1772);
            a.a.a.a.b.b.c.dI(matrices, (-width) - 2.0f, -1.0f, (width * 2.0f) + 3.0f, 10.0f, this.SJ.a());
        }
        Hl(matrices, info, -width, 0.0f, Hv(entity));
        if (this.SK.u()) {
            Hm(matrices, entity);
        }
        matrices.method_22909();
    }

    private float Hr(int n) {
        if (!this.SN.u() || n <= 2) {
            return 0.0f;
        }
        return (-2.0f) - ((n - 3) * 4.5f);
    }

    private void Hn(class_4587 matrixStack, class_1799 stack, float x, float y) {
        matrixStack.method_22903();
        matrixStack.method_46416(x, y, 0.0f);
        matrixStack.method_46416(8.0f, 8.0f, 0.0f);
        matrixStack.method_22905(16.0f, 16.0f, 1.0E-8f);
        matrixStack.method_34425(new Matrix4f().scaling(1.0f, -1.0f, 1.0f));
        class_308.method_24210();
        class_1087 class_1087VarMethod_4019 = Bh.method_1480().method_4019(stack, Bh.field_1687, (class_1309) null, 0);
        class_4597.class_4598 class_4598VarMethod_23000 = Bh.method_22940().method_23000();
        Bh.method_1480().method_23179(stack, class_811.field_4317, false, matrixStack, class_4598VarMethod_23000, 16711680, class_4608.field_21444, class_1087VarMethod_4019);
        class_4598VarMethod_23000.method_22993();
        class_308.method_24211();
        matrixStack.method_22909();
    }

    @a.a.a.a.a.b.b
    public void or(C0010g event) {
        if (Bh.field_1773 == null || Bh.method_1560() == null) {
            return;
        }
        class_4184 class_4184VarMethod_19418 = Bh.field_1773.method_19418();
        RenderSystem.enableBlend();
        GL11.glDepthFunc(519);
        try {
            class_4587 class_4587Var = new class_4587();
            for (class_746 class_746Var : new ArrayList(Addon.x.tm())) {
                if (this.SG.f || class_746Var.method_5805()) {
                    if (class_746Var != Bh.field_1724 || !Bh.field_1690.method_31044().method_31034()) {
                        if (this.SF.f || !class_746Var.method_5767()) {
                            String strHt = Ht(class_746Var);
                            class_243 class_243VarM = C0030a.m(class_746Var, event.c);
                            Hk(strHt, Bh.field_1772.method_1727(strHt) / 2.0f, class_746Var, class_243VarM.method_10216(), class_243VarM.method_10214(), class_243VarM.method_10215(), class_4184VarMethod_19418, class_4587Var);
                        }
                    }
                }
            }
        } finally {
            GL11.glDepthFunc(515);
            RenderSystem.disableBlend();
        }
    }

    static {
        ___.___(410, N.class);
        ____.___410_40(N.class);
    }

    public N() {
        super((String) Hx((char) (-564461568)), (String) Hx((char) (-1044578303)), a.a.a.b.a.h.eH);
        this.SD = by(new a.a.a.b.a.b.b.a((String) Hx((char) (-1681129470)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)));
        this.SE = by(new a.a.a.b.a.b.b.a((String) Hx((char) (-146341885)), new Color(155, 155, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.SF = by(new a.a.a.b.a.b.b.a((String) Hx((char) (-345964540)), new Color(200, 200, 200)).f(true));
        this.SG = by(new a.a.a.b.a.b.b.a((String) Hx((char) 274989061), new Color(180, 0, 0)).f(true));
        this.SH = by(new a.a.a.b.a.b.b.a((String) Hx((char) 803471366), new Color(200, 200, 0)).f(true));
        this.SI = by(new a.a.a.b.a.b.b.a((String) Hx((char) (-2129723385)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0)).f(true)).l((String) Hx((char) (-1650130936)));
        this.SJ = by(new a.a.a.b.a.b.b.a((String) Hx((char) (-395247607)), new Color(0, 0, 0, 100)).f(true));
        this.SK = bA(new a.a.a.b.a.b.b.d((String) Hx((char) 1994981386), true).B());
        String str = (String) Hx((char) (-2109997045));
        a.a.a.b.a.b.b.d dVar = this.SK;
        Objects.requireNonNull(dVar);
        this.SL = bA(new a.a.a.b.a.b.b.d(str, true, dVar::y));
        String str2 = (String) Hx((char) (-1546649588));
        a.a.a.b.a.b.b.d dVar2 = this.SK;
        Objects.requireNonNull(dVar2);
        this.SM = bz(new a.a.a.b.a.b.b.f(str2, -20.0d, -30.0d, 10.0d, 0.01d, dVar2::y));
        this.SN = bA(new a.a.a.b.a.b.b.d((String) Hx((char) (-348258291)), true));
        this.SO = bA(new a.a.a.b.a.b.b.d((String) Hx((char) (-84934642)), true).B());
        String str3 = (String) Hx((char) 466026511);
        a.a.a.b.a.b.b.d dVar3 = this.SO;
        Objects.requireNonNull(dVar3);
        this.SP = bA(new a.a.a.b.a.b.b.d(str3, true, dVar3::y));
        this.SQ = bA(new a.a.a.b.a.b.b.d((String) Hx((char) 398458896), false));
        this.SR = bA(new a.a.a.b.a.b.b.d((String) Hx((char) (-1107361775)), false));
        this.SS = bA(new a.a.a.b.a.b.b.d((String) Hx((char) 1096417298), false));
        this.ST = bA(new a.a.a.b.a.b.b.d((String) Hx((char) (-79626221)), true));
        this.SU = bA(new a.a.a.b.a.b.b.d((String) Hx((char) (-1021902828)), true));
        this.SV = bA(new a.a.a.b.a.b.b.d((String) Hx((char) (-627179499)), false));
        this.SW = bA(new a.a.a.b.a.b.b.d((String) Hx((char) (-964886506)), false)).l((String) Hx((char) 344457239));
        this.SX = bz(new a.a.a.b.a.b.b.f((String) Hx((char) 800325656), 1.0d, 0.0d, 3.0d, 0.1d));
        this.SY = bA(new a.a.a.b.a.b.b.d((String) Hx((char) 965279769), true).B());
        String str4 = (String) Hx((char) 1226178586);
        a.a.a.b.a.b.b.d dVar4 = this.SY;
        Objects.requireNonNull(dVar4);
        this.SZ = bz(new a.a.a.b.a.b.b.f(str4, 1.0d, 0.0d, 3.0d, 0.1d, dVar4::y));
        String str5 = (String) Hx((char) (-1420623845));
        a.a.a.b.a.b.b.d dVar5 = this.SY;
        Objects.requireNonNull(dVar5);
        this.Ta = bz(new a.a.a.b.a.b.b.f(str5, 6.0d, 0.0d, 20.0d, 0.1d, dVar5::y));
        this.Tb = bz(new a.a.a.b.a.b.b.f((String) Hx((char) 1562837020), 0.0d, -3.0d, 3.0d, 0.01d));
        this.dT = new DecimalFormat((String) Hx((char) 938213405));
        aU((String) Hx((char) 1744044062));
        SC = this;
    }

    private void Ho(class_4587 matrixStack, class_1799 stack, float x, float y) {
        matrixStack.method_22903();
        if (stack.method_7947() != 1) {
            String strValueOf = String.valueOf(stack.method_7947());
            Hl(matrixStack, strValueOf, (x + 17.0f) - Bh.field_1772.method_1727(strValueOf), y + 9.0f, -1);
        }
        if (stack.method_31578() || (stack.method_7963() && this.SP.u())) {
            int iMethod_31579 = stack.method_31579();
            int iMethod_31580 = stack.method_31580();
            float f = x + 2.0f;
            float f2 = y + 13.0f;
            a.a.a.a.b.b.c.dH(matrixStack, f, f2, 13.0f, 2.0f, -16777216);
            a.a.a.a.b.b.c.dH(matrixStack, f, f2, iMethod_31579, 1.0f, iMethod_31580 | (-16777216));
        }
        matrixStack.method_22909();
    }

    private void Hq(class_4587 matrixStack, class_1799 itemStack, float x, float y) {
        if (itemStack.method_7909() == class_1802.field_8367) {
            Hl(matrixStack, (String) Hx((char) (-739311585)), x * 2.0f, y * 2.0f, -3977663);
            return;
        }
        if (itemStack.method_7942()) {
            class_9304 class_9304VarMethod_57532 = class_1890.method_57532(itemStack);
            float f = 0.0f;
            for (class_6880 class_6880Var : class_9304VarMethod_57532.method_57534()) {
                int iMethod_57536 = class_9304VarMethod_57532.method_57536(class_6880Var);
                StringBuilder sb = new StringBuilder();
                String strReplace = ((class_1887) class_6880Var.comp_349()).toString().replace((String) Hx((char) (-216203232)), (String) Hx((char) 295501857));
                if (strReplace.contains((String) Hx((char) (-145555422)))) {
                    sb.append((String) Hx((char) (-1940651997)));
                } else if (strReplace.contains((String) Hx((char) 1241776164))) {
                    sb.append((String) Hx((char) (-1049690075)));
                } else {
                    int i = iMethod_57536 > 1 ? 2 : 3;
                    if (strReplace.length() > i) {
                        strReplace = strReplace.substring(0, i);
                    }
                    sb.append(strReplace);
                    sb.append(iMethod_57536);
                }
                Hl(matrixStack, sb.toString(), x * 2.0f, (y + f) * 2.0f, -1);
                f -= 4.5f;
            }
        }
    }

    private void Hs(class_4587 matrixStack, class_1799 itemStack, float y) {
        String string = itemStack.method_7964().getString();
        Hl(matrixStack, string, (0.0f - (Bh.field_1772.method_1727(string) / 4.0f)) * 2.0f, y * 2.0f, -1);
    }

    private void Hm(class_4587 matrixStack, class_1657 player) {
        CopyOnWriteArrayList<class_1799> copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (!player.method_6079().method_7960()) {
            copyOnWriteArrayList.add(player.method_6079());
        }
        player.method_31548().field_7548.forEach(armorStack -> {
            if (armorStack.method_7960()) {
                return;
            }
            copyOnWriteArrayList.add(player == Bh.field_1724 ? a.a.a.a.b.b.e.e(armorStack) : armorStack);
        });
        if (!player.method_6047().method_7960()) {
            copyOnWriteArrayList.add(player.method_6047());
        }
        Collections.reverse(copyOnWriteArrayList);
        float f = 0.0f;
        int iMethod_57541 = 0;
        for (class_1799 class_1799Var : copyOnWriteArrayList) {
            f -= 8.0f;
            if (class_1799Var.method_58657().method_57541() > iMethod_57541) {
                iMethod_57541 = class_1799Var.method_58657().method_57541();
            }
        }
        float fP = this.SM.P();
        for (class_1799 class_1799Var2 : copyOnWriteArrayList) {
            GL11.glDepthFunc(519);
            if (this.SL.u()) {
                Hn(matrixStack, class_1799Var2, f, fP + 1.0f);
            }
            Ho(matrixStack, class_1799Var2, f, fP + 2.5f);
            matrixStack.method_22905(0.5f, 0.5f, 0.5f);
            if (this.SO.u()) {
                Hp(matrixStack, class_1799Var2, f + 2.0f, fP + 11.5f);
            }
            if (this.SN.u()) {
                Hq(matrixStack, class_1799Var2, f + 2.0f, fP + 7.0f);
            }
            matrixStack.method_22905(2.0f, 2.0f, 2.0f);
            f += 16.0f;
            GL11.glDepthFunc(515);
        }
        class_1799 class_1799VarMethod_6047 = player.method_6047();
        if (class_1799VarMethod_6047.method_7960()) {
            return;
        }
        matrixStack.method_22905(0.5f, 0.5f, 0.5f);
        if (this.SQ.u()) {
            Hs(matrixStack, class_1799VarMethod_6047, (fP - 4.5f) + Hr(iMethod_57541));
        }
        matrixStack.method_22905(2.0f, 2.0f, 2.0f);
    }

    private void Hl(class_4587 matrices, String info, float x, float y, int color) {
        class_4597.class_4598 class_4598VarMethod_23000 = Bh.method_22940().method_23000();
        Bh.field_1772.method_27521(info, x, y, color, false, matrices.method_23760().method_23761(), class_4598VarMethod_23000, class_327.class_6415.field_33994, 0, 15728880);
        class_4598VarMethod_23000.method_22993();
    }

    private int Hv(class_1657 player) {
        if (a.a.a.c.a.C.am(player.method_7334().getName())) {
            return -7278960;
        }
        if (this.SE.f && player.method_5476() != null && Addon.p.au(player)) {
            return this.SE.a().getRGB();
        }
        if ((a.a.a.b.a.a.i.K.Rv.bb() && a.a.a.b.a.a.i.K.Rv.FX(player)) || Addon.q.M(player)) {
            return this.SI.a().getRGB();
        }
        if (this.SF.f && player.method_5767()) {
            return this.SF.a().getRGB();
        }
        if (this.SH.f && player.method_5715()) {
            return this.SH.a().getRGB();
        }
        return !player.method_5805() ? this.SG.a().getRGB() : this.SD.a().getRGB();
    }

    private String Hu(class_1657 entity) {
        class_124 class_124Var;
        if (Bh.method_1562() == null) {
            return (String) Hx((char) 1276313638);
        }
        class_640 class_640VarMethod_2871 = Bh.method_1562().method_2871(entity.method_5667());
        if (class_640VarMethod_2871 == null) {
            return (String) Hx((char) (-1538981850));
        }
        int iMethod_2959 = class_640VarMethod_2871.method_2959();
        if (iMethod_2959 >= 200) {
            class_124Var = class_124.field_1061;
        } else {
            class_124Var = iMethod_2959 >= 100 ? class_124.field_1054 : class_124.field_1060;
        }
        return class_124Var.toString() + iMethod_2959;
    }

    private void Hp(class_4587 matrixStack, class_1799 itemStack, float x, float y) {
        if (itemStack.method_7963()) {
            int iMethod_7936 = itemStack.method_7936();
            int iMethod_7919 = itemStack.method_7919();
            Hl(matrixStack, ((int) (((iMethod_7936 - iMethod_7919) / iMethod_7936) * 100.0f)) + "%", x * 2.0f, y * 2.0f, a.a.a.a.b.b.l.b(((iMethod_7936 - iMethod_7919) / iMethod_7936) * 120.0f, 100.0f, 50.0f, 1.0f).getRGB());
        }
    }

    private String Ht(class_1657 player) {
        int iPe;
        class_124 class_124Var;
        StringBuilder sb = new StringBuilder();
        if (this.SS.u()) {
            if (player.method_7337()) {
                sb.append(class_124.field_1065);
                sb.append((String) Hx((char) 1892089895));
            } else if (player.method_7325()) {
                sb.append(class_124.field_1080);
                sb.append((String) Hx((char) 1410596904));
            } else {
                sb.append(class_124.field_1067);
                sb.append((String) Hx((char) 721551401));
            }
        }
        if (this.ST.u()) {
            sb.append(Hu(player));
            sb.append((String) Hx((char) (-1719205846)));
            sb.append(class_124.field_1070);
        }
        String string = player.method_5477().getString();
        sb.append(a.a.a.b.a.a.i.K.Rv.Gk(string));
        sb.append(string);
        sb.append((String) Hx((char) (-676659157)));
        if (this.SR.u()) {
            sb.append((String) Hx((char) (-1395064788)));
            sb.append(player.method_5628());
            sb.append((String) Hx((char) 680919083));
        }
        if (this.SU.u()) {
            double dMethod_6032 = player.method_6032() + player.method_6067();
            if (dMethod_6032 > 18.0d) {
                class_124Var = class_124.field_1060;
            } else if (dMethod_6032 > 16.0d) {
                class_124Var = class_124.field_1077;
            } else if (dMethod_6032 > 12.0d) {
                class_124Var = class_124.field_1054;
            } else if (dMethod_6032 > 8.0d) {
                class_124Var = class_124.field_1065;
            } else {
                class_124Var = dMethod_6032 > 4.0d ? class_124.field_1061 : class_124.field_1079;
            }
            class_124 class_124Var2 = class_124Var;
            String str = this.dT.format(dMethod_6032);
            sb.append(class_124Var2);
            sb.append(str);
            sb.append((String) Hx((char) (-2000093141)));
        }
        if (this.SV.u() && (iPe = Addon.o.pe(player)) > 0) {
            sb.append(C0167h.kS(iPe));
            sb.append(-iPe);
            sb.append((String) Hx((char) 1567817771));
        }
        if (this.SW.u() && Addon.g.iy(player) > 0) {
            sb.append(class_124.field_1075);
            sb.append(Addon.g.iy(player) / 20);
            sb.append((String) Hx((char) (-761462741)));
        }
        return sb.toString().trim();
    }

    private static native Object Hx(char c);
}
