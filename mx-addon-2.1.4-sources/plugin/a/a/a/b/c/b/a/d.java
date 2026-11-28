package a.a.a.b.c.b.a;

import a.a.a.a.b.a.o;
import a.a.a.a.b.a.t;
import a.a.a.a.b.b.l;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.EnumC0171l;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/b/a/d.class */
public class d extends a.a.a.b.c.b.b {
    public static int Ir;
    public static int Io;
    public static int Ip;
    private boolean bu;
    private final o yS;
    private final o In;
    public static int Iq;
    static Object Is;

    protected final void yQ(class_332 context, float w, float h, float hover, float active) {
        if (w <= 0.0f || h <= 0.0f) {
            return;
        }
        a.a.a.a.b.b.c.dZ(context.method_51448(), this.U, this.V, w, h, Math.min(9.0f, Math.min(w, h) / 2.0f), sL(l.d(l.a(a.a.a.a.b.b.i.b, a.a.a.a.b.b.i.k, active * 0.22f), Math.round(7.0f + (hover * 18.0f) + (active * 13.0f)))));
    }

    protected final float yP(boolean focused) {
        return (float) this.In.a(focused ? 1.0d : 0.0d, 140L, t.gR);
    }

    protected static Color sL(Color color) {
        return l.d(color, Math.round(color.getAlpha() * C0170k.lH().mk() * a.a.a.a.b.b.c.es()));
    }

    protected final void yN(class_332 context, int x1, int y1, int x2, int y2) {
        if (C0170k.lH().mc()) {
            a.a.a.a.b.b.c.er(context, x1, y1, x2, y2);
        } else {
            context.method_44379(x1, y1, x2, y2);
        }
    }

    public boolean cg() {
        return this.bu;
    }

    public d(String name) {
        super(name);
        this.yS = new o();
        this.In = new o();
        sA(15);
    }

    public void yT() {
        this.bu = !this.bu;
        bd();
        uv();
    }

