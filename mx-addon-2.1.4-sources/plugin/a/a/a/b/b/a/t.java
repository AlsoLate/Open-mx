package a.a.a.b.b.a;

import a.a.a.b.a.a.i.C0174o;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/t.class */
public class t extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f156a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
            return;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : Arrays.stream(parameters).toList()) {
            if (z) {
                sb.append(str);
                z = false;
            } else {
                sb.append((String) a((char) 159252480)).append(str);
            }
        }
        C0174o.rV.sm.ad(sb.toString());
    }

    public t() {
        super((String) a((char) (-239468543)), (String) a((char) (-324796414)));
    }

    static {
        int i;
        byte[] bytes = "3D.ô2ÉÀW(þ¿ó3ü\u001cÙÔ?À1³\bMq\u0015¦ß(®\u000f´\u0091\t]\u0097RæH8\u009cv Ê¡\u0081*BÌüû§\u0004\u001e°\u0097ó".getBytes("ISO_8859_1");
        byte[] bytes2 = "vBf\u0081\u000f±\u0005D".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1651584178;
                    break;
                case 1:
                    i = 1294704275;
                    break;
                case 2:
                    i = -1623104558;
                    break;
                case 3:
                    i = -1005328322;
                    break;
                case 4:
                    i = 1105321884;
                    break;
                case 5:
                    i = 180160903;
                    break;
                case 6:
                    i = -1489207905;
                    break;
                case 7:
                    i = -1580255799;
                    break;
                case 8:
                    i = -980326324;
                    break;
                case 9:
                    i = -1483050251;
                    break;
                case 10:
                    i = 222968969;
                    break;
                case 11:
                    i = 574683824;
                    break;
                case 12:
                    i = -1979680590;
                    break;
                case 13:
                    i = 1538763660;
                    break;
                case 14:
                    i = 1547810908;
                    break;
                case 15:
                    i = 481426865;
                    break;
                case 16:
                    i = 1223688742;
                    break;
                case 17:
                    i = -1986288561;
                    break;
                case 18:
                    i = -1492102789;
                    break;
                case 19:
                    i = -416542996;
                    break;
                case 20:
                    i = 459861482;
                    break;
                case 21:
                    i = 106431063;
                    break;
                case 22:
                    i = -221717736;
                    break;
                case 23:
                    i = 3571346;
                    break;
                case 24:
                    i = 1292385025;
                    break;
                case 25:
                    i = -373192463;
                    break;
                case 26:
                    i = -1046980198;
                    break;
                case 27:
                    i = 1000193740;
                    break;
                case 28:
                    i = -583727373;
                    break;
                case 29:
                    i = 1714855065;
                    break;
                case 30:
                    i = 228474796;
                    break;
                case 31:
                    i = 765402483;
                    break;
                case 32:
                    i = 2146534699;
                    break;
                case 33:
                    i = 2018602566;
                    break;
                case 34:
                    i = 538014560;
                    break;
                case 35:
                    i = 1912322594;
                    break;
                case 36:
                    i = 829772353;
                    break;
                case 37:
                    i = -1464368345;
                    break;
                case 38:
                    i = 1912239877;
                    break;
                case 39:
                    i = 520361627;
                    break;
                case 40:
                    i = 1137744355;
                    break;
                case 41:
                    i = -451893031;
                    break;
                case 42:
                    i = 1801354092;
                    break;
                case 43:
                    i = 1507846630;
                    break;
                case 44:
                    i = 1237121906;
                    break;
                case 45:
                    i = 759927363;
                    break;
                case 46:
                    i = -1690417372;
                    break;
                case 47:
                    i = -1620304045;
                    break;
                case 48:
                    i = -1900399243;
                    break;
                case 49:
                    i = -2013877376;
                    break;
                case 50:
                    i = 1367812539;
                    break;
                case 51:
                    i = 373496090;
                    break;
                case 52:
                    i = 1742859882;
                    break;
                case 53:
                    i = 936892883;
                    break;
                case 54:
                    i = 994274861;
                    break;
                case 55:
                    i = -1323194992;
                    break;
                case 56:
                    i = -1547752828;
                    break;
                case 57:
                    i = 1582709024;
                    break;
                case 58:
                    i = 1413153825;
                    break;
                case 59:
                    i = 1058881660;
                    break;
                case 60:
                    i = -1624551317;
                    break;
                case 61:
                    i = 771036467;
                    break;
                case 62:
                    i = -1223932482;
                    break;
                case 63:
                    i = -683240347;
                    break;
                case 64:
                    i = 50052334;
                    break;
                case 65:
                    i = 776970373;
                    break;
                case 66:
                    i = 1221600928;
                    break;
                case 67:
                    i = -1851962195;
                    break;
                case 68:
                    i = 929580827;
                    break;
                case 69:
                    i = 1006186750;
                    break;
                case 70:
                    i = 517744046;
                    break;
                case 71:
                    i = -706171893;
                    break;
                case 72:
                    i = 264523456;
                    break;
                case 73:
                    i = 1251869793;
                    break;
                case 74:
                    i = -1352151805;
                    break;
                case 75:
                    i = -195394574;
                    break;
                case 76:
                    i = -928444703;
                    break;
                case 77:
                    i = 721213168;
                    break;
                case 78:
                    i = 939696790;
                    break;
                case 79:
                    i = 1645768084;
                    break;
                case 80:
                    i = -179739174;
                    break;
                case 81:
                    i = -518931362;
                    break;
                case 82:
                    i = 1378009129;
                    break;
                case 83:
                    i = 522286580;
                    break;
                case 84:
                    i = -2087429496;
                    break;
                case 85:
                    i = 1699683784;
                    break;
                case 86:
                    i = -303851769;
                    break;
                case 87:
                    i = 700747292;
                    break;
                case 88:
                    i = 1129115639;
                    break;
                case 89:
                    i = -162938754;
                    break;
                case 90:
                    i = 277839370;
                    break;
                case 91:
                    i = -935429568;
                    break;
                case 92:
                    i = -544008232;
                    break;
                case 93:
                    i = -1559677244;
                    break;
                case 94:
                    i = -419036508;
                    break;
                case 95:
                    i = 291243830;
                    break;
                case 96:
                    i = -1782387939;
                    break;
                case 97:
                    i = 830350456;
                    break;
                case 98:
                    i = 1455178401;
                    break;
                case 99:
                    i = -748173465;
                    break;
                case 100:
                    i = 357329128;
                    break;
                case 101:
                    i = 2092184395;
                    break;
                case 102:
                    i = 171157984;
                    break;
                case 103:
                    i = -2089244463;
                    break;
                case 104:
                    i = 1534545919;
                    break;
                case 105:
                    i = 1668130132;
                    break;
                case 106:
                    i = -2104043691;
                    break;
                case 107:
                    i = -1599534449;
                    break;
                case 108:
                    i = 1630273391;
                    break;
                case 109:
                    i = 775085100;
                    break;
                case 110:
                    i = 1995676228;
                    break;
                case 111:
                    i = 890519997;
                    break;
                case 112:
                    i = 2031308154;
                    break;
                case 113:
                    i = 1136674632;
                    break;
                case 114:
                    i = 1703164106;
                    break;
                case 115:
                    i = 1139972884;
                    break;
                case 116:
                    i = 116180730;
                    break;
                case 117:
                    i = 677483254;
                    break;
                case 118:
                    i = -739675121;
                    break;
                case 119:
                    i = -821404903;
                    break;
                case 120:
                    i = 387701523;
                    break;
                case 121:
                    i = 946929245;
                    break;
                case 122:
                    i = 593102153;
                    break;
                case 123:
                    i = 539902007;
                    break;
                case 124:
                    i = 1952568125;
                    break;
                case 125:
                    i = -1407302643;
                    break;
                case 126:
                    i = -589070487;
                    break;
                case 127:
                    i = -2081913663;
                    break;
                case 128:
                    i = 1656985686;
                    break;
                case 129:
                    i = 454061330;
                    break;
                case 130:
                    i = -349977412;
                    break;
                case 131:
                    i = 452688132;
                    break;
                case 132:
                    i = -1359499101;
                    break;
                case 133:
                    i = -1918208597;
                    break;
                case 134:
                    i = -912156041;
                    break;
                case 135:
                    i = -1219551101;
                    break;
                case 136:
                    i = 1789523525;
                    break;
                case 137:
                    i = -671960409;
                    break;
                case 138:
                    i = 1767764605;
                    break;
                case 139:
                    i = 1618306166;
                    break;
                case 140:
                    i = 1822945209;
                    break;
                case 141:
                    i = 1805209051;
                    break;
                case 142:
                    i = 2107569026;
                    break;
                case 143:
                    i = -2107319752;
                    break;
                case 144:
                    i = -1981694714;
                    break;
                case 145:
                    i = 1939490005;
                    break;
                case 146:
                    i = 1586555032;
                    break;
                case 147:
                    i = 2024025303;
                    break;
                case 148:
                    i = -698804727;
                    break;
                case 149:
                    i = 414958543;
                    break;
                case 150:
                    i = 1885901702;
                    break;
                case 151:
                    i = 253662644;
                    break;
                case 152:
                    i = 81318356;
                    break;
                case 153:
                    i = 2062670993;
                    break;
                case 154:
                    i = 2020970466;
                    break;
                case 155:
                    i = 1115425277;
                    break;
                case 156:
                    i = -152777202;
                    break;
                case 157:
                    i = -1262695342;
                    break;
                case 158:
                    i = -448087717;
                    break;
                case 159:
                    i = 2052979342;
                    break;
                case 160:
                    i = -1795466089;
                    break;
                case 161:
                    i = 589788412;
                    break;
                case 162:
                    i = 1728961635;
                    break;
                case 163:
                    i = 1116459608;
                    break;
                case 164:
                    i = 1195274037;
                    break;
                case 165:
                    i = -211836357;
                    break;
                case 166:
                    i = 1482621578;
                    break;
                case 167:
                    i = 724078277;
                    break;
                case 168:
                    i = -1590938785;
                    break;
                case 169:
                    i = 1715098563;
                    break;
                case 170:
                    i = 710617937;
                    break;
                case 171:
                    i = -1782768838;
                    break;
                case 172:
                    i = -1653352968;
                    break;
                case 173:
                    i = 1586632793;
                    break;
                case 174:
                    i = -29006667;
                    break;
                case 175:
                    i = 1400461846;
                    break;
                case 176:
                    i = -898852492;
                    break;
                case 177:
                    i = 965618607;
                    break;
                case 178:
                    i = -1063495133;
                    break;
                case 179:
                    i = -1027085787;
                    break;
                case 180:
                    i = 25331277;
                    break;
                case 181:
                    i = -205193046;
                    break;
                case 182:
                    i = -753796278;
                    break;
                case 183:
                    i = -1653660002;
                    break;
                case 184:
                    i = 1162693672;
                    break;
                case 185:
                    i = -1810545807;
                    break;
                case 186:
                    i = -1338130432;
                    break;
                case 187:
                    i = -1757679058;
                    break;
                case 188:
                    i = -1875171276;
                    break;
                case 189:
                    i = 1497144790;
                    break;
                case 190:
                    i = -63331535;
                    break;
                case 191:
                    i = -572965286;
                    break;
                case 192:
                    i = 839050852;
                    break;
                case 193:
                    i = 1508094783;
                    break;
                case 194:
                    i = 1675947833;
                    break;
                case 195:
                    i = 927033286;
                    break;
                case 196:
                    i = -1582478451;
                    break;
                case 197:
                    i = 206252727;
                    break;
                case 198:
                    i = 814178406;
                    break;
                case 199:
                    i = 56937996;
                    break;
                case 200:
                    i = -969439320;
                    break;
                case 201:
                    i = 1799206191;
                    break;
                case 202:
                    i = -230538136;
                    break;
                case 203:
                    i = -1988927979;
                    break;
                case 204:
                    i = -573212267;
                    break;
                case 205:
                    i = 1437035769;
                    break;
                case 206:
                    i = 1885640935;
                    break;
                case 207:
                    i = 1609353415;
                    break;
                case 208:
                    i = -1527522903;
                    break;
                case 209:
                    i = 91421606;
                    break;
                case 210:
                    i = -1231926081;
                    break;
                case 211:
                    i = 846576779;
                    break;
                case 212:
                    i = -947411966;
                    break;
                case 213:
                    i = -2058266241;
                    break;
                case 214:
                    i = -1744952112;
                    break;
                case 215:
                    i = -676438457;
                    break;
                case 216:
                    i = 842619085;
                    break;
                case 217:
                    i = 1545151353;
                    break;
                case 218:
                    i = 301528584;
                    break;
                case 219:
                    i = 1713945294;
                    break;
                case 220:
                    i = -1966090978;
                    break;
                case 221:
                    i = -206124379;
                    break;
                case 222:
                    i = 1007690338;
                    break;
                case 223:
                    i = 2019822057;
                    break;
                case 224:
                    i = 153614192;
                    break;
                case 225:
                    i = -780718947;
                    break;
                case 226:
                    i = -920611790;
                    break;
                case 227:
                    i = -291769918;
                    break;
                case 228:
                    i = -1992082509;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1979039172;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -782063893;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 2022253378;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -53933202;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 2100561915;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1262046896;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -350028324;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 872118757;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 536723565;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1447112746;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1522004208;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 886671408;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1063635484;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -417287953;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -198332742;
                    break;
                case 244:
                    i = 1077301527;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -783046965;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1804141857;
                    break;
                case 247:
                    i = -741019208;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 153982495;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -2147324287;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -79544595;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -2100967715;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 684956894;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1980257519;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1717956446;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 20379574;
                    break;
                default:
                    i = 931620366;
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
            f156a = objArr;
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
        return null;
    }

    private static Object a(char c) {
        return ((Object[]) f156a)[c];
    }
}
