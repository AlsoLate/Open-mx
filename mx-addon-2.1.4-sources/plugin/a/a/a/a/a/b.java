package a.a.a.a.a;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/b.class */
public final class b {
    public static final b ew;
    private static final /* synthetic */ b[] ex;
    public static final b ev;
    static Object ey;

    private b(String str, int i) {
        super(str, i);
    }

    private static /* synthetic */ b[] W() {
        return new b[]{ev, ew};
    }

    public static b valueOf(String name) {
        return (b) Enum.valueOf(b.class, name);
    }

    public static b[] values() {
        return (b[]) ex.clone();
    }

    static {
        int i;
        byte[] bytes = "\u001e \u001a\u007fÂãäã·\u0081Xë\u0088¯S\u0081\u000b®o¹häIò\u009eMWÃ°\u0019±\u0083!\bïµaó¼³;\u0082jõFw\u001c¬".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0014¾\u0016ü¹\u0085p\u008c".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1605719031;
                    break;
                case 1:
                    i = 612416766;
                    break;
                case 2:
                    i = -1147716163;
                    break;
                case 3:
                    i = -335288718;
                    break;
                case 4:
                    i = 837735531;
                    break;
                case 5:
                    i = -1601867294;
                    break;
                case 6:
                    i = 1815581319;
                    break;
                case 7:
                    i = -1648466277;
                    break;
                case 8:
                    i = -1599576524;
                    break;
                case 9:
                    i = 321689750;
                    break;
                case 10:
                    i = 891219935;
                    break;
                case 11:
                    i = -1633821247;
                    break;
                case 12:
                    i = -1654329838;
                    break;
                case 13:
                    i = -953060211;
                    break;
                case 14:
                    i = 640297205;
                    break;
                case 15:
                    i = -1152327192;
                    break;
                case 16:
                    i = -1133302557;
                    break;
                case 17:
                    i = 900779216;
                    break;
                case 18:
                    i = -289350161;
                    break;
                case 19:
                    i = 1069184392;
                    break;
                case 20:
                    i = 1783368003;
                    break;
                case 21:
                    i = -1002030501;
                    break;
                case 22:
                    i = 808932586;
                    break;
                case 23:
                    i = -1617940508;
                    break;
                case 24:
                    i = 329495311;
                    break;
                case 25:
                    i = -2129090779;
                    break;
                case 26:
                    i = -815703379;
                    break;
                case 27:
                    i = -1242189059;
                    break;
                case 28:
                    i = 453564497;
                    break;
                case 29:
                    i = -1984903783;
                    break;
                case 30:
                    i = 445884929;
                    break;
                case 31:
                    i = -1921528905;
                    break;
                case 32:
                    i = -120681584;
                    break;
                case 33:
                    i = 1977382392;
                    break;
                case 34:
                    i = -1422623887;
                    break;
                case 35:
                    i = 1795944076;
                    break;
                case 36:
                    i = 414366152;
                    break;
                case 37:
                    i = 1116632000;
                    break;
                case 38:
                    i = 1859339523;
                    break;
                case 39:
                    i = -908141306;
                    break;
                case 40:
                    i = -310630183;
                    break;
                case 41:
                    i = 1910095005;
                    break;
                case 42:
                    i = -154479766;
                    break;
                case 43:
                    i = 1292349007;
                    break;
                case 44:
                    i = -1830258570;
                    break;
                case 45:
                    i = -920879379;
                    break;
                case 46:
                    i = 1039151420;
                    break;
                case 47:
                    i = 98735088;
                    break;
                case 48:
                    i = 317951462;
                    break;
                case 49:
                    i = -1385788899;
                    break;
                case 50:
                    i = 1694764886;
                    break;
                case 51:
                    i = 204012816;
                    break;
                case 52:
                    i = -1308137565;
                    break;
                case 53:
                    i = 1147377197;
                    break;
                case 54:
                    i = 1338222447;
                    break;
                case 55:
                    i = 1846741887;
                    break;
                case 56:
                    i = 1329352150;
                    break;
                case 57:
                    i = 1708249247;
                    break;
                case 58:
                    i = -1731113701;
                    break;
                case 59:
                    i = 1026056649;
                    break;
                case 60:
                    i = 129942877;
                    break;
                case 61:
                    i = 51478861;
                    break;
                case 62:
                    i = -2122574251;
                    break;
                case 63:
                    i = -1641755998;
                    break;
                case 64:
                    i = -1745758229;
                    break;
                case 65:
                    i = -270348519;
                    break;
                case 66:
                    i = -2031002760;
                    break;
                case 67:
                    i = -1716037829;
                    break;
                case 68:
                    i = -281447378;
                    break;
                case 69:
                    i = 624087654;
                    break;
                case 70:
                    i = 1205468564;
                    break;
                case 71:
                    i = 791201221;
                    break;
                case 72:
                    i = -1379788489;
                    break;
                case 73:
                    i = 1831441702;
                    break;
                case 74:
                    i = -1089425912;
                    break;
                case 75:
                    i = 861956596;
                    break;
                case 76:
                    i = -1151861050;
                    break;
                case 77:
                    i = 1790881245;
                    break;
                case 78:
                    i = 1497208975;
                    break;
                case 79:
                    i = -1802700605;
                    break;
                case 80:
                    i = 1420912730;
                    break;
                case 81:
                    i = -1489860420;
                    break;
                case 82:
                    i = -1762181993;
                    break;
                case 83:
                    i = 254331691;
                    break;
                case 84:
                    i = 649391509;
                    break;
                case 85:
                    i = -1993958546;
                    break;
                case 86:
                    i = 986667047;
                    break;
                case 87:
                    i = -2107141549;
                    break;
                case 88:
                    i = -1099053633;
                    break;
                case 89:
                    i = 602867419;
                    break;
                case 90:
                    i = 497950212;
                    break;
                case 91:
                    i = 1251314607;
                    break;
                case 92:
                    i = 1986884378;
                    break;
                case 93:
                    i = -1101238754;
                    break;
                case 94:
                    i = -884134291;
                    break;
                case 95:
                    i = 634301201;
                    break;
                case 96:
                    i = 1840998213;
                    break;
                case 97:
                    i = -555414652;
                    break;
                case 98:
                    i = -809042860;
                    break;
                case 99:
                    i = -1661578076;
                    break;
                case 100:
                    i = 635985419;
                    break;
                case 101:
                    i = -201312442;
                    break;
                case 102:
                    i = -314136908;
                    break;
                case 103:
                    i = 238979871;
                    break;
                case 104:
                    i = 1367645197;
                    break;
                case 105:
                    i = 855111240;
                    break;
                case 106:
                    i = 1093622487;
                    break;
                case 107:
                    i = -1038631808;
                    break;
                case 108:
                    i = -1089118721;
                    break;
                case 109:
                    i = -1448588777;
                    break;
                case 110:
                    i = 567399628;
                    break;
                case 111:
                    i = -984578486;
                    break;
                case 112:
                    i = 987166362;
                    break;
                case 113:
                    i = 1759268196;
                    break;
                case 114:
                    i = 1413062652;
                    break;
                case 115:
                    i = 499066254;
                    break;
                case 116:
                    i = -1210147479;
                    break;
                case 117:
                    i = 158683695;
                    break;
                case 118:
                    i = 1006831682;
                    break;
                case 119:
                    i = -1203477643;
                    break;
                case 120:
                    i = 368560930;
                    break;
                case 121:
                    i = 243834956;
                    break;
                case 122:
                    i = 549847338;
                    break;
                case 123:
                    i = -1315819015;
                    break;
                case 124:
                    i = -892950342;
                    break;
                case 125:
                    i = -26970490;
                    break;
                case 126:
                    i = 1420910721;
                    break;
                case 127:
                    i = 1159615700;
                    break;
                case 128:
                    i = -2089156568;
                    break;
                case 129:
                    i = -1271565678;
                    break;
                case 130:
                    i = 1639265078;
                    break;
                case 131:
                    i = 1363918113;
                    break;
                case 132:
                    i = 1173135673;
                    break;
                case 133:
                    i = -535720724;
                    break;
                case 134:
                    i = -850256544;
                    break;
                case 135:
                    i = 1935376172;
                    break;
                case 136:
                    i = -2051068487;
                    break;
                case 137:
                    i = -339855447;
                    break;
                case 138:
                    i = 437184576;
                    break;
                case 139:
                    i = -614435203;
                    break;
                case 140:
                    i = 955303608;
                    break;
                case 141:
                    i = 1272668510;
                    break;
                case 142:
                    i = 2146750327;
                    break;
                case 143:
                    i = 511645308;
                    break;
                case 144:
                    i = -116520940;
                    break;
                case 145:
                    i = 1869963339;
                    break;
                case 146:
                    i = 646325283;
                    break;
                case 147:
                    i = 510981388;
                    break;
                case 148:
                    i = 1064520690;
                    break;
                case 149:
                    i = 261884281;
                    break;
                case 150:
                    i = 833245686;
                    break;
                case 151:
                    i = 519700619;
                    break;
                case 152:
                    i = 1972904935;
                    break;
                case 153:
                    i = 633173937;
                    break;
                case 154:
                    i = -1689951387;
                    break;
                case 155:
                    i = -28871214;
                    break;
                case 156:
                    i = -483951001;
                    break;
                case 157:
                    i = -1637398782;
                    break;
                case 158:
                    i = -69168348;
                    break;
                case 159:
                    i = 1278153221;
                    break;
                case 160:
                    i = 201915294;
                    break;
                case 161:
                    i = 1324961249;
                    break;
                case 162:
                    i = 556566067;
                    break;
                case 163:
                    i = 1559170838;
                    break;
                case 164:
                    i = 901070031;
                    break;
                case 165:
                    i = 1677787445;
                    break;
                case 166:
                    i = -1468189995;
                    break;
                case 167:
                    i = 144037468;
                    break;
                case 168:
                    i = 108550714;
                    break;
                case 169:
                    i = -1952107390;
                    break;
                case 170:
                    i = 15375425;
                    break;
                case 171:
                    i = 1200786777;
                    break;
                case 172:
                    i = 1340259504;
                    break;
                case 173:
                    i = 1878901194;
                    break;
                case 174:
                    i = -339679427;
                    break;
                case 175:
                    i = 1732109728;
                    break;
                case 176:
                    i = 2027552680;
                    break;
                case 177:
                    i = -1867821442;
                    break;
                case 178:
                    i = 765291615;
                    break;
                case 179:
                    i = -403125968;
                    break;
                case 180:
                    i = -658464134;
                    break;
                case 181:
                    i = 1572819150;
                    break;
                case 182:
                    i = -29508221;
                    break;
                case 183:
                    i = -533409843;
                    break;
                case 184:
                    i = -180050773;
                    break;
                case 185:
                    i = 1346693449;
                    break;
                case 186:
                    i = 1809899320;
                    break;
                case 187:
                    i = -963338514;
                    break;
                case 188:
                    i = -1798151243;
                    break;
                case 189:
                    i = 314528905;
                    break;
                case 190:
                    i = 1483349523;
                    break;
                case 191:
                    i = -141519932;
                    break;
                case 192:
                    i = 699024883;
                    break;
                case 193:
                    i = 368765912;
                    break;
                case 194:
                    i = -1518849730;
                    break;
                case 195:
                    i = -85038607;
                    break;
                case 196:
                    i = 1114441189;
                    break;
                case 197:
                    i = -388364281;
                    break;
                case 198:
                    i = 949661084;
                    break;
                case 199:
                    i = 824223815;
                    break;
                case 200:
                    i = -2049195055;
                    break;
                case 201:
                    i = -1802023927;
                    break;
                case 202:
                    i = -1795494379;
                    break;
                case 203:
                    i = 42801762;
                    break;
                case 204:
                    i = -1245308557;
                    break;
                case 205:
                    i = 512426052;
                    break;
                case 206:
                    i = 728559782;
                    break;
                case 207:
                    i = 688363187;
                    break;
                case 208:
                    i = 1240585324;
                    break;
                case 209:
                    i = 756656384;
                    break;
                case 210:
                    i = 942656540;
                    break;
                case 211:
                    i = 415290038;
                    break;
                case 212:
                    i = 1013783888;
                    break;
                case 213:
                    i = -212992294;
                    break;
                case 214:
                    i = 99404994;
                    break;
                case 215:
                    i = -1346429719;
                    break;
                case 216:
                    i = -2039137403;
                    break;
                case 217:
                    i = -973022926;
                    break;
                case 218:
                    i = -486585757;
                    break;
                case 219:
                    i = 334567250;
                    break;
                case 220:
                    i = -852944012;
                    break;
                case 221:
                    i = -1433021558;
                    break;
                case 222:
                    i = -1610690920;
                    break;
                case 223:
                    i = 1447620018;
                    break;
                case 224:
                    i = -1461690856;
                    break;
                case 225:
                    i = 1652269020;
                    break;
                case 226:
                    i = 1613242798;
                    break;
                case 227:
                    i = -11497394;
                    break;
                case 228:
                    i = 1853137215;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -871671085;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 618219173;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -309464197;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 676601943;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1230136361;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1210026955;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -501720562;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1961752130;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1543927328;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -23711522;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 439234016;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -946204781;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -207879007;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1714991429;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1739384881;
                    break;
                case 244:
                    i = -1586360232;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1936927585;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 958919338;
                    break;
                case 247:
                    i = 1145246865;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1429346550;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 730835911;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1411143173;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1716416506;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -672744592;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1835745432;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1204099668;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -657025625;
                    break;
                default:
                    i = 810048624;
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
            ey = objArr;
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
        ev = new b((String) X((char) 165871616), 0);
        ew = new b((String) X((char) 1822949377), 1);
        ex = W();
    }

    private static Object X(char c) {
        return ((Object[]) ey)[c];
    }
}
