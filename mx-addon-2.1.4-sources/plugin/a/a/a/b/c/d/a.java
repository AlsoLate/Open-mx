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

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/a.class */
public class a extends a.a.a.b.c.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f173a;

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        if (y.Pd != null || !a.a.a.b.a.a.e.b.F.bb() || mouseX < this.c || mouseX > this.c + this.e || mouseY < this.d || mouseY > this.d + this.f || !a.a.a.b.c.i.z) {
            return;
        }
        y.Pd = this;
    }

    public a() {
        this.e = 80;
        this.f = 15;
        this.c = (int) Addon.l.ag((String) c((char) 279773184), 10.0f);
        this.d = (int) Addon.l.ag((String) c((char) 271187969), 10.0f);
    }

    static {
        int i;
        byte[] bytes = "\u001fôz\u0015\u0016ê\u008bÛô,\u0014æª!½³vÖ\t(ÿyÄCÍx\u0017Ï\u0006ªEº*|aPÄ\" \b\tHAù\u0081\fiiè\u0095\u0081-%1=ÈÓ}\u0003°ìdp\u0082".getBytes("ISO_8859_1");
        byte[] bytes2 = "oNÓÆy»z¢".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1816834178;
                    break;
                case 1:
                    i = 1675064427;
                    break;
                case 2:
                    i = 1672631898;
                    break;
                case 3:
                    i = -433657281;
                    break;
                case 4:
                    i = 1529827971;
                    break;
                case 5:
                    i = -2032692124;
                    break;
                case 6:
                    i = 2071031155;
                    break;
                case 7:
                    i = 504348737;
                    break;
                case 8:
                    i = -1901528149;
                    break;
                case 9:
                    i = 1477240369;
                    break;
                case 10:
                    i = 1867420171;
                    break;
                case 11:
                    i = 1772877484;
                    break;
                case 12:
                    i = -722380699;
                    break;
                case 13:
                    i = -249340966;
                    break;
                case 14:
                    i = 1454585741;
                    break;
                case 15:
                    i = 1102643944;
                    break;
                case 16:
                    i = -1969994135;
                    break;
                case 17:
                    i = -786546666;
                    break;
                case 18:
                    i = -1089275386;
                    break;
                case 19:
                    i = 2087330626;
                    break;
                case 20:
                    i = -1659266467;
                    break;
                case 21:
                    i = -84645004;
                    break;
                case 22:
                    i = -185828451;
                    break;
                case 23:
                    i = 249563150;
                    break;
                case 24:
                    i = 1618062909;
                    break;
                case 25:
                    i = 1907898574;
                    break;
                case 26:
                    i = -768082647;
                    break;
                case 27:
                    i = -1161291244;
                    break;
                case 28:
                    i = -1610121723;
                    break;
                case 29:
                    i = -178811471;
                    break;
                case 30:
                    i = 1939127684;
                    break;
                case 31:
                    i = -1026338599;
                    break;
                case 32:
                    i = 2134143841;
                    break;
                case 33:
                    i = 1358982855;
                    break;
                case 34:
                    i = 1159803511;
                    break;
                case 35:
                    i = -514939883;
                    break;
                case 36:
                    i = 872360696;
                    break;
                case 37:
                    i = -235214778;
                    break;
                case 38:
                    i = 2113514671;
                    break;
                case 39:
                    i = 606446757;
                    break;
                case 40:
                    i = 1540343842;
                    break;
                case 41:
                    i = 328291095;
                    break;
                case 42:
                    i = -786690761;
                    break;
                case 43:
                    i = -1824938382;
                    break;
                case 44:
                    i = 1633270515;
                    break;
                case 45:
                    i = 246165940;
                    break;
                case 46:
                    i = 992378512;
                    break;
                case 47:
                    i = 394174691;
                    break;
                case 48:
                    i = -22811187;
                    break;
                case 49:
                    i = 1247226376;
                    break;
                case 50:
                    i = 22177743;
                    break;
                case 51:
                    i = -1795640894;
                    break;
                case 52:
                    i = -2095724004;
                    break;
                case 53:
                    i = -1447496737;
                    break;
                case 54:
                    i = 1047270737;
                    break;
                case 55:
                    i = -1916547807;
                    break;
                case 56:
                    i = -318725080;
                    break;
                case 57:
                    i = -329247523;
                    break;
                case 58:
                    i = -2120563346;
                    break;
                case 59:
                    i = -1828640369;
                    break;
                case 60:
                    i = -1383970635;
                    break;
                case 61:
                    i = 1398989389;
                    break;
                case 62:
                    i = -1076625172;
                    break;
                case 63:
                    i = -937669808;
                    break;
                case 64:
                    i = -1105794725;
                    break;
                case 65:
                    i = -1863243650;
                    break;
                case 66:
                    i = 386959502;
                    break;
                case 67:
                    i = 2006183048;
                    break;
                case 68:
                    i = -2046976770;
                    break;
                case 69:
                    i = -455458799;
                    break;
                case 70:
                    i = 17318212;
                    break;
                case 71:
                    i = 1016136568;
                    break;
                case 72:
                    i = 2079590303;
                    break;
                case 73:
                    i = -1485658041;
                    break;
                case 74:
                    i = -1516383446;
                    break;
                case 75:
                    i = 1146658389;
                    break;
                case 76:
                    i = -603775217;
                    break;
                case 77:
                    i = 24138182;
                    break;
                case 78:
                    i = 175761750;
                    break;
                case 79:
                    i = 1011578976;
                    break;
                case 80:
                    i = -1436553026;
                    break;
                case 81:
                    i = 1258632295;
                    break;
                case 82:
                    i = 551638640;
                    break;
                case 83:
                    i = 1592814617;
                    break;
                case 84:
                    i = 1627447817;
                    break;
                case 85:
                    i = 1794367649;
                    break;
                case 86:
                    i = -607091886;
                    break;
                case 87:
                    i = -625665368;
                    break;
                case 88:
                    i = 1857614324;
                    break;
                case 89:
                    i = 2010258944;
                    break;
                case 90:
                    i = -367403180;
                    break;
                case 91:
                    i = 1105361630;
                    break;
                case 92:
                    i = 1370473593;
                    break;
                case 93:
                    i = -26619120;
                    break;
                case 94:
                    i = -1041478198;
                    break;
                case 95:
                    i = 2063151051;
                    break;
                case 96:
                    i = -584668205;
                    break;
                case 97:
                    i = 1483260667;
                    break;
                case 98:
                    i = -402540654;
                    break;
                case 99:
                    i = -1920743090;
                    break;
                case 100:
                    i = -1058547794;
                    break;
                case 101:
                    i = -493629277;
                    break;
                case 102:
                    i = -1006287687;
                    break;
                case 103:
                    i = -676638985;
                    break;
                case 104:
                    i = -524392474;
                    break;
                case 105:
                    i = 431682611;
                    break;
                case 106:
                    i = -1731994176;
                    break;
                case 107:
                    i = -2034451111;
                    break;
                case 108:
                    i = 2032867634;
                    break;
                case 109:
                    i = 1844900305;
                    break;
                case 110:
                    i = 11599652;
                    break;
                case 111:
                    i = 1318347800;
                    break;
                case 112:
                    i = -1921862762;
                    break;
                case 113:
                    i = 881491393;
                    break;
                case 114:
                    i = 2037711417;
                    break;
                case 115:
                    i = 734932469;
                    break;
                case 116:
                    i = 392198751;
                    break;
                case 117:
                    i = -1907062717;
                    break;
                case 118:
                    i = 1658410604;
                    break;
                case 119:
                    i = -1192734710;
                    break;
                case 120:
                    i = -337097588;
                    break;
                case 121:
                    i = 1666820260;
                    break;
                case 122:
                    i = 1639603714;
                    break;
                case 123:
                    i = 695730669;
                    break;
                case 124:
                    i = 377040813;
                    break;
                case 125:
                    i = 130479767;
                    break;
                case 126:
                    i = 1307435689;
                    break;
                case 127:
                    i = 510003525;
                    break;
                case 128:
                    i = 2022335379;
                    break;
                case 129:
                    i = -1942955051;
                    break;
                case 130:
                    i = -578268628;
                    break;
                case 131:
                    i = 623076683;
                    break;
                case 132:
                    i = 16408137;
                    break;
                case 133:
                    i = -1242264171;
                    break;
                case 134:
                    i = -1076215243;
                    break;
                case 135:
                    i = 539252961;
                    break;
                case 136:
                    i = -1602737893;
                    break;
                case 137:
                    i = -1110750947;
                    break;
                case 138:
                    i = 572709741;
                    break;
                case 139:
                    i = 49449411;
                    break;
                case 140:
                    i = -492498600;
                    break;
                case 141:
                    i = 369788178;
                    break;
                case 142:
                    i = -292865893;
                    break;
                case 143:
                    i = 235741132;
                    break;
                case 144:
                    i = -2145015138;
                    break;
                case 145:
                    i = -218684;
                    break;
                case 146:
                    i = -154544657;
                    break;
                case 147:
                    i = 148369464;
                    break;
                case 148:
                    i = 1639349549;
                    break;
                case 149:
                    i = -999161365;
                    break;
                case 150:
                    i = -1777560000;
                    break;
                case 151:
                    i = 944321724;
                    break;
                case 152:
                    i = 147456012;
                    break;
                case 153:
                    i = 526518001;
                    break;
                case 154:
                    i = -860156679;
                    break;
                case 155:
                    i = 35083370;
                    break;
                case 156:
                    i = -1669686645;
                    break;
                case 157:
                    i = 1165042806;
                    break;
                case 158:
                    i = 59372412;
                    break;
                case 159:
                    i = 874432099;
                    break;
                case 160:
                    i = 2062865364;
                    break;
                case 161:
                    i = -860906692;
                    break;
                case 162:
                    i = 1299455743;
                    break;
                case 163:
                    i = -791539564;
                    break;
                case 164:
                    i = 86705898;
                    break;
                case 165:
                    i = 1680486915;
                    break;
                case 166:
                    i = 1757166355;
                    break;
                case 167:
                    i = 2047105063;
                    break;
                case 168:
                    i = -706404110;
                    break;
                case 169:
                    i = 1613610976;
                    break;
                case 170:
                    i = -648138314;
                    break;
                case 171:
                    i = 763439593;
                    break;
                case 172:
                    i = -78364370;
                    break;
                case 173:
                    i = -1347761246;
                    break;
                case 174:
                    i = 713950375;
                    break;
                case 175:
                    i = -118863171;
                    break;
                case 176:
                    i = 1954242501;
                    break;
                case 177:
                    i = 1379327996;
                    break;
                case 178:
                    i = -867339801;
                    break;
                case 179:
                    i = -1367419013;
                    break;
                case 180:
                    i = -818205303;
                    break;
                case 181:
                    i = 570239599;
                    break;
                case 182:
                    i = -1392460470;
                    break;
                case 183:
                    i = -117641389;
                    break;
                case 184:
                    i = -1847530112;
                    break;
                case 185:
                    i = 29922006;
                    break;
                case 186:
                    i = -528587011;
                    break;
                case 187:
                    i = -1811829850;
                    break;
                case 188:
                    i = 821881717;
                    break;
                case 189:
                    i = -915572177;
                    break;
                case 190:
                    i = -1784895097;
                    break;
                case 191:
                    i = -295618508;
                    break;
                case 192:
                    i = -650195590;
                    break;
                case 193:
                    i = -1300649008;
                    break;
                case 194:
                    i = -1275390416;
                    break;
                case 195:
                    i = 1059798047;
                    break;
                case 196:
                    i = -899482634;
                    break;
                case 197:
                    i = 1618296302;
                    break;
                case 198:
                    i = -1661623112;
                    break;
                case 199:
                    i = -1431442448;
                    break;
                case 200:
                    i = 1964881535;
                    break;
                case 201:
                    i = -1016631448;
                    break;
                case 202:
                    i = 1200747524;
                    break;
                case 203:
                    i = -1391695643;
                    break;
                case 204:
                    i = -408569568;
                    break;
                case 205:
                    i = 486457679;
                    break;
                case 206:
                    i = -821116240;
                    break;
                case 207:
                    i = -1306301766;
                    break;
                case 208:
                    i = 1279881416;
                    break;
                case 209:
                    i = 15453434;
                    break;
                case 210:
                    i = 1237887411;
                    break;
                case 211:
                    i = -926865448;
                    break;
                case 212:
                    i = -1600708739;
                    break;
                case 213:
                    i = -1544380283;
                    break;
                case 214:
                    i = -1985562069;
                    break;
                case 215:
                    i = 1474564248;
                    break;
                case 216:
                    i = 995198135;
                    break;
                case 217:
                    i = -1691441198;
                    break;
                case 218:
                    i = 594845242;
                    break;
                case 219:
                    i = -368711721;
                    break;
                case 220:
                    i = -386933846;
                    break;
                case 221:
                    i = -96380494;
                    break;
                case 222:
                    i = -1632166324;
                    break;
                case 223:
                    i = -1431365728;
                    break;
                case 224:
                    i = 587283201;
                    break;
                case 225:
                    i = -1142670885;
                    break;
                case 226:
                    i = 115566395;
                    break;
                case 227:
                    i = 1609073087;
                    break;
                case 228:
                    i = 1270397897;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -2133134876;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1062181578;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 702549598;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1788286690;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -305497380;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1245908510;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 2037823560;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -620077695;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -2058966180;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -985871770;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1330321519;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1001222046;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -2001231810;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1292469591;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 411846790;
                    break;
                case 244:
                    i = 178075939;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1261647222;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1519644859;
                    break;
                case 247:
                    i = 68978701;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 356241052;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 491497510;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 705009690;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 2099415193;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1058801627;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -865835257;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -2102828134;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -175112847;
                    break;
                default:
                    i = 1747916595;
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
            f173a = objArr;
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

    private static Object c(char c) {
        return ((Object[]) f173a)[c];
    }
}
