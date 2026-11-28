package a.a.a.b.b.a;

import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/y.class */
public class y extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f161a;

    private boolean gP(String str) {
        return !str.matches((String) a((char) 1197211648));
    }

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        return new String[]{(String) a((char) (-1524432895))};
    }

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length != 3) {
            EE();
            return;
        }
        if (gP(parameters[0])) {
            EE();
            return;
        }
        double dMethod_23317 = Bh.field_1724.method_23317() + Double.parseDouble(parameters[0]);
        if (gP(parameters[1])) {
            EE();
            return;
        }
        double dMethod_23318 = Bh.field_1724.method_23318() + Double.parseDouble(parameters[1]);
        if (gP(parameters[2])) {
            EE();
            return;
        }
        double dMethod_23321 = Bh.field_1724.method_23321() + Double.parseDouble(parameters[2]);
        Bh.field_1724.method_5814(dMethod_23317, dMethod_23318, dMethod_23321);
        DecimalFormat decimalFormat = new DecimalFormat((String) a((char) (-691077118)));
        EF("§fTeleported to §e" + decimalFormat.format(dMethod_23317) + ", " + decimalFormat.format(dMethod_23318) + ", " + decimalFormat.format(dMethod_23321));
    }

    public y() {
        super((String) a((char) 1786118147), (String) a((char) 1154613252));
    }

    static {
        int i;
        byte[] bytes = "\u008cO\u0096E\r\u008bü9ø\u00075Y¥7Z²Èó\u0015õ¸ÄCÊ~\u0091?ÑZ\u009f{\u0001\\íËewWzM¤lÖ±ë\\ùPÍN>r}¿\r\u0004ÿ\u0091[\u0092·A¾âÓ\u001c\u008a\u0084vC³\\û\u001c>Ã¡7Øû".getBytes("ISO_8859_1");
        byte[] bytes2 = "É\u0089\u0089ýgû|\u0001".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1562686863;
                    break;
                case 1:
                    i = -143879496;
                    break;
                case 2:
                    i = -101937457;
                    break;
                case 3:
                    i = 476611814;
                    break;
                case 4:
                    i = -1628153633;
                    break;
                case 5:
                    i = 1311002016;
                    break;
                case 6:
                    i = -201915806;
                    break;
                case 7:
                    i = -802431957;
                    break;
                case 8:
                    i = 1499462568;
                    break;
                case 9:
                    i = -2027505393;
                    break;
                case 10:
                    i = 601416356;
                    break;
                case 11:
                    i = 408122115;
                    break;
                case 12:
                    i = -1121880380;
                    break;
                case 13:
                    i = 601666749;
                    break;
                case 14:
                    i = 1745228790;
                    break;
                case 15:
                    i = -1765588971;
                    break;
                case 16:
                    i = 1404882672;
                    break;
                case 17:
                    i = -519900792;
                    break;
                case 18:
                    i = 1340840774;
                    break;
                case 19:
                    i = 128777443;
                    break;
                case 20:
                    i = 1017494080;
                    break;
                case 21:
                    i = 2017050311;
                    break;
                case 22:
                    i = -1085260015;
                    break;
                case 23:
                    i = 1995105417;
                    break;
                case 24:
                    i = -480310162;
                    break;
                case 25:
                    i = 760951987;
                    break;
                case 26:
                    i = 1156747444;
                    break;
                case 27:
                    i = -2117905839;
                    break;
                case 28:
                    i = -126998989;
                    break;
                case 29:
                    i = 55510938;
                    break;
                case 30:
                    i = 975018622;
                    break;
                case 31:
                    i = 1799457546;
                    break;
                case 32:
                    i = 1366958160;
                    break;
                case 33:
                    i = 466771491;
                    break;
                case 34:
                    i = 14386663;
                    break;
                case 35:
                    i = 255936764;
                    break;
                case 36:
                    i = -601437671;
                    break;
                case 37:
                    i = -501386390;
                    break;
                case 38:
                    i = 1593829321;
                    break;
                case 39:
                    i = -334506884;
                    break;
                case 40:
                    i = -1447580726;
                    break;
                case 41:
                    i = 1220013241;
                    break;
                case 42:
                    i = 1807322880;
                    break;
                case 43:
                    i = -1788946632;
                    break;
                case 44:
                    i = -1215849480;
                    break;
                case 45:
                    i = -496495534;
                    break;
                case 46:
                    i = 1442186700;
                    break;
                case 47:
                    i = 1248992749;
                    break;
                case 48:
                    i = -1373263031;
                    break;
                case 49:
                    i = -1271364136;
                    break;
                case 50:
                    i = 1642008437;
                    break;
                case 51:
                    i = 238217923;
                    break;
                case 52:
                    i = -1766824595;
                    break;
                case 53:
                    i = -1101867672;
                    break;
                case 54:
                    i = 1834807672;
                    break;
                case 55:
                    i = 1198045910;
                    break;
                case 56:
                    i = -132862435;
                    break;
                case 57:
                    i = -903522951;
                    break;
                case 58:
                    i = -1928447369;
                    break;
                case 59:
                    i = 1929410726;
                    break;
                case 60:
                    i = -328875442;
                    break;
                case 61:
                    i = -1456142619;
                    break;
                case 62:
                    i = 2127582512;
                    break;
                case 63:
                    i = -12026092;
                    break;
                case 64:
                    i = 1306007444;
                    break;
                case 65:
                    i = -933479932;
                    break;
                case 66:
                    i = -1023266428;
                    break;
                case 67:
                    i = -1097269883;
                    break;
                case 68:
                    i = -482268878;
                    break;
                case 69:
                    i = -1840667258;
                    break;
                case 70:
                    i = -866341594;
                    break;
                case 71:
                    i = 390434885;
                    break;
                case 72:
                    i = -2120584535;
                    break;
                case 73:
                    i = 1226487982;
                    break;
                case 74:
                    i = 1708305209;
                    break;
                case 75:
                    i = -684840010;
                    break;
                case 76:
                    i = -81392159;
                    break;
                case 77:
                    i = -1389917463;
                    break;
                case 78:
                    i = -660279228;
                    break;
                case 79:
                    i = 1477611659;
                    break;
                case 80:
                    i = -1044916210;
                    break;
                case 81:
                    i = 1439025511;
                    break;
                case 82:
                    i = -1863046346;
                    break;
                case 83:
                    i = 2950884;
                    break;
                case 84:
                    i = -1332870078;
                    break;
                case 85:
                    i = 590041688;
                    break;
                case 86:
                    i = -1361193117;
                    break;
                case 87:
                    i = -2050093306;
                    break;
                case 88:
                    i = 525362943;
                    break;
                case 89:
                    i = -1376749391;
                    break;
                case 90:
                    i = -1277769085;
                    break;
                case 91:
                    i = 771504213;
                    break;
                case 92:
                    i = 1266551140;
                    break;
                case 93:
                    i = 1279075540;
                    break;
                case 94:
                    i = 163621574;
                    break;
                case 95:
                    i = 1387812475;
                    break;
                case 96:
                    i = 872726462;
                    break;
                case 97:
                    i = -575978090;
                    break;
                case 98:
                    i = -1721396827;
                    break;
                case 99:
                    i = 918013164;
                    break;
                case 100:
                    i = 473351173;
                    break;
                case 101:
                    i = 1889289244;
                    break;
                case 102:
                    i = -891837515;
                    break;
                case 103:
                    i = -1083475256;
                    break;
                case 104:
                    i = 1007591820;
                    break;
                case 105:
                    i = 1432775162;
                    break;
                case 106:
                    i = -1041736158;
                    break;
                case 107:
                    i = 1682179642;
                    break;
                case 108:
                    i = 1542580535;
                    break;
                case 109:
                    i = -526747921;
                    break;
                case 110:
                    i = 1036377019;
                    break;
                case 111:
                    i = 412076290;
                    break;
                case 112:
                    i = -1373140641;
                    break;
                case 113:
                    i = -185542563;
                    break;
                case 114:
                    i = 1661623880;
                    break;
                case 115:
                    i = 1565654860;
                    break;
                case 116:
                    i = -1606506863;
                    break;
                case 117:
                    i = 577843413;
                    break;
                case 118:
                    i = -1251159990;
                    break;
                case 119:
                    i = 122058109;
                    break;
                case 120:
                    i = 1458530717;
                    break;
                case 121:
                    i = 1650335873;
                    break;
                case 122:
                    i = 1476860191;
                    break;
                case 123:
                    i = -1271991767;
                    break;
                case 124:
                    i = 1338973029;
                    break;
                case 125:
                    i = 295344692;
                    break;
                case 126:
                    i = 722563177;
                    break;
                case 127:
                    i = -691754916;
                    break;
                case 128:
                    i = 1103457630;
                    break;
                case 129:
                    i = 350032666;
                    break;
                case 130:
                    i = -901773865;
                    break;
                case 131:
                    i = -1418111409;
                    break;
                case 132:
                    i = -808916456;
                    break;
                case 133:
                    i = 240674155;
                    break;
                case 134:
                    i = -1444758977;
                    break;
                case 135:
                    i = 651743092;
                    break;
                case 136:
                    i = 1162136940;
                    break;
                case 137:
                    i = 852049696;
                    break;
                case 138:
                    i = 1622979059;
                    break;
                case 139:
                    i = -367716937;
                    break;
                case 140:
                    i = 820695575;
                    break;
                case 141:
                    i = -950900378;
                    break;
                case 142:
                    i = 2072245212;
                    break;
                case 143:
                    i = -1068217982;
                    break;
                case 144:
                    i = -573066477;
                    break;
                case 145:
                    i = 1098989086;
                    break;
                case 146:
                    i = 1398242766;
                    break;
                case 147:
                    i = -386329120;
                    break;
                case 148:
                    i = -65446338;
                    break;
                case 149:
                    i = -1166598777;
                    break;
                case 150:
                    i = 1014784756;
                    break;
                case 151:
                    i = 630412685;
                    break;
                case 152:
                    i = 487730941;
                    break;
                case 153:
                    i = 751552810;
                    break;
                case 154:
                    i = -728177505;
                    break;
                case 155:
                    i = -558883618;
                    break;
                case 156:
                    i = 1579457739;
                    break;
                case 157:
                    i = 1166529620;
                    break;
                case 158:
                    i = 967746722;
                    break;
                case 159:
                    i = -962763971;
                    break;
                case 160:
                    i = -658032106;
                    break;
                case 161:
                    i = 1523952028;
                    break;
                case 162:
                    i = -477932400;
                    break;
                case 163:
                    i = -844694245;
                    break;
                case 164:
                    i = 1524166956;
                    break;
                case 165:
                    i = 33214631;
                    break;
                case 166:
                    i = -1170634501;
                    break;
                case 167:
                    i = 1972871673;
                    break;
                case 168:
                    i = -251014866;
                    break;
                case 169:
                    i = 1494380045;
                    break;
                case 170:
                    i = -1127115992;
                    break;
                case 171:
                    i = 597825167;
                    break;
                case 172:
                    i = -542314949;
                    break;
                case 173:
                    i = 857549484;
                    break;
                case 174:
                    i = 593790268;
                    break;
                case 175:
                    i = -712776006;
                    break;
                case 176:
                    i = 2022445395;
                    break;
                case 177:
                    i = 764017522;
                    break;
                case 178:
                    i = -781599183;
                    break;
                case 179:
                    i = 166993279;
                    break;
                case 180:
                    i = -2036448671;
                    break;
                case 181:
                    i = 1084128886;
                    break;
                case 182:
                    i = 913945788;
                    break;
                case 183:
                    i = 42330775;
                    break;
                case 184:
                    i = -955355124;
                    break;
                case 185:
                    i = 2136792871;
                    break;
                case 186:
                    i = 1577503698;
                    break;
                case 187:
                    i = 525353354;
                    break;
                case 188:
                    i = -1710246742;
                    break;
                case 189:
                    i = -1829735704;
                    break;
                case 190:
                    i = 45049968;
                    break;
                case 191:
                    i = -1607940117;
                    break;
                case 192:
                    i = 30474730;
                    break;
                case 193:
                    i = -1735818526;
                    break;
                case 194:
                    i = 2119870039;
                    break;
                case 195:
                    i = -716072541;
                    break;
                case 196:
                    i = 1924805061;
                    break;
                case 197:
                    i = -1440480203;
                    break;
                case 198:
                    i = -2021439296;
                    break;
                case 199:
                    i = -815868881;
                    break;
                case 200:
                    i = 1916324045;
                    break;
                case 201:
                    i = -1170465643;
                    break;
                case 202:
                    i = -601172128;
                    break;
                case 203:
                    i = 353492496;
                    break;
                case 204:
                    i = -1727863399;
                    break;
                case 205:
                    i = -215043342;
                    break;
                case 206:
                    i = 1848181875;
                    break;
                case 207:
                    i = 1261817342;
                    break;
                case 208:
                    i = 387653906;
                    break;
                case 209:
                    i = 1546880247;
                    break;
                case 210:
                    i = -383140453;
                    break;
                case 211:
                    i = 527007789;
                    break;
                case 212:
                    i = 726166957;
                    break;
                case 213:
                    i = -1295947487;
                    break;
                case 214:
                    i = -1292987710;
                    break;
                case 215:
                    i = 276382417;
                    break;
                case 216:
                    i = 962670000;
                    break;
                case 217:
                    i = -1224424125;
                    break;
                case 218:
                    i = -393325839;
                    break;
                case 219:
                    i = -692912173;
                    break;
                case 220:
                    i = -352776629;
                    break;
                case 221:
                    i = 1478183002;
                    break;
                case 222:
                    i = -1850211925;
                    break;
                case 223:
                    i = -2118293599;
                    break;
                case 224:
                    i = 1895129818;
                    break;
                case 225:
                    i = 1749519727;
                    break;
                case 226:
                    i = -341014064;
                    break;
                case 227:
                    i = -1054106734;
                    break;
                case 228:
                    i = -92010715;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1383976582;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1963665280;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -292805730;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1932334422;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 385181185;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1259353263;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 474699017;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -965220717;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1488244491;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -525268801;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1045530151;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 941630727;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1115307368;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 333216178;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1252932429;
                    break;
                case 244:
                    i = -866124223;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 94153227;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 2107862024;
                    break;
                case 247:
                    i = 1607221831;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -2136953874;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1500459122;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1467081252;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1083636003;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -231548071;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1739301183;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -765733029;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -321114661;
                    break;
                default:
                    i = -1966816415;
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
            Object[] objArr = new Object[5];
            f161a = objArr;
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

    private static Object a(char c) {
        return ((Object[]) f161a)[c];
    }
}
