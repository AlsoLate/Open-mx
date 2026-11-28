package a.a.a.b.c;

import a.a.a.a.a.a.A;
import a.a.a.a.a.a.C0012i;
import a.a.a.a.a.a.C0014k;
import a.a.a.b.a.a.b.G;
import a.a.a.b.a.a.c.x;
import a.a.a.b.a.a.f.E;
import a.a.a.b.a.a.f.y;
import a.a.a.c.a.B;
import dev.mx.addon.asm.accessors.gp;
import dev.mx.addon.asm.mixins.bq;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.oi;
import dev.mx.addon.asm.mixins.wz;
import java.awt.Color;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_429;
import net.minecraft.class_437;
import net.minecraft.class_500;
import net.minecraft.class_526;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/a.class */
public class a extends class_437 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f163a;
    static Object b;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/a$D.class */
    public interface D extends B.InterfaceC0002B, y.g, gb.v {
        public static final long da = -5609520380612265646L;
        public static final int dd = -27191120;
        public static final boolean dc = false;
        public static final int db = -1450182230;

        static float cZ() {
            G.a.aq((short) -29116);
            a.a.a.a.a.b.c.P.mT = (short) 26132;
            return 0.5856432f;
        }

        static float cW() {
            return 0.671453f;
        }

        static byte cX(String str, boolean z, int i, short s) {
            C0012i.AbstractC0000i.kM(gp.kp.ir, oi.aj.ah);
            C0014k.a.cw();
            return wz.r.hD;
        }

        static long cY(boolean z, byte b, int i) {
            x.a.og = A.G.iO;
            a.a.a.b.a.a.b.B.v.iZ = a.a.a.b.a.a.a.y.A.ej;
            E.at.m337if(bq.hm.bX, -1484873592, A.G.iN, (short) 18428);
            return 707640424449017471L;
        }
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        int iMethod_51421 = context.method_51421();
        int iMethod_51443 = context.method_51443();
        a.a.a.b.c.a.a aVarA = a.a.a.b.c.a.a.a((String) e((char) 736821248));
        if (!aVarA.g() && !aVarA.h() && !aVarA.i()) {
            aVarA.b((String) e((char) (-1298333695)));
        }
        if (aVarA.i() || !(aVarA.g() || aVarA.h())) {
            a.a.a.b.c.a.b bVarA = a.a.a.b.c.a.b.a();
            bVarA.b();
            bVarA.c();
        } else {
            aVarA.d(context, iMethod_51421, iMethod_51443);
        }
        a.a.a.a.b.b.c.dD(context.method_51448(), 0.0f, 0.0f, iMethod_51421, iMethod_51443, new Color(0, 0, 0, 110), new Color(0, 0, 0, 30));
        super.method_25394(context, mouseX, mouseY, delta);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f163a;
        if (jCurrentTimeMillis < 350) {
            context.method_25294(0, 0, iMethod_51421, iMethod_51443, ((int) ((1.0f - (jCurrentTimeMillis / 350.0f)) * 255.0f)) << 24);
        }
    }

    public void method_25420(class_332 context, int mouseX, int mouseY, float delta) {
    }

    static {
        int i;
        byte[] bytes = "Wã\"\u00050\u009a\u000bç¸\u0001<\u008dÏ\u0003\u009d\u008f\u009crHÐ\u00884»\u0099\u0015!@Bèz¾/Ø\tQÆñîK\f\u000e¦VLÙ\u0015\u008a%©ÂuÂGtK\u0085\re¦î\u0081Ök\u0082°Ê\u0086WT\u001eL\u001c¸NæÆÚ$\"SÍ'µ¶\u000f_ÇîåÀ¥\u0001\u0089¡èV\n!¼\\7¸ît.\r³\u008aÖKÔêý\u008d'9½àC\u0085õ\u0017\u0093¢Z¼\u009fG".getBytes("ISO_8859_1");
        byte[] bytes2 = "\r~î^bæ\u0004U".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -170699731;
                    break;
                case 1:
                    i = 2048576383;
                    break;
                case 2:
                    i = -1660877087;
                    break;
                case 3:
                    i = -702197440;
                    break;
                case 4:
                    i = -1899730329;
                    break;
                case 5:
                    i = 1666244553;
                    break;
                case 6:
                    i = -1448416296;
                    break;
                case 7:
                    i = -1222906492;
                    break;
                case 8:
                    i = -548469611;
                    break;
                case 9:
                    i = -935227405;
                    break;
                case 10:
                    i = 1309197039;
                    break;
                case 11:
                    i = -1014852603;
                    break;
                case 12:
                    i = -1157786623;
                    break;
                case 13:
                    i = -499317636;
                    break;
                case 14:
                    i = -1235480869;
                    break;
                case 15:
                    i = 734975530;
                    break;
                case 16:
                    i = 984613863;
                    break;
                case 17:
                    i = 1976427085;
                    break;
                case 18:
                    i = 1555136235;
                    break;
                case 19:
                    i = -1718236538;
                    break;
                case 20:
                    i = -1474214389;
                    break;
                case 21:
                    i = 348034786;
                    break;
                case 22:
                    i = 873425056;
                    break;
                case 23:
                    i = -1810515317;
                    break;
                case 24:
                    i = -1167515558;
                    break;
                case 25:
                    i = 44384590;
                    break;
                case 26:
                    i = -56406439;
                    break;
                case 27:
                    i = 140066982;
                    break;
                case 28:
                    i = 1898728594;
                    break;
                case 29:
                    i = -1443546607;
                    break;
                case 30:
                    i = 364134839;
                    break;
                case 31:
                    i = 135129947;
                    break;
                case 32:
                    i = -1903322498;
                    break;
                case 33:
                    i = -66035399;
                    break;
                case 34:
                    i = 236607635;
                    break;
                case 35:
                    i = 557172215;
                    break;
                case 36:
                    i = 1075230980;
                    break;
                case 37:
                    i = 130132743;
                    break;
                case 38:
                    i = -1118206210;
                    break;
                case 39:
                    i = -612611696;
                    break;
                case 40:
                    i = -1929918278;
                    break;
                case 41:
                    i = -634543020;
                    break;
                case 42:
                    i = -931097008;
                    break;
                case 43:
                    i = -1821598705;
                    break;
                case 44:
                    i = 2020135552;
                    break;
                case 45:
                    i = -1512253027;
                    break;
                case 46:
                    i = -187495488;
                    break;
                case 47:
                    i = -783277540;
                    break;
                case 48:
                    i = -773269042;
                    break;
                case 49:
                    i = -1387308433;
                    break;
                case 50:
                    i = -1991301610;
                    break;
                case 51:
                    i = 1717158553;
                    break;
                case 52:
                    i = -1899357559;
                    break;
                case 53:
                    i = 2043138165;
                    break;
                case 54:
                    i = -1651546201;
                    break;
                case 55:
                    i = -1338809727;
                    break;
                case 56:
                    i = 1764990752;
                    break;
                case 57:
                    i = 519033776;
                    break;
                case 58:
                    i = -1835455469;
                    break;
                case 59:
                    i = -699890170;
                    break;
                case 60:
                    i = -860069746;
                    break;
                case 61:
                    i = 1205761838;
                    break;
                case 62:
                    i = -148873734;
                    break;
                case 63:
                    i = 780275365;
                    break;
                case 64:
                    i = -1069258077;
                    break;
                case 65:
                    i = 1428505667;
                    break;
                case 66:
                    i = -824033395;
                    break;
                case 67:
                    i = 366244317;
                    break;
                case 68:
                    i = 871688633;
                    break;
                case 69:
                    i = 756486829;
                    break;
                case 70:
                    i = 171430689;
                    break;
                case 71:
                    i = -582806204;
                    break;
                case 72:
                    i = -1718093433;
                    break;
                case 73:
                    i = 2059367490;
                    break;
                case 74:
                    i = 35810611;
                    break;
                case 75:
                    i = 990935635;
                    break;
                case 76:
                    i = -251288876;
                    break;
                case 77:
                    i = -600266543;
                    break;
                case 78:
                    i = -65316153;
                    break;
                case 79:
                    i = 1392275549;
                    break;
                case 80:
                    i = -93098044;
                    break;
                case 81:
                    i = 158942860;
                    break;
                case 82:
                    i = 706333020;
                    break;
                case 83:
                    i = -1930523162;
                    break;
                case 84:
                    i = 1363698964;
                    break;
                case 85:
                    i = -661511565;
                    break;
                case 86:
                    i = -858764867;
                    break;
                case 87:
                    i = 1484557410;
                    break;
                case 88:
                    i = 334457322;
                    break;
                case 89:
                    i = 1994917846;
                    break;
                case 90:
                    i = 844468188;
                    break;
                case 91:
                    i = -1163828837;
                    break;
                case 92:
                    i = -63026015;
                    break;
                case 93:
                    i = 1870418020;
                    break;
                case 94:
                    i = 1216504328;
                    break;
                case 95:
                    i = 1123224870;
                    break;
                case 96:
                    i = 2024280419;
                    break;
                case 97:
                    i = -1877831758;
                    break;
                case 98:
                    i = -1970745492;
                    break;
                case 99:
                    i = 1139974202;
                    break;
                case 100:
                    i = 1154816085;
                    break;
                case 101:
                    i = 1362143747;
                    break;
                case 102:
                    i = -1025044769;
                    break;
                case 103:
                    i = -135079175;
                    break;
                case 104:
                    i = 144986839;
                    break;
                case 105:
                    i = -1562757346;
                    break;
                case 106:
                    i = -1608862935;
                    break;
                case 107:
                    i = 2126995239;
                    break;
                case 108:
                    i = -1018911735;
                    break;
                case 109:
                    i = 1891562086;
                    break;
                case 110:
                    i = -1986059764;
                    break;
                case 111:
                    i = 1362590756;
                    break;
                case 112:
                    i = -582610639;
                    break;
                case 113:
                    i = -1885365304;
                    break;
                case 114:
                    i = -1240707587;
                    break;
                case 115:
                    i = 860675935;
                    break;
                case 116:
                    i = 209086972;
                    break;
                case 117:
                    i = 1110153882;
                    break;
                case 118:
                    i = -656851895;
                    break;
                case 119:
                    i = -1220031275;
                    break;
                case 120:
                    i = 659913167;
                    break;
                case 121:
                    i = 13446200;
                    break;
                case 122:
                    i = 412611959;
                    break;
                case 123:
                    i = -1115183041;
                    break;
                case 124:
                    i = 1210651771;
                    break;
                case 125:
                    i = -2063531662;
                    break;
                case 126:
                    i = -2085181821;
                    break;
                case 127:
                    i = -749735184;
                    break;
                case 128:
                    i = 1635342848;
                    break;
                case 129:
                    i = 1362202520;
                    break;
                case 130:
                    i = 875315064;
                    break;
                case 131:
                    i = 4124734;
                    break;
                case 132:
                    i = -1690162819;
                    break;
                case 133:
                    i = -1998750929;
                    break;
                case 134:
                    i = 1882510796;
                    break;
                case 135:
                    i = 701281922;
                    break;
                case 136:
                    i = 1907266413;
                    break;
                case 137:
                    i = 492034020;
                    break;
                case 138:
                    i = -1448838741;
                    break;
                case 139:
                    i = 981355836;
                    break;
                case 140:
                    i = -671106466;
                    break;
                case 141:
                    i = 1086860959;
                    break;
                case 142:
                    i = 2090691262;
                    break;
                case 143:
                    i = 1222777263;
                    break;
                case 144:
                    i = 1418759705;
                    break;
                case 145:
                    i = 388727058;
                    break;
                case 146:
                    i = 333494552;
                    break;
                case 147:
                    i = -30949050;
                    break;
                case 148:
                    i = -1443092451;
                    break;
                case 149:
                    i = -1990804490;
                    break;
                case 150:
                    i = 1656672299;
                    break;
                case 151:
                    i = -159955042;
                    break;
                case 152:
                    i = -1249586601;
                    break;
                case 153:
                    i = 1994802988;
                    break;
                case 154:
                    i = -719356147;
                    break;
                case 155:
                    i = 458230678;
                    break;
                case 156:
                    i = -2143945839;
                    break;
                case 157:
                    i = -1125270838;
                    break;
                case 158:
                    i = -1284545032;
                    break;
                case 159:
                    i = 1936840936;
                    break;
                case 160:
                    i = 1729861704;
                    break;
                case 161:
                    i = 1319487849;
                    break;
                case 162:
                    i = -323294231;
                    break;
                case 163:
                    i = 1365201846;
                    break;
                case 164:
                    i = -879902017;
                    break;
                case 165:
                    i = 279314939;
                    break;
                case 166:
                    i = 320678964;
                    break;
                case 167:
                    i = 2057984116;
                    break;
                case 168:
                    i = 121077185;
                    break;
                case 169:
                    i = 442430888;
                    break;
                case 170:
                    i = -2010418581;
                    break;
                case 171:
                    i = -63955658;
                    break;
                case 172:
                    i = -999551503;
                    break;
                case 173:
                    i = 1000392049;
                    break;
                case 174:
                    i = 1986797520;
                    break;
                case 175:
                    i = 460598501;
                    break;
                case 176:
                    i = 986594075;
                    break;
                case 177:
                    i = 541414399;
                    break;
                case 178:
                    i = -1133364603;
                    break;
                case 179:
                    i = -1062826200;
                    break;
                case 180:
                    i = -830378656;
                    break;
                case 181:
                    i = -1714127677;
                    break;
                case 182:
                    i = 1009057105;
                    break;
                case 183:
                    i = -254625230;
                    break;
                case 184:
                    i = -715884326;
                    break;
                case 185:
                    i = -1720970470;
                    break;
                case 186:
                    i = -1756564026;
                    break;
                case 187:
                    i = 1903823413;
                    break;
                case 188:
                    i = -1110275141;
                    break;
                case 189:
                    i = 1385995799;
                    break;
                case 190:
                    i = -1477002002;
                    break;
                case 191:
                    i = 2142629869;
                    break;
                case 192:
                    i = -265903851;
                    break;
                case 193:
                    i = 629600483;
                    break;
                case 194:
                    i = -2116726646;
                    break;
                case 195:
                    i = 36376624;
                    break;
                case 196:
                    i = -1266528989;
                    break;
                case 197:
                    i = 177614433;
                    break;
                case 198:
                    i = 1875672308;
                    break;
                case 199:
                    i = -1210579099;
                    break;
                case 200:
                    i = 1853937776;
                    break;
                case 201:
                    i = -1074470183;
                    break;
                case 202:
                    i = -1066535336;
                    break;
                case 203:
                    i = 1667201459;
                    break;
                case 204:
                    i = 218891810;
                    break;
                case 205:
                    i = 1335039047;
                    break;
                case 206:
                    i = -1011216054;
                    break;
                case 207:
                    i = -1407799390;
                    break;
                case 208:
                    i = -1428688988;
                    break;
                case 209:
                    i = 1199481423;
                    break;
                case 210:
                    i = -1239473220;
                    break;
                case 211:
                    i = -1860241030;
                    break;
                case 212:
                    i = -924859849;
                    break;
                case 213:
                    i = 1018054389;
                    break;
                case 214:
                    i = 1992366594;
                    break;
                case 215:
                    i = -1738444001;
                    break;
                case 216:
                    i = 312833004;
                    break;
                case 217:
                    i = -1384973161;
                    break;
                case 218:
                    i = 1942273969;
                    break;
                case 219:
                    i = -257295447;
                    break;
                case 220:
                    i = 1200787984;
                    break;
                case 221:
                    i = -875903572;
                    break;
                case 222:
                    i = -1259295084;
                    break;
                case 223:
                    i = 882342461;
                    break;
                case 224:
                    i = 1173933934;
                    break;
                case 225:
                    i = 202043573;
                    break;
                case 226:
                    i = 95425099;
                    break;
                case 227:
                    i = 1491386866;
                    break;
                case 228:
                    i = -1626015679;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -385390894;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 27365241;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 619616942;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -396398678;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 926918437;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -459341176;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -980360804;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -912173115;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1544458904;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 248575437;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 297644482;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1326053922;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -696503434;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -383063853;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1026619980;
                    break;
                case 244:
                    i = 39090400;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -914360054;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1557915205;
                    break;
                case 247:
                    i = -1849404334;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1874120974;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1193991318;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 588311755;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 329451340;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 362946875;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -920503624;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 2015175311;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1689660586;
                    break;
                default:
                    i = -1370947880;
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
            Object[] objArr = new Object[7];
            b = objArr;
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

    protected void method_25426() {
        int i = (this.field_22789 - ((4 * 96) + ((4 - 1) * 10))) - 24;
        int i2 = this.field_22790 - 56;
        method_37063(new e(i, i2, 96, 18, class_2561.method_43470((String) e((char) (-513409022))), btn -> {
            this.field_22787.method_1507(new class_526(this));
        }));
        method_37063(new e(i + 96 + 10, i2, 96, 18, class_2561.method_43470((String) e((char) 1864695811)), btn2 -> {
            this.field_22787.method_1507(new class_500(this));
        }));
        method_37063(new e(i + ((96 + 10) * 2), i2, 96, 18, class_2561.method_43470((String) e((char) (-1158610940))), btn3 -> {
            this.field_22787.method_1507(new class_429(this, this.field_22787.field_1690));
        }));
        method_37063(new e(i + ((96 + 10) * 3), i2, 96, 18, class_2561.method_43470((String) e((char) (-134021115))), btn4 -> {
            this.field_22787.method_1592();
        }));
    }

    public a() {
        super(class_2561.method_43470((String) e((char) 910884870)));
        this.f163a = System.currentTimeMillis();
    }

    private static Object e(char c) {
        return ((Object[]) b)[c];
    }
}
