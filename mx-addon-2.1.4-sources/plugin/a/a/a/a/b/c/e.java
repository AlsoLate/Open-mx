package a.a.a.a.b.c;

import a.a.a.b.a.a.c.m;
import a.a.a.b.a.a.e.n;
import a.a.a.b.a.a.g.B;
import a.a.a.b.a.a.h.C;
import a.a.a.b.a.a.h.C0127ao;
import a.a.a.b.a.a.h.aP;
import dev.mx.addon.asm.accessors.ib;
import dev.mx.addon.asm.mixins.zw;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/c/e.class */
public class e {
    public static h h;
    public static h d;
    public static h e;
    public static h g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f53a;
    public static h b;
    public static h c;
    public static h f;
    static Object i;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/c/e$mx.class */
    public interface mx extends h.g, B.a, C0127ao.o {
        public static final long aK = 4719037223404908696L;
        public static final long aM = -1131201269271962039L;
        public static final byte aN = -104;
        public static final short aJ = 4022;
        public static final long aL = 3890815438500904631L;

        long aE(double d);

        int aG(boolean z, double d, byte b, int i, char c);

        char aF(byte b, byte b2, boolean z, long j);

        static void aH(boolean z) {
            a.a.a.b.a.a.a.i.q.jJ(a.a.a.b.a.a.c.B.g.ct, m.r.nK, a.a.a.b.a.a.e.a.f.bw);
            C.H.my("Thus did Noah; according to all that God commanded him, so did he.", -2810851635424175192L, (char) 43090, (short) -5967);
            zw.F.dp(a.a.a.b.c.a.D.dd, ib.aL.gN, a.a.a.b.a.a.b.B.l.dA);
        }

        static boolean aI() {
            aP.d.mc = (byte) 3;
            return n.v.bE;
        }
    }

