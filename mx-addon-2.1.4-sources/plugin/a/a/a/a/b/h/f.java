package a.a.a.a.b.h;

import a.a.a.b.a.a.i.C0172m;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/h/f.class */
public class f implements a.a.a.a.b.a {
    public static boolean HI;
    static Object HJ;

    public static void mA() {
        if (HI) {
            C0172m.mA();
        }
    }

    public static void mC(class_2338 pos) {
        if (HI) {
            if (a.a.a.a.b.i.f.py(pos) != class_2246.field_10124) {
                pos = pos.method_10084();
            }
            C0172m.mC(pos);
        }
    }

    public static void mE() {
        if (HI) {
            C0172m.mE();
        }
    }

    public static boolean mB() {
        if (HI) {
            return C0172m.mB();
        }
        return false;
    }

    public static void mD(class_2248 block) {
        if (HI) {
            C0172m.mD(block);
        }
    }

    public static boolean mF() {
        if (HI) {
            return C0172m.mF();
        }
        return false;
    }

    static {
        int i;
        byte[] bytes = "\r6ÀXW\u0018%w\u001c_\u0089ïlZsÝ2EÚÚ%\u009dÓw|Z6,ÍgmP|\u009b\u009dõ\u0001\u0082s7\u001a;Äês2¿ý".getBytes("ISO_8859_1");
        byte[] bytes2 = "nß¹\u008b{»iÏ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1749830986;
                    break;
                case 1:
                    i = 2009108703;
                    break;
                case 2:
                    i = 210995142;
                    break;
                case 3:
                    i = 1507851667;
                    break;
                case 4:
                    i = 1692437365;
                    break;
                case 5:
                    i = -654808183;
                    break;
                case 6:
                    i = 60990794;
                    break;
                case 7:
                    i = 991483362;
                    break;
                case 8:
                    i = -340533566;
                    break;
                case 9:
                    i = -1418795934;
                    break;
                case 10:
                    i = -775802773;
                    break;
                case 11:
                    i = 119189475;
                    break;
                case 12:
                    i = -1613976988;
                    break;
                case 13:
                    i = -2050718967;
                    break;
                case 14:
                    i = 1558420264;
                    break;
                case 15:
                    i = 2105042426;
                    break;
                case 16:
                    i = -1727778019;
                    break;
                case 17:
                    i = -980654185;
                    break;
                case 18:
                    i = 941602471;
                    break;
                case 19:
                    i = -2083700156;
                    break;
                case 20:
                    i = -967395822;
                    break;
                case 21:
                    i = -1818666672;
                    break;
                case 22:
                    i = -1379566214;
                    break;
                case 23:
                    i = 1606991279;
                    break;
                case 24:
                    i = -812450267;
                    break;
                case 25:
                    i = -2015875344;
                    break;
                case 26:
                    i = -711737419;
                    break;
                case 27:
                    i = -1628112664;
                    break;
                case 28:
                    i = -117812385;
                    break;
                case 29:
                    i = 1375511658;
                    break;
                case 30:
                    i = -229851484;
                    break;
                case 31:
                    i = 1772242940;
                    break;
                case 32:
                    i = -1500605684;
                    break;
                case 33:
                    i = -1092278984;
                    break;
                case 34:
                    i = -1289670780;
                    break;
                case 35:
                    i = -1171040674;
                    break;
                case 36:
                    i = 342127732;
                    break;
                case 37:
                    i = -1477625785;
                    break;
                case 38:
                    i = 1969370869;
                    break;
                case 39:
                    i = 296404844;
                    break;
                case 40:
                    i = -903075881;
                    break;
                case 41:
                    i = -928152615;
                    break;
                case 42:
                    i = 130045120;
                    break;
                case 43:
                    i = -1357619553;
                    break;
                case 44:
                    i = 176356434;
                    break;
                case 45:
                    i = 1277402213;
                    break;
                case 46:
                    i = -1537781558;
                    break;
                case 47:
                    i = 1181810447;
                    break;
                case 48:
                    i = -1765495628;
                    break;
                case 49:
                    i = -1154803926;
                    break;
                case 50:
                    i = 673553906;
                    break;
                case 51:
                    i = -2039601610;
                    break;
                case 52:
                    i = 775644689;
                    break;
                case 53:
                    i = 651462486;
                    break;
                case 54:
                    i = -275789619;
                    break;
                case 55:
                    i = 262579234;
                    break;
                case 56:
                    i = 268029583;
                    break;
                case 57:
                    i = 952002469;
                    break;
                case 58:
                    i = 108454701;
                    break;
                case 59:
                    i = -1917603741;
                    break;
                case 60:
                    i = -644184372;
                    break;
                case 61:
                    i = -1117840071;
                    break;
                case 62:
                    i = -2123169274;
                    break;
                case 63:
                    i = 1999809068;
                    break;
                case 64:
                    i = -2032864351;
                    break;
                case 65:
                    i = 795775372;
                    break;
                case 66:
                    i = 993084034;
                    break;
                case 67:
                    i = 928324502;
                    break;
                case 68:
                    i = 1049579522;
                    break;
                case 69:
                    i = 1804665279;
                    break;
                case 70:
                    i = -687413931;
                    break;
                case 71:
                    i = -1630154109;
                    break;
                case 72:
                    i = 1846693584;
                    break;
                case 73:
                    i = -1756622824;
                    break;
                case 74:
                    i = -1228832767;
                    break;
                case 75:
                    i = -58253024;
                    break;
                case 76:
                    i = 1652734904;
                    break;
                case 77:
                    i = 963263558;
                    break;
                case 78:
                    i = -1881781018;
                    break;
                case 79:
                    i = 73112569;
                    break;
                case 80:
                    i = -804648552;
                    break;
                case 81:
                    i = -1015005819;
                    break;
                case 82:
                    i = -376371431;
                    break;
                case 83:
                    i = 671868179;
                    break;
                case 84:
                    i = 1029613121;
                    break;
                case 85:
                    i = 1334504195;
                    break;
                case 86:
                    i = 486869436;
                    break;
                case 87:
                    i = 2073128446;
                    break;
                case 88:
                    i = 367621061;
                    break;
                case 89:
                    i = 13874089;
                    break;
                case 90:
                    i = 1720282159;
                    break;
                case 91:
                    i = 181867419;
                    break;
                case 92:
                    i = -1261053161;
                    break;
                case 93:
                    i = 1739899732;
                    break;
                case 94:
                    i = 1370715063;
                    break;
                case 95:
                    i = 1383999973;
                    break;
                case 96:
                    i = 1412320299;
                    break;
                case 97:
                    i = 196439871;
                    break;
                case 98:
                    i = -1034909163;
                    break;
                case 99:
                    i = -1666757300;
                    break;
                case 100:
                    i = -1258349890;
                    break;
                case 101:
                    i = 436889039;
                    break;
                case 102:
                    i = 957581972;
                    break;
                case 103:
                    i = 1771306152;
                    break;
                case 104:
                    i = 479596745;
                    break;
                case 105:
                    i = 1594676112;
                    break;
                case 106:
                    i = -1212209231;
                    break;
                case 107:
                    i = -202445856;
                    break;
                case 108:
                    i = -141217298;
                    break;
                case 109:
                    i = -1829339593;
                    break;
                case 110:
                    i = 13738857;
                    break;
                case 111:
                    i = -959020115;
                    break;
                case 112:
                    i = -369924484;
                    break;
                case 113:
                    i = 2086694646;
                    break;
                case 114:
                    i = 1750347859;
                    break;
                case 115:
                    i = 1369835325;
                    break;
                case 116:
                    i = 594423953;
                    break;
                case 117:
                    i = 283425954;
                    break;
                case 118:
                    i = 951233062;
                    break;
                case 119:
                    i = 1345275384;
                    break;
                case 120:
                    i = -1768190963;
                    break;
                case 121:
                    i = 354129131;
                    break;
                case 122:
                    i = -442073278;
                    break;
                case 123:
                    i = -1226842511;
                    break;
                case 124:
                    i = -839147897;
                    break;
                case 125:
                    i = -2076799559;
                    break;
                case 126:
                    i = 579466875;
                    break;
                case 127:
                    i = -429229365;
                    break;
                case 128:
                    i = -228729080;
                    break;
                case 129:
                    i = 1811729619;
                    break;
                case 130:
                    i = 253179182;
                    break;
                case 131:
                    i = 457015037;
                    break;
                case 132:
                    i = -1863988210;
                    break;
                case 133:
                    i = -820136565;
                    break;
                case 134:
                    i = 1340646587;
                    break;
                case 135:
                    i = 261496114;
                    break;
                case 136:
                    i = 2033676321;
                    break;
                case 137:
                    i = 1559693431;
                    break;
                case 138:
                    i = 893821085;
                    break;
                case 139:
                    i = 1687667953;
                    break;
                case 140:
                    i = -703320678;
                    break;
                case 141:
                    i = 1850126667;
                    break;
                case 142:
                    i = 1428720798;
                    break;
                case 143:
                    i = -1128442315;
                    break;
                case 144:
                    i = 1614063451;
                    break;
                case 145:
                    i = 957329773;
                    break;
                case 146:
                    i = -485639736;
                    break;
                case 147:
                    i = 830122299;
                    break;
                case 148:
                    i = 884261768;
                    break;
                case 149:
                    i = -964893568;
                    break;
                case 150:
                    i = -340476500;
                    break;
                case 151:
                    i = 2084188703;
                    break;
                case 152:
                    i = -1439499494;
                    break;
                case 153:
                    i = 184779101;
                    break;
                case 154:
                    i = -1577179831;
                    break;
                case 155:
                    i = 1632363530;
                    break;
                case 156:
                    i = 974430055;
                    break;
                case 157:
                    i = -290283484;
                    break;
                case 158:
                    i = 2008126578;
                    break;
                case 159:
                    i = -1760058280;
                    break;
                case 160:
                    i = -1166757770;
                    break;
                case 161:
                    i = -390320855;
                    break;
                case 162:
                    i = -1901407007;
                    break;
                case 163:
                    i = 104257187;
                    break;
                case 164:
                    i = 1096509808;
                    break;
                case 165:
                    i = -1860765957;
                    break;
                case 166:
                    i = -2023336485;
                    break;
                case 167:
                    i = 759030339;
                    break;
                case 168:
                    i = -415714896;
                    break;
                case 169:
                    i = -1394548923;
                    break;
                case 170:
                    i = 389752161;
                    break;
                case 171:
                    i = 372754513;
                    break;
                case 172:
                    i = -1921253512;
                    break;
                case 173:
                    i = 1763923251;
                    break;
                case 174:
                    i = -1928699344;
                    break;
                case 175:
                    i = 1633880003;
                    break;
                case 176:
                    i = -490179714;
                    break;
                case 177:
                    i = -754219922;
                    break;
                case 178:
                    i = 1292542725;
                    break;
                case 179:
                    i = -1042252748;
                    break;
                case 180:
                    i = 820781655;
                    break;
                case 181:
                    i = -137690202;
                    break;
                case 182:
                    i = -975702379;
                    break;
                case 183:
                    i = 184158536;
                    break;
                case 184:
                    i = 1840113880;
                    break;
                case 185:
                    i = 946660318;
                    break;
                case 186:
                    i = -933803597;
                    break;
                case 187:
                    i = -793769412;
                    break;
                case 188:
                    i = 1861562758;
                    break;
                case 189:
                    i = 1110858623;
                    break;
                case 190:
                    i = -75072804;
                    break;
                case 191:
                    i = 832177430;
                    break;
                case 192:
                    i = -1459386483;
                    break;
                case 193:
                    i = 837387918;
                    break;
                case 194:
                    i = 994073607;
                    break;
                case 195:
                    i = -1005056484;
                    break;
                case 196:
                    i = 716174522;
                    break;
                case 197:
                    i = -759963393;
                    break;
                case 198:
                    i = -1886493814;
                    break;
                case 199:
                    i = -896020796;
                    break;
                case 200:
                    i = -1945084614;
                    break;
                case 201:
                    i = -1074168992;
                    break;
                case 202:
                    i = 2006439314;
                    break;
                case 203:
                    i = -880203843;
                    break;
                case 204:
                    i = -1476559283;
                    break;
                case 205:
                    i = -1094114767;
                    break;
                case 206:
                    i = 165192864;
                    break;
                case 207:
                    i = -825500928;
                    break;
                case 208:
                    i = 1956786906;
                    break;
                case 209:
                    i = -1479223086;
                    break;
                case 210:
                    i = -649570274;
                    break;
                case 211:
                    i = -987707789;
                    break;
                case 212:
                    i = 1527714843;
                    break;
                case 213:
                    i = 680357100;
                    break;
                case 214:
                    i = 918268881;
                    break;
                case 215:
                    i = -1010927833;
                    break;
                case 216:
                    i = -2049458185;
                    break;
                case 217:
                    i = -524871916;
                    break;
                case 218:
                    i = -1118716716;
                    break;
                case 219:
                    i = -1613608181;
                    break;
                case 220:
                    i = -1018221789;
                    break;
                case 221:
                    i = -1934078609;
                    break;
                case 222:
                    i = -1167591047;
                    break;
                case 223:
                    i = 1085557966;
                    break;
                case 224:
                    i = -1924337073;
                    break;
                case 225:
                    i = 323175514;
                    break;
                case 226:
                    i = -341956772;
                    break;
                case 227:
                    i = 1965389374;
                    break;
                case 228:
                    i = 1455257433;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 839770780;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -500811543;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -850053554;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1926972147;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -531434325;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1607355888;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1713101398;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1393558742;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 974324161;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1711863012;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1259901311;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -882895698;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1136267389;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 779526869;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1236181305;
                    break;
                case 244:
                    i = -500472854;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 640886532;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1074537882;
                    break;
                case 247:
                    i = 240712692;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 54210226;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1362530067;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 262681831;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1346128743;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1606675439;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 532822336;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1222998680;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1183940061;
                    break;
                default:
                    i = -1183367160;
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
            HJ = objArr;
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
        for (Package r0 : Package.getPackages()) {
            if (r0.getName().contains((String) yI((char) 851640320))) {
                HI = true;
                return;
            }
        }
    }

    public static boolean yH() {
        return HI;
    }

    private static Object yI(char c) {
        return ((Object[]) HJ)[c];
    }
}
