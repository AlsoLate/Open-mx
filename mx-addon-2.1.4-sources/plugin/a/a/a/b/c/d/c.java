package a.a.a.b.c.d;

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

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/c.class */
public class c extends a.a.a.b.c.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f175a;

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        if (y.Pd != null || !a.a.a.b.a.a.e.j.tf.bb() || mouseX < this.c || mouseX > this.c + this.e || mouseY < this.d || mouseY > this.d + this.f || !a.a.a.b.c.i.z) {
            return;
        }
        y.Pd = this;
    }

    public c() {
        this.e = 200;
        this.f = 80;
        this.c = (int) Addon.l.ag((String) a((char) 773259264), 50.0f);
        this.d = (int) Addon.l.ag((String) a((char) (-402194431)), 50.0f);
    }

    static {
        int i;
        byte[] bytes = "\u0007\u0081yò\u0019\u0013\u0002\u008eýw\u00adQ)~\u009e\u0007kE|\u001dJ´)áI¤{0J\"óÿd&\u0086çjÿýDA§\u0002\u0091;\u0013\u007f\u000b\u0096û:H\u0091¬WÓ\u007f\"ÙþS\u0086\u0014õ".getBytes("ISO_8859_1");
        byte[] bytes2 = "ø«§`!/ùn".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 689802053;
                    break;
                case 1:
                    i = 1674527708;
                    break;
                case 2:
                    i = -495825018;
                    break;
                case 3:
                    i = 1101857527;
                    break;
                case 4:
                    i = -617708248;
                    break;
                case 5:
                    i = 1535588977;
                    break;
                case 6:
                    i = 1274876293;
                    break;
                case 7:
                    i = -442421109;
                    break;
                case 8:
                    i = 570484203;
                    break;
                case 9:
                    i = 1240504714;
                    break;
                case 10:
                    i = -1196324719;
                    break;
                case 11:
                    i = 1915612690;
                    break;
                case 12:
                    i = 260668296;
                    break;
                case 13:
                    i = -1729382187;
                    break;
                case 14:
                    i = -418919222;
                    break;
                case 15:
                    i = 971485877;
                    break;
                case 16:
                    i = 1222781852;
                    break;
                case 17:
                    i = -30492586;
                    break;
                case 18:
                    i = 768851990;
                    break;
                case 19:
                    i = 1137169907;
                    break;
                case 20:
                    i = -132782129;
                    break;
                case 21:
                    i = 1878761250;
                    break;
                case 22:
                    i = -1030378684;
                    break;
                case 23:
                    i = 172234503;
                    break;
                case 24:
                    i = -2035618496;
                    break;
                case 25:
                    i = 549727839;
                    break;
                case 26:
                    i = 1540931961;
                    break;
                case 27:
                    i = 325199261;
                    break;
                case 28:
                    i = -47041998;
                    break;
                case 29:
                    i = -913299402;
                    break;
                case 30:
                    i = -823641144;
                    break;
                case 31:
                    i = -1492331211;
                    break;
                case 32:
                    i = -1290840724;
                    break;
                case 33:
                    i = -418248542;
                    break;
                case 34:
                    i = 1636427800;
                    break;
                case 35:
                    i = -1761983461;
                    break;
                case 36:
                    i = 1662813418;
                    break;
                case 37:
                    i = 1268860291;
                    break;
                case 38:
                    i = 704075438;
                    break;
                case 39:
                    i = 147792781;
                    break;
                case 40:
                    i = 1644311545;
                    break;
                case 41:
                    i = -133122332;
                    break;
                case 42:
                    i = -549651396;
                    break;
                case 43:
                    i = -1591952500;
                    break;
                case 44:
                    i = 1112707150;
                    break;
                case 45:
                    i = -1312117640;
                    break;
                case 46:
                    i = 1824064237;
                    break;
                case 47:
                    i = 1100780440;
                    break;
                case 48:
                    i = -1795879741;
                    break;
                case 49:
                    i = 1560529436;
                    break;
                case 50:
                    i = -622225670;
                    break;
                case 51:
                    i = -807029272;
                    break;
                case 52:
                    i = 443445451;
                    break;
                case 53:
                    i = 158385050;
                    break;
                case 54:
                    i = 945087449;
                    break;
                case 55:
                    i = -1996163276;
                    break;
                case 56:
                    i = -682212483;
                    break;
                case 57:
                    i = -1644527825;
                    break;
                case 58:
                    i = 223550535;
                    break;
                case 59:
                    i = 857919982;
                    break;
                case 60:
                    i = 1276285661;
                    break;
                case 61:
                    i = -1750119634;
                    break;
                case 62:
                    i = 522532951;
                    break;
                case 63:
                    i = -839476910;
                    break;
                case 64:
                    i = 167725316;
                    break;
                case 65:
                    i = -924379637;
                    break;
                case 66:
                    i = 1346979316;
                    break;
                case 67:
                    i = 242236521;
                    break;
                case 68:
                    i = 112637364;
                    break;
                case 69:
                    i = 175891831;
                    break;
                case 70:
                    i = -542674678;
                    break;
                case 71:
                    i = 654229095;
                    break;
                case 72:
                    i = 629466591;
                    break;
                case 73:
                    i = 1901526339;
                    break;
                case 74:
                    i = 608254099;
                    break;
                case 75:
                    i = -580181142;
                    break;
                case 76:
                    i = 1063777762;
                    break;
                case 77:
                    i = -1717147781;
                    break;
                case 78:
                    i = -910275536;
                    break;
                case 79:
                    i = 1319404257;
                    break;
                case 80:
                    i = -2019850433;
                    break;
                case 81:
                    i = -1374302193;
                    break;
                case 82:
                    i = 164179570;
                    break;
                case 83:
                    i = -1454149809;
                    break;
                case 84:
                    i = 365815609;
                    break;
                case 85:
                    i = -408880875;
                    break;
                case 86:
                    i = 283608770;
                    break;
                case 87:
                    i = -1764231292;
                    break;
                case 88:
                    i = -201216986;
                    break;
                case 89:
                    i = -1186652987;
                    break;
                case 90:
                    i = -1181175767;
                    break;
                case 91:
                    i = -1867066099;
                    break;
                case 92:
                    i = -1526282495;
                    break;
                case 93:
                    i = -986051199;
                    break;
                case 94:
                    i = -1069081673;
                    break;
                case 95:
                    i = 1672455444;
                    break;
                case 96:
                    i = 1302484646;
                    break;
                case 97:
                    i = 515047124;
                    break;
                case 98:
                    i = 473914011;
                    break;
                case 99:
                    i = 452933231;
                    break;
                case 100:
                    i = -1641237555;
                    break;
                case 101:
                    i = 1991384848;
                    break;
                case 102:
                    i = -5630132;
                    break;
                case 103:
                    i = 1257129771;
                    break;
                case 104:
                    i = 820087299;
                    break;
                case 105:
                    i = 1400475148;
                    break;
                case 106:
                    i = 1085552998;
                    break;
                case 107:
                    i = -1828829409;
                    break;
                case 108:
                    i = 848688922;
                    break;
                case 109:
                    i = -1143519128;
                    break;
                case 110:
                    i = 1524824236;
                    break;
                case 111:
                    i = 1795876934;
                    break;
                case 112:
                    i = 71625511;
                    break;
                case 113:
                    i = 691082655;
                    break;
                case 114:
                    i = 2001186718;
                    break;
                case 115:
                    i = 751868646;
                    break;
                case 116:
                    i = -1004377136;
                    break;
                case 117:
                    i = -1475306149;
                    break;
                case 118:
                    i = -954098653;
                    break;
                case 119:
                    i = 1773487989;
                    break;
                case 120:
                    i = -924165191;
                    break;
                case 121:
                    i = -834724578;
                    break;
                case 122:
                    i = 616164952;
                    break;
                case 123:
                    i = 749854734;
                    break;
                case 124:
                    i = -1977097813;
                    break;
                case 125:
                    i = 1250126341;
                    break;
                case 126:
                    i = 875086838;
                    break;
                case 127:
                    i = -820998851;
                    break;
                case 128:
                    i = -260133039;
                    break;
                case 129:
                    i = -200521847;
                    break;
                case 130:
                    i = -680001103;
                    break;
                case 131:
                    i = -1650682661;
                    break;
                case 132:
                    i = -640704832;
                    break;
                case 133:
                    i = 1102850882;
                    break;
                case 134:
                    i = -1853677494;
                    break;
                case 135:
                    i = 538859044;
                    break;
                case 136:
                    i = -1029277929;
                    break;
                case 137:
                    i = 1126890200;
                    break;
                case 138:
                    i = -1488887428;
                    break;
                case 139:
                    i = 1741611433;
                    break;
                case 140:
                    i = 150398634;
                    break;
                case 141:
                    i = -1719311360;
                    break;
                case 142:
                    i = 1377433479;
                    break;
                case 143:
                    i = 806618279;
                    break;
                case 144:
                    i = 1745538925;
                    break;
                case 145:
                    i = 2092488969;
                    break;
                case 146:
                    i = -306699536;
                    break;
                case 147:
                    i = -1064377783;
                    break;
                case 148:
                    i = -219898270;
                    break;
                case 149:
                    i = -1126808783;
                    break;
                case 150:
                    i = -1563471723;
                    break;
                case 151:
                    i = -1651218310;
                    break;
                case 152:
                    i = -2055453351;
                    break;
                case 153:
                    i = -2021323148;
                    break;
                case 154:
                    i = -190993952;
                    break;
                case 155:
                    i = -37211299;
                    break;
                case 156:
                    i = -26872945;
                    break;
                case 157:
                    i = -654110313;
                    break;
                case 158:
                    i = -1157777794;
                    break;
                case 159:
                    i = 1443346464;
                    break;
                case 160:
                    i = 1843252269;
                    break;
                case 161:
                    i = 784690159;
                    break;
                case 162:
                    i = 1287517209;
                    break;
                case 163:
                    i = -782447021;
                    break;
                case 164:
                    i = 623122705;
                    break;
                case 165:
                    i = -895912543;
                    break;
                case 166:
                    i = -402683203;
                    break;
                case 167:
                    i = 1183569561;
                    break;
                case 168:
                    i = 1439286603;
                    break;
                case 169:
                    i = -2023470644;
                    break;
                case 170:
                    i = 516650492;
                    break;
                case 171:
                    i = -784123437;
                    break;
                case 172:
                    i = -465233772;
                    break;
                case 173:
                    i = -1886222793;
                    break;
                case 174:
                    i = 924835728;
                    break;
                case 175:
                    i = 389473732;
                    break;
                case 176:
                    i = -1608315805;
                    break;
                case 177:
                    i = -936292445;
                    break;
                case 178:
                    i = -307398982;
                    break;
                case 179:
                    i = -87292256;
                    break;
                case 180:
                    i = 782869953;
                    break;
                case 181:
                    i = 1170518459;
                    break;
                case 182:
                    i = -342429634;
                    break;
                case 183:
                    i = -358207041;
                    break;
                case 184:
                    i = 1325671633;
                    break;
                case 185:
                    i = -528551418;
                    break;
                case 186:
                    i = -268232554;
                    break;
                case 187:
                    i = -1867996863;
                    break;
                case 188:
                    i = 1901728757;
                    break;
                case 189:
                    i = -272669368;
                    break;
                case 190:
                    i = 1081351118;
                    break;
                case 191:
                    i = -1592565006;
                    break;
                case 192:
                    i = -524392221;
                    break;
                case 193:
                    i = 1073141084;
                    break;
                case 194:
                    i = 1557976683;
                    break;
                case 195:
                    i = 1284336440;
                    break;
                case 196:
                    i = 2062831345;
                    break;
                case 197:
                    i = -1787126470;
                    break;
                case 198:
                    i = 1352103350;
                    break;
                case 199:
                    i = 191498940;
                    break;
                case 200:
                    i = 1692094037;
                    break;
                case 201:
                    i = 296679134;
                    break;
                case 202:
                    i = -974217392;
                    break;
                case 203:
                    i = 1586049068;
                    break;
                case 204:
                    i = -1624447513;
                    break;
                case 205:
                    i = -645649522;
                    break;
                case 206:
                    i = 1629285374;
                    break;
                case 207:
                    i = -803769364;
                    break;
                case 208:
                    i = 1632747382;
                    break;
                case 209:
                    i = -1547067502;
                    break;
                case 210:
                    i = -541294595;
                    break;
                case 211:
                    i = 493608051;
                    break;
                case 212:
                    i = -1078646213;
                    break;
                case 213:
                    i = -963321814;
                    break;
                case 214:
                    i = 886763440;
                    break;
                case 215:
                    i = -2138125293;
                    break;
                case 216:
                    i = 878802973;
                    break;
                case 217:
                    i = -735429761;
                    break;
                case 218:
                    i = -427567004;
                    break;
                case 219:
                    i = -1663658880;
                    break;
                case 220:
                    i = -65512115;
                    break;
                case 221:
                    i = 1823964837;
                    break;
                case 222:
                    i = -2116633260;
                    break;
                case 223:
                    i = -2084857160;
                    break;
                case 224:
                    i = -70876621;
                    break;
                case 225:
                    i = 571009538;
                    break;
                case 226:
                    i = 618867330;
                    break;
                case 227:
                    i = -1764815895;
                    break;
                case 228:
                    i = -1436424270;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -529827845;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 466626416;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 115115045;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1372146234;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1936649946;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -8229855;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 938489768;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -492918082;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1366131290;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -381224785;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 461399807;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 5982561;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1260001884;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1329459635;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1720863698;
                    break;
                case 244:
                    i = 1468750765;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 974127062;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1117513464;
                    break;
                case 247:
                    i = -2036352930;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -491224375;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 954454880;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1047140498;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 243534181;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1862397669;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 458041031;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -315683113;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1978907896;
                    break;
                default:
                    i = -499818802;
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
            f175a = objArr;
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
        return ((Object[]) f175a)[c];
    }
}
