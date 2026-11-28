package a.a.a.b.b.a;

import a.a.a.a.a.a.C0006c;
import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_7439;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/l.class */
public class l extends a.a.a.b.b.a {
    private long vy;
    static Object vz;

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        return null;
    }

    @a.a.a.a.a.b.b
    public void t(C0006c e) {
        class_7439 class_7439VarO = e.o();
        if (class_7439VarO instanceof class_7439) {
            class_7439 class_7439Var = class_7439VarO;
            if (class_7439Var.comp_763().getString().contains((String) a((char) 386662400)) || class_7439Var.comp_763().getString().contains((String) a((char) 983629825)) || class_7439Var.comp_763().getString().contains((String) a((char) (-77266942))) || class_7439Var.comp_763().getString().contains((String) a((char) (-177995773))) || class_7439Var.comp_763().getString().contains((String) a((char) 1634402308)) || class_7439Var.comp_763().getString().contains((String) a((char) 988151813)) || class_7439Var.comp_763().getString().contains((String) a((char) (-1248067578))) || class_7439Var.comp_763().getString().contains((String) a((char) 487063559))) {
                EF("ping: " + (System.currentTimeMillis() - this.vy) + "ms");
                Addon.e.j(this);
            }
        }
    }

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        this.vy = System.currentTimeMillis();
        Bh.method_1562().method_45730((String) a((char) 611123208));
        Addon.e.d(this);
    }

    public l() {
        super((String) a((char) 313851913), (String) a((char) 429654026));
    }

    static {
        int i;
        byte[] bytes = " F²¿J}Ùpa\r\u0081\u009c\b\u000fM\u009fC\u008cA[j'Ï º?5L1/\u0095\u0091°ÓÁp£õå\u009do¤,åñFå\u0093.ÎHDe>\u0090Ú3\u0019\u001bæØ¤ðäÙ¯\u0000ïïïàÉÔ^\u0003\u0098`\u0005Å_ê\u009aóýU?V\u009cì-Ä-\"\n¼Côÿ\u001f+®K¶îq\u0082ÿÞ\u008bhÙJSÐVûÁuÛ@öoX\u0017f\u0086B\u000e\u0098`bíäNH\nØ]\u0092üÉ9ÛÎ".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u001aÛfÆ\u0015Û[Í".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -988359710;
                    break;
                case 1:
                    i = 1975074708;
                    break;
                case 2:
                    i = 1368357634;
                    break;
                case 3:
                    i = -1308403569;
                    break;
                case 4:
                    i = -1406331900;
                    break;
                case 5:
                    i = -465087507;
                    break;
                case 6:
                    i = -1147713189;
                    break;
                case 7:
                    i = -1446806194;
                    break;
                case 8:
                    i = 987720545;
                    break;
                case 9:
                    i = -1773609830;
                    break;
                case 10:
                    i = 952915271;
                    break;
                case 11:
                    i = -131309194;
                    break;
                case 12:
                    i = -1535867377;
                    break;
                case 13:
                    i = -1309600509;
                    break;
                case 14:
                    i = -12791960;
                    break;
                case 15:
                    i = -1719041234;
                    break;
                case 16:
                    i = -1401886785;
                    break;
                case 17:
                    i = -656359273;
                    break;
                case 18:
                    i = 1342356661;
                    break;
                case 19:
                    i = 1373085209;
                    break;
                case 20:
                    i = 2005143726;
                    break;
                case 21:
                    i = 1110274175;
                    break;
                case 22:
                    i = -1984978756;
                    break;
                case 23:
                    i = 840896124;
                    break;
                case 24:
                    i = 1746643987;
                    break;
                case 25:
                    i = -813460124;
                    break;
                case 26:
                    i = -709099151;
                    break;
                case 27:
                    i = -1621891220;
                    break;
                case 28:
                    i = -849979519;
                    break;
                case 29:
                    i = -1278863393;
                    break;
                case 30:
                    i = -1283005932;
                    break;
                case 31:
                    i = -443756386;
                    break;
                case 32:
                    i = -1434061599;
                    break;
                case 33:
                    i = -999840160;
                    break;
                case 34:
                    i = -1989025842;
                    break;
                case 35:
                    i = -1979924334;
                    break;
                case 36:
                    i = 906731541;
                    break;
                case 37:
                    i = -572064861;
                    break;
                case 38:
                    i = -1033202401;
                    break;
                case 39:
                    i = -869587978;
                    break;
                case 40:
                    i = -833239825;
                    break;
                case 41:
                    i = -795299106;
                    break;
                case 42:
                    i = 200959129;
                    break;
                case 43:
                    i = -1901524179;
                    break;
                case 44:
                    i = -1653945552;
                    break;
                case 45:
                    i = -629242504;
                    break;
                case 46:
                    i = -2097033787;
                    break;
                case 47:
                    i = -1741067527;
                    break;
                case 48:
                    i = 1827763748;
                    break;
                case 49:
                    i = -1634400559;
                    break;
                case 50:
                    i = 64286931;
                    break;
                case 51:
                    i = 1666026026;
                    break;
                case 52:
                    i = -531503328;
                    break;
                case 53:
                    i = -16900998;
                    break;
                case 54:
                    i = 700641306;
                    break;
                case 55:
                    i = -1844039007;
                    break;
                case 56:
                    i = 1721290345;
                    break;
                case 57:
                    i = -16781620;
                    break;
                case 58:
                    i = -1704313353;
                    break;
                case 59:
                    i = 1551708361;
                    break;
                case 60:
                    i = 1551389271;
                    break;
                case 61:
                    i = 1899297421;
                    break;
                case 62:
                    i = 249040315;
                    break;
                case 63:
                    i = -1570621558;
                    break;
                case 64:
                    i = -1906792579;
                    break;
                case 65:
                    i = 1589868248;
                    break;
                case 66:
                    i = -1215200711;
                    break;
                case 67:
                    i = -1565439623;
                    break;
                case 68:
                    i = 1025796256;
                    break;
                case 69:
                    i = -1019259958;
                    break;
                case 70:
                    i = 1837712433;
                    break;
                case 71:
                    i = 244852157;
                    break;
                case 72:
                    i = 77277336;
                    break;
                case 73:
                    i = -12881856;
                    break;
                case 74:
                    i = -118711963;
                    break;
                case 75:
                    i = 1518560263;
                    break;
                case 76:
                    i = 968279897;
                    break;
                case 77:
                    i = -1497117222;
                    break;
                case 78:
                    i = 736047912;
                    break;
                case 79:
                    i = -740082886;
                    break;
                case 80:
                    i = 559320740;
                    break;
                case 81:
                    i = -1975263652;
                    break;
                case 82:
                    i = -1024638513;
                    break;
                case 83:
                    i = 1581457388;
                    break;
                case 84:
                    i = 1965890150;
                    break;
                case 85:
                    i = -721861136;
                    break;
                case 86:
                    i = -747666635;
                    break;
                case 87:
                    i = 2067706098;
                    break;
                case 88:
                    i = 756844163;
                    break;
                case 89:
                    i = 1027905180;
                    break;
                case 90:
                    i = -241867250;
                    break;
                case 91:
                    i = -896421647;
                    break;
                case 92:
                    i = 805207779;
                    break;
                case 93:
                    i = -1104223047;
                    break;
                case 94:
                    i = 1350923206;
                    break;
                case 95:
                    i = -651694594;
                    break;
                case 96:
                    i = 244060719;
                    break;
                case 97:
                    i = 1871988620;
                    break;
                case 98:
                    i = -1622899993;
                    break;
                case 99:
                    i = 1793937470;
                    break;
                case 100:
                    i = 133395367;
                    break;
                case 101:
                    i = 1892715411;
                    break;
                case 102:
                    i = -1055356696;
                    break;
                case 103:
                    i = 1785568069;
                    break;
                case 104:
                    i = 2145911885;
                    break;
                case 105:
                    i = -1446197773;
                    break;
                case 106:
                    i = 807666662;
                    break;
                case 107:
                    i = 106326075;
                    break;
                case 108:
                    i = -1814341544;
                    break;
                case 109:
                    i = 1830912715;
                    break;
                case 110:
                    i = -1723648318;
                    break;
                case 111:
                    i = -421167544;
                    break;
                case 112:
                    i = 1456736183;
                    break;
                case 113:
                    i = -588600400;
                    break;
                case 114:
                    i = 1359270033;
                    break;
                case 115:
                    i = -1485269326;
                    break;
                case 116:
                    i = 1128365894;
                    break;
                case 117:
                    i = -936934263;
                    break;
                case 118:
                    i = -1490309752;
                    break;
                case 119:
                    i = 840112425;
                    break;
                case 120:
                    i = -428198762;
                    break;
                case 121:
                    i = -1991098028;
                    break;
                case 122:
                    i = -524301056;
                    break;
                case 123:
                    i = 1057061905;
                    break;
                case 124:
                    i = -1937519053;
                    break;
                case 125:
                    i = 360715282;
                    break;
                case 126:
                    i = 210807084;
                    break;
                case 127:
                    i = 151597482;
                    break;
                case 128:
                    i = -1969536865;
                    break;
                case 129:
                    i = -820787869;
                    break;
                case 130:
                    i = -882147230;
                    break;
                case 131:
                    i = 1779395271;
                    break;
                case 132:
                    i = -1645417528;
                    break;
                case 133:
                    i = 219817054;
                    break;
                case 134:
                    i = 409753739;
                    break;
                case 135:
                    i = -1408232931;
                    break;
                case 136:
                    i = -129290684;
                    break;
                case 137:
                    i = 1913188980;
                    break;
                case 138:
                    i = -1225214869;
                    break;
                case 139:
                    i = -1176385558;
                    break;
                case 140:
                    i = -122420348;
                    break;
                case 141:
                    i = -955381290;
                    break;
                case 142:
                    i = 123686357;
                    break;
                case 143:
                    i = 1239067307;
                    break;
                case 144:
                    i = 123510111;
                    break;
                case 145:
                    i = -710548850;
                    break;
                case 146:
                    i = 17317714;
                    break;
                case 147:
                    i = -1791665334;
                    break;
                case 148:
                    i = -1761339760;
                    break;
                case 149:
                    i = -1257388725;
                    break;
                case 150:
                    i = 366315634;
                    break;
                case 151:
                    i = 559183232;
                    break;
                case 152:
                    i = 1169989596;
                    break;
                case 153:
                    i = -711509215;
                    break;
                case 154:
                    i = -167000227;
                    break;
                case 155:
                    i = -1359586018;
                    break;
                case 156:
                    i = -2140350660;
                    break;
                case 157:
                    i = 908565104;
                    break;
                case 158:
                    i = -82343819;
                    break;
                case 159:
                    i = 642922855;
                    break;
                case 160:
                    i = -868147380;
                    break;
                case 161:
                    i = 696758402;
                    break;
                case 162:
                    i = 1510187770;
                    break;
                case 163:
                    i = 422730278;
                    break;
                case 164:
                    i = -94429157;
                    break;
                case 165:
                    i = -1093339825;
                    break;
                case 166:
                    i = -658936390;
                    break;
                case 167:
                    i = 1957661257;
                    break;
                case 168:
                    i = 2058083496;
                    break;
                case 169:
                    i = -1280914720;
                    break;
                case 170:
                    i = 1399571652;
                    break;
                case 171:
                    i = 779346677;
                    break;
                case 172:
                    i = -728305601;
                    break;
                case 173:
                    i = 344956711;
                    break;
                case 174:
                    i = -434490596;
                    break;
                case 175:
                    i = 77803063;
                    break;
                case 176:
                    i = -152833709;
                    break;
                case 177:
                    i = -1295315277;
                    break;
                case 178:
                    i = -1993754837;
                    break;
                case 179:
                    i = -420344427;
                    break;
                case 180:
                    i = -1416299056;
                    break;
                case 181:
                    i = 157763674;
                    break;
                case 182:
                    i = -1545277331;
                    break;
                case 183:
                    i = -497795304;
                    break;
                case 184:
                    i = -1985482753;
                    break;
                case 185:
                    i = 1380541691;
                    break;
                case 186:
                    i = -863130558;
                    break;
                case 187:
                    i = -1304571647;
                    break;
                case 188:
                    i = 1569313588;
                    break;
                case 189:
                    i = 2035375342;
                    break;
                case 190:
                    i = 801516624;
                    break;
                case 191:
                    i = -1577440707;
                    break;
                case 192:
                    i = 960135436;
                    break;
                case 193:
                    i = 2061229248;
                    break;
                case 194:
                    i = -122121267;
                    break;
                case 195:
                    i = -1722344329;
                    break;
                case 196:
                    i = 1481933880;
                    break;
                case 197:
                    i = 137177098;
                    break;
                case 198:
                    i = 1690781353;
                    break;
                case 199:
                    i = -384730725;
                    break;
                case 200:
                    i = 1355524613;
                    break;
                case 201:
                    i = 422688854;
                    break;
                case 202:
                    i = -923185886;
                    break;
                case 203:
                    i = 1079234851;
                    break;
                case 204:
                    i = -646517565;
                    break;
                case 205:
                    i = 1152799504;
                    break;
                case 206:
                    i = -788404263;
                    break;
                case 207:
                    i = -1401984076;
                    break;
                case 208:
                    i = -643790783;
                    break;
                case 209:
                    i = 1208143038;
                    break;
                case 210:
                    i = 1207100531;
                    break;
                case 211:
                    i = 1510114221;
                    break;
                case 212:
                    i = -1289651067;
                    break;
                case 213:
                    i = 1642046334;
                    break;
                case 214:
                    i = 765297770;
                    break;
                case 215:
                    i = 842949847;
                    break;
                case 216:
                    i = 1765520380;
                    break;
                case 217:
                    i = -322949866;
                    break;
                case 218:
                    i = 563992587;
                    break;
                case 219:
                    i = 1127417654;
                    break;
                case 220:
                    i = -1413963285;
                    break;
                case 221:
                    i = -1387261117;
                    break;
                case 222:
                    i = -230098751;
                    break;
                case 223:
                    i = -30596652;
                    break;
                case 224:
                    i = 235413126;
                    break;
                case 225:
                    i = 1597780261;
                    break;
                case 226:
                    i = -1837727731;
                    break;
                case 227:
                    i = -963715217;
                    break;
                case 228:
                    i = 393588603;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1190935762;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -777902426;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1923430740;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 306747625;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1511802979;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -429232632;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 2099995062;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -570071758;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1662388230;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1748872357;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 784971951;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1018311971;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1453142418;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 2052519416;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -616578341;
                    break;
                case 244:
                    i = -1203373339;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1932739100;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 742435081;
                    break;
                case 247:
                    i = 1415792802;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1765071860;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -2083610799;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -81088847;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1146558697;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 344375943;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -174633544;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1212247555;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1876307285;
                    break;
                default:
                    i = 565219562;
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
            Object[] objArr = new Object[11];
            vz = objArr;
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
        return ((Object[]) vz)[c];
    }
}
