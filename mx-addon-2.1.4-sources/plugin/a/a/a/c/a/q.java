package a.a.a.c.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import org.apache.commons.io.IOUtils;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/q.class */
public class q extends a.a.a.c.a {
    public static final String p;
    public static final String s;
    static Object t;
    public final a.a.a.a.b.e.b q = new a.a.a.a.b.e.b((String) U((char) (-977928187)));
    public final List r = new ArrayList(List.of(this.q));

    public void K() {
        try {
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(a((String) U((char) (-649265151)))), StandardCharsets.UTF_8));
            for (a.a.a.a.b.e.b bVar : this.r) {
                printWriter.println(bVar.d() + "_group_state:" + bVar.b());
                for (a.a.a.a.b.e.a aVar : bVar.c()) {
                    printWriter.println(bVar.d() + "|" + aVar.a() + "_state:" + aVar.c());
                }
                PrintWriter printWriter2 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(new File(c((String) U((char) (-904331262))), bVar.d() + ".txt")), StandardCharsets.UTF_8));
                Iterator it = bVar.c().iterator();
                while (it.hasNext()) {
                    printWriter2.println(((a.a.a.a.b.e.a) it.next()).a());
                }
                printWriter2.close();
            }
            printWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println((String) U((char) 557711363));
        }
    }

    static {
        int i;
        byte[] bytes = "\u009e:hL \u0098\u0001ô5H'ÒñãÁ&`\u0091×cY\u0080«Zvb6LÉ\u001c{_¯2¸åb¬bô\u0002ËtæCçè-có\u0099!ÜFÞ\u0082\u007f/%_!¾ÖÝ\u0017âqÌ¾;°\bÿj|/§\u008dÄ\u0019W£Fgãbl\b[\b\u0092õ\u0080h¦EØø\u000fÞí¢}*\u008c³ÿ\u0000ëgzÅ".getBytes("ISO_8859_1");
        byte[] bytes2 = "Îká\u009d(]¼v".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1033894924;
                    break;
                case 1:
                    i = -303425396;
                    break;
                case 2:
                    i = -264410027;
                    break;
                case 3:
                    i = 182779289;
                    break;
                case 4:
                    i = 1168684620;
                    break;
                case 5:
                    i = 57862509;
                    break;
                case 6:
                    i = 412187565;
                    break;
                case 7:
                    i = -64183302;
                    break;
                case 8:
                    i = -794227041;
                    break;
                case 9:
                    i = -221087584;
                    break;
                case 10:
                    i = 1885479871;
                    break;
                case 11:
                    i = 1869511567;
                    break;
                case 12:
                    i = -1330024282;
                    break;
                case 13:
                    i = -642853128;
                    break;
                case 14:
                    i = 1264460640;
                    break;
                case 15:
                    i = 1649190576;
                    break;
                case 16:
                    i = 265674440;
                    break;
                case 17:
                    i = -2025388116;
                    break;
                case 18:
                    i = -748117463;
                    break;
                case 19:
                    i = 429620553;
                    break;
                case 20:
                    i = 167303950;
                    break;
                case 21:
                    i = 121315247;
                    break;
                case 22:
                    i = -1392254858;
                    break;
                case 23:
                    i = 1174971601;
                    break;
                case 24:
                    i = 1501312397;
                    break;
                case 25:
                    i = -1534984181;
                    break;
                case 26:
                    i = -1599944477;
                    break;
                case 27:
                    i = 871328582;
                    break;
                case 28:
                    i = -1564168461;
                    break;
                case 29:
                    i = -21375465;
                    break;
                case 30:
                    i = -569710920;
                    break;
                case 31:
                    i = -2053134149;
                    break;
                case 32:
                    i = -1402496582;
                    break;
                case 33:
                    i = -1724015099;
                    break;
                case 34:
                    i = -645629234;
                    break;
                case 35:
                    i = -1980006432;
                    break;
                case 36:
                    i = 1380441232;
                    break;
                case 37:
                    i = -1489285419;
                    break;
                case 38:
                    i = -634472077;
                    break;
                case 39:
                    i = 379834841;
                    break;
                case 40:
                    i = -1575358587;
                    break;
                case 41:
                    i = -1750371179;
                    break;
                case 42:
                    i = 1638562052;
                    break;
                case 43:
                    i = -600686390;
                    break;
                case 44:
                    i = 345293817;
                    break;
                case 45:
                    i = -255566628;
                    break;
                case 46:
                    i = 1873660795;
                    break;
                case 47:
                    i = -1619330535;
                    break;
                case 48:
                    i = 714060610;
                    break;
                case 49:
                    i = -1584393019;
                    break;
                case 50:
                    i = -600356081;
                    break;
                case 51:
                    i = 1002425896;
                    break;
                case 52:
                    i = 648799420;
                    break;
                case 53:
                    i = -487725870;
                    break;
                case 54:
                    i = 826288566;
                    break;
                case 55:
                    i = 576792818;
                    break;
                case 56:
                    i = 489272541;
                    break;
                case 57:
                    i = -1262680628;
                    break;
                case 58:
                    i = 1832397780;
                    break;
                case 59:
                    i = 2083585570;
                    break;
                case 60:
                    i = -93247886;
                    break;
                case 61:
                    i = -1317553730;
                    break;
                case 62:
                    i = 1250374818;
                    break;
                case 63:
                    i = -1705586459;
                    break;
                case 64:
                    i = 1742627435;
                    break;
                case 65:
                    i = 1734543552;
                    break;
                case 66:
                    i = 839126467;
                    break;
                case 67:
                    i = -135053544;
                    break;
                case 68:
                    i = -70142542;
                    break;
                case 69:
                    i = 1139329401;
                    break;
                case 70:
                    i = 117994031;
                    break;
                case 71:
                    i = 1302652142;
                    break;
                case 72:
                    i = -401296073;
                    break;
                case 73:
                    i = -654921423;
                    break;
                case 74:
                    i = -272189951;
                    break;
                case 75:
                    i = -1141417185;
                    break;
                case 76:
                    i = 1184655599;
                    break;
                case 77:
                    i = 1721146932;
                    break;
                case 78:
                    i = 201681190;
                    break;
                case 79:
                    i = -1528774923;
                    break;
                case 80:
                    i = 1120573835;
                    break;
                case 81:
                    i = -106869760;
                    break;
                case 82:
                    i = 1806294948;
                    break;
                case 83:
                    i = -1375666725;
                    break;
                case 84:
                    i = 449755294;
                    break;
                case 85:
                    i = -1934742320;
                    break;
                case 86:
                    i = 1036159403;
                    break;
                case 87:
                    i = -2003187065;
                    break;
                case 88:
                    i = 1676209983;
                    break;
                case 89:
                    i = -1351085196;
                    break;
                case 90:
                    i = 474900840;
                    break;
                case 91:
                    i = 1751977002;
                    break;
                case 92:
                    i = 324553600;
                    break;
                case 93:
                    i = -1541935589;
                    break;
                case 94:
                    i = 151989336;
                    break;
                case 95:
                    i = -1558507934;
                    break;
                case 96:
                    i = -1494802361;
                    break;
                case 97:
                    i = 1307818065;
                    break;
                case 98:
                    i = 1753719194;
                    break;
                case 99:
                    i = 1433983323;
                    break;
                case 100:
                    i = -510194722;
                    break;
                case 101:
                    i = -45000881;
                    break;
                case 102:
                    i = 1377870055;
                    break;
                case 103:
                    i = 1726642763;
                    break;
                case 104:
                    i = 220215660;
                    break;
                case 105:
                    i = 694301782;
                    break;
                case 106:
                    i = 1938462307;
                    break;
                case 107:
                    i = 190059811;
                    break;
                case 108:
                    i = -1777479766;
                    break;
                case 109:
                    i = -1298821309;
                    break;
                case 110:
                    i = -1710078451;
                    break;
                case 111:
                    i = 1710230384;
                    break;
                case 112:
                    i = 1350279537;
                    break;
                case 113:
                    i = -850593715;
                    break;
                case 114:
                    i = -1962705740;
                    break;
                case 115:
                    i = 159882699;
                    break;
                case 116:
                    i = 1293390747;
                    break;
                case 117:
                    i = 1257209722;
                    break;
                case 118:
                    i = 77380849;
                    break;
                case 119:
                    i = 1483653189;
                    break;
                case 120:
                    i = 323704002;
                    break;
                case 121:
                    i = -2113054041;
                    break;
                case 122:
                    i = -1480383634;
                    break;
                case 123:
                    i = -1082451956;
                    break;
                case 124:
                    i = 1821983286;
                    break;
                case 125:
                    i = -1894828967;
                    break;
                case 126:
                    i = -942270070;
                    break;
                case 127:
                    i = 775509587;
                    break;
                case 128:
                    i = -394151805;
                    break;
                case 129:
                    i = 1527341093;
                    break;
                case 130:
                    i = 368474365;
                    break;
                case 131:
                    i = 857955074;
                    break;
                case 132:
                    i = 2113145973;
                    break;
                case 133:
                    i = -1493398087;
                    break;
                case 134:
                    i = 940392284;
                    break;
                case 135:
                    i = -1479744632;
                    break;
                case 136:
                    i = 1906375178;
                    break;
                case 137:
                    i = -61679740;
                    break;
                case 138:
                    i = 1176116157;
                    break;
                case 139:
                    i = -1239176964;
                    break;
                case 140:
                    i = 364531945;
                    break;
                case 141:
                    i = -1593756066;
                    break;
                case 142:
                    i = 303182039;
                    break;
                case 143:
                    i = 1077621074;
                    break;
                case 144:
                    i = 1510343622;
                    break;
                case 145:
                    i = -1549617279;
                    break;
                case 146:
                    i = -65272502;
                    break;
                case 147:
                    i = -689194529;
                    break;
                case 148:
                    i = 686364312;
                    break;
                case 149:
                    i = 1935931677;
                    break;
                case 150:
                    i = -562200606;
                    break;
                case 151:
                    i = -1542523545;
                    break;
                case 152:
                    i = -1989086569;
                    break;
                case 153:
                    i = -974463903;
                    break;
                case 154:
                    i = -1906492332;
                    break;
                case 155:
                    i = 580687632;
                    break;
                case 156:
                    i = -1515711437;
                    break;
                case 157:
                    i = 1674534174;
                    break;
                case 158:
                    i = 1221119038;
                    break;
                case 159:
                    i = -1936469542;
                    break;
                case 160:
                    i = -2115161093;
                    break;
                case 161:
                    i = -1074263513;
                    break;
                case 162:
                    i = -1434086298;
                    break;
                case 163:
                    i = 1539197162;
                    break;
                case 164:
                    i = 600983834;
                    break;
                case 165:
                    i = -2139254229;
                    break;
                case 166:
                    i = 222974126;
                    break;
                case 167:
                    i = -1708382819;
                    break;
                case 168:
                    i = 2138774064;
                    break;
                case 169:
                    i = -1377941837;
                    break;
                case 170:
                    i = 576424429;
                    break;
                case 171:
                    i = -2129640099;
                    break;
                case 172:
                    i = 130622723;
                    break;
                case 173:
                    i = -2138853113;
                    break;
                case 174:
                    i = -1318749846;
                    break;
                case 175:
                    i = -1281445436;
                    break;
                case 176:
                    i = -1709368804;
                    break;
                case 177:
                    i = 2049539283;
                    break;
                case 178:
                    i = -1760419782;
                    break;
                case 179:
                    i = 1593756736;
                    break;
                case 180:
                    i = -2141961591;
                    break;
                case 181:
                    i = -237613412;
                    break;
                case 182:
                    i = -1853712634;
                    break;
                case 183:
                    i = -2088367497;
                    break;
                case 184:
                    i = -584417998;
                    break;
                case 185:
                    i = -1693683361;
                    break;
                case 186:
                    i = 1975442301;
                    break;
                case 187:
                    i = 1837560808;
                    break;
                case 188:
                    i = 1586474167;
                    break;
                case 189:
                    i = 350309993;
                    break;
                case 190:
                    i = -257975938;
                    break;
                case 191:
                    i = -397681759;
                    break;
                case 192:
                    i = 17415457;
                    break;
                case 193:
                    i = -1056435498;
                    break;
                case 194:
                    i = -1679179630;
                    break;
                case 195:
                    i = 1804834428;
                    break;
                case 196:
                    i = -450185413;
                    break;
                case 197:
                    i = 650977166;
                    break;
                case 198:
                    i = -1651779329;
                    break;
                case 199:
                    i = -1906706415;
                    break;
                case 200:
                    i = 917790551;
                    break;
                case 201:
                    i = -272300926;
                    break;
                case 202:
                    i = 661220128;
                    break;
                case 203:
                    i = -2145578761;
                    break;
                case 204:
                    i = 1383689481;
                    break;
                case 205:
                    i = 617295743;
                    break;
                case 206:
                    i = 1914763052;
                    break;
                case 207:
                    i = 2003517786;
                    break;
                case 208:
                    i = 1051092358;
                    break;
                case 209:
                    i = 387550273;
                    break;
                case 210:
                    i = 1761425300;
                    break;
                case 211:
                    i = -1466578844;
                    break;
                case 212:
                    i = 387613091;
                    break;
                case 213:
                    i = 1141096469;
                    break;
                case 214:
                    i = 1762314564;
                    break;
                case 215:
                    i = -450473749;
                    break;
                case 216:
                    i = -686076223;
                    break;
                case 217:
                    i = 1198900526;
                    break;
                case 218:
                    i = -1386779885;
                    break;
                case 219:
                    i = -479360494;
                    break;
                case 220:
                    i = 1630788844;
                    break;
                case 221:
                    i = 1929314582;
                    break;
                case 222:
                    i = 1190155957;
                    break;
                case 223:
                    i = -127138562;
                    break;
                case 224:
                    i = 1740286261;
                    break;
                case 225:
                    i = 170928561;
                    break;
                case 226:
                    i = -1802926367;
                    break;
                case 227:
                    i = -726290375;
                    break;
                case 228:
                    i = -494423643;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 983794744;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -602939187;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1510198117;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1290390556;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 996959974;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -66810167;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1708122288;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 2112105159;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1042543694;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1281359084;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1821363016;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1083934614;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 9863725;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 329218159;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 592646460;
                    break;
                case 244:
                    i = -693133911;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1786128886;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1635262063;
                    break;
                case 247:
                    i = -621621032;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 601579667;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 464279464;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 307600504;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1458852572;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1819060240;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1624406577;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -415211459;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -778956792;
                    break;
                default:
                    i = -1068995730;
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
            t = objArr;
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
        s = (String) U((char) 1412759556);
        p = (String) U((char) 1342767106);
    }

    public void I(String name) {
        this.q.f(name);
    }

    public void O(String name) {
        this.q.h(name);
    }

    public void N(class_1657 entity) {
        this.q.g(entity);
    }

    public void Q(String name) {
        if (name.equals((String) U((char) 216793093))) {
            return;
        }
        this.r.removeIf(x -> {
            return x.d().equals(name);
        });
    }

    public q() {
        J();
    }

    private boolean R(Map map, String key) {
        String str = (String) map.get(key);
        if (str != null) {
            return Boolean.parseBoolean(str);
        }
        return true;
    }

    public boolean L(String name) {
        if (((String) U((char) (-619708412))).equalsIgnoreCase(name)) {
            return true;
        }
        boolean z = false;
        for (a.a.a.a.b.e.b bVar : this.r) {
            if (bVar.b()) {
                for (a.a.a.a.b.e.a aVar : bVar.c()) {
                    if (Objects.equals(name, aVar.a()) && aVar.c()) {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    public a.a.a.a.b.e.b P(String name) {
        for (a.a.a.a.b.e.b bVar : this.r) {
            if (bVar.d().equals(name)) {
                return bVar;
            }
        }
        return null;
    }

    public void H(String name) {
        this.q.e(name);
    }

    public boolean M(class_1657 entity) {
        return L(entity.method_7334().getName());
    }

    public void J() {
        a.a.a.a.b.e.b bVar;
        try {
            File[] fileArrListFiles = c((String) U((char) 1997799426)).listFiles(file -> {
                return file.isFile() && file.getName().endsWith((String) U((char) 1248985088));
            });
            this.r.clear();
            this.r.add(this.q);
            HashMap map = new HashMap();
            File fileA = a((String) U((char) 2049572865));
            if (fileA.exists()) {
                FileInputStream fileInputStream = new FileInputStream(fileA);
                try {
                    for (String str : IOUtils.readLines(fileInputStream, StandardCharsets.UTF_8)) {
                        if (str != null && str.contains((String) U((char) 1476395014))) {
                            String[] strArrSplit = str.split((String) U((char) 1341849606), 2);
                            map.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                fileA.createNewFile();
            }
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if (name.endsWith((String) U((char) 1407582208))) {
                    String str2 = name.split((String) U((char) 1753612288), 2)[0];
                    if (str2.equals((String) U((char) (-1767636987)))) {
                        bVar = this.q;
                        bVar.c().clear();
                    } else {
                        bVar = new a.a.a.a.b.e.b(str2);
                        this.r.add(bVar);
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(file2);
                    try {
                        Iterator it = IOUtils.readLines(fileInputStream2, StandardCharsets.UTF_8).iterator();
                        while (it.hasNext()) {
                            a.a.a.a.b.e.a aVar = new a.a.a.a.b.e.a((String) it.next());
                            aVar.b(R(map, str2 + "|" + aVar.a() + "_state"));
                            bVar.c().add(aVar);
                        }
                        fileInputStream2.close();
                        bVar.a(R(map, str2 + "_group_state"));
                    } catch (Throwable th3) {
                        try {
                            fileInputStream2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Object U(char c) {
        return ((Object[]) t)[c];
    }
}
