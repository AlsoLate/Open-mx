package a.a.a.c.a;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: a.a.a.c.a.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/d.class */
public final class EnumC0181d {
    private static final /* synthetic */ EnumC0181d[] ba;
    public static final EnumC0181d aX;
    public static final EnumC0181d aY;
    public static final EnumC0181d aU;
    public static final EnumC0181d aV;
    public static final EnumC0181d aW;
    public static final EnumC0181d aZ;
    static Object bb;

    private EnumC0181d(String str, int i) {
        super(str, i);
    }

    private static /* synthetic */ EnumC0181d[] z() {
        return new EnumC0181d[]{aU, aV, aW, aX, aY, aZ};
    }

    public static EnumC0181d valueOf(String name) {
        return (EnumC0181d) Enum.valueOf(EnumC0181d.class, name);
    }

    public static EnumC0181d[] values() {
        return (EnumC0181d[]) ba.clone();
    }

    static {
        int i;
        byte[] bytes = "i\u007f\u008cÓIW<ýH^A¶;}~2©\u0080ò¢(ÁË\u0096ÒO\u009cdz/¡\u0085[¯iÞã\u000b§Ñ¬\u008d\u0081I<;åz4$\u009eÉÂW\u0086Ù¦<\u0094@ûøèv\u0088íØ·y£PP\u0091àãÁ\u0082À\u0095F".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u001f7NT\u009f\ná0".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1711277899;
                    break;
                case 1:
                    i = -1240498944;
                    break;
                case 2:
                    i = 155850485;
                    break;
                case 3:
                    i = -74255373;
                    break;
                case 4:
                    i = 1758736981;
                    break;
                case 5:
                    i = 2046950974;
                    break;
                case 6:
                    i = 1057715407;
                    break;
                case 7:
                    i = 2131183568;
                    break;
                case 8:
                    i = 391558111;
                    break;
                case 9:
                    i = 1457709982;
                    break;
                case 10:
                    i = -1479732489;
                    break;
                case 11:
                    i = -1207711248;
                    break;
                case 12:
                    i = -681476728;
                    break;
                case 13:
                    i = -1170323040;
                    break;
                case 14:
                    i = 472713113;
                    break;
                case 15:
                    i = 353718450;
                    break;
                case 16:
                    i = 1764897687;
                    break;
                case 17:
                    i = 1896025855;
                    break;
                case 18:
                    i = -2032743325;
                    break;
                case 19:
                    i = 350148979;
                    break;
                case 20:
                    i = 90815001;
                    break;
                case 21:
                    i = 1436689298;
                    break;
                case 22:
                    i = 1573648364;
                    break;
                case 23:
                    i = 599298739;
                    break;
                case 24:
                    i = 1862043029;
                    break;
                case 25:
                    i = 32037177;
                    break;
                case 26:
                    i = 139606360;
                    break;
                case 27:
                    i = 1722885819;
                    break;
                case 28:
                    i = -1058708795;
                    break;
                case 29:
                    i = -1922733831;
                    break;
                case 30:
                    i = -656510184;
                    break;
                case 31:
                    i = -1449373958;
                    break;
                case 32:
                    i = -1976179696;
                    break;
                case 33:
                    i = -2007680587;
                    break;
                case 34:
                    i = 1264595900;
                    break;
                case 35:
                    i = -1692157728;
                    break;
                case 36:
                    i = -247678150;
                    break;
                case 37:
                    i = -451890615;
                    break;
                case 38:
                    i = -19924568;
                    break;
                case 39:
                    i = 1501407674;
                    break;
                case 40:
                    i = -114589333;
                    break;
                case 41:
                    i = -958362514;
                    break;
                case 42:
                    i = 1209403004;
                    break;
                case 43:
                    i = 1321141169;
                    break;
                case 44:
                    i = 1512764382;
                    break;
                case 45:
                    i = -513478403;
                    break;
                case 46:
                    i = 461805060;
                    break;
                case 47:
                    i = -1561028764;
                    break;
                case 48:
                    i = 1801812279;
                    break;
                case 49:
                    i = 1735847973;
                    break;
                case 50:
                    i = 1821103763;
                    break;
                case 51:
                    i = 1720308911;
                    break;
                case 52:
                    i = -2038594644;
                    break;
                case 53:
                    i = 1878066975;
                    break;
                case 54:
                    i = -2015040839;
                    break;
                case 55:
                    i = -1220455187;
                    break;
                case 56:
                    i = -1117378584;
                    break;
                case 57:
                    i = 710129430;
                    break;
                case 58:
                    i = -2023435849;
                    break;
                case 59:
                    i = -681193426;
                    break;
                case 60:
                    i = 1005185446;
                    break;
                case 61:
                    i = 2030536756;
                    break;
                case 62:
                    i = -174913226;
                    break;
                case 63:
                    i = -1340052091;
                    break;
                case 64:
                    i = -694894276;
                    break;
                case 65:
                    i = 1263394091;
                    break;
                case 66:
                    i = 1731932987;
                    break;
                case 67:
                    i = -548698334;
                    break;
                case 68:
                    i = 108243344;
                    break;
                case 69:
                    i = -502892601;
                    break;
                case 70:
                    i = 135799399;
                    break;
                case 71:
                    i = -51948117;
                    break;
                case 72:
                    i = 1701661561;
                    break;
                case 73:
                    i = -1870161522;
                    break;
                case 74:
                    i = 1503269699;
                    break;
                case 75:
                    i = -1765272715;
                    break;
                case 76:
                    i = -14898711;
                    break;
                case 77:
                    i = 1378032636;
                    break;
                case 78:
                    i = 646903683;
                    break;
                case 79:
                    i = -1066692240;
                    break;
                case 80:
                    i = -548417908;
                    break;
                case 81:
                    i = 97711133;
                    break;
                case 82:
                    i = -1620112485;
                    break;
                case 83:
                    i = 1801341575;
                    break;
                case 84:
                    i = -287713709;
                    break;
                case 85:
                    i = 1613490114;
                    break;
                case 86:
                    i = -796971644;
                    break;
                case 87:
                    i = -663326693;
                    break;
                case 88:
                    i = -1165431139;
                    break;
                case 89:
                    i = -1067615156;
                    break;
                case 90:
                    i = 1943900;
                    break;
                case 91:
                    i = -978485542;
                    break;
                case 92:
                    i = 1409685251;
                    break;
                case 93:
                    i = 1811048822;
                    break;
                case 94:
                    i = -945461925;
                    break;
                case 95:
                    i = -574139800;
                    break;
                case 96:
                    i = 1382925262;
                    break;
                case 97:
                    i = 645201628;
                    break;
                case 98:
                    i = -543247770;
                    break;
                case 99:
                    i = -662713128;
                    break;
                case 100:
                    i = -1647469960;
                    break;
                case 101:
                    i = 1246713099;
                    break;
                case 102:
                    i = 263464077;
                    break;
                case 103:
                    i = -1981382292;
                    break;
                case 104:
                    i = 1185221137;
                    break;
                case 105:
                    i = 527912732;
                    break;
                case 106:
                    i = -1621806478;
                    break;
                case 107:
                    i = 1478622733;
                    break;
                case 108:
                    i = 642474817;
                    break;
                case 109:
                    i = 384996854;
                    break;
                case 110:
                    i = 475499915;
                    break;
                case 111:
                    i = -1773495278;
                    break;
                case 112:
                    i = 1878500110;
                    break;
                case 113:
                    i = 1077882518;
                    break;
                case 114:
                    i = -1669111362;
                    break;
                case 115:
                    i = -1549337667;
                    break;
                case 116:
                    i = 290666820;
                    break;
                case 117:
                    i = -210670124;
                    break;
                case 118:
                    i = -2063207982;
                    break;
                case 119:
                    i = 1452444461;
                    break;
                case 120:
                    i = -1237163966;
                    break;
                case 121:
                    i = -2136985951;
                    break;
                case 122:
                    i = -762751903;
                    break;
                case 123:
                    i = -1141323573;
                    break;
                case 124:
                    i = 992074080;
                    break;
                case 125:
                    i = 927250124;
                    break;
                case 126:
                    i = 1030170025;
                    break;
                case 127:
                    i = 97913895;
                    break;
                case 128:
                    i = 744694538;
                    break;
                case 129:
                    i = 1187230134;
                    break;
                case 130:
                    i = 39289240;
                    break;
                case 131:
                    i = 1054415142;
                    break;
                case 132:
                    i = -814907685;
                    break;
                case 133:
                    i = -1733748511;
                    break;
                case 134:
                    i = -1604539608;
                    break;
                case 135:
                    i = -45168691;
                    break;
                case 136:
                    i = -667202224;
                    break;
                case 137:
                    i = -1653016785;
                    break;
                case 138:
                    i = 1136595431;
                    break;
                case 139:
                    i = 2117299713;
                    break;
                case 140:
                    i = -158288563;
                    break;
                case 141:
                    i = 580086088;
                    break;
                case 142:
                    i = -1829457583;
                    break;
                case 143:
                    i = -790889664;
                    break;
                case 144:
                    i = 1981905734;
                    break;
                case 145:
                    i = 986331692;
                    break;
                case 146:
                    i = 277479921;
                    break;
                case 147:
                    i = -1235039979;
                    break;
                case 148:
                    i = 1137280788;
                    break;
                case 149:
                    i = 1613433172;
                    break;
                case 150:
                    i = -1546527974;
                    break;
                case 151:
                    i = -1675447322;
                    break;
                case 152:
                    i = 1482462479;
                    break;
                case 153:
                    i = -1805068126;
                    break;
                case 154:
                    i = 746920063;
                    break;
                case 155:
                    i = 1481435793;
                    break;
                case 156:
                    i = 885452259;
                    break;
                case 157:
                    i = 41704900;
                    break;
                case 158:
                    i = 1389484157;
                    break;
                case 159:
                    i = -1588817438;
                    break;
                case 160:
                    i = 1015165015;
                    break;
                case 161:
                    i = -1614638032;
                    break;
                case 162:
                    i = 1223009152;
                    break;
                case 163:
                    i = 1450517115;
                    break;
                case 164:
                    i = 536779124;
                    break;
                case 165:
                    i = 1767199025;
                    break;
                case 166:
                    i = -1677929086;
                    break;
                case 167:
                    i = -1197005791;
                    break;
                case 168:
                    i = -1848493967;
                    break;
                case 169:
                    i = 64085889;
                    break;
                case 170:
                    i = -457895478;
                    break;
                case 171:
                    i = 1718137498;
                    break;
                case 172:
                    i = 1686439955;
                    break;
                case 173:
                    i = -461510321;
                    break;
                case 174:
                    i = 2013769383;
                    break;
                case 175:
                    i = -156904256;
                    break;
                case 176:
                    i = 887746204;
                    break;
                case 177:
                    i = 1929065615;
                    break;
                case 178:
                    i = -1221833858;
                    break;
                case 179:
                    i = 841399511;
                    break;
                case 180:
                    i = -1956516329;
                    break;
                case 181:
                    i = 918482094;
                    break;
                case 182:
                    i = 1139999318;
                    break;
                case 183:
                    i = 1544050183;
                    break;
                case 184:
                    i = 375929632;
                    break;
                case 185:
                    i = -1685485058;
                    break;
                case 186:
                    i = -467078701;
                    break;
                case 187:
                    i = -2023373611;
                    break;
                case 188:
                    i = 1335551839;
                    break;
                case 189:
                    i = -530017110;
                    break;
                case 190:
                    i = -393148664;
                    break;
                case 191:
                    i = 1512552511;
                    break;
                case 192:
                    i = -1688384438;
                    break;
                case 193:
                    i = -1650735453;
                    break;
                case 194:
                    i = 1445351941;
                    break;
                case 195:
                    i = -1395080909;
                    break;
                case 196:
                    i = 795771965;
                    break;
                case 197:
                    i = -78949448;
                    break;
                case 198:
                    i = 704394552;
                    break;
                case 199:
                    i = 1940650697;
                    break;
                case 200:
                    i = -945848058;
                    break;
                case 201:
                    i = 1033197138;
                    break;
                case 202:
                    i = -597408076;
                    break;
                case 203:
                    i = 668318542;
                    break;
                case 204:
                    i = 1048156978;
                    break;
                case 205:
                    i = -28005388;
                    break;
                case 206:
                    i = -1102527453;
                    break;
                case 207:
                    i = 1210855716;
                    break;
                case 208:
                    i = 1801431129;
                    break;
                case 209:
                    i = 442744790;
                    break;
                case 210:
                    i = 388354413;
                    break;
                case 211:
                    i = 1728052777;
                    break;
                case 212:
                    i = 1841360989;
                    break;
                case 213:
                    i = -1824387937;
                    break;
                case 214:
                    i = -1443171100;
                    break;
                case 215:
                    i = -411351038;
                    break;
                case 216:
                    i = -1634299228;
                    break;
                case 217:
                    i = 120280047;
                    break;
                case 218:
                    i = -818836024;
                    break;
                case 219:
                    i = -120071489;
                    break;
                case 220:
                    i = 1675177923;
                    break;
                case 221:
                    i = -988032982;
                    break;
                case 222:
                    i = -401856018;
                    break;
                case 223:
                    i = 1604534507;
                    break;
                case 224:
                    i = -836375120;
                    break;
                case 225:
                    i = 1210903394;
                    break;
                case 226:
                    i = 285079717;
                    break;
                case 227:
                    i = 793899788;
                    break;
                case 228:
                    i = 1286023989;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 845822057;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1836527222;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 382799497;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 2143712111;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -621366842;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1194556377;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1406673089;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1116570274;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1705605051;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1743706382;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1464663318;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1155700232;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 573702373;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1687267298;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -648683628;
                    break;
                case 244:
                    i = -414948281;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 271197193;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1983466757;
                    break;
                case 247:
                    i = -1391738779;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1215074351;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1168133738;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 392843693;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1278366839;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -691208483;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1558039930;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 879799686;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 58443610;
                    break;
                default:
                    i = 130456614;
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
            Object[] objArr = new Object[6];
            bb = objArr;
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
        aU = new EnumC0181d((String) A((char) (-1325989888)), 0);
        aV = new EnumC0181d((String) A((char) 12320769), 1);
        aW = new EnumC0181d((String) A((char) 396034050), 2);
        aX = new EnumC0181d((String) A((char) (-1970733053)), 3);
        aY = new EnumC0181d((String) A((char) (-2071986172)), 4);
        aZ = new EnumC0181d((String) A((char) 1052246021), 5);
        ba = z();
    }

    private static Object A(char c) {
        return ((Object[]) bb)[c];
    }
}
