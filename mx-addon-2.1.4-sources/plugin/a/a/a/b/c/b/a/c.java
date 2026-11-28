package a.a.a.b.c.b.a;

import a.a.a.a.b.a.o;
import a.a.a.a.b.a.t;
import a.a.a.a.b.b.l;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.EnumC0171l;
import a.a.a.c.a.G;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_3728;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.bytedeco.ffmpeg.global.avcodec;
import org.lwjgl.glfw.GLFW;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/b/a/c.class */
public class c extends d {
    private boolean qD;
    private boolean qA;
    static class_4587 qk;
    private final o qt;
    private final o[] qw;
    boolean qo;
    boolean qn;
    private boolean qC;
    private final o qu;
    private final boolean[] qz;
    boolean qm;
    boolean kP;
    private boolean qB;
    private final String[] qy;
    private final o qs;
    private final o qp;
    private final o qr;
    private final o qq;
    private final a.a.a.b.a.b.b.a ql;
    float[] qx;
    private boolean qv;
    static Object qE;

    public static Color nR(Color color, float alpha) {
        return new Color(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, alpha);
    }

    @Override // a.a.a.b.c.b.b
    public void ok(int key) {
        for (int i = 0; i < 4; i++) {
            if (this.qz[i]) {
                switch (key) {
                    case 86:
                        if (class_3675.method_15987(Bh.method_22683().method_4490(), 341)) {
                            this.qy[i] = this.qy[i] + class_3728.method_27556(Bh);
                        }
                        break;
                    case 256:
                        this.qz[i] = false;
                        this.qy[i] = (String) on((char) 29491200);
                        break;
                    case avcodec.AV_CODEC_ID_VBN /* 257 */:
                    case 335:
                        ol(i);
                        break;
                    case avcodec.AV_CODEC_ID_QOI /* 259 */:
                        this.qy[i] = h.IH(this.qy[i]);
                        break;
                }
                return;
            }
        }
    }

    public static int nW(int color, int percentage) {
        return new Color((((color & 16711680) >> 16) * (100 + percentage)) / 100, (((color & 65280) >> 8) * (100 + percentage)) / 100, ((color & avcodec.AV_CODEC_ID_SGA_VIDEO) * (100 + percentage)) / 100).hashCode();
    }

    @Override // a.a.a.b.c.b.a.d
    public boolean cg() {
        return this.ql.f;
    }

    @Override // a.a.a.b.c.b.b
    public void oj(char typedChar, int keyCode) {
        for (int i = 0; i < 4; i++) {
            if (this.qz[i]) {
                if (this.qy[i].length() <= 2) {
                    om(i, this.qy[i] + typedChar);
                    return;
                }
                return;
            }
        }
    }

    public void og(int x, int y, int width, int height, float red, float green, float blue, float alpha, boolean snap) {
        boolean z = true;
        int rgb = C0170k.lH().mc() ? sL(new Color(-1, true)).getRGB() : -1;
        int rgb2 = C0170k.lH().mc() ? sL(new Color(-7303024, true)).getRGB() : -7303024;
        int i = height / 2;
        int i2 = -i;
        while (true) {
            int i3 = i2;
            if (i3 >= width) {
                break;
            }
            if (!z) {
                a.a.a.a.b.b.c.dy(qk, x + i3, y, x + i3 + i, y + height, rgb);
                a.a.a.a.b.b.c.dy(qk, x + i3, y + i, x + i3 + i, y + height, rgb2);
                if (i3 < width - i) {
                    int i4 = x + i3 + i;
                    int iMin = Math.min(x + width, x + i3 + (i * 2));
                    a.a.a.a.b.b.c.dy(qk, i4, y, iMin, y + height, rgb2);
                    a.a.a.a.b.b.c.dy(qk, i4, y + i, iMin, y + height, rgb);
                }
            }
            z = !z;
            i2 = i3 + i;
        }
        nU(x, y, x + width, y + height, new Color(red, green, blue, 1.0f).getRGB(), 0);
        int iRound = (int) Math.round(this.qt.a((int) ((x + width) - (width * alpha)), snap ? 40L : 120L, t.gN));
        if (C0170k.lH().mc()) {
            a.a.a.a.b.b.c.dZ(qk, iRound - 1.5f, y - 1.0f, 3.0f, height + 2.0f, 1.5f, sL(a.a.a.a.b.b.i.h));
        } else {
            a.a.a.a.b.b.c.dy(qk, iRound - 1, y - 1.2f, iRound + 1, y + height + 1.2f, -1);
            nZ(((double) iRound) - 1.2d, ((double) y) - 1.2d, ((double) iRound) + 1.2d, ((double) (y + height)) + 1.2d, Color.BLACK, 0.1f);
        }
    }

