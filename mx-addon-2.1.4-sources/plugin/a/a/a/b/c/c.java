package a.a.a.b.c;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/c.class */
public class c extends class_437 {
    private static final long d;
    private static final long e;
    private static final long c;
    private final long b;
    private long f;
    static Object g;

    static {
        int i;
        byte[] bytes = "Dà\u0095Íûgº¼\u009cN'\u001d´:Ø\u00143CB\u009aìâ¨C¶íÙ\u0084*\u009e$ôä~÷\u008fx\"ê\u0094±h¿=Ýu\u0084K²QÃ2\u0019uh¤\u000b\u008fc\u008aP-ÍýZI7[Wï\u000fÄ!\u0019yC¼¶Q\u008e©¥ÿz17¼G/hµ@\u0083O\u0096Gs\b\u008e¥\u0003\u0089#<".getBytes("ISO_8859_1");
        byte[] bytes2 = "ÆðÔ.ù\u0006¶p".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -270259277;
                    break;
                case 1:
                    i = 882634452;
                    break;
                case 2:
                    i = -238909108;
                    break;
                case 3:
                    i = 1150367744;
                    break;
                case 4:
                    i = -308526491;
                    break;
                case 5:
                    i = -870660053;
                    break;
                case 6:
                    i = 1841888140;
                    break;
                case 7:
                    i = 520388485;
                    break;
                case 8:
                    i = 872539813;
                    break;
                case 9:
                    i = 1899001789;
                    break;
                case 10:
                    i = -549132850;
                    break;
                case 11:
                    i = 558051791;
                    break;
                case 12:
                    i = 884788531;
                    break;
                case 13:
                    i = -297296158;
                    break;
                case 14:
                    i = 667953153;
                    break;
                case 15:
                    i = -249452472;
                    break;
                case 16:
                    i = 1135587588;
                    break;
                case 17:
                    i = 453224900;
                    break;
                case 18:
                    i = -859237547;
                    break;
                case 19:
                    i = 179841674;
                    break;
                case 20:
                    i = 1892121577;
                    break;
                case 21:
                    i = -736900234;
                    break;
                case 22:
                    i = -1533643903;
                    break;
                case 23:
                    i = -1388534119;
                    break;
                case 24:
                    i = 1294924858;
                    break;
                case 25:
                    i = -2027690481;
                    break;
                case 26:
                    i = 1971616070;
                    break;
                case 27:
                    i = -880382201;
                    break;
                case 28:
                    i = -132219152;
                    break;
                case 29:
                    i = -1141756994;
                    break;
                case 30:
                    i = 36950624;
                    break;
                case 31:
                    i = -676695302;
                    break;
                case 32:
                    i = -1960849055;
                    break;
                case 33:
                    i = -960989537;
                    break;
                case 34:
                    i = 1094171539;
                    break;
                case 35:
                    i = -551521965;
                    break;
                case 36:
                    i = 1242860926;
                    break;
                case 37:
                    i = -1249599789;
                    break;
                case 38:
                    i = 1846999917;
                    break;
                case 39:
                    i = -1060617802;
                    break;
                case 40:
                    i = -1848263487;
                    break;
                case 41:
                    i = -234140642;
                    break;
                case 42:
                    i = -1129384156;
                    break;
                case 43:
                    i = 1244665237;
                    break;
                case 44:
                    i = 1847667018;
                    break;
                case 45:
                    i = 540348914;
                    break;
                case 46:
                    i = -1405659905;
                    break;
                case 47:
                    i = 468408206;
                    break;
                case 48:
                    i = -1510345641;
                    break;
                case 49:
                    i = -1621242915;
                    break;
                case 50:
                    i = -401088689;
                    break;
                case 51:
                    i = 1474008084;
                    break;
                case 52:
                    i = 1642542865;
                    break;
                case 53:
                    i = 758812330;
                    break;
                case 54:
                    i = -374756423;
                    break;
                case 55:
                    i = 910391203;
                    break;
                case 56:
                    i = -623584115;
                    break;
                case 57:
                    i = 1843046044;
                    break;
                case 58:
                    i = -233334557;
                    break;
                case 59:
                    i = -1181356609;
                    break;
                case 60:
                    i = -1610095473;
                    break;
                case 61:
                    i = 1081894346;
                    break;
                case 62:
                    i = -1239302562;
                    break;
                case 63:
                    i = 1131533321;
                    break;
                case 64:
                    i = 1742262225;
                    break;
                case 65:
                    i = -2060005569;
                    break;
                case 66:
                    i = 701131401;
                    break;
                case 67:
                    i = -648223839;
                    break;
                case 68:
                    i = 1325128507;
                    break;
                case 69:
                    i = 1208311106;
                    break;
                case 70:
                    i = 657104036;
                    break;
                case 71:
                    i = 1809227678;
                    break;
                case 72:
                    i = 1044923241;
                    break;
                case 73:
                    i = -1428984834;
                    break;
                case 74:
                    i = 1293371628;
                    break;
                case 75:
                    i = -2004446938;
                    break;
                case 76:
                    i = -1804809071;
                    break;
                case 77:
                    i = -1510409604;
                    break;
                case 78:
                    i = -148912389;
                    break;
                case 79:
                    i = 114760454;
                    break;
                case 80:
                    i = 1762734344;
                    break;
                case 81:
                    i = 359852378;
                    break;
                case 82:
                    i = -603906152;
                    break;
                case 83:
                    i = -1753183920;
                    break;
                case 84:
                    i = -557234951;
                    break;
                case 85:
                    i = 356307691;
                    break;
                case 86:
                    i = -382651020;
                    break;
                case 87:
                    i = -1315026053;
                    break;
                case 88:
                    i = 708303357;
                    break;
                case 89:
                    i = 2027100334;
                    break;
                case 90:
                    i = -991954517;
                    break;
                case 91:
                    i = 1294106987;
                    break;
                case 92:
                    i = -1274228360;
                    break;
                case 93:
                    i = 88600267;
                    break;
                case 94:
                    i = -621012427;
                    break;
                case 95:
                    i = -1055251045;
                    break;
                case 96:
                    i = 443207478;
                    break;
                case 97:
                    i = -625060943;
                    break;
                case 98:
                    i = -1867780567;
                    break;
                case 99:
                    i = 645307121;
                    break;
                case 100:
                    i = -1175028692;
                    break;
                case 101:
                    i = 1170883895;
                    break;
                case 102:
                    i = -1283293634;
                    break;
                case 103:
                    i = -466133415;
                    break;
                case 104:
                    i = -929408582;
                    break;
                case 105:
                    i = -1553612036;
                    break;
                case 106:
                    i = 834923598;
                    break;
                case 107:
                    i = -1038537752;
                    break;
                case 108:
                    i = 958892683;
                    break;
                case 109:
                    i = 2132687776;
                    break;
                case 110:
                    i = -829706931;
                    break;
                case 111:
                    i = -1449279033;
                    break;
                case 112:
                    i = 2024610752;
                    break;
                case 113:
                    i = 51815189;
                    break;
                case 114:
                    i = -1160100903;
                    break;
                case 115:
                    i = 1553081788;
                    break;
                case 116:
                    i = 1373936375;
                    break;
                case 117:
                    i = -524929241;
                    break;
                case 118:
                    i = -1699255013;
                    break;
                case 119:
                    i = 40835259;
                    break;
                case 120:
                    i = -1448338351;
                    break;
                case 121:
                    i = 933013421;
                    break;
                case 122:
                    i = -1896805780;
                    break;
                case 123:
                    i = -850787747;
                    break;
                case 124:
                    i = 1987249010;
                    break;
                case 125:
                    i = -1560786849;
                    break;
                case 126:
                    i = -540144606;
                    break;
                case 127:
                    i = -909466557;
                    break;
                case 128:
                    i = -50328040;
                    break;
                case 129:
                    i = 1944281444;
                    break;
                case 130:
                    i = 244339286;
                    break;
                case 131:
                    i = -2047064958;
                    break;
                case 132:
                    i = -2075356491;
                    break;
                case 133:
                    i = 1983503058;
                    break;
                case 134:
                    i = -1978189629;
                    break;
                case 135:
                    i = -820566024;
                    break;
                case 136:
                    i = -241569700;
                    break;
                case 137:
                    i = 749256505;
                    break;
                case 138:
                    i = 1637886802;
                    break;
                case 139:
                    i = -1328969141;
                    break;
                case 140:
                    i = 44272944;
                    break;
                case 141:
                    i = -1127385063;
                    break;
                case 142:
                    i = -423515323;
                    break;
                case 143:
                    i = -548046217;
                    break;
                case 144:
                    i = -1491011067;
                    break;
                case 145:
                    i = 1431476144;
                    break;
                case 146:
                    i = -1064276020;
                    break;
                case 147:
                    i = 726346499;
                    break;
                case 148:
                    i = -1578039339;
                    break;
                case 149:
                    i = 2052367378;
                    break;
                case 150:
                    i = -190471396;
                    break;
                case 151:
                    i = -805455781;
                    break;
                case 152:
                    i = -2038439824;
                    break;
                case 153:
                    i = -1472641126;
                    break;
                case 154:
                    i = -1967624854;
                    break;
                case 155:
                    i = -951424188;
                    break;
                case 156:
                    i = 361205008;
                    break;
                case 157:
                    i = 919058749;
                    break;
                case 158:
                    i = -873712832;
                    break;
                case 159:
                    i = -1675037305;
                    break;
                case 160:
                    i = 1047223346;
                    break;
                case 161:
                    i = 1845058881;
                    break;
                case 162:
                    i = -1961339369;
                    break;
                case 163:
                    i = -335726521;
                    break;
                case 164:
                    i = -983296032;
                    break;
                case 165:
                    i = -1343889133;
                    break;
                case 166:
                    i = 644174758;
                    break;
                case 167:
                    i = 990479903;
                    break;
                case 168:
                    i = -71561873;
                    break;
                case 169:
                    i = 1469994792;
                    break;
                case 170:
                    i = 132546944;
                    break;
                case 171:
                    i = 1827306804;
                    break;
                case 172:
                    i = -1548267531;
                    break;
                case 173:
                    i = 402593914;
                    break;
                case 174:
                    i = -1047079402;
                    break;
                case 175:
                    i = -185344926;
                    break;
                case 176:
                    i = 649439447;
                    break;
                case 177:
                    i = -407343890;
                    break;
                case 178:
                    i = -1668120916;
                    break;
                case 179:
                    i = 769131231;
                    break;
                case 180:
                    i = -1495192081;
                    break;
                case 181:
                    i = -850771585;
                    break;
                case 182:
                    i = -1429333026;
                    break;
                case 183:
                    i = -1569068419;
                    break;
                case 184:
                    i = 932542086;
                    break;
                case 185:
                    i = -1766888178;
                    break;
                case 186:
                    i = 1764227412;
                    break;
                case 187:
                    i = -178005246;
                    break;
                case 188:
                    i = 98096535;
                    break;
                case 189:
                    i = -382121160;
                    break;
                case 190:
                    i = -2067882392;
                    break;
                case 191:
                    i = 1868242723;
                    break;
                case 192:
                    i = 1711414916;
                    break;
                case 193:
                    i = 1457827222;
                    break;
                case 194:
                    i = -717526136;
                    break;
                case 195:
                    i = -1574212451;
                    break;
                case 196:
                    i = 1513804661;
                    break;
                case 197:
                    i = -1015191693;
                    break;
                case 198:
                    i = 2104970694;
                    break;
                case 199:
                    i = 1900735719;
                    break;
                case 200:
                    i = 272026602;
                    break;
                case 201:
                    i = 1568014641;
                    break;
                case 202:
                    i = -3498436;
                    break;
                case 203:
                    i = -794692498;
                    break;
                case 204:
                    i = 947364813;
                    break;
                case 205:
                    i = -2001909728;
                    break;
                case 206:
                    i = -88556887;
                    break;
                case 207:
                    i = -1596988965;
                    break;
                case 208:
                    i = -1207724753;
                    break;
                case 209:
                    i = 481544929;
                    break;
                case 210:
                    i = -121963510;
                    break;
                case 211:
                    i = -503794999;
                    break;
                case 212:
                    i = -1545829950;
                    break;
                case 213:
                    i = 1354726643;
                    break;
                case 214:
                    i = -101315511;
                    break;
                case 215:
                    i = -2000858634;
                    break;
                case 216:
                    i = 1560101093;
                    break;
                case 217:
                    i = 765202986;
                    break;
                case 218:
                    i = 199211156;
                    break;
                case 219:
                    i = 1052415591;
                    break;
                case 220:
                    i = 24155429;
                    break;
                case 221:
                    i = -1245000061;
                    break;
                case 222:
                    i = -1064643888;
                    break;
                case 223:
                    i = 1326026146;
                    break;
                case 224:
                    i = -864662151;
                    break;
                case 225:
                    i = 2112666824;
                    break;
                case 226:
                    i = -1196311886;
                    break;
                case 227:
                    i = -1577222866;
                    break;
                case 228:
                    i = -773822438;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -943801380;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1074816787;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1878872604;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 958093323;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 2023668067;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1831036583;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 877331686;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -2014205096;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1577449741;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -2131274719;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -484186734;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 223134426;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 115105221;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1120261364;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1067641713;
                    break;
                case 244:
                    i = 1178160173;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 876938966;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 6267316;
                    break;
                case 247:
                    i = -955420058;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1955575696;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 935638516;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1671960408;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1345913519;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 739106008;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -207170888;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 641583133;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 543232183;
                    break;
                default:
                    i = -1984923856;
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
            g = objArr;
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
        e = 800L;
        d = 3000L;
        c = 6000L;
    }

