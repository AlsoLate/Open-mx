package a.a.a.c.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import org.apache.commons.io.IOUtils;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/v.class */
public class v extends a.a.a.c.a {
    private final ArrayList o = new ArrayList();
    public final File v = c((String) af((char) (-1459027961)));
    static Object w;

    public boolean ad(String name) {
        File file = new File(this.v, name + ".kit");
        return file.exists() && file.delete();
    }

    public Map ab(String name) {
        HashMap map = new HashMap();
        try {
            File file = new File(this.v, name + ".kit");
            if (!file.exists()) {
                return map;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                Iterator it = IOUtils.readLines(fileInputStream, StandardCharsets.UTF_8).iterator();
                while (it.hasNext()) {
                    String[] strArrSplit = ((String) it.next()).split((String) af((char) 1465319424));
                    if (strArrSplit.length != 2) {
                        throw new IllegalArgumentException((String) af((char) 298385409));
                    }
                    try {
                        map.put(Integer.valueOf(Integer.parseInt(strArrSplit[0])), class_1792.method_7875(Integer.parseInt(strArrSplit[1])));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException((String) af((char) 2010710017));
                    }
                }
                fileInputStream.close();
                return map;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return Map.of();
        }
    }

    static {
        int i;
        byte[] bytes = "bÿátÕ<\u001dü< Ì\fµ(5Ë¶¡HP~Ù¥M$û±O¸\u008c\u0089\u00903ÞI\u000b¹bÖ\u0092$\u001erz&\u009cÕ?·`Ô.»H\u0083æÃÉ¸a×jBì\u008bã5ÀLÊÉ\u008e\u0019\t\rg\\\u001ez\u0012XÚÜTJd\r¥íÆ\u001c\u0016YÔ¶4¹ã«ÒSÉ°ò¹°ôøÎu\u009d-Í\n\tzæqÂ_ç£Ó\u001b\u009d\t\u0098\u0018".getBytes("ISO_8859_1");
        byte[] bytes2 = "Ç\u000b\u008dãÍaò\u0017".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 64102439;
                    break;
                case 1:
                    i = -1339352746;
                    break;
                case 2:
                    i = 2102383986;
                    break;
                case 3:
                    i = 612692121;
                    break;
                case 4:
                    i = -178467661;
                    break;
                case 5:
                    i = 835522434;
                    break;
                case 6:
                    i = -466689749;
                    break;
                case 7:
                    i = 466237455;
                    break;
                case 8:
                    i = -1871592810;
                    break;
                case 9:
                    i = -786470484;
                    break;
                case 10:
                    i = 2036114214;
                    break;
                case 11:
                    i = 290533740;
                    break;
                case 12:
                    i = -883103070;
                    break;
                case 13:
                    i = 1169435188;
                    break;
                case 14:
                    i = -62070776;
                    break;
                case 15:
                    i = 1715077467;
                    break;
                case 16:
                    i = 763652796;
                    break;
                case 17:
                    i = -943878195;
                    break;
                case 18:
                    i = -1123950477;
                    break;
                case 19:
                    i = 1128204893;
                    break;
                case 20:
                    i = 604126723;
                    break;
                case 21:
                    i = 1345173814;
                    break;
                case 22:
                    i = 1549324223;
                    break;
                case 23:
                    i = -511668305;
                    break;
                case 24:
                    i = 1714416998;
                    break;
                case 25:
                    i = -196210914;
                    break;
                case 26:
                    i = -467251816;
                    break;
                case 27:
                    i = 1028549138;
                    break;
                case 28:
                    i = -1736928055;
                    break;
                case 29:
                    i = -554053971;
                    break;
                case 30:
                    i = 17690539;
                    break;
                case 31:
                    i = -939705756;
                    break;
                case 32:
                    i = -1436313889;
                    break;
                case 33:
                    i = 277364481;
                    break;
                case 34:
                    i = -1788363645;
                    break;
                case 35:
                    i = -323498287;
                    break;
                case 36:
                    i = 1594663214;
                    break;
                case 37:
                    i = -1171753318;
                    break;
                case 38:
                    i = -801970228;
                    break;
                case 39:
                    i = -1105940731;
                    break;
                case 40:
                    i = 459533697;
                    break;
                case 41:
                    i = -1288066309;
                    break;
                case 42:
                    i = 222644151;
                    break;
                case 43:
                    i = -1572665556;
                    break;
                case 44:
                    i = -1243885383;
                    break;
                case 45:
                    i = 2085125116;
                    break;
                case 46:
                    i = 1759203652;
                    break;
                case 47:
                    i = -2128520018;
                    break;
                case 48:
                    i = 903287298;
                    break;
                case 49:
                    i = 1695201783;
                    break;
                case 50:
                    i = -2002476789;
                    break;
                case 51:
                    i = -1245460476;
                    break;
                case 52:
                    i = 2021500302;
                    break;
                case 53:
                    i = 1849196139;
                    break;
                case 54:
                    i = 1403341049;
                    break;
                case 55:
                    i = -1424577102;
                    break;
                case 56:
                    i = -1294753217;
                    break;
                case 57:
                    i = 783988371;
                    break;
                case 58:
                    i = 1493462844;
                    break;
                case 59:
                    i = -1532621174;
                    break;
                case 60:
                    i = 273198848;
                    break;
                case 61:
                    i = 2056543408;
                    break;
                case 62:
                    i = 1885670987;
                    break;
                case 63:
                    i = 1080103482;
                    break;
                case 64:
                    i = -407620828;
                    break;
                case 65:
                    i = 2053969417;
                    break;
                case 66:
                    i = -1527924805;
                    break;
                case 67:
                    i = -273395974;
                    break;
                case 68:
                    i = -2129329102;
                    break;
                case 69:
                    i = -772217403;
                    break;
                case 70:
                    i = -84884348;
                    break;
                case 71:
                    i = 617406426;
                    break;
                case 72:
                    i = 1655790402;
                    break;
                case 73:
                    i = -85844415;
                    break;
                case 74:
                    i = -680108989;
                    break;
                case 75:
                    i = -1753122284;
                    break;
                case 76:
                    i = -291613080;
                    break;
                case 77:
                    i = 110617427;
                    break;
                case 78:
                    i = 1157507229;
                    break;
                case 79:
                    i = -1552027406;
                    break;
                case 80:
                    i = -2138814633;
                    break;
                case 81:
                    i = 213174696;
                    break;
                case 82:
                    i = -1981372252;
                    break;
                case 83:
                    i = -635383088;
                    break;
                case 84:
                    i = -1729654516;
                    break;
                case 85:
                    i = -86610640;
                    break;
                case 86:
                    i = 1329885910;
                    break;
                case 87:
                    i = -314430735;
                    break;
                case 88:
                    i = 1033102808;
                    break;
                case 89:
                    i = -1359474752;
                    break;
                case 90:
                    i = 1121184929;
                    break;
                case 91:
                    i = -1072330914;
                    break;
                case 92:
                    i = -129889483;
                    break;
                case 93:
                    i = -68184844;
                    break;
                case 94:
                    i = -1068224543;
                    break;
                case 95:
                    i = -808927003;
                    break;
                case 96:
                    i = -1821467181;
                    break;
                case 97:
                    i = -1043501335;
                    break;
                case 98:
                    i = -1102960058;
                    break;
                case 99:
                    i = 430190360;
                    break;
                case 100:
                    i = 1406814692;
                    break;
                case 101:
                    i = -959097691;
                    break;
                case 102:
                    i = 1406614812;
                    break;
                case 103:
                    i = -276278742;
                    break;
                case 104:
                    i = 1234344392;
                    break;
                case 105:
                    i = -1295070490;
                    break;
                case 106:
                    i = -1835084460;
                    break;
                case 107:
                    i = -923793795;
                    break;
                case 108:
                    i = -403945139;
                    break;
                case 109:
                    i = 46783733;
                    break;
                case 110:
                    i = -1054159590;
                    break;
                case 111:
                    i = 2103301237;
                    break;
                case 112:
                    i = 1053204149;
                    break;
                case 113:
                    i = 543529898;
                    break;
                case 114:
                    i = -291071766;
                    break;
                case 115:
                    i = -1735524441;
                    break;
                case 116:
                    i = 1929471647;
                    break;
                case 117:
                    i = -227858704;
                    break;
                case 118:
                    i = 1149597276;
                    break;
                case 119:
                    i = -1204925675;
                    break;
                case 120:
                    i = -695897233;
                    break;
                case 121:
                    i = 1181314269;
                    break;
                case 122:
                    i = -595052480;
                    break;
                case 123:
                    i = 1769450374;
                    break;
                case 124:
                    i = -874919653;
                    break;
                case 125:
                    i = -1188373320;
                    break;
                case 126:
                    i = 1780177683;
                    break;
                case 127:
                    i = -1978313421;
                    break;
                case 128:
                    i = 1681774970;
                    break;
                case 129:
                    i = 933211402;
                    break;
                case 130:
                    i = -287933690;
                    break;
                case 131:
                    i = 914875679;
                    break;
                case 132:
                    i = -203200249;
                    break;
                case 133:
                    i = -1737716285;
                    break;
                case 134:
                    i = 1995595817;
                    break;
                case 135:
                    i = 938116806;
                    break;
                case 136:
                    i = 610867261;
                    break;
                case 137:
                    i = 16173383;
                    break;
                case 138:
                    i = 2082155304;
                    break;
                case 139:
                    i = 1189829838;
                    break;
                case 140:
                    i = -194995572;
                    break;
                case 141:
                    i = -188466911;
                    break;
                case 142:
                    i = -816288610;
                    break;
                case 143:
                    i = 1764201385;
                    break;
                case 144:
                    i = -1850076197;
                    break;
                case 145:
                    i = -728327099;
                    break;
                case 146:
                    i = -1776477064;
                    break;
                case 147:
                    i = -332472687;
                    break;
                case 148:
                    i = -1231015721;
                    break;
                case 149:
                    i = -921755591;
                    break;
                case 150:
                    i = 120439522;
                    break;
                case 151:
                    i = -981907492;
                    break;
                case 152:
                    i = -1427705747;
                    break;
                case 153:
                    i = 1142960606;
                    break;
                case 154:
                    i = -1171567049;
                    break;
                case 155:
                    i = 1406501727;
                    break;
                case 156:
                    i = -236376857;
                    break;
                case 157:
                    i = 1784737356;
                    break;
                case 158:
                    i = -596287091;
                    break;
                case 159:
                    i = 75846985;
                    break;
                case 160:
                    i = 198137323;
                    break;
                case 161:
                    i = 1656146550;
                    break;
                case 162:
                    i = -805366401;
                    break;
                case 163:
                    i = 1201706678;
                    break;
                case 164:
                    i = 1006371009;
                    break;
                case 165:
                    i = 620704246;
                    break;
                case 166:
                    i = 954038801;
                    break;
                case 167:
                    i = -1817252465;
                    break;
                case 168:
                    i = -1828639441;
                    break;
                case 169:
                    i = 1621903550;
                    break;
                case 170:
                    i = 1829197990;
                    break;
                case 171:
                    i = 854810360;
                    break;
                case 172:
                    i = 1129013191;
                    break;
                case 173:
                    i = 1206197472;
                    break;
                case 174:
                    i = 2066871665;
                    break;
                case 175:
                    i = -454809003;
                    break;
                case 176:
                    i = -1428291179;
                    break;
                case 177:
                    i = -739585763;
                    break;
                case 178:
                    i = 2049892235;
                    break;
                case 179:
                    i = 1727836209;
                    break;
                case 180:
                    i = 1011784793;
                    break;
                case 181:
                    i = -1450597866;
                    break;
                case 182:
                    i = -1242888209;
                    break;
                case 183:
                    i = 280906103;
                    break;
                case 184:
                    i = 870506969;
                    break;
                case 185:
                    i = 1769329746;
                    break;
                case 186:
                    i = 1248832419;
                    break;
                case 187:
                    i = 1653624444;
                    break;
                case 188:
                    i = -1785751195;
                    break;
                case 189:
                    i = -1914578582;
                    break;
                case 190:
                    i = 1145688948;
                    break;
                case 191:
                    i = -1249986358;
                    break;
                case 192:
                    i = 2077548110;
                    break;
                case 193:
                    i = 765219968;
                    break;
                case 194:
                    i = -389716445;
                    break;
                case 195:
                    i = -707125893;
                    break;
                case 196:
                    i = 408309392;
                    break;
                case 197:
                    i = 450474751;
                    break;
                case 198:
                    i = 330637128;
                    break;
                case 199:
                    i = -474813285;
                    break;
                case 200:
                    i = -1546383695;
                    break;
                case 201:
                    i = -239695107;
                    break;
                case 202:
                    i = -464462185;
                    break;
                case 203:
                    i = 894772770;
                    break;
                case 204:
                    i = -1240215426;
                    break;
                case 205:
                    i = 901578512;
                    break;
                case 206:
                    i = 1128799701;
                    break;
                case 207:
                    i = 2022247907;
                    break;
                case 208:
                    i = 1435970107;
                    break;
                case 209:
                    i = -1752641293;
                    break;
                case 210:
                    i = 700355522;
                    break;
                case 211:
                    i = -223319612;
                    break;
                case 212:
                    i = 1693383860;
                    break;
                case 213:
                    i = -1186280338;
                    break;
                case 214:
                    i = 1204108122;
                    break;
                case 215:
                    i = 2099213293;
                    break;
                case 216:
                    i = -1370377672;
                    break;
                case 217:
                    i = 866509079;
                    break;
                case 218:
                    i = -1992142190;
                    break;
                case 219:
                    i = -578060703;
                    break;
                case 220:
                    i = -1743479473;
                    break;
                case 221:
                    i = 1902968709;
                    break;
                case 222:
                    i = -1772156995;
                    break;
                case 223:
                    i = 22605007;
                    break;
                case 224:
                    i = -737760888;
                    break;
                case 225:
                    i = 157969128;
                    break;
                case 226:
                    i = 1622794584;
                    break;
                case 227:
                    i = -1053488560;
                    break;
                case 228:
                    i = 313341454;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 785274992;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -183949412;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1879039075;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1068901826;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1550574778;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -2117550176;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 265617545;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 244992871;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1849118963;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -213689248;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1992154579;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1773254126;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -193674459;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -738267950;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1319941118;
                    break;
                case 244:
                    i = -228768053;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -513438366;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1164929401;
                    break;
                case 247:
                    i = 131061273;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1686392215;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -93848852;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1667024761;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 39238225;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 466216660;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1617631008;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1510741834;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1948701332;
                    break;
                default:
                    i = 2032487941;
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
            Object[] objArr = new Object[8];
            w = objArr;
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

    public void H(String name) {
        this.o.remove(name.replace((String) af((char) 1262878723), (String) af((char) 597098500)).replace((String) af((char) (-72941563)), (String) af((char) (-1321074684))));
    }

    public void J() {
        try {
            File fileA = a((String) af((char) (-759693306)));
            if (fileA.exists()) {
                FileInputStream fileInputStream = new FileInputStream(fileA);
                try {
                    Iterator it = IOUtils.readLines(fileInputStream, StandardCharsets.UTF_8).iterator();
                    while (it.hasNext()) {
                        I((String) it.next());
                    }
                    fileInputStream.close();
                    return;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            I(class_1802.field_22022.method_7876());
            I(class_1802.field_22024.method_7876());
            I(class_1802.field_22027.method_7876());
            I(class_1802.field_22028.method_7876());
            I(class_1802.field_22029.method_7876());
            I(class_1802.field_22030.method_7876());
            I(class_1802.field_8281.method_7876());
            I(class_1802.field_8466.method_7876());
            I(class_1802.field_8634.method_7876());
            I(class_1802.field_8367.method_7876());
            I(class_1802.field_8287.method_7876());
            I(class_1802.field_8786.method_7876());
            I(class_1802.field_8574.method_7876());
            I(class_1802.field_8436.method_7876());
            I(class_1802.field_8288.method_7876());
            I(class_1802.field_8301.method_7876());
            I(class_1802.field_8833.method_7876());
            I(class_1802.field_8884.method_7876());
            I(class_1802.field_8249.method_7876());
            I(class_1802.field_8105.method_7876());
            I(class_1802.field_8793.method_7876());
            I(class_1802.field_8801.method_7876());
            I(class_1802.field_23141.method_7876());
            I(class_1802.field_8782.method_7876());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void I(String name) {
        ArrayList arrayList = this.o;
        String strReplace = name.replace((String) af((char) 1562378243), (String) af((char) 1448673284)).replace((String) af((char) 1128464389), (String) af((char) 1842216964));
        if (arrayList.contains(strReplace)) {
            return;
        }
        this.o.add(strReplace);
    }

    public void Z(String name) throws FileNotFoundException {
        HashMap map = new HashMap();
        for (int i = 0; i < 36; i++) {
            map.put(Integer.valueOf(i), a.a.a.a.b.d.c.Aa(i).method_7909());
        }
        for (int i2 = 500; i2 < 504; i2++) {
            map.put(Integer.valueOf(i2), a.a.a.b.a.a.d.v.Kz.AH(i2 - 500).method_7909());
        }
        aa(name, map);
    }

    public v() {
        J();
    }

    public List ac() {
        ArrayList arrayList = new ArrayList();
        if (!this.v.exists() || !this.v.isDirectory()) {
            return arrayList;
        }
        File[] fileArrListFiles = this.v.listFiles((dir, name) -> {
            return name.endsWith((String) af((char) (-791216126)));
        });
        if (fileArrListFiles == null) {
            return arrayList;
        }
        for (File file : fileArrListFiles) {
            try {
                arrayList.add(Integer.valueOf(Integer.parseInt(file.getName().replace((String) af((char) (-1800929278)), (String) af((char) (-1579089916))))));
            } catch (NumberFormatException e) {
            }
        }
        return arrayList;
    }

    public ArrayList E() {
        return this.o;
    }

    public void K() {
        try {
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(a((String) af((char) (-719257594)))), StandardCharsets.UTF_8));
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                printWriter.println((String) it.next());
            }
            printWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void F() {
        this.o.clear();
    }

    public boolean Y(String name) {
        return this.o.contains(name) || this.o.contains(name.replace((String) af((char) 640090115), (String) af((char) (-1286209532))).replace((String) af((char) 1414791173), (String) af((char) (-912850940))));
    }

    public void aa(String name, Map layout) throws FileNotFoundException {
        File file = new File(this.v, name + ".kit");
        file.getParentFile().mkdirs();
        PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8));
        for (Map.Entry entry : layout.entrySet()) {
            printWriter.println(String.valueOf(entry.getKey()) + ":" + class_1792.method_7880((class_1792) entry.getValue()));
        }
        printWriter.close();
    }

    private static Object af(char c) {
        return ((Object[]) w)[c];
    }
}