    public static void b(float size) {
        try {
            f53a = a(size, (String) d((char) 1984102400));
            b = a(size + 4.0f, (String) d((char) 1001259008));
            d = a(size + 4.0f, (String) d((char) 753729537));
            c = a(size + 4.0f, (String) d((char) 1807286274));
            e = a(size, (String) d((char) (-1244790783)));
            g = a(size, (String) d((char) 1429405699));
            h = a(size + 4.0f, (String) d((char) (-1306001405)));
        } catch (IOException | FontFormatException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static b c(String name, int style, float size) {
        return new b(new Font(name, style, (int) size), size);
    }

    @NotNull
    public static b a(float size, String name) throws IOException, FontFormatException {
        return new b(Font.createFont(0, (InputStream) Objects.requireNonNull(e.class.getClassLoader().getResourceAsStream("assets/minecraft/font/" + name + ".ttf"))).deriveFont(0, size), size);
    }

    static {
        int i2;
        byte[] bytes = "H\td\u0014\u0006Þ6wÒM\u001b>Ü\u0090Y¦\u0006\u007f!«Výè\u0084æàUÑ\u0098\u0001\u0013vYÃ\u008a\u0013ªøS°ÊÅ\u008c¯òS.\u001f(«WRÿq\u0011]ö\u008dð\u0081ïX½\u0081Kq½î\u0014$\u0089_".getBytes("ISO_8859_1");
        byte[] bytes2 = "³'d¬~X'ü".getBytes("ISO_8859_1");
        int i3 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i3] & 255) {
                case 0:
                    i2 = 1980114237;
                    break;
                case 1:
                    i2 = -1953847965;
                    break;
                case 2:
                    i2 = 1714187828;
                    break;
                case 3:
                    i2 = 823041468;
                    break;
                case 4:
                    i2 = -624761953;
                    break;
                case 5:
                    i2 = -2027522984;
                    break;
                case 6:
                    i2 = -1924216981;
                    break;
                case 7:
                    i2 = -295537235;
                    break;
                case 8:
                    i2 = -2055500458;
                    break;
                case 9:
                    i2 = 1371281165;
                    break;
                case 10:
                    i2 = -1574363954;
                    break;
                case 11:
                    i2 = 809026927;
                    break;
                case 12:
                    i2 = 1037293599;
                    break;
                case 13:
                    i2 = 1167410608;
                    break;
                case 14:
                    i2 = -83945303;
                    break;
                case 15:
                    i2 = 48891918;
                    break;
                case 16:
                    i2 = 389304826;
                    break;
                case 17:
                    i2 = -1760438651;
                    break;
                case 18:
                    i2 = -1266879908;
                    break;
                case 19:
                    i2 = -761793536;
                    break;
                case 20:
                    i2 = 24295177;
                    break;
                case 21:
                    i2 = -1466997552;
                    break;
                case 22:
                    i2 = 1744348491;
                    break;
                case 23:
                    i2 = 1628828074;
                    break;
                case 24:
                    i2 = 1599021677;
                    break;
                case 25:
                    i2 = 1191632248;
                    break;
                case 26:
                    i2 = -306775092;
                    break;
                case 27:
                    i2 = -1047870936;
                    break;
                case 28:
                    i2 = -928771116;
                    break;
                case 29:
                    i2 = -1286781334;
                    break;
                case 30:
                    i2 = -524736022;
                    break;
                case 31:
                    i2 = -1687501604;
                    break;
                case 32:
                    i2 = 459657372;
                    break;
                case 33:
                    i2 = 484859363;
                    break;
                case 34:
                    i2 = -425719366;
                    break;
                case 35:
                    i2 = 745376010;
                    break;
                case 36:
                    i2 = -378555226;
                    break;
                case 37:
                    i2 = 2066536327;
                    break;
                case 38:
                    i2 = -344054270;
                    break;
                case 39:
                    i2 = 1276688761;
                    break;
                case 40:
                    i2 = -538684187;
                    break;
                case 41:
                    i2 = -1719837777;
                    break;
                case 42:
                    i2 = -817745115;
                    break;
                case 43:
                    i2 = -291149633;
                    break;
                case 44:
                    i2 = -774921631;
                    break;
                case 45:
                    i2 = 542017761;
                    break;
                case 46:
                    i2 = 1962386270;
                    break;
                case 47:
                    i2 = -1616617342;
                    break;
                case 48:
                    i2 = -653760626;
                    break;
                case 49:
                    i2 = 1760665787;
                    break;
                case 50:
                    i2 = -1011653629;
                    break;
                case 51:
                    i2 = 706286013;
                    break;
                case 52:
                    i2 = 1749076190;
                    break;
                case 53:
                    i2 = -782458452;
                    break;
                case 54:
                    i2 = 1105136383;
                    break;
                case 55:
                    i2 = 453645179;
                    break;
                case 56:
                    i2 = -167007392;
                    break;
                case 57:
                    i2 = -99093952;
                    break;
                case 58:
                    i2 = 1442115351;
                    break;
                case 59:
                    i2 = 671183920;
                    break;
                case 60:
                    i2 = 77014471;
                    break;
                case 61:
                    i2 = 393668147;
                    break;
                case 62:
                    i2 = 2011431236;
                    break;
                case 63:
                    i2 = 1676036201;
                    break;
                case 64:
                    i2 = 54158002;
                    break;
                case 65:
                    i2 = 434351151;
                    break;
                case 66:
                    i2 = 1417299559;
                    break;
                case 67:
                    i2 = -449041784;
                    break;
                case 68:
                    i2 = -805860336;
                    break;
                case 69:
                    i2 = -1937992971;
                    break;
                case 70:
                    i2 = -324966624;
                    break;
                case 71:
                    i2 = 1483515438;
                    break;
                case 72:
                    i2 = 1308146231;
                    break;
                case 73:
                    i2 = 1590268869;
                    break;
                case 74:
                    i2 = 1965600612;
                    break;
                case 75:
                    i2 = 1787411439;
                    break;
                case 76:
                    i2 = -1793527387;
                    break;
                case 77:
                    i2 = 1798216486;
                    break;
                case 78:
                    i2 = 1301042708;
                    break;
                case 79:
                    i2 = -197660336;
                    break;
                case 80:
                    i2 = 200843960;
                    break;
                case 81:
                    i2 = 288360927;
                    break;
                case 82:
                    i2 = -186510482;
                    break;
                case 83:
                    i2 = -194925022;
                    break;
                case 84:
                    i2 = 1278169116;
                    break;
                case 85:
                    i2 = 501499985;
                    break;
                case 86:
                    i2 = -535873589;
                    break;
                case 87:
                    i2 = 1446823501;
                    break;
                case 88:
                    i2 = -450742767;
                    break;
                case 89:
                    i2 = 122064170;
                    break;
                case 90:
                    i2 = 1810684702;
                    break;
                case 91:
                    i2 = -112823884;
                    break;
                case 92:
                    i2 = -131982812;
                    break;
                case 93:
                    i2 = 231479958;
                    break;
                case 94:
                    i2 = -1924995678;
                    break;
                case 95:
                    i2 = -1150737026;
                    break;
                case 96:
                    i2 = -1376734782;
                    break;
                case 97:
                    i2 = -1679915112;
                    break;
                case 98:
                    i2 = 264953233;
                    break;
                case 99:
                    i2 = 1354957646;
                    break;
                case 100:
                    i2 = -1125108967;
                    break;
                case 101:
                    i2 = 2045968243;
                    break;
                case 102:
                    i2 = 687335173;
                    break;
                case 103:
                    i2 = 1757071817;
                    break;
                case 104:
                    i2 = -1773797560;
                    break;
                case 105:
                    i2 = -2128648450;
                    break;
                case 106:
                    i2 = 1532057132;
                    break;
                case 107:
                    i2 = 410812352;
                    break;
                case 108:
                    i2 = 1902348243;
                    break;
                case 109:
                    i2 = 176938047;
                    break;
                case 110:
                    i2 = 1744940171;
                    break;
                case 111:
                    i2 = 1322669657;
                    break;
                case 112:
                    i2 = -822686335;
                    break;
                case 113:
                    i2 = -1322249941;
                    break;
                case 114:
                    i2 = -1642858463;
                    break;
                case 115:
                    i2 = 2013358162;
                    break;
                case 116:
                    i2 = 1349921032;
                    break;
                case 117:
                    i2 = 707878722;
                    break;
                case 118:
                    i2 = -973739726;
                    break;
                case 119:
                    i2 = -1469492774;
                    break;
                case 120:
                    i2 = -292473277;
                    break;
                case 121:
                    i2 = 674210305;
                    break;
                case 122:
                    i2 = 1148520934;
                    break;
                case 123:
                    i2 = 255906105;
                    break;
                case 124:
                    i2 = -653589623;
                    break;
                case 125:
                    i2 = -333697743;
                    break;
                case 126:
                    i2 = -1361971944;
                    break;
                case 127:
                    i2 = -203362862;
                    break;
                case 128:
                    i2 = 740293371;
                    break;
                case 129:
                    i2 = 1679259896;
                    break;
                case 130:
                    i2 = -1041463028;
                    break;
                case 131:
                    i2 = -1361884526;
                    break;
                case 132:
                    i2 = 1557927189;
                    break;
                case 133:
                    i2 = 1804029722;
                    break;
                case 134:
                    i2 = -1657256716;
                    break;
                case 135:
                    i2 = 1883218914;
                    break;
                case 136:
                    i2 = -588494842;
                    break;
                case 137:
                    i2 = -530541076;
                    break;
                case 138:
                    i2 = -413633221;
                    break;
                case 139:
                    i2 = -192960554;
                    break;
                case 140:
                    i2 = 968903029;
                    break;
                case 141:
                    i2 = 498925633;
                    break;
                case 142:
                    i2 = -2110265613;
                    break;
                case 143:
                    i2 = -1273258986;
                    break;
                case 144:
                    i2 = -2139089763;
                    break;
                case 145:
                    i2 = -460961075;
                    break;
                case 146:
                    i2 = 392696191;
                    break;
                case 147:
                    i2 = -1985638516;
                    break;
                case 148:
                    i2 = 984273235;
                    break;
                case 149:
                    i2 = -2054832033;
                    break;
                case 150:
                    i2 = -1211096558;
                    break;
                case 151:
                    i2 = 219148375;
                    break;
                case 152:
                    i2 = 208339696;
                    break;
                case 153:
                    i2 = 96483319;
                    break;
                case 154:
                    i2 = 997475677;
                    break;
                case 155:
                    i2 = 209183683;
                    break;
                case 156:
                    i2 = 671488143;
                    break;
                case 157:
                    i2 = 334740602;
                    break;
                case 158:
                    i2 = -207481866;
                    break;
                case 159:
                    i2 = 355117949;
                    break;
                case 160:
                    i2 = 395041796;
                    break;
                case 161:
                    i2 = -1383228470;
                    break;
                case 162:
                    i2 = -1823013007;
                    break;
                case 163:
                    i2 = 540077053;
                    break;
                case 164:
                    i2 = 558646164;
                    break;
                case 165:
                    i2 = -943422406;
                    break;
                case 166:
                    i2 = 729965075;
                    break;
                case 167:
                    i2 = 1394715364;
                    break;
                case 168:
                    i2 = -85942808;
                    break;
                case 169:
                    i2 = -806621130;
                    break;
                case 170:
                    i2 = 2064898934;
                    break;
                case 171:
                    i2 = -1146463288;
                    break;
                case 172:
                    i2 = -201375577;
                    break;
                case 173:
                    i2 = 1238569101;
                    break;
                case 174:
                    i2 = 568133978;
                    break;
                case 175:
                    i2 = -916961196;
                    break;
                case 176:
                    i2 = -65074836;
                    break;
                case 177:
                    i2 = -1118643429;
                    break;
                case 178:
                    i2 = 157507204;
                    break;
                case 179:
                    i2 = -1862063708;
                    break;
                case 180:
                    i2 = 1180854713;
                    break;
                case 181:
                    i2 = -632022928;
                    break;
                case 182:
                    i2 = 1545414393;
                    break;
                case 183:
                    i2 = 251646811;
                    break;
                case 184:
                    i2 = 479712071;
                    break;
                case 185:
                    i2 = -1513133745;
                    break;
                case 186:
                    i2 = -93068747;
                    break;
                case 187:
                    i2 = 1413294365;
                    break;
                case 188:
                    i2 = 379040999;
                    break;
                case 189:
                    i2 = 1607908523;
                    break;
                case 190:
                    i2 = -1718950729;
                    break;
                case 191:
                    i2 = -304293232;
                    break;
                case 192:
                    i2 = 891705994;
                    break;
                case 193:
                    i2 = -203906731;
                    break;
                case 194:
                    i2 = -1301210097;
                    break;
                case 195:
                    i2 = -1174633255;
                    break;
                case 196:
                    i2 = -1056805019;
                    break;
                case 197:
                    i2 = 1313044044;
                    break;
                case 198:
                    i2 = 2102487222;
                    break;
                case 199:
                    i2 = -2038740697;
                    break;
                case 200:
                    i2 = -1641092296;
                    break;
                case 201:
                    i2 = 515333884;
                    break;
                case 202:
                    i2 = 1134878193;
                    break;
                case 203:
                    i2 = 1121122721;
                    break;
                case 204:
                    i2 = 2064750995;
                    break;
                case 205:
                    i2 = -380409640;
                    break;
                case 206:
                    i2 = 43965603;
                    break;
                case 207:
                    i2 = -1411690683;
                    break;
                case 208:
                    i2 = -1058168166;
                    break;
                case 209:
                    i2 = -174358546;
                    break;
                case 210:
                    i2 = 1279452201;
                    break;
                case 211:
                    i2 = 1254158322;
                    break;
                case 212:
                    i2 = -237782749;
                    break;
                case 213:
                    i2 = -1690703799;
                    break;
                case 214:
                    i2 = 2115011029;
                    break;
                case 215:
                    i2 = 2128682205;
                    break;
                case 216:
                    i2 = -1785214333;
                    break;
                case 217:
                    i2 = -1380423362;
                    break;
                case 218:
                    i2 = 808564713;
                    break;
                case 219:
                    i2 = 1607883378;
                    break;
                case 220:
                    i2 = -2047453487;
                    break;
                case 221:
                    i2 = -1250267020;
                    break;
                case 222:
                    i2 = 1675416444;
                    break;
                case 223:
                    i2 = 1360096491;
                    break;
                case 224:
                    i2 = 1074912193;
                    break;
                case 225:
                    i2 = 788713367;
                    break;
                case 226:
                    i2 = -1419604559;
                    break;
                case 227:
                    i2 = -1776457042;
                    break;
                case 228:
                    i2 = 1897067716;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i2 = -148582025;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i2 = -965885594;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i2 = 2103762088;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i2 = -1287912570;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i2 = 879351626;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i2 = -108375507;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i2 = 1782124512;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i2 = -93608856;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i2 = -1594771298;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i2 = -2057507968;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i2 = 893131957;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i2 = -2129184570;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i2 = -710572793;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i2 = -665998157;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i2 = -949924203;
                    break;
                case 244:
                    i2 = -1015469764;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i2 = -1258715433;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i2 = 1896086939;
                    break;
                case 247:
                    i2 = 918480347;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i2 = -1002117216;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i2 = -101418741;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i2 = 2033326918;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i2 = -257466471;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i2 = 518824429;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i2 = 1023374799;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i2 = 991104958;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i2 = 19907682;
                    break;
                default:
                    i2 = 1570975023;
                    break;
            }
            int i4 = i3;
            i3++;
            bytes[i4] = (byte) i2;
        } while (i3 != length);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes2)), new IvParameterSpec(new byte[8]));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        int length2 = bArrDoFinal.length;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.reset();
        int i5 = length2 - 32;
        messageDigest.update(bArrDoFinal, 0, i5);
        byte[] bArrDigest = messageDigest.digest();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        do {
            i7 |= bArrDoFinal[i5 + i6] ^ bArrDigest[i6];
            i6++;
        } while (i6 != 32);
        if (i7 == 0) {
            Object[] objArr = new Object[4];
            i = objArr;
            int i9 = 0;
            do {
                int i10 = i9;
                int i11 = i9 + 1;
                int i12 = i11 + 1;
                int i13 = (bArrDoFinal[i10] & 255) | ((bArrDoFinal[i11] & 255) << 8);
                byte[] bArr = new byte[i13];
                System.arraycopy(bArrDoFinal, i12, bArr, 0, i13);
                i9 = i12 + i13;
                int i14 = i8;
                i8++;
                objArr[i14] = new String(bArr, "UTF-8").intern();
            } while (i9 != i5);
        }
    }

    private static Object d(char c2) {
        return ((Object[]) i)[c2];
    }
}
