package a.a.a.b.b.a;

import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/c.class */
public class c extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f141a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
            return;
        }
        a.a.a.b.a.b bVarBh = Addon.j.Bh(parameters[0]);
        if (bVarBh == null) {
            EF((String) a((char) (-144441344)));
        } else {
            bVarBh.bd();
        }
    }

    public c() {
        super((String) a((char) (-709033983)), (String) a((char) 914554882));
    }

    static {
        int i;
        byte[] bytes = "\u001cèú\u0096Ë\u0006\"PÙHPd*I [Ç\u0019\u0081\u0003Ü\u00adWÈ;Ç'J!%\n\u0093¢Í¦N¡:\u009aj<O&«óè?æ{0Á¹¿aó¯\u0016\u0007\bHx\u0011g,f\u00adØ\u0092Ë¬fÚ".getBytes("ISO_8859_1");
        byte[] bytes2 = "þ³¸\u0092È}â!".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -982082995;
                    break;
                case 1:
                    i = 2084094267;
                    break;
                case 2:
                    i = 1951384600;
                    break;
                case 3:
                    i = -1038337409;
                    break;
                case 4:
                    i = 359774410;
                    break;
                case 5:
                    i = -330633178;
                    break;
                case 6:
                    i = 1778909617;
                    break;
                case 7:
                    i = 1629730706;
                    break;
                case 8:
                    i = -417773578;
                    break;
                case 9:
                    i = -266701184;
                    break;
                case 10:
                    i = -1040954791;
                    break;
                case 11:
                    i = 1164465847;
                    break;
                case 12:
                    i = 65959402;
                    break;
                case 13:
                    i = -1595588510;
                    break;
                case 14:
                    i = 23043436;
                    break;
                case 15:
                    i = 1758318971;
                    break;
                case 16:
                    i = 1368435415;
                    break;
                case 17:
                    i = 1262683405;
                    break;
                case 18:
                    i = 531950680;
                    break;
                case 19:
                    i = 729265503;
                    break;
                case 20:
                    i = 193842729;
                    break;
                case 21:
                    i = 2141254351;
                    break;
                case 22:
                    i = -1125458303;
                    break;
                case 23:
                    i = -1165339991;
                    break;
                case 24:
                    i = -1540103161;
                    break;
                case 25:
                    i = -603984442;
                    break;
                case 26:
                    i = 1026401484;
                    break;
                case 27:
                    i = -2054404501;
                    break;
                case 28:
                    i = 829663999;
                    break;
                case 29:
                    i = 1408652468;
                    break;
                case 30:
                    i = -644265107;
                    break;
                case 31:
                    i = 403153578;
                    break;
                case 32:
                    i = -1715855334;
                    break;
                case 33:
                    i = -894482076;
                    break;
                case 34:
                    i = 1781987210;
                    break;
                case 35:
                    i = -209397906;
                    break;
                case 36:
                    i = 1923161828;
                    break;
                case 37:
                    i = -1951477274;
                    break;
                case 38:
                    i = 1603522368;
                    break;
                case 39:
                    i = 1894311078;
                    break;
                case 40:
                    i = -21673215;
                    break;
                case 41:
                    i = 1673750849;
                    break;
                case 42:
                    i = -1435457642;
                    break;
                case 43:
                    i = -1830585094;
                    break;
                case 44:
                    i = -493734375;
                    break;
                case 45:
                    i = 1896015591;
                    break;
                case 46:
                    i = 175482914;
                    break;
                case 47:
                    i = 1420888835;
                    break;
                case 48:
                    i = -629450048;
                    break;
                case 49:
                    i = -264657222;
                    break;
                case 50:
                    i = -909808184;
                    break;
                case 51:
                    i = -599794785;
                    break;
                case 52:
                    i = -358399702;
                    break;
                case 53:
                    i = 1695576185;
                    break;
                case 54:
                    i = 1862234564;
                    break;
                case 55:
                    i = -66663949;
                    break;
                case 56:
                    i = -1816123780;
                    break;
                case 57:
                    i = 429824505;
                    break;
                case 58:
                    i = -1845903087;
                    break;
                case 59:
                    i = 1120877012;
                    break;
                case 60:
                    i = -2053131204;
                    break;
                case 61:
                    i = -1889322136;
                    break;
                case 62:
                    i = 762721396;
                    break;
                case 63:
                    i = 228280317;
                    break;
                case 64:
                    i = 6410987;
                    break;
                case 65:
                    i = -1611033278;
                    break;
                case 66:
                    i = 1905770033;
                    break;
                case 67:
                    i = 1961648098;
                    break;
                case 68:
                    i = -1659070970;
                    break;
                case 69:
                    i = -1802900328;
                    break;
                case 70:
                    i = -199192957;
                    break;
                case 71:
                    i = -1036143841;
                    break;
                case 72:
                    i = -30816821;
                    break;
                case 73:
                    i = -650545276;
                    break;
                case 74:
                    i = -590738574;
                    break;
                case 75:
                    i = 1338592164;
                    break;
                case 76:
                    i = 8423386;
                    break;
                case 77:
                    i = 1794192964;
                    break;
                case 78:
                    i = 1368647189;
                    break;
                case 79:
                    i = 853906724;
                    break;
                case 80:
                    i = 1753494117;
                    break;
                case 81:
                    i = 184336944;
                    break;
                case 82:
                    i = 1895290336;
                    break;
                case 83:
                    i = -206260997;
                    break;
                case 84:
                    i = -941929245;
                    break;
                case 85:
                    i = 1384080325;
                    break;
                case 86:
                    i = -624710153;
                    break;
                case 87:
                    i = 1790836432;
                    break;
                case 88:
                    i = -42979531;
                    break;
                case 89:
                    i = 818877184;
                    break;
                case 90:
                    i = 1815339483;
                    break;
                case 91:
                    i = -375563326;
                    break;
                case 92:
                    i = 1458499504;
                    break;
                case 93:
                    i = 1219111052;
                    break;
                case 94:
                    i = -184240308;
                    break;
                case 95:
                    i = 1316716472;
                    break;
                case 96:
                    i = 170549544;
                    break;
                case 97:
                    i = 708172046;
                    break;
                case 98:
                    i = 1506845462;
                    break;
                case 99:
                    i = -172151124;
                    break;
                case 100:
                    i = -1626573794;
                    break;
                case 101:
                    i = 268487920;
                    break;
                case 102:
                    i = -1468621215;
                    break;
                case 103:
                    i = -1987642980;
                    break;
                case 104:
                    i = -2041302543;
                    break;
                case 105:
                    i = -1658427382;
                    break;
                case 106:
                    i = -307532021;
                    break;
                case 107:
                    i = 110509045;
                    break;
                case 108:
                    i = -1331293017;
                    break;
                case 109:
                    i = 124035064;
                    break;
                case 110:
                    i = 998585978;
                    break;
                case 111:
                    i = 2026320303;
                    break;
                case 112:
                    i = -1701210439;
                    break;
                case 113:
                    i = 314529675;
                    break;
                case 114:
                    i = -402607583;
                    break;
                case 115:
                    i = -1431604043;
                    break;
                case 116:
                    i = 666440275;
                    break;
                case 117:
                    i = -1704345584;
                    break;
                case 118:
                    i = -59502313;
                    break;
                case 119:
                    i = 2048081818;
                    break;
                case 120:
                    i = 1847029078;
                    break;
                case 121:
                    i = -178312110;
                    break;
                case 122:
                    i = -2082782722;
                    break;
                case 123:
                    i = -1700840430;
                    break;
                case 124:
                    i = -2140071506;
                    break;
                case 125:
                    i = 161101209;
                    break;
                case 126:
                    i = -1977215629;
                    break;
                case 127:
                    i = 513263124;
                    break;
                case 128:
                    i = 2080662737;
                    break;
                case 129:
                    i = 544365583;
                    break;
                case 130:
                    i = 1651553331;
                    break;
                case 131:
                    i = 815911177;
                    break;
                case 132:
                    i = -341365220;
                    break;
                case 133:
                    i = -1500163985;
                    break;
                case 134:
                    i = 563290093;
                    break;
                case 135:
                    i = 2109276010;
                    break;
                case 136:
                    i = -1587646896;
                    break;
                case 137:
                    i = -1550673188;
                    break;
                case 138:
                    i = 503108487;
                    break;
                case 139:
                    i = 425293909;
                    break;
                case 140:
                    i = -853660203;
                    break;
                case 141:
                    i = 1699046616;
                    break;
                case 142:
                    i = -241321169;
                    break;
                case 143:
                    i = 1295750878;
                    break;
                case 144:
                    i = -2002858188;
                    break;
                case 145:
                    i = 869365682;
                    break;
                case 146:
                    i = -1360129150;
                    break;
                case 147:
                    i = 632193859;
                    break;
                case 148:
                    i = -1482760539;
                    break;
                case 149:
                    i = -794439626;
                    break;
                case 150:
                    i = 993714642;
                    break;
                case 151:
                    i = 1925075196;
                    break;
                case 152:
                    i = 397849321;
                    break;
                case 153:
                    i = -2025305226;
                    break;
                case 154:
                    i = -1770708610;
                    break;
                case 155:
                    i = -400219019;
                    break;
                case 156:
                    i = -581593829;
                    break;
                case 157:
                    i = 114512116;
                    break;
                case 158:
                    i = 270390108;
                    break;
                case 159:
                    i = 2043578884;
                    break;
                case 160:
                    i = 181819091;
                    break;
                case 161:
                    i = -2142799289;
                    break;
                case 162:
                    i = 1372160585;
                    break;
                case 163:
                    i = -1280373859;
                    break;
                case 164:
                    i = 1427332896;
                    break;
                case 165:
                    i = 1566616072;
                    break;
                case 166:
                    i = -698746483;
                    break;
                case 167:
                    i = -1188986479;
                    break;
                case 168:
                    i = -188694444;
                    break;
                case 169:
                    i = -1631650213;
                    break;
                case 170:
                    i = -239781495;
                    break;
                case 171:
                    i = -1524703033;
                    break;
                case 172:
                    i = -950745786;
                    break;
                case 173:
                    i = -1272341152;
                    break;
                case 174:
                    i = 1403837733;
                    break;
                case 175:
                    i = -121869397;
                    break;
                case 176:
                    i = 1940785469;
                    break;
                case 177:
                    i = -1480963935;
                    break;
                case 178:
                    i = -767980713;
                    break;
                case 179:
                    i = -1683521888;
                    break;
                case 180:
                    i = 808459589;
                    break;
                case 181:
                    i = 1243491789;
                    break;
                case 182:
                    i = -412997844;
                    break;
                case 183:
                    i = 437610388;
                    break;
                case 184:
                    i = -2013383837;
                    break;
                case 185:
                    i = -737579673;
                    break;
                case 186:
                    i = 1449051961;
                    break;
                case 187:
                    i = 1745946999;
                    break;
                case 188:
                    i = -1517459235;
                    break;
                case 189:
                    i = 482359699;
                    break;
                case 190:
                    i = -972833866;
                    break;
                case 191:
                    i = -1703464835;
                    break;
                case 192:
                    i = -1606511355;
                    break;
                case 193:
                    i = 544318543;
                    break;
                case 194:
                    i = 1015096296;
                    break;
                case 195:
                    i = 93180506;
                    break;
                case 196:
                    i = -1689663725;
                    break;
                case 197:
                    i = 2018336584;
                    break;
                case 198:
                    i = 2118637169;
                    break;
                case 199:
                    i = -953045219;
                    break;
                case 200:
                    i = 474205698;
                    break;
                case 201:
                    i = -1962993172;
                    break;
                case 202:
                    i = -1750292279;
                    break;
                case 203:
                    i = 1650001559;
                    break;
                case 204:
                    i = 1898476905;
                    break;
                case 205:
                    i = 1674523838;
                    break;
                case 206:
                    i = -890288482;
                    break;
                case 207:
                    i = 576803033;
                    break;
                case 208:
                    i = -1084598946;
                    break;
                case 209:
                    i = 575800422;
                    break;
                case 210:
                    i = -1160105161;
                    break;
                case 211:
                    i = 428422278;
                    break;
                case 212:
                    i = 11755384;
                    break;
                case 213:
                    i = 25938574;
                    break;
                case 214:
                    i = -1182421315;
                    break;
                case 215:
                    i = -967365077;
                    break;
                case 216:
                    i = -942699826;
                    break;
                case 217:
                    i = -855564562;
                    break;
                case 218:
                    i = 1797225274;
                    break;
                case 219:
                    i = -2101306692;
                    break;
                case 220:
                    i = -1016251080;
                    break;
                case 221:
                    i = -779057221;
                    break;
                case 222:
                    i = 2050349580;
                    break;
                case 223:
                    i = -1930686222;
                    break;
                case 224:
                    i = 676684606;
                    break;
                case 225:
                    i = -1737794265;
                    break;
                case 226:
                    i = 2116301131;
                    break;
                case 227:
                    i = -1482338223;
                    break;
                case 228:
                    i = 334973107;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 22105232;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1054596022;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1598566317;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1375558288;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 798163491;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1569837931;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 38482510;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -15959359;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1735005646;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 2113988591;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1508496776;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1276008536;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -740558653;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1867950047;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1660528942;
                    break;
                case 244:
                    i = 326392293;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1630530191;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -758839390;
                    break;
                case 247:
                    i = 1609876950;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1673507973;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -758676573;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 45779549;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -17352659;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1571855973;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -600661441;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1630895647;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1343517887;
                    break;
                default:
                    i = 1752098911;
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
            Object[] objArr = new Object[3];
            f141a = objArr;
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
        if (count != 1) {
            return null;
        }
        String lowerCase = ((String) seperated.getLast()).toLowerCase();
        ArrayList arrayList = new ArrayList();
        for (a.a.a.b.a.b bVar : Addon.j.AU()) {
            if (lowerCase.equalsIgnoreCase(Addon.a() + "t") || bVar.gR().toLowerCase().startsWith(lowerCase)) {
                arrayList.add(bVar.gR());
            }
        }
        String[] strArr = new String[arrayList.size()];
        int i = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i2 = i;
            i++;
            strArr[i2] = (String) it.next();
        }
        return strArr;
    }

    private static Object a(char c) {
        return ((Object[]) f141a)[c];
    }
}