    static {
        int i;
        byte[] bytes = "÷rÕ}JT\u001aF5SÿÊù\u0087t\u009bxµ\u0013\u0003\u0094\u0087LQ\u0011\u008dÆÀ\u0088õßÝ'Ea['ã¼\u0090".getBytes("ISO_8859_1");
        byte[] bytes2 = ":½ï\u0085<DC ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1323091829;
                    break;
                case 1:
                    i = 953694176;
                    break;
                case 2:
                    i = -1670769984;
                    break;
                case 3:
                    i = 1689832048;
                    break;
                case 4:
                    i = 1790767806;
                    break;
                case 5:
                    i = 1385072165;
                    break;
                case 6:
                    i = -2097281039;
                    break;
                case 7:
                    i = -871378053;
                    break;
                case 8:
                    i = -677106527;
                    break;
                case 9:
                    i = 1717531469;
                    break;
                case 10:
                    i = 1265645370;
                    break;
                case 11:
                    i = 629546757;
                    break;
                case 12:
                    i = 1728140605;
                    break;
                case 13:
                    i = 1734153196;
                    break;
                case 14:
                    i = 1671753898;
                    break;
                case 15:
                    i = -450241143;
                    break;
                case 16:
                    i = -1852311983;
                    break;
                case 17:
                    i = 50277154;
                    break;
                case 18:
                    i = -155794615;
                    break;
                case 19:
                    i = 894748561;
                    break;
                case 20:
                    i = 1029323494;
                    break;
                case 21:
                    i = 192810213;
                    break;
                case 22:
                    i = -918956376;
                    break;
                case 23:
                    i = 102713369;
                    break;
                case 24:
                    i = -1815095907;
                    break;
                case 25:
                    i = -1656707529;
                    break;
                case 26:
                    i = 136174349;
                    break;
                case 27:
                    i = 1334479504;
                    break;
                case 28:
                    i = -440772280;
                    break;
                case 29:
                    i = -1374063793;
                    break;
                case 30:
                    i = 64109860;
                    break;
                case 31:
                    i = 107363527;
                    break;
                case 32:
                    i = -461556117;
                    break;
                case 33:
                    i = 949305621;
                    break;
                case 34:
                    i = 1432781134;
                    break;
                case 35:
                    i = 2129663666;
                    break;
                case 36:
                    i = -2056263600;
                    break;
                case 37:
                    i = 576325176;
                    break;
                case 38:
                    i = -224728078;
                    break;
                case 39:
                    i = 1635288678;
                    break;
                case 40:
                    i = 547691938;
                    break;
                case 41:
                    i = 834875964;
                    break;
                case 42:
                    i = -831271329;
                    break;
                case 43:
                    i = -29816269;
                    break;
                case 44:
                    i = -1541812562;
                    break;
                case 45:
                    i = 2009871659;
                    break;
                case 46:
                    i = 2372627;
                    break;
                case 47:
                    i = -1690432565;
                    break;
                case 48:
                    i = 569088481;
                    break;
                case 49:
                    i = 120662284;
                    break;
                case 50:
                    i = 541767866;
                    break;
                case 51:
                    i = 1125079252;
                    break;
                case 52:
                    i = 879090395;
                    break;
                case 53:
                    i = 1673060129;
                    break;
                case 54:
                    i = -691683818;
                    break;
                case 55:
                    i = -237007473;
                    break;
                case 56:
                    i = 296306414;
                    break;
                case 57:
                    i = -199576458;
                    break;
                case 58:
                    i = 269642029;
                    break;
                case 59:
                    i = -1564740232;
                    break;
                case 60:
                    i = 447353606;
                    break;
                case 61:
                    i = -786043981;
                    break;
                case 62:
                    i = 1115417891;
                    break;
                case 63:
                    i = 1673251003;
                    break;
                case 64:
                    i = -495130940;
                    break;
                case 65:
                    i = 1693941800;
                    break;
                case 66:
                    i = -1214828841;
                    break;
                case 67:
                    i = 147247626;
                    break;
                case 68:
                    i = 1269503450;
                    break;
                case 69:
                    i = 2019992920;
                    break;
                case 70:
                    i = 1071696131;
                    break;
                case 71:
                    i = 1836634386;
                    break;
                case 72:
                    i = 1573584938;
                    break;
                case 73:
                    i = 178216798;
                    break;
                case 74:
                    i = -1156454195;
                    break;
                case 75:
                    i = 690499129;
                    break;
                case 76:
                    i = -702449135;
                    break;
                case 77:
                    i = -765069930;
                    break;
                case 78:
                    i = -903706141;
                    break;
                case 79:
                    i = -1452551872;
                    break;
                case 80:
                    i = 1860016365;
                    break;
                case 81:
                    i = -1191893701;
                    break;
                case 82:
                    i = 104209366;
                    break;
                case 83:
                    i = 1894069659;
                    break;
                case 84:
                    i = 701520305;
                    break;
                case 85:
                    i = 1460951959;
                    break;
                case 86:
                    i = -1810261567;
                    break;
                case 87:
                    i = -1496249727;
                    break;
                case 88:
                    i = 429257772;
                    break;
                case 89:
                    i = 1294094323;
                    break;
                case 90:
                    i = -1664581508;
                    break;
                case 91:
                    i = -1187909672;
                    break;
                case 92:
                    i = -1220619666;
                    break;
                case 93:
                    i = -1180447901;
                    break;
                case 94:
                    i = 2061517751;
                    break;
                case 95:
                    i = -460443926;
                    break;
                case 96:
                    i = -1763545562;
                    break;
                case 97:
                    i = -1901230851;
                    break;
                case 98:
                    i = -1858063627;
                    break;
                case 99:
                    i = 1785887231;
                    break;
                case 100:
                    i = -1821987933;
                    break;
                case 101:
                    i = -1065662967;
                    break;
                case 102:
                    i = 713940156;
                    break;
                case 103:
                    i = -663157199;
                    break;
                case 104:
                    i = 1701468922;
                    break;
                case 105:
                    i = 1576392575;
                    break;
                case 106:
                    i = 1110730941;
                    break;
                case 107:
                    i = 1303747791;
                    break;
                case 108:
                    i = 585759844;
                    break;
                case 109:
                    i = 1779192460;
                    break;
                case 110:
                    i = 536314777;
                    break;
                case 111:
                    i = 1365010176;
                    break;
                case 112:
                    i = -1188955289;
                    break;
                case 113:
                    i = -1982011040;
                    break;
                case 114:
                    i = -1785153345;
                    break;
                case 115:
                    i = -998071447;
                    break;
                case 116:
                    i = -257823969;
                    break;
                case 117:
                    i = 1257520460;
                    break;
                case 118:
                    i = -325553156;
                    break;
                case 119:
                    i = 1328904539;
                    break;
                case 120:
                    i = -1732737354;
                    break;
                case 121:
                    i = 1437192137;
                    break;
                case 122:
                    i = 118092545;
                    break;
                case 123:
                    i = -2146135487;
                    break;
                case 124:
                    i = -1147635442;
                    break;
                case 125:
                    i = 1964190710;
                    break;
                case 126:
                    i = 1677977392;
                    break;
                case 127:
                    i = -1570549869;
                    break;
                case 128:
                    i = 605173629;
                    break;
                case 129:
                    i = 258920376;
                    break;
                case 130:
                    i = 78482715;
                    break;
                case 131:
                    i = 442277020;
                    break;
                case 132:
                    i = 2025807811;
                    break;
                case 133:
                    i = -1031602802;
                    break;
                case 134:
                    i = 612532869;
                    break;
                case 135:
                    i = 1069730682;
                    break;
                case 136:
                    i = -213879185;
                    break;
                case 137:
                    i = 377219572;
                    break;
                case 138:
                    i = 1147508317;
                    break;
                case 139:
                    i = 610662467;
                    break;
                case 140:
                    i = 2096495217;
                    break;
                case 141:
                    i = 311951414;
                    break;
                case 142:
                    i = -1094886896;
                    break;
                case 143:
                    i = 1022417011;
                    break;
                case 144:
                    i = 967445831;
                    break;
                case 145:
                    i = 1487417879;
                    break;
                case 146:
                    i = 1901806035;
                    break;
                case 147:
                    i = 1458896082;
                    break;
                case 148:
                    i = 1144014596;
                    break;
                case 149:
                    i = -497716216;
                    break;
                case 150:
                    i = -1701281985;
                    break;
                case 151:
                    i = -718476377;
                    break;
                case 152:
                    i = 1565878432;
                    break;
                case 153:
                    i = -1669595732;
                    break;
                case 154:
                    i = -803078573;
                    break;
                case 155:
                    i = -1820619217;
                    break;
                case 156:
                    i = 1389425034;
                    break;
                case 157:
                    i = -1392518704;
                    break;
                case 158:
                    i = -1717624325;
                    break;
                case 159:
                    i = -1399463804;
                    break;
                case 160:
                    i = -24711554;
                    break;
                case 161:
                    i = -444212505;
                    break;
                case 162:
                    i = 1039475033;
                    break;
                case 163:
                    i = 1287446391;
                    break;
                case 164:
                    i = 2122869634;
                    break;
                case 165:
                    i = -1397287505;
                    break;
                case 166:
                    i = 1638088958;
                    break;
                case 167:
                    i = -994370568;
                    break;
                case 168:
                    i = 2450397;
                    break;
                case 169:
                    i = -547071217;
                    break;
                case 170:
                    i = 1037180235;
                    break;
                case 171:
                    i = -1078297531;
                    break;
                case 172:
                    i = -2075451300;
                    break;
                case 173:
                    i = -431855826;
                    break;
                case 174:
                    i = 745728599;
                    break;
                case 175:
                    i = 985400180;
                    break;
                case 176:
                    i = -40477236;
                    break;
                case 177:
                    i = -2091994426;
                    break;
                case 178:
                    i = -1670296841;
                    break;
                case 179:
                    i = 516206464;
                    break;
                case 180:
                    i = 825273194;
                    break;
                case 181:
                    i = -428333678;
                    break;
                case 182:
                    i = -205189262;
                    break;
                case 183:
                    i = -194001596;
                    break;
                case 184:
                    i = -1090204780;
                    break;
                case 185:
                    i = 455481835;
                    break;
                case 186:
                    i = -1839252043;
                    break;
                case 187:
                    i = 1908942553;
                    break;
                case 188:
                    i = -1941034856;
                    break;
                case 189:
                    i = 988501704;
                    break;
                case 190:
                    i = -759177239;
                    break;
                case 191:
                    i = -682660935;
                    break;
                case 192:
                    i = -1455192923;
                    break;
                case 193:
                    i = 1549406282;
                    break;
                case 194:
                    i = 834188497;
                    break;
                case 195:
                    i = 2016606505;
                    break;
                case 196:
                    i = 1608355154;
                    break;
                case 197:
                    i = 2059996500;
                    break;
                case 198:
                    i = -2135246200;
                    break;
                case 199:
                    i = 18629918;
                    break;
                case 200:
                    i = -625085928;
                    break;
                case 201:
                    i = -1809226398;
                    break;
                case 202:
                    i = 1531645318;
                    break;
                case 203:
                    i = 1242232313;
                    break;
                case 204:
                    i = 943987662;
                    break;
                case 205:
                    i = -1475370980;
                    break;
                case 206:
                    i = -618810622;
                    break;
                case 207:
                    i = -1082352152;
                    break;
                case 208:
                    i = -1557610268;
                    break;
                case 209:
                    i = -972419443;
                    break;
                case 210:
                    i = 1830505131;
                    break;
                case 211:
                    i = -821085030;
                    break;
                case 212:
                    i = 1875498204;
                    break;
                case 213:
                    i = -863393742;
                    break;
                case 214:
                    i = -1904173090;
                    break;
                case 215:
                    i = -1324826745;
                    break;
                case 216:
                    i = 1206166421;
                    break;
                case 217:
                    i = 742512085;
                    break;
                case 218:
                    i = 1519760074;
                    break;
                case 219:
                    i = 1677668438;
                    break;
                case 220:
                    i = 638848495;
                    break;
                case 221:
                    i = -113846334;
                    break;
                case 222:
                    i = 292271208;
                    break;
                case 223:
                    i = -1887285977;
                    break;
                case 224:
                    i = -1824182049;
                    break;
                case 225:
                    i = -1040592215;
                    break;
                case 226:
                    i = -454561104;
                    break;
                case 227:
                    i = 794867211;
                    break;
                case 228:
                    i = 313853817;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 973903518;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1297858101;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1607472355;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -2127709945;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1565963582;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 944232557;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1201683532;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -94199788;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1556579418;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -2064917857;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1399378491;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 2008435557;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1734336994;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1227399238;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1268857120;
                    break;
                case 244:
                    i = 782633057;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1481542234;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1078381364;
                    break;
                case 247:
                    i = -1290869387;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -557143700;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1858033730;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -358563088;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1692199037;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -401172966;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1359824469;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1262605997;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 870562212;
                    break;
                default:
                    i = -1779078679;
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
            Is = objArr;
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
        Io = -2007673515;
        Ip = 290805077;
        Iq = -5592406;
        Ir = -1;
    }

