package a.a.a.b.a.b.a;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/a/c.class */
public final class c {
    public static final c oe;
    public static final c od;
    private static final /* synthetic */ c[] og;
    public static final c of;
    static Object oh;

    private c(String str, int i) {
        super(str, i);
    }

    private static /* synthetic */ c[] bL() {
        return new c[]{od, oe, of};
    }

    public static c valueOf(String name) {
        return (c) Enum.valueOf(c.class, name);
    }

    public static c[] values() {
        return (c[]) og.clone();
    }

    static {
        int i;
        byte[] bytes = "\u0019¥vy\u008b°¼º\u008aAªuC?ÒJ£²^×0°qpH\\4CÖè.\f\u009a\u009f>f³ëKº\u009f»JÎ\u0011j\u009d÷\u000fS!æ¯=Sd".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0081èÇßº=ðP".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 244442410;
                    break;
                case 1:
                    i = -1265209619;
                    break;
                case 2:
                    i = 1603910747;
                    break;
                case 3:
                    i = -1810974979;
                    break;
                case 4:
                    i = 828469084;
                    break;
                case 5:
                    i = 2143527932;
                    break;
                case 6:
                    i = -761051547;
                    break;
                case 7:
                    i = -541336160;
                    break;
                case 8:
                    i = 1703929578;
                    break;
                case 9:
                    i = -1464553278;
                    break;
                case 10:
                    i = 203061022;
                    break;
                case 11:
                    i = -1474834581;
                    break;
                case 12:
                    i = -1968963505;
                    break;
                case 13:
                    i = -389262751;
                    break;
                case 14:
                    i = 1316790608;
                    break;
                case 15:
                    i = 1984996401;
                    break;
                case 16:
                    i = 1625876328;
                    break;
                case 17:
                    i = 1402464931;
                    break;
                case 18:
                    i = 973208591;
                    break;
                case 19:
                    i = -903906407;
                    break;
                case 20:
                    i = 364866398;
                    break;
                case 21:
                    i = -716302399;
                    break;
                case 22:
                    i = -146793857;
                    break;
                case 23:
                    i = 1096139650;
                    break;
                case 24:
                    i = -1507551474;
                    break;
                case 25:
                    i = 810412679;
                    break;
                case 26:
                    i = -336576840;
                    break;
                case 27:
                    i = -1802431705;
                    break;
                case 28:
                    i = -1460648513;
                    break;
                case 29:
                    i = 1623779257;
                    break;
                case 30:
                    i = 1099545676;
                    break;
                case 31:
                    i = 1600971404;
                    break;
                case 32:
                    i = 1232230130;
                    break;
                case 33:
                    i = 1504789845;
                    break;
                case 34:
                    i = -1916877308;
                    break;
                case 35:
                    i = -399856879;
                    break;
                case 36:
                    i = 1480437623;
                    break;
                case 37:
                    i = -1582753724;
                    break;
                case 38:
                    i = 1961645274;
                    break;
                case 39:
                    i = 155079709;
                    break;
                case 40:
                    i = 928787220;
                    break;
                case 41:
                    i = -1186565137;
                    break;
                case 42:
                    i = -59509629;
                    break;
                case 43:
                    i = -1212811468;
                    break;
                case 44:
                    i = 1763118742;
                    break;
                case 45:
                    i = -523527791;
                    break;
                case 46:
                    i = 1895875810;
                    break;
                case 47:
                    i = 1901154848;
                    break;
                case 48:
                    i = -785136209;
                    break;
                case 49:
                    i = -1179533999;
                    break;
                case 50:
                    i = -1591288979;
                    break;
                case 51:
                    i = -980518792;
                    break;
                case 52:
                    i = 1883036761;
                    break;
                case 53:
                    i = 56102387;
                    break;
                case 54:
                    i = -1176575307;
                    break;
                case 55:
                    i = -1556702257;
                    break;
                case 56:
                    i = -211053246;
                    break;
                case 57:
                    i = -384831662;
                    break;
                case 58:
                    i = 911583353;
                    break;
                case 59:
                    i = -1588659516;
                    break;
                case 60:
                    i = -767131602;
                    break;
                case 61:
                    i = -841307950;
                    break;
                case 62:
                    i = 430041693;
                    break;
                case 63:
                    i = -67153008;
                    break;
                case 64:
                    i = -1857163343;
                    break;
                case 65:
                    i = 1992026624;
                    break;
                case 66:
                    i = 2104532675;
                    break;
                case 67:
                    i = -448765749;
                    break;
                case 68:
                    i = -682147990;
                    break;
                case 69:
                    i = -624433295;
                    break;
                case 70:
                    i = 1994030295;
                    break;
                case 71:
                    i = 1530543896;
                    break;
                case 72:
                    i = 1304707035;
                    break;
                case 73:
                    i = -1622475528;
                    break;
                case 74:
                    i = 1620809803;
                    break;
                case 75:
                    i = 1281608158;
                    break;
                case 76:
                    i = 1121204073;
                    break;
                case 77:
                    i = 2043939793;
                    break;
                case 78:
                    i = -636472847;
                    break;
                case 79:
                    i = 418465989;
                    break;
                case 80:
                    i = -48214207;
                    break;
                case 81:
                    i = -389412309;
                    break;
                case 82:
                    i = -1159190211;
                    break;
                case 83:
                    i = -1154352888;
                    break;
                case 84:
                    i = -399677112;
                    break;
                case 85:
                    i = 818442996;
                    break;
                case 86:
                    i = -21711172;
                    break;
                case 87:
                    i = 576804078;
                    break;
                case 88:
                    i = -937846317;
                    break;
                case 89:
                    i = -2004514010;
                    break;
                case 90:
                    i = 1200242640;
                    break;
                case 91:
                    i = -1100343468;
                    break;
                case 92:
                    i = 101439872;
                    break;
                case 93:
                    i = 1103149185;
                    break;
                case 94:
                    i = 908754984;
                    break;
                case 95:
                    i = 1550216140;
                    break;
                case 96:
                    i = -1133466453;
                    break;
                case 97:
                    i = 1793479336;
                    break;
                case 98:
                    i = 113860343;
                    break;
                case 99:
                    i = 1418313730;
                    break;
                case 100:
                    i = 1232517449;
                    break;
                case 101:
                    i = 1845077908;
                    break;
                case 102:
                    i = -708768672;
                    break;
                case 103:
                    i = -1881789186;
                    break;
                case 104:
                    i = -202726570;
                    break;
                case 105:
                    i = 489499177;
                    break;
                case 106:
                    i = -1112512523;
                    break;
                case 107:
                    i = 264790851;
                    break;
                case 108:
                    i = 985769436;
                    break;
                case 109:
                    i = 664534038;
                    break;
                case 110:
                    i = -490164515;
                    break;
                case 111:
                    i = -1321035331;
                    break;
                case 112:
                    i = 513189958;
                    break;
                case 113:
                    i = 1209483300;
                    break;
                case 114:
                    i = 331215629;
                    break;
                case 115:
                    i = -1078989012;
                    break;
                case 116:
                    i = 2119561038;
                    break;
                case 117:
                    i = -2010318661;
                    break;
                case 118:
                    i = 840955349;
                    break;
                case 119:
                    i = 1256138507;
                    break;
                case 120:
                    i = 697272039;
                    break;
                case 121:
                    i = -2118821578;
                    break;
                case 122:
                    i = 941046028;
                    break;
                case 123:
                    i = -626208491;
                    break;
                case 124:
                    i = -1012334746;
                    break;
                case 125:
                    i = -1399929540;
                    break;
                case 126:
                    i = -1159948624;
                    break;
                case 127:
                    i = 746727511;
                    break;
                case 128:
                    i = -273985270;
                    break;
                case 129:
                    i = -67115366;
                    break;
                case 130:
                    i = -436238529;
                    break;
                case 131:
                    i = -785430917;
                    break;
                case 132:
                    i = 1961999503;
                    break;
                case 133:
                    i = -1967479661;
                    break;
                case 134:
                    i = 1844573070;
                    break;
                case 135:
                    i = 1258062083;
                    break;
                case 136:
                    i = 1573591717;
                    break;
                case 137:
                    i = -51259978;
                    break;
                case 138:
                    i = 378948498;
                    break;
                case 139:
                    i = 1295513200;
                    break;
                case 140:
                    i = 980355327;
                    break;
                case 141:
                    i = -258018180;
                    break;
                case 142:
                    i = 2130125893;
                    break;
                case 143:
                    i = -448680155;
                    break;
                case 144:
                    i = 951890531;
                    break;
                case 145:
                    i = 473186613;
                    break;
                case 146:
                    i = -1407341328;
                    break;
                case 147:
                    i = 577364486;
                    break;
                case 148:
                    i = 743526189;
                    break;
                case 149:
                    i = 516621562;
                    break;
                case 150:
                    i = -1402035992;
                    break;
                case 151:
                    i = -1692786042;
                    break;
                case 152:
                    i = -1092583287;
                    break;
                case 153:
                    i = -106632549;
                    break;
                case 154:
                    i = -380915400;
                    break;
                case 155:
                    i = 1543218738;
                    break;
                case 156:
                    i = 513352903;
                    break;
                case 157:
                    i = 1557311713;
                    break;
                case 158:
                    i = -1070504041;
                    break;
                case 159:
                    i = 509206178;
                    break;
                case 160:
                    i = -1274715333;
                    break;
                case 161:
                    i = 2134999725;
                    break;
                case 162:
                    i = -1788347304;
                    break;
                case 163:
                    i = 1730282847;
                    break;
                case 164:
                    i = -897783271;
                    break;
                case 165:
                    i = -124527593;
                    break;
                case 166:
                    i = 853525656;
                    break;
                case 167:
                    i = -1932168246;
                    break;
                case 168:
                    i = 36481933;
                    break;
                case 169:
                    i = -935213607;
                    break;
                case 170:
                    i = 1144524654;
                    break;
                case 171:
                    i = -775042982;
                    break;
                case 172:
                    i = -1188588511;
                    break;
                case 173:
                    i = 1556590707;
                    break;
                case 174:
                    i = -1753636747;
                    break;
                case 175:
                    i = 1318012580;
                    break;
                case 176:
                    i = -30927049;
                    break;
                case 177:
                    i = 1986683922;
                    break;
                case 178:
                    i = 1459365694;
                    break;
                case 179:
                    i = 1993796873;
                    break;
                case 180:
                    i = -1142788490;
                    break;
                case 181:
                    i = 1317646007;
                    break;
                case 182:
                    i = 914382510;
                    break;
                case 183:
                    i = -1999165782;
                    break;
                case 184:
                    i = -1958481636;
                    break;
                case 185:
                    i = -1780301511;
                    break;
                case 186:
                    i = -234969840;
                    break;
                case 187:
                    i = 971973765;
                    break;
                case 188:
                    i = 1845231309;
                    break;
                case 189:
                    i = -323055326;
                    break;
                case 190:
                    i = 172249792;
                    break;
                case 191:
                    i = -732548422;
                    break;
                case 192:
                    i = -848351565;
                    break;
                case 193:
                    i = 790067356;
                    break;
                case 194:
                    i = 1350042915;
                    break;
                case 195:
                    i = -1493851988;
                    break;
                case 196:
                    i = -1258427223;
                    break;
                case 197:
                    i = -1081801876;
                    break;
                case 198:
                    i = 541047289;
                    break;
                case 199:
                    i = -381612446;
                    break;
                case 200:
                    i = -711745472;
                    break;
                case 201:
                    i = 1299429743;
                    break;
                case 202:
                    i = -1765186486;
                    break;
                case 203:
                    i = -511298615;
                    break;
                case 204:
                    i = 1946419457;
                    break;
                case 205:
                    i = 18489501;
                    break;
                case 206:
                    i = 1033982580;
                    break;
                case 207:
                    i = 1646948070;
                    break;
                case 208:
                    i = -1206893626;
                    break;
                case 209:
                    i = -1862568565;
                    break;
                case 210:
                    i = -2125488123;
                    break;
                case 211:
                    i = 1390263930;
                    break;
                case 212:
                    i = -1354353429;
                    break;
                case 213:
                    i = 1289471203;
                    break;
                case 214:
                    i = -2023196255;
                    break;
                case 215:
                    i = -1959794381;
                    break;
                case 216:
                    i = -913864929;
                    break;
                case 217:
                    i = 1477465648;
                    break;
                case 218:
                    i = 340851047;
                    break;
                case 219:
                    i = 1835921210;
                    break;
                case 220:
                    i = 757581205;
                    break;
                case 221:
                    i = 206745647;
                    break;
                case 222:
                    i = -659236392;
                    break;
                case 223:
                    i = 1887117170;
                    break;
                case 224:
                    i = 1383317124;
                    break;
                case 225:
                    i = 770411283;
                    break;
                case 226:
                    i = -1077457714;
                    break;
                case 227:
                    i = -1363521303;
                    break;
                case 228:
                    i = 979200671;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1299087574;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1680584126;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 72430304;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -432829827;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1905680967;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1074323336;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1051155033;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1761834338;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 677210079;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 932483250;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1110084859;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1367317019;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 409711094;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -493767756;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1110350106;
                    break;
                case 244:
                    i = -1165652342;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 2125055724;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 990895782;
                    break;
                case 247:
                    i = -1450380467;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1753297491;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 107746404;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1133547064;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 893829348;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1925498617;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1467511084;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1334355070;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1218573083;
                    break;
                default:
                    i = -2064980082;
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
            Object[] objArr = new Object[3];
            oh = objArr;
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
        od = new c((String) bM((char) 871170048), 0);
        oe = new c((String) bM((char) (-318439423)), 1);
        of = new c((String) bM((char) 479199234), 2);
        og = bL();
    }

    private static Object bM(char c) {
        return ((Object[]) oh)[c];
    }
}
