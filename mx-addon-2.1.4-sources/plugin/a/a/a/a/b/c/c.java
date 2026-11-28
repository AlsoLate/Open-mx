package a.a.a.a.b.c;

import a.a.a.b.a.a.i.H;
import com.google.common.base.Preconditions;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2IntArrayMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.awt.Color;
import java.awt.Font;
import java.io.Closeable;
import java.security.MessageDigest;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.bytedeco.ffmpeg.global.avcodec;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/c/c.class */
public class c implements Closeable {
    private final float d;
    private static final char k;
    private static final Random l;
    private static final char j;
    private Font[] h;
    private static final int b;
    private static final Object2ObjectArrayMap c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Char2IntArrayMap f51a;
    static Object m;
    private final ObjectList e = new ObjectArrayList();
    private final Char2ObjectArrayMap f = new Char2ObjectArrayMap();
    private int g = 0;
    private int i = -1;

    public void k(class_4587 stack, String s, float x, float y, float r, float g, float b2, float a2) {
        h(stack, s, x - (l(s) / 2.0f), y, r, g, b2, a2);
    }

    @Contract(value = "-> new", pure = true)
    @NotNull
    public static class_2960 p() {
        return class_2960.method_60655(((String) u((char) 268566528)).toLowerCase(), "temp/" + q(32));
    }

    public void h(@NotNull class_4587 stack, @NotNull String s, float x, float y, float r, float g, float b2, float a2) {
        i(stack, s, (float) (((double) x) + 0.5d), (float) (((double) y) + 0.5d), 0.0f, 0.0f, 0.0f, a2, true);
        i(stack, s, x, y, r, g, b2, a2, false);
    }

    private static String q(int length) {
        return (String) IntStream.range(0, length).mapToObj(operand -> {
            return String.valueOf((char) l.nextInt(97, 123));
        }).collect(Collectors.joining());
    }