    public void bd() {
    }

    protected final void yR(class_332 context, float w, float h, float hover, float focus) {
        a.a.a.a.b.b.c.ew(context.method_51448(), this.U, this.V, w, h, 9.0f, 0.18f + (0.06999999f * hover), 6.0f, 1.2f, 0.85f + (focus * 0.25f), 0.55f, l.a(a.a.a.a.b.b.i.f45a, a.a.a.a.b.b.i.k, focus * 0.12f));
        if (focus > 0.001f) {
            a.a.a.a.b.b.c.dV(context.method_51448(), this.U, this.V, w, h, 9.0f, sL(l.d(a.a.a.a.b.b.i.k, Math.round(150.0f * focus))), 16, 0.8f);
        }
    }

    protected final void yS(String text, float textX, float textY, float available, Color color) {
        if (available <= 0.0f) {
            return;
        }
        if (oO(text) > available) {
            String str = (String) yU((char) (-2124152832));
            while (!text.isEmpty() && oO(text + str) > available) {
                text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
            }
            if (oO(text + str) > available) {
                return;
            } else {
                text = text + str;
            }
        }
        Color colorSL = sL(color);
        if (colorSL.getAlpha() < 4) {
            return;
        }
        sM(text, textX, textY, colorSL);
    }

    public boolean sJ(int mouseX, int mouseY) {
        Iterator it = a.a.a.b.c.i.o().A().iterator();
        while (it.hasNext()) {
            if (((a.a.a.b.c.b.a) it.next()).yI) {
                return false;
            }
        }
        return ((float) mouseX) >= uw() && ((float) mouseX) <= uw() + ((float) sy()) && ((float) mouseY) >= ux() && ((float) mouseY) <= (ux() + ((float) this.yW)) - 1.0f;
    }

