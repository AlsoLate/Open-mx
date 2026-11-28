package a.a.a.b.b.a;

import a.a.a.b.a.a.i.K;
import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/v.class */
public class v extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f158a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        K k = K.Rv;
        if (k == null) {
            EF((String) a((char) 2139357184));
            return;
        }
        if (parameters.length == 0 || parameters[0].equalsIgnoreCase((String) a((char) 603521025))) {
            EF("§7状态: §f" + k.Gu() + "  §7地址: §f" + k.Gr() + "  §7令牌: §f" + k.Gt() + "  §7已同步用户: §f" + k.Gv());
            return;
        }
        String strTrim = parameters.length > 1 ? String.join((String) a((char) (-1747320830)), parameters).substring(parameters[0].length()).trim() : (String) a((char) (-1604911101));
        if (parameters[0].equalsIgnoreCase((String) a((char) 197656580))) {
            k.Gw(strTrim, null);
            EF("§f中继地址已设置为 §e" + k.Gr() + "§f，正在重连...");
        } else if (!parameters[0].equalsIgnoreCase((String) a((char) (-478740475)))) {
            EE();
        } else {
            k.Gw(null, strTrim);
            EF("§f令牌已更新为 §e" + k.Gt() + "§f，正在重连...");
        }
    }

    public v() {
        super((String) a((char) 782237702), (String) a((char) 1325924359));
    }

    static {
        int i;
        byte[] bytes = "LíÈpú?kæP\u000bþSýíd«á¤\u000fD\t\u0089øRõ\u0089¶{\u009dkÐá\u008c\u0017ª\u0081òæ«\"ÿñ\bêêÞ9SÈ\u001dÐÍ¾éE(\u009eÂiÍ\u0013-/¬Íy«\u0000[eÜ-\u0014¥ÊNfXu»»|Ð¥`ÒÊ¶öÈU\u008dQ\u0091F´\u0019\bÁùD\u0000w\u008f%äC\u0085x\u0097OÑV5óöxûð\u008e¯\u0091\u001a\u0086\f³\u0001\u0080".getBytes("ISO_8859_1");
        byte[] bytes2 = "/¾<ÄàÅ!\u0092".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1956315548;
                    break;
                case 1:
                    i = 770075043;
                    break;
                case 2:
                    i = -493583519;
                    break;
                case 3:
                    i = -1930443305;
                    break;
                case 4:
                    i = 1498037654;
                    break;
                case 5:
                    i = -219125248;
                    break;
                case 6:
                    i = -741304110;
                    break;
                case 7:
                    i = 761524212;
                    break;
                case 8:
                    i = -1317867780;
                    break;
                case 9:
                    i = 287746271;
                    break;
                case 10:
                    i = -1201298238;
                    break;
                case 11:
                    i = 1046840907;
                    break;
                case 12:
                    i = 2032811497;
                    break;
                case 13:
                    i = -1831337722;
                    break;
                case 14:
                    i = -511337514;
                    break;
                case 15:
                    i = 67634466;
                    break;
                case 16:
                    i = 907012476;
                    break;
                case 17:
                    i = 1158658876;
                    break;
                case 18:
                    i = 2099646563;
                    break;
                case 19:
                    i = 254987510;
                    break;
                case 20:
                    i = -565638224;
                    break;
                case 21:
                    i = -1726282596;
                    break;
                case 22:
                    i = 1329179789;
                    break;
                case 23:
                    i = -1814662091;
                    break;
                case 24:
                    i = -112914615;
                    break;
                case 25:
                    i = -2132342390;
                    break;
                case 26:
                    i = -1714264055;
                    break;
                case 27:
                    i = -1879739290;
                    break;
                case 28:
                    i = 763104442;
                    break;
                case 29:
                    i = 1805646680;
                    break;
                case 30:
                    i = 1292913086;
                    break;
                case 31:
                    i = -1366124202;
                    break;
                case 32:
                    i = -700852751;
                    break;
                case 33:
                    i = 95066396;
                    break;
                case 34:
                    i = 1538827532;
                    break;
                case 35:
                    i = 1271595342;
                    break;
                case 36:
                    i = 1339783213;
                    break;
                case 37:
                    i = 2123826853;
                    break;
                case 38:
                    i = 881734873;
                    break;
                case 39:
                    i = 562596904;
                    break;
                case 40:
                    i = 1998253827;
                    break;
                case 41:
                    i = -1572531163;
                    break;
                case 42:
                    i = 323121901;
                    break;
                case 43:
                    i = -107676639;
                    break;
                case 44:
                    i = -1419816001;
                    break;
                case 45:
                    i = 626999342;
                    break;
                case 46:
                    i = 308089898;
                    break;
                case 47:
                    i = -911921727;
                    break;
                case 48:
                    i = 717604918;
                    break;
                case 49:
                    i = -774697786;
                    break;
                case 50:
                    i = -1711367617;
                    break;
                case 51:
                    i = 192358759;
                    break;
                case 52:
                    i = 721021867;
                    break;
                case 53:
                    i = 1262646877;
                    break;
                case 54:
                    i = 841953572;
                    break;
                case 55:
                    i = 496303145;
                    break;
                case 56:
                    i = -633697520;
                    break;
                case 57:
                    i = -2032950144;
                    break;
                case 58:
                    i = -1564768767;
                    break;
                case 59:
                    i = 1543079739;
                    break;
                case 60:
                    i = -766384249;
                    break;
                case 61:
                    i = -1165938830;
                    break;
                case 62:
                    i = 716517518;
                    break;
                case 63:
                    i = 972276936;
                    break;
                case 64:
                    i = 974568942;
                    break;
                case 65:
                    i = -144804012;
                    break;
                case 66:
                    i = -20658196;
                    break;
                case 67:
                    i = 2071471668;
                    break;
                case 68:
                    i = 998107409;
                    break;
                case 69:
                    i = 761856943;
                    break;
                case 70:
                    i = -203953342;
                    break;
                case 71:
                    i = 852957364;
                    break;
                case 72:
                    i = -627416700;
                    break;
                case 73:
                    i = 1740167488;
                    break;
                case 74:
                    i = -1818905489;
                    break;
                case 75:
                    i = 197837990;
                    break;
                case 76:
                    i = 123977345;
                    break;
                case 77:
                    i = 1651458043;
                    break;
                case 78:
                    i = -441951502;
                    break;
                case 79:
                    i = -851601065;
                    break;
                case 80:
                    i = -956713293;
                    break;
                case 81:
                    i = -2115738091;
                    break;
                case 82:
                    i = 345183904;
                    break;
                case 83:
                    i = -1420933778;
                    break;
                case 84:
                    i = -73588487;
                    break;
                case 85:
                    i = -779494094;
                    break;
                case 86:
                    i = 448233031;
                    break;
                case 87:
                    i = -903015133;
                    break;
                case 88:
                    i = -84051001;
                    break;
                case 89:
                    i = 1107353626;
                    break;
                case 90:
                    i = -1264720926;
                    break;
                case 91:
                    i = 733606747;
                    break;
                case 92:
                    i = 1124336267;
                    break;
                case 93:
                    i = 1849740523;
                    break;
                case 94:
                    i = -1798803632;
                    break;
                case 95:
                    i = -1668714941;
                    break;
                case 96:
                    i = 338938593;
                    break;
                case 97:
                    i = -526688725;
                    break;
                case 98:
                    i = -342815136;
                    break;
                case 99:
                    i = 879398799;
                    break;
                case 100:
                    i = 138967135;
                    break;
                case 101:
                    i = 389120390;
                    break;
                case 102:
                    i = -1358010047;
                    break;
                case 103:
                    i = -1175562371;
                    break;
                case 104:
                    i = 1244889638;
                    break;
                case 105:
                    i = 1833224606;
                    break;
                case 106:
                    i = 469525093;
                    break;
                case 107:
                    i = -83019793;
                    break;
                case 108:
                    i = 1815224016;
                    break;
                case 109:
                    i = -251730581;
                    break;
                case 110:
                    i = -580323606;
                    break;
                case 111:
                    i = -1240081403;
                    break;
                case 112:
                    i = -407619280;
                    break;
                case 113:
                    i = -49697339;
                    break;
                case 114:
                    i = 1571711891;
                    break;
                case 115:
                    i = 1892947232;
                    break;
                case 116:
                    i = -1418780116;
                    break;
                case 117:
                    i = -270039128;
                    break;
                case 118:
                    i = 1951408119;
                    break;
                case 119:
                    i = -6963341;
                    break;
                case 120:
                    i = 880594400;
                    break;
                case 121:
                    i = 1772443031;
                    break;
                case 122:
                    i = -237013041;
                    break;
                case 123:
                    i = 496952938;
                    break;
                case 124:
                    i = 571658041;
                    break;
                case 125:
                    i = 1081877081;
                    break;
                case 126:
                    i = 962769876;
                    break;
                case 127:
                    i = 1677566633;
                    break;
                case 128:
                    i = -26577141;
                    break;
                case 129:
                    i = -1618330699;
                    break;
                case 130:
                    i = -300964841;
                    break;
                case 131:
                    i = -440317934;
                    break;
                case 132:
                    i = -1121604208;
                    break;
                case 133:
                    i = 355497598;
                    break;
                case 134:
                    i = -926377546;
                    break;
                case 135:
                    i = 2023751891;
                    break;
                case 136:
                    i = -1240304488;
                    break;
                case 137:
                    i = 1645856354;
                    break;
                case 138:
                    i = 2062152850;
                    break;
                case 139:
                    i = 575724996;
                    break;
                case 140:
                    i = 1424569845;
                    break;
                case 141:
                    i = -1681887879;
                    break;
                case 142:
                    i = 1876637404;
                    break;
                case 143:
                    i = -1534068697;
                    break;
                case 144:
                    i = 1639989048;
                    break;
                case 145:
                    i = 1051023887;
                    break;
                case 146:
                    i = -1665236155;
                    break;
                case 147:
                    i = -953859974;
                    break;
                case 148:
                    i = 1555107779;
                    break;
                case 149:
                    i = -2103209342;
                    break;
                case 150:
                    i = -104471956;
                    break;
                case 151:
                    i = -811734312;
                    break;
                case 152:
                    i = 2144491653;
                    break;
                case 153:
                    i = 538095976;
                    break;
                case 154:
                    i = -614088728;
                    break;
                case 155:
                    i = -856439074;
                    break;
                case 156:
                    i = 1332994788;
                    break;
                case 157:
                    i = -2079795394;
                    break;
                case 158:
                    i = 252734577;
                    break;
                case 159:
                    i = -1453531830;
                    break;
                case 160:
                    i = 1337434395;
                    break;
                case 161:
                    i = -1774349478;
                    break;
                case 162:
                    i = 1201583036;
                    break;
                case 163:
                    i = -1187966287;
                    break;
                case 164:
                    i = 1115011259;
                    break;
                case 165:
                    i = -518738982;
                    break;
                case 166:
                    i = 893758851;
                    break;
                case 167:
                    i = 310034057;
                    break;
                case 168:
                    i = -552649054;
                    break;
                case 169:
                    i = 1836108436;
                    break;
                case 170:
                    i = 1278896177;
                    break;
                case 171:
                    i = -392006308;
                    break;
                case 172:
                    i = 296610559;
                    break;
                case 173:
                    i = -1789172319;
                    break;
                case 174:
                    i = 807939358;
                    break;
                case 175:
                    i = 1911908147;
                    break;
                case 176:
                    i = -1498606311;
                    break;
                case 177:
                    i = -1550812652;
                    break;
                case 178:
                    i = 1906724581;
                    break;
                case 179:
                    i = 885596364;
                    break;
                case 180:
                    i = -1412782754;
                    break;
                case 181:
                    i = 1339158987;
                    break;
                case 182:
                    i = -2111382515;
                    break;
                case 183:
                    i = -1493795832;
                    break;
                case 184:
                    i = 2038748277;
                    break;
                case 185:
                    i = 567261133;
                    break;
                case 186:
                    i = -1163413178;
                    break;
                case 187:
                    i = -1483658360;
                    break;
                case 188:
                    i = 502527096;
                    break;
                case 189:
                    i = -340860331;
                    break;
                case 190:
                    i = 235130707;
                    break;
                case 191:
                    i = -681569168;
                    break;
                case 192:
                    i = 96307629;
                    break;
                case 193:
                    i = -485786825;
                    break;
                case 194:
                    i = -1990562294;
                    break;
                case 195:
                    i = 871261188;
                    break;
                case 196:
                    i = 565209672;
                    break;
                case 197:
                    i = 955629334;
                    break;
                case 198:
                    i = 1742674653;
                    break;
                case 199:
                    i = -1839975889;
                    break;
                case 200:
                    i = 779078392;
                    break;
                case 201:
                    i = 1478811802;
                    break;
                case 202:
                    i = 197411217;
                    break;
                case 203:
                    i = -716115555;
                    break;
                case 204:
                    i = 428689877;
                    break;
                case 205:
                    i = 1638313549;
                    break;
                case 206:
                    i = 941077242;
                    break;
                case 207:
                    i = -1656678759;
                    break;
                case 208:
                    i = 315650130;
                    break;
                case 209:
                    i = -319509005;
                    break;
                case 210:
                    i = 126861137;
                    break;
                case 211:
                    i = 186369499;
                    break;
                case 212:
                    i = -1687402438;
                    break;
                case 213:
                    i = 499936483;
                    break;
                case 214:
                    i = 783573949;
                    break;
                case 215:
                    i = 1228689344;
                    break;
                case 216:
                    i = -1379279457;
                    break;
                case 217:
                    i = -1984807907;
                    break;
                case 218:
                    i = 2092952204;
                    break;
                case 219:
                    i = 1619452144;
                    break;
                case 220:
                    i = -510074081;
                    break;
                case 221:
                    i = 904040622;
                    break;
                case 222:
                    i = 1783026712;
                    break;
                case 223:
                    i = 1572252532;
                    break;
                case 224:
                    i = -1757031004;
                    break;
                case 225:
                    i = -840458172;
                    break;
                case 226:
                    i = -9500037;
                    break;
                case 227:
                    i = -1802017522;
                    break;
                case 228:
                    i = -1106822794;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -2008145463;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -512058674;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 2094198968;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1767249841;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1957877940;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -655719254;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 18315186;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -178356097;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -471694921;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1388469909;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1693017529;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1682466823;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1205458178;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -121779437;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 314044903;
                    break;
                case 244:
                    i = 967901607;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1901289726;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 2044007273;
                    break;
                case 247:
                    i = -1711132186;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 768079057;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1443288118;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 2122209708;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -3807635;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1459859261;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1031700855;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -823314533;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -783253507;
                    break;
                default:
                    i = 801345329;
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
            f158a = objArr;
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
        if (count == 1) {
            return new String[]{(String) a((char) (-1898250239)), (String) a((char) (-1565392892)), (String) a((char) 643170309)};
        }
        return null;
    }

    private static Object a(char c) {
        return ((Object[]) f158a)[c];
    }
}
