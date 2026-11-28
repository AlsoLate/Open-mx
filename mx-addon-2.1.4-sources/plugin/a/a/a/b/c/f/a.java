package a.a.a.b.c.f;

import a.a.a.a.b.b.c;
import a.a.a.b.c.i;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/f/a.class */
public class a extends class_437 {
    public static b h;
    private List i;
    public static b g;
    static Object j;

    public boolean method_25406(double mouseX, double mouseY, int button) {
        this.i.forEach(w -> {
            w.j(mouseX, mouseY, button);
        });
        return super.method_25406(mouseX, mouseY, button);
    }

    public a(b... windows) {
        super(class_2561.method_30163((String) m((char) (-782827520))));
        this.i = new ArrayList();
        this.i.clear();
        g = null;
        this.i = Arrays.stream(windows).toList();
    }

    public boolean method_25400(char key, int keyCode) {
        this.i.stream().filter((v0) -> {
            return v0.v();
        }).forEach(w -> {
            w.d(key, keyCode);
        });
        return super.method_25400(key, keyCode);
    }

    static {
        int i;
        byte[] bytes = "0\u0083â%Ð\u0096Â¤µÍÙ\u008dvìKm!Ê\u0082\u0001-)vÕ\u000bd\u001cc8`@7\u009bË£e¦k\u0018ÈXêBQ\u0081¦\u0087¦".getBytes("ISO_8859_1");
        byte[] bytes2 = "ËH\u001dR&`3Ê".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 99924015;
                    break;
                case 1:
                    i = -1758619512;
                    break;
                case 2:
                    i = -1580469098;
                    break;
                case 3:
                    i = 318196584;
                    break;
                case 4:
                    i = -349627029;
                    break;
                case 5:
                    i = 1333700800;
                    break;
                case 6:
                    i = -679408103;
                    break;
                case 7:
                    i = 1426539285;
                    break;
                case 8:
                    i = 1758802634;
                    break;
                case 9:
                    i = 871153400;
                    break;
                case 10:
                    i = -344340618;
                    break;
                case 11:
                    i = -1270348280;
                    break;
                case 12:
                    i = 721215849;
                    break;
                case 13:
                    i = -1492371472;
                    break;
                case 14:
                    i = 763937073;
                    break;
                case 15:
                    i = -150647765;
                    break;
                case 16:
                    i = -1221245193;
                    break;
                case 17:
                    i = 666198213;
                    break;
                case 18:
                    i = 1448567213;
                    break;
                case 19:
                    i = -1513693684;
                    break;
                case 20:
                    i = 1474257840;
                    break;
                case 21:
                    i = -319368997;
                    break;
                case 22:
                    i = -583461132;
                    break;
                case 23:
                    i = -1828589295;
                    break;
                case 24:
                    i = 1816436024;
                    break;
                case 25:
                    i = -255419973;
                    break;
                case 26:
                    i = -131897312;
                    break;
                case 27:
                    i = 1524440948;
                    break;
                case 28:
                    i = 694668350;
                    break;
                case 29:
                    i = 1286502816;
                    break;
                case 30:
                    i = -611598283;
                    break;
                case 31:
                    i = -379131603;
                    break;
                case 32:
                    i = 1094120260;
                    break;
                case 33:
                    i = 212835953;
                    break;
                case 34:
                    i = -1232660062;
                    break;
                case 35:
                    i = -1053236898;
                    break;
                case 36:
                    i = -1946749421;
                    break;
                case 37:
                    i = 90096914;
                    break;
                case 38:
                    i = -728297347;
                    break;
                case 39:
                    i = 1602217686;
                    break;
                case 40:
                    i = -1551637417;
                    break;
                case 41:
                    i = 50440160;
                    break;
                case 42:
                    i = -1252850600;
                    break;
                case 43:
                    i = 1191447554;
                    break;
                case 44:
                    i = 647340691;
                    break;
                case 45:
                    i = 1283655946;
                    break;
                case 46:
                    i = 835930365;
                    break;
                case 47:
                    i = 1750147218;
                    break;
                case 48:
                    i = -320729264;
                    break;
                case 49:
                    i = -157094875;
                    break;
                case 50:
                    i = -1951431434;
                    break;
                case 51:
                    i = 1674240864;
                    break;
                case 52:
                    i = 15924524;
                    break;
                case 53:
                    i = -1508074460;
                    break;
                case 54:
                    i = -1866412551;
                    break;
                case 55:
                    i = -2121897766;
                    break;
                case 56:
                    i = 2065137662;
                    break;
                case 57:
                    i = -355159634;
                    break;
                case 58:
                    i = -1662313978;
                    break;
                case 59:
                    i = -730584326;
                    break;
                case 60:
                    i = -281183972;
                    break;
                case 61:
                    i = 1589457129;
                    break;
                case 62:
                    i = -415687725;
                    break;
                case 63:
                    i = 1492964943;
                    break;
                case 64:
                    i = -1359385210;
                    break;
                case 65:
                    i = -1187092697;
                    break;
                case 66:
                    i = 483429247;
                    break;
                case 67:
                    i = -1527983355;
                    break;
                case 68:
                    i = -1496321455;
                    break;
                case 69:
                    i = 1742157129;
                    break;
                case 70:
                    i = 838112419;
                    break;
                case 71:
                    i = -39255821;
                    break;
                case 72:
                    i = -1422569970;
                    break;
                case 73:
                    i = 1318048154;
                    break;
                case 74:
                    i = -1699818481;
                    break;
                case 75:
                    i = 342442388;
                    break;
                case 76:
                    i = 65872991;
                    break;
                case 77:
                    i = -1291433174;
                    break;
                case 78:
                    i = -787539612;
                    break;
                case 79:
                    i = -723795569;
                    break;
                case 80:
                    i = 1690120481;
                    break;
                case 81:
                    i = 596396124;
                    break;
                case 82:
                    i = 1769794650;
                    break;
                case 83:
                    i = 1532892321;
                    break;
                case 84:
                    i = 369325443;
                    break;
                case 85:
                    i = 1296157638;
                    break;
                case 86:
                    i = -1516931634;
                    break;
                case 87:
                    i = 1797755166;
                    break;
                case 88:
                    i = 938568788;
                    break;
                case 89:
                    i = 277938618;
                    break;
                case 90:
                    i = -557623444;
                    break;
                case 91:
                    i = 1553109169;
                    break;
                case 92:
                    i = -46987559;
                    break;
                case 93:
                    i = -416589365;
                    break;
                case 94:
                    i = -1704618815;
                    break;
                case 95:
                    i = 510161198;
                    break;
                case 96:
                    i = -1092510173;
                    break;
                case 97:
                    i = -1981255830;
                    break;
                case 98:
                    i = 758483095;
                    break;
                case 99:
                    i = 1424918923;
                    break;
                case 100:
                    i = -2129649942;
                    break;
                case 101:
                    i = 736856136;
                    break;
                case 102:
                    i = -2115267571;
                    break;
                case 103:
                    i = 212885956;
                    break;
                case 104:
                    i = 373226679;
                    break;
                case 105:
                    i = 192719671;
                    break;
                case 106:
                    i = -1826286448;
                    break;
                case 107:
                    i = -1343888319;
                    break;
                case 108:
                    i = -1914970854;
                    break;
                case 109:
                    i = 1145999298;
                    break;
                case 110:
                    i = 428186609;
                    break;
                case 111:
                    i = -1441109806;
                    break;
                case 112:
                    i = 400157720;
                    break;
                case 113:
                    i = -88411098;
                    break;
                case 114:
                    i = -1338461547;
                    break;
                case 115:
                    i = 1084467523;
                    break;
                case 116:
                    i = 1923958312;
                    break;
                case 117:
                    i = 672338042;
                    break;
                case 118:
                    i = -1835499517;
                    break;
                case 119:
                    i = -574214727;
                    break;
                case 120:
                    i = 1388641136;
                    break;
                case 121:
                    i = -1917175385;
                    break;
                case 122:
                    i = 420549844;
                    break;
                case 123:
                    i = 1112973824;
                    break;
                case 124:
                    i = -800812073;
                    break;
                case 125:
                    i = -342038347;
                    break;
                case 126:
                    i = 949963948;
                    break;
                case 127:
                    i = -1937890497;
                    break;
                case 128:
                    i = -1300819395;
                    break;
                case 129:
                    i = 1459009765;
                    break;
                case 130:
                    i = -1429896684;
                    break;
                case 131:
                    i = -1404990105;
                    break;
                case 132:
                    i = -1518150330;
                    break;
                case 133:
                    i = 209589595;
                    break;
                case 134:
                    i = -1430291107;
                    break;
                case 135:
                    i = 97139615;
                    break;
                case 136:
                    i = -679014625;
                    break;
                case 137:
                    i = -315316356;
                    break;
                case 138:
                    i = -1285402425;
                    break;
                case 139:
                    i = -1737434408;
                    break;
                case 140:
                    i = -876604773;
                    break;
                case 141:
                    i = -611864664;
                    break;
                case 142:
                    i = -1498667443;
                    break;
                case 143:
                    i = -563007050;
                    break;
                case 144:
                    i = 500865369;
                    break;
                case 145:
                    i = -950275253;
                    break;
                case 146:
                    i = -1076682019;
                    break;
                case 147:
                    i = -1237844213;
                    break;
                case 148:
                    i = -2105984280;
                    break;
                case 149:
                    i = -2024479634;
                    break;
                case 150:
                    i = -1847470421;
                    break;
                case 151:
                    i = 1638556556;
                    break;
                case 152:
                    i = 761419631;
                    break;
                case 153:
                    i = -866185705;
                    break;
                case 154:
                    i = -1025312020;
                    break;
                case 155:
                    i = 64509566;
                    break;
                case 156:
                    i = 1594953897;
                    break;
                case 157:
                    i = -159246797;
                    break;
                case 158:
                    i = -981117220;
                    break;
                case 159:
                    i = -394118248;
                    break;
                case 160:
                    i = -1145214513;
                    break;
                case 161:
                    i = 1199491307;
                    break;
                case 162:
                    i = 1413226382;
                    break;
                case 163:
                    i = 1425247771;
                    break;
                case 164:
                    i = 312272514;
                    break;
                case 165:
                    i = -1795033294;
                    break;
                case 166:
                    i = 544157572;
                    break;
                case 167:
                    i = 355673657;
                    break;
                case 168:
                    i = -698467501;
                    break;
                case 169:
                    i = -377668778;
                    break;
                case 170:
                    i = -107885022;
                    break;
                case 171:
                    i = 2108402436;
                    break;
                case 172:
                    i = -50863883;
                    break;
                case 173:
                    i = 1950532816;
                    break;
                case 174:
                    i = -1976694407;
                    break;
                case 175:
                    i = 645209173;
                    break;
                case 176:
                    i = -1509253310;
                    break;
                case 177:
                    i = 1066520161;
                    break;
                case 178:
                    i = -950158475;
                    break;
                case 179:
                    i = 1418893513;
                    break;
                case 180:
                    i = 1905685330;
                    break;
                case 181:
                    i = -1575648178;
                    break;
                case 182:
                    i = -519450245;
                    break;
                case 183:
                    i = 1426438981;
                    break;
                case 184:
                    i = 500252219;
                    break;
                case 185:
                    i = -1859110205;
                    break;
                case 186:
                    i = 702244542;
                    break;
                case 187:
                    i = 533415689;
                    break;
                case 188:
                    i = -405519763;
                    break;
                case 189:
                    i = 1720279466;
                    break;
                case 190:
                    i = 1146206840;
                    break;
                case 191:
                    i = 1944775858;
                    break;
                case 192:
                    i = 1892570909;
                    break;
                case 193:
                    i = 1710532918;
                    break;
                case 194:
                    i = 1378564797;
                    break;
                case 195:
                    i = 1811832781;
                    break;
                case 196:
                    i = 230048959;
                    break;
                case 197:
                    i = 757927050;
                    break;
                case 198:
                    i = -880869448;
                    break;
                case 199:
                    i = -634249477;
                    break;
                case 200:
                    i = 2069482354;
                    break;
                case 201:
                    i = 222749712;
                    break;
                case 202:
                    i = -1765309439;
                    break;
                case 203:
                    i = -1107000713;
                    break;
                case 204:
                    i = -648333900;
                    break;
                case 205:
                    i = 979906274;
                    break;
                case 206:
                    i = -2114550627;
                    break;
                case 207:
                    i = -215085252;
                    break;
                case 208:
                    i = -2055700970;
                    break;
                case 209:
                    i = 1636208960;
                    break;
                case 210:
                    i = 297087845;
                    break;
                case 211:
                    i = 174594163;
                    break;
                case 212:
                    i = 1117021397;
                    break;
                case 213:
                    i = -237047885;
                    break;
                case 214:
                    i = -294436729;
                    break;
                case 215:
                    i = -1334500356;
                    break;
                case 216:
                    i = -441776743;
                    break;
                case 217:
                    i = -1462601501;
                    break;
                case 218:
                    i = -367367988;
                    break;
                case 219:
                    i = 1612755366;
                    break;
                case 220:
                    i = 1130415237;
                    break;
                case 221:
                    i = 1594985314;
                    break;
                case 222:
                    i = -2073857232;
                    break;
                case 223:
                    i = 2132953985;
                    break;
                case 224:
                    i = 343122930;
                    break;
                case 225:
                    i = -440604508;
                    break;
                case 226:
                    i = 35971260;
                    break;
                case 227:
                    i = -1104545561;
                    break;
                case 228:
                    i = 457462586;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -441846131;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 482522593;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1343914927;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1305634146;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 578756736;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 896146740;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1646775919;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1766468020;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 2066321631;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -80031863;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1185361178;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -636500241;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1098763007;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -282365945;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1443645640;
                    break;
                case 244:
                    i = 1226626887;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1880561306;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -208313014;
                    break;
                case 247:
                    i = 880995683;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -562785820;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1506768599;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1557674075;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 497645777;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1025114605;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -644114210;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -87527012;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 88626670;
                    break;
                default:
                    i = 868297180;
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
            Object[] objArr = new Object[1];
            j = objArr;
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

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        this.i.stream().filter((v0) -> {
            return v0.v();
        }).forEach(w -> {
            w.c(keyCode, scanCode, modifiers);
        });
        return super.method_25404(keyCode, scanCode, modifiers);
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        this.i.stream().filter((v0) -> {
            return v0.v();
        }).forEach(w -> {
            w.b(mouseX, mouseY, button);
        });
        int iMethod_4486 = a.a.a.a.b.a.Bh.method_22683().method_4486() / 2;
        float size = ((this.i.size() * 20.0f) / (-2.0f)) - 23.0f;
        if (c.dM(mouseX, mouseY, iMethod_4486 + size + 1.0f, a.a.a.a.b.a.Bh.method_22683().method_4502() - 23, 15.0d, 15.0d)) {
            i.o().z();
            a.a.a.a.b.a.Bh.method_1507(i.o());
        }
        float f = size + 23.0f;
        for (b bVar : this.i) {
            if (c.dM(mouseX, mouseY, iMethod_4486 + f, a.a.a.a.b.a.Bh.method_22683().method_4502() - 24, 17.0d, 17.0d)) {
                bVar.w(!bVar.v());
            }
            f += 20.0f;
        }
        return super.method_25402(mouseX, mouseY, button);
    }

    public boolean method_25401(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        this.i.stream().filter((v0) -> {
            return v0.v();
        }).forEach(w -> {
            w.i((int) (verticalAmount * 5.0d));
        });
        return super.method_25401(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        if (a.a.a.b.a.b.bG()) {
            method_25420(context, mouseX, mouseY, delta);
        }
        this.i.stream().filter((v0) -> {
            return v0.v();
        }).forEach(w -> {
            if (w != g) {
                w.a(context, mouseX, mouseY);
            }
        });
        if (g == null || !g.v()) {
            return;
        }
        g.a(context, mouseX, mouseY);
    }

    private static Object m(char c) {
        return ((Object[]) j)[c];
    }
}
