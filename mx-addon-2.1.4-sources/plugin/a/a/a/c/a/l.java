package a.a.a.c.a;

import a.a.a.b.a.a.i.L;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/l.class */
public class l {
    public static a.a.a.b.c.c.b b;
    public static a.a.a.b.c.c.b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a.a.a.b.c.c.b f189a;
    static Object d;

    public static a.a.a.b.c.c.b e(float size, String name, int style) throws IOException, FontFormatException {
        ClassLoader classLoader = l.class.getClassLoader();
        InputStream resourceAsStream = classLoader.getResourceAsStream("assets/mx/font/" + name + ".ttf");
        InputStream inputStream = (InputStream) Objects.requireNonNull(resourceAsStream != null ? resourceAsStream : classLoader.getResourceAsStream((String) j((char) (-1067253760))));
        try {
            a.a.a.b.c.c.b bVar = new a.a.a.b.c.c.b(Font.createFont(0, inputStream).deriveFont(style, size), size);
            if (inputStream != null) {
                inputStream.close();
            }
            return bVar;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static {
        int i;
        byte[] bytes = "\u0005r\u001dÖGûÂ\u001aF@~\u009cyÌ¢<°\u0005\u009aÒ'I³Þ(£¼P8\b§óR* ¾\u0011%\u008bÊr¦£Y7,\rûzëß4u\u0093'ÃØS¤|qOZ9îÐÑ\t]ËÕ\u0007\u008f\u00969üwîB\u001e\u0085Gñ0\u008f\u001en\u009bª»1Ke `Ì\u007f}}ÏG\u0097\u0013\u001e\u0087/¨µìjÔ\tf½\u009b\u0098^ÒG÷".getBytes("ISO_8859_1");
        byte[] bytes2 = "¾f\u0080d\f,Í\u009b".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -480725094;
                    break;
                case 1:
                    i = -741993238;
                    break;
                case 2:
                    i = 537514663;
                    break;
                case 3:
                    i = 710789755;
                    break;
                case 4:
                    i = 1356549647;
                    break;
                case 5:
                    i = -1875795352;
                    break;
                case 6:
                    i = 1716166174;
                    break;
                case 7:
                    i = 1150264830;
                    break;
                case 8:
                    i = 1707343657;
                    break;
                case 9:
                    i = 297538067;
                    break;
                case 10:
                    i = 29628067;
                    break;
                case 11:
                    i = -1908324433;
                    break;
                case 12:
                    i = -2066915703;
                    break;
                case 13:
                    i = 799115382;
                    break;
                case 14:
                    i = 208293008;
                    break;
                case 15:
                    i = -1231433654;
                    break;
                case 16:
                    i = -113170144;
                    break;
                case 17:
                    i = -888732414;
                    break;
                case 18:
                    i = -1684416710;
                    break;
                case 19:
                    i = -1656325916;
                    break;
                case 20:
                    i = -1537144336;
                    break;
                case 21:
                    i = 250919675;
                    break;
                case 22:
                    i = -246769189;
                    break;
                case 23:
                    i = -1834978955;
                    break;
                case 24:
                    i = 2087679988;
                    break;
                case 25:
                    i = -1572592597;
                    break;
                case 26:
                    i = 14613416;
                    break;
                case 27:
                    i = -1827343565;
                    break;
                case 28:
                    i = 1264185925;
                    break;
                case 29:
                    i = 1965290694;
                    break;
                case 30:
                    i = -222530660;
                    break;
                case 31:
                    i = -456885779;
                    break;
                case 32:
                    i = 592845202;
                    break;
                case 33:
                    i = 2004808501;
                    break;
                case 34:
                    i = -582708157;
                    break;
                case 35:
                    i = 1342937065;
                    break;
                case 36:
                    i = 1423404490;
                    break;
                case 37:
                    i = -256749710;
                    break;
                case 38:
                    i = -1718357824;
                    break;
                case 39:
                    i = 1408820511;
                    break;
                case 40:
                    i = -614746687;
                    break;
                case 41:
                    i = -422373831;
                    break;
                case 42:
                    i = -790724592;
                    break;
                case 43:
                    i = -1948719371;
                    break;
                case 44:
                    i = 32003126;
                    break;
                case 45:
                    i = 2072623722;
                    break;
                case 46:
                    i = 1654093427;
                    break;
                case 47:
                    i = 1681521118;
                    break;
                case 48:
                    i = -1124922728;
                    break;
                case 49:
                    i = 159772658;
                    break;
                case 50:
                    i = 2114753916;
                    break;
                case 51:
                    i = -111696804;
                    break;
                case 52:
                    i = -99292047;
                    break;
                case 53:
                    i = 1056719225;
                    break;
                case 54:
                    i = 167474915;
                    break;
                case 55:
                    i = -671231333;
                    break;
                case 56:
                    i = 110007854;
                    break;
                case 57:
                    i = 1120016466;
                    break;
                case 58:
                    i = -1406572552;
                    break;
                case 59:
                    i = -2115382255;
                    break;
                case 60:
                    i = -2003774181;
                    break;
                case 61:
                    i = -374067020;
                    break;
                case 62:
                    i = 1215083606;
                    break;
                case 63:
                    i = 1085817264;
                    break;
                case 64:
                    i = 1017992982;
                    break;
                case 65:
                    i = 475963059;
                    break;
                case 66:
                    i = -1675585988;
                    break;
                case 67:
                    i = -1949565836;
                    break;
                case 68:
                    i = 1560745359;
                    break;
                case 69:
                    i = 949810342;
                    break;
                case 70:
                    i = -1897194910;
                    break;
                case 71:
                    i = 797704276;
                    break;
                case 72:
                    i = -216885627;
                    break;
                case 73:
                    i = -1688463322;
                    break;
                case 74:
                    i = 1850650066;
                    break;
                case 75:
                    i = 1947909394;
                    break;
                case 76:
                    i = 1127360520;
                    break;
                case 77:
                    i = -1425088775;
                    break;
                case 78:
                    i = -185128389;
                    break;
                case 79:
                    i = -1065146446;
                    break;
                case 80:
                    i = 1937425247;
                    break;
                case 81:
                    i = -16676669;
                    break;
                case 82:
                    i = 1129092658;
                    break;
                case 83:
                    i = 42251977;
                    break;
                case 84:
                    i = -1196284346;
                    break;
                case 85:
                    i = 1506256471;
                    break;
                case 86:
                    i = -1160516240;
                    break;
                case 87:
                    i = 1810432665;
                    break;
                case 88:
                    i = -295738778;
                    break;
                case 89:
                    i = -1866265144;
                    break;
                case 90:
                    i = -1819764664;
                    break;
                case 91:
                    i = -1578975608;
                    break;
                case 92:
                    i = 80934655;
                    break;
                case 93:
                    i = -1887843548;
                    break;
                case 94:
                    i = 2011136877;
                    break;
                case 95:
                    i = 580857112;
                    break;
                case 96:
                    i = 580651293;
                    break;
                case 97:
                    i = 106718878;
                    break;
                case 98:
                    i = 332327074;
                    break;
                case 99:
                    i = -1775212251;
                    break;
                case 100:
                    i = 2050266528;
                    break;
                case 101:
                    i = 284998626;
                    break;
                case 102:
                    i = 1262761856;
                    break;
                case 103:
                    i = -1148713845;
                    break;
                case 104:
                    i = 1896245707;
                    break;
                case 105:
                    i = -87471944;
                    break;
                case 106:
                    i = 1596180815;
                    break;
                case 107:
                    i = 1033822647;
                    break;
                case 108:
                    i = -695768623;
                    break;
                case 109:
                    i = -93860596;
                    break;
                case 110:
                    i = 730081953;
                    break;
                case 111:
                    i = -1587520457;
                    break;
                case 112:
                    i = 558591617;
                    break;
                case 113:
                    i = 772110342;
                    break;
                case 114:
                    i = -2003747122;
                    break;
                case 115:
                    i = -1480849561;
                    break;
                case 116:
                    i = 1221502516;
                    break;
                case 117:
                    i = -1247670652;
                    break;
                case 118:
                    i = -1079932914;
                    break;
                case 119:
                    i = -2120049987;
                    break;
                case 120:
                    i = 899901617;
                    break;
                case 121:
                    i = -1900099623;
                    break;
                case 122:
                    i = -1446360377;
                    break;
                case 123:
                    i = 1927802688;
                    break;
                case 124:
                    i = -2099592530;
                    break;
                case 125:
                    i = -701442003;
                    break;
                case 126:
                    i = 48584389;
                    break;
                case 127:
                    i = 1984760597;
                    break;
                case 128:
                    i = -1959834527;
                    break;
                case 129:
                    i = -1939681502;
                    break;
                case 130:
                    i = 2110111726;
                    break;
                case 131:
                    i = -309156950;
                    break;
                case 132:
                    i = 1592654532;
                    break;
                case 133:
                    i = -1789967799;
                    break;
                case 134:
                    i = 1384564012;
                    break;
                case 135:
                    i = -979004350;
                    break;
                case 136:
                    i = 756088245;
                    break;
                case 137:
                    i = -751663787;
                    break;
                case 138:
                    i = 414359808;
                    break;
                case 139:
                    i = -302236591;
                    break;
                case 140:
                    i = 247261008;
                    break;
                case 141:
                    i = 1083724478;
                    break;
                case 142:
                    i = 1790254813;
                    break;
                case 143:
                    i = -598428953;
                    break;
                case 144:
                    i = -1332696948;
                    break;
                case 145:
                    i = 1598398219;
                    break;
                case 146:
                    i = -655879080;
                    break;
                case 147:
                    i = -1334753628;
                    break;
                case 148:
                    i = 2101157495;
                    break;
                case 149:
                    i = 751702091;
                    break;
                case 150:
                    i = 1187395802;
                    break;
                case 151:
                    i = -1754150879;
                    break;
                case 152:
                    i = 685848191;
                    break;
                case 153:
                    i = -962083812;
                    break;
                case 154:
                    i = -1095574022;
                    break;
                case 155:
                    i = 1362983771;
                    break;
                case 156:
                    i = -1997279540;
                    break;
                case 157:
                    i = -1517855242;
                    break;
                case 158:
                    i = -829717033;
                    break;
                case 159:
                    i = 1297792213;
                    break;
                case 160:
                    i = -1051344993;
                    break;
                case 161:
                    i = -1241935783;
                    break;
                case 162:
                    i = 1931638126;
                    break;
                case 163:
                    i = 617529825;
                    break;
                case 164:
                    i = 12000211;
                    break;
                case 165:
                    i = -506553523;
                    break;
                case 166:
                    i = -1190157059;
                    break;
                case 167:
                    i = 1165027470;
                    break;
                case 168:
                    i = 1427775783;
                    break;
                case 169:
                    i = -566270621;
                    break;
                case 170:
                    i = 1748478101;
                    break;
                case 171:
                    i = 1170377479;
                    break;
                case 172:
                    i = -653150364;
                    break;
                case 173:
                    i = 1023094142;
                    break;
                case 174:
                    i = 322867049;
                    break;
                case 175:
                    i = 2014663983;
                    break;
                case 176:
                    i = 1807783373;
                    break;
                case 177:
                    i = -37220774;
                    break;
                case 178:
                    i = -1491680548;
                    break;
                case 179:
                    i = 769095261;
                    break;
                case 180:
                    i = -457243245;
                    break;
                case 181:
                    i = -766526664;
                    break;
                case 182:
                    i = 1731874899;
                    break;
                case 183:
                    i = -2122429344;
                    break;
                case 184:
                    i = -633971160;
                    break;
                case 185:
                    i = 1096102409;
                    break;
                case 186:
                    i = 320820625;
                    break;
                case 187:
                    i = 335366569;
                    break;
                case 188:
                    i = 1995272655;
                    break;
                case 189:
                    i = 556225343;
                    break;
                case 190:
                    i = -1755427779;
                    break;
                case 191:
                    i = -1421854846;
                    break;
                case 192:
                    i = -403601747;
                    break;
                case 193:
                    i = -168847715;
                    break;
                case 194:
                    i = 587958167;
                    break;
                case 195:
                    i = 385691782;
                    break;
                case 196:
                    i = -1170501680;
                    break;
                case 197:
                    i = -1900326927;
                    break;
                case 198:
                    i = 506665543;
                    break;
                case 199:
                    i = -777794931;
                    break;
                case 200:
                    i = 1080667132;
                    break;
                case 201:
                    i = 1729180042;
                    break;
                case 202:
                    i = 1400435532;
                    break;
                case 203:
                    i = -244031650;
                    break;
                case 204:
                    i = 866202371;
                    break;
                case 205:
                    i = 1909199286;
                    break;
                case 206:
                    i = -1965757430;
                    break;
                case 207:
                    i = -1289518112;
                    break;
                case 208:
                    i = 690870443;
                    break;
                case 209:
                    i = -804320347;
                    break;
                case 210:
                    i = -528672810;
                    break;
                case 211:
                    i = 286977328;
                    break;
                case 212:
                    i = -592014079;
                    break;
                case 213:
                    i = -743010803;
                    break;
                case 214:
                    i = -1081178319;
                    break;
                case 215:
                    i = -374703036;
                    break;
                case 216:
                    i = 1831434214;
                    break;
                case 217:
                    i = 2062349091;
                    break;
                case 218:
                    i = -1507370374;
                    break;
                case 219:
                    i = 1888556163;
                    break;
                case 220:
                    i = 2097907311;
                    break;
                case 221:
                    i = 968927163;
                    break;
                case 222:
                    i = -1364537880;
                    break;
                case 223:
                    i = 1718519446;
                    break;
                case 224:
                    i = 770328939;
                    break;
                case 225:
                    i = -2113601044;
                    break;
                case 226:
                    i = 1645384985;
                    break;
                case 227:
                    i = -2144554690;
                    break;
                case 228:
                    i = 1853928001;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1733929281;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 264164028;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -897607579;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1408856980;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 757917204;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -228049726;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1082057138;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -992675605;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 196191973;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -840005334;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1600557316;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1483104777;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1908207225;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1728641037;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1721456314;
                    break;
                case 244:
                    i = -455554022;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 132611567;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1108477320;
                    break;
                case 247:
                    i = -999473300;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1283711619;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -733110087;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1153484777;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1557369384;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -201741307;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1961673516;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -2134832212;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1637235233;
                    break;
                default:
                    i = 1933521701;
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
            Object[] objArr = new Object[8];
            d = objArr;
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

    public static a.a.a.b.c.c.b h(int size, String font, int style) {
        return new t(i(font, style, size), size);
    }

    public static a.a.a.b.c.c.b g(int size, String font, int style, String alternate) {
        return new C0184g(i(font, style, size), i(alternate, style, size), size);
    }

    private static Font i(String font, int style, int size) {
        File file = new File((String) j((char) (-243007487)));
        try {
            for (File file2 : file.listFiles()) {
                if (file2.getName().replace((String) j((char) 700383234), (String) j((char) 163053571)).replace((String) j((char) (-496697340)), (String) j((char) (-1663434749))).replace((String) j((char) (-2004942843)), (String) j((char) (-1096482813))).equalsIgnoreCase(font)) {
                    try {
                        return Font.createFont(0, file2).deriveFont(style, size);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            for (File file3 : file.listFiles()) {
                if (file3.getName().startsWith(font)) {
                    try {
                        return Font.createFont(0, file3).deriveFont(style, size);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Exception e3) {
        }
        return new Font((String) null, style, size);
    }

    public static a.a.a.b.c.c.b f(float size, String name, int style) throws IOException, FontFormatException {
        ClassLoader classLoader = l.class.getClassLoader();
        InputStream resourceAsStream = classLoader.getResourceAsStream("assets/mx/font/" + name + ".ttf");
        InputStream inputStream = (InputStream) Objects.requireNonNull(resourceAsStream != null ? resourceAsStream : classLoader.getResourceAsStream((String) j((char) 635764736)));
        try {
            s sVar = new s(Font.createFont(0, inputStream).deriveFont(style, size), size);
            if (inputStream != null) {
                inputStream.close();
            }
            return sVar;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void c() {
        try {
            if (f189a != null) {
                f189a.close();
            }
            if (b != null) {
                b.close();
            }
            if (c != null) {
                c.close();
            }
            f189a = f(8.0f, (String) j((char) (-815661050)), 0);
            b = f(6.0f, (String) j((char) 41156614), 0);
            c = e(8.0f, (String) j((char) (-194969593)), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean a() {
        return L.RN != null && L.RN.bb();
    }

    public static a.a.a.b.c.c.b d(float size, String font, int style, String alternate) throws IOException, FontFormatException {
        ClassLoader classLoader = l.class.getClassLoader();
        InputStream resourceAsStream = classLoader.getResourceAsStream("assets/mx/font" + font + ".ttf");
        InputStream inputStream = (InputStream) Objects.requireNonNull(resourceAsStream != null ? resourceAsStream : classLoader.getResourceAsStream((String) j((char) 488177664)));
        try {
            C0185h c0185h = new C0185h(Font.createFont(0, inputStream).deriveFont(style, size), i(alternate, style, (int) size), size);
            if (inputStream != null) {
                inputStream.close();
            }
            return c0185h;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static boolean b() {
        return L.RN == null || L.RN.aZ.u();
    }

    private static Object j(char c2) {
        return ((Object[]) d)[c2];
    }
}
