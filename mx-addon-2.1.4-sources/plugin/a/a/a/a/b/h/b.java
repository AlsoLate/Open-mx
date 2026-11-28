package a.a.a.a.b.h;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/h/b.class */
public final class b {
    public static final b et;
    private static final /* synthetic */ b[] eu;
    public static final b es;
    static Object ev;

    private b(String str, int i) {
        super(str, i);
    }

    private static /* synthetic */ b[] V() {
        return new b[]{es, et};
    }

    public static b valueOf(String name) {
        return (b) Enum.valueOf(b.class, name);
    }

    public static b[] values() {
        return (b[]) eu.clone();
    }

    static {
        int i;
        byte[] bytes = "õg©«*W¬R\u0003Ò\u0095äzN\"\u001cMI\u0092\u001du¤)9\u0016üÛ¢¢b\u0089YÛbU¶&H2:\u001e\u008cN¸a\u0096©\u001f".getBytes("ISO_8859_1");
        byte[] bytes2 = "ãï\u007fi\u001d\u00adCÃ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1935071847;
                    break;
                case 1:
                    i = -643017184;
                    break;
                case 2:
                    i = -1538687354;
                    break;
                case 3:
                    i = -1400408084;
                    break;
                case 4:
                    i = -1346270392;
                    break;
                case 5:
                    i = 384545892;
                    break;
                case 6:
                    i = -220836437;
                    break;
                case 7:
                    i = 628196494;
                    break;
                case 8:
                    i = 69008803;
                    break;
                case 9:
                    i = 1121953375;
                    break;
                case 10:
                    i = 2030804320;
                    break;
                case 11:
                    i = -1247173913;
                    break;
                case 12:
                    i = 660950353;
                    break;
                case 13:
                    i = -2101202962;
                    break;
                case 14:
                    i = 558401769;
                    break;
                case 15:
                    i = 626443135;
                    break;
                case 16:
                    i = 532019076;
                    break;
                case 17:
                    i = -886400401;
                    break;
                case 18:
                    i = 1276355544;
                    break;
                case 19:
                    i = -1257146906;
                    break;
                case 20:
                    i = 2010300626;
                    break;
                case 21:
                    i = -1316114365;
                    break;
                case 22:
                    i = -231946034;
                    break;
                case 23:
                    i = 453502003;
                    break;
                case 24:
                    i = -1451064407;
                    break;
                case 25:
                    i = 830083847;
                    break;
                case 26:
                    i = 1528339701;
                    break;
                case 27:
                    i = 701237337;
                    break;
                case 28:
                    i = -1480981892;
                    break;
                case 29:
                    i = -964370090;
                    break;
                case 30:
                    i = 946944465;
                    break;
                case 31:
                    i = -296301900;
                    break;
                case 32:
                    i = 1757690029;
                    break;
                case 33:
                    i = 343476642;
                    break;
                case 34:
                    i = 1596491826;
                    break;
                case 35:
                    i = 439557915;
                    break;
                case 36:
                    i = 561570413;
                    break;
                case 37:
                    i = 1939731095;
                    break;
                case 38:
                    i = -442622107;
                    break;
                case 39:
                    i = -1133485110;
                    break;
                case 40:
                    i = 375989776;
                    break;
                case 41:
                    i = 756044738;
                    break;
                case 42:
                    i = 422820293;
                    break;
                case 43:
                    i = 1076587846;
                    break;
                case 44:
                    i = 972399049;
                    break;
                case 45:
                    i = 1030909219;
                    break;
                case 46:
                    i = -718758215;
                    break;
                case 47:
                    i = -965595676;
                    break;
                case 48:
                    i = 1841314960;
                    break;
                case 49:
                    i = -1327039268;
                    break;
                case 50:
                    i = 674596069;
                    break;
                case 51:
                    i = -1556228371;
                    break;
                case 52:
                    i = 236946838;
                    break;
                case 53:
                    i = 1553764881;
                    break;
                case 54:
                    i = -1679306553;
                    break;
                case 55:
                    i = -1233401439;
                    break;
                case 56:
                    i = 1180730836;
                    break;
                case 57:
                    i = 107294511;
                    break;
                case 58:
                    i = -1588315570;
                    break;
                case 59:
                    i = -1159866509;
                    break;
                case 60:
                    i = -1744881109;
                    break;
                case 61:
                    i = 1009798336;
                    break;
                case 62:
                    i = -1079628624;
                    break;
                case 63:
                    i = 1756274026;
                    break;
                case 64:
                    i = 2093823436;
                    break;
                case 65:
                    i = -503599319;
                    break;
                case 66:
                    i = -745375104;
                    break;
                case 67:
                    i = 1802431044;
                    break;
                case 68:
                    i = 1333856033;
                    break;
                case 69:
                    i = 657568022;
                    break;
                case 70:
                    i = -2146879201;
                    break;
                case 71:
                    i = -506622189;
                    break;
                case 72:
                    i = -694124909;
                    break;
                case 73:
                    i = 1521606210;
                    break;
                case 74:
                    i = 2045497639;
                    break;
                case 75:
                    i = 819660488;
                    break;
                case 76:
                    i = 1180880645;
                    break;
                case 77:
                    i = 1361776127;
                    break;
                case 78:
                    i = -2025219085;
                    break;
                case 79:
                    i = -512834496;
                    break;
                case 80:
                    i = 507985505;
                    break;
                case 81:
                    i = -2109974980;
                    break;
                case 82:
                    i = 1609999565;
                    break;
                case 83:
                    i = -1848890238;
                    break;
                case 84:
                    i = 1911546587;
                    break;
                case 85:
                    i = 138709549;
                    break;
                case 86:
                    i = 1853186802;
                    break;
                case 87:
                    i = -1980664221;
                    break;
                case 88:
                    i = 1771535470;
                    break;
                case 89:
                    i = -1826745291;
                    break;
                case 90:
                    i = 644182793;
                    break;
                case 91:
                    i = -2032467938;
                    break;
                case 92:
                    i = -1066097533;
                    break;
                case 93:
                    i = -1988141592;
                    break;
                case 94:
                    i = -29968088;
                    break;
                case 95:
                    i = -324413254;
                    break;
                case 96:
                    i = -573854792;
                    break;
                case 97:
                    i = -711578684;
                    break;
                case 98:
                    i = 1711367852;
                    break;
                case 99:
                    i = -649823374;
                    break;
                case 100:
                    i = -1416365315;
                    break;
                case 101:
                    i = -1577679591;
                    break;
                case 102:
                    i = 2052641559;
                    break;
                case 103:
                    i = -453701755;
                    break;
                case 104:
                    i = 1252838660;
                    break;
                case 105:
                    i = -228846705;
                    break;
                case 106:
                    i = -386389716;
                    break;
                case 107:
                    i = -1661426860;
                    break;
                case 108:
                    i = 870879867;
                    break;
                case 109:
                    i = 38215156;
                    break;
                case 110:
                    i = 327498254;
                    break;
                case 111:
                    i = -1859703184;
                    break;
                case 112:
                    i = -1510648393;
                    break;
                case 113:
                    i = -2006155688;
                    break;
                case 114:
                    i = 328670777;
                    break;
                case 115:
                    i = -770418283;
                    break;
                case 116:
                    i = -1784942470;
                    break;
                case 117:
                    i = -343785320;
                    break;
                case 118:
                    i = -806133662;
                    break;
                case 119:
                    i = -461024463;
                    break;
                case 120:
                    i = -952702044;
                    break;
                case 121:
                    i = -2123841834;
                    break;
                case 122:
                    i = -556934673;
                    break;
                case 123:
                    i = -367511648;
                    break;
                case 124:
                    i = -1864543170;
                    break;
                case 125:
                    i = -1488293493;
                    break;
                case 126:
                    i = -654014538;
                    break;
                case 127:
                    i = 1102956061;
                    break;
                case 128:
                    i = -1009980056;
                    break;
                case 129:
                    i = -833960624;
                    break;
                case 130:
                    i = -133041762;
                    break;
                case 131:
                    i = 1701738554;
                    break;
                case 132:
                    i = -731746724;
                    break;
                case 133:
                    i = 251569735;
                    break;
                case 134:
                    i = 554039740;
                    break;
                case 135:
                    i = -913297847;
                    break;
                case 136:
                    i = -240791242;
                    break;
                case 137:
                    i = -328227792;
                    break;
                case 138:
                    i = -1283580717;
                    break;
                case 139:
                    i = -32375830;
                    break;
                case 140:
                    i = -212084099;
                    break;
                case 141:
                    i = 1075105483;
                    break;
                case 142:
                    i = -1047294646;
                    break;
                case 143:
                    i = 228055692;
                    break;
                case 144:
                    i = -420656369;
                    break;
                case 145:
                    i = -784683971;
                    break;
                case 146:
                    i = 2118557833;
                    break;
                case 147:
                    i = -597145341;
                    break;
                case 148:
                    i = 1401387839;
                    break;
                case 149:
                    i = 2114321265;
                    break;
                case 150:
                    i = 1213496600;
                    break;
                case 151:
                    i = 594153272;
                    break;
                case 152:
                    i = -1008645714;
                    break;
                case 153:
                    i = -1596779891;
                    break;
                case 154:
                    i = 1759317541;
                    break;
                case 155:
                    i = 597734967;
                    break;
                case 156:
                    i = -1421175073;
                    break;
                case 157:
                    i = 745409630;
                    break;
                case 158:
                    i = 1695322077;
                    break;
                case 159:
                    i = -1468369963;
                    break;
                case 160:
                    i = -1285833090;
                    break;
                case 161:
                    i = -490854518;
                    break;
                case 162:
                    i = 828200113;
                    break;
                case 163:
                    i = -1154839055;
                    break;
                case 164:
                    i = -84031153;
                    break;
                case 165:
                    i = -1103040286;
                    break;
                case 166:
                    i = 289114523;
                    break;
                case 167:
                    i = 595032950;
                    break;
                case 168:
                    i = -707052536;
                    break;
                case 169:
                    i = -1118297076;
                    break;
                case 170:
                    i = -266462847;
                    break;
                case 171:
                    i = -1693169229;
                    break;
                case 172:
                    i = 1741999495;
                    break;
                case 173:
                    i = 1899459878;
                    break;
                case 174:
                    i = 1455749118;
                    break;
                case 175:
                    i = 1410397903;
                    break;
                case 176:
                    i = -1173070084;
                    break;
                case 177:
                    i = 527269813;
                    break;
                case 178:
                    i = 696151717;
                    break;
                case 179:
                    i = 157673147;
                    break;
                case 180:
                    i = 34342519;
                    break;
                case 181:
                    i = -1361728358;
                    break;
                case 182:
                    i = 1348093305;
                    break;
                case 183:
                    i = 1851431788;
                    break;
                case 184:
                    i = 492176294;
                    break;
                case 185:
                    i = -1518938879;
                    break;
                case 186:
                    i = -1857369410;
                    break;
                case 187:
                    i = 650656720;
                    break;
                case 188:
                    i = 1262872407;
                    break;
                case 189:
                    i = -156445273;
                    break;
                case 190:
                    i = -610197141;
                    break;
                case 191:
                    i = -214125796;
                    break;
                case 192:
                    i = -313894742;
                    break;
                case 193:
                    i = 1983472530;
                    break;
                case 194:
                    i = 1028873113;
                    break;
                case 195:
                    i = -519346349;
                    break;
                case 196:
                    i = 1161963698;
                    break;
                case 197:
                    i = 1203430157;
                    break;
                case 198:
                    i = -1169148160;
                    break;
                case 199:
                    i = -744175002;
                    break;
                case 200:
                    i = 1809757341;
                    break;
                case 201:
                    i = 1221463531;
                    break;
                case 202:
                    i = 1577951301;
                    break;
                case 203:
                    i = -497136236;
                    break;
                case 204:
                    i = -329727494;
                    break;
                case 205:
                    i = 420055834;
                    break;
                case 206:
                    i = -1933823734;
                    break;
                case 207:
                    i = -798460055;
                    break;
                case 208:
                    i = -446938433;
                    break;
                case 209:
                    i = 1146157231;
                    break;
                case 210:
                    i = -715432102;
                    break;
                case 211:
                    i = 1548296926;
                    break;
                case 212:
                    i = 1147323617;
                    break;
                case 213:
                    i = 334422859;
                    break;
                case 214:
                    i = 630133752;
                    break;
                case 215:
                    i = -1794364654;
                    break;
                case 216:
                    i = -1610909576;
                    break;
                case 217:
                    i = 1874571787;
                    break;
                case 218:
                    i = 751884865;
                    break;
                case 219:
                    i = -1648555786;
                    break;
                case 220:
                    i = -1980040628;
                    break;
                case 221:
                    i = -326002785;
                    break;
                case 222:
                    i = 866377617;
                    break;
                case 223:
                    i = -538960959;
                    break;
                case 224:
                    i = -1954781242;
                    break;
                case 225:
                    i = -156505351;
                    break;
                case 226:
                    i = 2115266528;
                    break;
                case 227:
                    i = 1003141666;
                    break;
                case 228:
                    i = -1388291804;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -409820374;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 608209716;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 639971846;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1098001587;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1642546448;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -651081707;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 886197341;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -159103954;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -704730092;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1831356533;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -2027153959;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -15917924;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1647869175;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1778918264;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -566365580;
                    break;
                case 244:
                    i = -1735483310;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1830234173;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 591404003;
                    break;
                case 247:
                    i = -1918879397;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1768487739;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1561934042;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -960160427;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1659248126;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -10373720;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1481719997;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -541081605;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 846268375;
                    break;
                default:
                    i = -894366767;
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
            ev = objArr;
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
        es = new b((String) W((char) 1478623232), 0);
        et = new b((String) W((char) (-1542258687)), 1);
        eu = V();
    }

    private static Object W(char c) {
        return ((Object[]) ev)[c];
    }
}
