package a.a.a.b.a.b.a;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/a/a.class */
public final class a {
    public static final a az;
    public static final a aA;
    public static final a ay;
    public static final a ax;
    private static final /* synthetic */ a[] aB;
    static Object aC;

    private a(String str, int i) {
        super(str, i);
    }

    private static /* synthetic */ a[] v() {
        return new a[]{ax, ay, az, aA};
    }

    public static a valueOf(String name) {
        return (a) Enum.valueOf(a.class, name);
    }

    public static a[] values() {
        return (a[]) aB.clone();
    }

    static {
        int i;
        byte[] bytes = "Ý\r¸\u0090*¤\u009d%7\u0087ñ¢îXE\u009bø?\u0005J¾úË\u009eâÀîäIïm@®@W\"\u001d\u0002âBøuÉoÇØ²©\rË{\u0084¨\u000eyõm\u001fê\u008fù0ð\u008a".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0097L\u0012S\u0017\u008e\u0005\u008c".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1992799698;
                    break;
                case 1:
                    i = 371160300;
                    break;
                case 2:
                    i = -665746703;
                    break;
                case 3:
                    i = 574449585;
                    break;
                case 4:
                    i = -1931688711;
                    break;
                case 5:
                    i = -1078510606;
                    break;
                case 6:
                    i = -1847986817;
                    break;
                case 7:
                    i = -1156346878;
                    break;
                case 8:
                    i = 1565538526;
                    break;
                case 9:
                    i = 2131861832;
                    break;
                case 10:
                    i = 1847513389;
                    break;
                case 11:
                    i = 1152669952;
                    break;
                case 12:
                    i = 2079977710;
                    break;
                case 13:
                    i = -575289896;
                    break;
                case 14:
                    i = -1003946704;
                    break;
                case 15:
                    i = -1910725301;
                    break;
                case 16:
                    i = -1227178487;
                    break;
                case 17:
                    i = 1688090682;
                    break;
                case 18:
                    i = 2043996001;
                    break;
                case 19:
                    i = -1847041125;
                    break;
                case 20:
                    i = -1940753521;
                    break;
                case 21:
                    i = -444296604;
                    break;
                case 22:
                    i = -1375049434;
                    break;
                case 23:
                    i = -311584194;
                    break;
                case 24:
                    i = 1486506490;
                    break;
                case 25:
                    i = -1037450011;
                    break;
                case 26:
                    i = -778499180;
                    break;
                case 27:
                    i = 474846021;
                    break;
                case 28:
                    i = -1476054948;
                    break;
                case 29:
                    i = -564629836;
                    break;
                case 30:
                    i = -1476412904;
                    break;
                case 31:
                    i = 907976699;
                    break;
                case 32:
                    i = -1281639859;
                    break;
                case 33:
                    i = -612524607;
                    break;
                case 34:
                    i = -734700132;
                    break;
                case 35:
                    i = 1931604079;
                    break;
                case 36:
                    i = -1430145788;
                    break;
                case 37:
                    i = -376982728;
                    break;
                case 38:
                    i = -151392509;
                    break;
                case 39:
                    i = -534874341;
                    break;
                case 40:
                    i = -621827373;
                    break;
                case 41:
                    i = 1468162456;
                    break;
                case 42:
                    i = 1116601821;
                    break;
                case 43:
                    i = -776815770;
                    break;
                case 44:
                    i = 1449842071;
                    break;
                case 45:
                    i = -899551505;
                    break;
                case 46:
                    i = 757641593;
                    break;
                case 47:
                    i = -1845683390;
                    break;
                case 48:
                    i = -2138420842;
                    break;
                case 49:
                    i = -1193328955;
                    break;
                case 50:
                    i = 1717749467;
                    break;
                case 51:
                    i = -1046807578;
                    break;
                case 52:
                    i = -104836041;
                    break;
                case 53:
                    i = 1399409762;
                    break;
                case 54:
                    i = -699460081;
                    break;
                case 55:
                    i = 469021251;
                    break;
                case 56:
                    i = 596334473;
                    break;
                case 57:
                    i = 508038358;
                    break;
                case 58:
                    i = -1923116021;
                    break;
                case 59:
                    i = -137011686;
                    break;
                case 60:
                    i = -1126062508;
                    break;
                case 61:
                    i = 894952508;
                    break;
                case 62:
                    i = -1530925763;
                    break;
                case 63:
                    i = -2052401657;
                    break;
                case 64:
                    i = -1897912708;
                    break;
                case 65:
                    i = -477873364;
                    break;
                case 66:
                    i = -37938251;
                    break;
                case 67:
                    i = -1782880495;
                    break;
                case 68:
                    i = 1874573799;
                    break;
                case 69:
                    i = 261801408;
                    break;
                case 70:
                    i = 375628903;
                    break;
                case 71:
                    i = -1889261401;
                    break;
                case 72:
                    i = -210653283;
                    break;
                case 73:
                    i = 326666702;
                    break;
                case 74:
                    i = 804542393;
                    break;
                case 75:
                    i = 1078717697;
                    break;
                case 76:
                    i = 1723060948;
                    break;
                case 77:
                    i = 757913219;
                    break;
                case 78:
                    i = 1399437219;
                    break;
                case 79:
                    i = -1532739640;
                    break;
                case 80:
                    i = 1565571482;
                    break;
                case 81:
                    i = -1698852985;
                    break;
                case 82:
                    i = 1195801101;
                    break;
                case 83:
                    i = -1319967356;
                    break;
                case 84:
                    i = 1780579475;
                    break;
                case 85:
                    i = 201035964;
                    break;
                case 86:
                    i = -628642282;
                    break;
                case 87:
                    i = 1131664362;
                    break;
                case 88:
                    i = -7207085;
                    break;
                case 89:
                    i = -779281868;
                    break;
                case 90:
                    i = 2031844870;
                    break;
                case 91:
                    i = 2135722049;
                    break;
                case 92:
                    i = -43417127;
                    break;
                case 93:
                    i = -1472235210;
                    break;
                case 94:
                    i = 1760014105;
                    break;
                case 95:
                    i = 1221020766;
                    break;
                case 96:
                    i = -691231431;
                    break;
                case 97:
                    i = 1125145055;
                    break;
                case 98:
                    i = 1366898614;
                    break;
                case 99:
                    i = -635585345;
                    break;
                case 100:
                    i = 1254881354;
                    break;
                case 101:
                    i = -2005762729;
                    break;
                case 102:
                    i = 1848156102;
                    break;
                case 103:
                    i = 1740609463;
                    break;
                case 104:
                    i = 1852585505;
                    break;
                case 105:
                    i = -1890004407;
                    break;
                case 106:
                    i = -1995112489;
                    break;
                case 107:
                    i = -470035622;
                    break;
                case 108:
                    i = -784899359;
                    break;
                case 109:
                    i = -1311897568;
                    break;
                case 110:
                    i = 1192350592;
                    break;
                case 111:
                    i = 1321159021;
                    break;
                case 112:
                    i = 692673424;
                    break;
                case 113:
                    i = -460443508;
                    break;
                case 114:
                    i = 1874980416;
                    break;
                case 115:
                    i = 522034256;
                    break;
                case 116:
                    i = -1984768399;
                    break;
                case 117:
                    i = 8062160;
                    break;
                case 118:
                    i = 1809600176;
                    break;
                case 119:
                    i = -1567745292;
                    break;
                case 120:
                    i = 1245325536;
                    break;
                case 121:
                    i = -753213193;
                    break;
                case 122:
                    i = -1002594453;
                    break;
                case 123:
                    i = 571457732;
                    break;
                case 124:
                    i = -1708048683;
                    break;
                case 125:
                    i = -639790747;
                    break;
                case 126:
                    i = -1187801770;
                    break;
                case 127:
                    i = 84191081;
                    break;
                case 128:
                    i = 495757179;
                    break;
                case 129:
                    i = 803304564;
                    break;
                case 130:
                    i = 815631922;
                    break;
                case 131:
                    i = 1707503782;
                    break;
                case 132:
                    i = -740319209;
                    break;
                case 133:
                    i = -760832948;
                    break;
                case 134:
                    i = -45085251;
                    break;
                case 135:
                    i = -772109144;
                    break;
                case 136:
                    i = 278752941;
                    break;
                case 137:
                    i = 1321526985;
                    break;
                case 138:
                    i = -1998651813;
                    break;
                case 139:
                    i = -1983486642;
                    break;
                case 140:
                    i = 725648158;
                    break;
                case 141:
                    i = -1382726783;
                    break;
                case 142:
                    i = -53679376;
                    break;
                case 143:
                    i = 443599586;
                    break;
                case 144:
                    i = 956056123;
                    break;
                case 145:
                    i = 520985391;
                    break;
                case 146:
                    i = 1465610473;
                    break;
                case 147:
                    i = -604033955;
                    break;
                case 148:
                    i = 279335403;
                    break;
                case 149:
                    i = 185730067;
                    break;
                case 150:
                    i = 891008517;
                    break;
                case 151:
                    i = -1422754563;
                    break;
                case 152:
                    i = -925839958;
                    break;
                case 153:
                    i = -1703591137;
                    break;
                case 154:
                    i = 958639684;
                    break;
                case 155:
                    i = 1261487882;
                    break;
                case 156:
                    i = 266263491;
                    break;
                case 157:
                    i = 1024312062;
                    break;
                case 158:
                    i = -1128834804;
                    break;
                case 159:
                    i = -1721377174;
                    break;
                case 160:
                    i = 846291235;
                    break;
                case 161:
                    i = -2031910642;
                    break;
                case 162:
                    i = 176382330;
                    break;
                case 163:
                    i = 737582226;
                    break;
                case 164:
                    i = 1713496675;
                    break;
                case 165:
                    i = -171009952;
                    break;
                case 166:
                    i = -1015496785;
                    break;
                case 167:
                    i = -456678107;
                    break;
                case 168:
                    i = 1230884116;
                    break;
                case 169:
                    i = -1037736525;
                    break;
                case 170:
                    i = -366002893;
                    break;
                case 171:
                    i = 1641131810;
                    break;
                case 172:
                    i = 1301591779;
                    break;
                case 173:
                    i = -208373897;
                    break;
                case 174:
                    i = 1605306640;
                    break;
                case 175:
                    i = 1015718737;
                    break;
                case 176:
                    i = -2096085796;
                    break;
                case 177:
                    i = 774486971;
                    break;
                case 178:
                    i = -1478511319;
                    break;
                case 179:
                    i = -1899219317;
                    break;
                case 180:
                    i = -1779114115;
                    break;
                case 181:
                    i = 1581227893;
                    break;
                case 182:
                    i = -2032318179;
                    break;
                case 183:
                    i = -652885807;
                    break;
                case 184:
                    i = -1772728927;
                    break;
                case 185:
                    i = -611574735;
                    break;
                case 186:
                    i = 1230653624;
                    break;
                case 187:
                    i = -443517715;
                    break;
                case 188:
                    i = -1036264054;
                    break;
                case 189:
                    i = 1197661135;
                    break;
                case 190:
                    i = 1262475097;
                    break;
                case 191:
                    i = -1441120513;
                    break;
                case 192:
                    i = 472107635;
                    break;
                case 193:
                    i = 1064887455;
                    break;
                case 194:
                    i = -282372309;
                    break;
                case 195:
                    i = 453831053;
                    break;
                case 196:
                    i = 1263399629;
                    break;
                case 197:
                    i = -1603560907;
                    break;
                case 198:
                    i = -1183109685;
                    break;
                case 199:
                    i = -843295855;
                    break;
                case 200:
                    i = -2129523058;
                    break;
                case 201:
                    i = 422831237;
                    break;
                case 202:
                    i = -2003661968;
                    break;
                case 203:
                    i = -1107308042;
                    break;
                case 204:
                    i = -670695010;
                    break;
                case 205:
                    i = 97111193;
                    break;
                case 206:
                    i = -65642776;
                    break;
                case 207:
                    i = 1657277346;
                    break;
                case 208:
                    i = -1963131816;
                    break;
                case 209:
                    i = 718008565;
                    break;
                case 210:
                    i = 1952699900;
                    break;
                case 211:
                    i = -335286357;
                    break;
                case 212:
                    i = 858814402;
                    break;
                case 213:
                    i = -247359608;
                    break;
                case 214:
                    i = -1130164075;
                    break;
                case 215:
                    i = 1294762276;
                    break;
                case 216:
                    i = -227523489;
                    break;
                case 217:
                    i = 264583788;
                    break;
                case 218:
                    i = 1658777504;
                    break;
                case 219:
                    i = -185028434;
                    break;
                case 220:
                    i = -2008593544;
                    break;
                case 221:
                    i = 1087429138;
                    break;
                case 222:
                    i = 347410622;
                    break;
                case 223:
                    i = 1899456740;
                    break;
                case 224:
                    i = 332832853;
                    break;
                case 225:
                    i = 1271167622;
                    break;
                case 226:
                    i = -1967163627;
                    break;
                case 227:
                    i = -18901185;
                    break;
                case 228:
                    i = -134149818;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -2100133972;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1022660188;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1061870671;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -2002965286;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 579136248;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1979212891;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 629734954;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -435884670;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 592026414;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1014153815;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 654805842;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1933784845;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -375189134;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 424102526;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -492167220;
                    break;
                case 244:
                    i = 2035684423;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1769891015;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -621037816;
                    break;
                case 247:
                    i = -1373294553;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1901826332;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1275485800;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 241304942;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1003062862;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1454919050;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 811005114;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 561785546;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1953713960;
                    break;
                default:
                    i = 24666859;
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
            Object[] objArr = new Object[4];
            aC = objArr;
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
        ax = new a((String) w((char) (-1416429568)), 0);
        ay = new a((String) w((char) (-835649535)), 1);
        az = new a((String) w((char) (-1464729598)), 2);
        aA = new a((String) w((char) (-891092989)), 3);
        aB = v();
    }

    private static Object w(char c) {
        return ((Object[]) aC)[c];
    }
}
