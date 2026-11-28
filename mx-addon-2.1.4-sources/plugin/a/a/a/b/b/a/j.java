package a.a.a.b.b.a;

import a.a.a.b.a.a.i.K;
import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/j.class */
public class j extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f147a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        String strTrim;
        if (parameters.length == 0) {
            EE();
            return;
        }
        if (!Addon.r.d()) {
            EF("§4你不是管理员，无法设置头衔。§7你的 HWID: §f" + a.a.a.a.b.k.a.a());
            return;
        }
        if (Bh.field_1724 == null) {
            return;
        }
        String string = Bh.field_1724.method_5477().getString();
        if (parameters.length == 1) {
            strTrim = parameters[0].trim();
        } else {
            string = parameters[0].trim();
            strTrim = String.join((String) a((char) (-2065432576)), (CharSequence[]) Arrays.copyOfRange(parameters, 1, parameters.length)).trim();
        }
        if (string.isEmpty()) {
            EE();
            return;
        }
        boolean z = strTrim.equalsIgnoreCase((String) a((char) 1736048641)) || strTrim.equalsIgnoreCase((String) a((char) 1110507522));
        if (z) {
            strTrim = (String) a((char) 1591476227);
        }
        if (strTrim.length() > 16) {
            strTrim = strTrim.substring(0, 16);
        }
        K.Rv.Gi(string, strTrim);
        if (z) {
            EF("§f已清除 §e" + string + "§f 的头衔");
        } else {
            EF("§f已将 §e" + string + "§f 的头衔设置为 §c[" + strTrim + "]§f");
        }
    }

    public j() {
        super((String) a((char) (-1209794556)), (String) a((char) (-823394299)));
    }

    static {
        int i;
        byte[] bytes = ">\u0010æbJK¨\u008eÿ ^Aùx\u0082¦[ç\u009fØVo³IY?\u0084\u0084Wt¥:5\u0080ð®ÌT®Ð5ßw\u0088\\\u0016\u0019¦=\fÂ\u0082\u008e3\u007fÅ\u000fú\u00ad[d\u009a)ô\u001eS\u009f/\u001edÖÂú!V./\u0011¡\u001e+èä\u001círÅ9Ë\u0005P©Q\u001fìàð[ä¡\u0080j[Y:¹\u0004îTÎ2_(\u000b\u0085Ó£\u001e\u000f.".getBytes("ISO_8859_1");
        byte[] bytes2 = "Ê®#\u0085dµ\u0010\u0080".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 2143759520;
                    break;
                case 1:
                    i = 859893578;
                    break;
                case 2:
                    i = -1915822183;
                    break;
                case 3:
                    i = 1011106765;
                    break;
                case 4:
                    i = 1267959875;
                    break;
                case 5:
                    i = -110988559;
                    break;
                case 6:
                    i = -139803668;
                    break;
                case 7:
                    i = 202471683;
                    break;
                case 8:
                    i = 1137698980;
                    break;
                case 9:
                    i = 1822450899;
                    break;
                case 10:
                    i = 754876500;
                    break;
                case 11:
                    i = -735109726;
                    break;
                case 12:
                    i = 520163534;
                    break;
                case 13:
                    i = -83264158;
                    break;
                case 14:
                    i = -962372522;
                    break;
                case 15:
                    i = -1393316075;
                    break;
                case 16:
                    i = 2129424185;
                    break;
                case 17:
                    i = -1094586578;
                    break;
                case 18:
                    i = 2022494308;
                    break;
                case 19:
                    i = -466934414;
                    break;
                case 20:
                    i = -136616921;
                    break;
                case 21:
                    i = -597497105;
                    break;
                case 22:
                    i = 1115757824;
                    break;
                case 23:
                    i = 354819988;
                    break;
                case 24:
                    i = -1824205374;
                    break;
                case 25:
                    i = -1395608962;
                    break;
                case 26:
                    i = 352324963;
                    break;
                case 27:
                    i = 1301955338;
                    break;
                case 28:
                    i = 1606940339;
                    break;
                case 29:
                    i = 207765853;
                    break;
                case 30:
                    i = 1888976771;
                    break;
                case 31:
                    i = 687274713;
                    break;
                case 32:
                    i = 430798385;
                    break;
                case 33:
                    i = -2091720831;
                    break;
                case 34:
                    i = 735670874;
                    break;
                case 35:
                    i = -430903114;
                    break;
                case 36:
                    i = -1831707316;
                    break;
                case 37:
                    i = -769181260;
                    break;
                case 38:
                    i = 891265019;
                    break;
                case 39:
                    i = 2017077165;
                    break;
                case 40:
                    i = -2127407115;
                    break;
                case 41:
                    i = 1966394597;
                    break;
                case 42:
                    i = 2105856319;
                    break;
                case 43:
                    i = 1090744972;
                    break;
                case 44:
                    i = -427999369;
                    break;
                case 45:
                    i = -1240220767;
                    break;
                case 46:
                    i = 1916575888;
                    break;
                case 47:
                    i = -1539332674;
                    break;
                case 48:
                    i = -1552017708;
                    break;
                case 49:
                    i = -38773223;
                    break;
                case 50:
                    i = 1962291311;
                    break;
                case 51:
                    i = 1328538796;
                    break;
                case 52:
                    i = -1378366959;
                    break;
                case 53:
                    i = -13423841;
                    break;
                case 54:
                    i = -1686170580;
                    break;
                case 55:
                    i = 1212398757;
                    break;
                case 56:
                    i = 402549970;
                    break;
                case 57:
                    i = -2008368347;
                    break;
                case 58:
                    i = -559447096;
                    break;
                case 59:
                    i = -1588653314;
                    break;
                case 60:
                    i = -526795473;
                    break;
                case 61:
                    i = -540210405;
                    break;
                case 62:
                    i = -2001110746;
                    break;
                case 63:
                    i = 1807941800;
                    break;
                case 64:
                    i = -1444398564;
                    break;
                case 65:
                    i = -1922936298;
                    break;
                case 66:
                    i = -1461161883;
                    break;
                case 67:
                    i = 425076336;
                    break;
                case 68:
                    i = -913834720;
                    break;
                case 69:
                    i = -1388517590;
                    break;
                case 70:
                    i = 456640738;
                    break;
                case 71:
                    i = 1230775403;
                    break;
                case 72:
                    i = -142791628;
                    break;
                case 73:
                    i = -418958447;
                    break;
                case 74:
                    i = 531767238;
                    break;
                case 75:
                    i = -1697440036;
                    break;
                case 76:
                    i = -2036088380;
                    break;
                case 77:
                    i = 678007989;
                    break;
                case 78:
                    i = -659812793;
                    break;
                case 79:
                    i = 539597775;
                    break;
                case 80:
                    i = -348853603;
                    break;
                case 81:
                    i = 521647228;
                    break;
                case 82:
                    i = 1785800170;
                    break;
                case 83:
                    i = -1557260486;
                    break;
                case 84:
                    i = 870730456;
                    break;
                case 85:
                    i = 1836433019;
                    break;
                case 86:
                    i = -144565761;
                    break;
                case 87:
                    i = -658698673;
                    break;
                case 88:
                    i = 1907087613;
                    break;
                case 89:
                    i = -589600533;
                    break;
                case 90:
                    i = -1367903386;
                    break;
                case 91:
                    i = -1143378729;
                    break;
                case 92:
                    i = 797649511;
                    break;
                case 93:
                    i = -1702639587;
                    break;
                case 94:
                    i = 2005678304;
                    break;
                case 95:
                    i = -2111399339;
                    break;
                case 96:
                    i = -1988532867;
                    break;
                case 97:
                    i = 1704355048;
                    break;
                case 98:
                    i = 487088097;
                    break;
                case 99:
                    i = 1736088409;
                    break;
                case 100:
                    i = 86711941;
                    break;
                case 101:
                    i = -1633224326;
                    break;
                case 102:
                    i = -843381601;
                    break;
                case 103:
                    i = 246540255;
                    break;
                case 104:
                    i = -1940918958;
                    break;
                case 105:
                    i = 1489951044;
                    break;
                case 106:
                    i = 1613804609;
                    break;
                case 107:
                    i = -2108291909;
                    break;
                case 108:
                    i = 858355220;
                    break;
                case 109:
                    i = -346293597;
                    break;
                case 110:
                    i = 1389509803;
                    break;
                case 111:
                    i = 1128466028;
                    break;
                case 112:
                    i = 1527261598;
                    break;
                case 113:
                    i = 1849620438;
                    break;
                case 114:
                    i = 1306319342;
                    break;
                case 115:
                    i = 226979883;
                    break;
                case 116:
                    i = 741739635;
                    break;
                case 117:
                    i = -199055078;
                    break;
                case 118:
                    i = 638367040;
                    break;
                case 119:
                    i = 2138908551;
                    break;
                case 120:
                    i = -394645198;
                    break;
                case 121:
                    i = 11347275;
                    break;
                case 122:
                    i = -2065758054;
                    break;
                case 123:
                    i = 64056696;
                    break;
                case 124:
                    i = -1394225242;
                    break;
                case 125:
                    i = -2129448668;
                    break;
                case 126:
                    i = 1843483661;
                    break;
                case 127:
                    i = -534963920;
                    break;
                case 128:
                    i = 2034633013;
                    break;
                case 129:
                    i = -1641773289;
                    break;
                case 130:
                    i = -1680372515;
                    break;
                case 131:
                    i = 638417621;
                    break;
                case 132:
                    i = -1146889286;
                    break;
                case 133:
                    i = -628589719;
                    break;
                case 134:
                    i = -321184896;
                    break;
                case 135:
                    i = 1076994135;
                    break;
                case 136:
                    i = -789723845;
                    break;
                case 137:
                    i = -1421355572;
                    break;
                case 138:
                    i = -701424534;
                    break;
                case 139:
                    i = -1534657111;
                    break;
                case 140:
                    i = 1870470989;
                    break;
                case 141:
                    i = -1120276069;
                    break;
                case 142:
                    i = -1347009144;
                    break;
                case 143:
                    i = -920940017;
                    break;
                case 144:
                    i = 1860384584;
                    break;
                case 145:
                    i = 1689813522;
                    break;
                case 146:
                    i = -408732563;
                    break;
                case 147:
                    i = 701174967;
                    break;
                case 148:
                    i = -393700679;
                    break;
                case 149:
                    i = -681671478;
                    break;
                case 150:
                    i = 844395197;
                    break;
                case 151:
                    i = 343920424;
                    break;
                case 152:
                    i = -261409918;
                    break;
                case 153:
                    i = 785133958;
                    break;
                case 154:
                    i = 720154899;
                    break;
                case 155:
                    i = 313993506;
                    break;
                case 156:
                    i = -1158799415;
                    break;
                case 157:
                    i = 1219695563;
                    break;
                case 158:
                    i = -1185289968;
                    break;
                case 159:
                    i = 1586823486;
                    break;
                case 160:
                    i = -1502061964;
                    break;
                case 161:
                    i = 822771245;
                    break;
                case 162:
                    i = -726136820;
                    break;
                case 163:
                    i = -1898946120;
                    break;
                case 164:
                    i = 1808641931;
                    break;
                case 165:
                    i = 1082004144;
                    break;
                case 166:
                    i = -964306276;
                    break;
                case 167:
                    i = -361288183;
                    break;
                case 168:
                    i = 1893695993;
                    break;
                case 169:
                    i = -1339224182;
                    break;
                case 170:
                    i = 400304892;
                    break;
                case 171:
                    i = -80882570;
                    break;
                case 172:
                    i = -2054593751;
                    break;
                case 173:
                    i = 1575653150;
                    break;
                case 174:
                    i = 2115487204;
                    break;
                case 175:
                    i = -2056578109;
                    break;
                case 176:
                    i = -91776303;
                    break;
                case 177:
                    i = 1989935969;
                    break;
                case 178:
                    i = -462749861;
                    break;
                case 179:
                    i = 159357445;
                    break;
                case 180:
                    i = 926148039;
                    break;
                case 181:
                    i = -397116109;
                    break;
                case 182:
                    i = -1949048971;
                    break;
                case 183:
                    i = 154894810;
                    break;
                case 184:
                    i = -2072560252;
                    break;
                case 185:
                    i = -526343790;
                    break;
                case 186:
                    i = -415227415;
                    break;
                case 187:
                    i = 737977168;
                    break;
                case 188:
                    i = 1764061702;
                    break;
                case 189:
                    i = 1314935217;
                    break;
                case 190:
                    i = -1770482328;
                    break;
                case 191:
                    i = -652605170;
                    break;
                case 192:
                    i = -2015251728;
                    break;
                case 193:
                    i = -825728576;
                    break;
                case 194:
                    i = -1274959935;
                    break;
                case 195:
                    i = 1312907837;
                    break;
                case 196:
                    i = -1359381241;
                    break;
                case 197:
                    i = -1678248882;
                    break;
                case 198:
                    i = -1732833016;
                    break;
                case 199:
                    i = -1750194376;
                    break;
                case 200:
                    i = -1718250642;
                    break;
                case 201:
                    i = -701348115;
                    break;
                case 202:
                    i = -1882917913;
                    break;
                case 203:
                    i = 443107667;
                    break;
                case 204:
                    i = -2055811387;
                    break;
                case 205:
                    i = -1064893704;
                    break;
                case 206:
                    i = -2029986057;
                    break;
                case 207:
                    i = -1069828829;
                    break;
                case 208:
                    i = 594476610;
                    break;
                case 209:
                    i = -2084536996;
                    break;
                case 210:
                    i = 650746086;
                    break;
                case 211:
                    i = -387116799;
                    break;
                case 212:
                    i = -651935822;
                    break;
                case 213:
                    i = -1877978125;
                    break;
                case 214:
                    i = -2118348868;
                    break;
                case 215:
                    i = 1611361035;
                    break;
                case 216:
                    i = -1162914500;
                    break;
                case 217:
                    i = 1818778233;
                    break;
                case 218:
                    i = -1812180773;
                    break;
                case 219:
                    i = 17815471;
                    break;
                case 220:
                    i = -393476471;
                    break;
                case 221:
                    i = 1660346610;
                    break;
                case 222:
                    i = 1941142992;
                    break;
                case 223:
                    i = -394322337;
                    break;
                case 224:
                    i = 341610072;
                    break;
                case 225:
                    i = 303734274;
                    break;
                case 226:
                    i = -2060189293;
                    break;
                case 227:
                    i = -18545119;
                    break;
                case 228:
                    i = 862947967;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 429124960;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1690998342;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -176434095;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -620096881;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1509820766;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -212152552;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 188288942;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1315818718;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 301238772;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -111659123;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -283924850;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -206753113;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1844856216;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -638238204;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 283572374;
                    break;
                case 244:
                    i = 551444791;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1331191231;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1901521098;
                    break;
                case 247:
                    i = -1600556393;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 291447445;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1756437065;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1783006907;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1113895651;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1222835313;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1404318726;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 629557750;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 982016170;
                    break;
                default:
                    i = -768700874;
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
            f147a = objArr;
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
            return new String[]{(String) a((char) (-882966527))};
        }
        if (count == 2) {
            return new String[]{(String) a((char) (-444596223))};
        }
        return null;
    }

    private static Object a(char c) {
        return ((Object[]) f147a)[c];
    }
}
