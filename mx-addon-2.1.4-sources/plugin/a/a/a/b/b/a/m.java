package a.a.a.b.b.a;

import a.a.a.b.a.a.i.L;
import dev.mx.addon.Addon;
import java.io.File;
import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/m.class */
public class m extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f149a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
            return;
        }
        EF((String) a((char) 1839529984));
        a.a.a.c.a.z.t = a.a.a.c.a.a("cfg" + File.separator + parameters[0] + ".cfg");
        Addon.l = new a.a.a.c.a.z();
        Addon.l.U();
        a.a.a.c.a.z.t = a.a.a.c.a.a((String) a((char) 115933185));
        Addon.b();
        L.RN.GC();
    }

    public m() {
        super((String) a((char) (-1975386110)), (String) a((char) (-1923153917)));
    }

    static {
        int i;
        byte[] bytes = "þ¼öÕgÃ@Ï±¨\u001dÙ[©òU©\u008bÌÏ2;?>Öë\u0018s\u0001q]ú`ò\u000eâä¯\u001d\u008fCáo¡''\u0083\u0019ó\u0019\u0016\u0007\u0017¬Æ°\u0080\u0006Þ\u0002µ\u0018xWb\r9´h\u0007õ\u001ekèÖ@Ì|ºG".getBytes("ISO_8859_1");
        byte[] bytes2 = "ÒNåéeÑs;".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1455657243;
                    break;
                case 1:
                    i = 1220657930;
                    break;
                case 2:
                    i = -1103616496;
                    break;
                case 3:
                    i = 287328710;
                    break;
                case 4:
                    i = 717040896;
                    break;
                case 5:
                    i = 1596125783;
                    break;
                case 6:
                    i = -53282909;
                    break;
                case 7:
                    i = -758149559;
                    break;
                case 8:
                    i = 474558729;
                    break;
                case 9:
                    i = 1678936045;
                    break;
                case 10:
                    i = -854262584;
                    break;
                case 11:
                    i = -515077527;
                    break;
                case 12:
                    i = 1980246503;
                    break;
                case 13:
                    i = -1939037905;
                    break;
                case 14:
                    i = 1856648559;
                    break;
                case 15:
                    i = -1294439707;
                    break;
                case 16:
                    i = 1759437082;
                    break;
                case 17:
                    i = 851945786;
                    break;
                case 18:
                    i = -702681869;
                    break;
                case 19:
                    i = 1804525609;
                    break;
                case 20:
                    i = -96473457;
                    break;
                case 21:
                    i = -1613730242;
                    break;
                case 22:
                    i = 1976548706;
                    break;
                case 23:
                    i = 61119999;
                    break;
                case 24:
                    i = -1399616482;
                    break;
                case 25:
                    i = 1443788394;
                    break;
                case 26:
                    i = -457669070;
                    break;
                case 27:
                    i = -576602183;
                    break;
                case 28:
                    i = 1487205700;
                    break;
                case 29:
                    i = 1540545925;
                    break;
                case 30:
                    i = -1355485482;
                    break;
                case 31:
                    i = 1033156721;
                    break;
                case 32:
                    i = 332044428;
                    break;
                case 33:
                    i = 929388282;
                    break;
                case 34:
                    i = 86221846;
                    break;
                case 35:
                    i = -1056093003;
                    break;
                case 36:
                    i = 972083646;
                    break;
                case 37:
                    i = 1185423710;
                    break;
                case 38:
                    i = -788431728;
                    break;
                case 39:
                    i = -126438689;
                    break;
                case 40:
                    i = 184879802;
                    break;
                case 41:
                    i = 900008479;
                    break;
                case 42:
                    i = 1569589074;
                    break;
                case 43:
                    i = 1080228097;
                    break;
                case 44:
                    i = 716792049;
                    break;
                case 45:
                    i = 1409468001;
                    break;
                case 46:
                    i = 522671810;
                    break;
                case 47:
                    i = 331952614;
                    break;
                case 48:
                    i = -2039004939;
                    break;
                case 49:
                    i = -1182581339;
                    break;
                case 50:
                    i = -1816919825;
                    break;
                case 51:
                    i = 442171901;
                    break;
                case 52:
                    i = 567905463;
                    break;
                case 53:
                    i = -1298095614;
                    break;
                case 54:
                    i = -740386720;
                    break;
                case 55:
                    i = -148002486;
                    break;
                case 56:
                    i = 1684880416;
                    break;
                case 57:
                    i = 157834311;
                    break;
                case 58:
                    i = 1121333167;
                    break;
                case 59:
                    i = 1329438996;
                    break;
                case 60:
                    i = 906074643;
                    break;
                case 61:
                    i = -116383534;
                    break;
                case 62:
                    i = 1794871655;
                    break;
                case 63:
                    i = 336806038;
                    break;
                case 64:
                    i = 1606384006;
                    break;
                case 65:
                    i = 364039070;
                    break;
                case 66:
                    i = 773542130;
                    break;
                case 67:
                    i = -129880030;
                    break;
                case 68:
                    i = -909045862;
                    break;
                case 69:
                    i = 577229876;
                    break;
                case 70:
                    i = -347023579;
                    break;
                case 71:
                    i = 686067428;
                    break;
                case 72:
                    i = -1378200285;
                    break;
                case 73:
                    i = -1077845501;
                    break;
                case 74:
                    i = -1951459875;
                    break;
                case 75:
                    i = 1137574224;
                    break;
                case 76:
                    i = 1075583029;
                    break;
                case 77:
                    i = 1760191270;
                    break;
                case 78:
                    i = -1114673563;
                    break;
                case 79:
                    i = -985520868;
                    break;
                case 80:
                    i = -1843787044;
                    break;
                case 81:
                    i = 1331640359;
                    break;
                case 82:
                    i = 1026561288;
                    break;
                case 83:
                    i = 1153242117;
                    break;
                case 84:
                    i = 473863057;
                    break;
                case 85:
                    i = 298891686;
                    break;
                case 86:
                    i = 1549203424;
                    break;
                case 87:
                    i = 907275457;
                    break;
                case 88:
                    i = -428002238;
                    break;
                case 89:
                    i = -479541672;
                    break;
                case 90:
                    i = 171886706;
                    break;
                case 91:
                    i = 505321900;
                    break;
                case 92:
                    i = 1285463302;
                    break;
                case 93:
                    i = -1431007342;
                    break;
                case 94:
                    i = 761788877;
                    break;
                case 95:
                    i = 1333479646;
                    break;
                case 96:
                    i = -672141813;
                    break;
                case 97:
                    i = -1412279666;
                    break;
                case 98:
                    i = -96497364;
                    break;
                case 99:
                    i = 403653529;
                    break;
                case 100:
                    i = 1069592395;
                    break;
                case 101:
                    i = 240468267;
                    break;
                case 102:
                    i = 539637272;
                    break;
                case 103:
                    i = -2114970776;
                    break;
                case 104:
                    i = -625903620;
                    break;
                case 105:
                    i = -1539329334;
                    break;
                case 106:
                    i = -1163796331;
                    break;
                case 107:
                    i = 1436248767;
                    break;
                case 108:
                    i = 1318015795;
                    break;
                case 109:
                    i = -1011813075;
                    break;
                case 110:
                    i = 1106840441;
                    break;
                case 111:
                    i = 1192397178;
                    break;
                case 112:
                    i = 697723176;
                    break;
                case 113:
                    i = 1477268509;
                    break;
                case 114:
                    i = -1757522314;
                    break;
                case 115:
                    i = 919797722;
                    break;
                case 116:
                    i = -122134181;
                    break;
                case 117:
                    i = -273935019;
                    break;
                case 118:
                    i = 1424484848;
                    break;
                case 119:
                    i = 972789326;
                    break;
                case 120:
                    i = -114718239;
                    break;
                case 121:
                    i = -245456207;
                    break;
                case 122:
                    i = -358740748;
                    break;
                case 123:
                    i = -310817585;
                    break;
                case 124:
                    i = 1782698859;
                    break;
                case 125:
                    i = 515968995;
                    break;
                case 126:
                    i = -1712269468;
                    break;
                case 127:
                    i = 504794999;
                    break;
                case 128:
                    i = -437447410;
                    break;
                case 129:
                    i = 1987423982;
                    break;
                case 130:
                    i = 339531496;
                    break;
                case 131:
                    i = 1845134925;
                    break;
                case 132:
                    i = -1011342660;
                    break;
                case 133:
                    i = -1586335609;
                    break;
                case 134:
                    i = 1807681551;
                    break;
                case 135:
                    i = -1362279021;
                    break;
                case 136:
                    i = 188659028;
                    break;
                case 137:
                    i = -1583336798;
                    break;
                case 138:
                    i = -216488269;
                    break;
                case 139:
                    i = -1315883753;
                    break;
                case 140:
                    i = -1466418793;
                    break;
                case 141:
                    i = 326715702;
                    break;
                case 142:
                    i = -75006159;
                    break;
                case 143:
                    i = 1368463321;
                    break;
                case 144:
                    i = -1633685658;
                    break;
                case 145:
                    i = 827710810;
                    break;
                case 146:
                    i = -1692404746;
                    break;
                case 147:
                    i = 835018551;
                    break;
                case 148:
                    i = -1445530245;
                    break;
                case 149:
                    i = -353769362;
                    break;
                case 150:
                    i = 2107752900;
                    break;
                case 151:
                    i = -1425355204;
                    break;
                case 152:
                    i = -513461434;
                    break;
                case 153:
                    i = -413011542;
                    break;
                case 154:
                    i = 2085698632;
                    break;
                case 155:
                    i = -1599106757;
                    break;
                case 156:
                    i = 1017656451;
                    break;
                case 157:
                    i = -1714890611;
                    break;
                case 158:
                    i = 1473421289;
                    break;
                case 159:
                    i = -1485093031;
                    break;
                case 160:
                    i = -1190302078;
                    break;
                case 161:
                    i = -1355663954;
                    break;
                case 162:
                    i = 2057146324;
                    break;
                case 163:
                    i = 615100155;
                    break;
                case 164:
                    i = 266827840;
                    break;
                case 165:
                    i = -506838876;
                    break;
                case 166:
                    i = 1870333311;
                    break;
                case 167:
                    i = -1114183029;
                    break;
                case 168:
                    i = 1153710503;
                    break;
                case 169:
                    i = -1935331472;
                    break;
                case 170:
                    i = -2048907147;
                    break;
                case 171:
                    i = -917008107;
                    break;
                case 172:
                    i = -1128000100;
                    break;
                case 173:
                    i = 1999995508;
                    break;
                case 174:
                    i = -1977818781;
                    break;
                case 175:
                    i = 308673528;
                    break;
                case 176:
                    i = 1422954210;
                    break;
                case 177:
                    i = 99726673;
                    break;
                case 178:
                    i = 427629836;
                    break;
                case 179:
                    i = 1798406751;
                    break;
                case 180:
                    i = 26407927;
                    break;
                case 181:
                    i = -181978824;
                    break;
                case 182:
                    i = -823650180;
                    break;
                case 183:
                    i = -1410093408;
                    break;
                case 184:
                    i = -1091432812;
                    break;
                case 185:
                    i = -1266562124;
                    break;
                case 186:
                    i = -1418126437;
                    break;
                case 187:
                    i = 502953669;
                    break;
                case 188:
                    i = -270016567;
                    break;
                case 189:
                    i = 1923839659;
                    break;
                case 190:
                    i = -599684480;
                    break;
                case 191:
                    i = 265689000;
                    break;
                case 192:
                    i = 686743600;
                    break;
                case 193:
                    i = -1982147671;
                    break;
                case 194:
                    i = 2065445189;
                    break;
                case 195:
                    i = -238279265;
                    break;
                case 196:
                    i = -1185388387;
                    break;
                case 197:
                    i = -1117101745;
                    break;
                case 198:
                    i = -1871305710;
                    break;
                case 199:
                    i = -2116493505;
                    break;
                case 200:
                    i = 148116572;
                    break;
                case 201:
                    i = 518850567;
                    break;
                case 202:
                    i = 1601285589;
                    break;
                case 203:
                    i = 94561970;
                    break;
                case 204:
                    i = 277501523;
                    break;
                case 205:
                    i = 1541477974;
                    break;
                case 206:
                    i = -1727263996;
                    break;
                case 207:
                    i = -1772825140;
                    break;
                case 208:
                    i = 1219140906;
                    break;
                case 209:
                    i = 358895742;
                    break;
                case 210:
                    i = 775359613;
                    break;
                case 211:
                    i = 160656363;
                    break;
                case 212:
                    i = 1718592718;
                    break;
                case 213:
                    i = -27204432;
                    break;
                case 214:
                    i = 409192505;
                    break;
                case 215:
                    i = -218217773;
                    break;
                case 216:
                    i = 832756944;
                    break;
                case 217:
                    i = 735336842;
                    break;
                case 218:
                    i = 336326977;
                    break;
                case 219:
                    i = -1374405875;
                    break;
                case 220:
                    i = -1512958998;
                    break;
                case 221:
                    i = -212939859;
                    break;
                case 222:
                    i = 899388236;
                    break;
                case 223:
                    i = -399238819;
                    break;
                case 224:
                    i = 16299207;
                    break;
                case 225:
                    i = 651822776;
                    break;
                case 226:
                    i = -1091226504;
                    break;
                case 227:
                    i = 17106825;
                    break;
                case 228:
                    i = 1905282243;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -2007148069;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 921085177;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 68807639;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -820889903;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 445395233;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1937440835;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1683869572;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1412337454;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -4534085;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -624256040;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -536429621;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1067112813;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -254429069;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 87685955;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1649421672;
                    break;
                case 244:
                    i = -1046678858;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -445802360;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 16052249;
                    break;
                case 247:
                    i = 806522366;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -945995715;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1116919969;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -823686676;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 2028098240;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1179989633;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 509151524;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1469741841;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1949508500;
                    break;
                default:
                    i = 886937547;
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
            f149a = objArr;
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

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        return null;
    }

    private static Object a(char c) {
        return ((Object[]) f149a)[c];
    }
}
