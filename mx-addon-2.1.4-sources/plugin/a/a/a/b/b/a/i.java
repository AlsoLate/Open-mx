package a.a.a.b.b.a;

import a.a.a.c.a.G;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/i.class */
public class i extends a.a.a.b.b.a {
    private final DecimalFormat nD;
    static Object nE;

    private String mH(long bytes) {
        double d = bytes / 1.073741824E9d;
        if (d >= 1.0d) {
            return this.nD.format(d) + " GB";
        }
        double d2 = bytes / 1048576.0d;
        if (d2 >= 1.0d) {
            return this.nD.format(d2) + " MB";
        }
        return this.nD.format(bytes / 1024.0d) + " KB";
    }

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        return new String[0];
    }

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
        runtime.gc();
        G.bm(String.valueOf(class_124.field_1068) + "Cleaned " + mH(jFreeMemory - (runtime.totalMemory() - runtime.freeMemory())));
    }

    public i() {
        super((String) mI((char) (-351797248)), (String) mI((char) (-1283522559)));
        this.nD = new DecimalFormat((String) mI((char) 299106306));
    }

    static {
        int i;
        byte[] bytes = "^éT±\u0092\u0080Dër»Oöh=\u0099à\u009a\u0084o\u0096· e\u008d\u0012ÉJ\u001b\n¬\u0098«Ð©Cñ\u0016VÊÄD\tä{Ðn\u0014e".getBytes("ISO_8859_1");
        byte[] bytes2 = "ÇºGÛeW\u001eØ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 743758047;
                    break;
                case 1:
                    i = -676889080;
                    break;
                case 2:
                    i = 1532133677;
                    break;
                case 3:
                    i = 1271900136;
                    break;
                case 4:
                    i = 2130117651;
                    break;
                case 5:
                    i = 1978402374;
                    break;
                case 6:
                    i = -1029447839;
                    break;
                case 7:
                    i = 1565089554;
                    break;
                case 8:
                    i = 1694856990;
                    break;
                case 9:
                    i = -40637095;
                    break;
                case 10:
                    i = -1523366657;
                    break;
                case 11:
                    i = 463457361;
                    break;
                case 12:
                    i = 1331199480;
                    break;
                case 13:
                    i = -5244031;
                    break;
                case 14:
                    i = -239173026;
                    break;
                case 15:
                    i = -1079180564;
                    break;
                case 16:
                    i = 1589883673;
                    break;
                case 17:
                    i = -423889960;
                    break;
                case 18:
                    i = -1036753256;
                    break;
                case 19:
                    i = -1745901472;
                    break;
                case 20:
                    i = -1062105758;
                    break;
                case 21:
                    i = -888901002;
                    break;
                case 22:
                    i = 1341173941;
                    break;
                case 23:
                    i = -662030285;
                    break;
                case 24:
                    i = 1421694555;
                    break;
                case 25:
                    i = -22860878;
                    break;
                case 26:
                    i = -1580910173;
                    break;
                case 27:
                    i = -1886188869;
                    break;
                case 28:
                    i = 595734182;
                    break;
                case 29:
                    i = 1578243073;
                    break;
                case 30:
                    i = 1913081731;
                    break;
                case 31:
                    i = -1732653283;
                    break;
                case 32:
                    i = 290952142;
                    break;
                case 33:
                    i = -380937401;
                    break;
                case 34:
                    i = -926639167;
                    break;
                case 35:
                    i = -899781453;
                    break;
                case 36:
                    i = -1743102632;
                    break;
                case 37:
                    i = 309669452;
                    break;
                case 38:
                    i = 1320350329;
                    break;
                case 39:
                    i = -2021622721;
                    break;
                case 40:
                    i = -1414832953;
                    break;
                case 41:
                    i = 393591574;
                    break;
                case 42:
                    i = 346226497;
                    break;
                case 43:
                    i = -726803825;
                    break;
                case 44:
                    i = 465235885;
                    break;
                case 45:
                    i = -994253798;
                    break;
                case 46:
                    i = 427140891;
                    break;
                case 47:
                    i = 629796798;
                    break;
                case 48:
                    i = 1292582806;
                    break;
                case 49:
                    i = 508989864;
                    break;
                case 50:
                    i = 705724382;
                    break;
                case 51:
                    i = 1810806085;
                    break;
                case 52:
                    i = 1791557173;
                    break;
                case 53:
                    i = -1439585760;
                    break;
                case 54:
                    i = 1003344870;
                    break;
                case 55:
                    i = -867979437;
                    break;
                case 56:
                    i = -1070279089;
                    break;
                case 57:
                    i = -793440751;
                    break;
                case 58:
                    i = 1319698231;
                    break;
                case 59:
                    i = 2075538445;
                    break;
                case 60:
                    i = -1311383998;
                    break;
                case 61:
                    i = -260237272;
                    break;
                case 62:
                    i = 1898979607;
                    break;
                case 63:
                    i = 667014548;
                    break;
                case 64:
                    i = 1578093301;
                    break;
                case 65:
                    i = 481398449;
                    break;
                case 66:
                    i = 693134950;
                    break;
                case 67:
                    i = 1110361637;
                    break;
                case 68:
                    i = -1115838235;
                    break;
                case 69:
                    i = -468908303;
                    break;
                case 70:
                    i = 1252162438;
                    break;
                case 71:
                    i = 1150781635;
                    break;
                case 72:
                    i = -971218811;
                    break;
                case 73:
                    i = 514595530;
                    break;
                case 74:
                    i = -382673503;
                    break;
                case 75:
                    i = -2115618450;
                    break;
                case 76:
                    i = -1755427057;
                    break;
                case 77:
                    i = 1531705920;
                    break;
                case 78:
                    i = 1728714682;
                    break;
                case 79:
                    i = 776819095;
                    break;
                case 80:
                    i = -1292656886;
                    break;
                case 81:
                    i = -1358611627;
                    break;
                case 82:
                    i = -1618138889;
                    break;
                case 83:
                    i = -1639533936;
                    break;
                case 84:
                    i = 1151946557;
                    break;
                case 85:
                    i = 235464423;
                    break;
                case 86:
                    i = 2105448617;
                    break;
                case 87:
                    i = 1180647674;
                    break;
                case 88:
                    i = 628816733;
                    break;
                case 89:
                    i = -307025630;
                    break;
                case 90:
                    i = 752421144;
                    break;
                case 91:
                    i = 524582557;
                    break;
                case 92:
                    i = -1458446643;
                    break;
                case 93:
                    i = 1369979370;
                    break;
                case 94:
                    i = -281791341;
                    break;
                case 95:
                    i = -823337795;
                    break;
                case 96:
                    i = 330143995;
                    break;
                case 97:
                    i = -203081062;
                    break;
                case 98:
                    i = -37113267;
                    break;
                case 99:
                    i = 1611311612;
                    break;
                case 100:
                    i = 1729738814;
                    break;
                case 101:
                    i = 1811430474;
                    break;
                case 102:
                    i = -154209193;
                    break;
                case 103:
                    i = -1618680309;
                    break;
                case 104:
                    i = -1038280308;
                    break;
                case 105:
                    i = -516969437;
                    break;
                case 106:
                    i = -112177605;
                    break;
                case 107:
                    i = 464545180;
                    break;
                case 108:
                    i = -184648999;
                    break;
                case 109:
                    i = 1338163326;
                    break;
                case 110:
                    i = -1288633884;
                    break;
                case 111:
                    i = -1648956519;
                    break;
                case 112:
                    i = -242482391;
                    break;
                case 113:
                    i = -285623260;
                    break;
                case 114:
                    i = 1823511348;
                    break;
                case 115:
                    i = 574704412;
                    break;
                case 116:
                    i = 63538744;
                    break;
                case 117:
                    i = 527834622;
                    break;
                case 118:
                    i = 1008074438;
                    break;
                case 119:
                    i = 1582606801;
                    break;
                case 120:
                    i = 339979650;
                    break;
                case 121:
                    i = 304613799;
                    break;
                case 122:
                    i = 1998940098;
                    break;
                case 123:
                    i = -1079877304;
                    break;
                case 124:
                    i = -1002144662;
                    break;
                case 125:
                    i = 1132429836;
                    break;
                case 126:
                    i = -1492289494;
                    break;
                case 127:
                    i = 1200438922;
                    break;
                case 128:
                    i = -788021685;
                    break;
                case 129:
                    i = -130199566;
                    break;
                case 130:
                    i = 1925550706;
                    break;
                case 131:
                    i = 1159591983;
                    break;
                case 132:
                    i = -1949021964;
                    break;
                case 133:
                    i = 993038784;
                    break;
                case 134:
                    i = 1671847713;
                    break;
                case 135:
                    i = -1488179486;
                    break;
                case 136:
                    i = 868827045;
                    break;
                case 137:
                    i = -630494352;
                    break;
                case 138:
                    i = 479889363;
                    break;
                case 139:
                    i = -1247784394;
                    break;
                case 140:
                    i = -646139174;
                    break;
                case 141:
                    i = -1874178814;
                    break;
                case 142:
                    i = -1646422950;
                    break;
                case 143:
                    i = 1954951835;
                    break;
                case 144:
                    i = 242957392;
                    break;
                case 145:
                    i = -1236356978;
                    break;
                case 146:
                    i = -904186232;
                    break;
                case 147:
                    i = -873521364;
                    break;
                case 148:
                    i = -1047622275;
                    break;
                case 149:
                    i = 2122800508;
                    break;
                case 150:
                    i = 1713473208;
                    break;
                case 151:
                    i = -581051139;
                    break;
                case 152:
                    i = 917173936;
                    break;
                case 153:
                    i = -112356618;
                    break;
                case 154:
                    i = -830672750;
                    break;
                case 155:
                    i = 1902496360;
                    break;
                case 156:
                    i = 1422028537;
                    break;
                case 157:
                    i = -239102244;
                    break;
                case 158:
                    i = 914153335;
                    break;
                case 159:
                    i = 1464470669;
                    break;
                case 160:
                    i = 2126356359;
                    break;
                case 161:
                    i = -1864984775;
                    break;
                case 162:
                    i = 1317821735;
                    break;
                case 163:
                    i = 1124109944;
                    break;
                case 164:
                    i = -1379798369;
                    break;
                case 165:
                    i = 1988025246;
                    break;
                case 166:
                    i = 213532260;
                    break;
                case 167:
                    i = -1582813938;
                    break;
                case 168:
                    i = -2081050700;
                    break;
                case 169:
                    i = -1628003541;
                    break;
                case 170:
                    i = 637567161;
                    break;
                case 171:
                    i = -239049013;
                    break;
                case 172:
                    i = -295593213;
                    break;
                case 173:
                    i = -1708569518;
                    break;
                case 174:
                    i = -1181547081;
                    break;
                case 175:
                    i = 241454811;
                    break;
                case 176:
                    i = -1398685589;
                    break;
                case 177:
                    i = -939423011;
                    break;
                case 178:
                    i = 762956124;
                    break;
                case 179:
                    i = 582075107;
                    break;
                case 180:
                    i = -1676856471;
                    break;
                case 181:
                    i = 17220721;
                    break;
                case 182:
                    i = 893072980;
                    break;
                case 183:
                    i = 1872822089;
                    break;
                case 184:
                    i = -65600052;
                    break;
                case 185:
                    i = 726071776;
                    break;
                case 186:
                    i = 614416290;
                    break;
                case 187:
                    i = -232777516;
                    break;
                case 188:
                    i = 2032716240;
                    break;
                case 189:
                    i = 701474876;
                    break;
                case 190:
                    i = -1042522026;
                    break;
                case 191:
                    i = 1015613222;
                    break;
                case 192:
                    i = -1269218113;
                    break;
                case 193:
                    i = -1643270993;
                    break;
                case 194:
                    i = -1072975866;
                    break;
                case 195:
                    i = 1690319342;
                    break;
                case 196:
                    i = 795359493;
                    break;
                case 197:
                    i = 1872036873;
                    break;
                case 198:
                    i = 1691457840;
                    break;
                case 199:
                    i = -625679489;
                    break;
                case 200:
                    i = 395471556;
                    break;
                case 201:
                    i = -1387334636;
                    break;
                case 202:
                    i = -553847536;
                    break;
                case 203:
                    i = -522486669;
                    break;
                case 204:
                    i = -580960092;
                    break;
                case 205:
                    i = 1545469060;
                    break;
                case 206:
                    i = -944337614;
                    break;
                case 207:
                    i = 2093883040;
                    break;
                case 208:
                    i = -38032797;
                    break;
                case 209:
                    i = 1072467670;
                    break;
                case 210:
                    i = -1191752720;
                    break;
                case 211:
                    i = 1086700949;
                    break;
                case 212:
                    i = -540267575;
                    break;
                case 213:
                    i = -971733125;
                    break;
                case 214:
                    i = -493119484;
                    break;
                case 215:
                    i = -1302696576;
                    break;
                case 216:
                    i = 1561996846;
                    break;
                case 217:
                    i = 1884998060;
                    break;
                case 218:
                    i = -405884277;
                    break;
                case 219:
                    i = 791159412;
                    break;
                case 220:
                    i = -44102801;
                    break;
                case 221:
                    i = -2019851769;
                    break;
                case 222:
                    i = -386861358;
                    break;
                case 223:
                    i = -1747409094;
                    break;
                case 224:
                    i = 1450269029;
                    break;
                case 225:
                    i = 1509490373;
                    break;
                case 226:
                    i = -1899468691;
                    break;
                case 227:
                    i = 1156233503;
                    break;
                case 228:
                    i = 1912569839;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -752350294;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -755302980;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1852209961;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -804481419;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 596792201;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -2084149693;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -809049170;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 886247112;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1303916777;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -2048825276;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1627508459;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 755152492;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -2050959647;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1269758815;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1070369259;
                    break;
                case 244:
                    i = 981863405;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 515960533;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 212580815;
                    break;
                case 247:
                    i = -1626950863;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 945088401;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1764549107;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -276665522;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -110874880;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1670976171;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 393052598;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1933795206;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1381635943;
                    break;
                default:
                    i = -305451337;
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
            nE = objArr;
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

    private static Object mI(char c) {
        return ((Object[]) nE)[c];
    }
}
