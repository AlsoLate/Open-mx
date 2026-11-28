package a.a.a.c.a;

import a.a.a.a.a.a.C0021r;
import a.a.a.b.a.a.i.R;
import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/G.class */
public class G implements a.a.a.a.b.a {
    private final HashMap Uj = new HashMap();
    static Object Uk;

    public void HV(String[] commandIn) {
        a.a.a.b.b.a aVar = (a.a.a.b.b.a) this.Uj.get(commandIn[0].substring(Addon.a().length()).toLowerCase());
        if (aVar == null) {
            bm((String) HZ((char) 1705967616));
            return;
        }
        String[] strArr = new String[commandIn.length - 1];
        System.arraycopy(commandIn, 1, strArr, 0, commandIn.length - 1);
        if (strArr.length == 1 && strArr[0].equals((String) HZ((char) 946012161))) {
            aVar.EE();
        } else {
            aVar.J(strArr);
        }
    }

    static {
        int i;
        byte[] bytes = "\u001c°\u0098 -Ì=\u0099\u000b`\u0082\u0083ÊG\u009eM§V÷\u001dE8?_q9L\u008bl²·¡çY\u0087¢\u000b\u001f\u0013.E3\u0082\u001d\u0091\\9®\u0001È4\u008e¹NE\u000e\u008d¢ï\u0016\u008a^\u008fn".getBytes("ISO_8859_1");
        byte[] bytes2 = ">\tzÖïäz*".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1748800549;
                    break;
                case 1:
                    i = 1194740125;
                    break;
                case 2:
                    i = 831969995;
                    break;
                case 3:
                    i = -541128195;
                    break;
                case 4:
                    i = -72661226;
                    break;
                case 5:
                    i = 1000652745;
                    break;
                case 6:
                    i = 850454699;
                    break;
                case 7:
                    i = -60960194;
                    break;
                case 8:
                    i = 1264700297;
                    break;
                case 9:
                    i = 1915048765;
                    break;
                case 10:
                    i = 1150501899;
                    break;
                case 11:
                    i = -1857661077;
                    break;
                case 12:
                    i = -1726591677;
                    break;
                case 13:
                    i = 2041776952;
                    break;
                case 14:
                    i = 2038958907;
                    break;
                case 15:
                    i = 1119710042;
                    break;
                case 16:
                    i = 456359342;
                    break;
                case 17:
                    i = -2061970704;
                    break;
                case 18:
                    i = -1958429111;
                    break;
                case 19:
                    i = -1938912694;
                    break;
                case 20:
                    i = 1732797491;
                    break;
                case 21:
                    i = -454114909;
                    break;
                case 22:
                    i = 1036348135;
                    break;
                case 23:
                    i = 410487799;
                    break;
                case 24:
                    i = 2030417364;
                    break;
                case 25:
                    i = 1970331814;
                    break;
                case 26:
                    i = -1174606364;
                    break;
                case 27:
                    i = -1314103946;
                    break;
                case 28:
                    i = -357314419;
                    break;
                case 29:
                    i = -1084280349;
                    break;
                case 30:
                    i = -506935216;
                    break;
                case 31:
                    i = -1722660354;
                    break;
                case 32:
                    i = -973667274;
                    break;
                case 33:
                    i = -405864890;
                    break;
                case 34:
                    i = -1568000150;
                    break;
                case 35:
                    i = 1118065294;
                    break;
                case 36:
                    i = 1929176784;
                    break;
                case 37:
                    i = 315734436;
                    break;
                case 38:
                    i = -743604438;
                    break;
                case 39:
                    i = 392733851;
                    break;
                case 40:
                    i = 310826657;
                    break;
                case 41:
                    i = -2141853024;
                    break;
                case 42:
                    i = 92513825;
                    break;
                case 43:
                    i = -84336856;
                    break;
                case 44:
                    i = -638388899;
                    break;
                case 45:
                    i = 501935482;
                    break;
                case 46:
                    i = 174198147;
                    break;
                case 47:
                    i = 849313793;
                    break;
                case 48:
                    i = 1218855118;
                    break;
                case 49:
                    i = 1129877529;
                    break;
                case 50:
                    i = -348218873;
                    break;
                case 51:
                    i = 1028108061;
                    break;
                case 52:
                    i = -1991280235;
                    break;
                case 53:
                    i = -813185254;
                    break;
                case 54:
                    i = 1228303441;
                    break;
                case 55:
                    i = -275698417;
                    break;
                case 56:
                    i = 1621368900;
                    break;
                case 57:
                    i = 1598686170;
                    break;
                case 58:
                    i = 30951942;
                    break;
                case 59:
                    i = -160254912;
                    break;
                case 60:
                    i = 1538631089;
                    break;
                case 61:
                    i = 610332191;
                    break;
                case 62:
                    i = -739557803;
                    break;
                case 63:
                    i = 808550163;
                    break;
                case 64:
                    i = -1022457208;
                    break;
                case 65:
                    i = 1090555039;
                    break;
                case 66:
                    i = 16586897;
                    break;
                case 67:
                    i = 1000326961;
                    break;
                case 68:
                    i = 1118582205;
                    break;
                case 69:
                    i = 119671812;
                    break;
                case 70:
                    i = -1265908462;
                    break;
                case 71:
                    i = 917272263;
                    break;
                case 72:
                    i = 1659078891;
                    break;
                case 73:
                    i = 597542153;
                    break;
                case 74:
                    i = -1084771571;
                    break;
                case 75:
                    i = 294131502;
                    break;
                case 76:
                    i = 1485544342;
                    break;
                case 77:
                    i = 1734815253;
                    break;
                case 78:
                    i = -744705253;
                    break;
                case 79:
                    i = -1455326497;
                    break;
                case 80:
                    i = 1823155815;
                    break;
                case 81:
                    i = 1705887426;
                    break;
                case 82:
                    i = 2027031560;
                    break;
                case 83:
                    i = 1040100242;
                    break;
                case 84:
                    i = 714764444;
                    break;
                case 85:
                    i = -1739440616;
                    break;
                case 86:
                    i = -362169013;
                    break;
                case 87:
                    i = -467853940;
                    break;
                case 88:
                    i = -1605053363;
                    break;
                case 89:
                    i = -850435735;
                    break;
                case 90:
                    i = -1072557430;
                    break;
                case 91:
                    i = 2127442652;
                    break;
                case 92:
                    i = -1798161609;
                    break;
                case 93:
                    i = -1414888657;
                    break;
                case 94:
                    i = -964948647;
                    break;
                case 95:
                    i = 1148419109;
                    break;
                case 96:
                    i = -1930292743;
                    break;
                case 97:
                    i = -1921552014;
                    break;
                case 98:
                    i = -1193521886;
                    break;
                case 99:
                    i = 55600441;
                    break;
                case 100:
                    i = 2114358396;
                    break;
                case 101:
                    i = 1790457884;
                    break;
                case 102:
                    i = 1820554838;
                    break;
                case 103:
                    i = 2120032099;
                    break;
                case 104:
                    i = -290952261;
                    break;
                case 105:
                    i = 1319187161;
                    break;
                case 106:
                    i = -2075772456;
                    break;
                case 107:
                    i = -1872693832;
                    break;
                case 108:
                    i = 543710700;
                    break;
                case 109:
                    i = -1035063460;
                    break;
                case 110:
                    i = 1748796597;
                    break;
                case 111:
                    i = -46630992;
                    break;
                case 112:
                    i = 1618267844;
                    break;
                case 113:
                    i = -1250053512;
                    break;
                case 114:
                    i = 987922146;
                    break;
                case 115:
                    i = 1217269238;
                    break;
                case 116:
                    i = 1335872467;
                    break;
                case 117:
                    i = -206337950;
                    break;
                case 118:
                    i = -31632768;
                    break;
                case 119:
                    i = -997071448;
                    break;
                case 120:
                    i = 1822041258;
                    break;
                case 121:
                    i = -495695230;
                    break;
                case 122:
                    i = 1817243388;
                    break;
                case 123:
                    i = -1398251387;
                    break;
                case 124:
                    i = 1526078763;
                    break;
                case 125:
                    i = -1604357289;
                    break;
                case 126:
                    i = 47396755;
                    break;
                case 127:
                    i = 1171543008;
                    break;
                case 128:
                    i = -942326234;
                    break;
                case 129:
                    i = 755379553;
                    break;
                case 130:
                    i = -555983852;
                    break;
                case 131:
                    i = 185913583;
                    break;
                case 132:
                    i = -1085662857;
                    break;
                case 133:
                    i = -759626978;
                    break;
                case 134:
                    i = -740605362;
                    break;
                case 135:
                    i = 625236227;
                    break;
                case 136:
                    i = 749738328;
                    break;
                case 137:
                    i = -295238910;
                    break;
                case 138:
                    i = 890256244;
                    break;
                case 139:
                    i = 1048680121;
                    break;
                case 140:
                    i = -641159793;
                    break;
                case 141:
                    i = 2051872956;
                    break;
                case 142:
                    i = 1270841087;
                    break;
                case 143:
                    i = -150471465;
                    break;
                case 144:
                    i = -577869755;
                    break;
                case 145:
                    i = -2032363732;
                    break;
                case 146:
                    i = 846205173;
                    break;
                case 147:
                    i = 1323370962;
                    break;
                case 148:
                    i = 832823866;
                    break;
                case 149:
                    i = 1848397546;
                    break;
                case 150:
                    i = -1815931509;
                    break;
                case 151:
                    i = -1824722491;
                    break;
                case 152:
                    i = 1296922060;
                    break;
                case 153:
                    i = -373845555;
                    break;
                case 154:
                    i = -1816479124;
                    break;
                case 155:
                    i = 1103883188;
                    break;
                case 156:
                    i = -1136515687;
                    break;
                case 157:
                    i = -329054551;
                    break;
                case 158:
                    i = 1678194162;
                    break;
                case 159:
                    i = -1101039581;
                    break;
                case 160:
                    i = -812560713;
                    break;
                case 161:
                    i = -470334441;
                    break;
                case 162:
                    i = -765231472;
                    break;
                case 163:
                    i = 699223167;
                    break;
                case 164:
                    i = -1264591266;
                    break;
                case 165:
                    i = -1178765701;
                    break;
                case 166:
                    i = -1703752859;
                    break;
                case 167:
                    i = -1987853556;
                    break;
                case 168:
                    i = 2065253271;
                    break;
                case 169:
                    i = 32149042;
                    break;
                case 170:
                    i = -1238700700;
                    break;
                case 171:
                    i = 1297741578;
                    break;
                case 172:
                    i = 1004360430;
                    break;
                case 173:
                    i = 2034880844;
                    break;
                case 174:
                    i = 266801573;
                    break;
                case 175:
                    i = -64753486;
                    break;
                case 176:
                    i = -1716143820;
                    break;
                case 177:
                    i = 1885322157;
                    break;
                case 178:
                    i = 1258395070;
                    break;
                case 179:
                    i = 334853954;
                    break;
                case 180:
                    i = -30219950;
                    break;
                case 181:
                    i = -1890944416;
                    break;
                case 182:
                    i = 982180625;
                    break;
                case 183:
                    i = 1334088128;
                    break;
                case 184:
                    i = 448348464;
                    break;
                case 185:
                    i = 1983221124;
                    break;
                case 186:
                    i = -1398897089;
                    break;
                case 187:
                    i = 994485248;
                    break;
                case 188:
                    i = -2067430091;
                    break;
                case 189:
                    i = -410367549;
                    break;
                case 190:
                    i = 2067197732;
                    break;
                case 191:
                    i = 1106363758;
                    break;
                case 192:
                    i = 2113867309;
                    break;
                case 193:
                    i = 727663077;
                    break;
                case 194:
                    i = 477339774;
                    break;
                case 195:
                    i = -1059208176;
                    break;
                case 196:
                    i = -1307201778;
                    break;
                case 197:
                    i = 1128587160;
                    break;
                case 198:
                    i = -347296791;
                    break;
                case 199:
                    i = -833167833;
                    break;
                case 200:
                    i = -1763660074;
                    break;
                case 201:
                    i = -491934553;
                    break;
                case 202:
                    i = 32095226;
                    break;
                case 203:
                    i = -793887354;
                    break;
                case 204:
                    i = 604137095;
                    break;
                case 205:
                    i = 1192561256;
                    break;
                case 206:
                    i = 528622191;
                    break;
                case 207:
                    i = -487416205;
                    break;
                case 208:
                    i = 1471486673;
                    break;
                case 209:
                    i = 1408199419;
                    break;
                case 210:
                    i = -938568353;
                    break;
                case 211:
                    i = -33696589;
                    break;
                case 212:
                    i = -610613279;
                    break;
                case 213:
                    i = 1570454641;
                    break;
                case 214:
                    i = -1687384129;
                    break;
                case 215:
                    i = -2010514722;
                    break;
                case 216:
                    i = -1884088535;
                    break;
                case 217:
                    i = -197518143;
                    break;
                case 218:
                    i = 119445104;
                    break;
                case 219:
                    i = 97222716;
                    break;
                case 220:
                    i = -1741176511;
                    break;
                case 221:
                    i = -1479668550;
                    break;
                case 222:
                    i = -1596734125;
                    break;
                case 223:
                    i = 1186691189;
                    break;
                case 224:
                    i = 642835106;
                    break;
                case 225:
                    i = 309243463;
                    break;
                case 226:
                    i = 194274452;
                    break;
                case 227:
                    i = 1544537832;
                    break;
                case 228:
                    i = -929548728;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1608069402;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1659343659;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -2099964984;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -394579976;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1045085082;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1750580389;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -814174855;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -772187985;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -904120963;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1237906860;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -271665462;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1832744941;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 949547781;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1352054426;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1585233935;
                    break;
                case 244:
                    i = -1301977265;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1013119011;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -533602658;
                    break;
                case 247:
                    i = 915096819;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -256534496;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 726834374;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1524261620;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1961584468;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1330466378;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1383916653;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1928039041;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1724003023;
                    break;
                default:
                    i = 1164755474;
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
            Uk = objArr;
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

    public static void HQ(String message, int id) {
        if (R.Xp.XQ.u()) {
            Addon.e.b(new C0021r(message, id));
            if (R.Xp.XR.u()) {
                return;
            }
        }
        Bh.execute(() -> {
            if (a.a.a.b.a.b.bG()) {
                return;
            }
            Bh.field_1705.method_1743().mxClient$addMessageOutSync(class_2561.method_30163("§f" + message), id);
        });
    }

    private static void EF(String message) {
        Bh.execute(() -> {
            if (a.a.a.b.a.b.bG()) {
                return;
            }
            Bh.field_1705.method_1743().mxClient$addMessage(class_2561.method_30163(message));
        });
    }

    private static void HR(String message, int id) {
        Bh.execute(() -> {
            if (a.a.a.b.a.b.bG()) {
                return;
            }
            Bh.field_1705.method_1743().mxClient$addMessage(class_2561.method_30163(message), id);
        });
    }

    public a.a.a.b.b.a HT(String string) {
        return (a.a.a.b.b.a) this.Uj.get(string);
    }

    public G() {
        pc();
    }

    public void pc() {
        HS(new a.a.a.b.b.a.s());
        HS(new a.a.a.b.b.a.k());
        HS(new a.a.a.b.b.a.e());
        HS(new a.a.a.b.b.a.r());
        HS(new a.a.a.b.b.a.y());
        HS(new a.a.a.b.b.a.p());
        HS(new a.a.a.b.b.a.u());
        HS(new a.a.a.b.b.a.a());
        HS(new a.a.a.b.b.a.o());
        HS(new a.a.a.b.b.a.q());
        HS(new a.a.a.b.b.a.w());
        HS(new a.a.a.b.b.a.m());
        HS(new a.a.a.b.b.a.l());
        HS(new a.a.a.b.b.a.b());
        HS(new a.a.a.b.b.a.g());
        HS(new a.a.a.b.b.a.h());
        HS(new a.a.a.b.b.a.f());
        HS(new a.a.a.b.b.a.d());
        HS(new a.a.a.b.b.a.c());
        HS(new a.a.a.b.b.a.z());
        HS(new a.a.a.b.b.a.n());
        HS(new a.a.a.b.b.a.t());
        HS(new a.a.a.b.b.a.j());
        HS(new a.a.a.b.b.a.v());
        HS(new a.a.a.b.b.a.x());
        HS(new a.a.a.b.b.a.i());
    }

    private void HS(a.a.a.b.b.a command) {
        this.Uj.put(command.gR(), command);
    }

    public static void HP(String message, int id) {
        if (R.Xp.XQ.u()) {
            Addon.e.b(new C0021r(message, id));
            if (R.Xp.XR.u()) {
            }
        }
        switch (m.f190a[((a.a.a.b.a.a.i.w) R.Xp.XH.al()).ordinal()]) {
            case 1:
                HR(message, id);
                break;
            case 2:
                HR("§f[§b" + R.Xp.XG.ab() + "§f] " + message, id);
                break;
            default:
                HR(R.Xp.XG.ab() + "§f " + message, id);
                break;
        }
    }

    public static void bm(String message) {
        if (R.Xp.XQ.u()) {
            Addon.e.b(new C0021r(message));
            if (R.Xp.XR.u()) {
            }
        }
        switch (m.f190a[((a.a.a.b.a.a.i.w) R.Xp.XH.al()).ordinal()]) {
            case 1:
                EF(message);
                break;
            case 2:
                EF("§f[§b" + R.Xp.XG.ab() + "§f] " + message);
                break;
            default:
                EF(R.Xp.XG.ab() + "§f " + message);
                break;
        }
    }

    public HashMap HU() {
        return this.Uj;
    }

    private static Object HZ(char c) {
        return ((Object[]) Uk)[c];
    }
}
