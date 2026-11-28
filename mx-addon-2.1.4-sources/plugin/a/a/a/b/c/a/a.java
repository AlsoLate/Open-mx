package a.a.a.b.c.a;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.Frame;
import org.bytedeco.javacv.Java2DFrameConverter;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/a/a.class */
public class a {
    private FFmpegFrameGrabber c;
    private int j;
    private class_1011 f;
    private final String b;
    private Java2DFrameConverter p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f164a;
    private long g;
    private int i;
    private class_2960 e;
    private class_1043 d;
    private int h;
    static Object q;
    private volatile boolean k = false;
    private volatile boolean l = false;
    private volatile boolean m = false;
    private volatile boolean n = false;
    private volatile Frame o = null;

    private InputStream c(String resourcePath) {
        return a.class.getResourceAsStream(resourcePath);
    }

    public boolean h() {
        return this.k;
    }

    public void d(class_332 context, int screenWidth, int screenHeight) {
        if (this.n) {
            return;
        }
        if (this.l) {
            try {
                try {
                    this.f = new class_1011(class_1011.class_1012.field_4997, this.i, this.j, true);
                    this.d = new class_1043(this.f);
                    this.e = class_310.method_1551().method_1531().method_4617("video_bg_" + this.b, this.d);
                    if (this.o != null) {
                        e(this.o);
                        this.o = null;
                    }
                    this.g = System.currentTimeMillis();
                    this.m = true;
                    this.l = false;
                    this.k = false;
                } catch (Exception e) {
                    e.printStackTrace();
                    this.n = true;
                    this.l = false;
                    this.k = false;
                }
            } catch (Throwable th) {
                this.l = false;
                this.k = false;
                throw th;
            }
        }
        if (this.n) {
            return;
        }
        if (!this.m || this.c == null || this.e == null) {
            context.method_25294(0, 0, screenWidth, screenHeight, -16777216);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.g >= this.h) {
            try {
                Frame frameGrabImage = this.c.grabImage();
                if (frameGrabImage == null) {
                    this.c.setFrameNumber(0);
                    frameGrabImage = this.c.grabImage();
                }
                if (frameGrabImage != null) {
                    e(frameGrabImage);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                this.n = true;
            }
            this.g = jCurrentTimeMillis;
        }
        context.method_25293(this.e, 0, 0, screenWidth, screenHeight, 0.0f, 0.0f, this.i, this.j, this.i, this.j);
    }

    public void f() {
        try {
            if (this.c != null) {
                this.c.stop();
                this.c.close();
            }
            if (this.p != null) {
                this.p.close();
            }
            if (this.e != null) {
                class_310.method_1551().method_1531().method_4615(this.e);
            }
            if (this.f != null) {
                this.f.close();
            }
            this.m = false;
            this.k = false;
            this.l = false;
            this.n = false;
            this.o = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static {
        int i;
        byte[] bytes = ",\u000e\u001f\u0088¦ty°\u0083GÕ%>®\u0087³yõ\\ÅÌ\u0007\u0010\u0013B7Ò´î#\u0011\u009fTZçÕ\u0090QÃ\u0092B}ÑÉ\u000bHáÞ".getBytes("ISO_8859_1");
        byte[] bytes2 = "9.iâbÛê«".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 906782830;
                    break;
                case 1:
                    i = -1624699621;
                    break;
                case 2:
                    i = -1272258970;
                    break;
                case 3:
                    i = -370796414;
                    break;
                case 4:
                    i = -562913817;
                    break;
                case 5:
                    i = -800087532;
                    break;
                case 6:
                    i = 664644217;
                    break;
                case 7:
                    i = 1729194668;
                    break;
                case 8:
                    i = 2074334576;
                    break;
                case 9:
                    i = -460542298;
                    break;
                case 10:
                    i = -89051238;
                    break;
                case 11:
                    i = 741973179;
                    break;
                case 12:
                    i = -908724414;
                    break;
                case 13:
                    i = -2115466354;
                    break;
                case 14:
                    i = -262158527;
                    break;
                case 15:
                    i = 155973564;
                    break;
                case 16:
                    i = -1559758425;
                    break;
                case 17:
                    i = 964365253;
                    break;
                case 18:
                    i = 1117145756;
                    break;
                case 19:
                    i = -1613932137;
                    break;
                case 20:
                    i = 1029731620;
                    break;
                case 21:
                    i = -1023977914;
                    break;
                case 22:
                    i = 1079797382;
                    break;
                case 23:
                    i = -2023117291;
                    break;
                case 24:
                    i = -2137585069;
                    break;
                case 25:
                    i = 1933094377;
                    break;
                case 26:
                    i = -1016093666;
                    break;
                case 27:
                    i = 1187737514;
                    break;
                case 28:
                    i = -331341295;
                    break;
                case 29:
                    i = -309193589;
                    break;
                case 30:
                    i = 1652871882;
                    break;
                case 31:
                    i = 460781714;
                    break;
                case 32:
                    i = -1774719118;
                    break;
                case 33:
                    i = -1153488531;
                    break;
                case 34:
                    i = -1200963362;
                    break;
                case 35:
                    i = 150696705;
                    break;
                case 36:
                    i = 1055041766;
                    break;
                case 37:
                    i = -713773860;
                    break;
                case 38:
                    i = 1820626232;
                    break;
                case 39:
                    i = -1064985487;
                    break;
                case 40:
                    i = 1439001870;
                    break;
                case 41:
                    i = -1720484110;
                    break;
                case 42:
                    i = 1036055048;
                    break;
                case 43:
                    i = -1275156457;
                    break;
                case 44:
                    i = -1654892282;
                    break;
                case 45:
                    i = 1793658621;
                    break;
                case 46:
                    i = 966213258;
                    break;
                case 47:
                    i = -979107070;
                    break;
                case 48:
                    i = 1313314821;
                    break;
                case 49:
                    i = 336892008;
                    break;
                case 50:
                    i = -1947599263;
                    break;
                case 51:
                    i = 346736297;
                    break;
                case 52:
                    i = -1590520440;
                    break;
                case 53:
                    i = -589796925;
                    break;
                case 54:
                    i = 775583816;
                    break;
                case 55:
                    i = 592184224;
                    break;
                case 56:
                    i = 1366662068;
                    break;
                case 57:
                    i = 1045670116;
                    break;
                case 58:
                    i = -610827538;
                    break;
                case 59:
                    i = 415585362;
                    break;
                case 60:
                    i = 1503884023;
                    break;
                case 61:
                    i = -266895753;
                    break;
                case 62:
                    i = 1986350293;
                    break;
                case 63:
                    i = -190102222;
                    break;
                case 64:
                    i = 339333431;
                    break;
                case 65:
                    i = -87487463;
                    break;
                case 66:
                    i = -725405496;
                    break;
                case 67:
                    i = -828272651;
                    break;
                case 68:
                    i = 1455734307;
                    break;
                case 69:
                    i = 843053141;
                    break;
                case 70:
                    i = 992978684;
                    break;
                case 71:
                    i = -2140720190;
                    break;
                case 72:
                    i = -1439553721;
                    break;
                case 73:
                    i = 1798742044;
                    break;
                case 74:
                    i = -1436952787;
                    break;
                case 75:
                    i = -2040338880;
                    break;
                case 76:
                    i = -1592505049;
                    break;
                case 77:
                    i = 1722342217;
                    break;
                case 78:
                    i = 1075021757;
                    break;
                case 79:
                    i = 1321105281;
                    break;
                case 80:
                    i = -2123967089;
                    break;
                case 81:
                    i = -2092261633;
                    break;
                case 82:
                    i = -347258143;
                    break;
                case 83:
                    i = 1323695434;
                    break;
                case 84:
                    i = 475239812;
                    break;
                case 85:
                    i = 206569283;
                    break;
                case 86:
                    i = 1932658168;
                    break;
                case 87:
                    i = -450228560;
                    break;
                case 88:
                    i = 816932670;
                    break;
                case 89:
                    i = 2018793605;
                    break;
                case 90:
                    i = -1592337536;
                    break;
                case 91:
                    i = -2037233351;
                    break;
                case 92:
                    i = 365470401;
                    break;
                case 93:
                    i = 600218714;
                    break;
                case 94:
                    i = 1061558537;
                    break;
                case 95:
                    i = -505419696;
                    break;
                case 96:
                    i = -2138174368;
                    break;
                case 97:
                    i = 1411189860;
                    break;
                case 98:
                    i = -1963643261;
                    break;
                case 99:
                    i = 1050032170;
                    break;
                case 100:
                    i = -415347093;
                    break;
                case 101:
                    i = 1819470320;
                    break;
                case 102:
                    i = -651212712;
                    break;
                case 103:
                    i = 1540954291;
                    break;
                case 104:
                    i = -1823390071;
                    break;
                case 105:
                    i = -984167386;
                    break;
                case 106:
                    i = 611200462;
                    break;
                case 107:
                    i = -1118835952;
                    break;
                case 108:
                    i = -1453468874;
                    break;
                case 109:
                    i = 683198105;
                    break;
                case 110:
                    i = 1446908667;
                    break;
                case 111:
                    i = -1640130849;
                    break;
                case 112:
                    i = -151266580;
                    break;
                case 113:
                    i = 1683189438;
                    break;
                case 114:
                    i = -1394585825;
                    break;
                case 115:
                    i = -2098955334;
                    break;
                case 116:
                    i = -381965192;
                    break;
                case 117:
                    i = 417037310;
                    break;
                case 118:
                    i = 330053321;
                    break;
                case 119:
                    i = -1873311189;
                    break;
                case 120:
                    i = -1205397517;
                    break;
                case 121:
                    i = 116758132;
                    break;
                case 122:
                    i = -1792248168;
                    break;
                case 123:
                    i = -783821856;
                    break;
                case 124:
                    i = 909229305;
                    break;
                case 125:
                    i = -995458794;
                    break;
                case 126:
                    i = -622148894;
                    break;
                case 127:
                    i = 1567635093;
                    break;
                case 128:
                    i = 1120104867;
                    break;
                case 129:
                    i = 1796064061;
                    break;
                case 130:
                    i = -1883066671;
                    break;
                case 131:
                    i = -550036655;
                    break;
                case 132:
                    i = 643880403;
                    break;
                case 133:
                    i = 1548444308;
                    break;
                case 134:
                    i = 967834088;
                    break;
                case 135:
                    i = 976772314;
                    break;
                case 136:
                    i = -89955859;
                    break;
                case 137:
                    i = 1922399062;
                    break;
                case 138:
                    i = -23350115;
                    break;
                case 139:
                    i = -1947750695;
                    break;
                case 140:
                    i = 561217951;
                    break;
                case 141:
                    i = 1890755661;
                    break;
                case 142:
                    i = -1209072969;
                    break;
                case 143:
                    i = 2006861836;
                    break;
                case 144:
                    i = -83058597;
                    break;
                case 145:
                    i = 1769634701;
                    break;
                case 146:
                    i = -1578543923;
                    break;
                case 147:
                    i = -1620270870;
                    break;
                case 148:
                    i = -629398865;
                    break;
                case 149:
                    i = -2070035166;
                    break;
                case 150:
                    i = -249336497;
                    break;
                case 151:
                    i = 1832082023;
                    break;
                case 152:
                    i = 1506389621;
                    break;
                case 153:
                    i = 1357643060;
                    break;
                case 154:
                    i = 965185216;
                    break;
                case 155:
                    i = 1645534705;
                    break;
                case 156:
                    i = -485990351;
                    break;
                case 157:
                    i = -14661789;
                    break;
                case 158:
                    i = 429557183;
                    break;
                case 159:
                    i = 662907126;
                    break;
                case 160:
                    i = -1619679761;
                    break;
                case 161:
                    i = -128185075;
                    break;
                case 162:
                    i = 1115199687;
                    break;
                case 163:
                    i = -1690055647;
                    break;
                case 164:
                    i = 717482554;
                    break;
                case 165:
                    i = 1494601754;
                    break;
                case 166:
                    i = 597979957;
                    break;
                case 167:
                    i = 821965180;
                    break;
                case 168:
                    i = -469999331;
                    break;
                case 169:
                    i = -1062802685;
                    break;
                case 170:
                    i = 418750898;
                    break;
                case 171:
                    i = -695825909;
                    break;
                case 172:
                    i = -1874558768;
                    break;
                case 173:
                    i = 1997230396;
                    break;
                case 174:
                    i = -1948832480;
                    break;
                case 175:
                    i = 1046092538;
                    break;
                case 176:
                    i = 596179384;
                    break;
                case 177:
                    i = 1108509503;
                    break;
                case 178:
                    i = -1898024549;
                    break;
                case 179:
                    i = 602386985;
                    break;
                case 180:
                    i = -522627386;
                    break;
                case 181:
                    i = 24201520;
                    break;
                case 182:
                    i = -825410029;
                    break;
                case 183:
                    i = 25789022;
                    break;
                case 184:
                    i = -312704906;
                    break;
                case 185:
                    i = -1307054213;
                    break;
                case 186:
                    i = 1972490636;
                    break;
                case 187:
                    i = 1724101797;
                    break;
                case 188:
                    i = -965230321;
                    break;
                case 189:
                    i = 891882413;
                    break;
                case 190:
                    i = -1375054629;
                    break;
                case 191:
                    i = -391291333;
                    break;
                case 192:
                    i = -2092490113;
                    break;
                case 193:
                    i = -769061726;
                    break;
                case 194:
                    i = -1317484898;
                    break;
                case 195:
                    i = -1398816494;
                    break;
                case 196:
                    i = 740241967;
                    break;
                case 197:
                    i = 381624232;
                    break;
                case 198:
                    i = -1259363244;
                    break;
                case 199:
                    i = 413265477;
                    break;
                case 200:
                    i = -574781841;
                    break;
                case 201:
                    i = 1692672174;
                    break;
                case 202:
                    i = 751738059;
                    break;
                case 203:
                    i = -205176927;
                    break;
                case 204:
                    i = -1840346006;
                    break;
                case 205:
                    i = 719629438;
                    break;
                case 206:
                    i = -504750258;
                    break;
                case 207:
                    i = -2062992213;
                    break;
                case 208:
                    i = -842758492;
                    break;
                case 209:
                    i = -1553495250;
                    break;
                case 210:
                    i = 1718599010;
                    break;
                case 211:
                    i = 1067702407;
                    break;
                case 212:
                    i = -1503348039;
                    break;
                case 213:
                    i = -688261180;
                    break;
                case 214:
                    i = -213618613;
                    break;
                case 215:
                    i = -1577768100;
                    break;
                case 216:
                    i = -1557318442;
                    break;
                case 217:
                    i = -256405659;
                    break;
                case 218:
                    i = 1756980019;
                    break;
                case 219:
                    i = -683931392;
                    break;
                case 220:
                    i = 822518871;
                    break;
                case 221:
                    i = 1421602229;
                    break;
                case 222:
                    i = -1706634657;
                    break;
                case 223:
                    i = -845997903;
                    break;
                case 224:
                    i = 1390097708;
                    break;
                case 225:
                    i = 359147015;
                    break;
                case 226:
                    i = -1413215740;
                    break;
                case 227:
                    i = 269767606;
                    break;
                case 228:
                    i = 417622994;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1268334231;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1030836358;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 981143080;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 370106836;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1577263372;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -981286441;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 377156047;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -931662247;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1059088515;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 784865430;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -712736436;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -521093149;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1297032995;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -779009576;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1172955163;
                    break;
                case 244:
                    i = -1097411491;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1179172148;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -416087798;
                    break;
                case 247:
                    i = 1547870835;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -607270888;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 865650540;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 700111251;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1678045764;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1928423056;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1088941423;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1503549733;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1685438741;
                    break;
                default:
                    i = 1070596134;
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
            q = objArr;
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
        f164a = new HashMap();
    }

    public boolean i() {
        return this.n;
    }

    private void e(Frame frame) throws Exception {
        if (frame.image == null || frame.image.length == 0 || frame.image[0] == null) {
            return;
        }
        if (!(frame.image[0] instanceof ByteBuffer)) {
            BufferedImage bufferedImageConvert = this.p.convert(frame);
            if (bufferedImageConvert != null) {
                for (int i = 0; i < this.j; i++) {
                    for (int i2 = 0; i2 < this.i; i2++) {
                        int rgb = bufferedImageConvert.getRGB(i2, i);
                        this.f.method_4305(i2, i, (((rgb >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) << 24) | (((rgb >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) << 16) | (((rgb >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) << 8) | (rgb & avcodec.AV_CODEC_ID_SGA_VIDEO));
                    }
                }
                this.d.method_4524();
                return;
            }
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) frame.image[0];
        byteBuffer.rewind();
        int i3 = this.i * this.j;
        int iRemaining = byteBuffer.remaining();
        if (iRemaining < i3 * 3) {
            return;
        }
        if (iRemaining >= i3 * 4) {
            for (int i4 = 0; i4 < this.j; i4++) {
                for (int i5 = 0; i5 < this.i; i5++) {
                    int i6 = ((i4 * this.i) + i5) * 4;
                    this.f.method_4305(i5, i4, ((byteBuffer.get(i6 + 3) & 255) << 24) | ((byteBuffer.get(i6) & 255) << 16) | ((byteBuffer.get(i6 + 1) & 255) << 8) | (byteBuffer.get(i6 + 2) & 255));
                }
            }
        } else {
            for (int i7 = 0; i7 < this.j; i7++) {
                for (int i8 = 0; i8 < this.i; i8++) {
                    int i9 = ((i7 * this.i) + i8) * 3;
                    this.f.method_4305(i8, i7, (-16777216) | ((byteBuffer.get(i9) & 255) << 16) | ((byteBuffer.get(i9 + 1) & 255) << 8) | (byteBuffer.get(i9 + 2) & 255));
                }
            }
        }
        this.d.method_4524();
    }

    public boolean g() {
        return this.m;
    }

    private a(String videoName) {
        this.b = videoName;
    }

    public void b(String resourcePath) {
        if (this.m || this.k) {
            return;
        }
        this.k = true;
        CompletableFuture.runAsync(() -> {
            try {
                Path pathResolve = class_310.method_1551().field_1697.toPath().resolve((String) k((char) 1940193280));
                Files.createDirectories(pathResolve, new FileAttribute[0]);
                Path pathResolve2 = pathResolve.resolve(this.b + ".mp4");
                if (!Files.exists(pathResolve2, new LinkOption[0])) {
                    InputStream inputStreamC = c(resourcePath);
                    try {
                        if (inputStreamC == null) {
                            this.k = false;
                            this.n = true;
                            if (inputStreamC != null) {
                                inputStreamC.close();
                                return;
                            }
                            return;
                        }
                        Files.copy(inputStreamC, pathResolve2, StandardCopyOption.REPLACE_EXISTING);
                        if (inputStreamC != null) {
                            inputStreamC.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamC != null) {
                            try {
                                inputStreamC.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                this.c = new FFmpegFrameGrabber(pathResolve2.toString());
                this.c.start();
                this.i = this.c.getImageWidth();
                this.j = this.c.getImageHeight();
                this.h = 1000 / Math.max(24, (int) this.c.getFrameRate());
                this.p = new Java2DFrameConverter();
                this.o = this.c.grabImage();
                this.l = true;
            } catch (Exception e) {
                e.printStackTrace();
                this.k = false;
                this.n = true;
            }
        });
    }

    public static a a(String videoName) {
        return (a) f164a.computeIfAbsent(videoName, a::new);
    }

    private static Object k(char c) {
        return ((Object[]) q)[c];
    }
}