    public static String nY() {
        try {
            return (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
        } catch (UnsupportedFlavorException | IOException e) {
            return null;
        }
    }

    @Override // a.a.a.b.c.b.b
    public void oa(int mouseX, int mouseY, int releaseButton) {
        this.qo = false;
        this.qn = false;
        this.qm = false;
        this.qA = false;
        this.qB = false;
        this.qC = false;
        this.qD = false;
    }

    public boolean oc(int mouseX, int mouseY) {
        int iUA = (int) uA(this.V + this.yW + 96.0f + oS(), oS());
        return nQ((int) (((int) this.U) + 2.3f), iUA, ((int) (((int) this.U) + 2.3f)) + oO((String) on((char) 100073473)), iUA + oS(), mouseX, mouseY);
    }

    public static void nX(float left, float top, float right, float bottom, int startColor, int endColor, boolean hovered) {
        if (hovered) {
            startColor = nW(startColor, -20);
            endColor = nW(endColor, -20);
        }
        float f = ((startColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f2 = ((startColor >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f3 = ((startColor >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f4 = (startColor & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f5 = ((endColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f6 = ((endColor >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f7 = ((endColor >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f8 = (endColor & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), right, top, 0.0f).method_22915(f2, f3, f4, f);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), left, top, 0.0f).method_22915(f2, f3, f4, f);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), left, bottom, 0.0f).method_22915(f6, f7, f8, f5);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), right, bottom, 0.0f).method_22915(f6, f7, f8, f5);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    private void ol(int index) {
        if (!this.qy[index].isEmpty() && gP(this.qy[index])) {
            int iMin = Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, Math.max(0, Integer.parseInt(this.qy[index])));
            Color colorA = this.ql.a();
            int red = colorA.getRed();
            int green = colorA.getGreen();
            int blue = colorA.getBlue();
            int alpha = colorA.getAlpha();
            switch (index) {
                case 0:
                    red = iMin;
                    break;
                case 1:
                    green = iMin;
                    break;
                case 2:
                    blue = iMin;
                    break;
                case 3:
                    alpha = iMin;
                    break;
            }
            this.ql.b(new Color(red, green, blue, alpha));
        }
        this.qy[index] = (String) on((char) 2125463552);
        this.qz[index] = false;
    }

    public static boolean nQ(int minX, int minY, int maxX, int maxY, int mX, int mY) {
        return mX >= minX && mY >= minY && mX <= maxX && mY <= maxY;
    }

    public boolean ob(int mouseX, int mouseY) {
        int iUA = (int) uA(this.V + this.yW + 96.0f, oS());
        return nQ((int) (((int) this.U) + 2.3f), iUA, ((int) (((int) this.U) + 2.3f)) + oO((String) on((char) 1695416322)), iUA + oS(), mouseX, mouseY);
    }

    public static void nT(int pickerX, int pickerY, int pickerWidth, int pickerHeight, float red, float green, float blue, float alpha) {
        float fNS = nS();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), pickerX, pickerY, 0.0f).method_22915(1.0f, 1.0f, 1.0f, fNS);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), pickerX, pickerY + pickerHeight, 0.0f).method_22915(1.0f, 1.0f, 1.0f, fNS);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), pickerX + pickerWidth, pickerY + pickerHeight, 0.0f).method_22915(red, green, blue, fNS);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), pickerX + pickerWidth, pickerY, 0.0f).method_22915(red, green, blue, fNS);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60828 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60828.method_22918(qk.method_23760().method_23761(), pickerX, pickerY, 0.0f).method_22915(0.0f, 0.0f, 0.0f, 0.0f);
        class_287VarMethod_60828.method_22918(qk.method_23760().method_23761(), pickerX, pickerY + pickerHeight, 0.0f).method_22915(0.0f, 0.0f, 0.0f, fNS);
        class_287VarMethod_60828.method_22918(qk.method_23760().method_23761(), pickerX + pickerWidth, pickerY + pickerHeight, 0.0f).method_22915(0.0f, 0.0f, 0.0f, fNS);
        class_287VarMethod_60828.method_22918(qk.method_23760().method_23761(), pickerX + pickerWidth, pickerY, 0.0f).method_22915(0.0f, 0.0f, 0.0f, 0.0f);
        class_286.method_43433(class_287VarMethod_60828.method_60800());
        RenderSystem.disableBlend();
    }

    @Override // a.a.a.b.c.b.a.d, a.a.a.b.c.b.b
    public int lj() {
        return this.kP ? super.lj() + 160 : super.lj();
    }

    private boolean gP(String str) {
        return str.matches((String) on((char) (-1943994365)));
    }

    public void om(int index, String newString) {
        this.qy[index] = newString;
    }

    public static void nV(int minX, int minY, int maxX, int maxY, int startColor, int endColor, boolean left) {
        float fNS = (((startColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f) * nS();
        float f = ((startColor >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f2 = ((startColor >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f3 = (startColor & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float fNS2 = (((endColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f) * nS();
        float f4 = ((endColor >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f5 = ((endColor >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f6 = (endColor & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), minX, minY, 0.0f).method_22915(f, f2, f3, fNS);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), minX, maxY, 0.0f).method_22915(f, f2, f3, fNS);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), maxX, maxY, 0.0f).method_22915(f4, f5, f6, fNS2);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), maxX, minY, 0.0f).method_22915(f4, f5, f6, fNS2);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public void oe(a.a.a.b.a.b.b.a setting, int pickerX, int pickerY, int hueSliderX, int hueSliderY, int alphaSliderX, int alphaSliderY, int mouseX, int mouseY) {
        int i = (int) (this.yV + 7.4f);
        if (this.qm && (GLFW.glfwGetMouseButton(Bh.method_22683().method_4490(), 0) != 1 || !nQ(pickerX, pickerY, pickerX + i, pickerY + 78, mouseX, mouseY))) {
            this.qm = false;
        }
        if (!this.qm) {
            this.qx = Color.RGBtoHSB(setting.a().getRed(), setting.a().getGreen(), setting.a().getBlue(), (float[]) null);
        }
        float[] fArr = {this.qx[0], this.qx[1], this.qx[2], setting.a().getAlpha() / 255.0f};
        if (this.qn && (GLFW.glfwGetMouseButton(Bh.method_22683().method_4490(), 0) != 1 || !nQ(hueSliderX, hueSliderY, hueSliderX + i, hueSliderY + 7, mouseX, mouseY))) {
            this.qn = false;
        }
        if (this.qo && (GLFW.glfwGetMouseButton(Bh.method_22683().method_4490(), 0) != 1 || !nQ(alphaSliderX, alphaSliderY, alphaSliderX + i, alphaSliderY + 7, mouseX, mouseY))) {
            this.qo = false;
        }
        if (this.qn) {
            fArr[0] = (Math.min(Math.max(hueSliderX, mouseX), hueSliderX + i) - hueSliderX) / i;
        }
        if (this.qo) {
            fArr[3] = 1.0f - ((Math.min(Math.max(alphaSliderX, mouseX), alphaSliderX + i) - alphaSliderX) / i);
        }
        if (this.qm) {
            float fMin = Math.min(Math.max(pickerX, mouseX), pickerX + i);
            float fMin2 = Math.min(Math.max(pickerY, mouseY), pickerY + 78);
            fArr[1] = (fMin - pickerX) / i;
            fArr[2] = 1.0f - ((fMin2 - pickerY) / 78);
        }
        int iHSBtoRGB = Color.HSBtoRGB(fArr[0], 1.0f, 1.0f);
        float f = ((iHSBtoRGB >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f2 = ((iHSBtoRGB >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float f3 = (iHSBtoRGB & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        nT(pickerX, pickerY, i, 78, f, f2, f3, fArr[3]);
        int i2 = (int) (pickerX + (fArr[1] * i));
        int i3 = (int) ((pickerY + 78) - (fArr[2] * 78));
        int i4 = (int) (hueSliderX + (i * fArr[0]));
        int i5 = (int) ((alphaSliderX + i) - (i * fArr[3]));
        if (!this.qv) {
            this.qq.b = i2;
            this.qq.c = i2;
            this.qr.b = i3;
            this.qr.c = i3;
            this.qs.b = i4;
            this.qs.c = i4;
            this.qt.b = i5;
            this.qt.c = i5;
            this.qv = true;
        }
        long j = this.qm ? 40L : 120L;
        int iRound = (int) Math.round(this.qq.a(i2, j, t.gN));
        int iRound2 = (int) Math.round(this.qr.a(i3, j, t.gN));
        of(hueSliderX, hueSliderY, i, 7, fArr[0], this.qn);
        setting.b(nR(new Color(Color.HSBtoRGB(fArr[0], fArr[1], fArr[2])), fArr[3]));
        if (C0170k.lH().mc()) {
            a.a.a.a.b.b.c.dO(qk, iRound, iRound2, 3.3f, sL(a.a.a.a.b.b.i.h), 24);
            a.a.a.a.b.b.c.dO(qk, iRound, iRound2, 2.1f, sL(l.d(setting.a(), avcodec.AV_CODEC_ID_SGA_VIDEO)), 24);
        } else {
            a.a.a.a.b.b.c.dz(qk, iRound, iRound2, setting.a());
        }
        og(alphaSliderX, alphaSliderY, i - 1, 7, f, f2, f3, fArr[3], this.qo);
    }

    public boolean od(int mouseX, int mouseY) {
        int iUA = (int) uA(this.V + this.yW + 96.0f, oS());
        int iOO = (int) (((((this.U + this.yV) - 2.3f) - oO((String) on((char) (-697761788)))) + 11.7f) - 4.6f);
        return nQ(iOO, iUA, iOO + oO((String) on((char) 125173764)), iUA + oS(), mouseX, mouseY);
    }

    static {
        int i;
        byte[] bytes = "y7\tÕÂy\u0003ú×ýê\"x}^«\u008a/|\u000eT\u0097a¨FG:\u0095\u008e\u008e8c2\u0085>#/ ¯\u0087Zôß§µ±Ê_QGØ_\u0014\u0007Ü0×\u009d\u009e~¯nåB©«7\u0093\u0002¬RûxTE\u000e\u000eW\u008bÿRÄ.¸d´Dø\u00ad}T§\n£j(²\u001dÿ\u001a=¯\u0016h=bmR-¯£\u001d3¢\u0089£å\u0088,)\\\u0097\u0015©Q3\r\u000e×C\u0090Ãôyý\u009d\u0006Eó\u0099ã\u0087t;Ro\u0091¨\u0084\u008bSù*\u0018þÍÔM±ö¶ØÀ* ¾³·<\u0087\u008eT\u0002ðÚ»°c'\u0082'LtÚ\u008b\u0083\u000b5TQcM\u0019e\u0097wTj¸ó".getBytes("ISO_8859_1");
        byte[] bytes2 = "\"\u0013Fíéö\u0012\u0002".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1155462095;
                    break;
                case 1:
                    i = -1020207458;
                    break;
                case 2:
                    i = 1573754224;
                    break;
                case 3:
                    i = -312764064;
                    break;
                case 4:
                    i = -969770877;
                    break;
                case 5:
                    i = -247102954;
                    break;
                case 6:
                    i = 1991774437;
                    break;
                case 7:
                    i = 1294126682;
                    break;
                case 8:
                    i = -1059849109;
                    break;
                case 9:
                    i = -1491170340;
                    break;
                case 10:
                    i = -1154685021;
                    break;
                case 11:
                    i = -1723465719;
                    break;
                case 12:
                    i = -1331926750;
                    break;
                case 13:
                    i = 237972901;
                    break;
                case 14:
                    i = -1607762625;
                    break;
                case 15:
                    i = 2037023520;
                    break;
                case 16:
                    i = -375535959;
                    break;
                case 17:
                    i = 1419740123;
                    break;
                case 18:
                    i = -749886620;
                    break;
                case 19:
                    i = 958141100;
                    break;
                case 20:
                    i = -1538201850;
                    break;
                case 21:
                    i = 1414834241;
                    break;
                case 22:
                    i = 1942626819;
                    break;
                case 23:
                    i = 1282380176;
                    break;
                case 24:
                    i = 210458467;
                    break;
                case 25:
                    i = 586586283;
                    break;
                case 26:
                    i = 1342751103;
                    break;
                case 27:
                    i = -424076711;
                    break;
                case 28:
                    i = -1765298246;
                    break;
                case 29:
                    i = 614227021;
                    break;
                case 30:
                    i = -1423970143;
                    break;
                case 31:
                    i = -1097107421;
                    break;
                case 32:
                    i = 1828038334;
                    break;
                case 33:
                    i = 239818548;
                    break;
                case 34:
                    i = -295464263;
                    break;
                case 35:
                    i = 108358042;
                    break;
                case 36:
                    i = 294156641;
                    break;
                case 37:
                    i = 1694408243;
                    break;
                case 38:
                    i = -2119195877;
                    break;
                case 39:
                    i = -510437763;
                    break;
                case 40:
                    i = 1942973939;
                    break;
                case 41:
                    i = -1380468852;
                    break;
                case 42:
                    i = -124741875;
                    break;
                case 43:
                    i = 1808949807;
                    break;
                case 44:
                    i = 890083847;
                    break;
                case 45:
                    i = 1936339381;
                    break;
                case 46:
                    i = 773243980;
                    break;
                case 47:
                    i = 483127625;
                    break;
                case 48:
                    i = -1216139004;
                    break;
                case 49:
                    i = 78111366;
                    break;
                case 50:
                    i = -1673450470;
                    break;
                case 51:
                    i = -1485894115;
                    break;
                case 52:
                    i = 1089205192;
                    break;
                case 53:
                    i = -586428406;
                    break;
                case 54:
                    i = -1178633870;
                    break;
                case 55:
                    i = -715171948;
                    break;
                case 56:
                    i = 1444648184;
                    break;
                case 57:
                    i = -507640706;
                    break;
                case 58:
                    i = -393084130;
                    break;
                case 59:
                    i = -2000205415;
                    break;
                case 60:
                    i = -426103791;
                    break;
                case 61:
                    i = 1028312525;
                    break;
                case 62:
                    i = 755641233;
                    break;
                case 63:
                    i = 1908807443;
                    break;
                case 64:
                    i = -1565523689;
                    break;
                case 65:
                    i = -777242805;
                    break;
                case 66:
                    i = -1642303931;
                    break;
                case 67:
                    i = -327190889;
                    break;
                case 68:
                    i = 1030833852;
                    break;
                case 69:
                    i = 834545;
                    break;
                case 70:
                    i = 421066104;
                    break;
                case 71:
                    i = 1549137230;
                    break;
                case 72:
                    i = -1940939072;
                    break;
                case 73:
                    i = 1219915586;
                    break;
                case 74:
                    i = 49708248;
                    break;
                case 75:
                    i = -2042704413;
                    break;
                case 76:
                    i = -1480558673;
                    break;
                case 77:
                    i = -485348130;
                    break;
                case 78:
                    i = -1012471307;
                    break;
                case 79:
                    i = 1638418375;
                    break;
                case 80:
                    i = -236677644;
                    break;
                case 81:
                    i = -1982954192;
                    break;
                case 82:
                    i = -1683234817;
                    break;
                case 83:
                    i = 1935289694;
                    break;
                case 84:
                    i = 1510890265;
                    break;
                case 85:
                    i = -92373821;
                    break;
                case 86:
                    i = -1667947922;
                    break;
                case 87:
                    i = -1974874756;
                    break;
                case 88:
                    i = 1271507750;
                    break;
                case 89:
                    i = -25408790;
                    break;
                case 90:
                    i = 24750645;
                    break;
                case 91:
                    i = 164727607;
                    break;
                case 92:
                    i = 2128703378;
                    break;
                case 93:
                    i = -1394822915;
                    break;
                case 94:
                    i = 806856358;
                    break;
                case 95:
                    i = 1498817161;
                    break;
                case 96:
                    i = -1324604615;
                    break;
                case 97:
                    i = 654551196;
                    break;
                case 98:
                    i = 223795908;
                    break;
                case 99:
                    i = -2057181612;
                    break;
                case 100:
                    i = 581559469;
                    break;
                case 101:
                    i = -1825349291;
                    break;
                case 102:
                    i = 2074876137;
                    break;
                case 103:
                    i = 736150400;
                    break;
                case 104:
                    i = 1133770954;
                    break;
                case 105:
                    i = 108715443;
                    break;
                case 106:
                    i = 915649381;
                    break;
                case 107:
                    i = -357707761;
                    break;
                case 108:
                    i = 749124347;
                    break;
                case 109:
                    i = 1777972871;
                    break;
                case 110:
                    i = 1732525084;
                    break;
                case 111:
                    i = 1330485688;
                    break;
                case 112:
                    i = 2074895112;
                    break;
                case 113:
                    i = -222119637;
                    break;
                case 114:
                    i = 1394206068;
                    break;
                case 115:
                    i = -1229026977;
                    break;
                case 116:
                    i = -1428148695;
                    break;
                case 117:
                    i = 1207924194;
                    break;
                case 118:
                    i = 659442029;
                    break;
                case 119:
                    i = 1190861345;
                    break;
                case 120:
                    i = -1599688481;
                    break;
                case 121:
                    i = -57477739;
                    break;
                case 122:
                    i = -560493076;
                    break;
                case 123:
                    i = -1218468394;
                    break;
                case 124:
                    i = -1601077833;
                    break;
                case 125:
                    i = 546971466;
                    break;
                case 126:
                    i = 2005207801;
                    break;
                case 127:
                    i = -1545601455;
                    break;
                case 128:
                    i = -107911486;
                    break;
                case 129:
                    i = -1207133609;
                    break;
                case 130:
                    i = -1927349464;
                    break;
                case 131:
                    i = -1223211599;
                    break;
                case 132:
                    i = 1469836594;
                    break;
                case 133:
                    i = 782834117;
                    break;
                case 134:
                    i = -240003849;
                    break;
                case 135:
                    i = -1023509396;
                    break;
                case 136:
                    i = -432161560;
                    break;
                case 137:
                    i = 176451882;
                    break;
                case 138:
                    i = 889539946;
                    break;
                case 139:
                    i = 2109530578;
                    break;
                case 140:
                    i = -287494041;
                    break;
                case 141:
                    i = 1178790400;
                    break;
                case 142:
                    i = 1053442730;
                    break;
                case 143:
                    i = -1043392109;
                    break;
                case 144:
                    i = 504193241;
                    break;
                case 145:
                    i = -965243442;
                    break;
                case 146:
                    i = 185196044;
                    break;
                case 147:
                    i = 82878344;
                    break;
                case 148:
                    i = -2138894244;
                    break;
                case 149:
                    i = 857573692;
                    break;
                case 150:
                    i = -2079076112;
                    break;
                case 151:
                    i = -100331873;
                    break;
                case 152:
                    i = -951939124;
                    break;
                case 153:
                    i = 1255921560;
                    break;
                case 154:
                    i = -1022330864;
                    break;
                case 155:
                    i = -1510655020;
                    break;
                case 156:
                    i = -994677445;
                    break;
                case 157:
                    i = 973322429;
                    break;
                case 158:
                    i = 959920196;
                    break;
                case 159:
                    i = 1615737461;
                    break;
                case 160:
                    i = -154371520;
                    break;
                case 161:
                    i = 255770168;
                    break;
                case 162:
                    i = 1727555677;
                    break;
                case 163:
                    i = 1957593733;
                    break;
                case 164:
                    i = -2043179313;
                    break;
                case 165:
                    i = -1947634802;
                    break;
                case 166:
                    i = -2022857854;
                    break;
                case 167:
                    i = 871399482;
                    break;
                case 168:
                    i = 1841953896;
                    break;
                case 169:
                    i = 40099699;
                    break;
                case 170:
                    i = -1671802464;
                    break;
                case 171:
                    i = -238659539;
                    break;
                case 172:
                    i = -1748648465;
                    break;
                case 173:
                    i = -110008253;
                    break;
                case 174:
                    i = 1831973782;
                    break;
                case 175:
                    i = -2023283967;
                    break;
                case 176:
                    i = 389849979;
                    break;
                case 177:
                    i = -447359486;
                    break;
                case 178:
                    i = -1590240284;
                    break;
                case 179:
                    i = -1137028991;
                    break;
                case 180:
                    i = 980170540;
                    break;
                case 181:
                    i = 2113242704;
                    break;
                case 182:
                    i = 622742639;
                    break;
                case 183:
                    i = 1281432182;
                    break;
                case 184:
                    i = -576322654;
                    break;
                case 185:
                    i = 1494943467;
                    break;
                case 186:
                    i = 2128620455;
                    break;
                case 187:
                    i = -254551651;
                    break;
                case 188:
                    i = 235825940;
                    break;
                case 189:
                    i = 1231330812;
                    break;
                case 190:
                    i = -1176158286;
                    break;
                case 191:
                    i = -1211930421;
                    break;
                case 192:
                    i = -309764085;
                    break;
                case 193:
                    i = 696290003;
                    break;
                case 194:
                    i = -777506859;
                    break;
                case 195:
                    i = 1951199712;
                    break;
                case 196:
                    i = -1228044591;
                    break;
                case 197:
                    i = -930676170;
                    break;
                case 198:
                    i = 1149744711;
                    break;
                case 199:
                    i = 76599839;
                    break;
                case 200:
                    i = 1594597853;
                    break;
                case 201:
                    i = 2074943222;
                    break;
                case 202:
                    i = 186497122;
                    break;
                case 203:
                    i = 2065920487;
                    break;
                case 204:
                    i = 1528911046;
                    break;
                case 205:
                    i = -881044367;
                    break;
                case 206:
                    i = 221936315;
                    break;
                case 207:
                    i = -690408877;
                    break;
                case 208:
                    i = -1909745158;
                    break;
                case 209:
                    i = -345101210;
                    break;
                case 210:
                    i = 1138910376;
                    break;
                case 211:
                    i = 1079829473;
                    break;
                case 212:
                    i = -4297154;
                    break;
                case 213:
                    i = 1384400046;
                    break;
                case 214:
                    i = -1432353256;
                    break;
                case 215:
                    i = -1038985912;
                    break;
                case 216:
                    i = 508338058;
                    break;
                case 217:
                    i = 1316019120;
                    break;
                case 218:
                    i = -1989977770;
                    break;
                case 219:
                    i = 45936267;
                    break;
                case 220:
                    i = -1885096178;
                    break;
                case 221:
                    i = -1184599420;
                    break;
                case 222:
                    i = 1178756925;
                    break;
                case 223:
                    i = -1065586451;
                    break;
                case 224:
                    i = -1022529628;
                    break;
                case 225:
                    i = -925288171;
                    break;
                case 226:
                    i = 318689729;
                    break;
                case 227:
                    i = 238045911;
                    break;
                case 228:
                    i = 266939646;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -235053958;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1618407173;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1150018478;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1839555961;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 451504167;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -245337921;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -848409298;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 405406363;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1054889398;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -921323228;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1630279795;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1799488713;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1817515046;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1709280274;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1642921710;
                    break;
                case 244:
                    i = 698619023;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1727568165;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 95354098;
                    break;
                case 247:
                    i = -741902217;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1444857947;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -523504716;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 685878104;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1739836390;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -395926167;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1416010938;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 153626959;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1773288656;
                    break;
                default:
                    i = 2018595216;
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
            Object[] objArr = new Object[15];
            qE = objArr;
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
    }

    @Override // a.a.a.b.c.b.a.d, a.a.a.b.c.b.b
    public void cd(class_332 context, int mouseX, int mouseY, float partialTicks) {
        int rgb;
        int rgb2;
        int rgb3;
        Color color;
        qk = context.method_51448();
        boolean zSJ = sJ(mouseX, mouseY);
        double dA = this.qu.a(cg() ? 1.0d : 0.0d, 160L, t.gR);
        Color colorLV = C0170k.lH().lV(sq());
        int iMm = zSJ ? C0170k.lH().mm() : C0170k.lH().ml();
        Color color2 = new Color(zSJ ? Io : Ip, true);
        float f = this.yV + 7.0f;
        float f2 = this.yW - 0.5f;
        boolean zMc = C0170k.lH().mc();
        if (zMc) {
            yQ(context, f, f2, yO(zSJ), this.ql.e ? (float) dA : 0.0f);
            float fMin = Math.min(11.0f, f2 - 4.0f);
            float f3 = ((this.U + this.yV) - fMin) - 2.0f;
            float f4 = this.V + ((f2 - fMin) / 2.0f);
            a.a.a.a.b.b.c.dZ(qk, f3, f4, fMin, fMin, 0.0f, sL(l.d(this.ql.a(), avcodec.AV_CODEC_ID_SGA_VIDEO)));
            a.a.a.a.b.b.c.dV(qk, f3, f4, fMin, fMin, 0.0f, sL(a.a.a.a.b.b.i.d), 12, 0.7f);
            yS((zSJ && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) ? (String) on((char) 862584837) : this.ql.J(), this.U + 5.0f, uA(this.V, f2), (f3 - this.U) - 10.0f, (!this.ql.e || cg()) ? a.a.a.a.b.b.i.h : a.a.a.a.b.b.i.i);
        } else if (C0170k.lH().mn.al() != EnumC0171l.dB) {
            a.a.a.a.b.b.c.dy(context.method_51448(), this.U, this.V, this.U + f, (this.V + this.yW) - 0.5f, l.a(color2, new Color(colorLV.getRed(), colorLV.getGreen(), colorLV.getBlue(), iMm), dA).getRGB());
        } else if (dA >= 0.999d) {
            a.a.a.a.b.b.c.dL(context.method_51448(), this.U, this.V, f, f2, C0170k.lH().lP(), C0170k.lH().lQ(), iMm);
        } else {
            a.a.a.a.b.b.c.dy(context.method_51448(), this.U, this.V, this.U + f, this.V + f2, color2.getRGB());
            int iRound = (int) Math.round(((double) iMm) * dA);
            if (iRound > 0) {
                a.a.a.a.b.b.c.dL(context.method_51448(), this.U, this.V, f, f2, C0170k.lH().lP(), C0170k.lH().lQ(), iRound);
            }
        }
        if (!zMc) {
            a.a.a.a.b.b.c.dy(qk, (((this.U - 1.5f) + this.yV) + 0.6f) - 0.5f, this.V + 4.0f, ((this.U + this.yV) + 7.0f) - 2.5f, (this.V + this.yW) - 5.0f, l.d(this.ql.a(), avcodec.AV_CODEC_ID_SGA_VIDEO).getRGB());
            float fUA = uA(this.V, this.yW - 0.5f);
            if (sJ(mouseX, mouseY) && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) {
                sN((String) on((char) 807534597), this.U + 2.3f, fUA, Ir);
            } else {
                sN(this.ql.J(), this.U + 2.3f, fUA, Ir);
            }
        }
        double dA2 = this.qp.a(this.kP ? 1.0d : 0.0d, 200L, t.gR);
        if (dA2 > 0.01d) {
            int i = ((int) this.U) - 1;
            int i2 = ((int) this.V) - 1;
            int i3 = ((int) (this.U + this.yV + 7.0f)) + 1;
            int iRound2 = ((int) Math.round(((double) (this.V + this.yW)) + (175.0d * dA2))) + 1;
            if (zMc) {
                a.a.a.a.b.b.c.er(context, i, i2, i3, iRound2);
            } else {
                context.method_44379(i, i2, i3, iRound2);
            }
            if (zMc) {
                try {
                    a.a.a.a.b.b.c.eu(qk, this.U, this.V + this.yW, f, 175.0f, 9.0f, 0.18f);
                } finally {
                    context.method_44380();
                }
            }
            int i4 = (int) this.U;
            int i5 = (int) (this.V + this.yW);
            int i6 = (int) (this.yV + 7.4f);
            int i7 = i5 + 78 + 4;
            oe(this.ql, i4, i5, i4, i7 + 8, i4, i7, mouseX, mouseY);
            float f5 = i5 + 96.0f;
            float fUA2 = uA(f5, oS());
            String str = (String) on((char) 268500994);
            double d = this.U + 2.3f;
            double d2 = fUA2;
            if (zMc) {
                rgb = sL(ob(mouseX, mouseY) ? a.a.a.a.b.b.i.h : a.a.a.a.b.b.i.i).getRGB();
            } else {
                rgb = ob(mouseX, mouseY) ? Ir : Iq;
            }
            sN(str, d, d2, rgb);
            String str2 = (String) on((char) (-975372284));
            double dOO = ((((this.U + this.yV) - 2.3f) - oO((String) on((char) 887685124))) + 11.7f) - 4.6f;
            double d3 = fUA2;
            if (zMc) {
                rgb2 = sL(od(mouseX, mouseY) ? a.a.a.a.b.b.i.h : a.a.a.a.b.b.i.i).getRGB();
            } else {
                rgb2 = od(mouseX, mouseY) ? Ir : Iq;
            }
            sN(str2, dOO, d3, rgb2);
            float fOS = f5 + oS();
            float fUA3 = uA(fOS, oS());
            String str3 = (String) on((char) (-385613823));
            double d4 = this.U + 2.3f;
            double d5 = fUA3;
            if (zMc) {
                if (this.ql.d) {
                    color = a.a.a.a.b.b.i.k;
                } else {
                    color = oc(mouseX, mouseY) ? a.a.a.a.b.b.i.h : a.a.a.a.b.b.i.i;
                }
                rgb3 = sL(color).getRGB();
            } else if (this.ql.d) {
                rgb3 = l.d(colorLV, avcodec.AV_CODEC_ID_SGA_VIDEO).getRGB();
            } else {
                rgb3 = oc(mouseX, mouseY) ? Ir : Iq;
            }
            sN(str3, d4, d5, rgb3);
            oh(i4, (int) (fOS + oS() + 4.0f), i6, mouseX, mouseY);
        }
    }

    @Override // a.a.a.b.c.b.a.d, a.a.a.b.c.b.b
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && sJ(mouseX, mouseY) && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) {
            this.qm = false;
            this.qn = false;
            this.qo = false;
            this.ql.b(this.ql.i());
            this.ql.d = this.ql.k();
            if (this.ql.e) {
                this.ql.f = this.ql.j();
            }
            uv();
            return;
        }
        if (mouseButton == 0 && (!C0170k.lH().mc() || this.kP)) {
            int i = (int) this.U;
            int i2 = (int) (this.V + this.yW);
            int i3 = (int) (this.yV + 7.4f);
            int i4 = i3 + 3;
            int i5 = i2 + 78 + 4;
            int i6 = i5 + 7 + 1;
            if (nQ(i, i2, i + i3, i2 + 78, mouseX, mouseY)) {
                this.qm = true;
            }
            if (nQ(i, i6, i + i4, i6 + 7, mouseX, mouseY)) {
                this.qn = true;
            }
            if (nQ(i, i5, i + i3, i5 + 7, mouseX, mouseY)) {
                this.qo = true;
            }
            oi(i, i2, i3, mouseX, mouseY);
        }
        if (sJ(mouseX, mouseY)) {
            if (mouseButton == 1) {
                uv();
                this.kP = !this.kP;
            } else if (mouseButton == 0 && this.ql.e) {
                uv();
                this.ql.f = !this.ql.f;
            }
        }
        if (mouseButton == 0 && oc(mouseX, mouseY) && this.kP) {
            this.ql.d = !this.ql.d;
        }
        if (mouseButton == 0 && ob(mouseX, mouseY) && this.kP) {
            uv();
            StringSelection stringSelection = new StringSelection(String.format((String) on((char) (-2119368698)), Integer.valueOf(this.ql.a().getAlpha()), Integer.valueOf(this.ql.a().getRed()), Integer.valueOf(this.ql.a().getGreen()), Integer.valueOf(this.ql.a().getBlue())));
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, stringSelection);
            G.bm((String) on((char) (-2119958521)));
        }
        if (mouseButton == 0 && od(mouseX, mouseY) && this.kP) {
            try {
                if (nY() != null) {
                    if (((String) Objects.requireNonNull(nY())).startsWith((String) on((char) (-669777912)))) {
                        String str = (String) Objects.requireNonNull(nY());
                        this.ql.b(new Color(Integer.valueOf(str.substring(3, 5), 16).intValue(), Integer.valueOf(str.substring(5, 7), 16).intValue(), Integer.valueOf(str.substring(7, 9), 16).intValue(), Integer.valueOf(str.substring(1, 3), 16).intValue()));
                    } else {
                        String[] strArrSplit = nY().split((String) on((char) (-418185207)));
                        this.ql.b(new Color(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2])));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                G.bm((String) on((char) 1260584970));
                this.ql.c(-1);
            }
        }
    }

    public c(a.a.a.b.a.b.b.a setting) {
        super(setting.H());
        this.qp = new o();
        this.qq = new o();
        this.qr = new o();
        this.qs = new o();
        this.qt = new o();
        this.qu = new o();
        this.qw = new o[]{new o(), new o(), new o(), new o()};
        this.qx = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.qy = new String[]{(String) on((char) (-1237516288)), (String) on((char) 798097408), (String) on((char) (-1777270784)), (String) on((char) 761135104)};
        this.qz = new boolean[]{false, false, false, false};
        this.qA = false;
        this.qB = false;
        this.qC = false;
        this.qD = false;
        this.ql = setting;
        double d = cg() ? 1.0d : 0.0d;
        this.qu.b = d;
        this.qu.c = d;
    }

    public void oi(int pickerX, int pickerY, int pickerWidth, int mouseX, int mouseY) {
        int i = ((pickerWidth - 10) - 24) - (4 * 3);
        int iOS = (int) (pickerY + 96.0f + (oS() * 2) + 4.0f);
        Color colorA = this.ql.a();
        int[] iArr = {colorA.getRed(), colorA.getGreen(), colorA.getBlue(), colorA.getAlpha()};
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iOS + (i2 * (6 + 5));
            int i4 = pickerX + 10 + 4;
            if (nQ(i4, i3, i4 + i, i3 + 6, mouseX, mouseY)) {
                switch (i2) {
                    case 0:
                        this.qA = true;
                        break;
                    case 1:
                        this.qB = true;
                        break;
                    case 2:
                        this.qC = true;
                        break;
                    case 3:
                        this.qD = true;
                        break;
                }
                return;
            }
            int i5 = i4 + i + 4;
            int i6 = i3 - 2;
            if (nQ(i5, i6, i5 + 24, i6 + 10, mouseX, mouseY)) {
                if (this.qz[i2]) {
                    ol(i2);
                } else {
                    this.qz[i2] = true;
                    this.qy[i2] = String.valueOf(iArr[i2]);
                }
                for (int i7 = 0; i7 < 4; i7++) {
                    if (i7 != i2 && this.qz[i7]) {
                        ol(i7);
                    }
                }
                return;
            }
        }
        for (int i8 = 0; i8 < 4; i8++) {
            if (this.qz[i8]) {
                ol(i8);
            }
        }
    }

    public static void nU(int left, int top, int right, int bottom, int startColor, int endColor) {
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), right, top, 0.0f).method_22915(((endColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((endColor >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((endColor >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (((endColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f) * nS());
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), left, top, 0.0f).method_22915(((startColor >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((startColor >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (startColor & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (((startColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f) * nS());
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), left, bottom, 0.0f).method_22915(((startColor >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((startColor >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (startColor & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (((startColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f) * nS());
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), right, bottom, 0.0f).method_22915(((endColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((endColor >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((endColor >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (((endColor >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f) * nS());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public static void nZ(double left, double top, double right, double bottom, Color color, float lineWidth) {
        if (left < right) {
            left = right;
            right = left;
        }
        if (top < bottom) {
            top = bottom;
            bottom = top;
        }
        float rgb = ((color.getRGB() >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float rgb2 = ((color.getRGB() >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float rgb3 = ((color.getRGB() >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        float rgb4 = (color.getRGB() & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f;
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), (float) left, (float) bottom, 0.0f).method_22915(rgb2, rgb3, rgb4, rgb);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), (float) right, (float) bottom, 0.0f).method_22915(rgb2, rgb3, rgb4, rgb);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), (float) right, (float) top, 0.0f).method_22915(rgb2, rgb3, rgb4, rgb);
        class_287VarMethod_60827.method_22918(qk.method_23760().method_23761(), (float) left, (float) top, 0.0f).method_22915(rgb2, rgb3, rgb4, rgb);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    public void oh(int x, int y, int width, int mouseX, int mouseY) {
        Color colorA = this.ql.a();
        int red = colorA.getRed();
        int green = colorA.getGreen();
        int blue = colorA.getBlue();
        int alpha = colorA.getAlpha();
        int i = ((width - 10) - 24) - (4 * 3);
        String[] strArr = {(String) on((char) 1046151179), (String) on((char) 891289612), (String) on((char) (-2079588339)), (String) on((char) 1809514510)};
        int[] iArr = {red, green, blue, alpha};
        Color[] colorArr = {Color.RED, Color.GREEN, Color.BLUE, Color.GRAY};
        if (this.qA || this.qB || this.qC || this.qD) {
            int i2 = x + 10 + 4;
            if (GLFW.glfwGetMouseButton(Bh.method_22683().method_4490(), 0) == 1) {
                int iMin = (int) (Math.min(1.0f, Math.max(0.0f, (mouseX - i2) / i)) * 255.0f);
                if (this.qA) {
                    red = iMin;
                } else if (this.qB) {
                    green = iMin;
                } else if (this.qC) {
                    blue = iMin;
                } else if (this.qD) {
                    alpha = iMin;
                }
                this.ql.b(new Color(red, green, blue, alpha));
            } else {
                this.qA = false;
                this.qB = false;
                this.qC = false;
                this.qD = false;
            }
        }
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = y + (i3 * (6 + 5));
            int i5 = x + 10 + 4;
            int i6 = (int) (i * (iArr[i3] / 255.0f));
            Color color = colorArr[i3];
            int i7 = i5 + i6;
            int i8 = i5 + i + 4;
            int i9 = i4 - 2;
            boolean z = this.qz[i3];
            boolean zMc = C0170k.lH().mc();
            if (zMc) {
                sM(strArr[i3], x, i4, sL(a.a.a.a.b.b.i.i));
                a.a.a.a.b.b.c.dZ(qk, i5, i4 + 1.0f, i, 4.0f, 2.0f, sL(l.d(a.a.a.a.b.b.i.b, 90)));
                if (i6 > 0) {
                    a.a.a.a.b.b.c.dZ(qk, i5, i4 + 1.0f, i6, 4.0f, Math.min(2.0f, i6 / 2.0f), sL(l.a(a.a.a.a.b.b.i.b, color, 0.55d)));
                }
                a.a.a.a.b.b.c.dO(qk, i7, i4 + 3.0f, 2.5f, sL(a.a.a.a.b.b.i.h), 20);
                float fA = (float) this.qw[i3].a(z ? 1.0d : 0.0d, 140L, t.gR);
                a.a.a.a.b.b.c.dZ(qk, i8, i9, 24, 10, 3.0f, sL(l.d(a.a.a.a.b.b.i.b, 30)));
                a.a.a.a.b.b.c.dV(qk, i8, i9, 24, 10, 3.0f, sL(l.a(a.a.a.a.b.b.i.d, a.a.a.a.b.b.i.k, fA)), 12, 0.7f);
            } else {
                sN(strArr[i3], x, i4, Iq);
                a.a.a.a.b.b.c.dy(qk, i5, i4, i5 + i, i4 + 6, Ip);
                a.a.a.a.b.b.c.dy(qk, i5, i4, i5 + i6, i4 + 6, color.getRGB());
                a.a.a.a.b.b.c.dy(qk, i7 - 1, i4 - 1, i7 + 1, i4 + 6 + 1, -1);
                a.a.a.a.b.b.c.dy(qk, i8, i9, i8 + 24, i9 + 10, z ? Io : Ip);
            }
            String strValueOf = z ? this.qy[i3] + h.II() : String.valueOf(iArr[i3]);
            int i10 = z ? Ir : Iq;
            if (zMc) {
                yS(strValueOf, i8 + 2.0f, i9 + 1.0f, 24 - 4.0f, z ? a.a.a.a.b.b.i.h : a.a.a.a.b.b.i.i);
            } else {
                sN(strValueOf, i8 + 2, i9 + 1, i10);
            }
        }
    }

    public void of(int x, int y, int width, int height, float hue, boolean snap) {
        int i = 0;
        if (height > width) {
            a.a.a.a.b.b.c.dy(qk, x, y, x + width, y + 4, -65536);
            int i2 = y + 4;
            for (int i3 = 0; i3 < 6; i3++) {
                nX(x, i2 + (i * (height / 6.0f)), x + width, i2 + ((i + 1) * (height / 6.0f)), Color.HSBtoRGB(i / 6.0f, 1.0f, 1.0f), Color.HSBtoRGB((i + 1) / 6.0f, 1.0f, 1.0f), false);
                i++;
            }
            int iRound = (int) Math.round(this.qs.a(((int) (i2 + (height * hue))) - 4, snap ? 40L : 120L, t.gN));
            a.a.a.a.b.b.c.dy(qk, x, iRound - 1, x + width, iRound + 1, -1);
            nZ(x, iRound - 1, x + width, iRound + 1, Color.BLACK, 1.0f);
            return;
        }
        for (int i4 = 0; i4 < 6; i4++) {
            nV(x + (i * (width / 6)), y, x + ((i + 1) * (width / 6)) + 3, y + height, Color.HSBtoRGB(i / 6.0f, 1.0f, 1.0f), Color.HSBtoRGB((i + 1) / 6.0f, 1.0f, 1.0f), true);
            i++;
        }
        int iRound2 = (int) Math.round(this.qs.a((int) (x + (width * hue)), snap ? 40L : 120L, t.gN));
        if (C0170k.lH().mc()) {
            a.a.a.a.b.b.c.dZ(qk, iRound2 - 1.5f, y - 1.0f, 3.0f, height + 2.0f, 1.5f, sL(a.a.a.a.b.b.i.h));
        } else {
            a.a.a.a.b.b.c.dy(qk, iRound2 - 1, y - 1.2f, iRound2 + 1, y + height + 1.2f, -1);
            nZ(((double) iRound2) - 1.2d, ((double) y) - 1.2d, ((double) iRound2) + 1.2d, ((double) (y + height)) + 1.2d, Color.BLACK, 0.1f);
        }
    }

    @Override // a.a.a.b.c.b.b
    public void ce() {
        sC(!this.ql.F());
    }

    private static float nS() {
        if (C0170k.lH().mc()) {
            return C0170k.lH().mk() * a.a.a.a.b.b.c.es();
        }
        return 1.0f;
    }

    private static Object on(char c) {
        return ((Object[]) qE)[c];
    }
}
