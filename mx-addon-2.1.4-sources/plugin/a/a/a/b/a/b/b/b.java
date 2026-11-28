package a.a.a.b.a.b.b;

import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;
import org.lwjgl.glfw.GLFW;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b/b.class */
public class b extends a.a.a.b.a.b.a {
    private int m;
    private boolean n;
    public boolean l;
    private final int k;
    private boolean o;
    static Object p;

    public int t() {
        return this.k;
    }

    public boolean p() {
        return this.n;
    }

    public void s(boolean holdEnable) {
        this.o = holdEnable;
    }

    public String n() {
        if (this.m == -1) {
            return (String) u((char) 588775424);
        }
        if (this.m < -1) {
            return "Mouse" + (Math.abs(this.m) - 1);
        }
        String strGlfwGetKeyName = this.m > 0 ? GLFW.glfwGetKeyName(this.m, GLFW.glfwGetKeyScancode(this.m)) : (String) u((char) 853868544);
        if (strGlfwGetKeyName == null) {
            try {
                for (Field field : GLFW.class.getDeclaredFields()) {
                    if (field.getName().startsWith((String) u((char) 445317121)) && ((Integer) field.get(null)).intValue() == this.m) {
                        String strSubstring = field.getName().substring(((String) u((char) (-1512308735))).length());
                        strGlfwGetKeyName = strSubstring.substring(0, 1).toUpperCase() + strSubstring.substring(1).toLowerCase();
                    }
                }
            } catch (Exception e) {
                strGlfwGetKeyName = (String) u((char) (-1230045184));
            }
        }
        return strGlfwGetKeyName == null ? "Unknown " + this.m : strGlfwGetKeyName.toUpperCase();
    }

