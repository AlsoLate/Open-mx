package a.a.a.b.b.a;

import dev.mx.addon.Addon;
import java.io.File;
import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/f.class */
public class f extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f144a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 1) {
            EF("§fSaving config named " + parameters[0]);
            File file = new File(Bh.field_1697.getPath() + File.separator + "mx-top" + File.separator + "cfg");
            if (!file.exists()) {
                file.mkdirs();
            }
            a.a.a.c.a.z.t = a.a.a.c.a.a("cfg" + File.separator + parameters[0] + ".cfg");
            Addon.b();
            a.a.a.c.a.z.t = a.a.a.c.a.a((String) a((char) (-2129199104)));
        } else {
            EF((String) a((char) (-1439039487)));
        }
        Addon.b();
    }

    public f() {
        super((String) a((char) (-1649737726)), (String) a((char) 1659174915));
    }

    static {
        int i;
        byte[] bytes = "JP\u0018\u00028/i\u0089\u0018¸ðFÍ¥Èýö@h#zq\u0086Ër\u009a\u008c=\u000b\u0010Ã\u0096ÅBf\u0080b/T=\u0007\u0093÷\r~òTÃ\u0006G/á\u0010iu-Ê\u0000Ï]\u00ad¢E7§O«&B1Xé".getBytes("ISO_8859_1");
        byte[] bytes2 = "ãSýÝ?ÊÄå".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1819314611;
                    break;
                case 1:
                    i = 1585125840;
                    break;
                case 2:
                    i = -230408761;
                    break;
                case 3:
                    i = 2041577749;
                    break;
                case 4:
                    i = 61547439;
                    break;
                case 5:
                    i = 571632387;
                    break;
                case 6:
                    i = -109077559;
                    break;
                case 7:
                    i = 620435455;
                    break;
                case 8:
                    i = -1382724579;
                    break;
                case 9:
                    i = 896435528;
                    break;
                case 10:
                    i = -603216639;
                    break;
                case 11:
                    i = 1028167417;
                    break;
                case 12:
                    i = 1658564225;
                    break;
                case 13:
                    i = -1070244316;
                    break;
                case 14:
                    i = 1041972530;
                    break;
                case 15:
                    i = -1391537596;
                    break;
                case 16:
                    i = -1937829251;
                    break;
                case 17:
                    i = -19635949;
                    break;
                case 18:
                    i = 1413146051;
                    break;
                case 19:
                    i = -1846642866;
                    break;
                case 20:
                    i = -1138929090;
                    break;
                case 21:
                    i = -1721769051;
                    break;
                case 22:
                    i = 2004622736;
                    break;
                case 23:
                    i = -794111959;
                    break;
                case 24:
                    i = -990465518;
                    break;
                case 25:
                    i = -897139371;
                    break;
                case 26:
                    i = -612844387;
                    break;
                case 27:
                    i = -1031370129;
                    break;
                case 28:
                    i = -1106189935;
                    break;
                case 29:
                    i = -1783196133;
                    break;
                case 30:
                    i = 1649489525;
                    break;
                case 31:
                    i = 2089133946;
                    break;
                case 32:
                    i = 905728014;
                    break;
                case 33:
                    i = 1212330117;
                    break;
                case 34:
                    i = -76208070;
                    break;
                case 35:
                    i = -336814494;
                    break;
                case 36:
                    i = -773407972;
                    break;
                case 37:
                    i = -1943514053;
                    break;
                case 38:
                    i = 1630903894;
                    break;
                case 39:
                    i = 1281347481;
                    break;
                case 40:
                    i = -957344758;
                    break;
                case 41:
                    i = -1188486591;
                    break;
                case 42:
                    i = -887823839;
                    break;
                case 43:
                    i = -2105159354;
                    break;
                case 44:
                    i = -1268439878;
                    break;
                case 45:
                    i = -1281037108;
                    break;
                case 46:
                    i = -1346383782;
                    break;
                case 47:
                    i = -1925040858;
                    break;
                case 48:
                    i = -1579838547;
                    break;
                case 49:
                    i = 1025630059;
                    break;
                case 50:
                    i = -1512507160;
                    break;
                case 51:
                    i = 1590022133;
                    break;
                case 52:
                    i = 1798386334;
                    break;
                case 53:
                    i = -368370524;
                    break;
                case 54:
                    i = 108924582;
                    break;
                case 55:
                    i = 286039708;
                    break;
                case 56:
                    i = 24295499;
                    break;
                case 57:
                    i = 404423627;
                    break;
                case 58:
                    i = 469004295;
                    break;
                case 59:
                    i = 238083052;
                    break;
                case 60:
                    i = 1176256905;
                    break;
                case 61:
                    i = -228073802;
                    break;
                case 62:
                    i = 1517406181;
                    break;
                case 63:
                    i = -1619142721;
                    break;
                case 64:
                    i = 1026312603;
                    break;
                case 65:
                    i = 1348380687;
                    break;
                case 66:
                    i = -1665008560;
                    break;
                case 67:
                    i = -1918589359;
                    break;
                case 68:
                    i = 309852941;
                    break;
                case 69:
                    i = -1520366825;
                    break;
                case 70:
                    i = 1658591262;
                    break;
                case 71:
                    i = 1814018879;
                    break;
                case 72:
                    i = 1455552241;
                    break;
                case 73:
                    i = 880342503;
                    break;
                case 74:
                    i = 562806717;
                    break;
                case 75:
                    i = -1594753128;
                    break;
                case 76:
                    i = -1531775348;
                    break;
                case 77:
                    i = -807058327;
                    break;
                case 78:
                    i = 1483560934;
                    break;
                case 79:
                    i = -1144978818;
                    break;
                case 80:
                    i = -263456136;
                    break;
                case 81:
                    i = -328700010;
                    break;
                case 82:
                    i = 718741264;
                    break;
                case 83:
                    i = -1290712532;
                    break;
                case 84:
                    i = 1656739571;
                    break;
                case 85:
                    i = 628831060;
                    break;
                case 86:
                    i = -248926323;
                    break;
                case 87:
                    i = -815339644;
                    break;
                case 88:
                    i = 991709694;
                    break;
                case 89:
                    i = 923968207;
                    break;
                case 90:
                    i = -1230589838;
                    break;
                case 91:
                    i = -1988375358;
                    break;
                case 92:
                    i = -2012673766;
                    break;
                case 93:
                    i = 1019878610;
                    break;
                case 94:
                    i = -191574389;
                    break;
                case 95:
                    i = 1038128898;
                    break;
                case 96:
                    i = 577066895;
                    break;
                case 97:
                    i = -633923601;
                    break;
                case 98:
                    i = 1919164918;
                    break;
                case 99:
                    i = 477348651;
                    break;
                case 100:
                    i = 1911755213;
                    break;
                case 101:
                    i = 104183765;
                    break;
                case 102:
                    i = -470376903;
                    break;
                case 103:
                    i = 543585985;
                    break;
                case 104:
                    i = -1362600155;
                    break;
                case 105:
                    i = 408591059;
                    break;
                case 106:
                    i = 1331971297;
                    break;
                case 107:
                    i = -1790617659;
                    break;
                case 108:
                    i = 1647269672;
                    break;
                case 109:
                    i = -1918410311;
                    break;
                case 110:
                    i = 449517518;
                    break;
                case 111:
                    i = -638635574;
                    break;
                case 112:
                    i = 1647135856;
                    break;
                case 113:
                    i = -1251683913;
                    break;
                case 114:
                    i = -852024047;
                    break;
                case 115:
                    i = -892712324;
                    break;
                case 116:
                    i = -899573224;
                    break;
                case 117:
                    i = 568236882;
                    break;
                case 118:
                    i = 2075072578;
                    break;
                case 119:
                    i = -870014750;
                    break;
                case 120:
                    i = 361112863;
                    break;
                case 121:
                    i = -1343610267;
                    break;
                case 122:
                    i = -1053415672;
                    break;
                case 123:
                    i = -1816490534;
                    break;
                case 124:
                    i = 1658446340;
                    break;
                case 125:
                    i = 753063229;
                    break;
                case 126:
                    i = 912020077;
                    break;
                case 127:
                    i = 2259274;
                    break;
                case 128:
                    i = -1268772637;
                    break;
                case 129:
                    i = -631510489;
                    break;
                case 130:
                    i = 520241737;
                    break;
                case 131:
                    i = -309095375;
                    break;
                case 132:
                    i = 73731210;
                    break;
                case 133:
                    i = 577802798;
                    break;
                case 134:
                    i = 1938180316;
                    break;
                case 135:
                    i = -1536634875;
                    break;
                case 136:
                    i = 207871871;
                    break;
                case 137:
                    i = -325516429;
                    break;
                case 138:
                    i = 1239695608;
                    break;
                case 139:
                    i = 1176536017;
                    break;
                case 140:
                    i = 2071323171;
                    break;
                case 141:
                    i = -360983678;
                    break;
                case 142:
                    i = -1146463652;
                    break;
                case 143:
                    i = 1152151662;
                    break;
                case 144:
                    i = -920112170;
                    break;
                case 145:
                    i = 2073598773;
                    break;
                case 146:
                    i = -1019144869;
                    break;
                case 147:
                    i = 753739847;
                    break;
                case 148:
                    i = 1361625702;
                    break;
                case 149:
                    i = 388093206;
                    break;
                case 150:
                    i = -1104879008;
                    break;
                case 151:
                    i = -881920601;
                    break;
                case 152:
                    i = -1627967905;
                    break;
                case 153:
                    i = -2111218682;
                    break;
                case 154:
                    i = -1634450512;
                    break;
                case 155:
                    i = 1361953928;
                    break;
                case 156:
                    i = -723265596;
                    break;
                case 157:
                    i = 111419810;
                    break;
                case 158:
                    i = -1239589325;
                    break;
                case 159:
                    i = -1333214120;
                    break;
                case 160:
                    i = -1721126434;
                    break;
                case 161:
                    i = -889266624;
                    break;
                case 162:
                    i = -6140298;
                    break;
                case 163:
                    i = -135943680;
                    break;
                case 164:
                    i = -2020220300;
                    break;
                case 165:
                    i = -884544890;
                    break;
                case 166:
                    i = 186364388;
                    break;
                case 167:
                    i = 856608360;
                    break;
                case 168:
                    i = 2096770004;
                    break;
                case 169:
                    i = -1719176313;
                    break;
                case 170:
                    i = 198525074;
                    break;
                case 171:
                    i = 89564156;
                    break;
                case 172:
                    i = 1742050403;
                    break;
                case 173:
                    i = 1412217987;
                    break;
                case 174:
                    i = -212308821;
                    break;
                case 175:
                    i = 540942258;
                    break;
                case 176:
                    i = 753991402;
                    break;
                case 177:
                    i = 1682192137;
                    break;
                case 178:
                    i = 603275671;
                    break;
                case 179:
                    i = 1275276876;
                    break;
                case 180:
                    i = -2073856957;
                    break;
                case 181:
                    i = -611746872;
                    break;
                case 182:
                    i = -837145922;
                    break;
                case 183:
                    i = 1951875663;
                    break;
                case 184:
                    i = 290221153;
                    break;
                case 185:
                    i = 1352499442;
                    break;
                case 186:
                    i = -273729900;
                    break;
                case 187:
                    i = 315459887;
                    break;
                case 188:
                    i = -1462741025;
                    break;
                case 189:
                    i = 264678836;
                    break;
                case 190:
                    i = -1531838154;
                    break;
                case 191:
                    i = 361985322;
                    break;
                case 192:
                    i = -1970922755;
                    break;
                case 193:
                    i = 1701677461;
                    break;
                case 194:
                    i = -1063552992;
                    break;
                case 195:
                    i = -1426224827;
                    break;
                case 196:
                    i = -297112645;
                    break;
                case 197:
                    i = -965533266;
                    break;
                case 198:
                    i = -1058473600;
                    break;
                case 199:
                    i = 77441262;
                    break;
                case 200:
                    i = -1688723980;
                    break;
                case 201:
                    i = 381387424;
                    break;
                case 202:
                    i = 381066182;
                    break;
                case 203:
                    i = 2117552148;
                    break;
                case 204:
                    i = 2027081572;
                    break;
                case 205:
                    i = 1226298461;
                    break;
                case 206:
                    i = -1880056516;
                    break;
                case 207:
                    i = -1590078085;
                    break;
                case 208:
                    i = 316907053;
                    break;
                case 209:
                    i = -496966996;
                    break;
                case 210:
                    i = -1669447775;
                    break;
                case 211:
                    i = 866950835;
                    break;
                case 212:
                    i = -1352811728;
                    break;
                case 213:
                    i = 1967929305;
                    break;
                case 214:
                    i = 422089527;
                    break;
                case 215:
                    i = 218176440;
                    break;
                case 216:
                    i = -1411708246;
                    break;
                case 217:
                    i = 848498535;
                    break;
                case 218:
                    i = -987498839;
                    break;
                case 219:
                    i = 1796434289;
                    break;
                case 220:
                    i = -878758160;
                    break;
                case 221:
                    i = -89932893;
                    break;
                case 222:
                    i = 676023586;
                    break;
                case 223:
                    i = 1231501687;
                    break;
                case 224:
                    i = -946745349;
                    break;
                case 225:
                    i = -1601482315;
                    break;
                case 226:
                    i = 1401436395;
                    break;
                case 227:
                    i = 321564141;
                    break;
                case 228:
                    i = -1266261165;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -95507431;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -355220292;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1768016543;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1508658534;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -20504920;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1961846890;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1864860781;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1263970162;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 763913528;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 682509021;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 309123575;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1051044567;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1201319643;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -962402112;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1020614223;
                    break;
                case 244:
                    i = -1004305031;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -2127770793;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1887847128;
                    break;
                case 247:
                    i = -1815329191;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 642930409;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1441800140;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1846526453;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1875141740;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -878138400;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -972087558;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -2008851874;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 238515468;
                    break;
                default:
                    i = 1147402325;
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
            f144a = objArr;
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
        return ((Object[]) f144a)[c];
    }
}
