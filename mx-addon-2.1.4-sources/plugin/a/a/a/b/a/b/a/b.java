package a.a.a.b.a.b.a;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/a/b.class */
public final class b {
    public static final b dF;
    public static final b dG;
    public static final b dE;
    public static final b dD;
    private static final /* synthetic */ b[] dH;
    static Object dI;

    private b(String str, int i) {
        super(str, i);
    }

    private static /* synthetic */ b[] N() {
        return new b[]{dD, dE, dF, dG};
    }

    public static b valueOf(String name) {
        return (b) Enum.valueOf(b.class, name);
    }

    public static b[] values() {
        return (b[]) dH.clone();
    }

    static {
        int i;
        byte[] bytes = "dÇ\u009b/\u0010Ç=Í\u0006\u008bIÎ*.Í\u008f£8a\u0012µè\u007fö3ÿ\u0096\u0005lº\u0002ÖÎ\u008dFÚ\u001dA¨Þü¼e\u008c«¿î\u001bv'¸îC\u0005ê\u0095ÿ/À¤\u008b\"\u0006S".getBytes("ISO_8859_1");
        byte[] bytes2 = "ÜU+\u008aIu¦·".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1815629400;
                    break;
                case 1:
                    i = -1414223344;
                    break;
                case 2:
                    i = 1137560907;
                    break;
                case 3:
                    i = -1994838866;
                    break;
                case 4:
                    i = -1829916473;
                    break;
                case 5:
                    i = 1699191677;
                    break;
                case 6:
                    i = 918206604;
                    break;
                case 7:
                    i = -608892624;
                    break;
                case 8:
                    i = -383315558;
                    break;
                case 9:
                    i = -1408042396;
                    break;
                case 10:
                    i = -22003960;
                    break;
                case 11:
                    i = 2018146725;
                    break;
                case 12:
                    i = 554024530;
                    break;
                case 13:
                    i = -2119343648;
                    break;
                case 14:
                    i = 1032453446;
                    break;
                case 15:
                    i = -1302141291;
                    break;
                case 16:
                    i = 1589421435;
                    break;
                case 17:
                    i = -674211151;
                    break;
                case 18:
                    i = -1691444670;
                    break;
                case 19:
                    i = 2099113409;
                    break;
                case 20:
                    i = -265108423;
                    break;
                case 21:
                    i = 59986911;
                    break;
                case 22:
                    i = 1366334429;
                    break;
                case 23:
                    i = 1133976777;
                    break;
                case 24:
                    i = -439467870;
                    break;
                case 25:
                    i = -872083660;
                    break;
                case 26:
                    i = 1400807450;
                    break;
                case 27:
                    i = 597575018;
                    break;
                case 28:
                    i = -1420995443;
                    break;
                case 29:
                    i = -1098014880;
                    break;
                case 30:
                    i = 1577421956;
                    break;
                case 31:
                    i = 353149033;
                    break;
                case 32:
                    i = 486365596;
                    break;
                case 33:
                    i = -409980723;
                    break;
                case 34:
                    i = -1907660834;
                    break;
                case 35:
                    i = -1510987663;
                    break;
                case 36:
                    i = 1207841188;
                    break;
                case 37:
                    i = -1385867779;
                    break;
                case 38:
                    i = -172886655;
                    break;
                case 39:
                    i = -1184241340;
                    break;
                case 40:
                    i = -700265480;
                    break;
                case 41:
                    i = -63204525;
                    break;
                case 42:
                    i = -662943115;
                    break;
                case 43:
                    i = 1806909671;
                    break;
                case 44:
                    i = -286942961;
                    break;
                case 45:
                    i = -336248575;
                    break;
                case 46:
                    i = 1117970476;
                    break;
                case 47:
                    i = 1552492759;
                    break;
                case 48:
                    i = 192029752;
                    break;
                case 49:
                    i = -1695015413;
                    break;
                case 50:
                    i = -2143948940;
                    break;
                case 51:
                    i = 427565926;
                    break;
                case 52:
                    i = 1228086403;
                    break;
                case 53:
                    i = -1017897571;
                    break;
                case 54:
                    i = -125432793;
                    break;
                case 55:
                    i = -694787950;
                    break;
                case 56:
                    i = 346458507;
                    break;
                case 57:
                    i = 132929268;
                    break;
                case 58:
                    i = 1481071454;
                    break;
                case 59:
                    i = -1397681404;
                    break;
                case 60:
                    i = -1691351777;
                    break;
                case 61:
                    i = -1499066733;
                    break;
                case 62:
                    i = -815544656;
                    break;
                case 63:
                    i = -51558891;
                    break;
                case 64:
                    i = 1044062231;
                    break;
                case 65:
                    i = 5196521;
                    break;
                case 66:
                    i = 527767219;
                    break;
                case 67:
                    i = -1621917785;
                    break;
                case 68:
                    i = -1048685878;
                    break;
                case 69:
                    i = -1339068324;
                    break;
                case 70:
                    i = 136828935;
                    break;
                case 71:
                    i = 450951316;
                    break;
                case 72:
                    i = 774969890;
                    break;
                case 73:
                    i = 21612623;
                    break;
                case 74:
                    i = 1129604314;
                    break;
                case 75:
                    i = 914384820;
                    break;
                case 76:
                    i = 1561214342;
                    break;
                case 77:
                    i = -947717191;
                    break;
                case 78:
                    i = 1001096417;
                    break;
                case 79:
                    i = -673744471;
                    break;
                case 80:
                    i = -484099785;
                    break;
                case 81:
                    i = -1403526504;
                    break;
                case 82:
                    i = 984121386;
                    break;
                case 83:
                    i = -307134065;
                    break;
                case 84:
                    i = 940332347;
                    break;
                case 85:
                    i = 451226702;
                    break;
                case 86:
                    i = 1028821073;
                    break;
                case 87:
                    i = 1398998994;
                    break;
                case 88:
                    i = 2033646069;
                    break;
                case 89:
                    i = 988071612;
                    break;
                case 90:
                    i = 2138307388;
                    break;
                case 91:
                    i = 1745433605;
                    break;
                case 92:
                    i = 877274598;
                    break;
                case 93:
                    i = -12647498;
                    break;
                case 94:
                    i = 713909840;
                    break;
                case 95:
                    i = -347914431;
                    break;
                case 96:
                    i = 1266891523;
                    break;
                case 97:
                    i = -1340414583;
                    break;
                case 98:
                    i = 1160780271;
                    break;
                case 99:
                    i = 1882416747;
                    break;
                case 100:
                    i = -505188790;
                    break;
                case 101:
                    i = -1690691960;
                    break;
                case 102:
                    i = -657310529;
                    break;
                case 103:
                    i = -227013330;
                    break;
                case 104:
                    i = 2064943717;
                    break;
                case 105:
                    i = -1658689091;
                    break;
                case 106:
                    i = 1675381741;
                    break;
                case 107:
                    i = 1453658529;
                    break;
                case 108:
                    i = 857861972;
                    break;
                case 109:
                    i = -77599447;
                    break;
                case 110:
                    i = -1277209678;
                    break;
                case 111:
                    i = -1680839351;
                    break;
                case 112:
                    i = 1584064696;
                    break;
                case 113:
                    i = -649594333;
                    break;
                case 114:
                    i = -1797804564;
                    break;
                case 115:
                    i = 1833219033;
                    break;
                case 116:
                    i = -1595818538;
                    break;
                case 117:
                    i = 1314304251;
                    break;
                case 118:
                    i = -967293915;
                    break;
                case 119:
                    i = 2107573288;
                    break;
                case 120:
                    i = -553832936;
                    break;
                case 121:
                    i = -2067408786;
                    break;
                case 122:
                    i = 179741274;
                    break;
                case 123:
                    i = 1992656371;
                    break;
                case 124:
                    i = 2029529984;
                    break;
                case 125:
                    i = 294987274;
                    break;
                case 126:
                    i = 386947364;
                    break;
                case 127:
                    i = 1602124406;
                    break;
                case 128:
                    i = 1414922298;
                    break;
                case 129:
                    i = 170474950;
                    break;
                case 130:
                    i = -1585024443;
                    break;
                case 131:
                    i = -1623226939;
                    break;
                case 132:
                    i = -27310346;
                    break;
                case 133:
                    i = -400030878;
                    break;
                case 134:
                    i = -1114374280;
                    break;
                case 135:
                    i = 1984934733;
                    break;
                case 136:
                    i = -22131512;
                    break;
                case 137:
                    i = -1752295331;
                    break;
                case 138:
                    i = 1630602117;
                    break;
                case 139:
                    i = -87141218;
                    break;
                case 140:
                    i = 2032654489;
                    break;
                case 141:
                    i = -1369273865;
                    break;
                case 142:
                    i = 281230952;
                    break;
                case 143:
                    i = -841232677;
                    break;
                case 144:
                    i = -584623748;
                    break;
                case 145:
                    i = -1238691726;
                    break;
                case 146:
                    i = -806184120;
                    break;
                case 147:
                    i = -1774133622;
                    break;
                case 148:
                    i = 1383335381;
                    break;
                case 149:
                    i = 513045006;
                    break;
                case 150:
                    i = 445597636;
                    break;
                case 151:
                    i = 1657010892;
                    break;
                case 152:
                    i = 1040607856;
                    break;
                case 153:
                    i = 1005050759;
                    break;
                case 154:
                    i = -1626098177;
                    break;
                case 155:
                    i = -584854528;
                    break;
                case 156:
                    i = -553880882;
                    break;
                case 157:
                    i = 69153967;
                    break;
                case 158:
                    i = 204280272;
                    break;
                case 159:
                    i = 1521031200;
                    break;
                case 160:
                    i = 294906487;
                    break;
                case 161:
                    i = -805836929;
                    break;
                case 162:
                    i = -1873221718;
                    break;
                case 163:
                    i = 2008086613;
                    break;
                case 164:
                    i = -1998455566;
                    break;
                case 165:
                    i = -1954248306;
                    break;
                case 166:
                    i = -967899684;
                    break;
                case 167:
                    i = -608884698;
                    break;
                case 168:
                    i = -1166003056;
                    break;
                case 169:
                    i = -1598861589;
                    break;
                case 170:
                    i = 249222330;
                    break;
                case 171:
                    i = -898811620;
                    break;
                case 172:
                    i = -1613888495;
                    break;
                case 173:
                    i = -1219996205;
                    break;
                case 174:
                    i = -1455965864;
                    break;
                case 175:
                    i = 1072732132;
                    break;
                case 176:
                    i = -789586880;
                    break;
                case 177:
                    i = -1238884638;
                    break;
                case 178:
                    i = -633851226;
                    break;
                case 179:
                    i = -260073709;
                    break;
                case 180:
                    i = 883114839;
                    break;
                case 181:
                    i = 1656737075;
                    break;
                case 182:
                    i = -927481770;
                    break;
                case 183:
                    i = -1005763489;
                    break;
                case 184:
                    i = 261198819;
                    break;
                case 185:
                    i = -2111967247;
                    break;
                case 186:
                    i = 1330896600;
                    break;
                case 187:
                    i = 1628104424;
                    break;
                case 188:
                    i = 205600575;
                    break;
                case 189:
                    i = -2060977107;
                    break;
                case 190:
                    i = 1349026997;
                    break;
                case 191:
                    i = 1553035105;
                    break;
                case 192:
                    i = 1818204478;
                    break;
                case 193:
                    i = -343554070;
                    break;
                case 194:
                    i = 1309737940;
                    break;
                case 195:
                    i = 1863602787;
                    break;
                case 196:
                    i = -484698036;
                    break;
                case 197:
                    i = -1734505423;
                    break;
                case 198:
                    i = 1555444683;
                    break;
                case 199:
                    i = 260858555;
                    break;
                case 200:
                    i = 820951451;
                    break;
                case 201:
                    i = 412112543;
                    break;
                case 202:
                    i = 2009024675;
                    break;
                case 203:
                    i = 2059451774;
                    break;
                case 204:
                    i = -240426089;
                    break;
                case 205:
                    i = 567274134;
                    break;
                case 206:
                    i = -846546126;
                    break;
                case 207:
                    i = 205453228;
                    break;
                case 208:
                    i = -1066606823;
                    break;
                case 209:
                    i = -1478199522;
                    break;
                case 210:
                    i = -2044125456;
                    break;
                case 211:
                    i = -101520687;
                    break;
                case 212:
                    i = -537857854;
                    break;
                case 213:
                    i = 1451863579;
                    break;
                case 214:
                    i = -1616128209;
                    break;
                case 215:
                    i = -1117655187;
                    break;
                case 216:
                    i = -1682885715;
                    break;
                case 217:
                    i = -558888337;
                    break;
                case 218:
                    i = -948565437;
                    break;
                case 219:
                    i = 1972662967;
                    break;
                case 220:
                    i = 479895230;
                    break;
                case 221:
                    i = -899128896;
                    break;
                case 222:
                    i = 706620418;
                    break;
                case 223:
                    i = 1039403542;
                    break;
                case 224:
                    i = 503303733;
                    break;
                case 225:
                    i = -1903355540;
                    break;
                case 226:
                    i = 1599280124;
                    break;
                case 227:
                    i = 940807442;
                    break;
                case 228:
                    i = -629111242;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -631405223;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 891254223;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -340130489;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1600321731;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 460672781;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -904712439;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1327508460;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -847131892;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1221785094;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1082769451;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1306154087;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1547962246;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 389922554;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1119473538;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 2146391069;
                    break;
                case 244:
                    i = 503442414;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 495753982;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 2008135929;
                    break;
                case 247:
                    i = 691976819;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1074955887;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1565849259;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 421620089;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1281940675;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -259478495;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1705074011;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1055783195;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1738909600;
                    break;
                default:
                    i = -389975422;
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
            dI = objArr;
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
        dD = new b((String) O((char) (-1172242432)), 0);
        dE = new b((String) O((char) 1521287169), 1);
        dF = new b((String) O((char) 624558082), 2);
        dG = new b((String) O((char) 1311375363), 3);
        dH = N();
    }

    private static Object O(char c) {
        return ((Object[]) dI)[c];
    }
}
