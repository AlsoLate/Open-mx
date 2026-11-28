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

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/e.class */
public class e extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f143a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        ArrayList arrayList = new ArrayList();
        for (a.a.a.b.a.b bVar : Addon.j.AU()) {
            if (bVar.ba().m() != -1) {
                arrayList.add("§f" + bVar.aX() + " §7- §r" + bVar.ba().n());
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            if (i == 0) {
                sb = new StringBuilder((String) it.next());
            } else {
                sb.append((String) a((char) 1551171584)).append((String) it.next());
            }
            i++;
            if (i >= 3 || !it.hasNext()) {
                EF(sb.toString());
                i = 0;
            }
        }
    }

    public e() {
        super((String) a((char) (-65535)), (String) a((char) 1992294402));
    }

    static {
        int i;
        byte[] bytes = "~LÂ,\u0019_Zù$\u008blRî\u0001·¹Ôéä³\u008e\"}9\n\u001f^nhV¦\u0093C=Ñ\u001dÇu/F±þ\u0012\u001c<%V_MF2³¢<{*".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u009a\u0019\u0095¬·ßÔ\f".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1693699425;
                    break;
                case 1:
                    i = 671415542;
                    break;
                case 2:
                    i = -1507132132;
                    break;
                case 3:
                    i = -597740310;
                    break;
                case 4:
                    i = -1610217779;
                    break;
                case 5:
                    i = -1804926992;
                    break;
                case 6:
                    i = 1871837701;
                    break;
                case 7:
                    i = -171396935;
                    break;
                case 8:
                    i = -1443721603;
                    break;
                case 9:
                    i = -1063743501;
                    break;
                case 10:
                    i = -612569454;
                    break;
                case 11:
                    i = 1925313320;
                    break;
                case 12:
                    i = -1707704817;
                    break;
                case 13:
                    i = 1044692556;
                    break;
                case 14:
                    i = 355410592;
                    break;
                case 15:
                    i = -1733885006;
                    break;
                case 16:
                    i = 427407868;
                    break;
                case 17:
                    i = 1428659218;
                    break;
                case 18:
                    i = -162033238;
                    break;
                case 19:
                    i = -1150726100;
                    break;
                case 20:
                    i = -44116217;
                    break;
                case 21:
                    i = -210797770;
                    break;
                case 22:
                    i = 336962128;
                    break;
                case 23:
                    i = 499495969;
                    break;
                case 24:
                    i = -734639385;
                    break;
                case 25:
                    i = 391310353;
                    break;
                case 26:
                    i = 1282743946;
                    break;
                case 27:
                    i = -711737211;
                    break;
                case 28:
                    i = -1579227546;
                    break;
                case 29:
                    i = -603460032;
                    break;
                case 30:
                    i = -579682796;
                    break;
                case 31:
                    i = 1617814865;
                    break;
                case 32:
                    i = -1277306004;
                    break;
                case 33:
                    i = -872677287;
                    break;
                case 34:
                    i = 1137509487;
                    break;
                case 35:
                    i = 1624725589;
                    break;
                case 36:
                    i = 986992094;
                    break;
                case 37:
                    i = -1347418733;
                    break;
                case 38:
                    i = 1308308848;
                    break;
                case 39:
                    i = -1728201786;
                    break;
                case 40:
                    i = 488188258;
                    break;
                case 41:
                    i = 794180063;
                    break;
                case 42:
                    i = 551459441;
                    break;
                case 43:
                    i = 595716773;
                    break;
                case 44:
                    i = 228714186;
                    break;
                case 45:
                    i = 612345624;
                    break;
                case 46:
                    i = -295666694;
                    break;
                case 47:
                    i = 898920664;
                    break;
                case 48:
                    i = 869089087;
                    break;
                case 49:
                    i = -66467881;
                    break;
                case 50:
                    i = 74538671;
                    break;
                case 51:
                    i = 1164412560;
                    break;
                case 52:
                    i = -1202769191;
                    break;
                case 53:
                    i = -1907076264;
                    break;
                case 54:
                    i = -1157331730;
                    break;
                case 55:
                    i = 1036103410;
                    break;
                case 56:
                    i = -106057111;
                    break;
                case 57:
                    i = 399666062;
                    break;
                case 58:
                    i = -605240301;
                    break;
                case 59:
                    i = -1063700507;
                    break;
                case 60:
                    i = 1672603186;
                    break;
                case 61:
                    i = -1383494798;
                    break;
                case 62:
                    i = 103684127;
                    break;
                case 63:
                    i = 1079132787;
                    break;
                case 64:
                    i = 1361702624;
                    break;
                case 65:
                    i = -1958474652;
                    break;
                case 66:
                    i = -1985373350;
                    break;
                case 67:
                    i = -1631706669;
                    break;
                case 68:
                    i = -1433176700;
                    break;
                case 69:
                    i = -1016853469;
                    break;
                case 70:
                    i = 1849671725;
                    break;
                case 71:
                    i = -745269394;
                    break;
                case 72:
                    i = 1325896239;
                    break;
                case 73:
                    i = 899618643;
                    break;
                case 74:
                    i = 350157594;
                    break;
                case 75:
                    i = -150412752;
                    break;
                case 76:
                    i = -1287340784;
                    break;
                case 77:
                    i = -1044784728;
                    break;
                case 78:
                    i = -810337580;
                    break;
                case 79:
                    i = -1582594360;
                    break;
                case 80:
                    i = 2101075953;
                    break;
                case 81:
                    i = -1596017639;
                    break;
                case 82:
                    i = 1124910658;
                    break;
                case 83:
                    i = 1711492571;
                    break;
                case 84:
                    i = 1968289815;
                    break;
                case 85:
                    i = -761194851;
                    break;
                case 86:
                    i = -1864661340;
                    break;
                case 87:
                    i = -741084346;
                    break;
                case 88:
                    i = -1311363000;
                    break;
                case 89:
                    i = -177551170;
                    break;
                case 90:
                    i = -1761233159;
                    break;
                case 91:
                    i = -441815831;
                    break;
                case 92:
                    i = -381206359;
                    break;
                case 93:
                    i = -2077248560;
                    break;
                case 94:
                    i = -1548780491;
                    break;
                case 95:
                    i = 1889910400;
                    break;
                case 96:
                    i = -452097209;
                    break;
                case 97:
                    i = -803749003;
                    break;
                case 98:
                    i = 1408959100;
                    break;
                case 99:
                    i = -2120950649;
                    break;
                case 100:
                    i = -323165398;
                    break;
                case 101:
                    i = -1684675093;
                    break;
                case 102:
                    i = 538899942;
                    break;
                case 103:
                    i = -356810629;
                    break;
                case 104:
                    i = 29571720;
                    break;
                case 105:
                    i = -1470215481;
                    break;
                case 106:
                    i = -852784147;
                    break;
                case 107:
                    i = 1612541059;
                    break;
                case 108:
                    i = -116077329;
                    break;
                case 109:
                    i = -232951153;
                    break;
                case 110:
                    i = 1739882790;
                    break;
                case 111:
                    i = -1370450023;
                    break;
                case 112:
                    i = 67926849;
                    break;
                case 113:
                    i = -2014010347;
                    break;
                case 114:
                    i = -48718181;
                    break;
                case 115:
                    i = -20177877;
                    break;
                case 116:
                    i = 1738780939;
                    break;
                case 117:
                    i = -975712831;
                    break;
                case 118:
                    i = 1501935166;
                    break;
                case 119:
                    i = -172815460;
                    break;
                case 120:
                    i = -644532017;
                    break;
                case 121:
                    i = 271842997;
                    break;
                case 122:
                    i = 425870254;
                    break;
                case 123:
                    i = 1299668364;
                    break;
                case 124:
                    i = -499983299;
                    break;
                case 125:
                    i = -1761281348;
                    break;
                case 126:
                    i = 1001652646;
                    break;
                case 127:
                    i = -1918716552;
                    break;
                case 128:
                    i = 1609422621;
                    break;
                case 129:
                    i = 754155594;
                    break;
                case 130:
                    i = -1699929856;
                    break;
                case 131:
                    i = -1999132019;
                    break;
                case 132:
                    i = -888258548;
                    break;
                case 133:
                    i = 41767644;
                    break;
                case 134:
                    i = -1509944404;
                    break;
                case 135:
                    i = 2079835239;
                    break;
                case 136:
                    i = -1927931954;
                    break;
                case 137:
                    i = 1606625604;
                    break;
                case 138:
                    i = -97261034;
                    break;
                case 139:
                    i = 1384607817;
                    break;
                case 140:
                    i = -602891770;
                    break;
                case 141:
                    i = 145228772;
                    break;
                case 142:
                    i = -416163458;
                    break;
                case 143:
                    i = -1406498943;
                    break;
                case 144:
                    i = 1188493627;
                    break;
                case 145:
                    i = 1102088674;
                    break;
                case 146:
                    i = 954621450;
                    break;
                case 147:
                    i = -1985396983;
                    break;
                case 148:
                    i = -127949116;
                    break;
                case 149:
                    i = -674728565;
                    break;
                case 150:
                    i = 358024137;
                    break;
                case 151:
                    i = -560558770;
                    break;
                case 152:
                    i = -1380073423;
                    break;
                case 153:
                    i = -1258340259;
                    break;
                case 154:
                    i = 506977472;
                    break;
                case 155:
                    i = -726770982;
                    break;
                case 156:
                    i = 818571511;
                    break;
                case 157:
                    i = 2142006658;
                    break;
                case 158:
                    i = 924458747;
                    break;
                case 159:
                    i = 412292429;
                    break;
                case 160:
                    i = -1463157934;
                    break;
                case 161:
                    i = 1132416823;
                    break;
                case 162:
                    i = -16809539;
                    break;
                case 163:
                    i = -1577614751;
                    break;
                case 164:
                    i = 1190886307;
                    break;
                case 165:
                    i = -335213687;
                    break;
                case 166:
                    i = -1162593213;
                    break;
                case 167:
                    i = -1128609292;
                    break;
                case 168:
                    i = 1327538981;
                    break;
                case 169:
                    i = 1365982571;
                    break;
                case 170:
                    i = -955524619;
                    break;
                case 171:
                    i = -1572198796;
                    break;
                case 172:
                    i = -1880000673;
                    break;
                case 173:
                    i = 569675956;
                    break;
                case 174:
                    i = -1120195329;
                    break;
                case 175:
                    i = 1140641690;
                    break;
                case 176:
                    i = 1700152924;
                    break;
                case 177:
                    i = 536349334;
                    break;
                case 178:
                    i = -229891657;
                    break;
                case 179:
                    i = 1699993163;
                    break;
                case 180:
                    i = -227579640;
                    break;
                case 181:
                    i = 77267457;
                    break;
                case 182:
                    i = 2068726393;
                    break;
                case 183:
                    i = 1230055693;
                    break;
                case 184:
                    i = -2078128518;
                    break;
                case 185:
                    i = 369160085;
                    break;
                case 186:
                    i = 481367265;
                    break;
                case 187:
                    i = -843708777;
                    break;
                case 188:
                    i = -497593531;
                    break;
                case 189:
                    i = -743732448;
                    break;
                case 190:
                    i = -1570524289;
                    break;
                case 191:
                    i = 992633184;
                    break;
                case 192:
                    i = -1500699462;
                    break;
                case 193:
                    i = 1752756564;
                    break;
                case 194:
                    i = -769175451;
                    break;
                case 195:
                    i = -2024526664;
                    break;
                case 196:
                    i = -1507802173;
                    break;
                case 197:
                    i = 777305009;
                    break;
                case 198:
                    i = 540571739;
                    break;
                case 199:
                    i = -1895922196;
                    break;
                case 200:
                    i = -840180958;
                    break;
                case 201:
                    i = 126633303;
                    break;
                case 202:
                    i = 1380794638;
                    break;
                case 203:
                    i = -2015486004;
                    break;
                case 204:
                    i = -404916941;
                    break;
                case 205:
                    i = -1543138634;
                    break;
                case 206:
                    i = 2082785986;
                    break;
                case 207:
                    i = -998146966;
                    break;
                case 208:
                    i = 574246818;
                    break;
                case 209:
                    i = -1466203138;
                    break;
                case 210:
                    i = 231123141;
                    break;
                case 211:
                    i = -422522322;
                    break;
                case 212:
                    i = -1887564682;
                    break;
                case 213:
                    i = -1009166540;
                    break;
                case 214:
                    i = -1135137658;
                    break;
                case 215:
                    i = -546659944;
                    break;
                case 216:
                    i = 1973864731;
                    break;
                case 217:
                    i = -528833277;
                    break;
                case 218:
                    i = -1118853379;
                    break;
                case 219:
                    i = 124214052;
                    break;
                case 220:
                    i = 675861159;
                    break;
                case 221:
                    i = 716457133;
                    break;
                case 222:
                    i = 1463288029;
                    break;
                case 223:
                    i = 1071624094;
                    break;
                case 224:
                    i = 1516274262;
                    break;
                case 225:
                    i = -2070029141;
                    break;
                case 226:
                    i = 351363251;
                    break;
                case 227:
                    i = 607536423;
                    break;
                case 228:
                    i = -1615557026;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1197147215;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1216892993;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -354482835;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 167461330;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -182569757;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1073359874;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -915719112;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1665850;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1796142805;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1737058052;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1698902164;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 905578672;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -2067790917;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -2070194328;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1343554185;
                    break;
                case 244:
                    i = -437655560;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1148800913;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 260857443;
                    break;
                case 247:
                    i = 1027197601;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 2035469544;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -278581802;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1471254999;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1194875445;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -765076015;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 300876345;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 249932604;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1061661726;
                    break;
                default:
                    i = -1963111696;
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
            f143a = objArr;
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
        return ((Object[]) f143a)[c];
    }
}
