package a.a.a.b.b.a;

import a.a.a.b.a.a.b.C0054n;
import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/p.class */
public class p extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f152a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            C0054n.rc.bd();
        }
        String str = parameters[0];
        byte b = -1;
        switch (str.hashCode()) {
            case -934908847:
                if (str.equals((String) a((char) (-1048248320)))) {
                    b = 0;
                }
                break;
            case 3443508:
                if (str.equals((String) a((char) (-912850943)))) {
                    b = 1;
                }
                break;
        }
        switch (b) {
            case 0:
                C0054n.rc.rh.v(!C0054n.rc.rh.u());
                break;
            case 1:
                C0054n.rc.ri.v(!C0054n.rc.ri.u());
                break;
            default:
                EE();
                break;
        }
    }

    public p() {
        super((String) a((char) 734265346), (String) a((char) (-1269170173)));
    }

    static {
        int i;
        byte[] bytes = "·z\u001e²\u0082Êð\u0094.Spttg\u0082\u009bé÷\u0006\u000f[wT\u0095Y&¯8^À\u0013Ô\u0093yFt,F×\u008e;¤å\u0080Ï8êÍ|\u000bkr\u0085\u0095\u009d\u0085ïewðv§\u001d\u0016R=\u00048)ÎX\u0011\u0016\r¿\u009ake\u008c\"".getBytes("ISO_8859_1");
        byte[] bytes2 = "j'-LZmRÿ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 133288236;
                    break;
                case 1:
                    i = -553082616;
                    break;
                case 2:
                    i = 2120589886;
                    break;
                case 3:
                    i = 1243135360;
                    break;
                case 4:
                    i = 915377597;
                    break;
                case 5:
                    i = 55111180;
                    break;
                case 6:
                    i = -1393825116;
                    break;
                case 7:
                    i = 696281715;
                    break;
                case 8:
                    i = -781697187;
                    break;
                case 9:
                    i = -204070416;
                    break;
                case 10:
                    i = -1395350330;
                    break;
                case 11:
                    i = 2123673557;
                    break;
                case 12:
                    i = -774521952;
                    break;
                case 13:
                    i = 211288726;
                    break;
                case 14:
                    i = 971588128;
                    break;
                case 15:
                    i = 2012627511;
                    break;
                case 16:
                    i = -370233358;
                    break;
                case 17:
                    i = 1570039021;
                    break;
                case 18:
                    i = -1855715263;
                    break;
                case 19:
                    i = 408232518;
                    break;
                case 20:
                    i = 2137769870;
                    break;
                case 21:
                    i = 367999803;
                    break;
                case 22:
                    i = -1931029357;
                    break;
                case 23:
                    i = 162704405;
                    break;
                case 24:
                    i = 1784209192;
                    break;
                case 25:
                    i = -1542284655;
                    break;
                case 26:
                    i = 2088647443;
                    break;
                case 27:
                    i = -1283772449;
                    break;
                case 28:
                    i = -1027502101;
                    break;
                case 29:
                    i = -2085687489;
                    break;
                case 30:
                    i = -278767097;
                    break;
                case 31:
                    i = 1077770604;
                    break;
                case 32:
                    i = -1146509686;
                    break;
                case 33:
                    i = -691473458;
                    break;
                case 34:
                    i = 1615471100;
                    break;
                case 35:
                    i = -615977752;
                    break;
                case 36:
                    i = -979930625;
                    break;
                case 37:
                    i = -971828464;
                    break;
                case 38:
                    i = -432208353;
                    break;
                case 39:
                    i = 400625477;
                    break;
                case 40:
                    i = 822006173;
                    break;
                case 41:
                    i = 506617740;
                    break;
                case 42:
                    i = -1726328488;
                    break;
                case 43:
                    i = -1522550526;
                    break;
                case 44:
                    i = -700871492;
                    break;
                case 45:
                    i = 1472674969;
                    break;
                case 46:
                    i = -1194560635;
                    break;
                case 47:
                    i = 177028001;
                    break;
                case 48:
                    i = 111824932;
                    break;
                case 49:
                    i = -683026073;
                    break;
                case 50:
                    i = -91083794;
                    break;
                case 51:
                    i = -1501026592;
                    break;
                case 52:
                    i = 778918451;
                    break;
                case 53:
                    i = -1538868863;
                    break;
                case 54:
                    i = -1070704494;
                    break;
                case 55:
                    i = -32726801;
                    break;
                case 56:
                    i = 550680857;
                    break;
                case 57:
                    i = -1920482303;
                    break;
                case 58:
                    i = -1268073503;
                    break;
                case 59:
                    i = 222649870;
                    break;
                case 60:
                    i = 1762367085;
                    break;
                case 61:
                    i = -579161314;
                    break;
                case 62:
                    i = 375986658;
                    break;
                case 63:
                    i = -1085363423;
                    break;
                case 64:
                    i = 355799075;
                    break;
                case 65:
                    i = -1611803288;
                    break;
                case 66:
                    i = 1426156641;
                    break;
                case 67:
                    i = 2041980950;
                    break;
                case 68:
                    i = 293630370;
                    break;
                case 69:
                    i = -2075630321;
                    break;
                case 70:
                    i = -467459891;
                    break;
                case 71:
                    i = 1120410873;
                    break;
                case 72:
                    i = 618785853;
                    break;
                case 73:
                    i = -1644948730;
                    break;
                case 74:
                    i = 186287949;
                    break;
                case 75:
                    i = 222657812;
                    break;
                case 76:
                    i = 632035715;
                    break;
                case 77:
                    i = 1812028721;
                    break;
                case 78:
                    i = -621084143;
                    break;
                case 79:
                    i = 539762881;
                    break;
                case 80:
                    i = -871374772;
                    break;
                case 81:
                    i = 1902699060;
                    break;
                case 82:
                    i = 1266780265;
                    break;
                case 83:
                    i = 132948612;
                    break;
                case 84:
                    i = 937267324;
                    break;
                case 85:
                    i = 1290261690;
                    break;
                case 86:
                    i = 1640661824;
                    break;
                case 87:
                    i = -2046821669;
                    break;
                case 88:
                    i = 2002600101;
                    break;
                case 89:
                    i = 982917167;
                    break;
                case 90:
                    i = 712065336;
                    break;
                case 91:
                    i = 914938795;
                    break;
                case 92:
                    i = 467784617;
                    break;
                case 93:
                    i = -1908863459;
                    break;
                case 94:
                    i = -1755424514;
                    break;
                case 95:
                    i = 801847836;
                    break;
                case 96:
                    i = -1088739545;
                    break;
                case 97:
                    i = 1547522171;
                    break;
                case 98:
                    i = 200133495;
                    break;
                case 99:
                    i = 1728491099;
                    break;
                case 100:
                    i = -1352577456;
                    break;
                case 101:
                    i = -865085972;
                    break;
                case 102:
                    i = -1754478747;
                    break;
                case 103:
                    i = -1075411500;
                    break;
                case 104:
                    i = 1115413849;
                    break;
                case 105:
                    i = -1791174457;
                    break;
                case 106:
                    i = -914732149;
                    break;
                case 107:
                    i = 293908458;
                    break;
                case 108:
                    i = 1527097571;
                    break;
                case 109:
                    i = -995035382;
                    break;
                case 110:
                    i = 1557467035;
                    break;
                case 111:
                    i = 1009446609;
                    break;
                case 112:
                    i = -574717356;
                    break;
                case 113:
                    i = 770722839;
                    break;
                case 114:
                    i = 248807173;
                    break;
                case 115:
                    i = 1741677438;
                    break;
                case 116:
                    i = 1596051909;
                    break;
                case 117:
                    i = -1164714640;
                    break;
                case 118:
                    i = 863085029;
                    break;
                case 119:
                    i = 1392763279;
                    break;
                case 120:
                    i = 2142374998;
                    break;
                case 121:
                    i = 798871219;
                    break;
                case 122:
                    i = 2057316668;
                    break;
                case 123:
                    i = 115060856;
                    break;
                case 124:
                    i = -606702854;
                    break;
                case 125:
                    i = 565785481;
                    break;
                case 126:
                    i = -351850519;
                    break;
                case 127:
                    i = 2091227094;
                    break;
                case 128:
                    i = 1412012205;
                    break;
                case 129:
                    i = 1417835920;
                    break;
                case 130:
                    i = 53229920;
                    break;
                case 131:
                    i = -1743298763;
                    break;
                case 132:
                    i = -907240474;
                    break;
                case 133:
                    i = 1356961096;
                    break;
                case 134:
                    i = -468024199;
                    break;
                case 135:
                    i = 40510319;
                    break;
                case 136:
                    i = 1379665745;
                    break;
                case 137:
                    i = -548417934;
                    break;
                case 138:
                    i = 985388090;
                    break;
                case 139:
                    i = -893179591;
                    break;
                case 140:
                    i = -958345150;
                    break;
                case 141:
                    i = 1215716107;
                    break;
                case 142:
                    i = -1632163034;
                    break;
                case 143:
                    i = 1956054995;
                    break;
                case 144:
                    i = 2120805348;
                    break;
                case 145:
                    i = -785618819;
                    break;
                case 146:
                    i = 1375545112;
                    break;
                case 147:
                    i = 799464294;
                    break;
                case 148:
                    i = -1411883986;
                    break;
                case 149:
                    i = 582380107;
                    break;
                case 150:
                    i = -1435438416;
                    break;
                case 151:
                    i = 487415547;
                    break;
                case 152:
                    i = 1509738930;
                    break;
                case 153:
                    i = 92892880;
                    break;
                case 154:
                    i = 580388839;
                    break;
                case 155:
                    i = -1412692239;
                    break;
                case 156:
                    i = 1685780295;
                    break;
                case 157:
                    i = -1745283478;
                    break;
                case 158:
                    i = -1238750272;
                    break;
                case 159:
                    i = -1952017074;
                    break;
                case 160:
                    i = 172926425;
                    break;
                case 161:
                    i = -1822468649;
                    break;
                case 162:
                    i = 519988251;
                    break;
                case 163:
                    i = 1763556824;
                    break;
                case 164:
                    i = 1609219923;
                    break;
                case 165:
                    i = 498670893;
                    break;
                case 166:
                    i = 90754695;
                    break;
                case 167:
                    i = 1866445716;
                    break;
                case 168:
                    i = -1146036145;
                    break;
                case 169:
                    i = 1940101512;
                    break;
                case 170:
                    i = -1075277835;
                    break;
                case 171:
                    i = 1712318374;
                    break;
                case 172:
                    i = 1129611199;
                    break;
                case 173:
                    i = -1957059236;
                    break;
                case 174:
                    i = -1069261019;
                    break;
                case 175:
                    i = -1934282509;
                    break;
                case 176:
                    i = -1523619619;
                    break;
                case 177:
                    i = -720795041;
                    break;
                case 178:
                    i = -349747302;
                    break;
                case 179:
                    i = 128983496;
                    break;
                case 180:
                    i = 986857813;
                    break;
                case 181:
                    i = -606645054;
                    break;
                case 182:
                    i = 1781967260;
                    break;
                case 183:
                    i = -883859026;
                    break;
                case 184:
                    i = -613074774;
                    break;
                case 185:
                    i = -1251989833;
                    break;
                case 186:
                    i = -625631165;
                    break;
                case 187:
                    i = 1539452208;
                    break;
                case 188:
                    i = 1654274211;
                    break;
                case 189:
                    i = -1747487735;
                    break;
                case 190:
                    i = 1264143544;
                    break;
                case 191:
                    i = -59806610;
                    break;
                case 192:
                    i = -764206538;
                    break;
                case 193:
                    i = 1360988072;
                    break;
                case 194:
                    i = 1043640779;
                    break;
                case 195:
                    i = 181006751;
                    break;
                case 196:
                    i = 1202976372;
                    break;
                case 197:
                    i = -1345902440;
                    break;
                case 198:
                    i = -1093004284;
                    break;
                case 199:
                    i = 978638202;
                    break;
                case 200:
                    i = 111276418;
                    break;
                case 201:
                    i = -1175166553;
                    break;
                case 202:
                    i = -1405411947;
                    break;
                case 203:
                    i = 1411713950;
                    break;
                case 204:
                    i = 1823339619;
                    break;
                case 205:
                    i = 301772382;
                    break;
                case 206:
                    i = 682632108;
                    break;
                case 207:
                    i = 2021888771;
                    break;
                case 208:
                    i = -939927618;
                    break;
                case 209:
                    i = 1835404370;
                    break;
                case 210:
                    i = -64856380;
                    break;
                case 211:
                    i = -795480374;
                    break;
                case 212:
                    i = 336422325;
                    break;
                case 213:
                    i = 353155034;
                    break;
                case 214:
                    i = -874779118;
                    break;
                case 215:
                    i = 637975296;
                    break;
                case 216:
                    i = -1980159158;
                    break;
                case 217:
                    i = 349675563;
                    break;
                case 218:
                    i = -868487249;
                    break;
                case 219:
                    i = 568497970;
                    break;
                case 220:
                    i = 1332895670;
                    break;
                case 221:
                    i = -490354332;
                    break;
                case 222:
                    i = -641988566;
                    break;
                case 223:
                    i = -1870940555;
                    break;
                case 224:
                    i = 1834252122;
                    break;
                case 225:
                    i = -1333287134;
                    break;
                case 226:
                    i = 1268266676;
                    break;
                case 227:
                    i = 677955515;
                    break;
                case 228:
                    i = 2007650155;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1820571090;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -633292803;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 215616945;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -248915722;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1331024323;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1506365527;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -775300657;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1087716028;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 365762745;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -66558095;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -918831846;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -623793395;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 493111650;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 843816184;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 370155849;
                    break;
                case 244:
                    i = -2052160617;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 778893097;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -223421050;
                    break;
                case 247:
                    i = -1859640354;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1822854015;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 65407689;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 612245964;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1123015821;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1894705782;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1988470281;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -925284620;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1138527012;
                    break;
                default:
                    i = -178347124;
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
            f152a = objArr;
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
        if (count != 1) {
            return null;
        }
        String lowerCase = ((String) seperated.getLast()).toLowerCase();
        ArrayList arrayList = new ArrayList();
        for (String str : List.of((String) a((char) (-1337458688)), (String) a((char) 457244673))) {
            if (lowerCase.equalsIgnoreCase(Addon.a() + "fakeplayer") || str.toLowerCase().startsWith(lowerCase)) {
                arrayList.add(str);
            }
        }
        String[] strArr = new String[arrayList.size()];
        int i = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i2 = i;
            i++;
            strArr[i2] = (String) it.next();
        }
        return strArr;
    }

    private static Object a(char c) {
        return ((Object[]) f152a)[c];
    }
}
