package a.a.a.b.c.d;

import a.a.a.c.a.y;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/b.class */
public class b extends a.a.a.b.c.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f174a;
    static Object b;

    static {
        int i;
        byte[] bytes = "Åzùà«saoy\u0010\u0090ÄY¾û\u009cîDG)|\u0098Wã/9èí\u0085»®ê\"Ä\u0003/P/÷»´O\u001dÙ\u001du\u0091\u0007¬\u0096u\u009a]> îÖ8,øl¨I;\u0086j\u008d\u0083äí\u0098¾".getBytes("ISO_8859_1");
        byte[] bytes2 = "Ì\u0003ù.Ò|\u000e¶".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1248955438;
                    break;
                case 1:
                    i = 1559582620;
                    break;
                case 2:
                    i = 1889655528;
                    break;
                case 3:
                    i = 776317004;
                    break;
                case 4:
                    i = 1846355365;
                    break;
                case 5:
                    i = -1773952961;
                    break;
                case 6:
                    i = -1982734760;
                    break;
                case 7:
                    i = 2137043234;
                    break;
                case 8:
                    i = -1934237077;
                    break;
                case 9:
                    i = 1128721751;
                    break;
                case 10:
                    i = 1844307384;
                    break;
                case 11:
                    i = 248720074;
                    break;
                case 12:
                    i = 1857595581;
                    break;
                case 13:
                    i = -1476964285;
                    break;
                case 14:
                    i = -578709495;
                    break;
                case 15:
                    i = -2103142156;
                    break;
                case 16:
                    i = -57237979;
                    break;
                case 17:
                    i = -551763496;
                    break;
                case 18:
                    i = -2099745368;
                    break;
                case 19:
                    i = 1275361443;
                    break;
                case 20:
                    i = 104013844;
                    break;
                case 21:
                    i = 208667700;
                    break;
                case 22:
                    i = 619869384;
                    break;
                case 23:
                    i = -1755693567;
                    break;
                case 24:
                    i = -1165023939;
                    break;
                case 25:
                    i = 374964072;
                    break;
                case 26:
                    i = -1294032657;
                    break;
                case 27:
                    i = -10479771;
                    break;
                case 28:
                    i = 1884448120;
                    break;
                case 29:
                    i = -2093510421;
                    break;
                case 30:
                    i = -723082766;
                    break;
                case 31:
                    i = -1780599412;
                    break;
                case 32:
                    i = -1734877719;
                    break;
                case 33:
                    i = -224708203;
                    break;
                case 34:
                    i = 1295286452;
                    break;
                case 35:
                    i = 2076415093;
                    break;
                case 36:
                    i = 615096271;
                    break;
                case 37:
                    i = -1031588529;
                    break;
                case 38:
                    i = 760910913;
                    break;
                case 39:
                    i = -323722230;
                    break;
                case 40:
                    i = 733087622;
                    break;
                case 41:
                    i = -527774959;
                    break;
                case 42:
                    i = -1247115523;
                    break;
                case 43:
                    i = -822765687;
                    break;
                case 44:
                    i = -450445227;
                    break;
                case 45:
                    i = 1082323343;
                    break;
                case 46:
                    i = -1898941954;
                    break;
                case 47:
                    i = -1155514646;
                    break;
                case 48:
                    i = 1779711413;
                    break;
                case 49:
                    i = 2051118807;
                    break;
                case 50:
                    i = 838031630;
                    break;
                case 51:
                    i = 780055903;
                    break;
                case 52:
                    i = 1488357174;
                    break;
                case 53:
                    i = 1088168238;
                    break;
                case 54:
                    i = 2146208193;
                    break;
                case 55:
                    i = -1834958479;
                    break;
                case 56:
                    i = -986283104;
                    break;
                case 57:
                    i = -1421900606;
                    break;
                case 58:
                    i = 1094422463;
                    break;
                case 59:
                    i = -1009573552;
                    break;
                case 60:
                    i = -1775166675;
                    break;
                case 61:
                    i = 577333973;
                    break;
                case 62:
                    i = 376759770;
                    break;
                case 63:
                    i = 1241139553;
                    break;
                case 64:
                    i = -434116949;
                    break;
                case 65:
                    i = -1851040111;
                    break;
                case 66:
                    i = 272991261;
                    break;
                case 67:
                    i = 51848239;
                    break;
                case 68:
                    i = -1978583405;
                    break;
                case 69:
                    i = -1835402636;
                    break;
                case 70:
                    i = 117826968;
                    break;
                case 71:
                    i = 934818898;
                    break;
                case 72:
                    i = -594038422;
                    break;
                case 73:
                    i = 2111272139;
                    break;
                case 74:
                    i = -260358707;
                    break;
                case 75:
                    i = 386426254;
                    break;
                case 76:
                    i = 800578334;
                    break;
                case 77:
                    i = -586540540;
                    break;
                case 78:
                    i = -150083051;
                    break;
                case 79:
                    i = 1028675257;
                    break;
                case 80:
                    i = 1142696643;
                    break;
                case 81:
                    i = -700148693;
                    break;
                case 82:
                    i = 1420320525;
                    break;
                case 83:
                    i = -204076719;
                    break;
                case 84:
                    i = 759078216;
                    break;
                case 85:
                    i = 120521790;
                    break;
                case 86:
                    i = -857598838;
                    break;
                case 87:
                    i = 1196569640;
                    break;
                case 88:
                    i = -1681858163;
                    break;
                case 89:
                    i = 1939688489;
                    break;
                case 90:
                    i = -1169280698;
                    break;
                case 91:
                    i = 1374787803;
                    break;
                case 92:
                    i = 2132441887;
                    break;
                case 93:
                    i = -919594213;
                    break;
                case 94:
                    i = -1577185850;
                    break;
                case 95:
                    i = 1246503179;
                    break;
                case 96:
                    i = -799632156;
                    break;
                case 97:
                    i = 1029933222;
                    break;
                case 98:
                    i = 314814294;
                    break;
                case 99:
                    i = 690142256;
                    break;
                case 100:
                    i = -2028910372;
                    break;
                case 101:
                    i = -1102617862;
                    break;
                case 102:
                    i = -1413421082;
                    break;
                case 103:
                    i = 1330649008;
                    break;
                case 104:
                    i = -1031888718;
                    break;
                case 105:
                    i = 1833595101;
                    break;
                case 106:
                    i = -1282165351;
                    break;
                case 107:
                    i = 1130874872;
                    break;
                case 108:
                    i = 4431706;
                    break;
                case 109:
                    i = 1480806149;
                    break;
                case 110:
                    i = -415692111;
                    break;
                case 111:
                    i = -700288287;
                    break;
                case 112:
                    i = 1686895748;
                    break;
                case 113:
                    i = -461985957;
                    break;
                case 114:
                    i = -1848955898;
                    break;
                case 115:
                    i = 644682265;
                    break;
                case 116:
                    i = 273511332;
                    break;
                case 117:
                    i = 990111940;
                    break;
                case 118:
                    i = -1798230789;
                    break;
                case 119:
                    i = -1352898168;
                    break;
                case 120:
                    i = -430714596;
                    break;
                case 121:
                    i = 1797179981;
                    break;
                case 122:
                    i = -1876340113;
                    break;
                case 123:
                    i = -509270626;
                    break;
                case 124:
                    i = -339796171;
                    break;
                case 125:
                    i = -1509084656;
                    break;
                case 126:
                    i = -1729077123;
                    break;
                case 127:
                    i = 1888250707;
                    break;
                case 128:
                    i = 1196397186;
                    break;
                case 129:
                    i = -2008658818;
                    break;
                case 130:
                    i = -194768647;
                    break;
                case 131:
                    i = 1179366147;
                    break;
                case 132:
                    i = 1248925590;
                    break;
                case 133:
                    i = 2072571547;
                    break;
                case 134:
                    i = -1495321154;
                    break;
                case 135:
                    i = -694274016;
                    break;
                case 136:
                    i = -1850558866;
                    break;
                case 137:
                    i = -594765417;
                    break;
                case 138:
                    i = -1410180077;
                    break;
                case 139:
                    i = -1378000748;
                    break;
                case 140:
                    i = 913578545;
                    break;
                case 141:
                    i = 1162979644;
                    break;
                case 142:
                    i = -1283203769;
                    break;
                case 143:
                    i = -1252730582;
                    break;
                case 144:
                    i = -212471379;
                    break;
                case 145:
                    i = -1874161856;
                    break;
                case 146:
                    i = -452022788;
                    break;
                case 147:
                    i = -1160879524;
                    break;
                case 148:
                    i = -1767899789;
                    break;
                case 149:
                    i = 1373707046;
                    break;
                case 150:
                    i = -1916309789;
                    break;
                case 151:
                    i = -1797233497;
                    break;
                case 152:
                    i = -476444921;
                    break;
                case 153:
                    i = 1920483783;
                    break;
                case 154:
                    i = -1528593502;
                    break;
                case 155:
                    i = 1854531825;
                    break;
                case 156:
                    i = 872613351;
                    break;
                case 157:
                    i = -1539583199;
                    break;
                case 158:
                    i = -1565119111;
                    break;
                case 159:
                    i = -1101428926;
                    break;
                case 160:
                    i = -2019283501;
                    break;
                case 161:
                    i = -619375520;
                    break;
                case 162:
                    i = 1880356846;
                    break;
                case 163:
                    i = -2029759130;
                    break;
                case 164:
                    i = -541865214;
                    break;
                case 165:
                    i = -80463629;
                    break;
                case 166:
                    i = -475206912;
                    break;
                case 167:
                    i = 1143796519;
                    break;
                case 168:
                    i = -1869219049;
                    break;
                case 169:
                    i = 1091312953;
                    break;
                case 170:
                    i = -820878197;
                    break;
                case 171:
                    i = 1433028964;
                    break;
                case 172:
                    i = -859325944;
                    break;
                case 173:
                    i = -1516317158;
                    break;
                case 174:
                    i = 2099605749;
                    break;
                case 175:
                    i = -2036299589;
                    break;
                case 176:
                    i = -509417610;
                    break;
                case 177:
                    i = -1194402080;
                    break;
                case 178:
                    i = 1945573360;
                    break;
                case 179:
                    i = 649494253;
                    break;
                case 180:
                    i = 678434271;
                    break;
                case 181:
                    i = 844234688;
                    break;
                case 182:
                    i = -1930167881;
                    break;
                case 183:
                    i = -807642014;
                    break;
                case 184:
                    i = 1713724746;
                    break;
                case 185:
                    i = 1042303700;
                    break;
                case 186:
                    i = 197728197;
                    break;
                case 187:
                    i = -432508076;
                    break;
                case 188:
                    i = 2021625163;
                    break;
                case 189:
                    i = 1275769891;
                    break;
                case 190:
                    i = 1325908950;
                    break;
                case 191:
                    i = -434009066;
                    break;
                case 192:
                    i = -1575659374;
                    break;
                case 193:
                    i = -1060496069;
                    break;
                case 194:
                    i = 1365965292;
                    break;
                case 195:
                    i = -648683090;
                    break;
                case 196:
                    i = 1322937723;
                    break;
                case 197:
                    i = 982575961;
                    break;
                case 198:
                    i = 1208003719;
                    break;
                case 199:
                    i = -568796208;
                    break;
                case 200:
                    i = -1316841097;
                    break;
                case 201:
                    i = 1765179011;
                    break;
                case 202:
                    i = -862076036;
                    break;
                case 203:
                    i = 856755884;
                    break;
                case 204:
                    i = 1855149029;
                    break;
                case 205:
                    i = -1816848739;
                    break;
                case 206:
                    i = -852764825;
                    break;
                case 207:
                    i = 174271858;
                    break;
                case 208:
                    i = -1644928206;
                    break;
                case 209:
                    i = 1864891666;
                    break;
                case 210:
                    i = -1010048863;
                    break;
                case 211:
                    i = -987897687;
                    break;
                case 212:
                    i = -1783204177;
                    break;
                case 213:
                    i = -1610544763;
                    break;
                case 214:
                    i = -373723028;
                    break;
                case 215:
                    i = -1596604543;
                    break;
                case 216:
                    i = 718327620;
                    break;
                case 217:
                    i = 705286588;
                    break;
                case 218:
                    i = 1267607564;
                    break;
                case 219:
                    i = 1133497471;
                    break;
                case 220:
                    i = -1123713545;
                    break;
                case 221:
                    i = -667541376;
                    break;
                case 222:
                    i = 155023577;
                    break;
                case 223:
                    i = -1861467849;
                    break;
                case 224:
                    i = 2083367091;
                    break;
                case 225:
                    i = -1215137638;
                    break;
                case 226:
                    i = 186446138;
                    break;
                case 227:
                    i = 1735036364;
                    break;
                case 228:
                    i = -987369994;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1443707377;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -3302214;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 322615505;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1168957549;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1296919735;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1092564012;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1147162019;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 923016560;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1662598862;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 5122170;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1452725709;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -2126082416;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -99997986;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -796277249;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 121829090;
                    break;
                case 244:
                    i = -210976488;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1127103562;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -775946914;
                    break;
                case 247:
                    i = -1467798614;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 136478533;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1918769001;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1585409591;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 385838628;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1813970847;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 4322894;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 480355384;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -505076381;
                    break;
                default:
                    i = -907847689;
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
            b = objArr;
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
        f174a = 2;
    }

    private int e() {
        return d() ? 4 : 3;
    }

    private void f() {
        int iC = c();
        this.e = (9 * iC) + 4;
        this.f = (e() * iC) + 4;
    }

    @Override // a.a.a.b.c.e.a
    public void b(class_332 drawContext, float partialTicks, Color color) {
        if (a.a.a.b.a.a.e.i.pX.bb() && this.g.field_1724 != null) {
            f();
            int iC = c();
            boolean zD = d();
            class_4587 class_4587VarMethod_51448 = drawContext.method_51448();
            class_4587VarMethod_51448.method_22903();
            a.a.a.a.b.b.c.eR(class_4587VarMethod_51448, this.c, this.d, this.e, this.f);
            int i = zD ? 0 : 9;
            while (i < 36) {
                int i2 = i % 9;
                int i3 = i < 9 ? 3 : (i - 9) / 9;
                int i4 = this.c + 2 + (i2 * iC);
                int i5 = this.d + 2 + (i3 * iC);
                if (a.a.a.b.a.a.e.i.pX.qb.u()) {
                    drawContext.method_25294(i4, i5, (i4 + iC) - 1, (i5 + iC) - 1, a.a.a.b.a.a.e.i.pX.qa.a().getRGB());
                }
                class_1799 class_1799VarMethod_5438 = this.g.field_1724.method_31548().method_5438(i);
                if (!class_1799VarMethod_5438.method_7960()) {
                    float f = iC / 18.0f;
                    class_4587VarMethod_51448.method_22903();
                    class_4587VarMethod_51448.method_46416(i4 + 1, i5 + 1, 0.0f);
                    class_4587VarMethod_51448.method_22905(f, f, 1.0f);
                    drawContext.method_51427(class_1799VarMethod_5438, 0, 0);
                    if (f >= 0.75f) {
                        drawContext.method_51431(this.g.field_1772, class_1799VarMethod_5438, 0, 0);
                    }
                    class_4587VarMethod_51448.method_22909();
                }
                i++;
            }
            class_4587VarMethod_51448.method_22909();
        }
    }

    public b() {
        this.c = Addon.l.af((String) g((char) (-2144534528)), 150);
        this.d = Addon.l.af((String) g((char) (-1994457087)), 50);
        f();
    }

    private int c() {
        if (a.a.a.b.a.a.e.i.pX == null) {
            return 18;
        }
        return Math.max(8, (int) a.a.a.b.a.a.e.i.pX.pZ.O());
    }

    private boolean d() {
        return a.a.a.b.a.a.e.i.pX != null && a.a.a.b.a.a.e.i.pX.pY.u();
    }

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        f();
        if (a.a.a.b.a.a.e.i.pX.bb() && y.Pd == null && a.a.a.b.c.i.z && mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f) {
            y.Pd = this;
        }
    }

    private static Object g(char c) {
        return ((Object[]) b)[c];
    }
}
