package a.a.a.a.b.c;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2960;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/c/g.class */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final class_2960 f54a;
    static Object b;

    String a(String path) {
        if (class_2960.method_20208(path)) {
            return path;
        }
        StringBuilder sb = new StringBuilder();
        for (char c : path.toLowerCase().toCharArray()) {
            if (class_2960.method_29184(c)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public class_2960 b() {
        return this.f54a;
    }

    public g(class_2960 i) {
        this.f54a = class_2960.method_60655(i.method_12836(), i.method_12832());
    }

    public g(String path) {
        this.f54a = class_2960.method_60655((String) c((char) (-1932722176)), a(path));
    }

    static {
        int i;
        byte[] bytes = "Y\u0015Íÿ÷]ºsò·\u008d³ÂMüÇ¥D\u008bzg uG\u0088ÁNå\u001a¶ßp»ôl ì?¤\u000f".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u001e(v,\u0095\u0085êÖ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 517582927;
                    break;
                case 1:
                    i = 1900249217;
                    break;
                case 2:
                    i = -1810645600;
                    break;
                case 3:
                    i = 572511234;
                    break;
                case 4:
                    i = -1682174647;
                    break;
                case 5:
                    i = -588309390;
                    break;
                case 6:
                    i = 1486252829;
                    break;
                case 7:
                    i = 234929624;
                    break;
                case 8:
                    i = -1800527980;
                    break;
                case 9:
                    i = 804636;
                    break;
                case 10:
                    i = -1074022618;
                    break;
                case 11:
                    i = 209647483;
                    break;
                case 12:
                    i = 1829722068;
                    break;
                case 13:
                    i = -96013353;
                    break;
                case 14:
                    i = -823925093;
                    break;
                case 15:
                    i = 347129664;
                    break;
                case 16:
                    i = -182676618;
                    break;
                case 17:
                    i = -1347371068;
                    break;
                case 18:
                    i = 1391493183;
                    break;
                case 19:
                    i = 1866233365;
                    break;
                case 20:
                    i = -1226712194;
                    break;
                case 21:
                    i = 137147927;
                    break;
                case 22:
                    i = -930267019;
                    break;
                case 23:
                    i = -1506989890;
                    break;
                case 24:
                    i = 810949365;
                    break;
                case 25:
                    i = -503915982;
                    break;
                case 26:
                    i = 56471853;
                    break;
                case 27:
                    i = -103152318;
                    break;
                case 28:
                    i = -368094007;
                    break;
                case 29:
                    i = 119550592;
                    break;
                case 30:
                    i = -1652652554;
                    break;
                case 31:
                    i = 276578856;
                    break;
                case 32:
                    i = 2013258845;
                    break;
                case 33:
                    i = 1112346585;
                    break;
                case 34:
                    i = -1758073873;
                    break;
                case 35:
                    i = 111681129;
                    break;
                case 36:
                    i = 1167308050;
                    break;
                case 37:
                    i = -980635114;
                    break;
                case 38:
                    i = 2023646411;
                    break;
                case 39:
                    i = -1582828264;
                    break;
                case 40:
                    i = -1836149041;
                    break;
                case 41:
                    i = -2080465092;
                    break;
                case 42:
                    i = -712254700;
                    break;
                case 43:
                    i = 418899236;
                    break;
                case 44:
                    i = -1736768132;
                    break;
                case 45:
                    i = -2056573602;
                    break;
                case 46:
                    i = 1906509043;
                    break;
                case 47:
                    i = 1561571867;
                    break;
                case 48:
                    i = 1938499696;
                    break;
                case 49:
                    i = 255471376;
                    break;
                case 50:
                    i = -610841362;
                    break;
                case 51:
                    i = -2035292197;
                    break;
                case 52:
                    i = 63161157;
                    break;
                case 53:
                    i = 1233897037;
                    break;
                case 54:
                    i = 453236230;
                    break;
                case 55:
                    i = -40739559;
                    break;
                case 56:
                    i = -1771873505;
                    break;
                case 57:
                    i = -1494963066;
                    break;
                case 58:
                    i = -1332196102;
                    break;
                case 59:
                    i = 684565736;
                    break;
                case 60:
                    i = 838198761;
                    break;
                case 61:
                    i = 975214742;
                    break;
                case 62:
                    i = 1687849529;
                    break;
                case 63:
                    i = 241565752;
                    break;
                case 64:
                    i = -341331499;
                    break;
                case 65:
                    i = -1770880538;
                    break;
                case 66:
                    i = 810181582;
                    break;
                case 67:
                    i = 362670498;
                    break;
                case 68:
                    i = -1334813726;
                    break;
                case 69:
                    i = 694409472;
                    break;
                case 70:
                    i = 1942292980;
                    break;
                case 71:
                    i = 1083395202;
                    break;
                case 72:
                    i = -2099706491;
                    break;
                case 73:
                    i = -465494485;
                    break;
                case 74:
                    i = -405154355;
                    break;
                case 75:
                    i = 917895603;
                    break;
                case 76:
                    i = -726718445;
                    break;
                case 77:
                    i = -1032633748;
                    break;
                case 78:
                    i = -1709539497;
                    break;
                case 79:
                    i = -1523388661;
                    break;
                case 80:
                    i = 2099751148;
                    break;
                case 81:
                    i = 1512754990;
                    break;
                case 82:
                    i = 1301084306;
                    break;
                case 83:
                    i = 66554805;
                    break;
                case 84:
                    i = -569635094;
                    break;
                case 85:
                    i = 1438307134;
                    break;
                case 86:
                    i = -469402447;
                    break;
                case 87:
                    i = 548057895;
                    break;
                case 88:
                    i = 1069945299;
                    break;
                case 89:
                    i = -212933149;
                    break;
                case 90:
                    i = -812411276;
                    break;
                case 91:
                    i = -869690958;
                    break;
                case 92:
                    i = -759446231;
                    break;
                case 93:
                    i = -2021072712;
                    break;
                case 94:
                    i = -791340037;
                    break;
                case 95:
                    i = 1039692044;
                    break;
                case 96:
                    i = 1320231478;
                    break;
                case 97:
                    i = 1665672595;
                    break;
                case 98:
                    i = -1834064696;
                    break;
                case 99:
                    i = -1158687451;
                    break;
                case 100:
                    i = -318127711;
                    break;
                case 101:
                    i = 1587900264;
                    break;
                case 102:
                    i = -1508424639;
                    break;
                case 103:
                    i = -2072455526;
                    break;
                case 104:
                    i = -1290800775;
                    break;
                case 105:
                    i = -129263379;
                    break;
                case 106:
                    i = 1570801479;
                    break;
                case 107:
                    i = 992698705;
                    break;
                case 108:
                    i = 1276415225;
                    break;
                case 109:
                    i = 1376183506;
                    break;
                case 110:
                    i = 2018375047;
                    break;
                case 111:
                    i = -1781272140;
                    break;
                case 112:
                    i = 1384984403;
                    break;
                case 113:
                    i = 250190155;
                    break;
                case 114:
                    i = 446506595;
                    break;
                case 115:
                    i = 1812839838;
                    break;
                case 116:
                    i = 25997992;
                    break;
                case 117:
                    i = -33683786;
                    break;
                case 118:
                    i = 1934729233;
                    break;
                case 119:
                    i = -1527145952;
                    break;
                case 120:
                    i = 659297658;
                    break;
                case 121:
                    i = -1419033628;
                    break;
                case 122:
                    i = -1943859115;
                    break;
                case 123:
                    i = 510195136;
                    break;
                case 124:
                    i = -2076691603;
                    break;
                case 125:
                    i = 443762577;
                    break;
                case 126:
                    i = 619877946;
                    break;
                case 127:
                    i = 1247257567;
                    break;
                case 128:
                    i = -631576777;
                    break;
                case 129:
                    i = -1845092181;
                    break;
                case 130:
                    i = 1324904805;
                    break;
                case 131:
                    i = 923171174;
                    break;
                case 132:
                    i = 87855117;
                    break;
                case 133:
                    i = 621765991;
                    break;
                case 134:
                    i = -1934915985;
                    break;
                case 135:
                    i = 1421072900;
                    break;
                case 136:
                    i = -591068320;
                    break;
                case 137:
                    i = 1684027055;
                    break;
                case 138:
                    i = 121148467;
                    break;
                case 139:
                    i = 1645133939;
                    break;
                case 140:
                    i = 611411132;
                    break;
                case 141:
                    i = -211199227;
                    break;
                case 142:
                    i = 2071398228;
                    break;
                case 143:
                    i = -111944869;
                    break;
                case 144:
                    i = -1113161679;
                    break;
                case 145:
                    i = -534881635;
                    break;
                case 146:
                    i = -1566196912;
                    break;
                case 147:
                    i = -1161048590;
                    break;
                case 148:
                    i = 104696136;
                    break;
                case 149:
                    i = 177445598;
                    break;
                case 150:
                    i = 1595553032;
                    break;
                case 151:
                    i = -1319324775;
                    break;
                case 152:
                    i = 635658662;
                    break;
                case 153:
                    i = 1467406521;
                    break;
                case 154:
                    i = -290389368;
                    break;
                case 155:
                    i = 1783655769;
                    break;
                case 156:
                    i = -608120290;
                    break;
                case 157:
                    i = 715300069;
                    break;
                case 158:
                    i = -327786708;
                    break;
                case 159:
                    i = 630478000;
                    break;
                case 160:
                    i = -1805363471;
                    break;
                case 161:
                    i = -503158659;
                    break;
                case 162:
                    i = 1558860240;
                    break;
                case 163:
                    i = 1187929422;
                    break;
                case 164:
                    i = -2075371778;
                    break;
                case 165:
                    i = -167329148;
                    break;
                case 166:
                    i = 1018413996;
                    break;
                case 167:
                    i = -990980599;
                    break;
                case 168:
                    i = -1342502902;
                    break;
                case 169:
                    i = -1857719158;
                    break;
                case 170:
                    i = -1261804218;
                    break;
                case 171:
                    i = 749022818;
                    break;
                case 172:
                    i = 225133858;
                    break;
                case 173:
                    i = -36470480;
                    break;
                case 174:
                    i = -648587069;
                    break;
                case 175:
                    i = 93423775;
                    break;
                case 176:
                    i = -967835203;
                    break;
                case 177:
                    i = 699118765;
                    break;
                case 178:
                    i = -1643585153;
                    break;
                case 179:
                    i = 561249956;
                    break;
                case 180:
                    i = 2097041759;
                    break;
                case 181:
                    i = -984752271;
                    break;
                case 182:
                    i = -476729448;
                    break;
                case 183:
                    i = -617228989;
                    break;
                case 184:
                    i = -646179814;
                    break;
                case 185:
                    i = 2112883861;
                    break;
                case 186:
                    i = 1659925836;
                    break;
                case 187:
                    i = 1354238601;
                    break;
                case 188:
                    i = 2133568397;
                    break;
                case 189:
                    i = -2141436191;
                    break;
                case 190:
                    i = -76227332;
                    break;
                case 191:
                    i = -1592395602;
                    break;
                case 192:
                    i = 1882154170;
                    break;
                case 193:
                    i = -1876244340;
                    break;
                case 194:
                    i = 107155544;
                    break;
                case 195:
                    i = -1732116010;
                    break;
                case 196:
                    i = 1210417827;
                    break;
                case 197:
                    i = 1773248767;
                    break;
                case 198:
                    i = -879791417;
                    break;
                case 199:
                    i = -1865582495;
                    break;
                case 200:
                    i = 914879200;
                    break;
                case 201:
                    i = 151004167;
                    break;
                case 202:
                    i = -847239449;
                    break;
                case 203:
                    i = -1374932118;
                    break;
                case 204:
                    i = 940124304;
                    break;
                case 205:
                    i = -1899117297;
                    break;
                case 206:
                    i = 646615850;
                    break;
                case 207:
                    i = -489192630;
                    break;
                case 208:
                    i = 1610202254;
                    break;
                case 209:
                    i = 1789467543;
                    break;
                case 210:
                    i = -1457584861;
                    break;
                case 211:
                    i = -767850019;
                    break;
                case 212:
                    i = -1789349909;
                    break;
                case 213:
                    i = -651347659;
                    break;
                case 214:
                    i = 1938884974;
                    break;
                case 215:
                    i = -527103294;
                    break;
                case 216:
                    i = -1528139024;
                    break;
                case 217:
                    i = -1563387695;
                    break;
                case 218:
                    i = 2140092468;
                    break;
                case 219:
                    i = -1152036772;
                    break;
                case 220:
                    i = 13707384;
                    break;
                case 221:
                    i = -314425865;
                    break;
                case 222:
                    i = -1083869333;
                    break;
                case 223:
                    i = -2096843743;
                    break;
                case 224:
                    i = -1461538625;
                    break;
                case 225:
                    i = 1132388694;
                    break;
                case 226:
                    i = 860945795;
                    break;
                case 227:
                    i = -1896622681;
                    break;
                case 228:
                    i = 463432357;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 823209180;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 668831686;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1265195381;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1871260297;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1198692148;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1740097339;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -997994504;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 926247867;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -309712214;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 2144887642;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -272232246;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1874239305;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1146935822;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1890113692;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1490327749;
                    break;
                case 244:
                    i = -868079772;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 117055491;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -100548351;
                    break;
                case 247:
                    i = -1084059686;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1221124157;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1808239273;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1897407185;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -58378097;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -460449283;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 976031425;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1626644562;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1733073340;
                    break;
                default:
                    i = -729057187;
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
    }

    private static Object c(char c) {
        return ((Object[]) b)[c];
    }
}
