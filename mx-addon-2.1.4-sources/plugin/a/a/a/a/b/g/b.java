package a.a.a.a.b.g;

import a.a.a.b.a.a.i.t;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/g/b.class */
public class b {
    private final String b;
    private boolean c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f60a = new HashSet();
    static Object d;

    public void h(class_1657 entity) {
        i(entity.method_7334().getName());
    }

    public void b(boolean value) {
        this.c = value;
    }

    private static boolean a(String name) {
        return ((String) k((char) (-1156120576))).equalsIgnoreCase(name);
    }

    public String e() {
        return this.b;
    }

    static {
        int i;
        byte[] bytes = "K\u009fÇð¸\u009cyÌ\u007fÝjÈ«8#ï¹%\u0003\n$´-P\u001bá^\u0092\u0019b¨tQ/â:Ó7\u008b[".getBytes("ISO_8859_1");
        byte[] bytes2 = "æ\u0082\u009bàÁ\u0083G\u0081".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 574203235;
                    break;
                case 1:
                    i = -893001513;
                    break;
                case 2:
                    i = -565704347;
                    break;
                case 3:
                    i = -975401157;
                    break;
                case 4:
                    i = 1739999532;
                    break;
                case 5:
                    i = 963867068;
                    break;
                case 6:
                    i = -663406193;
                    break;
                case 7:
                    i = -271627970;
                    break;
                case 8:
                    i = -1094700904;
                    break;
                case 9:
                    i = -828404448;
                    break;
                case 10:
                    i = -748848814;
                    break;
                case 11:
                    i = 765446992;
                    break;
                case 12:
                    i = 1919595676;
                    break;
                case 13:
                    i = 75035041;
                    break;
                case 14:
                    i = -1699868999;
                    break;
                case 15:
                    i = -789106952;
                    break;
                case 16:
                    i = -1414189507;
                    break;
                case 17:
                    i = -2007374338;
                    break;
                case 18:
                    i = -1990964547;
                    break;
                case 19:
                    i = 695074187;
                    break;
                case 20:
                    i = 1021166984;
                    break;
                case 21:
                    i = -1716826865;
                    break;
                case 22:
                    i = -1404836382;
                    break;
                case 23:
                    i = 1912177110;
                    break;
                case 24:
                    i = -1049719781;
                    break;
                case 25:
                    i = 1080577579;
                    break;
                case 26:
                    i = -2075278162;
                    break;
                case 27:
                    i = 751590473;
                    break;
                case 28:
                    i = -117645511;
                    break;
                case 29:
                    i = -915131182;
                    break;
                case 30:
                    i = -370608219;
                    break;
                case 31:
                    i = -1860884569;
                    break;
                case 32:
                    i = 1536119847;
                    break;
                case 33:
                    i = 1004245836;
                    break;
                case 34:
                    i = -1346001148;
                    break;
                case 35:
                    i = -111195179;
                    break;
                case 36:
                    i = 723433035;
                    break;
                case 37:
                    i = -566965129;
                    break;
                case 38:
                    i = -1138998782;
                    break;
                case 39:
                    i = 1627868087;
                    break;
                case 40:
                    i = 1776997913;
                    break;
                case 41:
                    i = -1511819655;
                    break;
                case 42:
                    i = -618059898;
                    break;
                case 43:
                    i = 1685398928;
                    break;
                case 44:
                    i = -643548795;
                    break;
                case 45:
                    i = 2118475046;
                    break;
                case 46:
                    i = -1721267027;
                    break;
                case 47:
                    i = 669292579;
                    break;
                case 48:
                    i = 2012731879;
                    break;
                case 49:
                    i = -1559821804;
                    break;
                case 50:
                    i = -131828300;
                    break;
                case 51:
                    i = 1554800690;
                    break;
                case 52:
                    i = 1377473003;
                    break;
                case 53:
                    i = -364324292;
                    break;
                case 54:
                    i = -450040368;
                    break;
                case 55:
                    i = 41074688;
                    break;
                case 56:
                    i = 1187373510;
                    break;
                case 57:
                    i = 1612561472;
                    break;
                case 58:
                    i = -2065116083;
                    break;
                case 59:
                    i = -1177619049;
                    break;
                case 60:
                    i = -1393546698;
                    break;
                case 61:
                    i = 1082011775;
                    break;
                case 62:
                    i = -1218054311;
                    break;
                case 63:
                    i = -1648603290;
                    break;
                case 64:
                    i = 1638302888;
                    break;
                case 65:
                    i = 1716754857;
                    break;
                case 66:
                    i = -756201720;
                    break;
                case 67:
                    i = -901962686;
                    break;
                case 68:
                    i = -1995516960;
                    break;
                case 69:
                    i = 418998392;
                    break;
                case 70:
                    i = -2081005040;
                    break;
                case 71:
                    i = 1977144385;
                    break;
                case 72:
                    i = 704433060;
                    break;
                case 73:
                    i = -1665020518;
                    break;
                case 74:
                    i = -1460943830;
                    break;
                case 75:
                    i = -494829249;
                    break;
                case 76:
                    i = -1863521891;
                    break;
                case 77:
                    i = -1578197630;
                    break;
                case 78:
                    i = 175394371;
                    break;
                case 79:
                    i = 1310938379;
                    break;
                case 80:
                    i = 853847662;
                    break;
                case 81:
                    i = 661020778;
                    break;
                case 82:
                    i = 354222331;
                    break;
                case 83:
                    i = 1827164796;
                    break;
                case 84:
                    i = 988255217;
                    break;
                case 85:
                    i = 1584970328;
                    break;
                case 86:
                    i = 1904743107;
                    break;
                case 87:
                    i = 609819626;
                    break;
                case 88:
                    i = 1772392078;
                    break;
                case 89:
                    i = -1031496052;
                    break;
                case 90:
                    i = 586466828;
                    break;
                case 91:
                    i = 406076404;
                    break;
                case 92:
                    i = -554168441;
                    break;
                case 93:
                    i = -846852255;
                    break;
                case 94:
                    i = -213541064;
                    break;
                case 95:
                    i = -715472591;
                    break;
                case 96:
                    i = 1947915565;
                    break;
                case 97:
                    i = 1354255879;
                    break;
                case 98:
                    i = -1914642256;
                    break;
                case 99:
                    i = -842382371;
                    break;
                case 100:
                    i = -1407840479;
                    break;
                case 101:
                    i = -1982548518;
                    break;
                case 102:
                    i = 169963335;
                    break;
                case 103:
                    i = 126460594;
                    break;
                case 104:
                    i = -493252330;
                    break;
                case 105:
                    i = 289782774;
                    break;
                case 106:
                    i = 2026672095;
                    break;
                case 107:
                    i = 149888107;
                    break;
                case 108:
                    i = 1071195164;
                    break;
                case 109:
                    i = -416760562;
                    break;
                case 110:
                    i = -1604123189;
                    break;
                case 111:
                    i = -1275361044;
                    break;
                case 112:
                    i = 1323445961;
                    break;
                case 113:
                    i = 1534105093;
                    break;
                case 114:
                    i = -1469409799;
                    break;
                case 115:
                    i = 32490786;
                    break;
                case 116:
                    i = -1557447403;
                    break;
                case 117:
                    i = -1406781978;
                    break;
                case 118:
                    i = 1580662434;
                    break;
                case 119:
                    i = -721503997;
                    break;
                case 120:
                    i = 1177761723;
                    break;
                case 121:
                    i = -891053955;
                    break;
                case 122:
                    i = -1131951337;
                    break;
                case 123:
                    i = -514885889;
                    break;
                case 124:
                    i = 924725265;
                    break;
                case 125:
                    i = 1266219166;
                    break;
                case 126:
                    i = -725437897;
                    break;
                case 127:
                    i = 1437092626;
                    break;
                case 128:
                    i = -392548642;
                    break;
                case 129:
                    i = -2139946978;
                    break;
                case 130:
                    i = 1793608857;
                    break;
                case 131:
                    i = -665525292;
                    break;
                case 132:
                    i = -1388946675;
                    break;
                case 133:
                    i = -365668873;
                    break;
                case 134:
                    i = -287611744;
                    break;
                case 135:
                    i = 1533462357;
                    break;
                case 136:
                    i = 2080075358;
                    break;
                case 137:
                    i = 2042879678;
                    break;
                case 138:
                    i = -864998201;
                    break;
                case 139:
                    i = -1919891819;
                    break;
                case 140:
                    i = 2126269476;
                    break;
                case 141:
                    i = -1802208163;
                    break;
                case 142:
                    i = -1035795386;
                    break;
                case 143:
                    i = 1741891750;
                    break;
                case 144:
                    i = -847109718;
                    break;
                case 145:
                    i = 161623605;
                    break;
                case 146:
                    i = 1671479410;
                    break;
                case 147:
                    i = -986202552;
                    break;
                case 148:
                    i = 1994883281;
                    break;
                case 149:
                    i = 1032570420;
                    break;
                case 150:
                    i = -1769177928;
                    break;
                case 151:
                    i = -1640359899;
                    break;
                case 152:
                    i = 543835018;
                    break;
                case 153:
                    i = 705675187;
                    break;
                case 154:
                    i = -1583908415;
                    break;
                case 155:
                    i = -1905688458;
                    break;
                case 156:
                    i = -873189037;
                    break;
                case 157:
                    i = -2000305286;
                    break;
                case 158:
                    i = -1190554469;
                    break;
                case 159:
                    i = -1382577078;
                    break;
                case 160:
                    i = -1789479045;
                    break;
                case 161:
                    i = -1202326552;
                    break;
                case 162:
                    i = 1429424659;
                    break;
                case 163:
                    i = -2017503913;
                    break;
                case 164:
                    i = -210358877;
                    break;
                case 165:
                    i = -368435786;
                    break;
                case 166:
                    i = 2137284968;
                    break;
                case 167:
                    i = 2097064896;
                    break;
                case 168:
                    i = 1772449276;
                    break;
                case 169:
                    i = -1432074765;
                    break;
                case 170:
                    i = -1644191250;
                    break;
                case 171:
                    i = -21240607;
                    break;
                case 172:
                    i = -696596303;
                    break;
                case 173:
                    i = 1479102000;
                    break;
                case 174:
                    i = -1396292527;
                    break;
                case 175:
                    i = -1113063039;
                    break;
                case 176:
                    i = 712217353;
                    break;
                case 177:
                    i = -167402299;
                    break;
                case 178:
                    i = -1292111164;
                    break;
                case 179:
                    i = -956933927;
                    break;
                case 180:
                    i = 1246484303;
                    break;
                case 181:
                    i = -1394794652;
                    break;
                case 182:
                    i = 1202618317;
                    break;
                case 183:
                    i = -216004627;
                    break;
                case 184:
                    i = -79437969;
                    break;
                case 185:
                    i = 716611573;
                    break;
                case 186:
                    i = 192596418;
                    break;
                case 187:
                    i = -1491416657;
                    break;
                case 188:
                    i = -1159349669;
                    break;
                case 189:
                    i = -834208454;
                    break;
                case 190:
                    i = -790998534;
                    break;
                case 191:
                    i = 1464859760;
                    break;
                case 192:
                    i = 1551425132;
                    break;
                case 193:
                    i = -1004117924;
                    break;
                case 194:
                    i = 1050377342;
                    break;
                case 195:
                    i = 588905263;
                    break;
                case 196:
                    i = -999129531;
                    break;
                case 197:
                    i = -369747822;
                    break;
                case 198:
                    i = -1243568343;
                    break;
                case 199:
                    i = 1029375839;
                    break;
                case 200:
                    i = 1914002281;
                    break;
                case 201:
                    i = -919833266;
                    break;
                case 202:
                    i = 1008753732;
                    break;
                case 203:
                    i = 1008889828;
                    break;
                case 204:
                    i = 291242712;
                    break;
                case 205:
                    i = 1553946906;
                    break;
                case 206:
                    i = -865902136;
                    break;
                case 207:
                    i = 998879795;
                    break;
                case 208:
                    i = -1485516026;
                    break;
                case 209:
                    i = -1606587665;
                    break;
                case 210:
                    i = 1470332622;
                    break;
                case 211:
                    i = 2017247616;
                    break;
                case 212:
                    i = 851917658;
                    break;
                case 213:
                    i = 1559307396;
                    break;
                case 214:
                    i = -1661461507;
                    break;
                case 215:
                    i = 1908255830;
                    break;
                case 216:
                    i = -1326580545;
                    break;
                case 217:
                    i = -358074767;
                    break;
                case 218:
                    i = -43247058;
                    break;
                case 219:
                    i = 614814441;
                    break;
                case 220:
                    i = 1368029903;
                    break;
                case 221:
                    i = 590145396;
                    break;
                case 222:
                    i = 1193973467;
                    break;
                case 223:
                    i = -1222122607;
                    break;
                case 224:
                    i = 1485919418;
                    break;
                case 225:
                    i = -786009396;
                    break;
                case 226:
                    i = -832148845;
                    break;
                case 227:
                    i = 1329417957;
                    break;
                case 228:
                    i = -2047816364;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 309363457;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -767909933;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1463478813;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 930466691;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1799972758;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1325410856;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1689056627;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1557949301;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1540978890;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -797468129;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1259581332;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 2034594914;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -762452115;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1256955807;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1173275940;
                    break;
                case 244:
                    i = -1860555496;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1360270421;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1432062691;
                    break;
                case 247:
                    i = -1982693878;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 201084332;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 18937525;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1911870624;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1974553358;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1207443337;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -840468240;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1623700839;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 530472845;
                    break;
                default:
                    i = 705367658;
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

    public Set d() {
        return this.f60a;
    }

    public void j() {
        this.f60a.clear();
        t.yq.rY();
    }

    public boolean equals(Object o) {
        if (!(o instanceof b)) {
            return false;
        }
        return Objects.equals(this.b, ((b) o).b);
    }

    public boolean c() {
        return this.c;
    }

    public void i(String name) {
        if (a(name)) {
            f(name);
            return;
        }
        d dVar = new d(name);
        if (this.f60a.contains(dVar)) {
            this.f60a.remove(dVar);
        } else {
            this.f60a.add(dVar);
        }
        t.yq.rY();
    }

    public void f(String name) {
        this.f60a.remove(new d(name));
        t.yq.rY();
    }

    public b(String name) {
        this.b = name;
    }

    public void g(String name) {
        if (a(name)) {
            f(name);
        } else {
            this.f60a.add(new d(name));
            t.yq.rY();
        }
    }

    public int hashCode() {
        return Objects.hashCode(this.b);
    }

    private static Object k(char c) {
        return ((Object[]) d)[c];
    }
}
