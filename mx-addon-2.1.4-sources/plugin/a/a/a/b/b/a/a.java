package a.a.a.b.b.a;

import a.a.a.c.a.C;
import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/a.class */
public class a extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f139a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length < 3) {
            EE();
            return;
        }
        if (!((String) L((char) (-1297874944))).equalsIgnoreCase(parameters[0])) {
            EE();
            return;
        }
        String lowerCase = parameters[1].toLowerCase();
        if (!lowerCase.equals((String) L((char) (-659357695))) && !lowerCase.equals((String) L((char) (-1319501822)))) {
            EE();
            return;
        }
        if (!C.aq()) {
            EF((String) L((char) 208273411));
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 2; i < parameters.length; i++) {
            if (i > 2) {
                sb.append(' ');
            }
            sb.append(parameters[i]);
        }
        String strTrim = sb.toString().trim();
        if (strTrim.length() >= 2 && strTrim.startsWith((String) L((char) 1090650116)) && strTrim.endsWith((String) L((char) 1713635332))) {
            strTrim = strTrim.substring(1, strTrim.length() - 1).trim();
        }
        if (strTrim.isEmpty()) {
            EE();
            return;
        }
        if (lowerCase.equals((String) L((char) 1930035201))) {
            if (C.ar(strTrim)) {
                EF("§aForce friend §f" + strTrim + " §ahas been added");
                return;
            } else {
                EF("§cForce friend §f" + strTrim + " §calready exists");
                return;
            }
        }
        if (C.as(strTrim)) {
            EF("§aForce friend §f" + strTrim + " §ahas been removed");
        } else {
            EF("§cForce friend §f" + strTrim + " §cnot found");
        }
    }

    public a() {
        super((String) L((char) 1815478277), (String) L((char) 1542193158));
    }

    static {
        int i;
        byte[] bytes = "\u009e¤ÇÈ3`Í}\u0019½DûT'ÌvØÿ\u0016|\u0094\u001aIõ°f¯ávj{ØvÞ\u000fË^Kìº¡ù¿â6\u009aN\u0018^\\¥5ð®Ë\u009d\u008dt\u0012,\u0000C¬u°[æºE<\u0005±\u008d\u001d\u0088Éõ\u00956Wè¦\u007f§\u000b\u0098_ Û°ôÜ\u0005yæ\u0081\u0007\u00110\u0002_Ý¦Û\u001e:Ò®\u009d\u0084\u000b\u001aôÝ\u0093ûà5SÑ Ý\u00818b pU>eY\u00965üpï\u0098Ì\u0007ÏéKìº".getBytes("ISO_8859_1");
        byte[] bytes2 = "0Î`þN¢&\u0086".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 354482802;
                    break;
                case 1:
                    i = 1385702172;
                    break;
                case 2:
                    i = 306689386;
                    break;
                case 3:
                    i = 2093801583;
                    break;
                case 4:
                    i = -1274829439;
                    break;
                case 5:
                    i = 303175111;
                    break;
                case 6:
                    i = 1137118421;
                    break;
                case 7:
                    i = -1913796150;
                    break;
                case 8:
                    i = 1782470409;
                    break;
                case 9:
                    i = 328260561;
                    break;
                case 10:
                    i = -1554957721;
                    break;
                case 11:
                    i = -714076812;
                    break;
                case 12:
                    i = 802626887;
                    break;
                case 13:
                    i = -539401480;
                    break;
                case 14:
                    i = -27096486;
                    break;
                case 15:
                    i = 1702341059;
                    break;
                case 16:
                    i = -1013497883;
                    break;
                case 17:
                    i = -519171065;
                    break;
                case 18:
                    i = -228408862;
                    break;
                case 19:
                    i = 1585644845;
                    break;
                case 20:
                    i = -1866349736;
                    break;
                case 21:
                    i = -1637939164;
                    break;
                case 22:
                    i = 1696402110;
                    break;
                case 23:
                    i = -1243103199;
                    break;
                case 24:
                    i = -1288778190;
                    break;
                case 25:
                    i = 1255811221;
                    break;
                case 26:
                    i = -586053836;
                    break;
                case 27:
                    i = 1819419102;
                    break;
                case 28:
                    i = -2085082776;
                    break;
                case 29:
                    i = -2072827502;
                    break;
                case 30:
                    i = -422123611;
                    break;
                case 31:
                    i = 1368291558;
                    break;
                case 32:
                    i = -657159428;
                    break;
                case 33:
                    i = 1939029357;
                    break;
                case 34:
                    i = -1388983207;
                    break;
                case 35:
                    i = -1007276981;
                    break;
                case 36:
                    i = -1895531873;
                    break;
                case 37:
                    i = -503522086;
                    break;
                case 38:
                    i = 772725520;
                    break;
                case 39:
                    i = -1001370863;
                    break;
                case 40:
                    i = 59562050;
                    break;
                case 41:
                    i = -909107869;
                    break;
                case 42:
                    i = 1370996896;
                    break;
                case 43:
                    i = -1429222928;
                    break;
                case 44:
                    i = 1328046765;
                    break;
                case 45:
                    i = 2134922997;
                    break;
                case 46:
                    i = 1552583752;
                    break;
                case 47:
                    i = -724057587;
                    break;
                case 48:
                    i = 790286135;
                    break;
                case 49:
                    i = 693381608;
                    break;
                case 50:
                    i = 774253851;
                    break;
                case 51:
                    i = 1028684778;
                    break;
                case 52:
                    i = 1856325264;
                    break;
                case 53:
                    i = 1008016177;
                    break;
                case 54:
                    i = -292166619;
                    break;
                case 55:
                    i = -1612843761;
                    break;
                case 56:
                    i = 579164290;
                    break;
                case 57:
                    i = 287593317;
                    break;
                case 58:
                    i = -1031733470;
                    break;
                case 59:
                    i = 517158266;
                    break;
                case 60:
                    i = 1361364153;
                    break;
                case 61:
                    i = 1459503810;
                    break;
                case 62:
                    i = -203211434;
                    break;
                case 63:
                    i = 1674292982;
                    break;
                case 64:
                    i = 1974573323;
                    break;
                case 65:
                    i = -1550899028;
                    break;
                case 66:
                    i = 1877055044;
                    break;
                case 67:
                    i = 2105963581;
                    break;
                case 68:
                    i = 1069257242;
                    break;
                case 69:
                    i = 274124427;
                    break;
                case 70:
                    i = 1129733015;
                    break;
                case 71:
                    i = -650835922;
                    break;
                case 72:
                    i = -1385384410;
                    break;
                case 73:
                    i = -176558335;
                    break;
                case 74:
                    i = -907352988;
                    break;
                case 75:
                    i = 1277819165;
                    break;
                case 76:
                    i = 557882839;
                    break;
                case 77:
                    i = -234614973;
                    break;
                case 78:
                    i = -297519424;
                    break;
                case 79:
                    i = 1123134888;
                    break;
                case 80:
                    i = -293675385;
                    break;
                case 81:
                    i = -897264374;
                    break;
                case 82:
                    i = 942368188;
                    break;
                case 83:
                    i = -2036203064;
                    break;
                case 84:
                    i = 1861387974;
                    break;
                case 85:
                    i = -530573392;
                    break;
                case 86:
                    i = 2129761711;
                    break;
                case 87:
                    i = 919837726;
                    break;
                case 88:
                    i = -2120111575;
                    break;
                case 89:
                    i = 1004022802;
                    break;
                case 90:
                    i = 635100765;
                    break;
                case 91:
                    i = 1350703948;
                    break;
                case 92:
                    i = 585458224;
                    break;
                case 93:
                    i = 1028538315;
                    break;
                case 94:
                    i = 2103081247;
                    break;
                case 95:
                    i = 2118026153;
                    break;
                case 96:
                    i = 57920484;
                    break;
                case 97:
                    i = -273895371;
                    break;
                case 98:
                    i = -1583483963;
                    break;
                case 99:
                    i = -1091467388;
                    break;
                case 100:
                    i = -755836991;
                    break;
                case 101:
                    i = -760497400;
                    break;
                case 102:
                    i = 1284265823;
                    break;
                case 103:
                    i = 1411491367;
                    break;
                case 104:
                    i = -1530655758;
                    break;
                case 105:
                    i = 2011229892;
                    break;
                case 106:
                    i = 439977141;
                    break;
                case 107:
                    i = 696984892;
                    break;
                case 108:
                    i = 136739993;
                    break;
                case 109:
                    i = -309445099;
                    break;
                case 110:
                    i = -1306713695;
                    break;
                case 111:
                    i = -1273603223;
                    break;
                case 112:
                    i = 1355651210;
                    break;
                case 113:
                    i = 640526311;
                    break;
                case 114:
                    i = -664804225;
                    break;
                case 115:
                    i = -266668502;
                    break;
                case 116:
                    i = 669030397;
                    break;
                case 117:
                    i = 268612003;
                    break;
                case 118:
                    i = 1082729584;
                    break;
                case 119:
                    i = 1688538131;
                    break;
                case 120:
                    i = -398481975;
                    break;
                case 121:
                    i = 617304886;
                    break;
                case 122:
                    i = -251536370;
                    break;
                case 123:
                    i = -1118097417;
                    break;
                case 124:
                    i = -248964128;
                    break;
                case 125:
                    i = -482478845;
                    break;
                case 126:
                    i = 1820438118;
                    break;
                case 127:
                    i = -453847119;
                    break;
                case 128:
                    i = 19551803;
                    break;
                case 129:
                    i = -358963072;
                    break;
                case 130:
                    i = -1362265700;
                    break;
                case 131:
                    i = 1897060203;
                    break;
                case 132:
                    i = -1511192962;
                    break;
                case 133:
                    i = -1603159916;
                    break;
                case 134:
                    i = 1282838081;
                    break;
                case 135:
                    i = 1817817168;
                    break;
                case 136:
                    i = -987036959;
                    break;
                case 137:
                    i = 841104759;
                    break;
                case 138:
                    i = -591089005;
                    break;
                case 139:
                    i = 104331188;
                    break;
                case 140:
                    i = 1965031956;
                    break;
                case 141:
                    i = -88647070;
                    break;
                case 142:
                    i = -521905509;
                    break;
                case 143:
                    i = -1196613845;
                    break;
                case 144:
                    i = -1737375917;
                    break;
                case 145:
                    i = 1928540789;
                    break;
                case 146:
                    i = -283780113;
                    break;
                case 147:
                    i = -67674795;
                    break;
                case 148:
                    i = -1610850094;
                    break;
                case 149:
                    i = -1329405747;
                    break;
                case 150:
                    i = 1261537661;
                    break;
                case 151:
                    i = 2116912095;
                    break;
                case 152:
                    i = 762986593;
                    break;
                case 153:
                    i = 2101799892;
                    break;
                case 154:
                    i = -1029708327;
                    break;
                case 155:
                    i = 46394551;
                    break;
                case 156:
                    i = 568023950;
                    break;
                case 157:
                    i = 1364196849;
                    break;
                case 158:
                    i = -2010881170;
                    break;
                case 159:
                    i = -362024782;
                    break;
                case 160:
                    i = -1970141731;
                    break;
                case 161:
                    i = 1072161772;
                    break;
                case 162:
                    i = -1899204109;
                    break;
                case 163:
                    i = -254838551;
                    break;
                case 164:
                    i = 1465888901;
                    break;
                case 165:
                    i = 1769676733;
                    break;
                case 166:
                    i = 440120743;
                    break;
                case 167:
                    i = -778005284;
                    break;
                case 168:
                    i = 1334172607;
                    break;
                case 169:
                    i = -256409024;
                    break;
                case 170:
                    i = -1331055178;
                    break;
                case 171:
                    i = 1267679068;
                    break;
                case 172:
                    i = 1055687820;
                    break;
                case 173:
                    i = 1215863820;
                    break;
                case 174:
                    i = -1888198378;
                    break;
                case 175:
                    i = -868896712;
                    break;
                case 176:
                    i = 990946898;
                    break;
                case 177:
                    i = -933032909;
                    break;
                case 178:
                    i = 695086254;
                    break;
                case 179:
                    i = 103669817;
                    break;
                case 180:
                    i = 1906482509;
                    break;
                case 181:
                    i = -1067720866;
                    break;
                case 182:
                    i = -179981562;
                    break;
                case 183:
                    i = -1064754803;
                    break;
                case 184:
                    i = -1998224133;
                    break;
                case 185:
                    i = 1108975290;
                    break;
                case 186:
                    i = 97524052;
                    break;
                case 187:
                    i = 1863119865;
                    break;
                case 188:
                    i = -513940755;
                    break;
                case 189:
                    i = -807357714;
                    break;
                case 190:
                    i = 484348595;
                    break;
                case 191:
                    i = 321288406;
                    break;
                case 192:
                    i = 1114584836;
                    break;
                case 193:
                    i = 1481980529;
                    break;
                case 194:
                    i = 1725618569;
                    break;
                case 195:
                    i = -1464326229;
                    break;
                case 196:
                    i = -1116914836;
                    break;
                case 197:
                    i = -311914917;
                    break;
                case 198:
                    i = 149779224;
                    break;
                case 199:
                    i = -33839653;
                    break;
                case 200:
                    i = 94300674;
                    break;
                case 201:
                    i = -2012682950;
                    break;
                case 202:
                    i = -1876162608;
                    break;
                case 203:
                    i = 1961619320;
                    break;
                case 204:
                    i = -1661030868;
                    break;
                case 205:
                    i = -1080163329;
                    break;
                case 206:
                    i = -42128571;
                    break;
                case 207:
                    i = 1565141710;
                    break;
                case 208:
                    i = 375666875;
                    break;
                case 209:
                    i = 2076561309;
                    break;
                case 210:
                    i = 851603098;
                    break;
                case 211:
                    i = -1970157194;
                    break;
                case 212:
                    i = 863624265;
                    break;
                case 213:
                    i = 1819290915;
                    break;
                case 214:
                    i = 1907393702;
                    break;
                case 215:
                    i = -1755911655;
                    break;
                case 216:
                    i = -928477282;
                    break;
                case 217:
                    i = 547984974;
                    break;
                case 218:
                    i = 650693784;
                    break;
                case 219:
                    i = 701762210;
                    break;
                case 220:
                    i = 1614988840;
                    break;
                case 221:
                    i = 1264071864;
                    break;
                case 222:
                    i = -1838765494;
                    break;
                case 223:
                    i = 572161416;
                    break;
                case 224:
                    i = 1911021312;
                    break;
                case 225:
                    i = -1893233799;
                    break;
                case 226:
                    i = -368680559;
                    break;
                case 227:
                    i = 598425811;
                    break;
                case 228:
                    i = 1621024830;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1273305978;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 470967319;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1871439400;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 448829265;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1577118294;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -2082515332;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 344399663;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1203141951;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -679980512;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 290332933;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -22999738;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 437579940;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1307647091;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -485560965;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 603261644;
                    break;
                case 244:
                    i = -1511226380;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 192646891;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 989254095;
                    break;
                case 247:
                    i = 737855738;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1667787697;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -855211037;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1686472288;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 895883926;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1980132995;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1185126001;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1842843134;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1908576425;
                    break;
                default:
                    i = -589462275;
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
            Object[] objArr = new Object[7];
            f139a = objArr;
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
            return new String[]{(String) L((char) (-530120704))};
        }
        if (count == 2) {
            return new String[]{(String) L((char) 1732050945), (String) L((char) 884408322)};
        }
        return null;
    }

    private static Object L(char c) {
        return ((Object[]) f139a)[c];
    }
}