    public void i(@NotNull class_4587 stack, @NotNull String s, float x, float y, float r, float g, float b2, float a2, boolean shadow) {
        c();
        float f = r;
        float f2 = g;
        float f3 = b2;
        stack.method_22903();
        stack.method_46416(x, y, 0.0f);
        stack.method_22905(1.0f / this.g, 1.0f / this.g, 1.0f);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        RenderSystem.setShader(class_757::method_34543);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = stack.method_23760().method_23761();
        char[] charArray = s.toCharArray();
        float fAb = 0.0f;
        float fM = 0.0f;
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < charArray.length; i2++) {
            char c2 = charArray[i2];
            if (z) {
                z = false;
                char upperCase = Character.toUpperCase(c2);
                if (f51a.containsKey(upperCase) && !shadow) {
                    int[] iArrO = o(f51a.get(upperCase));
                    f = iArrO[0] / 255.0f;
                    f2 = iArrO[1] / 255.0f;
                    f3 = iArrO[2] / 255.0f;
                } else if (upperCase == 'R') {
                    f = r;
                    f2 = g;
                    f3 = b2;
                }
            } else if (c2 == 167) {
                z = true;
            } else if (c2 == '\n') {
                fM += m(s.substring(i, i2)) * this.g;
                fAb = 0.0f;
                i = i2 + 1;
            } else {
                i iVarG = g(c2);
                if (iVarG.ad() != ' ') {
                    ((ObjectList) c.computeIfAbsent(iVarG.am().e, integer -> {
                        return new ObjectArrayList();
                    })).add(new a(fAb, fM, f, f2, f3, iVarG));
                }
                fAb += iVarG.ab();
            }
        }
        ObjectIterator it = c.keySet().iterator();
        while (it.hasNext()) {
            class_2960 class_2960Var = (class_2960) it.next();
            RenderSystem.setShaderTexture(0, class_2960Var);
            List<a> list = (List) c.get(class_2960Var);
            class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            for (a aVar : list) {
                float f4 = aVar.f49a;
                float f5 = aVar.b;
                float f6 = aVar.c;
                float f7 = aVar.d;
                float f8 = aVar.e;
                i iVar = aVar.f;
                d dVarAm = iVar.am();
                float fAb2 = iVar.ab();
                float fAc = iVar.ac();
                float fZ = iVar.Z() / dVarAm.g;
                float fAa = iVar.aa() / dVarAm.h;
                float fZ2 = (iVar.Z() + iVar.ab()) / dVarAm.g;
                float fAa2 = (iVar.aa() + iVar.ac()) / dVarAm.h;
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4 + 0.0f, f5 + fAc, 0.0f).method_22913(fZ, fAa2).method_22915(f6, f7, f8, a2);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4 + fAb2, f5 + fAc, 0.0f).method_22913(fZ2, fAa2).method_22915(f6, f7, f8, a2);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4 + fAb2, f5 + 0.0f, 0.0f).method_22913(fZ2, fAa).method_22915(f6, f7, f8, a2);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4 + 0.0f, f5 + 0.0f, 0.0f).method_22913(fZ, fAa).method_22915(f6, f7, f8, a2);
            }
            class_286.method_43433(class_287VarMethod_60827.method_60800());
        }
        stack.method_22909();
        c.clear();
    }

    public float l(String text) {
        float fAb;
        float f = 0.0f;
        float fMax = 0.0f;
        for (char c2 : b(text).toCharArray()) {
            if (c2 == '\n') {
                fMax = Math.max(f, fMax);
                fAb = 0.0f;
            } else {
                i iVarG = g(c2);
                fAb = f + ((iVarG == null ? 1.0f : iVarG.ab()) / this.g);
            }
            f = fAb;
        }
        return Math.max(f, fMax);
    }

    private void d(Font[] fonts, float sizePx) {
        this.i = n();
        this.g = this.i;
        this.h = new Font[fonts.length];
        for (int i = 0; i < fonts.length; i++) {
            this.h[i] = fonts[i].deriveFont(sizePx * this.g);
        }
    }

    public void j(@NotNull class_4587 stack, @NotNull String s, float x, float y) {
        c();
        stack.method_22903();
        stack.method_46416(x, y, 0.0f);
        stack.method_22905(1.0f / this.g, 1.0f / this.g, 1.0f);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        RenderSystem.setShader(class_757::method_34543);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = stack.method_23760().method_23761();
        char[] charArray = s.toCharArray();
        float fAb = 0.0f;
        float fM = 0.0f;
        int i = 0;
        float alpha = 1.0f;
        for (int i2 = 0; i2 < charArray.length; i2++) {
            char c2 = charArray[i2];
            Color colorLU = H.MH.lU();
            alpha = colorLU.getAlpha() / 255.0f;
            if (c2 == '\n') {
                fM += m(s.substring(i, i2)) * this.g;
                fAb = 0.0f;
                i = i2 + 1;
            } else {
                i iVarG = g(c2);
                if (iVarG.ad() != ' ') {
                    ((ObjectList) c.computeIfAbsent(iVarG.am().e, integer -> {
                        return new ObjectArrayList();
                    })).add(new a(fAb, fM, colorLU.getRed() / 255.0f, colorLU.getGreen() / 255.0f, colorLU.getBlue() / 255.0f, iVarG));
                }
                fAb += iVarG.ab();
            }
        }
        ObjectIterator it = c.keySet().iterator();
        while (it.hasNext()) {
            class_2960 class_2960Var = (class_2960) it.next();
            RenderSystem.setShaderTexture(0, class_2960Var);
            List<a> list = (List) c.get(class_2960Var);
            class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            for (a aVar : list) {
                float f = aVar.f49a;
                float f2 = aVar.b;
                float f3 = aVar.c;
                float f4 = aVar.d;
                float f5 = aVar.e;
                i iVar = aVar.f;
                d dVarAm = iVar.am();
                float fAb2 = iVar.ab();
                float fAc = iVar.ac();
                float fZ = iVar.Z() / dVarAm.g;
                float fAa = iVar.aa() / dVarAm.h;
                float fZ2 = (iVar.Z() + iVar.ab()) / dVarAm.g;
                float fAa2 = (iVar.aa() + iVar.ac()) / dVarAm.h;
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + 0.0f, f2 + fAc, 0.0f).method_22913(fZ, fAa2).method_22915(f3, f4, f5, alpha);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + fAb2, f2 + fAc, 0.0f).method_22913(fZ2, fAa2).method_22915(f3, f4, f5, alpha);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + fAb2, f2 + 0.0f, 0.0f).method_22913(fZ2, fAa).method_22915(f3, f4, f5, alpha);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + 0.0f, f2 + 0.0f, 0.0f).method_22913(fZ, fAa).method_22915(f3, f4, f5, alpha);
            }
            class_286.method_43433(class_287VarMethod_60827.method_60800());
        }
        stack.method_22909();
        c.clear();
    }

    private i f(char glyph) {
        ObjectListIterator it = this.e.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.c(glyph)) {
                return dVar.a(glyph);
            }
        }
        int iA = a(glyph);
        return e((char) iA, (char) (iA + 256)).a(glyph);
    }

    private static int a(int x) {
        return 256 * ((int) Math.floor(((double) x) / 256.0d));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ObjectListIterator it = this.e.iterator();
        while (it.hasNext()) {
            ((d) it.next()).b();
        }
        this.e.clear();
        this.f.clear();
    }

    @Contract(value = "_ -> new", pure = true)
    public static int[] o(int in) {
        return new int[]{(in >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO, (in >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO, in & avcodec.AV_CODEC_ID_SGA_VIDEO};
    }

    static {
        int i;
        byte[] bytes = "ZÍyí#æl\u0010+á\u001eòwà¤ÒçëöÆN\u001f\u001bNí\u0004V\u009dU)Hþ\u009d©ÿ½Sf8å\\°\u009f\u0088,\u008e\fÊË2!'Võ¡ûB§Í¯S*ªF".getBytes("ISO_8859_1");
        byte[] bytes2 = "Ug\u009f`\u0093Ü\u0003l".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1355898147;
                    break;
                case 1:
                    i = -218928856;
                    break;
                case 2:
                    i = -1262129523;
                    break;
                case 3:
                    i = 1339113438;
                    break;
                case 4:
                    i = -138213244;
                    break;
                case 5:
                    i = 362486116;
                    break;
                case 6:
                    i = 1215178651;
                    break;
                case 7:
                    i = 864701143;
                    break;
                case 8:
                    i = -1923779090;
                    break;
                case 9:
                    i = -1832959216;
                    break;
                case 10:
                    i = 1828985218;
                    break;
                case 11:
                    i = -995118157;
                    break;
                case 12:
                    i = -120606340;
                    break;
                case 13:
                    i = -771856479;
                    break;
                case 14:
                    i = -2004342662;
                    break;
                case 15:
                    i = 393464606;
                    break;
                case 16:
                    i = 890493310;
                    break;
                case 17:
                    i = -269726073;
                    break;
                case 18:
                    i = -81827735;
                    break;
                case 19:
                    i = -646852074;
                    break;
                case 20:
                    i = -395491351;
                    break;
                case 21:
                    i = 1730145038;
                    break;
                case 22:
                    i = -1513459841;
                    break;
                case 23:
                    i = -87131366;
                    break;
                case 24:
                    i = -1070825844;
                    break;
                case 25:
                    i = -2023589107;
                    break;
                case 26:
                    i = -1575500847;
                    break;
                case 27:
                    i = 655085367;
                    break;
                case 28:
                    i = 1258470732;
                    break;
                case 29:
                    i = -690625521;
                    break;
                case 30:
                    i = -890238370;
                    break;
                case 31:
                    i = 1428593402;
                    break;
                case 32:
                    i = -1345758660;
                    break;
                case 33:
                    i = 397785061;
                    break;
                case 34:
                    i = -1149329636;
                    break;
                case 35:
                    i = -582823597;
                    break;
                case 36:
                    i = -1971367673;
                    break;
                case 37:
                    i = 1672962094;
                    break;
                case 38:
                    i = -266228615;
                    break;
                case 39:
                    i = 479179475;
                    break;
                case 40:
                    i = 554278959;
                    break;
                case 41:
                    i = 21192493;
                    break;
                case 42:
                    i = 1517876672;
                    break;
                case 43:
                    i = -983332024;
                    break;
                case 44:
                    i = -1695982879;
                    break;
                case 45:
                    i = -1073047710;
                    break;
                case 46:
                    i = 492497929;
                    break;
                case 47:
                    i = -988129403;
                    break;
                case 48:
                    i = -1394305495;
                    break;
                case 49:
                    i = -1760032400;
                    break;
                case 50:
                    i = 736871391;
                    break;
                case 51:
                    i = -633230015;
                    break;
                case 52:
                    i = 1506646975;
                    break;
                case 53:
                    i = 1336973528;
                    break;
                case 54:
                    i = 411733638;
                    break;
                case 55:
                    i = -279988190;
                    break;
                case 56:
                    i = -966397754;
                    break;
                case 57:
                    i = 1935120298;
                    break;
                case 58:
                    i = -1459313528;
                    break;
                case 59:
                    i = 1741298418;
                    break;
                case 60:
                    i = 1309749028;
                    break;
                case 61:
                    i = -1050129778;
                    break;
                case 62:
                    i = 1975509681;
                    break;
                case 63:
                    i = 1386022493;
                    break;
                case 64:
                    i = -756693721;
                    break;
                case 65:
                    i = -1088315420;
                    break;
                case 66:
                    i = 1703965247;
                    break;
                case 67:
                    i = -474877371;
                    break;
                case 68:
                    i = -605552578;
                    break;
                case 69:
                    i = -1258112640;
                    break;
                case 70:
                    i = -1208536480;
                    break;
                case 71:
                    i = 1675141536;
                    break;
                case 72:
                    i = 1243483551;
                    break;
                case 73:
                    i = -1557388424;
                    break;
                case 74:
                    i = 1070725424;
                    break;
                case 75:
                    i = -1744015359;
                    break;
                case 76:
                    i = -151924693;
                    break;
                case 77:
                    i = 2103621435;
                    break;
                case 78:
                    i = -1319683676;
                    break;
                case 79:
                    i = 1397432443;
                    break;
                case 80:
                    i = 1178579498;
                    break;
                case 81:
                    i = -1014065188;
                    break;
                case 82:
                    i = 2076885876;
                    break;
                case 83:
                    i = -942567268;
                    break;
                case 84:
                    i = -624963215;
                    break;
                case 85:
                    i = 1315030465;
                    break;
                case 86:
                    i = -1712212153;
                    break;
                case 87:
                    i = 1088822549;
                    break;
                case 88:
                    i = 241774860;
                    break;
                case 89:
                    i = -1099483956;
                    break;
                case 90:
                    i = 1613226244;
                    break;
                case 91:
                    i = 748654516;
                    break;
                case 92:
                    i = 1480904853;
                    break;
                case 93:
                    i = 1341413634;
                    break;
                case 94:
                    i = 1683555731;
                    break;
                case 95:
                    i = -258809868;
                    break;
                case 96:
                    i = 1344326150;
                    break;
                case 97:
                    i = 583312749;
                    break;
                case 98:
                    i = -1086006214;
                    break;
                case 99:
                    i = -1941884897;
                    break;
                case 100:
                    i = -722344110;
                    break;
                case 101:
                    i = 556230327;
                    break;
                case 102:
                    i = -1348678837;
                    break;
                case 103:
                    i = -607992124;
                    break;
                case 104:
                    i = -290176918;
                    break;
                case 105:
                    i = 951973460;
                    break;
                case 106:
                    i = -218718847;
                    break;
                case 107:
                    i = -1413293217;
                    break;
                case 108:
                    i = 780259262;
                    break;
                case 109:
                    i = 1322335735;
                    break;
                case 110:
                    i = 1451209669;
                    break;
                case 111:
                    i = 950768179;
                    break;
                case 112:
                    i = -1985991811;
                    break;
                case 113:
                    i = 1147331318;
                    break;
                case 114:
                    i = 907050710;
                    break;
                case 115:
                    i = 354452189;
                    break;
                case 116:
                    i = 1421127777;
                    break;
                case 117:
                    i = 588234293;
                    break;
                case 118:
                    i = 66600617;
                    break;
                case 119:
                    i = 1926853467;
                    break;
                case 120:
                    i = 492885870;
                    break;
                case 121:
                    i = -1643224041;
                    break;
                case 122:
                    i = -220900354;
                    break;
                case 123:
                    i = -69835931;
                    break;
                case 124:
                    i = -1870754131;
                    break;
                case 125:
                    i = -68300341;
                    break;
                case 126:
                    i = 1699649998;
                    break;
                case 127:
                    i = -1677661167;
                    break;
                case 128:
                    i = 1817098057;
                    break;
                case 129:
                    i = 459644647;
                    break;
                case 130:
                    i = -1849256048;
                    break;
                case 131:
                    i = 199134278;
                    break;
                case 132:
                    i = 510279661;
                    break;
                case 133:
                    i = 147471148;
                    break;
                case 134:
                    i = -1972793513;
                    break;
                case 135:
                    i = -1891990170;
                    break;
                case 136:
                    i = 795369684;
                    break;
                case 137:
                    i = -942861279;
                    break;
                case 138:
                    i = -1870422858;
                    break;
                case 139:
                    i = 367343901;
                    break;
                case 140:
                    i = -130877176;
                    break;
                case 141:
                    i = -413551377;
                    break;
                case 142:
                    i = -987987278;
                    break;
                case 143:
                    i = -602779879;
                    break;
                case 144:
                    i = 1764499893;
                    break;
                case 145:
                    i = -656527985;
                    break;
                case 146:
                    i = 749392476;
                    break;
                case 147:
                    i = 1522400707;
                    break;
                case 148:
                    i = 1742102580;
                    break;
                case 149:
                    i = 442392940;
                    break;
                case 150:
                    i = -527926029;
                    break;
                case 151:
                    i = 303380301;
                    break;
                case 152:
                    i = -1763500633;
                    break;
                case 153:
                    i = 546769865;
                    break;
                case 154:
                    i = -1158736054;
                    break;
                case 155:
                    i = -1352417896;
                    break;
                case 156:
                    i = 1151417458;
                    break;
                case 157:
                    i = -1116829784;
                    break;
                case 158:
                    i = -639482179;
                    break;
                case 159:
                    i = -1329191206;
                    break;
                case 160:
                    i = -419430350;
                    break;
                case 161:
                    i = -62998856;
                    break;
                case 162:
                    i = -690805780;
                    break;
                case 163:
                    i = -770868670;
                    break;
                case 164:
                    i = -1996971005;
                    break;
                case 165:
                    i = 711237632;
                    break;
                case 166:
                    i = 1546622827;
                    break;
                case 167:
                    i = -752553211;
                    break;
                case 168:
                    i = 225655715;
                    break;
                case 169:
                    i = -466121566;
                    break;
                case 170:
                    i = -205719812;
                    break;
                case 171:
                    i = 270658896;
                    break;
                case 172:
                    i = 1172427057;
                    break;
                case 173:
                    i = 2119350959;
                    break;
                case 174:
                    i = 550326949;
                    break;
                case 175:
                    i = -1456395744;
                    break;
                case 176:
                    i = -921249213;
                    break;
                case 177:
                    i = 1312426520;
                    break;
                case 178:
                    i = 2085838404;
                    break;
                case 179:
                    i = -871108529;
                    break;
                case 180:
                    i = -678793077;
                    break;
                case 181:
                    i = 219357477;
                    break;
                case 182:
                    i = -19869739;
                    break;
                case 183:
                    i = -183329822;
                    break;
                case 184:
                    i = -1349262910;
                    break;
                case 185:
                    i = -2001607495;
                    break;
                case 186:
                    i = -1722315246;
                    break;
                case 187:
                    i = -1989035825;
                    break;
                case 188:
                    i = -1538027459;
                    break;
                case 189:
                    i = -607100661;
                    break;
                case 190:
                    i = -476693299;
                    break;
                case 191:
                    i = 215071930;
                    break;
                case 192:
                    i = 1600338777;
                    break;
                case 193:
                    i = -1825084541;
                    break;
                case 194:
                    i = -311639574;
                    break;
                case 195:
                    i = -458169768;
                    break;
                case 196:
                    i = -1641999406;
                    break;
                case 197:
                    i = 740201558;
                    break;
                case 198:
                    i = 655230197;
                    break;
                case 199:
                    i = 1422515541;
                    break;
                case 200:
                    i = -909361125;
                    break;
                case 201:
                    i = -1117830822;
                    break;
                case 202:
                    i = 260041882;
                    break;
                case 203:
                    i = 1132547230;
                    break;
                case 204:
                    i = 871350512;
                    break;
                case 205:
                    i = -92274668;
                    break;
                case 206:
                    i = -1365552523;
                    break;
                case 207:
                    i = -1036047282;
                    break;
                case 208:
                    i = -519913529;
                    break;
                case 209:
                    i = 39478257;
                    break;
                case 210:
                    i = 1371637728;
                    break;
                case 211:
                    i = 431013373;
                    break;
                case 212:
                    i = 1609814520;
                    break;
                case 213:
                    i = 342819985;
                    break;
                case 214:
                    i = 429233838;
                    break;
                case 215:
                    i = -1195211913;
                    break;
                case 216:
                    i = -1731812249;
                    break;
                case 217:
                    i = -1390379978;
                    break;
                case 218:
                    i = 1868783424;
                    break;
                case 219:
                    i = 1441359292;
                    break;
                case 220:
                    i = 79832569;
                    break;
                case 221:
                    i = 323443722;
                    break;
                case 222:
                    i = -1027659045;
                    break;
                case 223:
                    i = -2142433078;
                    break;
                case 224:
                    i = -769186423;
                    break;
                case 225:
                    i = -836857857;
                    break;
                case 226:
                    i = 260864187;
                    break;
                case 227:
                    i = -388685077;
                    break;
                case 228:
                    i = -632950216;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 447260241;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1170016295;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1522679150;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 2102100854;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1889790950;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1472919514;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1617928163;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1048243546;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1305719914;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -66374289;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -828207000;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -161260173;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1267168138;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 802977452;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1083259705;
                    break;
                case 244:
                    i = 1953814736;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1938335587;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 243480339;
                    break;
                case 247:
                    i = -92829292;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1696632296;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -574671928;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 961245591;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 419219120;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 761362845;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1887729767;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -434746965;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1698318085;
                    break;
                default:
                    i = -1336108258;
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
            Object[] objArr = new Object[2];
            m = objArr;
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
        k = 'z';
        j = 'a';
        b = 256;
        f51a = new f();
        c = new Object2ObjectArrayMap();
        l = new Random();
    }

    public float m(String text) {
        float fMax;
        char[] charArray = b(text).toCharArray();
        if (charArray.length == 0) {
            charArray = new char[]{' '};
        }
        float fAc = 0.0f;
        float f = 0.0f;
        for (char c2 : charArray) {
            if (c2 == '\n') {
                if (fAc == 0.0f) {
                    fAc = g(' ').ac() / this.g;
                }
                f += fAc;
                fMax = 0.0f;
            } else {
                fMax = Math.max(g(c2).ac() / this.g, fAc);
            }
            fAc = fMax;
        }
        return fAc + f;
    }

    private void c() {
        if (n() != this.i) {
            close();
            d(this.h, this.d);
        }
    }

    @NotNull
    private d e(char from, char to) {
        d dVar = new d(from, to, this.h, p());
        this.e.add(dVar);
        return dVar;
    }

    public static int n() {
        return (int) a.a.a.a.b.a.Bh.method_22683().method_4495();
    }

    private i g(char glyph) {
        return (i) this.f.computeIfAbsent(glyph, this::f);
    }

    @NotNull
    public static String b(@NotNull String text) {
        char[] charArray = text.toCharArray();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < charArray.length) {
            char c2 = charArray[i];
            if (c2 == 167) {
                i++;
            } else {
                sb.append(c2);
            }
            i++;
        }
        return sb.toString();
    }

    public c(Font[] fonts, float sizePx) {
        Preconditions.checkArgument(fonts.length > 0, (String) u((char) 1374486529));
        this.d = sizePx;
        d(fonts, sizePx);
    }

    private static Object u(char c2) {
        return ((Object[]) m)[c2];
    }
}