    static {
        int i;
        byte[] bytes = "H|³f±ñK+7w[wü¿\u0081]\u001fUë¤\bíö\u0083\u0001íî\u009aï Î°~Î]ñûæAê]$£$EÕ\u0087ª;\u008b\u000f\u0005®[:ß".getBytes("ISO_8859_1");
        byte[] bytes2 = "ã[ûÌ¡ëÊc".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 349451046;
                    break;
                case 1:
                    i = -417491722;
                    break;
                case 2:
                    i = -895812482;
                    break;
                case 3:
                    i = 294766877;
                    break;
                case 4:
                    i = -892246675;
                    break;
                case 5:
                    i = -187418799;
                    break;
                case 6:
                    i = -945046021;
                    break;
                case 7:
                    i = 1549538087;
                    break;
                case 8:
                    i = 1474980537;
                    break;
                case 9:
                    i = 1854268827;
                    break;
                case 10:
                    i = -575633304;
                    break;
                case 11:
                    i = 1494336151;
                    break;
                case 12:
                    i = 1577531188;
                    break;
                case 13:
                    i = 1459458251;
                    break;
                case 14:
                    i = -1329169055;
                    break;
                case 15:
                    i = -1738324779;
                    break;
                case 16:
                    i = -2095519634;
                    break;
                case 17:
                    i = -1817923196;
                    break;
                case 18:
                    i = 1870681880;
                    break;
                case 19:
                    i = 2143687273;
                    break;
                case 20:
                    i = -1031914235;
                    break;
                case 21:
                    i = 309004761;
                    break;
                case 22:
                    i = 1068840450;
                    break;
                case 23:
                    i = 1922057505;
                    break;
                case 24:
                    i = 992713329;
                    break;
                case 25:
                    i = -1789352640;
                    break;
                case 26:
                    i = -764628945;
                    break;
                case 27:
                    i = 209022437;
                    break;
                case 28:
                    i = 1168649820;
                    break;
                case 29:
                    i = -1549470173;
                    break;
                case 30:
                    i = -1718850124;
                    break;
                case 31:
                    i = -361914850;
                    break;
                case 32:
                    i = 166205016;
                    break;
                case 33:
                    i = -1031336457;
                    break;
                case 34:
                    i = 1768675100;
                    break;
                case 35:
                    i = -1842680898;
                    break;
                case 36:
                    i = 1797633534;
                    break;
                case 37:
                    i = -23043562;
                    break;
                case 38:
                    i = 800496072;
                    break;
                case 39:
                    i = 1775287053;
                    break;
                case 40:
                    i = 1566217605;
                    break;
                case 41:
                    i = 1797561594;
                    break;
                case 42:
                    i = -1873871379;
                    break;
                case 43:
                    i = 1424210299;
                    break;
                case 44:
                    i = -1491438283;
                    break;
                case 45:
                    i = -755610999;
                    break;
                case 46:
                    i = -1536336885;
                    break;
                case 47:
                    i = 1470121183;
                    break;
                case 48:
                    i = -1449558875;
                    break;
                case 49:
                    i = -1021735410;
                    break;
                case 50:
                    i = 1212824824;
                    break;
                case 51:
                    i = -1303339449;
                    break;
                case 52:
                    i = 567318072;
                    break;
                case 53:
                    i = 39525558;
                    break;
                case 54:
                    i = -1670069346;
                    break;
                case 55:
                    i = -904181693;
                    break;
                case 56:
                    i = 1866561325;
                    break;
                case 57:
                    i = -1189407728;
                    break;
                case 58:
                    i = -372268495;
                    break;
                case 59:
                    i = 794118214;
                    break;
                case 60:
                    i = -384965366;
                    break;
                case 61:
                    i = 319853737;
                    break;
                case 62:
                    i = 2118819477;
                    break;
                case 63:
                    i = 1508588006;
                    break;
                case 64:
                    i = 791419905;
                    break;
                case 65:
                    i = 752096867;
                    break;
                case 66:
                    i = 1829720153;
                    break;
                case 67:
                    i = -1238403332;
                    break;
                case 68:
                    i = 1572636813;
                    break;
                case 69:
                    i = 625730163;
                    break;
                case 70:
                    i = 859561929;
                    break;
                case 71:
                    i = 915060444;
                    break;
                case 72:
                    i = 572729095;
                    break;
                case 73:
                    i = 1089945548;
                    break;
                case 74:
                    i = -223435719;
                    break;
                case 75:
                    i = 1685054761;
                    break;
                case 76:
                    i = 516505020;
                    break;
                case 77:
                    i = 399121471;
                    break;
                case 78:
                    i = 1527912322;
                    break;
                case 79:
                    i = 1674256961;
                    break;
                case 80:
                    i = -510508498;
                    break;
                case 81:
                    i = -1089184536;
                    break;
                case 82:
                    i = 378041859;
                    break;
                case 83:
                    i = 1127158859;
                    break;
                case 84:
                    i = 744040653;
                    break;
                case 85:
                    i = 353175709;
                    break;
                case 86:
                    i = 122352556;
                    break;
                case 87:
                    i = 2005079084;
                    break;
                case 88:
                    i = 209280962;
                    break;
                case 89:
                    i = -1538585995;
                    break;
                case 90:
                    i = 1049126423;
                    break;
                case 91:
                    i = 1730664445;
                    break;
                case 92:
                    i = -2135344705;
                    break;
                case 93:
                    i = -1208339596;
                    break;
                case 94:
                    i = -16002273;
                    break;
                case 95:
                    i = 1169133346;
                    break;
                case 96:
                    i = 1512152130;
                    break;
                case 97:
                    i = -147540330;
                    break;
                case 98:
                    i = -2014103670;
                    break;
                case 99:
                    i = 1101117872;
                    break;
                case 100:
                    i = -425126587;
                    break;
                case 101:
                    i = 1406555512;
                    break;
                case 102:
                    i = -1052544710;
                    break;
                case 103:
                    i = -1466823698;
                    break;
                case 104:
                    i = 2052505679;
                    break;
                case 105:
                    i = -123737384;
                    break;
                case 106:
                    i = 766393811;
                    break;
                case 107:
                    i = 1582641188;
                    break;
                case 108:
                    i = 1726193228;
                    break;
                case 109:
                    i = -1328084432;
                    break;
                case 110:
                    i = -156528255;
                    break;
                case 111:
                    i = -107654391;
                    break;
                case 112:
                    i = -1725480442;
                    break;
                case 113:
                    i = -1711870834;
                    break;
                case 114:
                    i = 1113052808;
                    break;
                case 115:
                    i = 1706269979;
                    break;
                case 116:
                    i = 1090977297;
                    break;
                case 117:
                    i = -1144728027;
                    break;
                case 118:
                    i = -912471966;
                    break;
                case 119:
                    i = -553440650;
                    break;
                case 120:
                    i = 1517085390;
                    break;
                case 121:
                    i = -445928048;
                    break;
                case 122:
                    i = 1631779840;
                    break;
                case 123:
                    i = -29549030;
                    break;
                case 124:
                    i = 104745822;
                    break;
                case 125:
                    i = 1013415507;
                    break;
                case 126:
                    i = -1511632129;
                    break;
                case 127:
                    i = -908800356;
                    break;
                case 128:
                    i = -1482698764;
                    break;
                case 129:
                    i = -1388115948;
                    break;
                case 130:
                    i = -1985487562;
                    break;
                case 131:
                    i = 315504503;
                    break;
                case 132:
                    i = 374257567;
                    break;
                case 133:
                    i = -1548309174;
                    break;
                case 134:
                    i = 924578871;
                    break;
                case 135:
                    i = -567789465;
                    break;
                case 136:
                    i = -1196006521;
                    break;
                case 137:
                    i = 1759071609;
                    break;
                case 138:
                    i = -1348761120;
                    break;
                case 139:
                    i = 386873958;
                    break;
                case 140:
                    i = 1911180427;
                    break;
                case 141:
                    i = 1745415036;
                    break;
                case 142:
                    i = 403435748;
                    break;
                case 143:
                    i = 136593572;
                    break;
                case 144:
                    i = 1460889936;
                    break;
                case 145:
                    i = -1623579170;
                    break;
                case 146:
                    i = -1365201112;
                    break;
                case 147:
                    i = 510629090;
                    break;
                case 148:
                    i = -1888861011;
                    break;
                case 149:
                    i = 851108443;
                    break;
                case 150:
                    i = -1974530958;
                    break;
                case 151:
                    i = -1370127645;
                    break;
                case 152:
                    i = 2009397092;
                    break;
                case 153:
                    i = -1603945832;
                    break;
                case 154:
                    i = 836987196;
                    break;
                case 155:
                    i = -44640063;
                    break;
                case 156:
                    i = -1588403220;
                    break;
                case 157:
                    i = 1476982856;
                    break;
                case 158:
                    i = -1188780693;
                    break;
                case 159:
                    i = -909239646;
                    break;
                case 160:
                    i = -258615674;
                    break;
                case 161:
                    i = -1751302525;
                    break;
                case 162:
                    i = -697165932;
                    break;
                case 163:
                    i = 930456919;
                    break;
                case 164:
                    i = -2008879988;
                    break;
                case 165:
                    i = -1357565623;
                    break;
                case 166:
                    i = 2131547220;
                    break;
                case 167:
                    i = 731000563;
                    break;
                case 168:
                    i = 968063472;
                    break;
                case 169:
                    i = 844148592;
                    break;
                case 170:
                    i = 1141199046;
                    break;
                case 171:
                    i = 828397482;
                    break;
                case 172:
                    i = 2083561395;
                    break;
                case 173:
                    i = -447518157;
                    break;
                case 174:
                    i = 1641193959;
                    break;
                case 175:
                    i = 1578846685;
                    break;
                case 176:
                    i = -471168805;
                    break;
                case 177:
                    i = 814219417;
                    break;
                case 178:
                    i = 958978465;
                    break;
                case 179:
                    i = -153252966;
                    break;
                case 180:
                    i = 1393969672;
                    break;
                case 181:
                    i = -707404565;
                    break;
                case 182:
                    i = 2096647093;
                    break;
                case 183:
                    i = -520321391;
                    break;
                case 184:
                    i = -1447298986;
                    break;
                case 185:
                    i = 887193405;
                    break;
                case 186:
                    i = -1881688737;
                    break;
                case 187:
                    i = -359501467;
                    break;
                case 188:
                    i = 762341881;
                    break;
                case 189:
                    i = 1110701455;
                    break;
                case 190:
                    i = 1589090512;
                    break;
                case 191:
                    i = 1945209708;
                    break;
                case 192:
                    i = -942886579;
                    break;
                case 193:
                    i = 327129727;
                    break;
                case 194:
                    i = 266158092;
                    break;
                case 195:
                    i = -554242670;
                    break;
                case 196:
                    i = 992958883;
                    break;
                case 197:
                    i = -2012906519;
                    break;
                case 198:
                    i = 1879588420;
                    break;
                case 199:
                    i = -975024035;
                    break;
                case 200:
                    i = -1754149945;
                    break;
                case 201:
                    i = -1333794582;
                    break;
                case 202:
                    i = 2089639409;
                    break;
                case 203:
                    i = 1807453290;
                    break;
                case 204:
                    i = 1040094400;
                    break;
                case 205:
                    i = -1825830716;
                    break;
                case 206:
                    i = 1549685701;
                    break;
                case 207:
                    i = 598064558;
                    break;
                case 208:
                    i = 1012617905;
                    break;
                case 209:
                    i = 936741714;
                    break;
                case 210:
                    i = -1415204646;
                    break;
                case 211:
                    i = -838121998;
                    break;
                case 212:
                    i = 1745061799;
                    break;
                case 213:
                    i = 1516554771;
                    break;
                case 214:
                    i = 303224266;
                    break;
                case 215:
                    i = -1316154108;
                    break;
                case 216:
                    i = -1801477673;
                    break;
                case 217:
                    i = 429973432;
                    break;
                case 218:
                    i = -1687556486;
                    break;
                case 219:
                    i = 1163070159;
                    break;
                case 220:
                    i = 947252591;
                    break;
                case 221:
                    i = -1461936359;
                    break;
                case 222:
                    i = 1621638587;
                    break;
                case 223:
                    i = 1375874490;
                    break;
                case 224:
                    i = -2136389151;
                    break;
                case 225:
                    i = -1084328683;
                    break;
                case 226:
                    i = 1850553632;
                    break;
                case 227:
                    i = -1451675950;
                    break;
                case 228:
                    i = 28558496;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -725583318;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -295885550;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1698531116;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 113871706;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1602708605;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -356876617;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -357656922;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -692925774;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1208227499;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 985594095;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 562095163;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -864984685;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1367545411;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1647438833;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1178843442;
                    break;
                case 244:
                    i = -1208905007;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1842938799;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1473331498;
                    break;
                case 247:
                    i = -134708907;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -581757707;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1826181198;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 135406787;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1059813544;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -95805634;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1399851936;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 311028096;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1723465259;
                    break;
                default:
                    i = -1091672430;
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
            p = objArr;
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

    public b(String name, int value) {
        super(name);
        this.l = false;
        this.n = false;
        this.o = false;
        this.k = value;
        this.m = value;
    }

    public void c(int value) {
        this.m = value;
    }

    public b(String name, int value, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.l = false;
        this.n = false;
        this.o = false;
        this.k = value;
        this.m = value;
    }

    @Override // a.a.a.b.a.b.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b l(String chinese) {
        super.l(chinese);
        return this;
    }

    public boolean r() {
        return this.o;
    }

    public int m() {
        return this.m;
    }

    public void q(boolean pressed) {
        this.n = pressed;
    }

    private static Object u(char c) {
        return ((Object[]) p)[c];
    }
}
