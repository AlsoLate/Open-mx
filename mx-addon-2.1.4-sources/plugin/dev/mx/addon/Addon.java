package dev.mx.addon;

import a.a.a.a.a.a.C0004a;
import a.a.a.a.a.b.h;
import a.a.a.a.b.b.c;
import a.a.a.b.a.a.i.R;
import a.a.a.c.a.C;
import a.a.a.c.a.C0178a;
import a.a.a.c.a.C0179b;
import a.a.a.c.a.C0180c;
import a.a.a.c.a.C0182e;
import a.a.a.c.a.C0183f;
import a.a.a.c.a.C0186i;
import a.a.a.c.a.C0187j;
import a.a.a.c.a.G;
import a.a.a.c.a.H;
import a.a.a.c.a.J;
import a.a.a.c.a.n;
import a.a.a.c.a.o;
import a.a.a.c.a.p;
import a.a.a.c.a.q;
import a.a.a.c.a.r;
import a.a.a.c.a.u;
import a.a.a.c.a.v;
import a.a.a.c.a.w;
import a.a.a.c.a.x;
import a.a.a.c.a.y;
import a.a.a.c.a.z;
import java.io.File;
import java.lang.invoke.MethodHandles;
import java.security.MessageDigest;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.fabricmc.api.ModInitializer;
import net.minecraft.class_310;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/Addon.class */
public class Addon implements ModInitializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f192a;
    public static final String b;
    public static final String c;
    public static final Logger d;
    public static final h e;
    public static C0180c f;
    public static C0183f g;
    public static C0187j h;
    public static v i;
    public static w j;
    public static G k;
    public static z l;
    public static x m;
    public static C0186i n;
    public static n o;
    public static C p;
    public static q q;
    public static C0178a r;
    public static p s;
    public static o t;
    public static J u;
    public static C0179b v;
    public static H w;
    public static r x;
    public static u y;
    public static C0182e z;
    public static y A;
    public static boolean B;
    public static long C;
    static Object D;

    public static String a() {
        return R.Xp.zT.ab();
    }

    public static void b() {
        l.K();
        i.K();
        p.K();
        q.K();
        h.K();
        System.out.println((String) f((char) 1082261504));
    }

    private void c() {
        e.a((lookupInMethod, klass) -> {
            return (MethodHandles.Lookup) lookupInMethod.invoke(null, klass, MethodHandles.lookup());
        });
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (B) {
                b();
            }
        }));
    }

    public void onInitialize() {
        c();
        x = new r();
        j = new w();
        l = new z();
        f = new C0180c();
        k = new G();
        p = new C();
        q = new q();
        r = new C0178a();
        i = new v();
        h = new C0187j();
        m = new x();
        n = new C0186i();
        g = new C0183f();
        o = new n();
        s = new p();
        t = new o();
        u = new J();
        v = new C0179b();
        w = new H();
        A = new y();
        e.d(A);
        c.ek();
        l.U();
        y = new u();
        y.U();
        y.V();
        z = new C0182e();
        C = System.currentTimeMillis();
        B = true;
        e.b(new C0004a());
        File file = new File(class_310.method_1551().field_1697.getPath() + File.separator + "mx-top" + File.separator + "cfg");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    static {
        int i2;
        byte[] bytes = "\u0007w¶Ac2pÖF\u0089å®b\u000e>\u0090<\u0016+F;PZÅ\u0096\u0092e¨\u0095\u0018Ì#ÎY8_4\u0092]\\\u008eÚ<\u0080 eT Y#\u0011J\u009cs\u0085ßm49/Ê_m[s\tÏ¿hkNØ".getBytes("ISO_8859_1");
        byte[] bytes2 = "\"I\u007f\nz9\u0002b".getBytes("ISO_8859_1");
        int i3 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i3] & 255) {
                case 0:
                    i2 = 372860928;
                    break;
                case 1:
                    i2 = 106900048;
                    break;
                case 2:
                    i2 = -1691348715;
                    break;
                case 3:
                    i2 = -2057823151;
                    break;
                case 4:
                    i2 = -1436178500;
                    break;
                case 5:
                    i2 = 1125063479;
                    break;
                case 6:
                    i2 = 1730900461;
                    break;
                case 7:
                    i2 = 504136783;
                    break;
                case 8:
                    i2 = -1221190520;
                    break;
                case 9:
                    i2 = 1684304232;
                    break;
                case 10:
                    i2 = 1717999903;
                    break;
                case 11:
                    i2 = 1911800057;
                    break;
                case 12:
                    i2 = 463658081;
                    break;
                case 13:
                    i2 = 128315803;
                    break;
                case 14:
                    i2 = 4660220;
                    break;
                case 15:
                    i2 = 213546328;
                    break;
                case 16:
                    i2 = -124633945;
                    break;
                case 17:
                    i2 = -334766401;
                    break;
                case 18:
                    i2 = 1564791333;
                    break;
                case 19:
                    i2 = 467511010;
                    break;
                case 20:
                    i2 = 1576171928;
                    break;
                case 21:
                    i2 = 513389441;
                    break;
                case 22:
                    i2 = 210310174;
                    break;
                case 23:
                    i2 = 1678092659;
                    break;
                case 24:
                    i2 = 1380617815;
                    break;
                case 25:
                    i2 = 766142781;
                    break;
                case 26:
                    i2 = 1142206272;
                    break;
                case 27:
                    i2 = 1333462404;
                    break;
                case 28:
                    i2 = 400724695;
                    break;
                case 29:
                    i2 = 1657913721;
                    break;
                case 30:
                    i2 = -1482831827;
                    break;
                case 31:
                    i2 = 1613486471;
                    break;
                case 32:
                    i2 = -104443826;
                    break;
                case 33:
                    i2 = -1328907680;
                    break;
                case 34:
                    i2 = 635621119;
                    break;
                case 35:
                    i2 = -202387041;
                    break;
                case 36:
                    i2 = 2045438877;
                    break;
                case 37:
                    i2 = -2041413322;
                    break;
                case 38:
                    i2 = 1681919748;
                    break;
                case 39:
                    i2 = -1306274118;
                    break;
                case 40:
                    i2 = -1964325057;
                    break;
                case 41:
                    i2 = -1152160881;
                    break;
                case 42:
                    i2 = -1591101231;
                    break;
                case 43:
                    i2 = -1248466986;
                    break;
                case 44:
                    i2 = 291047718;
                    break;
                case 45:
                    i2 = -1798909211;
                    break;
                case 46:
                    i2 = 939799138;
                    break;
                case 47:
                    i2 = -666051325;
                    break;
                case 48:
                    i2 = 1558207637;
                    break;
                case 49:
                    i2 = 2058053297;
                    break;
                case 50:
                    i2 = -1880016948;
                    break;
                case 51:
                    i2 = -1489042858;
                    break;
                case 52:
                    i2 = -1502159261;
                    break;
                case 53:
                    i2 = -1688680342;
                    break;
                case 54:
                    i2 = 1271402073;
                    break;
                case 55:
                    i2 = -574245254;
                    break;
                case 56:
                    i2 = 288051637;
                    break;
                case 57:
                    i2 = -707951711;
                    break;
                case 58:
                    i2 = -539771604;
                    break;
                case 59:
                    i2 = -1161064777;
                    break;
                case 60:
                    i2 = -1129446405;
                    break;
                case 61:
                    i2 = -227297221;
                    break;
                case 62:
                    i2 = 442121283;
                    break;
                case 63:
                    i2 = -1617580983;
                    break;
                case 64:
                    i2 = 1576665242;
                    break;
                case 65:
                    i2 = 1418610921;
                    break;
                case 66:
                    i2 = -895757238;
                    break;
                case 67:
                    i2 = -1193264214;
                    break;
                case 68:
                    i2 = -1582727179;
                    break;
                case 69:
                    i2 = -548823789;
                    break;
                case 70:
                    i2 = 657084728;
                    break;
                case 71:
                    i2 = -1307490036;
                    break;
                case 72:
                    i2 = -1899320979;
                    break;
                case 73:
                    i2 = 361260336;
                    break;
                case 74:
                    i2 = 1147905620;
                    break;
                case 75:
                    i2 = -825987984;
                    break;
                case 76:
                    i2 = -692577002;
                    break;
                case 77:
                    i2 = 1681244245;
                    break;
                case 78:
                    i2 = 1058285901;
                    break;
                case 79:
                    i2 = 606399867;
                    break;
                case 80:
                    i2 = -1194666170;
                    break;
                case 81:
                    i2 = -1049898001;
                    break;
                case 82:
                    i2 = 1621135166;
                    break;
                case 83:
                    i2 = -525111609;
                    break;
                case 84:
                    i2 = 99703361;
                    break;
                case 85:
                    i2 = 542554531;
                    break;
                case 86:
                    i2 = -1516747810;
                    break;
                case 87:
                    i2 = -1452330628;
                    break;
                case 88:
                    i2 = 714231066;
                    break;
                case 89:
                    i2 = -945211400;
                    break;
                case 90:
                    i2 = -1562065561;
                    break;
                case 91:
                    i2 = -1909815118;
                    break;
                case 92:
                    i2 = -1562453726;
                    break;
                case 93:
                    i2 = 268025574;
                    break;
                case 94:
                    i2 = -921489699;
                    break;
                case 95:
                    i2 = 659887315;
                    break;
                case 96:
                    i2 = 823887785;
                    break;
                case 97:
                    i2 = -172779623;
                    break;
                case 98:
                    i2 = -1373567224;
                    break;
                case 99:
                    i2 = 1023266444;
                    break;
                case 100:
                    i2 = -861115432;
                    break;
                case 101:
                    i2 = -659471710;
                    break;
                case 102:
                    i2 = 415630873;
                    break;
                case 103:
                    i2 = 1014629622;
                    break;
                case 104:
                    i2 = -434385764;
                    break;
                case 105:
                    i2 = -1487772041;
                    break;
                case 106:
                    i2 = -2025822063;
                    break;
                case 107:
                    i2 = -1891774010;
                    break;
                case 108:
                    i2 = 102804521;
                    break;
                case 109:
                    i2 = 221307445;
                    break;
                case 110:
                    i2 = 1606549442;
                    break;
                case 111:
                    i2 = 491105643;
                    break;
                case 112:
                    i2 = 1578946364;
                    break;
                case 113:
                    i2 = 1673384787;
                    break;
                case 114:
                    i2 = -1376248062;
                    break;
                case 115:
                    i2 = 1597512193;
                    break;
                case 116:
                    i2 = -572511880;
                    break;
                case 117:
                    i2 = 2118689754;
                    break;
                case 118:
                    i2 = -1744239186;
                    break;
                case 119:
                    i2 = 190946310;
                    break;
                case 120:
                    i2 = 922344350;
                    break;
                case 121:
                    i2 = -1199606303;
                    break;
                case 122:
                    i2 = -1576702934;
                    break;
                case 123:
                    i2 = -1138987249;
                    break;
                case 124:
                    i2 = -1346562380;
                    break;
                case 125:
                    i2 = 1067025323;
                    break;
                case 126:
                    i2 = -2123013427;
                    break;
                case 127:
                    i2 = -1051152018;
                    break;
                case 128:
                    i2 = 966957384;
                    break;
                case 129:
                    i2 = -2007941028;
                    break;
                case 130:
                    i2 = 127110679;
                    break;
                case 131:
                    i2 = 1762718643;
                    break;
                case 132:
                    i2 = 1041603773;
                    break;
                case 133:
                    i2 = 2145212068;
                    break;
                case 134:
                    i2 = 1748664872;
                    break;
                case 135:
                    i2 = 1724015866;
                    break;
                case 136:
                    i2 = 2084920603;
                    break;
                case 137:
                    i2 = -780874508;
                    break;
                case 138:
                    i2 = -2118400151;
                    break;
                case 139:
                    i2 = 264179662;
                    break;
                case 140:
                    i2 = 8563499;
                    break;
                case 141:
                    i2 = -1243876573;
                    break;
                case 142:
                    i2 = 1863367667;
                    break;
                case 143:
                    i2 = 77845935;
                    break;
                case 144:
                    i2 = 876808476;
                    break;
                case 145:
                    i2 = 607971404;
                    break;
                case 146:
                    i2 = -2041483212;
                    break;
                case 147:
                    i2 = -1365038766;
                    break;
                case 148:
                    i2 = -1420203938;
                    break;
                case 149:
                    i2 = -328747317;
                    break;
                case 150:
                    i2 = 1633561059;
                    break;
                case 151:
                    i2 = -51335729;
                    break;
                case 152:
                    i2 = 831421295;
                    break;
                case 153:
                    i2 = -1614576010;
                    break;
                case 154:
                    i2 = -496230907;
                    break;
                case 155:
                    i2 = -894880322;
                    break;
                case 156:
                    i2 = -1581177817;
                    break;
                case 157:
                    i2 = 687557776;
                    break;
                case 158:
                    i2 = -1980850357;
                    break;
                case 159:
                    i2 = -1152002084;
                    break;
                case 160:
                    i2 = -816214121;
                    break;
                case 161:
                    i2 = 1342566014;
                    break;
                case 162:
                    i2 = 1667355970;
                    break;
                case 163:
                    i2 = -1830810976;
                    break;
                case 164:
                    i2 = -1168121275;
                    break;
                case 165:
                    i2 = 30593677;
                    break;
                case 166:
                    i2 = 1259118036;
                    break;
                case 167:
                    i2 = -1330119979;
                    break;
                case 168:
                    i2 = 3256001;
                    break;
                case 169:
                    i2 = 903955803;
                    break;
                case 170:
                    i2 = 472076227;
                    break;
                case 171:
                    i2 = 1951239793;
                    break;
                case 172:
                    i2 = -52465134;
                    break;
                case 173:
                    i2 = 2040152784;
                    break;
                case 174:
                    i2 = 1024287795;
                    break;
                case 175:
                    i2 = -1374694715;
                    break;
                case 176:
                    i2 = -34737804;
                    break;
                case 177:
                    i2 = 380200624;
                    break;
                case 178:
                    i2 = 187453640;
                    break;
                case 179:
                    i2 = -1825721571;
                    break;
                case 180:
                    i2 = -993191040;
                    break;
                case 181:
                    i2 = 537605648;
                    break;
                case 182:
                    i2 = 1755449927;
                    break;
                case 183:
                    i2 = -561098913;
                    break;
                case 184:
                    i2 = 269537312;
                    break;
                case 185:
                    i2 = 1850999433;
                    break;
                case 186:
                    i2 = 2038040777;
                    break;
                case 187:
                    i2 = 1042693608;
                    break;
                case 188:
                    i2 = 76926436;
                    break;
                case 189:
                    i2 = 1209266746;
                    break;
                case 190:
                    i2 = -897601539;
                    break;
                case 191:
                    i2 = -198014021;
                    break;
                case 192:
                    i2 = -847289415;
                    break;
                case 193:
                    i2 = -2072895503;
                    break;
                case 194:
                    i2 = 1194953439;
                    break;
                case 195:
                    i2 = -1220976108;
                    break;
                case 196:
                    i2 = 966849114;
                    break;
                case 197:
                    i2 = -580795196;
                    break;
                case 198:
                    i2 = -1372539787;
                    break;
                case 199:
                    i2 = -1791260507;
                    break;
                case 200:
                    i2 = 951071366;
                    break;
                case 201:
                    i2 = -1317939052;
                    break;
                case 202:
                    i2 = 2132824302;
                    break;
                case 203:
                    i2 = -1652478291;
                    break;
                case 204:
                    i2 = 13353240;
                    break;
                case 205:
                    i2 = 73970222;
                    break;
                case 206:
                    i2 = -1776220380;
                    break;
                case 207:
                    i2 = -1138768502;
                    break;
                case 208:
                    i2 = 397644553;
                    break;
                case 209:
                    i2 = 1457682284;
                    break;
                case 210:
                    i2 = -174010607;
                    break;
                case 211:
                    i2 = -637680728;
                    break;
                case 212:
                    i2 = 549922742;
                    break;
                case 213:
                    i2 = 960658386;
                    break;
                case 214:
                    i2 = 1463256586;
                    break;
                case 215:
                    i2 = -2030788424;
                    break;
                case 216:
                    i2 = -206069012;
                    break;
                case 217:
                    i2 = -357246570;
                    break;
                case 218:
                    i2 = 1835867611;
                    break;
                case 219:
                    i2 = 822108802;
                    break;
                case 220:
                    i2 = 1310343566;
                    break;
                case 221:
                    i2 = 318693901;
                    break;
                case 222:
                    i2 = -963747314;
                    break;
                case 223:
                    i2 = -428897600;
                    break;
                case 224:
                    i2 = 1038727307;
                    break;
                case 225:
                    i2 = -1162729306;
                    break;
                case 226:
                    i2 = -1225154064;
                    break;
                case 227:
                    i2 = -2130885897;
                    break;
                case 228:
                    i2 = -489986689;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i2 = 708791941;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i2 = -669211501;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i2 = -1209333792;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i2 = 836207577;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i2 = -1163731796;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i2 = -2064523769;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i2 = 1187922465;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i2 = 1106360298;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i2 = -482886966;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i2 = 1432532491;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i2 = 421102438;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i2 = 800170883;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i2 = -991946396;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i2 = 1003570290;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i2 = 917527141;
                    break;
                case 244:
                    i2 = -1515104463;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i2 = 74379389;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i2 = 1668021746;
                    break;
                case 247:
                    i2 = 793768423;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i2 = 1930549817;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i2 = 843664875;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i2 = -686681550;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i2 = -1736053201;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i2 = -1536945059;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i2 = 349707518;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i2 = -407401916;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i2 = 798114450;
                    break;
                default:
                    i2 = 1025953827;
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
            D = objArr;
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
        c = (String) f((char) (-374407167));
        b = (String) f((char) 2033385474);
        f192a = (String) f((char) (-2037055485));
        d = Logger.getLogger((String) f((char) (-1452867581)));
        e = new h();
        B = false;
    }

    private static Object f(char c2) {
        return ((Object[]) D)[c2];
    }
}
