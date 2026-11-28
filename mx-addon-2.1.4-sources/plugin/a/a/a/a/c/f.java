package a.a.a.a.c;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/c/f.class */
public final class f {
    public static final f oa;
    public static final f ob;
    public static final f nZ;
    public static final f nY;
    private static final /* synthetic */ f[] oc;
    static Object od;

    private f(String str, int i) {
        super(str, i);
    }

    private static /* synthetic */ f[] bK() {
        return new f[]{nY, nZ, oa, ob};
    }

    public static f valueOf(String name) {
        return (f) Enum.valueOf(f.class, name);
    }

    public static f[] values() {
        return (f[]) oc.clone();
    }

    static {
        int i;
        byte[] bytes = "÷:\u0085\u009c£\u0091\u0081\u0099Cq\u000bTiI¶,Y5õzv\u0005\u0096ùÈN9çÆPßí½£\u008c'\nª\u009d§o\u0007y]=UÄ\u0001h?}©Â=î\u0087]\u0099Ð·Vw).\u00113§}a#pð\u008c\u000e#o\u007fôt-".getBytes("ISO_8859_1");
        byte[] bytes2 = "?÷B5NØíl".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 244896545;
                    break;
                case 1:
                    i = -198931622;
                    break;
                case 2:
                    i = -2085030808;
                    break;
                case 3:
                    i = -1646512287;
                    break;
                case 4:
                    i = -1153817947;
                    break;
                case 5:
                    i = -1014798636;
                    break;
                case 6:
                    i = 1538577688;
                    break;
                case 7:
                    i = 594797446;
                    break;
                case 8:
                    i = -1604388344;
                    break;
                case 9:
                    i = 1840224651;
                    break;
                case 10:
                    i = -1177935740;
                    break;
                case 11:
                    i = 786815912;
                    break;
                case 12:
                    i = 1642133155;
                    break;
                case 13:
                    i = 1335809077;
                    break;
                case 14:
                    i = 712907107;
                    break;
                case 15:
                    i = -5011296;
                    break;
                case 16:
                    i = 172265028;
                    break;
                case 17:
                    i = -1785691503;
                    break;
                case 18:
                    i = 769512918;
                    break;
                case 19:
                    i = -680035084;
                    break;
                case 20:
                    i = 615405093;
                    break;
                case 21:
                    i = -2067200679;
                    break;
                case 22:
                    i = 694103401;
                    break;
                case 23:
                    i = -1450968829;
                    break;
                case 24:
                    i = -16963298;
                    break;
                case 25:
                    i = 1925620132;
                    break;
                case 26:
                    i = 965010698;
                    break;
                case 27:
                    i = 1249310659;
                    break;
                case 28:
                    i = 192003340;
                    break;
                case 29:
                    i = 644819585;
                    break;
                case 30:
                    i = -218966034;
                    break;
                case 31:
                    i = -435932553;
                    break;
                case 32:
                    i = 247561406;
                    break;
                case 33:
                    i = -98458213;
                    break;
                case 34:
                    i = 607515885;
                    break;
                case 35:
                    i = 303838149;
                    break;
                case 36:
                    i = 1459337416;
                    break;
                case 37:
                    i = -2105054190;
                    break;
                case 38:
                    i = -447779808;
                    break;
                case 39:
                    i = -408850041;
                    break;
                case 40:
                    i = -1366978366;
                    break;
                case 41:
                    i = -508258097;
                    break;
                case 42:
                    i = -1487838421;
                    break;
                case 43:
                    i = 2018178808;
                    break;
                case 44:
                    i = -1109258697;
                    break;
                case 45:
                    i = 1893708840;
                    break;
                case 46:
                    i = 676258506;
                    break;
                case 47:
                    i = -916055055;
                    break;
                case 48:
                    i = -1941871715;
                    break;
                case 49:
                    i = 2029319562;
                    break;
                case 50:
                    i = -976745415;
                    break;
                case 51:
                    i = 304043289;
                    break;
                case 52:
                    i = 1395344198;
                    break;
                case 53:
                    i = 1003064662;
                    break;
                case 54:
                    i = 1826009822;
                    break;
                case 55:
                    i = 1679042990;
                    break;
                case 56:
                    i = -1035613796;
                    break;
                case 57:
                    i = 1224198465;
                    break;
                case 58:
                    i = -1695626224;
                    break;
                case 59:
                    i = -1938905182;
                    break;
                case 60:
                    i = -1904516398;
                    break;
                case 61:
                    i = -1162539563;
                    break;
                case 62:
                    i = 2001307906;
                    break;
                case 63:
                    i = -185784122;
                    break;
                case 64:
                    i = 14132857;
                    break;
                case 65:
                    i = 2088692108;
                    break;
                case 66:
                    i = -347546478;
                    break;
                case 67:
                    i = -1925247262;
                    break;
                case 68:
                    i = -2036588071;
                    break;
                case 69:
                    i = -1483943189;
                    break;
                case 70:
                    i = -494088576;
                    break;
                case 71:
                    i = 1749667647;
                    break;
                case 72:
                    i = -1299483719;
                    break;
                case 73:
                    i = -1815594931;
                    break;
                case 74:
                    i = 290650997;
                    break;
                case 75:
                    i = 1014468912;
                    break;
                case 76:
                    i = -260420738;
                    break;
                case 77:
                    i = -1075506971;
                    break;
                case 78:
                    i = 206304074;
                    break;
                case 79:
                    i = 2086868780;
                    break;
                case 80:
                    i = 1964709440;
                    break;
                case 81:
                    i = -1269761489;
                    break;
                case 82:
                    i = 1469673045;
                    break;
                case 83:
                    i = 1279968427;
                    break;
                case 84:
                    i = -571310243;
                    break;
                case 85:
                    i = -1823495235;
                    break;
                case 86:
                    i = -966552278;
                    break;
                case 87:
                    i = 1525609910;
                    break;
                case 88:
                    i = -38795865;
                    break;
                case 89:
                    i = -117491421;
                    break;
                case 90:
                    i = -257768742;
                    break;
                case 91:
                    i = 673055231;
                    break;
                case 92:
                    i = -1996012759;
                    break;
                case 93:
                    i = -127440704;
                    break;
                case 94:
                    i = 1017017488;
                    break;
                case 95:
                    i = -1166896556;
                    break;
                case 96:
                    i = -1529101896;
                    break;
                case 97:
                    i = -2090649675;
                    break;
                case 98:
                    i = -2072416748;
                    break;
                case 99:
                    i = 1190080219;
                    break;
                case 100:
                    i = -1319478301;
                    break;
                case 101:
                    i = 40117262;
                    break;
                case 102:
                    i = 2033069924;
                    break;
                case 103:
                    i = 309076176;
                    break;
                case 104:
                    i = 1673042111;
                    break;
                case 105:
                    i = -1291650577;
                    break;
                case 106:
                    i = -1159841418;
                    break;
                case 107:
                    i = 2088442434;
                    break;
                case 108:
                    i = 855867278;
                    break;
                case 109:
                    i = -112581796;
                    break;
                case 110:
                    i = 361356179;
                    break;
                case 111:
                    i = -273269980;
                    break;
                case 112:
                    i = 15516055;
                    break;
                case 113:
                    i = -740174883;
                    break;
                case 114:
                    i = 1080915665;
                    break;
                case 115:
                    i = -1968807708;
                    break;
                case 116:
                    i = -2028055521;
                    break;
                case 117:
                    i = 1191603514;
                    break;
                case 118:
                    i = -258185901;
                    break;
                case 119:
                    i = 13030935;
                    break;
                case 120:
                    i = -1987461652;
                    break;
                case 121:
                    i = -910814233;
                    break;
                case 122:
                    i = -2076110971;
                    break;
                case 123:
                    i = 585819175;
                    break;
                case 124:
                    i = -810959752;
                    break;
                case 125:
                    i = -2079703859;
                    break;
                case 126:
                    i = 913097597;
                    break;
                case 127:
                    i = 61587440;
                    break;
                case 128:
                    i = -150859618;
                    break;
                case 129:
                    i = -1182878751;
                    break;
                case 130:
                    i = -757505825;
                    break;
                case 131:
                    i = -36971604;
                    break;
                case 132:
                    i = -376276987;
                    break;
                case 133:
                    i = -835226920;
                    break;
                case 134:
                    i = -1599473891;
                    break;
                case 135:
                    i = 1508290474;
                    break;
                case 136:
                    i = 279922715;
                    break;
                case 137:
                    i = 2003508912;
                    break;
                case 138:
                    i = -2108236538;
                    break;
                case 139:
                    i = -1399693133;
                    break;
                case 140:
                    i = -1056763188;
                    break;
                case 141:
                    i = 1563438861;
                    break;
                case 142:
                    i = -1698373297;
                    break;
                case 143:
                    i = -1467291545;
                    break;
                case 144:
                    i = 748835400;
                    break;
                case 145:
                    i = -1958280061;
                    break;
                case 146:
                    i = -1689349075;
                    break;
                case 147:
                    i = 1339334971;
                    break;
                case 148:
                    i = -850191401;
                    break;
                case 149:
                    i = -681876088;
                    break;
                case 150:
                    i = -545135522;
                    break;
                case 151:
                    i = -1791072619;
                    break;
                case 152:
                    i = 1891115830;
                    break;
                case 153:
                    i = -237224654;
                    break;
                case 154:
                    i = -926715536;
                    break;
                case 155:
                    i = 1804178625;
                    break;
                case 156:
                    i = 724549438;
                    break;
                case 157:
                    i = 1127254526;
                    break;
                case 158:
                    i = 959206933;
                    break;
                case 159:
                    i = 1660986873;
                    break;
                case 160:
                    i = -1708348522;
                    break;
                case 161:
                    i = 1576846204;
                    break;
                case 162:
                    i = 1628330900;
                    break;
                case 163:
                    i = -1481948872;
                    break;
                case 164:
                    i = 1154981743;
                    break;
                case 165:
                    i = -1868804058;
                    break;
                case 166:
                    i = 1221968616;
                    break;
                case 167:
                    i = -338106112;
                    break;
                case 168:
                    i = 522591804;
                    break;
                case 169:
                    i = -1608077134;
                    break;
                case 170:
                    i = 146743322;
                    break;
                case 171:
                    i = 1789500297;
                    break;
                case 172:
                    i = 1501822647;
                    break;
                case 173:
                    i = -1634699245;
                    break;
                case 174:
                    i = -1672807027;
                    break;
                case 175:
                    i = 919479345;
                    break;
                case 176:
                    i = -1292727791;
                    break;
                case 177:
                    i = 133453323;
                    break;
                case 178:
                    i = -943707102;
                    break;
                case 179:
                    i = -516953937;
                    break;
                case 180:
                    i = 2119779967;
                    break;
                case 181:
                    i = 1360045906;
                    break;
                case 182:
                    i = -441906957;
                    break;
                case 183:
                    i = -1278581394;
                    break;
                case 184:
                    i = -755909369;
                    break;
                case 185:
                    i = 113926765;
                    break;
                case 186:
                    i = 1749489641;
                    break;
                case 187:
                    i = 889108531;
                    break;
                case 188:
                    i = -461844037;
                    break;
                case 189:
                    i = -1001498596;
                    break;
                case 190:
                    i = -625229879;
                    break;
                case 191:
                    i = -112469431;
                    break;
                case 192:
                    i = 124091488;
                    break;
                case 193:
                    i = 393614132;
                    break;
                case 194:
                    i = -1638138436;
                    break;
                case 195:
                    i = 1792831851;
                    break;
                case 196:
                    i = 1225656481;
                    break;
                case 197:
                    i = -375007571;
                    break;
                case 198:
                    i = 496001147;
                    break;
                case 199:
                    i = -1174053375;
                    break;
                case 200:
                    i = -257815555;
                    break;
                case 201:
                    i = -223511430;
                    break;
                case 202:
                    i = -972969110;
                    break;
                case 203:
                    i = -1646369705;
                    break;
                case 204:
                    i = 1970328381;
                    break;
                case 205:
                    i = -477214817;
                    break;
                case 206:
                    i = -1830429286;
                    break;
                case 207:
                    i = -1966040823;
                    break;
                case 208:
                    i = 240713283;
                    break;
                case 209:
                    i = 1688459106;
                    break;
                case 210:
                    i = -45574667;
                    break;
                case 211:
                    i = 344749644;
                    break;
                case 212:
                    i = -1632151194;
                    break;
                case 213:
                    i = 1171181387;
                    break;
                case 214:
                    i = -1234896315;
                    break;
                case 215:
                    i = -74205580;
                    break;
                case 216:
                    i = 1811441398;
                    break;
                case 217:
                    i = -1406930814;
                    break;
                case 218:
                    i = -19486905;
                    break;
                case 219:
                    i = -90087968;
                    break;
                case 220:
                    i = 1162938958;
                    break;
                case 221:
                    i = -141905061;
                    break;
                case 222:
                    i = -808827284;
                    break;
                case 223:
                    i = 2013043502;
                    break;
                case 224:
                    i = 39339514;
                    break;
                case 225:
                    i = 669160307;
                    break;
                case 226:
                    i = 1756223602;
                    break;
                case 227:
                    i = 1617518744;
                    break;
                case 228:
                    i = -293273243;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -722034738;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1735120851;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1597227996;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1406118934;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 989532667;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 171679206;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 2130819076;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1293044904;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1456007876;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -70983146;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1008167238;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1054641;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1110976090;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1811618959;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 653947729;
                    break;
                case 244:
                    i = 642509559;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1974925663;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -990831959;
                    break;
                case 247:
                    i = 1348034290;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1070812240;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 76094065;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 36976843;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1390612300;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1907681284;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1198413415;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1178723599;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -600258361;
                    break;
                default:
                    i = -758343895;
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
            od = objArr;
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
        nY = new f((String) bL((char) (-363134976)), 0);
        nZ = new f((String) bL((char) (-910884863)), 1);
        oa = new f((String) bL((char) 2077360130), 2);
        ob = new f((String) bL((char) 2114191363), 3);
        oc = bK();
    }

    private static Object bL(char c) {
        return ((Object[]) od)[c];
    }
}
