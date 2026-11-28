package a.a.a.b.b.a;

import a.a.a.b.a.a.i.R;
import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/b.class */
public class b extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f140a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
        } else if (parameters[0].startsWith((String) a((char) 1665728512))) {
            EF((String) a((char) 61865985));
        } else {
            R.Xp.zT.ad(parameters[0]);
            EF("§bPrefix §fset to §e" + parameters[0]);
        }
    }

    public b() {
        super((String) a((char) (-63569918)), (String) a((char) (-185270269)));
    }

    static {
        int i;
        byte[] bytes = "\u0019M)o\u001d\u0083KÕ\u00adw\u0007C\u0093m9v\u001b\t\u0080\u00ad&é¾|z\u0089\u0003\u001aN\u008dÚ1\\\u0004\r\u0096Ýw\"\u0089\u0010Íu\u008b0\u0091ß\u007f\u0015(Æ\u0014\u008eöêýuh\u0088f9\u0086w\u009a[\u008fK\\\u0097\u009aÒ\u009aÎ\u0019Å\u009chuöÜ½7=\u0082ÍûÀ<mHéXMh\u0000X\u0090w¥\u0081\u008b\u008eïÊ".getBytes("ISO_8859_1");
        byte[] bytes2 = "Ò\u0005h\u0000\u0090\u0001\r\u0084".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -744932;
                    break;
                case 1:
                    i = 696501821;
                    break;
                case 2:
                    i = -609930316;
                    break;
                case 3:
                    i = -852640609;
                    break;
                case 4:
                    i = -1925454810;
                    break;
                case 5:
                    i = -1615127175;
                    break;
                case 6:
                    i = -1989277410;
                    break;
                case 7:
                    i = -889222107;
                    break;
                case 8:
                    i = 566662402;
                    break;
                case 9:
                    i = -776483552;
                    break;
                case 10:
                    i = 362522695;
                    break;
                case 11:
                    i = 1250177677;
                    break;
                case 12:
                    i = 1662669615;
                    break;
                case 13:
                    i = -797527243;
                    break;
                case 14:
                    i = -1877661532;
                    break;
                case 15:
                    i = 1633837035;
                    break;
                case 16:
                    i = -1719214378;
                    break;
                case 17:
                    i = -63800745;
                    break;
                case 18:
                    i = -889370682;
                    break;
                case 19:
                    i = 342407010;
                    break;
                case 20:
                    i = -1863090560;
                    break;
                case 21:
                    i = 779176118;
                    break;
                case 22:
                    i = 477316251;
                    break;
                case 23:
                    i = -786912359;
                    break;
                case 24:
                    i = 755220875;
                    break;
                case 25:
                    i = -841406186;
                    break;
                case 26:
                    i = 276441819;
                    break;
                case 27:
                    i = 632656546;
                    break;
                case 28:
                    i = -1247043129;
                    break;
                case 29:
                    i = 151245819;
                    break;
                case 30:
                    i = -1834035405;
                    break;
                case 31:
                    i = -1993459993;
                    break;
                case 32:
                    i = -1841798395;
                    break;
                case 33:
                    i = -233931317;
                    break;
                case 34:
                    i = -314306791;
                    break;
                case 35:
                    i = 1089806856;
                    break;
                case 36:
                    i = -212547018;
                    break;
                case 37:
                    i = -1926575217;
                    break;
                case 38:
                    i = 373256960;
                    break;
                case 39:
                    i = 356413521;
                    break;
                case 40:
                    i = 1441035991;
                    break;
                case 41:
                    i = 1430394909;
                    break;
                case 42:
                    i = 1281963054;
                    break;
                case 43:
                    i = -1033902758;
                    break;
                case 44:
                    i = 1778086106;
                    break;
                case 45:
                    i = 51160036;
                    break;
                case 46:
                    i = 1443612323;
                    break;
                case 47:
                    i = 1249543473;
                    break;
                case 48:
                    i = -1342944601;
                    break;
                case 49:
                    i = 152198002;
                    break;
                case 50:
                    i = -1681914795;
                    break;
                case 51:
                    i = 862130509;
                    break;
                case 52:
                    i = -1963432856;
                    break;
                case 53:
                    i = -1037871004;
                    break;
                case 54:
                    i = 1549102871;
                    break;
                case 55:
                    i = -1137641299;
                    break;
                case 56:
                    i = -244113955;
                    break;
                case 57:
                    i = -1942864740;
                    break;
                case 58:
                    i = -877817424;
                    break;
                case 59:
                    i = 1915862291;
                    break;
                case 60:
                    i = -1306389418;
                    break;
                case 61:
                    i = 1197148826;
                    break;
                case 62:
                    i = -1067672464;
                    break;
                case 63:
                    i = -1334256756;
                    break;
                case 64:
                    i = 889308052;
                    break;
                case 65:
                    i = 75835907;
                    break;
                case 66:
                    i = -1034888557;
                    break;
                case 67:
                    i = 1310891234;
                    break;
                case 68:
                    i = 58134543;
                    break;
                case 69:
                    i = 817343984;
                    break;
                case 70:
                    i = -1427800244;
                    break;
                case 71:
                    i = 2145552400;
                    break;
                case 72:
                    i = 1611373883;
                    break;
                case 73:
                    i = -1776089557;
                    break;
                case 74:
                    i = 1541205269;
                    break;
                case 75:
                    i = 266092667;
                    break;
                case 76:
                    i = 85718268;
                    break;
                case 77:
                    i = 39044494;
                    break;
                case 78:
                    i = 1510576520;
                    break;
                case 79:
                    i = 89127264;
                    break;
                case 80:
                    i = 1345577117;
                    break;
                case 81:
                    i = -432660814;
                    break;
                case 82:
                    i = -1054094422;
                    break;
                case 83:
                    i = -2104363694;
                    break;
                case 84:
                    i = -825849053;
                    break;
                case 85:
                    i = -2134233558;
                    break;
                case 86:
                    i = 872325741;
                    break;
                case 87:
                    i = -2057920377;
                    break;
                case 88:
                    i = 1169500844;
                    break;
                case 89:
                    i = 82136668;
                    break;
                case 90:
                    i = 886318556;
                    break;
                case 91:
                    i = -1177342637;
                    break;
                case 92:
                    i = -252684320;
                    break;
                case 93:
                    i = 492633447;
                    break;
                case 94:
                    i = 62766965;
                    break;
                case 95:
                    i = 1053614561;
                    break;
                case 96:
                    i = 950889193;
                    break;
                case 97:
                    i = 1841043231;
                    break;
                case 98:
                    i = 1984685948;
                    break;
                case 99:
                    i = -38833435;
                    break;
                case 100:
                    i = 1735023534;
                    break;
                case 101:
                    i = 1751870169;
                    break;
                case 102:
                    i = -1380719743;
                    break;
                case 103:
                    i = -1469772844;
                    break;
                case 104:
                    i = -862972545;
                    break;
                case 105:
                    i = -1975328674;
                    break;
                case 106:
                    i = -2115923215;
                    break;
                case 107:
                    i = -47123429;
                    break;
                case 108:
                    i = 70006955;
                    break;
                case 109:
                    i = -1089941432;
                    break;
                case 110:
                    i = -2048493776;
                    break;
                case 111:
                    i = 964160502;
                    break;
                case 112:
                    i = 37269312;
                    break;
                case 113:
                    i = 649670895;
                    break;
                case 114:
                    i = -1013553247;
                    break;
                case 115:
                    i = -1519411336;
                    break;
                case 116:
                    i = -1065836351;
                    break;
                case 117:
                    i = 1892070200;
                    break;
                case 118:
                    i = 1949673522;
                    break;
                case 119:
                    i = 2120281424;
                    break;
                case 120:
                    i = -1638425140;
                    break;
                case 121:
                    i = -1792799508;
                    break;
                case 122:
                    i = -903651539;
                    break;
                case 123:
                    i = -1044462662;
                    break;
                case 124:
                    i = 1269895460;
                    break;
                case 125:
                    i = 1795417691;
                    break;
                case 126:
                    i = 1051101528;
                    break;
                case 127:
                    i = 588107253;
                    break;
                case 128:
                    i = 1999852209;
                    break;
                case 129:
                    i = -819834316;
                    break;
                case 130:
                    i = 649263603;
                    break;
                case 131:
                    i = -675852360;
                    break;
                case 132:
                    i = 7529597;
                    break;
                case 133:
                    i = 257076355;
                    break;
                case 134:
                    i = -1528888194;
                    break;
                case 135:
                    i = -1868311174;
                    break;
                case 136:
                    i = -2114470307;
                    break;
                case 137:
                    i = -1019660766;
                    break;
                case 138:
                    i = 1830409284;
                    break;
                case 139:
                    i = -2011130222;
                    break;
                case 140:
                    i = 567782414;
                    break;
                case 141:
                    i = 986185702;
                    break;
                case 142:
                    i = 1933417673;
                    break;
                case 143:
                    i = -1252216532;
                    break;
                case 144:
                    i = -2062672977;
                    break;
                case 145:
                    i = 512409963;
                    break;
                case 146:
                    i = 932714086;
                    break;
                case 147:
                    i = 469347145;
                    break;
                case 148:
                    i = -470620184;
                    break;
                case 149:
                    i = -1404709437;
                    break;
                case 150:
                    i = 1463223159;
                    break;
                case 151:
                    i = -1879258028;
                    break;
                case 152:
                    i = -902365117;
                    break;
                case 153:
                    i = 1344825439;
                    break;
                case 154:
                    i = -1469207914;
                    break;
                case 155:
                    i = -886749374;
                    break;
                case 156:
                    i = 1273428117;
                    break;
                case 157:
                    i = -401439922;
                    break;
                case 158:
                    i = 165902799;
                    break;
                case 159:
                    i = 579159139;
                    break;
                case 160:
                    i = 140560756;
                    break;
                case 161:
                    i = 930328280;
                    break;
                case 162:
                    i = 583748286;
                    break;
                case 163:
                    i = -1199947075;
                    break;
                case 164:
                    i = 1697347438;
                    break;
                case 165:
                    i = 1867457063;
                    break;
                case 166:
                    i = 1491467906;
                    break;
                case 167:
                    i = -2113706492;
                    break;
                case 168:
                    i = 41175940;
                    break;
                case 169:
                    i = -348201833;
                    break;
                case 170:
                    i = -605398764;
                    break;
                case 171:
                    i = -1791320501;
                    break;
                case 172:
                    i = -1562455703;
                    break;
                case 173:
                    i = -1575021983;
                    break;
                case 174:
                    i = -1323869562;
                    break;
                case 175:
                    i = -744504162;
                    break;
                case 176:
                    i = 93445642;
                    break;
                case 177:
                    i = 1268762094;
                    break;
                case 178:
                    i = 1951763257;
                    break;
                case 179:
                    i = 1546853312;
                    break;
                case 180:
                    i = -2059585786;
                    break;
                case 181:
                    i = -342719462;
                    break;
                case 182:
                    i = 295627152;
                    break;
                case 183:
                    i = 693031020;
                    break;
                case 184:
                    i = -2038910470;
                    break;
                case 185:
                    i = -1666803980;
                    break;
                case 186:
                    i = 11298546;
                    break;
                case 187:
                    i = -1694146035;
                    break;
                case 188:
                    i = -996747247;
                    break;
                case 189:
                    i = -425322795;
                    break;
                case 190:
                    i = -1184677818;
                    break;
                case 191:
                    i = 1522864846;
                    break;
                case 192:
                    i = -1693289915;
                    break;
                case 193:
                    i = 1013629175;
                    break;
                case 194:
                    i = -932477382;
                    break;
                case 195:
                    i = 1314832502;
                    break;
                case 196:
                    i = 1415542227;
                    break;
                case 197:
                    i = 65634227;
                    break;
                case 198:
                    i = 1945936169;
                    break;
                case 199:
                    i = 697361064;
                    break;
                case 200:
                    i = -228768859;
                    break;
                case 201:
                    i = -1558189345;
                    break;
                case 202:
                    i = -2004633095;
                    break;
                case 203:
                    i = 1813866962;
                    break;
                case 204:
                    i = -1976484414;
                    break;
                case 205:
                    i = -677425473;
                    break;
                case 206:
                    i = 647183562;
                    break;
                case 207:
                    i = 964411875;
                    break;
                case 208:
                    i = 976094031;
                    break;
                case 209:
                    i = 1076163837;
                    break;
                case 210:
                    i = 919203443;
                    break;
                case 211:
                    i = -727296969;
                    break;
                case 212:
                    i = -1780680183;
                    break;
                case 213:
                    i = -1603816310;
                    break;
                case 214:
                    i = 542327262;
                    break;
                case 215:
                    i = -1466617979;
                    break;
                case 216:
                    i = -1752899522;
                    break;
                case 217:
                    i = 1933513208;
                    break;
                case 218:
                    i = 445245393;
                    break;
                case 219:
                    i = -1964137151;
                    break;
                case 220:
                    i = 1088524704;
                    break;
                case 221:
                    i = -959945523;
                    break;
                case 222:
                    i = -1117731495;
                    break;
                case 223:
                    i = 1552492039;
                    break;
                case 224:
                    i = -210877442;
                    break;
                case 225:
                    i = -713890891;
                    break;
                case 226:
                    i = -1916416655;
                    break;
                case 227:
                    i = -1057775428;
                    break;
                case 228:
                    i = -1662724975;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 237205912;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 511012791;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1831080449;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1672086373;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1093515594;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -504593384;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 2092447551;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -502818363;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -269518396;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 311558767;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1848010812;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -476910614;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1917793299;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1307519095;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1474765162;
                    break;
                case 244:
                    i = 1060057001;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 574775295;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -747787335;
                    break;
                case 247:
                    i = -1127628270;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -419392560;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1108306522;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1676375227;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 582909964;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -945940469;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1694385976;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -527621848;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1603899937;
                    break;
                default:
                    i = 236816184;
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
            f140a = objArr;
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
        return ((Object[]) f140a)[c];
    }
}
