package a.a.a.b.a.b.a;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/a/d.class */
public final class d {
    public static final d ot;
    public static final d os;
    private static final /* synthetic */ d[] ov;
    public static final d ou;
    static Object ow;

    private d(String str, int i) {
        super(str, i);
    }

    private static /* synthetic */ d[] bP() {
        return new d[]{os, ot, ou};
    }

    public static d valueOf(String name) {
        return (d) Enum.valueOf(d.class, name);
    }

    public static d[] values() {
        return (d[]) ov.clone();
    }

    static {
        int i;
        byte[] bytes = "L\u008aE1Ë#d\t£->\u008cÈÑ]>éö*ºêÃ0ª\u009a±\u0099E£@>\u0002ÌQ\u008d» ù^*Sã%¢¼\u0082\u001bi÷ß\u0011%\tÍá\u0013".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0094«_n2ÁN£".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -109540384;
                    break;
                case 1:
                    i = 1186730911;
                    break;
                case 2:
                    i = 1195610228;
                    break;
                case 3:
                    i = 1081017306;
                    break;
                case 4:
                    i = 1691804381;
                    break;
                case 5:
                    i = -954890362;
                    break;
                case 6:
                    i = 1944190937;
                    break;
                case 7:
                    i = -75112549;
                    break;
                case 8:
                    i = -1305856081;
                    break;
                case 9:
                    i = 1750088271;
                    break;
                case 10:
                    i = 2068485794;
                    break;
                case 11:
                    i = 2095830760;
                    break;
                case 12:
                    i = 274026442;
                    break;
                case 13:
                    i = 1585111522;
                    break;
                case 14:
                    i = 2084769671;
                    break;
                case 15:
                    i = 1944162827;
                    break;
                case 16:
                    i = -8806988;
                    break;
                case 17:
                    i = 1056056014;
                    break;
                case 18:
                    i = -688543802;
                    break;
                case 19:
                    i = 1325006268;
                    break;
                case 20:
                    i = -88277917;
                    break;
                case 21:
                    i = 1041254503;
                    break;
                case 22:
                    i = 1840122946;
                    break;
                case 23:
                    i = 500376650;
                    break;
                case 24:
                    i = -2005308555;
                    break;
                case 25:
                    i = 1077468468;
                    break;
                case 26:
                    i = -478478922;
                    break;
                case 27:
                    i = -1306439875;
                    break;
                case 28:
                    i = -196787583;
                    break;
                case 29:
                    i = -770135305;
                    break;
                case 30:
                    i = 1357094934;
                    break;
                case 31:
                    i = 430512537;
                    break;
                case 32:
                    i = 1413771657;
                    break;
                case 33:
                    i = 677905175;
                    break;
                case 34:
                    i = -1941186216;
                    break;
                case 35:
                    i = 995910431;
                    break;
                case 36:
                    i = -1894140352;
                    break;
                case 37:
                    i = -1643745077;
                    break;
                case 38:
                    i = 1267932629;
                    break;
                case 39:
                    i = 1016688464;
                    break;
                case 40:
                    i = -606538978;
                    break;
                case 41:
                    i = -719063414;
                    break;
                case 42:
                    i = 858621972;
                    break;
                case 43:
                    i = 1204452917;
                    break;
                case 44:
                    i = 130678071;
                    break;
                case 45:
                    i = 1184740006;
                    break;
                case 46:
                    i = -2068887978;
                    break;
                case 47:
                    i = -23611335;
                    break;
                case 48:
                    i = -1327657897;
                    break;
                case 49:
                    i = 519600724;
                    break;
                case 50:
                    i = -138512907;
                    break;
                case 51:
                    i = -423342820;
                    break;
                case 52:
                    i = 2108438774;
                    break;
                case 53:
                    i = 1404941235;
                    break;
                case 54:
                    i = 1289760464;
                    break;
                case 55:
                    i = 1156250025;
                    break;
                case 56:
                    i = 921803049;
                    break;
                case 57:
                    i = -1146381156;
                    break;
                case 58:
                    i = 232345392;
                    break;
                case 59:
                    i = 1524461772;
                    break;
                case 60:
                    i = -252445943;
                    break;
                case 61:
                    i = 426487786;
                    break;
                case 62:
                    i = 1805919943;
                    break;
                case 63:
                    i = -743613811;
                    break;
                case 64:
                    i = 1063993206;
                    break;
                case 65:
                    i = -1198070049;
                    break;
                case 66:
                    i = 982006827;
                    break;
                case 67:
                    i = 882693193;
                    break;
                case 68:
                    i = -1300244555;
                    break;
                case 69:
                    i = -788989362;
                    break;
                case 70:
                    i = 837924591;
                    break;
                case 71:
                    i = -1952469464;
                    break;
                case 72:
                    i = -1314588610;
                    break;
                case 73:
                    i = 159443621;
                    break;
                case 74:
                    i = 326771282;
                    break;
                case 75:
                    i = -654975813;
                    break;
                case 76:
                    i = -1348505818;
                    break;
                case 77:
                    i = 1818127909;
                    break;
                case 78:
                    i = 2070719185;
                    break;
                case 79:
                    i = 486195737;
                    break;
                case 80:
                    i = -868436689;
                    break;
                case 81:
                    i = -38726602;
                    break;
                case 82:
                    i = 1764488197;
                    break;
                case 83:
                    i = -1127456904;
                    break;
                case 84:
                    i = 1247028904;
                    break;
                case 85:
                    i = 388443204;
                    break;
                case 86:
                    i = 394277217;
                    break;
                case 87:
                    i = -2094497988;
                    break;
                case 88:
                    i = -169439910;
                    break;
                case 89:
                    i = 708301545;
                    break;
                case 90:
                    i = 1480073179;
                    break;
                case 91:
                    i = -1106415837;
                    break;
                case 92:
                    i = 1020154518;
                    break;
                case 93:
                    i = -1450924395;
                    break;
                case 94:
                    i = 737151116;
                    break;
                case 95:
                    i = 1888411892;
                    break;
                case 96:
                    i = -2034957812;
                    break;
                case 97:
                    i = 2107968577;
                    break;
                case 98:
                    i = -629278527;
                    break;
                case 99:
                    i = -903416090;
                    break;
                case 100:
                    i = 1562970289;
                    break;
                case 101:
                    i = -1956248760;
                    break;
                case 102:
                    i = 45266563;
                    break;
                case 103:
                    i = -858345327;
                    break;
                case 104:
                    i = 1828243975;
                    break;
                case 105:
                    i = -1096357624;
                    break;
                case 106:
                    i = 1427325655;
                    break;
                case 107:
                    i = 1894260269;
                    break;
                case 108:
                    i = -190417871;
                    break;
                case 109:
                    i = -1498626061;
                    break;
                case 110:
                    i = 1562827029;
                    break;
                case 111:
                    i = -1957159075;
                    break;
                case 112:
                    i = 320484712;
                    break;
                case 113:
                    i = -1404377318;
                    break;
                case 114:
                    i = -1942895131;
                    break;
                case 115:
                    i = 437555136;
                    break;
                case 116:
                    i = -1007764030;
                    break;
                case 117:
                    i = 282646906;
                    break;
                case 118:
                    i = -688553376;
                    break;
                case 119:
                    i = 1788290627;
                    break;
                case 120:
                    i = 1980636930;
                    break;
                case 121:
                    i = 1406877034;
                    break;
                case 122:
                    i = -1701646223;
                    break;
                case 123:
                    i = 1395947162;
                    break;
                case 124:
                    i = -1139570463;
                    break;
                case 125:
                    i = 96849023;
                    break;
                case 126:
                    i = 456369210;
                    break;
                case 127:
                    i = -1594247489;
                    break;
                case 128:
                    i = -297244377;
                    break;
                case 129:
                    i = -174941994;
                    break;
                case 130:
                    i = 99323778;
                    break;
                case 131:
                    i = 309026940;
                    break;
                case 132:
                    i = -363203566;
                    break;
                case 133:
                    i = -1504478089;
                    break;
                case 134:
                    i = -1365996402;
                    break;
                case 135:
                    i = 371309638;
                    break;
                case 136:
                    i = -951184820;
                    break;
                case 137:
                    i = -23061242;
                    break;
                case 138:
                    i = -830894403;
                    break;
                case 139:
                    i = -631248768;
                    break;
                case 140:
                    i = 319634278;
                    break;
                case 141:
                    i = -1357642345;
                    break;
                case 142:
                    i = -641764476;
                    break;
                case 143:
                    i = -1953171885;
                    break;
                case 144:
                    i = 1682493509;
                    break;
                case 145:
                    i = 875938191;
                    break;
                case 146:
                    i = 1674956095;
                    break;
                case 147:
                    i = 1652436257;
                    break;
                case 148:
                    i = -35923954;
                    break;
                case 149:
                    i = 72939595;
                    break;
                case 150:
                    i = -820374640;
                    break;
                case 151:
                    i = 43814958;
                    break;
                case 152:
                    i = 1514031271;
                    break;
                case 153:
                    i = 681242621;
                    break;
                case 154:
                    i = -1115944508;
                    break;
                case 155:
                    i = -971038530;
                    break;
                case 156:
                    i = -2071904281;
                    break;
                case 157:
                    i = -2110132182;
                    break;
                case 158:
                    i = 2140822797;
                    break;
                case 159:
                    i = -1064920071;
                    break;
                case 160:
                    i = -1697855027;
                    break;
                case 161:
                    i = 2021491065;
                    break;
                case 162:
                    i = 1908067067;
                    break;
                case 163:
                    i = 1147050900;
                    break;
                case 164:
                    i = 180233475;
                    break;
                case 165:
                    i = -126980764;
                    break;
                case 166:
                    i = -1301205397;
                    break;
                case 167:
                    i = -1917628304;
                    break;
                case 168:
                    i = -2070962747;
                    break;
                case 169:
                    i = 469434473;
                    break;
                case 170:
                    i = -1979880040;
                    break;
                case 171:
                    i = 1235898238;
                    break;
                case 172:
                    i = 618748797;
                    break;
                case 173:
                    i = -1693122032;
                    break;
                case 174:
                    i = -610263716;
                    break;
                case 175:
                    i = 790109790;
                    break;
                case 176:
                    i = 1888283473;
                    break;
                case 177:
                    i = 1276920653;
                    break;
                case 178:
                    i = -6146782;
                    break;
                case 179:
                    i = -749503068;
                    break;
                case 180:
                    i = -664587163;
                    break;
                case 181:
                    i = 2059524379;
                    break;
                case 182:
                    i = -573810172;
                    break;
                case 183:
                    i = -1524461020;
                    break;
                case 184:
                    i = 508504521;
                    break;
                case 185:
                    i = 448614620;
                    break;
                case 186:
                    i = 1087271662;
                    break;
                case 187:
                    i = 1018003441;
                    break;
                case 188:
                    i = 274038768;
                    break;
                case 189:
                    i = -949061219;
                    break;
                case 190:
                    i = 1541446258;
                    break;
                case 191:
                    i = 1847919493;
                    break;
                case 192:
                    i = 848042325;
                    break;
                case 193:
                    i = -535063969;
                    break;
                case 194:
                    i = -655183080;
                    break;
                case 195:
                    i = 746792248;
                    break;
                case 196:
                    i = -1784017518;
                    break;
                case 197:
                    i = -1155207571;
                    break;
                case 198:
                    i = 2135953847;
                    break;
                case 199:
                    i = -440984803;
                    break;
                case 200:
                    i = -696558418;
                    break;
                case 201:
                    i = 243557768;
                    break;
                case 202:
                    i = 1559301630;
                    break;
                case 203:
                    i = -1460871254;
                    break;
                case 204:
                    i = 428986019;
                    break;
                case 205:
                    i = 176172403;
                    break;
                case 206:
                    i = 537690272;
                    break;
                case 207:
                    i = -575396124;
                    break;
                case 208:
                    i = 1748930658;
                    break;
                case 209:
                    i = -773987155;
                    break;
                case 210:
                    i = 118975715;
                    break;
                case 211:
                    i = 1322366240;
                    break;
                case 212:
                    i = -1502186040;
                    break;
                case 213:
                    i = -1571037645;
                    break;
                case 214:
                    i = 193024508;
                    break;
                case 215:
                    i = -1195297169;
                    break;
                case 216:
                    i = 385680621;
                    break;
                case 217:
                    i = 503585266;
                    break;
                case 218:
                    i = 56622219;
                    break;
                case 219:
                    i = 1235032043;
                    break;
                case 220:
                    i = 441496577;
                    break;
                case 221:
                    i = 1263361964;
                    break;
                case 222:
                    i = -1071266213;
                    break;
                case 223:
                    i = -1585114182;
                    break;
                case 224:
                    i = 932509228;
                    break;
                case 225:
                    i = 1949592684;
                    break;
                case 226:
                    i = 1219074831;
                    break;
                case 227:
                    i = -286036029;
                    break;
                case 228:
                    i = 593297497;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -2067780333;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1400386552;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -184811028;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 419718194;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1258197433;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -2466501;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -781216305;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1770983021;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1966110085;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1618233522;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1718530119;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 569077208;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -913773356;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -434232917;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1263336449;
                    break;
                case 244:
                    i = -596434504;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 53969106;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -858360365;
                    break;
                case 247:
                    i = -941048822;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 181027294;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -874096226;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -877447248;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 206757998;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1565020678;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1056387089;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -339849216;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1115575903;
                    break;
                default:
                    i = 450666639;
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
            ow = objArr;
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
        os = new d((String) bQ((char) (-1534853120)), 0);
        ot = new d((String) bQ((char) 842137601), 1);
        ou = new d((String) bQ((char) 1061683202), 2);
        ov = bP();
    }

    private static Object bQ(char c) {
        return ((Object[]) ow)[c];
    }
}
