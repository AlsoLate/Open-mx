package a.a.a.b.b.a;

import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/d.class */
public class d extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f142a;

    static {
        int i;
        byte[] bytes = "e\u0017à\u0015\u0019\u0092ýÉ _r\u0088\u0083\u0001;äY-Áú\u0013ã£\t\u001bÝêKí6.t\u0096\u0092ö þq°ä÷hi\u008b@|\u0016jÚ%\u001d\u0017Ñ#PE\u0082Ì\u0093Þ[ÜÛXÆDq>\\Þ=[Y.æ\u0093)nÇ\r".getBytes("ISO_8859_1");
        byte[] bytes2 = "#\u008b]K)\u000b\u0097ì".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -840759560;
                    break;
                case 1:
                    i = 1307837922;
                    break;
                case 2:
                    i = -1404449070;
                    break;
                case 3:
                    i = -11997909;
                    break;
                case 4:
                    i = -640406399;
                    break;
                case 5:
                    i = -2082943742;
                    break;
                case 6:
                    i = -1890910852;
                    break;
                case 7:
                    i = -2084031635;
                    break;
                case 8:
                    i = -1253056912;
                    break;
                case 9:
                    i = -1922842245;
                    break;
                case 10:
                    i = 845966699;
                    break;
                case 11:
                    i = -1962426273;
                    break;
                case 12:
                    i = 2047050317;
                    break;
                case 13:
                    i = 28899175;
                    break;
                case 14:
                    i = 1479686713;
                    break;
                case 15:
                    i = 147977760;
                    break;
                case 16:
                    i = -492405393;
                    break;
                case 17:
                    i = 1373465452;
                    break;
                case 18:
                    i = -484153817;
                    break;
                case 19:
                    i = 1722632232;
                    break;
                case 20:
                    i = 1715498943;
                    break;
                case 21:
                    i = 653195003;
                    break;
                case 22:
                    i = -1149195008;
                    break;
                case 23:
                    i = -1173310006;
                    break;
                case 24:
                    i = -470962413;
                    break;
                case 25:
                    i = -1474044839;
                    break;
                case 26:
                    i = -552075662;
                    break;
                case 27:
                    i = 1866374116;
                    break;
                case 28:
                    i = 113284560;
                    break;
                case 29:
                    i = 1880027418;
                    break;
                case 30:
                    i = -1926611419;
                    break;
                case 31:
                    i = -1657506686;
                    break;
                case 32:
                    i = 1278438420;
                    break;
                case 33:
                    i = -2064539938;
                    break;
                case 34:
                    i = -1106618384;
                    break;
                case 35:
                    i = -1125880836;
                    break;
                case 36:
                    i = -1433920434;
                    break;
                case 37:
                    i = 1152729610;
                    break;
                case 38:
                    i = -192952528;
                    break;
                case 39:
                    i = -237507364;
                    break;
                case 40:
                    i = -1531978028;
                    break;
                case 41:
                    i = -424036486;
                    break;
                case 42:
                    i = 1148850960;
                    break;
                case 43:
                    i = -1297573944;
                    break;
                case 44:
                    i = 673619076;
                    break;
                case 45:
                    i = 71238946;
                    break;
                case 46:
                    i = 721283976;
                    break;
                case 47:
                    i = 1320102120;
                    break;
                case 48:
                    i = -1278036323;
                    break;
                case 49:
                    i = -804488948;
                    break;
                case 50:
                    i = 2105202098;
                    break;
                case 51:
                    i = 1377720373;
                    break;
                case 52:
                    i = -424452269;
                    break;
                case 53:
                    i = 391623878;
                    break;
                case 54:
                    i = 1983100230;
                    break;
                case 55:
                    i = 213497581;
                    break;
                case 56:
                    i = -281751208;
                    break;
                case 57:
                    i = 1695705274;
                    break;
                case 58:
                    i = 1465091380;
                    break;
                case 59:
                    i = -810091991;
                    break;
                case 60:
                    i = 966979630;
                    break;
                case 61:
                    i = 1173213719;
                    break;
                case 62:
                    i = -1712649015;
                    break;
                case 63:
                    i = -950376674;
                    break;
                case 64:
                    i = -760728103;
                    break;
                case 65:
                    i = -1831915948;
                    break;
                case 66:
                    i = 1756066211;
                    break;
                case 67:
                    i = 2059739584;
                    break;
                case 68:
                    i = -212863574;
                    break;
                case 69:
                    i = 828418774;
                    break;
                case 70:
                    i = -1157827254;
                    break;
                case 71:
                    i = -227106426;
                    break;
                case 72:
                    i = 601903317;
                    break;
                case 73:
                    i = 186556433;
                    break;
                case 74:
                    i = -1286589542;
                    break;
                case 75:
                    i = -1435458487;
                    break;
                case 76:
                    i = -212769568;
                    break;
                case 77:
                    i = 989403251;
                    break;
                case 78:
                    i = -1904498697;
                    break;
                case 79:
                    i = -906018992;
                    break;
                case 80:
                    i = -546532254;
                    break;
                case 81:
                    i = 211669554;
                    break;
                case 82:
                    i = 283012527;
                    break;
                case 83:
                    i = -2028145236;
                    break;
                case 84:
                    i = 1056439192;
                    break;
                case 85:
                    i = 1325361484;
                    break;
                case 86:
                    i = -1138988499;
                    break;
                case 87:
                    i = 679804703;
                    break;
                case 88:
                    i = -1459660145;
                    break;
                case 89:
                    i = 1643265408;
                    break;
                case 90:
                    i = 1960269011;
                    break;
                case 91:
                    i = 906238298;
                    break;
                case 92:
                    i = -477293252;
                    break;
                case 93:
                    i = 83903889;
                    break;
                case 94:
                    i = -1911861756;
                    break;
                case 95:
                    i = 616204172;
                    break;
                case 96:
                    i = 507190243;
                    break;
                case 97:
                    i = 1075900460;
                    break;
                case 98:
                    i = 1458375265;
                    break;
                case 99:
                    i = 587739512;
                    break;
                case 100:
                    i = 2066530874;
                    break;
                case 101:
                    i = 1175629517;
                    break;
                case 102:
                    i = 1670556138;
                    break;
                case 103:
                    i = -1341787211;
                    break;
                case 104:
                    i = 1484780423;
                    break;
                case 105:
                    i = 803723273;
                    break;
                case 106:
                    i = 1737475889;
                    break;
                case 107:
                    i = -486698064;
                    break;
                case 108:
                    i = -1370146418;
                    break;
                case 109:
                    i = 842074574;
                    break;
                case 110:
                    i = -549425993;
                    break;
                case 111:
                    i = -763104041;
                    break;
                case 112:
                    i = 1064533425;
                    break;
                case 113:
                    i = -95742523;
                    break;
                case 114:
                    i = 671471230;
                    break;
                case 115:
                    i = 1861185877;
                    break;
                case 116:
                    i = 1971689656;
                    break;
                case 117:
                    i = 1308049115;
                    break;
                case 118:
                    i = 1953712187;
                    break;
                case 119:
                    i = -1960934833;
                    break;
                case 120:
                    i = 188544343;
                    break;
                case 121:
                    i = -1530373880;
                    break;
                case 122:
                    i = 513302723;
                    break;
                case 123:
                    i = 1193349668;
                    break;
                case 124:
                    i = 797306811;
                    break;
                case 125:
                    i = 441967801;
                    break;
                case 126:
                    i = -881222669;
                    break;
                case 127:
                    i = -862379933;
                    break;
                case 128:
                    i = 2058333710;
                    break;
                case 129:
                    i = -438148280;
                    break;
                case 130:
                    i = 647955228;
                    break;
                case 131:
                    i = 1657642617;
                    break;
                case 132:
                    i = -634216413;
                    break;
                case 133:
                    i = 404388159;
                    break;
                case 134:
                    i = 1856779713;
                    break;
                case 135:
                    i = -1967872393;
                    break;
                case 136:
                    i = -824320668;
                    break;
                case 137:
                    i = 519471604;
                    break;
                case 138:
                    i = -881574421;
                    break;
                case 139:
                    i = -1343721623;
                    break;
                case 140:
                    i = -588968310;
                    break;
                case 141:
                    i = -516639459;
                    break;
                case 142:
                    i = 1445915719;
                    break;
                case 143:
                    i = 1288480165;
                    break;
                case 144:
                    i = -1832015089;
                    break;
                case 145:
                    i = -728882481;
                    break;
                case 146:
                    i = -1264800579;
                    break;
                case 147:
                    i = 1281360373;
                    break;
                case 148:
                    i = -590111491;
                    break;
                case 149:
                    i = 1917903672;
                    break;
                case 150:
                    i = 859897206;
                    break;
                case 151:
                    i = 1167087871;
                    break;
                case 152:
                    i = -1823826066;
                    break;
                case 153:
                    i = -761364798;
                    break;
                case 154:
                    i = -391441856;
                    break;
                case 155:
                    i = -1868208175;
                    break;
                case 156:
                    i = 84080909;
                    break;
                case 157:
                    i = -149729860;
                    break;
                case 158:
                    i = -817414253;
                    break;
                case 159:
                    i = -2118573406;
                    break;
                case 160:
                    i = 806179114;
                    break;
                case 161:
                    i = -1503114430;
                    break;
                case 162:
                    i = 329986578;
                    break;
                case 163:
                    i = 2038059275;
                    break;
                case 164:
                    i = 77775334;
                    break;
                case 165:
                    i = 1810938804;
                    break;
                case 166:
                    i = 1845109745;
                    break;
                case 167:
                    i = 1507894376;
                    break;
                case 168:
                    i = 1555264614;
                    break;
                case 169:
                    i = -605454991;
                    break;
                case 170:
                    i = 220035622;
                    break;
                case 171:
                    i = -45634381;
                    break;
                case 172:
                    i = -940610911;
                    break;
                case 173:
                    i = 816315898;
                    break;
                case 174:
                    i = -446591973;
                    break;
                case 175:
                    i = -170371758;
                    break;
                case 176:
                    i = 1027746437;
                    break;
                case 177:
                    i = 2031296091;
                    break;
                case 178:
                    i = -1865580684;
                    break;
                case 179:
                    i = 1602142916;
                    break;
                case 180:
                    i = -1728871299;
                    break;
                case 181:
                    i = 917538908;
                    break;
                case 182:
                    i = 159935406;
                    break;
                case 183:
                    i = 1512356299;
                    break;
                case 184:
                    i = 1194109932;
                    break;
                case 185:
                    i = -2060110883;
                    break;
                case 186:
                    i = 2098022036;
                    break;
                case 187:
                    i = -1564018410;
                    break;
                case 188:
                    i = -423475944;
                    break;
                case 189:
                    i = -818928288;
                    break;
                case 190:
                    i = 487733302;
                    break;
                case 191:
                    i = 712909398;
                    break;
                case 192:
                    i = 890846359;
                    break;
                case 193:
                    i = 122859480;
                    break;
                case 194:
                    i = -266379118;
                    break;
                case 195:
                    i = -788916281;
                    break;
                case 196:
                    i = 1795517423;
                    break;
                case 197:
                    i = 1011460491;
                    break;
                case 198:
                    i = 857485124;
                    break;
                case 199:
                    i = 108591497;
                    break;
                case 200:
                    i = -388073495;
                    break;
                case 201:
                    i = -900762130;
                    break;
                case 202:
                    i = 1306120705;
                    break;
                case 203:
                    i = -298770740;
                    break;
                case 204:
                    i = -956798826;
                    break;
                case 205:
                    i = 299288231;
                    break;
                case 206:
                    i = -770415555;
                    break;
                case 207:
                    i = 666347783;
                    break;
                case 208:
                    i = -1938629501;
                    break;
                case 209:
                    i = 1646949503;
                    break;
                case 210:
                    i = -1916022461;
                    break;
                case 211:
                    i = 308523424;
                    break;
                case 212:
                    i = -97853523;
                    break;
                case 213:
                    i = 568255643;
                    break;
                case 214:
                    i = -1301239487;
                    break;
                case 215:
                    i = -1287125215;
                    break;
                case 216:
                    i = -540491675;
                    break;
                case 217:
                    i = 1639301683;
                    break;
                case 218:
                    i = 829443690;
                    break;
                case 219:
                    i = 1398542745;
                    break;
                case 220:
                    i = 1185183749;
                    break;
                case 221:
                    i = 693965279;
                    break;
                case 222:
                    i = 661600912;
                    break;
                case 223:
                    i = 34494093;
                    break;
                case 224:
                    i = -1496286218;
                    break;
                case 225:
                    i = 1820252509;
                    break;
                case 226:
                    i = -382251864;
                    break;
                case 227:
                    i = -553541629;
                    break;
                case 228:
                    i = 792983829;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1306068587;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1689564955;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -27273141;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1743064039;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -723986827;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1047531940;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -465830097;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1047770679;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1492715364;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1953545503;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1758532390;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 30832390;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1036333063;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1889657943;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1359957570;
                    break;
                case 244:
                    i = 747459231;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -413454274;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1653670050;
                    break;
                case 247:
                    i = 862634910;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1742743483;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1885616550;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1241705643;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1445111065;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -830026766;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1077166850;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1252807343;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 41196470;
                    break;
                default:
                    i = -2065568609;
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
            f142a = objArr;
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

    private boolean gP(String str) {
        return str.matches((String) gR((char) (-1131151360)));
    }

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        return new String[]{(String) gR((char) 240844801)};
    }

    public d() {
        super((String) gR((char) (-123338750)), (String) gR((char) (-1212678141)));
    }

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        double dMethod_23317;
        double dMethod_23318;
        double dMethod_23321;
        class_1657 class_1657Var;
        if (parameters.length == 1 && (class_1657Var = (class_1657) Bh.field_1687.method_18456().stream().filter(p -> {
            return p.method_5477().getString().equals(parameters[0]);
        }).findFirst().orElse(null)) != null) {
            an(class_1657Var.method_23317(), class_1657Var.method_23318(), class_1657Var.method_23321());
            return;
        }
        if (parameters.length != 3) {
            EE();
            return;
        }
        if (gP(parameters[0])) {
            dMethod_23317 = Double.parseDouble(parameters[0]);
        } else if (!parameters[0].startsWith((String) gR((char) 869466116))) {
            EE();
            return;
        } else if (gP(parameters[0].replace((String) gR((char) (-1130168316)), (String) gR((char) (-430440443))))) {
            dMethod_23317 = Bh.field_1724.method_23317() + Double.parseDouble(parameters[0].replace((String) gR((char) (-838205436)), (String) gR((char) 318504965)));
        } else {
            if (!parameters[0].replace((String) gR((char) (-1718878204)), (String) gR((char) (-435552251))).isEmpty()) {
                EE();
                return;
            }
            dMethod_23317 = Bh.field_1724.method_23317();
        }
        if (gP(parameters[1])) {
            dMethod_23318 = Double.parseDouble(parameters[1]);
        } else if (!parameters[1].startsWith((String) gR((char) (-1148518396)))) {
            EE();
            return;
        } else if (gP(parameters[1].replace((String) gR((char) 884408324), (String) gR((char) (-591331323))))) {
            dMethod_23318 = Bh.field_1724.method_23318() + Double.parseDouble(parameters[1].replace((String) gR((char) (-909639676)), (String) gR((char) 2009726981)));
        } else {
            if (!parameters[1].replace((String) gR((char) 1794965508), (String) gR((char) (-2051997691))).isEmpty()) {
                EE();
                return;
            }
            dMethod_23318 = Bh.field_1724.method_23318();
        }
        if (gP(parameters[2])) {
            dMethod_23321 = Double.parseDouble(parameters[2]);
        } else if (!parameters[2].startsWith((String) gR((char) (-566165500)))) {
            EE();
            return;
        } else if (gP(parameters[2].replace((String) gR((char) (-1968308220)), (String) gR((char) (-1473970171))))) {
            dMethod_23321 = Bh.field_1724.method_23321() + Double.parseDouble(parameters[2].replace((String) gR((char) (-1713831932)), (String) gR((char) (-926482427))));
        } else {
            if (!parameters[2].replace((String) gR((char) 1479606276), (String) gR((char) (-1471479803))).isEmpty()) {
                EE();
                return;
            }
            dMethod_23321 = Bh.field_1724.method_23321();
        }
        an(dMethod_23317, dMethod_23318, dMethod_23321);
    }

    private void an(double x, double y, double z) {
        a.a.a.a.b.h.c.se(new class_243(x, y, z));
        Bh.field_1724.method_5814(x, y, z);
        if (Bh.field_1724.method_5765()) {
            Bh.field_1724.method_5854().method_5814(x, y, z);
        }
        DecimalFormat decimalFormat = new DecimalFormat((String) gR((char) (-1582694394)));
        EF("§fTeleported to §e" + decimalFormat.format(x) + ", " + decimalFormat.format(y) + ", " + decimalFormat.format(z));
    }

    private static Object gR(char c) {
        return ((Object[]) f142a)[c];
    }
}
