package a.a.a.b.c;

import a.a.a.a.b.a.w;
import a.a.a.a.b.b.n;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.C0173n;
import a.a.a.b.a.a.i.EnumC0171l;
import a.a.a.b.a.a.i.O;
import a.a.a.b.a.a.i.R;
import a.a.a.b.a.a.i.u;
import a.a.a.b.c.b.a.k;
import a.a.a.c.a.l;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/i.class */
public class i extends class_437 {
    private float r;
    private float q;
    private final Random u;
    private float o;
    public static boolean z;
    private static i m;
    private String x;
    private float C;
    private boolean y;
    private float s;
    private boolean t;
    private float B;
    private float A;
    private final ArrayList v;
    private final ArrayList n;
    private float p;
    private final a.a.a.b.c.b.a.f w;
    static Object D;

    private void p() {
        m = this;
    }

    public boolean method_25406(double mouseX, double mouseY, int releaseButton) {
        if (releaseButton == 0) {
            z = false;
        }
        if (C0170k.lH().md() && d.a().b() && d.a().E((int) mouseX, (int) mouseY, releaseButton)) {
            return super.method_25406(mouseX, mouseY, releaseButton);
        }
        boolean zMc = C0170k.lH().mc();
        s().forEach(components -> {
            components.oa(zMc ? w(mouseX) : (int) mouseX, zMc ? x(mouseY) : (int) mouseY, releaseButton);
        });
        return super.method_25406(mouseX, mouseY, releaseButton);
    }

    public boolean method_25421() {
        return false;
    }

    public static i o() {
        if (m == null) {
            m = new i();
        }
        return m;
    }

    public void q(boolean layoutCorrected) {
        this.t = layoutCorrected;
    }

    private int x(double y) {
        return (int) Math.round(((double) this.C) + ((y - ((double) this.C)) / ((double) this.A)));
    }

    public static boolean n() {
        return m != null;
    }

    private boolean r() {
        return C0173n.rD != null && C0173n.rD.bb();
    }

    private b H(int w, int h, boolean randomY) {
        return new b(this.u.nextInt(Math.max(1, w)), randomY ? this.u.nextInt(Math.max(1, h)) : (-5.0f) - (this.u.nextFloat() * 20.0f), this.u.nextFloat() * 6.2831855f, 10.0f + (this.u.nextFloat() * 40.0f), 0.55f + (this.u.nextFloat() * 1.05f), 0.6f + (this.u.nextFloat() * 1.2f));
    }

