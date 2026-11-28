package a.a.a.b.b.a;

import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1934;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/q.class */
public class q extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f153a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
            return;
        }
        String str = parameters[0];
        if (str.equalsIgnoreCase((String) a((char) 297992192))) {
            Bh.field_1761.method_2907(class_1934.field_9215);
            return;
        }
        if (str.equalsIgnoreCase((String) a((char) (-2128281599)))) {
            Bh.field_1761.method_2907(class_1934.field_9220);
        } else if (str.equalsIgnoreCase((String) a((char) 1865744386))) {
            Bh.field_1761.method_2907(class_1934.field_9216);
        } else if (str.equalsIgnoreCase((String) a((char) 1208156163))) {
            Bh.field_1761.method_2907(class_1934.field_9219);
        }
    }

    public q() {
        super((String) a((char) (-546111484)), (String) a((char) 1524563973));
    }

    static {
        int i;
        byte[] bytes = "\u0092\u0081±þrÂ0 ÕNÌ\u0086\u000bÛË\u001a¥\u008dN®\u0003\u0080wS«ÂË\u0081\\k\u0080ñ\u008b\u0005 \u008a\u0012|\nD7\u009dwfFej\u0014¾ú2Q\u0012ü?Ýí>6».ìÞ)9 \u0005b³\u008bU\u008f\u0016T®\u001bë\u009eìÐù\u0011\u0099jUm\u000bXn\u0084\u0087ùæ\u0015¡\u007fº¦z4ê7Qµ".getBytes("ISO_8859_1");
        byte[] bytes2 = "lc\u009d\u0090rk\u008fY".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -852370380;
                    break;
                case 1:
                    i = -2095604399;
                    break;
                case 2:
                    i = -811153310;
                    break;
                case 3:
                    i = 1796631777;
                    break;
                case 4:
                    i = 578839871;
                    break;
                case 5:
                    i = 759593117;
                    break;
                case 6:
                    i = -542775283;
                    break;
                case 7:
                    i = 88515619;
                    break;
                case 8:
                    i = -1256826858;
                    break;
                case 9:
                    i = -2101696026;
                    break;
                case 10:
                    i = 1622871240;
                    break;
                case 11:
                    i = -1790242229;
                    break;
                case 12:
                    i = 1052115885;
                    break;
                case 13:
                    i = 371239072;
                    break;
                case 14:
                    i = -1814445801;
                    break;
                case 15:
                    i = 336755280;
                    break;
                case 16:
                    i = 1530799671;
                    break;
                case 17:
                    i = 1227578546;
                    break;
                case 18:
                    i = -217275735;
                    break;
                case 19:
                    i = 379126374;
                    break;
                case 20:
                    i = 1311312056;
                    break;
                case 21:
                    i = 1941013706;
                    break;
                case 22:
                    i = 1051496183;
                    break;
                case 23:
                    i = 644786744;
                    break;
                case 24:
                    i = 1742902426;
                    break;
                case 25:
                    i = -1497145296;
                    break;
                case 26:
                    i = 1485103479;
                    break;
                case 27:
                    i = -1111056758;
                    break;
                case 28:
                    i = -1154713917;
                    break;
                case 29:
                    i = -1813006188;
                    break;
                case 30:
                    i = -665835986;
                    break;
                case 31:
                    i = 1819193319;
                    break;
                case 32:
                    i = 1691437012;
                    break;
                case 33:
                    i = -2066970097;
                    break;
                case 34:
                    i = -1850929474;
                    break;
                case 35:
                    i = 1162696154;
                    break;
                case 36:
                    i = 676741679;
                    break;
                case 37:
                    i = 189333419;
                    break;
                case 38:
                    i = 1063498752;
                    break;
                case 39:
                    i = 1794635422;
                    break;
                case 40:
                    i = -1788012832;
                    break;
                case 41:
                    i = -1651281461;
                    break;
                case 42:
                    i = -1630573864;
                    break;
                case 43:
                    i = -52797116;
                    break;
                case 44:
                    i = 836615587;
                    break;
                case 45:
                    i = 834117156;
                    break;
                case 46:
                    i = 1757516628;
                    break;
                case 47:
                    i = -1870414344;
                    break;
                case 48:
                    i = 1287290913;
                    break;
                case 49:
                    i = 46552332;
                    break;
                case 50:
                    i = 2004245436;
                    break;
                case 51:
                    i = 188501259;
                    break;
                case 52:
                    i = -1741780493;
                    break;
                case 53:
                    i = 1687762653;
                    break;
                case 54:
                    i = -1015268672;
                    break;
                case 55:
                    i = 172673947;
                    break;
                case 56:
                    i = -2124830732;
                    break;
                case 57:
                    i = 828003693;
                    break;
                case 58:
                    i = -1342464228;
                    break;
                case 59:
                    i = -75018335;
                    break;
                case 60:
                    i = 1873946305;
                    break;
                case 61:
                    i = 1176558649;
                    break;
                case 62:
                    i = -505661492;
                    break;
                case 63:
                    i = -1354437929;
                    break;
                case 64:
                    i = -1181751918;
                    break;
                case 65:
                    i = 1601237785;
                    break;
                case 66:
                    i = -652635614;
                    break;
                case 67:
                    i = 393901655;
                    break;
                case 68:
                    i = -1340995837;
                    break;
                case 69:
                    i = -1266774405;
                    break;
                case 70:
                    i = 7421480;
                    break;
                case 71:
                    i = 1504068708;
                    break;
                case 72:
                    i = -876418771;
                    break;
                case 73:
                    i = 100134764;
                    break;
                case 74:
                    i = 1907392561;
                    break;
                case 75:
                    i = -2005949107;
                    break;
                case 76:
                    i = -1015792411;
                    break;
                case 77:
                    i = -1676283977;
                    break;
                case 78:
                    i = 1418216768;
                    break;
                case 79:
                    i = -1295745765;
                    break;
                case 80:
                    i = 1510435771;
                    break;
                case 81:
                    i = 1694329713;
                    break;
                case 82:
                    i = 1462897398;
                    break;
                case 83:
                    i = 1465931644;
                    break;
                case 84:
                    i = -2072728079;
                    break;
                case 85:
                    i = 425613253;
                    break;
                case 86:
                    i = 597209555;
                    break;
                case 87:
                    i = 1217243720;
                    break;
                case 88:
                    i = 1638230611;
                    break;
                case 89:
                    i = -420322858;
                    break;
                case 90:
                    i = -43737787;
                    break;
                case 91:
                    i = 734610255;
                    break;
                case 92:
                    i = 1876744998;
                    break;
                case 93:
                    i = -1740231672;
                    break;
                case 94:
                    i = -2055565589;
                    break;
                case 95:
                    i = -1090842275;
                    break;
                case 96:
                    i = -1313604750;
                    break;
                case 97:
                    i = -732599222;
                    break;
                case 98:
                    i = 1517352246;
                    break;
                case 99:
                    i = 410435026;
                    break;
                case 100:
                    i = -1386462778;
                    break;
                case 101:
                    i = -1070360503;
                    break;
                case 102:
                    i = 1534583538;
                    break;
                case 103:
                    i = 321503128;
                    break;
                case 104:
                    i = -1641107370;
                    break;
                case 105:
                    i = -1098916758;
                    break;
                case 106:
                    i = 1617669953;
                    break;
                case 107:
                    i = -595331266;
                    break;
                case 108:
                    i = -121423713;
                    break;
                case 109:
                    i = 83657694;
                    break;
                case 110:
                    i = 1988822439;
                    break;
                case 111:
                    i = 822273673;
                    break;
                case 112:
                    i = -819560524;
                    break;
                case 113:
                    i = 1703877446;
                    break;
                case 114:
                    i = 298644021;
                    break;
                case 115:
                    i = -1105785973;
                    break;
                case 116:
                    i = 1669493257;
                    break;
                case 117:
                    i = -1502616414;
                    break;
                case 118:
                    i = 526127588;
                    break;
                case 119:
                    i = -1885465819;
                    break;
                case 120:
                    i = -1645195778;
                    break;
                case 121:
                    i = -1566283262;
                    break;
                case 122:
                    i = -1165484068;
                    break;
                case 123:
                    i = -1952198595;
                    break;
                case 124:
                    i = 1550908511;
                    break;
                case 125:
                    i = -1052091794;
                    break;
                case 126:
                    i = 852450298;
                    break;
                case 127:
                    i = 600255957;
                    break;
                case 128:
                    i = 208860259;
                    break;
                case 129:
                    i = 217374764;
                    break;
                case 130:
                    i = -1682596992;
                    break;
                case 131:
                    i = 1606388872;
                    break;
                case 132:
                    i = 1780146800;
                    break;
                case 133:
                    i = -709876646;
                    break;
                case 134:
                    i = -835256081;
                    break;
                case 135:
                    i = -1152234144;
                    break;
                case 136:
                    i = 83291202;
                    break;
                case 137:
                    i = -1520188033;
                    break;
                case 138:
                    i = 1677761889;
                    break;
                case 139:
                    i = 2060413571;
                    break;
                case 140:
                    i = -1977988223;
                    break;
                case 141:
                    i = -796502450;
                    break;
                case 142:
                    i = 377062776;
                    break;
                case 143:
                    i = -1087939830;
                    break;
                case 144:
                    i = 991524782;
                    break;
                case 145:
                    i = -777963232;
                    break;
                case 146:
                    i = 592123996;
                    break;
                case 147:
                    i = -451164951;
                    break;
                case 148:
                    i = 909982746;
                    break;
                case 149:
                    i = 910519685;
                    break;
                case 150:
                    i = -37781701;
                    break;
                case 151:
                    i = 1831830579;
                    break;
                case 152:
                    i = -1195023115;
                    break;
                case 153:
                    i = 1426531710;
                    break;
                case 154:
                    i = 70888620;
                    break;
                case 155:
                    i = -1827520272;
                    break;
                case 156:
                    i = -1501964083;
                    break;
                case 157:
                    i = -2027999971;
                    break;
                case 158:
                    i = 192565764;
                    break;
                case 159:
                    i = -695305814;
                    break;
                case 160:
                    i = -598516907;
                    break;
                case 161:
                    i = -1028748819;
                    break;
                case 162:
                    i = -90592131;
                    break;
                case 163:
                    i = 1958788026;
                    break;
                case 164:
                    i = 83050489;
                    break;
                case 165:
                    i = 1435618603;
                    break;
                case 166:
                    i = 316014468;
                    break;
                case 167:
                    i = 1372686303;
                    break;
                case 168:
                    i = 1328792710;
                    break;
                case 169:
                    i = 427232694;
                    break;
                case 170:
                    i = -1043123398;
                    break;
                case 171:
                    i = 819134299;
                    break;
                case 172:
                    i = -275713186;
                    break;
                case 173:
                    i = -775784510;
                    break;
                case 174:
                    i = 1944582695;
                    break;
                case 175:
                    i = -1677823023;
                    break;
                case 176:
                    i = 1187263161;
                    break;
                case 177:
                    i = -671421733;
                    break;
                case 178:
                    i = -86423794;
                    break;
                case 179:
                    i = 1251824305;
                    break;
                case 180:
                    i = -789917041;
                    break;
                case 181:
                    i = -1120331478;
                    break;
                case 182:
                    i = -64151408;
                    break;
                case 183:
                    i = -1767099909;
                    break;
                case 184:
                    i = 858941203;
                    break;
                case 185:
                    i = -609673552;
                    break;
                case 186:
                    i = -179696121;
                    break;
                case 187:
                    i = 436064490;
                    break;
                case 188:
                    i = 1351326977;
                    break;
                case 189:
                    i = -740852079;
                    break;
                case 190:
                    i = -1154962281;
                    break;
                case 191:
                    i = 1821337343;
                    break;
                case 192:
                    i = -628170076;
                    break;
                case 193:
                    i = -880805707;
                    break;
                case 194:
                    i = -1280240219;
                    break;
                case 195:
                    i = 1260295150;
                    break;
                case 196:
                    i = 1489769031;
                    break;
                case 197:
                    i = -1205485230;
                    break;
                case 198:
                    i = 674645349;
                    break;
                case 199:
                    i = -383469306;
                    break;
                case 200:
                    i = -1066335924;
                    break;
                case 201:
                    i = -1541281670;
                    break;
                case 202:
                    i = 119381683;
                    break;
                case 203:
                    i = -1822249198;
                    break;
                case 204:
                    i = -154627056;
                    break;
                case 205:
                    i = 1515064213;
                    break;
                case 206:
                    i = -958325059;
                    break;
                case 207:
                    i = -77400344;
                    break;
                case 208:
                    i = -1529957661;
                    break;
                case 209:
                    i = 943630451;
                    break;
                case 210:
                    i = 847187368;
                    break;
                case 211:
                    i = -402129779;
                    break;
                case 212:
                    i = -1489805051;
                    break;
                case 213:
                    i = -1570660491;
                    break;
                case 214:
                    i = 257040324;
                    break;
                case 215:
                    i = -1365311031;
                    break;
                case 216:
                    i = -689327511;
                    break;
                case 217:
                    i = 495629999;
                    break;
                case 218:
                    i = 1652119128;
                    break;
                case 219:
                    i = -901270753;
                    break;
                case 220:
                    i = 2030396044;
                    break;
                case 221:
                    i = -540984340;
                    break;
                case 222:
                    i = -1062788409;
                    break;
                case 223:
                    i = 1611372611;
                    break;
                case 224:
                    i = 326393230;
                    break;
                case 225:
                    i = -1950412185;
                    break;
                case 226:
                    i = 1789101372;
                    break;
                case 227:
                    i = 738186281;
                    break;
                case 228:
                    i = -850429489;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 549635102;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -347782777;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1702959399;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1487924629;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 677077148;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1520283498;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 120546751;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1638822547;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 518932840;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -243781511;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -848829420;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1702420618;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1759230823;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -2016363247;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 30374352;
                    break;
                case 244:
                    i = -1054639922;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -580104708;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1961929778;
                    break;
                case 247:
                    i = 119377794;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1184611051;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -325575057;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 2003359654;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1590889752;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 760421748;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1887397209;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1477183747;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -168695838;
                    break;
                default:
                    i = 1808385781;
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
            Object[] objArr = new Object[6];
            f153a = objArr;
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

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        if (count == 1) {
            return new String[]{(String) a((char) 729874432), (String) a((char) 991166465), (String) a((char) 2099118082), (String) a((char) 1949040643)};
        }
        return null;
    }

    private static Object a(char c) {
        return ((Object[]) f153a)[c];
    }
}