    @Override // a.a.a.b.c.b.b
    public int lj() {
        return this.yW - 1;
    }

    @Override // a.a.a.b.c.b.b
    protected void sN(String text, double x, double y, int color) {
        if (!C0170k.lH().mc() || (color >>> 24) >= 4) {
            super.sN(text, x, y, color);
        }
    }

    @Override // a.a.a.b.c.b.b
    public void cd(class_332 context, int mouseX, int mouseY, float partialTicks) {
        boolean zSJ = sJ(mouseX, mouseY);
        float f = this.yW - 0.5f;
        if (C0170k.lH().mc()) {
            yQ(context, this.yV, f, yO(zSJ), cg() ? 1.0f : 0.0f);
            yS(gR(), this.U + 6.0f, uA(this.V, f), this.yV - 12.0f, a.a.a.a.b.b.i.h);
            return;
        }
        if (cg()) {
            int iMm = zSJ ? C0170k.lH().mm() : C0170k.lH().ml();
            double dSq = sq();
            if (C0170k.lH().mn.al() == EnumC0171l.dB) {
                a.a.a.a.b.b.c.dL(context.method_51448(), this.U, this.V, this.yV, f, C0170k.lH().lP(), C0170k.lH().lQ(), iMm);
            } else {
                a.a.a.a.b.b.c.dy(context.method_51448(), this.U, this.V, this.U + this.yV, (this.V + this.yW) - 0.5f, l.d(C0170k.lH().lX(dSq), iMm).getRGB());
            }
        } else {
            a.a.a.a.b.b.c.dy(context.method_51448(), this.U, this.V, this.U + this.yV, (this.V + this.yW) - 0.5f, !zSJ ? Ip : Io);
        }
        sN(gR(), this.U + 2.3f, uA(this.V, this.yW - 0.5f), cg() ? Ir : Iq);
    }

    protected final float yO(boolean hovered) {
        return (float) this.yS.a(hovered ? 1.0d : 0.0d, 120L, t.gR);
    }

    @Override // a.a.a.b.c.b.b
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && sJ(mouseX, mouseY)) {
            yT();
        }
    }

    private static Object yU(char c) {
        return ((Object[]) Is)[c];
    }
}