    private void e(class_332 context, int w, int h) {
        String str = (String) g((char) (-1690042368));
        int i = (h / 2) - 12;
        int iMethod_1727 = (w / 2) - (this.field_22793.method_1727(str) / 2);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            int iF = f(7270655, 16739071, length <= 1 ? 0.0f : i2 / (length - 1));
            String strValueOf = String.valueOf(str.charAt(i2));
            context.method_51433(this.field_22793, strValueOf, iMethod_1727, i, iF, false);
            iMethod_1727 += this.field_22793.method_1727(strValueOf);
        }
    }

    private int f(int from, int to, float t) {
        if (t <= 0.0f) {
            return from;
        }
        if (t >= 1.0f) {
            return to;
        }
        int i = (from >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO;
        int i2 = (from >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO;
        int i3 = from & avcodec.AV_CODEC_ID_SGA_VIDEO;
        return (-16777216) | (((int) (i + ((((to >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) - i) * t))) << 16) | (((int) (i2 + ((((to >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) - i2) * t))) << 8) | ((int) (i3 + (((to & avcodec.AV_CODEC_ID_SGA_VIDEO) - i3) * t)));
    }

    public c() {
        super(class_2561.method_43470((String) g((char) 590086145)));
        this.b = System.currentTimeMillis();
        this.f = -1L;
    }

    protected void method_25426() {
        a.a.a.b.c.a.a aVarA = a.a.a.b.c.a.a.a((String) g((char) 1039400962));
        if (aVarA.g() || aVarA.h() || aVarA.i()) {
            return;
        }
        aVarA.b((String) g((char) 817889283));
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        int iMethod_51421 = context.method_51421();
        int iMethod_51443 = context.method_51443();
        context.method_25296(0, 0, iMethod_51421, iMethod_51443, -16249037, -11068775);
        boolean zG = a.a.a.b.c.a.a.a((String) g((char) 1165885442)).g();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        boolean z = jCurrentTimeMillis > 6000;
        boolean z2 = jCurrentTimeMillis > 3000;
        if ((zG || z) && z2 && this.f < 0) {
            this.f = System.currentTimeMillis();
        }
        e(context, iMethod_51421, iMethod_51443);
        if (this.f >= 0) {
            float fCurrentTimeMillis = (System.currentTimeMillis() - this.f) / 800.0f;
            if (fCurrentTimeMillis >= 1.0f) {
                class_310.method_1551().method_1507(new a());
            } else {
                context.method_25294(0, 0, iMethod_51421, iMethod_51443, ((int) (fCurrentTimeMillis * 255.0f)) << 24);
            }
        }
    }

    public boolean method_25422() {
        return false;
    }

    private static Object g(char c2) {
        return ((Object[]) g)[c2];
    }
}