    private void D(class_332 context, int panelX, int panelY, int panelW, int panelH) {
        if (panelW <= 0 || panelH <= 0) {
            return;
        }
        float fMj = (float) C0170k.lH().mj();
        if (fMj <= 0.01f) {
            return;
        }
        float fSin = 0.75f + (0.25f * ((float) Math.sin(System.currentTimeMillis() / 900.0d)));
        float fCurrentTimeMillis = (System.currentTimeMillis() / 100.0f) % 14;
        int rgb = new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (26.0f * fSin * fMj)))).getRGB();
        float f = panelX - fCurrentTimeMillis;
        while (true) {
            float f2 = f;
            if (f2 >= panelX + panelW) {
                break;
            }
            a.a.a.a.b.b.c.dF(context.method_51448(), f2, panelY, f2, panelY + panelH, rgb);
            f = f2 + 14;
        }
        float f3 = panelY - fCurrentTimeMillis;
        while (true) {
            float f4 = f3;
            if (f4 >= panelY + panelH) {
                int iMax = Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (70.0f * fMj)));
                float fCurrentTimeMillis2 = panelY + ((System.currentTimeMillis() / 12.0f) % panelH);
                a.a.a.a.b.b.c.dF(context.method_51448(), panelX, fCurrentTimeMillis2, panelX + panelW, fCurrentTimeMillis2, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, iMax).getRGB());
                int rgb2 = new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (140.0f * fSin * fMj)))).getRGB();
                float f5 = panelX + (panelW / 2.0f) + (this.o * 2.0f);
                float f6 = panelY + (panelH / 2.0f) + (this.p * 2.0f);
                a.a.a.a.b.b.c.dF(context.method_51448(), f5 - 8.0f, f6, f5 + 8.0f, f6, rgb2);
                a.a.a.a.b.b.c.dF(context.method_51448(), f5, f6 - 8.0f, f5, f6 + 8.0f, rgb2);
                float f7 = panelX;
                float f8 = panelY;
                float f9 = panelX + panelW;
                float f10 = panelY + panelH;
                a.a.a.a.b.b.c.dF(context.method_51448(), f7, f8, f7 + 6, f8, rgb2);
                a.a.a.a.b.b.c.dF(context.method_51448(), f7, f8, f7, f8 + 6, rgb2);
                a.a.a.a.b.b.c.dF(context.method_51448(), f9 - 6, f8, f9, f8, rgb2);
                a.a.a.a.b.b.c.dF(context.method_51448(), f9, f8, f9, f8 + 6, rgb2);
                a.a.a.a.b.b.c.dF(context.method_51448(), f7, f10 - 6, f7, f10, rgb2);
                a.a.a.a.b.b.c.dF(context.method_51448(), f7, f10, f7 + 6, f10, rgb2);
                a.a.a.a.b.b.c.dF(context.method_51448(), f9 - 6, f10, f9, f10, rgb2);
                a.a.a.a.b.b.c.dF(context.method_51448(), f9, f10 - 6, f9, f10, rgb2);
                return;
            }
            a.a.a.a.b.b.c.dF(context.method_51448(), panelX, f4, panelX + panelW, f4, rgb);
            f3 = f4 + 14;
        }
    }

    public i() {
        super(class_2561.method_43470((String) V((char) 983236608)));
        this.n = new ArrayList();
        this.t = true;
        this.u = new Random();
        this.v = new ArrayList();
        this.w = new a.a.a.b.c.b.a.f();
        this.x = (String) V((char) (-1388511231));
        this.y = false;
        this.A = 1.0f;
        p();
        v();
    }

    public boolean method_25403(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        return super.method_25403(mouseX, mouseY, button, deltaX, deltaY);
    }

    private void y() {
        boolean zMc = C0170k.lH().mc();
        int iMethod_4486 = a.a.a.a.b.a.Bh.method_22683().method_4486();
        this.w.uu(iMethod_4486 / 2.0f, zMc ? 10.0f : 2.0f);
        this.w.sA(zMc ? 26 : 20);
        if (zMc) {
            this.w.sz(Math.max(1, Math.min(avcodec.AV_CODEC_ID_LSCR, iMethod_4486 - 24)));
        }
    }

    public void u(a.a.a.b.a.b module) {
        Iterator it = A().iterator();
        while (it.hasNext()) {
            for (k kVar : ((a.a.a.b.c.b.a) it.next()).sH()) {
                if (kVar.KN() == module) {
                    kVar.KB();
                }
            }
        }
    }

    private void B() {
        String lowerCase = this.x.toLowerCase();
        for (a.a.a.b.c.b.a aVar : this.n) {
            boolean z2 = false;
            for (k kVar : aVar.sH()) {
                if (lowerCase.isEmpty() || kVar.KN().gR().toLowerCase().contains(lowerCase) || kVar.KN().aX().contains(lowerCase)) {
                    kVar.sE(false);
                    z2 = true;
                } else {
                    kVar.sE(true);
                    kVar.sG();
                }
            }
            boolean zSD = aVar.sD();
            aVar.sE(!z2);
            if (!lowerCase.isEmpty() && !z2) {
                aVar.sG();
            } else if (lowerCase.isEmpty() && zSD) {
                aVar.sG();
            }
        }
    }

    private void v() {
        this.n.clear();
        int iQ = C0170k.lH() != null ? C0170k.lH().lB.Q() : 101;
        int iQ2 = C0170k.lH() != null ? C0170k.lH().lA.Q() : 93;
        int iMax = Math.max(iQ, iQ2);
        int iMg = iMax + C0170k.lH().mg();
        int length = a.a.a.b.a.h.values().length;
        int iRound = 10;
        int iRound2 = 4;
        if (a.a.a.a.b.a.Bh != null && a.a.a.a.b.a.Bh.method_22683() != null) {
            int iMethod_4486 = a.a.a.a.b.a.Bh.method_22683().method_4486();
            int iMethod_4502 = a.a.a.a.b.a.Bh.method_22683().method_4502();
            iRound = Math.round((iMethod_4486 - ((length * iMax) + ((length - 1) * C0170k.lH().mg()))) / 2.0f);
            iRound2 = Math.round(iMethod_4502 / 6.0f);
            this.t = true;
        }
        int iRound3 = Math.round((iMax - iQ2) / 2.0f);
        int i = iRound - iMg;
        for (a.a.a.b.a.h hVar : a.a.a.b.a.h.values()) {
            i += iMg;
            this.n.add(new f(this, hVar.toString(), hVar, i + iRound3, iRound2, true, hVar));
        }
        this.n.forEach(components -> {
            components.sH().sort(Comparator.comparing((v0) -> {
                return v0.gR();
            }));
        });
        this.w.CY();
    }

    private void F(class_332 context) {
        C0170k c0170kLH = C0170k.lH();
        if (c0170kLH == null || !c0170kLH.lZ.u()) {
            if (this.v.isEmpty()) {
                return;
            }
            this.v.clear();
            return;
        }
        float fMj = (float) c0170kLH.mj();
        if (fMj <= 0.01f) {
            return;
        }
        int iMethod_51421 = context.method_51421();
        int iMethod_51443 = context.method_51443();
        int iMax = Math.max(0, c0170kLH.mb.Q());
        while (this.v.size() < iMax) {
            this.v.add(H(iMethod_51421, iMethod_51443, true));
        }
        while (this.v.size() > iMax) {
            this.v.removeLast();
        }
        float fUU = w.uU();
        if (fUU <= 0.0f) {
            fUU = 0.016f;
        }
        float fP = c0170kLH.mc.P();
        float fP2 = c0170kLH.md.P();
        float fP3 = c0170kLH.mf.P();
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) Math.round(((double) c0170kLH.me.Q()) * ((double) fMj)))));
        for (int i = 0; i < this.v.size(); i++) {
            b bVar = (b) this.v.get(i);
            bVar.b += fP * bVar.e * fUU;
            bVar.f167a += (fP3 * fUU) + (((float) Math.sin((bVar.b * 0.02f) + bVar.c)) * bVar.d * fUU);
            float fMax = Math.max(0.3f, fP2 * bVar.f);
            if (bVar.b > iMethod_51443 + fMax + 2.0f || bVar.f167a < -10.0f || bVar.f167a > iMethod_51421 + 10.0f) {
                this.v.set(i, H(iMethod_51421, iMethod_51443, false));
            } else if (c0170kLH.ma.al() == O.nW) {
                a.a.a.a.b.b.c.dO(context.method_51448(), bVar.f167a, bVar.b, fMax, color, 16);
            } else {
                G(context.method_51448(), bVar.f167a, bVar.b, fMax, color.getRGB(), bVar.c + (bVar.b * 0.01f));
            }
        }
    }

    public int E() {
        return (-C0170k.lH().lD.Q()) - 6;
    }

    private int w(double x) {
        return (int) Math.round(((double) this.B) + ((x - ((double) this.B)) / ((double) this.A)));
    }

    public final ArrayList A() {
        return this.n;
    }

    public boolean method_25400(char chr, int modifiers) {
        if (C0170k.lH().md() && d.a().b()) {
            for (a.a.a.b.c.b.b bVar : d.a().f()) {
                if (!bVar.sB()) {
                    bVar.oj(chr, modifiers);
                }
            }
            return super.method_25400(chr, modifiers);
        }
        if (!this.y) {
            s().forEach(component -> {
                component.oj(chr, modifiers);
            });
            return super.method_25400(chr, modifiers);
        }
        if (chr != '\b' && chr != 27) {
            this.w.CX(this.w.CW() + String.valueOf(chr));
            this.x = this.w.CW();
            B();
        }
        return super.method_25400(chr, modifiers);
    }

    private void G(class_4587 matrices, float x, float y, float r, int color, float rotation) {
        float f = r * 0.45f;
        for (int i = 0; i < 3; i++) {
            double d = ((double) rotation) + (((double) i) * 1.0471975511965976d);
            float fCos = ((float) Math.cos(d)) * r;
            float fSin = ((float) Math.sin(d)) * r;
            a.a.a.a.b.b.c.dF(matrices, x - fCos, y - fSin, x + fCos, y + fSin, color);
            float f2 = x + (fCos * 0.65f);
            float f3 = y + (fSin * 0.65f);
            a.a.a.a.b.b.c.dF(matrices, f2, f3, f2 + (((float) Math.cos(d + 0.5235987755982988d)) * f), f3 + (((float) Math.sin(d + 0.5235987755982988d)) * f), color);
            a.a.a.a.b.b.c.dF(matrices, f2, f3, f2 + (((float) Math.cos(d - 0.5235987755982988d)) * f), f3 + (((float) Math.sin(d - 0.5235987755982988d)) * f), color);
            double d2 = d + 3.141592653589793d;
            float f4 = x - (fCos * 0.65f);
            float f5 = y - (fSin * 0.65f);
            a.a.a.a.b.b.c.dF(matrices, f4, f5, f4 + (((float) Math.cos(d2 + 0.5235987755982988d)) * f), f5 + (((float) Math.sin(d2 + 0.5235987755982988d)) * f), color);
            a.a.a.a.b.b.c.dF(matrices, f4, f5, f4 + (((float) Math.cos(d2 - 0.5235987755982988d)) * f), f5 + (((float) Math.sin(d2 - 0.5235987755982988d)) * f), color);
        }
    }

    public void z() {
        this.w.CY();
        this.x = (String) V((char) 1779695617);
        if (C0170k.lH().mC.u()) {
            this.y = true;
            this.w.CV(true);
        }
        B();
    }

    public boolean method_25402(double mouseX, double mouseY, int clickedButton) {
        int iX;
        if (clickedButton == 0) {
            z = true;
        }
        if (C0170k.lH().md() && d.a().b()) {
            if (d.a().D((int) mouseX, (int) mouseY, clickedButton)) {
                return super.method_25402(mouseX, mouseY, clickedButton);
            }
            d.a().i();
            return super.method_25402(mouseX, mouseY, clickedButton);
        }
        boolean zMc = C0170k.lH().mc();
        if (zMc) {
            iX = x(mouseY);
        } else {
            iX = C0170k.lH().mi() ? (int) mouseY : (int) (((float) mouseY) - ((1.0f - ((float) C0170k.lH().mD)) * 20.0f));
        }
        int i = iX;
        int iW = zMc ? w(mouseX) : (int) mouseX;
        y();
        if (clickedButton == 0 || clickedButton == 1) {
            if (this.w.sJ((int) mouseX, zMc ? (int) mouseY : i)) {
                this.y = true;
                this.w.CV(true);
            } else {
                this.y = false;
                this.w.CV(false);
            }
        }
        if (!this.y) {
            s().forEach(components -> {
                components.cf(iW, i, clickedButton);
            });
        }
        return super.method_25402(mouseX, mouseY, clickedButton);
    }

    private Stream s() {
        return r() ? this.n.stream().filter(c -> {
            return c.aZ() == a.a.a.b.a.h.eN;
        }) : this.n.stream().filter(c2 -> {
            return c2.aZ() != a.a.a.b.a.h.eN;
        });
    }

    static {
        int i;
        byte[] bytes = "èÀ\u0017¿\u0091²8ë´òdì1¨¥jÙÏïoåÑ!\u00ad½½ÂXÆX\u0018k¯kä¡oí\u008bÎo³Ë\u0011²=t\\*Éæø\u0089I\u0097Oba¦\u0090m\u009f¥ÆÆlVeý85lÞÓÊêU\u0095v\u000e\u009a|ÂÚ\u0086Ë\u0081Ãß<\u001f<Á3ä\u001dÊî¥ÚÍñûÙà¹½ä2æ'\u001d¶º'\u0096\u0080íñàòíz\u001f7\u0015j\u0017YÁ\\:m~5&ª±WÆ\u00advÝæ\":\u0017& \u0015sÕJ\u0083ôx\u008dù¤¹\u0000ÕºiÌe\u0097·¿Ñº\u0016ÀÞOê´0çNÍCÁ¸*Âi(ÅÌc\"£~t>Î\fµpè}jÅ\u008b\u0096\"ÞGÓíQ\u0088ýéô0`pò\u0085Ê<Y@î\u0099\u001es¡Î)ÄâÅ¹õ\u0014¿³Ä¼l\n¸n\u008bÇEVk\u0019È\n\u0081Z\u0016\u0082ð\u0007\u000f\u0083s¢z\u008cê\u0013!\u0004S\u000b<v\u0016ßê\u009a³\u00ado¶ös\u008d|\u0099\u0004\u0080\u001cI\\å'º÷9\u009bCîØO¡±\u00978ÿã\u008f§\u00917[/ÑU5\rIÞ_.ÖkOw\u0082\u0094\u0092s\u0003Æ\u0018Z\u007f§UÌÁRè\u0092|ªH-Õ\u0002¸³FÚ&æ?,S\u0007¬f>ëå°²Ü M_nkVÙ'ï#\\\u0081Æ`òÿN#0YÙ\u0010À$ôDû·V\u0000AD^*u{*\u0093mä%®éæ+éa\u0082\u008f²8\u001fÏR@ÒEm".getBytes("ISO_8859_1");
        byte[] bytes2 = "ü¢ó©,ºXQ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 143676359;
                    break;
                case 1:
                    i = 756275726;
                    break;
                case 2:
                    i = 2136046613;
                    break;
                case 3:
                    i = -506392546;
                    break;
                case 4:
                    i = 1203067953;
                    break;
                case 5:
                    i = 1779887220;
                    break;
                case 6:
                    i = 1205757891;
                    break;
                case 7:
                    i = 1332046090;
                    break;
                case 8:
                    i = 717396706;
                    break;
                case 9:
                    i = 218898169;
                    break;
                case 10:
                    i = -1276170949;
                    break;
                case 11:
                    i = -1539006891;
                    break;
                case 12:
                    i = -1125459266;
                    break;
                case 13:
                    i = 497487870;
                    break;
                case 14:
                    i = 791447541;
                    break;
                case 15:
                    i = 722223697;
                    break;
                case 16:
                    i = 1101880505;
                    break;
                case 17:
                    i = -1180889821;
                    break;
                case 18:
                    i = -501927259;
                    break;
                case 19:
                    i = 970069054;
                    break;
                case 20:
                    i = 2099089088;
                    break;
                case 21:
                    i = 624661815;
                    break;
                case 22:
                    i = -637033168;
                    break;
                case 23:
                    i = 677674874;
                    break;
                case 24:
                    i = -226146676;
                    break;
                case 25:
                    i = -1534211751;
                    break;
                case 26:
                    i = -1652442409;
                    break;
                case 27:
                    i = 381826866;
                    break;
                case 28:
                    i = 945773372;
                    break;
                case 29:
                    i = -1711084248;
                    break;
                case 30:
                    i = 1302379671;
                    break;
                case 31:
                    i = -1210375870;
                    break;
                case 32:
                    i = -668806168;
                    break;
                case 33:
                    i = 2081769220;
                    break;
                case 34:
                    i = 496022029;
                    break;
                case 35:
                    i = 1193015665;
                    break;
                case 36:
                    i = 1563752976;
                    break;
                case 37:
                    i = -74323059;
                    break;
                case 38:
                    i = -29238355;
                    break;
                case 39:
                    i = 828992719;
                    break;
                case 40:
                    i = -1428485719;
                    break;
                case 41:
                    i = 1427590234;
                    break;
                case 42:
                    i = 1017622649;
                    break;
                case 43:
                    i = -1824089995;
                    break;
                case 44:
                    i = -1016444697;
                    break;
                case 45:
                    i = 2070522572;
                    break;
                case 46:
                    i = 1530190881;
                    break;
                case 47:
                    i = 2033068630;
                    break;
                case 48:
                    i = 1434438059;
                    break;
                case 49:
                    i = 446278826;
                    break;
                case 50:
                    i = 1216086110;
                    break;
                case 51:
                    i = 1004832775;
                    break;
                case 52:
                    i = -2064179915;
                    break;
                case 53:
                    i = -2031437132;
                    break;
                case 54:
                    i = -451594000;
                    break;
                case 55:
                    i = -2080587642;
                    break;
                case 56:
                    i = -18238659;
                    break;
                case 57:
                    i = 1932257645;
                    break;
                case 58:
                    i = 2120529084;
                    break;
                case 59:
                    i = -1926157005;
                    break;
                case 60:
                    i = -529091459;
                    break;
                case 61:
                    i = -770728480;
                    break;
                case 62:
                    i = -354493046;
                    break;
                case 63:
                    i = 1993083550;
                    break;
                case 64:
                    i = -642936072;
                    break;
                case 65:
                    i = -365226928;
                    break;
                case 66:
                    i = -2094347115;
                    break;
                case 67:
                    i = -1989450769;
                    break;
                case 68:
                    i = 787718161;
                    break;
                case 69:
                    i = 1451792491;
                    break;
                case 70:
                    i = -2108940603;
                    break;
                case 71:
                    i = -818997731;
                    break;
                case 72:
                    i = 1574920044;
                    break;
                case 73:
                    i = 814482574;
                    break;
                case 74:
                    i = -502700873;
                    break;
                case 75:
                    i = -1860771918;
                    break;
                case 76:
                    i = -1391829857;
                    break;
                case 77:
                    i = -736964712;
                    break;
                case 78:
                    i = -1873498175;
                    break;
                case 79:
                    i = -566124636;
                    break;
                case 80:
                    i = 1795478035;
                    break;
                case 81:
                    i = -1269441165;
                    break;
                case 82:
                    i = -1563426555;
                    break;
                case 83:
                    i = 1058951707;
                    break;
                case 84:
                    i = 363093571;
                    break;
                case 85:
                    i = 1613018412;
                    break;
                case 86:
                    i = -1092636891;
                    break;
                case 87:
                    i = -491625081;
                    break;
                case 88:
                    i = -1298562801;
                    break;
                case 89:
                    i = -1497962039;
                    break;
                case 90:
                    i = 1398333403;
                    break;
                case 91:
                    i = -1507825195;
                    break;
                case 92:
                    i = -758267859;
                    break;
                case 93:
                    i = 2085211118;
                    break;
                case 94:
                    i = 217762270;
                    break;
                case 95:
                    i = 970280010;
                    break;
                case 96:
                    i = -1245277592;
                    break;
                case 97:
                    i = -1048724604;
                    break;
                case 98:
                    i = 1959090644;
                    break;
                case 99:
                    i = -1150184357;
                    break;
                case 100:
                    i = -681083976;
                    break;
                case 101:
                    i = -70800552;
                    break;
                case 102:
                    i = 1059609658;
                    break;
                case 103:
                    i = 1927761748;
                    break;
                case 104:
                    i = -1825572551;
                    break;
                case 105:
                    i = -981424520;
                    break;
                case 106:
                    i = 422730315;
                    break;
                case 107:
                    i = 60597394;
                    break;
                case 108:
                    i = 179841856;
                    break;
                case 109:
                    i = -1167692731;
                    break;
                case 110:
                    i = -711541800;
                    break;
                case 111:
                    i = -1964096126;
                    break;
                case 112:
                    i = -604418847;
                    break;
                case 113:
                    i = -1224899086;
                    break;
                case 114:
                    i = -1562974439;
                    break;
                case 115:
                    i = -2090061559;
                    break;
                case 116:
                    i = -1927450754;
                    break;
                case 117:
                    i = -948548387;
                    break;
                case 118:
                    i = 1448245039;
                    break;
                case 119:
                    i = 987656518;
                    break;
                case 120:
                    i = -1453055772;
                    break;
                case 121:
                    i = 1388040799;
                    break;
                case 122:
                    i = 29273533;
                    break;
                case 123:
                    i = -1882793886;
                    break;
                case 124:
                    i = 56608811;
                    break;
                case 125:
                    i = 829206778;
                    break;
                case 126:
                    i = -1446658564;
                    break;
                case 127:
                    i = 217048308;
                    break;
                case 128:
                    i = 917109628;
                    break;
                case 129:
                    i = 334170851;
                    break;
                case 130:
                    i = -2121094045;
                    break;
                case 131:
                    i = 1441285482;
                    break;
                case 132:
                    i = -2073355939;
                    break;
                case 133:
                    i = 263352980;
                    break;
                case 134:
                    i = 1491930;
                    break;
                case 135:
                    i = -515001834;
                    break;
                case 136:
                    i = 1425266896;
                    break;
                case 137:
                    i = 1744266607;
                    break;
                case 138:
                    i = 891413768;
                    break;
                case 139:
                    i = -591328218;
                    break;
                case 140:
                    i = -1150439860;
                    break;
                case 141:
                    i = -1048738925;
                    break;
                case 142:
                    i = 909590779;
                    break;
                case 143:
                    i = -1517751079;
                    break;
                case 144:
                    i = 697380855;
                    break;
                case 145:
                    i = 1523506309;
                    break;
                case 146:
                    i = 1369187494;
                    break;
                case 147:
                    i = -813214085;
                    break;
                case 148:
                    i = 1319096393;
                    break;
                case 149:
                    i = -1714432790;
                    break;
                case 150:
                    i = -105447148;
                    break;
                case 151:
                    i = 1165596718;
                    break;
                case 152:
                    i = -925851646;
                    break;
                case 153:
                    i = 458260915;
                    break;
                case 154:
                    i = 1471206280;
                    break;
                case 155:
                    i = -1732093792;
                    break;
                case 156:
                    i = -1590299411;
                    break;
                case 157:
                    i = 1509267241;
                    break;
                case 158:
                    i = -89424429;
                    break;
                case 159:
                    i = 1198982456;
                    break;
                case 160:
                    i = 1780226375;
                    break;
                case 161:
                    i = 887104540;
                    break;
                case 162:
                    i = -1123820960;
                    break;
                case 163:
                    i = 878354766;
                    break;
                case 164:
                    i = -1791004726;
                    break;
                case 165:
                    i = -316879354;
                    break;
                case 166:
                    i = 1396606363;
                    break;
                case 167:
                    i = 420646838;
                    break;
                case 168:
                    i = 607821697;
                    break;
                case 169:
                    i = 1079527496;
                    break;
                case 170:
                    i = -458580910;
                    break;
                case 171:
                    i = -1502006579;
                    break;
                case 172:
                    i = 141803408;
                    break;
                case 173:
                    i = -790615551;
                    break;
                case 174:
                    i = -323615861;
                    break;
                case 175:
                    i = -859981630;
                    break;
                case 176:
                    i = 1524210390;
                    break;
                case 177:
                    i = 466907090;
                    break;
                case 178:
                    i = -1717374377;
                    break;
                case 179:
                    i = 876571290;
                    break;
                case 180:
                    i = 1697671269;
                    break;
                case 181:
                    i = 2011117711;
                    break;
                case 182:
                    i = 302432833;
                    break;
                case 183:
                    i = -335133716;
                    break;
                case 184:
                    i = 1220523999;
                    break;
                case 185:
                    i = 1846388778;
                    break;
                case 186:
                    i = -361346666;
                    break;
                case 187:
                    i = 1386332091;
                    break;
                case 188:
                    i = -953592591;
                    break;
                case 189:
                    i = -1128406820;
                    break;
                case 190:
                    i = -1874571856;
                    break;
                case 191:
                    i = 223482906;
                    break;
                case 192:
                    i = 1548441762;
                    break;
                case 193:
                    i = 1464041459;
                    break;
                case 194:
                    i = 964345703;
                    break;
                case 195:
                    i = -1091614033;
                    break;
                case 196:
                    i = -510798951;
                    break;
                case 197:
                    i = 757412799;
                    break;
                case 198:
                    i = -1115694363;
                    break;
                case 199:
                    i = 256174283;
                    break;
                case 200:
                    i = 1847498342;
                    break;
                case 201:
                    i = -1226101760;
                    break;
                case 202:
                    i = -1855694420;
                    break;
                case 203:
                    i = 1540367260;
                    break;
                case 204:
                    i = 178528786;
                    break;
                case 205:
                    i = -1918923869;
                    break;
                case 206:
                    i = 2129152895;
                    break;
                case 207:
                    i = 926536191;
                    break;
                case 208:
                    i = 874171446;
                    break;
                case 209:
                    i = 1520377288;
                    break;
                case 210:
                    i = -770159192;
                    break;
                case 211:
                    i = 1019512550;
                    break;
                case 212:
                    i = -1893892166;
                    break;
                case 213:
                    i = 2020210941;
                    break;
                case 214:
                    i = -281202076;
                    break;
                case 215:
                    i = -210071663;
                    break;
                case 216:
                    i = -1257389970;
                    break;
                case 217:
                    i = -1073165181;
                    break;
                case 218:
                    i = 368332497;
                    break;
                case 219:
                    i = -1049701811;
                    break;
                case 220:
                    i = -1247487732;
                    break;
                case 221:
                    i = 1653931974;
                    break;
                case 222:
                    i = -1763248151;
                    break;
                case 223:
                    i = -1390498753;
                    break;
                case 224:
                    i = -340636003;
                    break;
                case 225:
                    i = -792795737;
                    break;
                case 226:
                    i = -1006897100;
                    break;
                case 227:
                    i = -1053665951;
                    break;
                case 228:
                    i = -1452670350;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1542542809;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1061551391;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -390302697;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 971417975;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 609336864;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 530464417;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1896816512;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -659850871;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1483727721;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1259004751;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -262818733;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -952488981;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -503309476;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -888867573;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 200358212;
                    break;
                case 244:
                    i = 847300086;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 262612514;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 631885745;
                    break;
                case 247:
                    i = 1680494276;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1748286133;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1355695619;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1658821770;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 406343630;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 359095332;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1322941808;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -868562514;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1532664856;
                    break;
                default:
                    i = 905556353;
                    break;
            }
            int i3 = i2;
            i2++;
            bytes[i3] = (byte) i;
        } while (i2 != length);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes2)), new IvParameterSpec(new byte[8]));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        int length2 = bArrDoFinal.length;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.reset();
        int i4 = length2 - 32;
        messageDigest.update(bArrDoFinal, 0, i4);
        byte[] bArrDigest = messageDigest.digest();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        do {
            i6 |= bArrDoFinal[i4 + i5] ^ bArrDigest[i5];
            i5++;
        } while (i5 != 32);
        if (i6 == 0) {
            Object[] objArr = new Object[12];
            D = objArr;
            int i8 = 0;
            do {
                int i9 = i8;
                int i10 = i8 + 1;
                int i11 = i10 + 1;
                int i12 = (bArrDoFinal[i9] & 255) | ((bArrDoFinal[i10] & 255) << 8);
                byte[] bArr = new byte[i12];
                System.arraycopy(bArrDoFinal, i11, bArr, 0, i12);
                i8 = i11 + i12;
                int i13 = i7;
                i7++;
                objArr[i13] = new String(bArr, "UTF-8").intern();
            } while (i8 != i4);
        }
        z = false;
    }

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        if (C0170k.lH().md() && d.a().b() && d.a().G(keyCode, scanCode, modifiers)) {
            return C0170k.lH().mc() || super.method_25404(keyCode, scanCode, modifiers);
        }
        if (this.y) {
            if (keyCode == 256) {
                this.w.CY();
                this.x = (String) V((char) (-1009909759));
                this.y = false;
                B();
                return super.method_25404(keyCode, scanCode, modifiers);
            }
            if (keyCode == 259) {
                if (!this.w.CW().isEmpty()) {
                    this.w.CX(this.w.CW().substring(0, this.w.CW().length() - 1));
                    this.x = this.w.CW();
                    B();
                }
                return super.method_25404(keyCode, scanCode, modifiers);
            }
            if (keyCode == 261) {
                this.w.CY();
                this.x = (String) V((char) 637206529);
                B();
                return super.method_25404(keyCode, scanCode, modifiers);
            }
        }
        s().forEach(component -> {
            component.ok(keyCode);
        });
        return super.method_25404(keyCode, scanCode, modifiers);
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        boolean zMc = C0170k.lH().mc();
        float f = (float) C0170k.lH().mD;
        boolean zMi = C0170k.lH().mi();
        float f2 = zMi ? (float) C0170k.lH().mE : f;
        if (zMi) {
            f = f2;
        }
        float fClamp = zMc ? (C0170k.lH().bb() ? 0.965f : 0.985f) + ((C0170k.lH().bb() ? 0.035f : 0.015f) * Math.clamp(f, 0.0f, 1.0f)) : zMi ? 1.0f : 0.92f + (0.08f * f);
        float f3 = (zMc || zMi) ? 0.0f : (1.0f - f) * 20.0f;
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, f2);
        a.a.a.b.c.b.b.yJ = context;
        if (zMc) {
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            a.a.a.a.b.b.c.ex(context.method_51448(), context.method_51421(), context.method_51443(), Math.clamp(f2, 0.0f, 1.0f));
        } else {
            method_25420(context, mouseX, mouseY, delta);
        }
        C0170k c0170kLH = C0170k.lH();
        if (c0170kLH != null && !zMc && c0170kLH.mn.al() == EnumC0171l.dB) {
            c0170kLH.lR(context.method_51443());
        }
        if (!this.t && a.a.a.a.b.a.Bh != null && a.a.a.a.b.a.Bh.method_22683() != null) {
            int iQ = C0170k.lH() != null ? C0170k.lH().lB.Q() : 101;
            int iQ2 = C0170k.lH() != null ? C0170k.lH().lA.Q() : 93;
            int iMax = Math.max(iQ, iQ2);
            int iMg = iMax + C0170k.lH().mg();
            int size = this.n.size();
            if (size > 0) {
                int iMethod_4486 = a.a.a.a.b.a.Bh.method_22683().method_4486();
                int iMethod_4502 = a.a.a.a.b.a.Bh.method_22683().method_4502();
                int iRound = Math.round((iMethod_4486 - ((size * iMax) + ((size - 1) * C0170k.lH().mg()))) / 2.0f);
                int iRound2 = Math.round(iMethod_4502 / 6.0f);
                int iRound3 = Math.round((iMax - iQ2) / 2.0f);
                int i = iRound - iMg;
                for (a.a.a.b.c.b.a aVar : this.n) {
                    i += iMg;
                    aVar.su(i + iRound3);
                    aVar.sx(iRound2);
                }
            }
            this.t = true;
        }
        boolean z2 = false;
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            if (((a.a.a.b.c.b.a) it.next()).yI) {
                z2 = true;
                break;
            }
        }
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        if (C0170k.lH().lO.u() && !z2) {
            float fMin = (zMc ? Math.min(6.0f, C0170k.lH().lP.P()) : C0170k.lH().lP.P()) * ((float) C0170k.lH().mD);
            float fMethod_51421 = context.method_51421() / 2.0f;
            float fMethod_51443 = context.method_51443() / 2.0f;
            float f4 = fMethod_51421 <= 0.0f ? 0.0f : (mouseX - fMethod_51421) / fMethod_51421;
            float f5 = fMethod_51443 <= 0.0f ? 0.0f : (mouseY - fMethod_51443) / fMethod_51443;
            fMax = Math.max(-1.0f, Math.min(1.0f, f4)) * fMin;
            fMax2 = Math.max(-1.0f, Math.min(1.0f, f5)) * fMin;
        }
        float fClamp2 = zMc ? Math.clamp(C0170k.lH().lQ.P(), 12.0f, 16.0f) : C0170k.lH().lQ.P();
        if (fClamp2 <= 0.0f) {
            this.o = fMax;
            this.p = fMax2;
        } else {
            float fUU = w.uU() * fClamp2;
            if (fUU < 0.0f) {
                fUU = 0.0f;
            }
            if (fUU > 0.35f) {
                fUU = 0.35f;
            }
            this.o += (fMax - this.o) * fUU;
            this.p += (fMax2 - this.p) * fUU;
        }
        float fMax3 = 0.0f;
        float fMax4 = 0.0f;
        float fMin2 = 0.0f;
        if (C0170k.lH().lR.u() && !z2 && a.a.a.a.b.a.Bh.field_1724 != null) {
            class_243 class_243VarMethod_18798 = a.a.a.a.b.a.Bh.field_1724.method_18798();
            float fSqrt = (float) Math.sqrt((class_243VarMethod_18798.field_1352 * class_243VarMethod_18798.field_1352) + (class_243VarMethod_18798.field_1350 * class_243VarMethod_18798.field_1350));
            float fMin3 = fSqrt > 0.003f ? Math.min(1.0f, fSqrt * 18.0f) : 0.0f;
            float fUU2 = w.uU();
            if (fMin3 > 0.0f) {
                this.s += fUU2 * C0170k.lH().lT.P() * (0.4f + (0.6f * fMin3));
            }
            float fP = C0170k.lH().lS.P() * fMin3 * ((float) C0170k.lH().mD);
            if (zMc) {
                fP *= 0.15f;
            }
            fMin2 = (zMc ? Math.min(1.5f, C0170k.lH().lV.P()) : C0170k.lH().lV.P()) * ((float) C0170k.lH().mD);
            float fSin = ((float) Math.sin(this.s)) * fP;
            float fCos = ((float) Math.cos(this.s * 2.0f)) * fP * 0.35f;
            fMax3 = Math.max(-fMin2, Math.min(fMin2, fSin));
            fMax4 = Math.max(-fMin2, Math.min(fMin2, fCos));
        }
        float fP2 = C0170k.lH().lU.P();
        if (fP2 <= 0.0f) {
            this.q = fMax3;
            this.r = fMax4;
        } else {
            float fUU3 = w.uU() * fP2;
            if (fUU3 < 0.0f) {
                fUU3 = 0.0f;
            }
            if (fUU3 > 0.35f) {
                fUU3 = 0.35f;
            }
            this.q += (fMax3 - this.q) * fUU3;
            this.r += (fMax4 - this.r) * fUU3;
        }
        if (fMin2 > 0.0f) {
            this.q = Math.max(-fMin2, Math.min(fMin2, this.q));
            this.r = Math.max(-fMin2, Math.min(fMin2, this.r));
        }
        float f6 = this.o + this.q;
        float f7 = this.p + this.r;
        this.n.forEach(c -> {
            c.sI(f6, f7);
        });
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        int iMax3 = Integer.MIN_VALUE;
        for (a.a.a.b.c.b.a aVar2 : s().toList()) {
            iMin = Math.min(iMin, aVar2.ss());
            iMin2 = Math.min(iMin2, aVar2.sv());
            iMax2 = Math.max(iMax2, aVar2.ss() + aVar2.sy());
            iMax3 = Math.max(iMax3, aVar2.sv() + aVar2.lj());
        }
        int iMax4 = Math.max(8, iMin - 16);
        int iMax5 = Math.max(6, iMin2 - 16);
        int iMin3 = Math.min((context.method_51421() - iMax4) - 8, (iMax2 - iMin) + (16 * 2));
        int iMin4 = Math.min((context.method_51443() - iMax5) - 6, (iMax3 - iMin2) + (16 * 2) + 24);
        int iRound4 = Math.round((mouseX >= iMax4 && mouseX <= iMax4 + iMin3 && mouseY >= iMax5 && mouseY <= iMax5 + iMin4 ? (int) Math.round(242.25d) : (int) Math.round(226.95000000000002d)) * ((zMi || zMc) ? Math.max(0.0f, Math.min(1.0f, f2)) : 1.0f));
        if (!zMc && C0170k.lH().lW.u()) {
            if (!(!r() && (d.a().b() || d.a().c() > 0.001f))) {
                Addon.u.IM(1.0f + ((C0170k.lH().lY.P() - 1.0f) * ((float) C0170k.lH().mD)), ((u) C0170k.lH().lX.al()).ordinal());
            }
        }
        if (!zMc) {
            F(context);
        }
        boolean z3 = zMc || a.a.a.a.b.b.c.eP();
        if (z3) {
            a.a.a.a.b.b.c.eo(context, zMc ? Math.clamp(f2, 0.0f, 1.0f) : 1.0f, a.a.a.a.b.b.c.en());
        }
        try {
            if (C0170k.lH().mi()) {
                D(context, iMax4, iMax5, iMin3, iMin4);
            }
            context.method_51448().method_22903();
            context.method_51448().method_46416(iMax4 + (iMin3 / 2.0f), iMax5 + (iMin4 / 2.0f) + f3, 0.0f);
            context.method_51448().method_22905(fClamp, fClamp, 1.0f);
            context.method_51448().method_46416(-(iMax4 + (iMin3 / 2.0f)), -(iMax5 + (iMin4 / 2.0f)), 0.0f);
            Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) Math.round(((double) iRound4) * 0.22d)));
            context.method_51448().method_22909();
            context.method_51448().method_22903();
            try {
                this.A = zMc ? fClamp : 1.0f;
                this.B = zMc ? context.method_51421() * 0.5f : 0.0f;
                this.C = zMc ? context.method_51443() * 0.5f : 0.0f;
                context.method_51448().method_46416(this.B, this.C + f3, 0.0f);
                context.method_51448().method_22905(fClamp, fClamp, 1.0f);
                context.method_51448().method_46416(-this.B, -this.C, 0.0f);
                int iW = zMc ? w(mouseX) : mouseX;
                int iX = zMc ? x(mouseY) : mouseY;
                s().forEach(c2 -> {
                    c2.cd(context, iW, iX, delta);
                });
                context.method_51448().method_22909();
                if (!r()) {
                    C(context, mouseX, mouseY);
                }
                C0170k c0170kLH2 = C0170k.lH();
                if (c0170kLH2 != null && c0170kLH2.mg.u() && !r() && (!zMc || iRound4 >= 4)) {
                    boolean zA = l.a();
                    boolean zB = l.b();
                    float fAa = zA ? l.f189a.aa() : n.zH();
                    int iRound5 = Math.round((context.method_51443() - 6.0f) - (fAa * 5));
                    boolean z4 = R.Xp != null && R.Xp.Xx.u();
                    String str = z4 ? (String) V((char) (-1350762494)) : (String) V((char) 1368915971);
                    String str2 = z4 ? (String) V((char) 747634692) : (String) V((char) 1136984069);
                    String str3 = z4 ? (String) V((char) 1430388742) : (String) V((char) (-1745158137));
                    String str4 = z4 ? (String) V((char) (-1546321912)) : (String) V((char) 647626761);
                    String str5 = z4 ? (String) V((char) 912916490) : (String) V((char) 941621259);
                    if (zMc) {
                        a.a.a.a.b.b.c.eu(context.method_51448(), 6 - 3.0f, iRound5 - 4.0f, Math.min(context.method_51421() - 12.0f, 300.0f), (fAa * 5) + 8.0f, 9.0f, 0.25f);
                    }
                    boolean z5 = !zMc && c0170kLH2.mn.al() == EnumC0171l.dB;
                    n.zM(context, str, 6, iRound5, a.a.a.a.b.b.l.d(zMc ? a.a.a.a.b.b.i.i : c0170kLH2.lX(z5 ? ((double) iRound5) * 0.25d : ((double) iRound5) / 10.0d), iRound4).getRGB(), zA, zB);
                    int i2 = (int) (iRound5 + fAa);
                    n.zM(context, str2, 6, i2, a.a.a.a.b.b.l.d(zMc ? a.a.a.a.b.b.i.i : c0170kLH2.lX(z5 ? ((double) i2) * 0.25d : ((double) i2) / 10.0d), iRound4).getRGB(), zA, zB);
                    int i3 = (int) (iRound5 + (fAa * 2.0f));
                    n.zM(context, str3, 6, i3, a.a.a.a.b.b.l.d(zMc ? a.a.a.a.b.b.i.i : c0170kLH2.lX(z5 ? ((double) i3) * 0.25d : ((double) i3) / 10.0d), iRound4).getRGB(), zA, zB);
                    int i4 = (int) (iRound5 + (fAa * 3.0f));
                    n.zM(context, str4, 6, i4, a.a.a.a.b.b.l.d(zMc ? a.a.a.a.b.b.i.i : c0170kLH2.lX(z5 ? ((double) i4) * 0.25d : ((double) i4) / 10.0d), iRound4).getRGB(), zA, zB);
                    int i5 = (int) (iRound5 + (fAa * 4.0f));
                    n.zM(context, str5, 6, i5, a.a.a.a.b.b.l.d(zMc ? a.a.a.a.b.b.i.i : c0170kLH2.lX(z5 ? ((double) i5) * 0.25d : ((double) i5) / 10.0d), iRound4).getRGB(), zA, zB);
                }
                if (d.a().b() || d.a().c() > 0.001f) {
                    d.a().y(context);
                    d.a().u(context, mouseX, mouseY);
                }
                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
                Addon.A.EB(mouseX, mouseY, context, delta);
                if (z3) {
                    a.a.a.a.b.b.c.ep();
                }
                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            } catch (Throwable th) {
                context.method_51448().method_22909();
                throw th;
            }
        } catch (Throwable th2) {
            if (z3) {
                a.a.a.a.b.b.c.ep();
            }
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            throw th2;
        }
    }

    public void t() {
        v();
    }

    public boolean method_25401(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (C0170k.lH().mc() && d.a().b() && d.a().F((int) mouseX, (int) mouseY, verticalAmount)) {
            return true;
        }
        if (r()) {
            return super.method_25401(mouseX, mouseY, horizontalAmount, verticalAmount);
        }
        if (C0170k.lH().md() && d.a().b() && d.a().F((int) mouseX, (int) mouseY, verticalAmount)) {
            return super.method_25401(mouseX, mouseY, horizontalAmount, verticalAmount);
        }
        if (class_3675.method_15987(a.a.a.a.b.a.Bh.method_22683().method_4490(), 340)) {
            if (verticalAmount < 0.0d) {
                this.n.forEach(component -> {
                    component.su(component.st() - 15);
                });
            } else if (verticalAmount > 0.0d) {
                this.n.forEach(component2 -> {
                    component2.su(component2.st() + 15);
                });
            }
        } else if (verticalAmount < 0.0d) {
            this.n.forEach(component3 -> {
                component3.sx(component3.sw() - 15);
            });
        } else if (verticalAmount > 0.0d) {
            this.n.forEach(component4 -> {
                component4.sx(component4.sw() + 15);
            });
        }
        return super.method_25401(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    private void C(class_332 context, int mouseX, int mouseY) {
        if (a.a.a.a.b.a.Bh.method_22683() == null) {
            return;
        }
        y();
        this.w.cd(context, mouseX, mouseY, 0.0f);
    }

    private static Object V(char c) {
        return ((Object[]) D)[c];
    }
}
