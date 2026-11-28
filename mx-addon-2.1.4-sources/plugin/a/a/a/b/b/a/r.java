package a.a.a.b.b.a;

import a.a.a.c.a.C0183f;
import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1802;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/r.class */
public class r extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f154a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            C0183f.hr = new a.a.a.b.c.f.a(new a.a.a.b.c.f.a.a(Addon.i));
        }
        String str = parameters[0];
        byte b = -1;
        switch (str.hashCode()) {
            case -934610812:
                if (str.equals((String) a((char) (-2146828284)))) {
                    b = 4;
                }
                break;
            case 96417:
                if (str.equals((String) a((char) (-1425670141)))) {
                    b = 3;
                }
                break;
            case 3322014:
                if (str.equals((String) a((char) (-1714094078)))) {
                    b = 2;
                }
                break;
            case 94746189:
                if (str.equals((String) a((char) (-15204351)))) {
                    b = 1;
                }
                break;
            case 108404047:
                if (str.equals((String) a((char) (-81068032)))) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
                Addon.i.F();
                Addon.i.I(class_1802.field_22022.method_7876());
                Addon.i.I(class_1802.field_22024.method_7876());
                Addon.i.I(class_1802.field_22027.method_7876());
                Addon.i.I(class_1802.field_22028.method_7876());
                Addon.i.I(class_1802.field_22029.method_7876());
                Addon.i.I(class_1802.field_22030.method_7876());
                Addon.i.I(class_1802.field_8281.method_7876());
                Addon.i.I(class_1802.field_8466.method_7876());
                Addon.i.I(class_1802.field_8634.method_7876());
                Addon.i.I(class_1802.field_8367.method_7876());
                Addon.i.I(class_1802.field_8287.method_7876());
                Addon.i.I(class_1802.field_8786.method_7876());
                Addon.i.I(class_1802.field_8574.method_7876());
                Addon.i.I(class_1802.field_8436.method_7876());
                Addon.i.I(class_1802.field_8288.method_7876());
                Addon.i.I(class_1802.field_8301.method_7876());
                Addon.i.I(class_1802.field_8833.method_7876());
                Addon.i.I(class_1802.field_8884.method_7876());
                Addon.i.I(class_1802.field_8249.method_7876());
                Addon.i.I(class_1802.field_8105.method_7876());
                Addon.i.I(class_1802.field_8793.method_7876());
                Addon.i.I(class_1802.field_8801.method_7876());
                Addon.i.I(class_1802.field_23141.method_7876());
                Addon.i.I(class_1802.field_8782.method_7876());
                EF((String) a((char) 2049900549));
                break;
            case 1:
                Addon.i.E().clear();
                EF((String) a((char) (-1765212154)));
                break;
            case 2:
                if (!Addon.i.E().isEmpty()) {
                    Iterator it = Addon.i.E().iterator();
                    while (it.hasNext()) {
                        EF("§a" + ((String) it.next()));
                    }
                } else {
                    EF((String) a((char) 693829639));
                }
                break;
            case 3:
                if (parameters.length != 2) {
                    EE();
                } else {
                    Addon.i.I(parameters[1]);
                    EF("§f" + parameters[1] + (Addon.i.Y(parameters[1]) ? (String) a((char) (-90505208)) : (String) a((char) (-7864311))));
                }
                break;
            case 4:
                if (parameters.length != 2) {
                    EE();
                } else {
                    Addon.i.H(parameters[1]);
                    EF("§f" + parameters[1] + (Addon.i.Y(parameters[1]) ? (String) a((char) (-1974861816)) : (String) a((char) 1763573769)));
                }
                break;
            default:
                if (parameters.length != 1) {
                    EE();
                } else {
                    EF("§f" + parameters[0] + (Addon.i.Y(parameters[0]) ? (String) a((char) (-753729526)) : (String) a((char) (-265486325))));
                }
                break;
        }
    }

    public r() {
        super((String) a((char) (-904855540)), (String) a((char) (-2011561971)));
    }

    static {
        int i;
        byte[] bytes = "\n§\u0082äèÝ?ëqJô\"Mì\u001b\u0013\u001a\u001a\u0090Ê\u0085túÛ\u0090·]7®Uúg\u0010.¯i\u0001\r\u0082øõÖrãwæÏSG~:ZÎ\u008c\u00026°\u0090RcUÊ$\u008cB$T\u0004\u0011xQ\u001b\u001f&\u0003¶\u000b\u009e±\u0007õ:\u0096\u007f½YügeÀ@ËKD\u0088{2S=õ¥¦É\u0003´\u009aÑ\u009a#Ï¢Uþ¤\u0019±½UÆfÔÀ¦\u000fæë`gMm$¢\u00031\u0090¬\u001d(Ìh.ÌáT\u0014fÍuÚ>jìæaGi\fHü\u0004\b`\u0005\u009fÓSxÔ\n\fÙpQ\u007f\u0092Sô ×GkäC\u009a\u008aØ]µçl\u0012\u001e\u001dÍeñC.m¼8ç\u008f¬\u0087½§\u0015\u0094{\u0085Áó\u000ef\u0010R\u009a[û$îWõX\u009f\u0097\u009d!\u0085ÒkO¢\u0089ñ\u0005i[ÑñÐg6Â¥\t,ZÇ/à\u0004\u007f\u009dµê\u009b¿¹Q\"<Áº\u0093^\b2K_vòÊ\u0092Ø0]=\u001ef3\u0099´m×\u0085\u0018".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0098Úl'\u0088\u009c\u000b\b".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1375218545;
                    break;
                case 1:
                    i = -732568469;
                    break;
                case 2:
                    i = 1001055063;
                    break;
                case 3:
                    i = -495651376;
                    break;
                case 4:
                    i = 22132992;
                    break;
                case 5:
                    i = 925557351;
                    break;
                case 6:
                    i = -263292983;
                    break;
                case 7:
                    i = 569440741;
                    break;
                case 8:
                    i = -2009381551;
                    break;
                case 9:
                    i = 2020828683;
                    break;
                case 10:
                    i = -607935665;
                    break;
                case 11:
                    i = 641698795;
                    break;
                case 12:
                    i = -383879177;
                    break;
                case 13:
                    i = 1288359687;
                    break;
                case 14:
                    i = 1651427548;
                    break;
                case 15:
                    i = 202619840;
                    break;
                case 16:
                    i = -1870750152;
                    break;
                case 17:
                    i = 747148935;
                    break;
                case 18:
                    i = -212744917;
                    break;
                case 19:
                    i = 52995367;
                    break;
                case 20:
                    i = 665863575;
                    break;
                case 21:
                    i = -2093199413;
                    break;
                case 22:
                    i = 1653617896;
                    break;
                case 23:
                    i = 56695207;
                    break;
                case 24:
                    i = 1025041145;
                    break;
                case 25:
                    i = 95587762;
                    break;
                case 26:
                    i = -1036710749;
                    break;
                case 27:
                    i = 1634328721;
                    break;
                case 28:
                    i = -1695761117;
                    break;
                case 29:
                    i = 1188721649;
                    break;
                case 30:
                    i = -766951656;
                    break;
                case 31:
                    i = 736067425;
                    break;
                case 32:
                    i = -1338165430;
                    break;
                case 33:
                    i = -1523919371;
                    break;
                case 34:
                    i = -1339997678;
                    break;
                case 35:
                    i = -2001634972;
                    break;
                case 36:
                    i = 1686767238;
                    break;
                case 37:
                    i = 815867804;
                    break;
                case 38:
                    i = 1791074294;
                    break;
                case 39:
                    i = 1133148183;
                    break;
                case 40:
                    i = -1607719074;
                    break;
                case 41:
                    i = -731664425;
                    break;
                case 42:
                    i = -577178846;
                    break;
                case 43:
                    i = 849731266;
                    break;
                case 44:
                    i = 1545175529;
                    break;
                case 45:
                    i = 833855746;
                    break;
                case 46:
                    i = -1647312691;
                    break;
                case 47:
                    i = -1393515483;
                    break;
                case 48:
                    i = 99389723;
                    break;
                case 49:
                    i = 2071146254;
                    break;
                case 50:
                    i = -1219054032;
                    break;
                case 51:
                    i = -1143174593;
                    break;
                case 52:
                    i = -770996619;
                    break;
                case 53:
                    i = -1118919031;
                    break;
                case 54:
                    i = 1742688947;
                    break;
                case 55:
                    i = 170524056;
                    break;
                case 56:
                    i = 1501475303;
                    break;
                case 57:
                    i = 1054287707;
                    break;
                case 58:
                    i = 1432814166;
                    break;
                case 59:
                    i = 1885222228;
                    break;
                case 60:
                    i = -1010945918;
                    break;
                case 61:
                    i = -992961593;
                    break;
                case 62:
                    i = -302143526;
                    break;
                case 63:
                    i = -589270819;
                    break;
                case 64:
                    i = 716910404;
                    break;
                case 65:
                    i = -388242994;
                    break;
                case 66:
                    i = -1787519959;
                    break;
                case 67:
                    i = -1173204551;
                    break;
                case 68:
                    i = -790022391;
                    break;
                case 69:
                    i = 1690397171;
                    break;
                case 70:
                    i = 230074978;
                    break;
                case 71:
                    i = -1117470234;
                    break;
                case 72:
                    i = -632272362;
                    break;
                case 73:
                    i = 1110419881;
                    break;
                case 74:
                    i = -1911977315;
                    break;
                case 75:
                    i = -1465131896;
                    break;
                case 76:
                    i = 989389567;
                    break;
                case 77:
                    i = 1426337419;
                    break;
                case 78:
                    i = 1453037653;
                    break;
                case 79:
                    i = 1074382394;
                    break;
                case 80:
                    i = 1921976153;
                    break;
                case 81:
                    i = 611133666;
                    break;
                case 82:
                    i = 784768639;
                    break;
                case 83:
                    i = -470713791;
                    break;
                case 84:
                    i = -148242121;
                    break;
                case 85:
                    i = -1986215694;
                    break;
                case 86:
                    i = 1067112209;
                    break;
                case 87:
                    i = -1925192003;
                    break;
                case 88:
                    i = 603617376;
                    break;
                case 89:
                    i = 1621528349;
                    break;
                case 90:
                    i = -1613524938;
                    break;
                case 91:
                    i = -1703221613;
                    break;
                case 92:
                    i = 1685648835;
                    break;
                case 93:
                    i = -189594913;
                    break;
                case 94:
                    i = -863432358;
                    break;
                case 95:
                    i = 103479097;
                    break;
                case 96:
                    i = -1244982662;
                    break;
                case 97:
                    i = -1959030574;
                    break;
                case 98:
                    i = 956933152;
                    break;
                case 99:
                    i = 1748873724;
                    break;
                case 100:
                    i = -2034903668;
                    break;
                case 101:
                    i = 96338188;
                    break;
                case 102:
                    i = 1115548275;
                    break;
                case 103:
                    i = 212623600;
                    break;
                case 104:
                    i = 1322782012;
                    break;
                case 105:
                    i = -578541010;
                    break;
                case 106:
                    i = -1214586166;
                    break;
                case 107:
                    i = -2122101228;
                    break;
                case 108:
                    i = -1068526484;
                    break;
                case 109:
                    i = 1426123716;
                    break;
                case 110:
                    i = -68797265;
                    break;
                case 111:
                    i = 723227044;
                    break;
                case 112:
                    i = 1469636272;
                    break;
                case 113:
                    i = 622478409;
                    break;
                case 114:
                    i = -1355291687;
                    break;
                case 115:
                    i = -1474137195;
                    break;
                case 116:
                    i = -458735633;
                    break;
                case 117:
                    i = -440151704;
                    break;
                case 118:
                    i = -412227580;
                    break;
                case 119:
                    i = 1697040680;
                    break;
                case 120:
                    i = -634341309;
                    break;
                case 121:
                    i = 667685983;
                    break;
                case 122:
                    i = 301343636;
                    break;
                case 123:
                    i = -1844066450;
                    break;
                case 124:
                    i = 621038510;
                    break;
                case 125:
                    i = -1930282749;
                    break;
                case 126:
                    i = -1088210309;
                    break;
                case 127:
                    i = 1888890545;
                    break;
                case 128:
                    i = -1313464433;
                    break;
                case 129:
                    i = -92184879;
                    break;
                case 130:
                    i = 276360981;
                    break;
                case 131:
                    i = 1909055507;
                    break;
                case 132:
                    i = -899223397;
                    break;
                case 133:
                    i = 1426685233;
                    break;
                case 134:
                    i = -1888102528;
                    break;
                case 135:
                    i = -236244366;
                    break;
                case 136:
                    i = 237539899;
                    break;
                case 137:
                    i = -2002945109;
                    break;
                case 138:
                    i = -2111906672;
                    break;
                case 139:
                    i = 1102876834;
                    break;
                case 140:
                    i = -420637169;
                    break;
                case 141:
                    i = 729875728;
                    break;
                case 142:
                    i = -1208796304;
                    break;
                case 143:
                    i = -1642706823;
                    break;
                case 144:
                    i = 1321614090;
                    break;
                case 145:
                    i = -257411178;
                    break;
                case 146:
                    i = 2067123454;
                    break;
                case 147:
                    i = 1313310582;
                    break;
                case 148:
                    i = 696013064;
                    break;
                case 149:
                    i = -1089060141;
                    break;
                case 150:
                    i = 702730208;
                    break;
                case 151:
                    i = 1337781893;
                    break;
                case 152:
                    i = -122440507;
                    break;
                case 153:
                    i = 1783068722;
                    break;
                case 154:
                    i = -1250456292;
                    break;
                case 155:
                    i = 967852010;
                    break;
                case 156:
                    i = -959614493;
                    break;
                case 157:
                    i = 967214516;
                    break;
                case 158:
                    i = 1260619044;
                    break;
                case 159:
                    i = -1278606451;
                    break;
                case 160:
                    i = -1675108913;
                    break;
                case 161:
                    i = 550746621;
                    break;
                case 162:
                    i = -179242380;
                    break;
                case 163:
                    i = 1607940897;
                    break;
                case 164:
                    i = -80341155;
                    break;
                case 165:
                    i = 1803591756;
                    break;
                case 166:
                    i = -1913844764;
                    break;
                case 167:
                    i = 776104580;
                    break;
                case 168:
                    i = -829570973;
                    break;
                case 169:
                    i = -854501245;
                    break;
                case 170:
                    i = -1531593912;
                    break;
                case 171:
                    i = 270570744;
                    break;
                case 172:
                    i = 11659995;
                    break;
                case 173:
                    i = 291003022;
                    break;
                case 174:
                    i = -2141812153;
                    break;
                case 175:
                    i = -40369366;
                    break;
                case 176:
                    i = -61963106;
                    break;
                case 177:
                    i = -539448194;
                    break;
                case 178:
                    i = 1921157086;
                    break;
                case 179:
                    i = -1922048944;
                    break;
                case 180:
                    i = 1963445312;
                    break;
                case 181:
                    i = 423996833;
                    break;
                case 182:
                    i = -792397640;
                    break;
                case 183:
                    i = 1878323948;
                    break;
                case 184:
                    i = -1187678875;
                    break;
                case 185:
                    i = -1095306540;
                    break;
                case 186:
                    i = -475004386;
                    break;
                case 187:
                    i = 626084312;
                    break;
                case 188:
                    i = 337226863;
                    break;
                case 189:
                    i = 779739162;
                    break;
                case 190:
                    i = -2036140037;
                    break;
                case 191:
                    i = 859387892;
                    break;
                case 192:
                    i = 1654658387;
                    break;
                case 193:
                    i = -355334291;
                    break;
                case 194:
                    i = 1775772009;
                    break;
                case 195:
                    i = -123063926;
                    break;
                case 196:
                    i = 1521574438;
                    break;
                case 197:
                    i = 1586782285;
                    break;
                case 198:
                    i = 2030323135;
                    break;
                case 199:
                    i = 1705283272;
                    break;
                case 200:
                    i = 1525432473;
                    break;
                case 201:
                    i = -375852493;
                    break;
                case 202:
                    i = -1060100489;
                    break;
                case 203:
                    i = 1099620178;
                    break;
                case 204:
                    i = 509384509;
                    break;
                case 205:
                    i = 1589738827;
                    break;
                case 206:
                    i = -552156746;
                    break;
                case 207:
                    i = 308718830;
                    break;
                case 208:
                    i = -506042833;
                    break;
                case 209:
                    i = 1846231164;
                    break;
                case 210:
                    i = 190391442;
                    break;
                case 211:
                    i = -84169555;
                    break;
                case 212:
                    i = 1730790700;
                    break;
                case 213:
                    i = -770906964;
                    break;
                case 214:
                    i = -1333595058;
                    break;
                case 215:
                    i = 848283084;
                    break;
                case 216:
                    i = -1850095446;
                    break;
                case 217:
                    i = -1868485478;
                    break;
                case 218:
                    i = 1697193222;
                    break;
                case 219:
                    i = -790662554;
                    break;
                case 220:
                    i = -531085611;
                    break;
                case 221:
                    i = -174983493;
                    break;
                case 222:
                    i = 1847474741;
                    break;
                case 223:
                    i = 538664518;
                    break;
                case 224:
                    i = -706423850;
                    break;
                case 225:
                    i = -618750483;
                    break;
                case 226:
                    i = 1724819644;
                    break;
                case 227:
                    i = 658851416;
                    break;
                case 228:
                    i = 88959669;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1114892033;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -711956118;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1508935628;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1114865982;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1931809531;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1714497701;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -641497019;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -933189466;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -389564422;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -187753459;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 2112488473;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1839083842;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1018723142;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 347051969;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 213271991;
                    break;
                case 244:
                    i = -783230296;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -2116424835;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 210795100;
                    break;
                case 247:
                    i = 399944673;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 885537990;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 566183455;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 2048908333;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 192601922;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1720415585;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -75880032;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1290298248;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 6743169;
                    break;
                default:
                    i = -1099666732;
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
            Object[] objArr = new Object[14];
            f154a = objArr;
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
        for (String str : List.of((String) a((char) 1400111107), (String) a((char) (-1876819964)), (String) a((char) (-114556926)), (String) a((char) 594083840), (String) a((char) 604831745))) {
            if (lowerCase.equalsIgnoreCase(Addon.a() + "cleaner") || str.toLowerCase().startsWith(lowerCase)) {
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
        return ((Object[]) f154a)[c];
    }
}
