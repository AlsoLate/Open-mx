package a.a.a.b.c.d;

import a.a.a.b.a.a.e.s;
import a.a.a.c.a.y;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/k.class */
public class k extends a.a.a.b.c.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f181a;

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        if (y.Pd == null && s.Th.bb()) {
            if (mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f && a.a.a.b.c.i.z) {
                y.Pd = this;
            }
            this.e = s.Th.lh.Q();
            this.f = s.Th.lh.Q();
        }
    }

    public k() {
        this.e = 50;
        this.f = 50;
        this.c = Addon.l.af((String) a((char) 1313406976), 0);
        this.d = Addon.l.af((String) a((char) 833224705), 0);
    }

    static {
        int i;
        byte[] bytes = "\u008aX-ÂsX\u008b-\u008aøªÒ\u0018\u0081é{,ª\u0099\u0018\u000fQ-\u001bv\u0014\u0098[¥Ô¸Ê²Ùø\u0016Ç#\u0093\u0092¾û\u0016\u0082¼\\Ây!X\u0093\u009a\u008556/".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u0001Ì£\u0088µ\u000fT\u0099".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -503713981;
                    break;
                case 1:
                    i = 1573679598;
                    break;
                case 2:
                    i = 626326826;
                    break;
                case 3:
                    i = -916023507;
                    break;
                case 4:
                    i = 1237660503;
                    break;
                case 5:
                    i = 1589151059;
                    break;
                case 6:
                    i = -2031205803;
                    break;
                case 7:
                    i = -1646961916;
                    break;
                case 8:
                    i = 279353779;
                    break;
                case 9:
                    i = -1226981081;
                    break;
                case 10:
                    i = -571885660;
                    break;
                case 11:
                    i = -938259413;
                    break;
                case 12:
                    i = -839381730;
                    break;
                case 13:
                    i = 1758751870;
                    break;
                case 14:
                    i = 314560527;
                    break;
                case 15:
                    i = 1466783382;
                    break;
                case 16:
                    i = 1817903354;
                    break;
                case 17:
                    i = -962225944;
                    break;
                case 18:
                    i = 1299196478;
                    break;
                case 19:
                    i = 1318786620;
                    break;
                case 20:
                    i = 1381498329;
                    break;
                case 21:
                    i = 1359537888;
                    break;
                case 22:
                    i = -2072085876;
                    break;
                case 23:
                    i = -916783206;
                    break;
                case 24:
                    i = 1860642646;
                    break;
                case 25:
                    i = 356733058;
                    break;
                case 26:
                    i = -1221200930;
                    break;
                case 27:
                    i = -1813641840;
                    break;
                case 28:
                    i = 514283672;
                    break;
                case 29:
                    i = 536040013;
                    break;
                case 30:
                    i = 1912115146;
                    break;
                case 31:
                    i = 1444835752;
                    break;
                case 32:
                    i = 1050798127;
                    break;
                case 33:
                    i = 1323975731;
                    break;
                case 34:
                    i = -1747855258;
                    break;
                case 35:
                    i = 1988274157;
                    break;
                case 36:
                    i = 584408332;
                    break;
                case 37:
                    i = 570016977;
                    break;
                case 38:
                    i = -170191826;
                    break;
                case 39:
                    i = -802819660;
                    break;
                case 40:
                    i = -643722297;
                    break;
                case 41:
                    i = -845713590;
                    break;
                case 42:
                    i = 1165557296;
                    break;
                case 43:
                    i = 8302693;
                    break;
                case 44:
                    i = 1037308632;
                    break;
                case 45:
                    i = -509062148;
                    break;
                case 46:
                    i = -933662118;
                    break;
                case 47:
                    i = -1090881526;
                    break;
                case 48:
                    i = -272917503;
                    break;
                case 49:
                    i = 636018564;
                    break;
                case 50:
                    i = 110731572;
                    break;
                case 51:
                    i = -2042760507;
                    break;
                case 52:
                    i = -1097450323;
                    break;
                case 53:
                    i = -1552076885;
                    break;
                case 54:
                    i = -1025259763;
                    break;
                case 55:
                    i = 251632166;
                    break;
                case 56:
                    i = 924668299;
                    break;
                case 57:
                    i = 729872988;
                    break;
                case 58:
                    i = 1809673695;
                    break;
                case 59:
                    i = 1137287997;
                    break;
                case 60:
                    i = -1775803753;
                    break;
                case 61:
                    i = 1949142770;
                    break;
                case 62:
                    i = 204323743;
                    break;
                case 63:
                    i = -1931432981;
                    break;
                case 64:
                    i = -275795740;
                    break;
                case 65:
                    i = 1151307458;
                    break;
                case 66:
                    i = 2096453969;
                    break;
                case 67:
                    i = -1856900571;
                    break;
                case 68:
                    i = -569383857;
                    break;
                case 69:
                    i = 833447616;
                    break;
                case 70:
                    i = -804787869;
                    break;
                case 71:
                    i = -687520151;
                    break;
                case 72:
                    i = -122143608;
                    break;
                case 73:
                    i = 1876603447;
                    break;
                case 74:
                    i = 298916174;
                    break;
                case 75:
                    i = 1692134759;
                    break;
                case 76:
                    i = -898163663;
                    break;
                case 77:
                    i = -159123311;
                    break;
                case 78:
                    i = -1798449547;
                    break;
                case 79:
                    i = -1599662812;
                    break;
                case 80:
                    i = 1474882474;
                    break;
                case 81:
                    i = 304184873;
                    break;
                case 82:
                    i = -2078007437;
                    break;
                case 83:
                    i = -598361580;
                    break;
                case 84:
                    i = -608856620;
                    break;
                case 85:
                    i = -164157376;
                    break;
                case 86:
                    i = -160793412;
                    break;
                case 87:
                    i = 996340681;
                    break;
                case 88:
                    i = 1246832246;
                    break;
                case 89:
                    i = 2121435419;
                    break;
                case 90:
                    i = -1084609818;
                    break;
                case 91:
                    i = -125100775;
                    break;
                case 92:
                    i = 659115886;
                    break;
                case 93:
                    i = 685223081;
                    break;
                case 94:
                    i = -852139123;
                    break;
                case 95:
                    i = 1566530146;
                    break;
                case 96:
                    i = 144822724;
                    break;
                case 97:
                    i = 737164279;
                    break;
                case 98:
                    i = -1755485614;
                    break;
                case 99:
                    i = -2035003738;
                    break;
                case 100:
                    i = -597814522;
                    break;
                case 101:
                    i = 452461144;
                    break;
                case 102:
                    i = -1926609811;
                    break;
                case 103:
                    i = 56762481;
                    break;
                case 104:
                    i = 829844336;
                    break;
                case 105:
                    i = -1170410120;
                    break;
                case 106:
                    i = 953167011;
                    break;
                case 107:
                    i = 1939414467;
                    break;
                case 108:
                    i = -1134831290;
                    break;
                case 109:
                    i = -694665535;
                    break;
                case 110:
                    i = -130201578;
                    break;
                case 111:
                    i = 527402630;
                    break;
                case 112:
                    i = 1746221408;
                    break;
                case 113:
                    i = 927529912;
                    break;
                case 114:
                    i = 2006720418;
                    break;
                case 115:
                    i = 1753377832;
                    break;
                case 116:
                    i = 472725744;
                    break;
                case 117:
                    i = 550543618;
                    break;
                case 118:
                    i = 349032406;
                    break;
                case 119:
                    i = 2110561270;
                    break;
                case 120:
                    i = 358121556;
                    break;
                case 121:
                    i = -1795407915;
                    break;
                case 122:
                    i = -1158078820;
                    break;
                case 123:
                    i = -1619789956;
                    break;
                case 124:
                    i = 657453380;
                    break;
                case 125:
                    i = 927271423;
                    break;
                case 126:
                    i = -1216756561;
                    break;
                case 127:
                    i = -344006368;
                    break;
                case 128:
                    i = 1624430741;
                    break;
                case 129:
                    i = -530190630;
                    break;
                case 130:
                    i = 1213045099;
                    break;
                case 131:
                    i = 1365796091;
                    break;
                case 132:
                    i = -1996390784;
                    break;
                case 133:
                    i = -810867830;
                    break;
                case 134:
                    i = -707556554;
                    break;
                case 135:
                    i = 849565153;
                    break;
                case 136:
                    i = 1753251997;
                    break;
                case 137:
                    i = -1755589170;
                    break;
                case 138:
                    i = -1198883043;
                    break;
                case 139:
                    i = -24531227;
                    break;
                case 140:
                    i = 1469692837;
                    break;
                case 141:
                    i = 1525514010;
                    break;
                case 142:
                    i = 1169979889;
                    break;
                case 143:
                    i = -231294722;
                    break;
                case 144:
                    i = 1972884577;
                    break;
                case 145:
                    i = 1823707596;
                    break;
                case 146:
                    i = 1977925988;
                    break;
                case 147:
                    i = 362798347;
                    break;
                case 148:
                    i = 325425305;
                    break;
                case 149:
                    i = 1958044403;
                    break;
                case 150:
                    i = -2090477588;
                    break;
                case 151:
                    i = -1339477631;
                    break;
                case 152:
                    i = 1833615536;
                    break;
                case 153:
                    i = -427846088;
                    break;
                case 154:
                    i = 974021242;
                    break;
                case 155:
                    i = 758122877;
                    break;
                case 156:
                    i = -682370555;
                    break;
                case 157:
                    i = -144345060;
                    break;
                case 158:
                    i = -1774551040;
                    break;
                case 159:
                    i = -975751609;
                    break;
                case 160:
                    i = 76240077;
                    break;
                case 161:
                    i = -2063991909;
                    break;
                case 162:
                    i = -1487857445;
                    break;
                case 163:
                    i = 369471797;
                    break;
                case 164:
                    i = 1594227019;
                    break;
                case 165:
                    i = 1674529375;
                    break;
                case 166:
                    i = 858983090;
                    break;
                case 167:
                    i = -264121822;
                    break;
                case 168:
                    i = 1311071326;
                    break;
                case 169:
                    i = -1945688674;
                    break;
                case 170:
                    i = 1093434297;
                    break;
                case 171:
                    i = -1944034094;
                    break;
                case 172:
                    i = 1570175521;
                    break;
                case 173:
                    i = 724404145;
                    break;
                case 174:
                    i = -917079048;
                    break;
                case 175:
                    i = 1587555421;
                    break;
                case 176:
                    i = 314511276;
                    break;
                case 177:
                    i = 477769847;
                    break;
                case 178:
                    i = 995739911;
                    break;
                case 179:
                    i = 809481362;
                    break;
                case 180:
                    i = -1146459032;
                    break;
                case 181:
                    i = -248699986;
                    break;
                case 182:
                    i = 996774023;
                    break;
                case 183:
                    i = 321154105;
                    break;
                case 184:
                    i = 43174267;
                    break;
                case 185:
                    i = 92616977;
                    break;
                case 186:
                    i = -799591664;
                    break;
                case 187:
                    i = -1048084231;
                    break;
                case 188:
                    i = -1212848805;
                    break;
                case 189:
                    i = 185549243;
                    break;
                case 190:
                    i = -1475436950;
                    break;
                case 191:
                    i = 1259202019;
                    break;
                case 192:
                    i = 955505847;
                    break;
                case 193:
                    i = -1711313759;
                    break;
                case 194:
                    i = 316456009;
                    break;
                case 195:
                    i = 1140230141;
                    break;
                case 196:
                    i = -1884054228;
                    break;
                case 197:
                    i = 1479403826;
                    break;
                case 198:
                    i = -942149649;
                    break;
                case 199:
                    i = 1818400389;
                    break;
                case 200:
                    i = -1175427782;
                    break;
                case 201:
                    i = -529863815;
                    break;
                case 202:
                    i = 2010952169;
                    break;
                case 203:
                    i = -576105407;
                    break;
                case 204:
                    i = 1337626599;
                    break;
                case 205:
                    i = 258840520;
                    break;
                case 206:
                    i = 386844219;
                    break;
                case 207:
                    i = -1461062075;
                    break;
                case 208:
                    i = -1969077856;
                    break;
                case 209:
                    i = -1478198573;
                    break;
                case 210:
                    i = -1460559681;
                    break;
                case 211:
                    i = -1172083896;
                    break;
                case 212:
                    i = -1659064568;
                    break;
                case 213:
                    i = 1147507598;
                    break;
                case 214:
                    i = 925949202;
                    break;
                case 215:
                    i = 524490348;
                    break;
                case 216:
                    i = -989789002;
                    break;
                case 217:
                    i = 1734805523;
                    break;
                case 218:
                    i = -1990462900;
                    break;
                case 219:
                    i = 806935327;
                    break;
                case 220:
                    i = -636572592;
                    break;
                case 221:
                    i = -1236722316;
                    break;
                case 222:
                    i = -1301903985;
                    break;
                case 223:
                    i = -1003483683;
                    break;
                case 224:
                    i = -1874393309;
                    break;
                case 225:
                    i = 1343028745;
                    break;
                case 226:
                    i = -1175387880;
                    break;
                case 227:
                    i = -1150153502;
                    break;
                case 228:
                    i = -905918316;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -237278953;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1854714866;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -948914667;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 926647410;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1506188867;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1386074822;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 444852405;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -216122891;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -285711382;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 48444875;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 2026291415;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1376533182;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1221773193;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -94416257;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 45503399;
                    break;
                case 244:
                    i = 1436852611;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 427578042;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1468628903;
                    break;
                case 247:
                    i = -352514626;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1193452481;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1224350160;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 13771996;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1846735348;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1241149073;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 613694611;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -32635901;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1274257201;
                    break;
                default:
                    i = -1893502163;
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
            f181a = objArr;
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

    @Override // a.a.a.b.c.e.a
    public void b(class_332 drawContext, float partialTicks, Color color) {
    }

    private static Object a(char c) {
        return ((Object[]) f181a)[c];
    }
}
