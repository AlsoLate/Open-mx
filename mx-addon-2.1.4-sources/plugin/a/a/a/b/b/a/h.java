package a.a.a.b.b.a;

import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/h.class */
public class h extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f146a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        EF((String) a((char) 273678336));
        Addon.l = new a.a.a.c.a.z();
        Addon.l.U();
        Addon.i.J();
        Addon.h.J();
        Addon.p.J();
    }

    public h() {
        super((String) a((char) 870383617), (String) a((char) (-503513086)));
    }

    static {
        int i;
        byte[] bytes = "ìÇ¤zCÁÙ¡ú%q\u00854Ð\u0094\u0086{\u0011R\u0090+âU\u001dC@Èª,\t\u000f\u0003¼\u009ekNÿv\u0012{bOY\u009d|\u008b\u008bÃ\u009d\bÇ\u0096¦S»+f«³Hh«J\u001c".getBytes("ISO_8859_1");
        byte[] bytes2 = "3\u007f'CYuYÿ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 892729482;
                    break;
                case 1:
                    i = 1163662212;
                    break;
                case 2:
                    i = 884957333;
                    break;
                case 3:
                    i = 976200809;
                    break;
                case 4:
                    i = -229588609;
                    break;
                case 5:
                    i = -400826092;
                    break;
                case 6:
                    i = 256168676;
                    break;
                case 7:
                    i = -1543830498;
                    break;
                case 8:
                    i = 1637630723;
                    break;
                case 9:
                    i = 1031275358;
                    break;
                case 10:
                    i = -1822971590;
                    break;
                case 11:
                    i = 626101747;
                    break;
                case 12:
                    i = -519015192;
                    break;
                case 13:
                    i = -405331685;
                    break;
                case 14:
                    i = 1555420055;
                    break;
                case 15:
                    i = 1828126258;
                    break;
                case 16:
                    i = 1293396495;
                    break;
                case 17:
                    i = 421412122;
                    break;
                case 18:
                    i = 229614040;
                    break;
                case 19:
                    i = -1125852531;
                    break;
                case 20:
                    i = 1301475209;
                    break;
                case 21:
                    i = -1686270969;
                    break;
                case 22:
                    i = 1451979395;
                    break;
                case 23:
                    i = 510226385;
                    break;
                case 24:
                    i = -1007098553;
                    break;
                case 25:
                    i = -1943634115;
                    break;
                case 26:
                    i = 1926833388;
                    break;
                case 27:
                    i = -1565592652;
                    break;
                case 28:
                    i = -1904823023;
                    break;
                case 29:
                    i = -179793834;
                    break;
                case 30:
                    i = -259698928;
                    break;
                case 31:
                    i = 1926522268;
                    break;
                case 32:
                    i = 546084818;
                    break;
                case 33:
                    i = 1953997262;
                    break;
                case 34:
                    i = -1292335359;
                    break;
                case 35:
                    i = 254353177;
                    break;
                case 36:
                    i = -854204438;
                    break;
                case 37:
                    i = 1232601811;
                    break;
                case 38:
                    i = 1183789959;
                    break;
                case 39:
                    i = -793290156;
                    break;
                case 40:
                    i = -1840856631;
                    break;
                case 41:
                    i = -459703439;
                    break;
                case 42:
                    i = -226838259;
                    break;
                case 43:
                    i = 1247350547;
                    break;
                case 44:
                    i = -1272442823;
                    break;
                case 45:
                    i = 1150018359;
                    break;
                case 46:
                    i = -1058735202;
                    break;
                case 47:
                    i = -95033598;
                    break;
                case 48:
                    i = 129745902;
                    break;
                case 49:
                    i = -282256205;
                    break;
                case 50:
                    i = 1799060088;
                    break;
                case 51:
                    i = 1111505244;
                    break;
                case 52:
                    i = -159711403;
                    break;
                case 53:
                    i = -394688478;
                    break;
                case 54:
                    i = -1156083133;
                    break;
                case 55:
                    i = 1806844530;
                    break;
                case 56:
                    i = -1853298427;
                    break;
                case 57:
                    i = -339390416;
                    break;
                case 58:
                    i = 1133354805;
                    break;
                case 59:
                    i = -1393818498;
                    break;
                case 60:
                    i = -2080141720;
                    break;
                case 61:
                    i = 385221802;
                    break;
                case 62:
                    i = 587531333;
                    break;
                case 63:
                    i = 1801819796;
                    break;
                case 64:
                    i = -158429275;
                    break;
                case 65:
                    i = -1025935214;
                    break;
                case 66:
                    i = -816355610;
                    break;
                case 67:
                    i = 460374223;
                    break;
                case 68:
                    i = 164197923;
                    break;
                case 69:
                    i = 405792443;
                    break;
                case 70:
                    i = 1427477472;
                    break;
                case 71:
                    i = -29350791;
                    break;
                case 72:
                    i = 471716253;
                    break;
                case 73:
                    i = 197963449;
                    break;
                case 74:
                    i = 1135926212;
                    break;
                case 75:
                    i = 39415745;
                    break;
                case 76:
                    i = -1485865705;
                    break;
                case 77:
                    i = 1586645358;
                    break;
                case 78:
                    i = 324003887;
                    break;
                case 79:
                    i = 1088107060;
                    break;
                case 80:
                    i = -688142085;
                    break;
                case 81:
                    i = 1833123543;
                    break;
                case 82:
                    i = -1043182775;
                    break;
                case 83:
                    i = 55994200;
                    break;
                case 84:
                    i = -1688584532;
                    break;
                case 85:
                    i = -2123680860;
                    break;
                case 86:
                    i = -719957965;
                    break;
                case 87:
                    i = 629592822;
                    break;
                case 88:
                    i = -1269014728;
                    break;
                case 89:
                    i = -1119851818;
                    break;
                case 90:
                    i = -1041183236;
                    break;
                case 91:
                    i = -1288392171;
                    break;
                case 92:
                    i = 79135688;
                    break;
                case 93:
                    i = 160383181;
                    break;
                case 94:
                    i = -710998770;
                    break;
                case 95:
                    i = 943550986;
                    break;
                case 96:
                    i = 1278652731;
                    break;
                case 97:
                    i = -741965130;
                    break;
                case 98:
                    i = 1405538122;
                    break;
                case 99:
                    i = -1368894826;
                    break;
                case 100:
                    i = -1058525833;
                    break;
                case 101:
                    i = 877963151;
                    break;
                case 102:
                    i = 930713335;
                    break;
                case 103:
                    i = -712556511;
                    break;
                case 104:
                    i = -1198196027;
                    break;
                case 105:
                    i = -537703344;
                    break;
                case 106:
                    i = 1571733885;
                    break;
                case 107:
                    i = 229852957;
                    break;
                case 108:
                    i = -670127349;
                    break;
                case 109:
                    i = 1115652541;
                    break;
                case 110:
                    i = 1270032646;
                    break;
                case 111:
                    i = 880237452;
                    break;
                case 112:
                    i = -540927249;
                    break;
                case 113:
                    i = 1423095680;
                    break;
                case 114:
                    i = 5621853;
                    break;
                case 115:
                    i = 867395565;
                    break;
                case 116:
                    i = -490469676;
                    break;
                case 117:
                    i = 1106865453;
                    break;
                case 118:
                    i = -1955837636;
                    break;
                case 119:
                    i = -1087580632;
                    break;
                case 120:
                    i = 1500946255;
                    break;
                case 121:
                    i = 811721818;
                    break;
                case 122:
                    i = -1998814948;
                    break;
                case 123:
                    i = 2069958621;
                    break;
                case 124:
                    i = 1362458177;
                    break;
                case 125:
                    i = -2106688287;
                    break;
                case 126:
                    i = 452010648;
                    break;
                case 127:
                    i = 2021756092;
                    break;
                case 128:
                    i = -647533467;
                    break;
                case 129:
                    i = 1954315363;
                    break;
                case 130:
                    i = -409217428;
                    break;
                case 131:
                    i = -2033674360;
                    break;
                case 132:
                    i = -2111009701;
                    break;
                case 133:
                    i = 237596898;
                    break;
                case 134:
                    i = -1113110792;
                    break;
                case 135:
                    i = -1731149792;
                    break;
                case 136:
                    i = 869787967;
                    break;
                case 137:
                    i = 648959570;
                    break;
                case 138:
                    i = 1979703920;
                    break;
                case 139:
                    i = -863460810;
                    break;
                case 140:
                    i = 650374377;
                    break;
                case 141:
                    i = -1849078796;
                    break;
                case 142:
                    i = -94220127;
                    break;
                case 143:
                    i = 520065413;
                    break;
                case 144:
                    i = 1125235980;
                    break;
                case 145:
                    i = 287534669;
                    break;
                case 146:
                    i = -232069003;
                    break;
                case 147:
                    i = -1981860506;
                    break;
                case 148:
                    i = -2050321773;
                    break;
                case 149:
                    i = 380251178;
                    break;
                case 150:
                    i = -806247769;
                    break;
                case 151:
                    i = -835634133;
                    break;
                case 152:
                    i = 786704283;
                    break;
                case 153:
                    i = -869258131;
                    break;
                case 154:
                    i = -78490173;
                    break;
                case 155:
                    i = 1850712442;
                    break;
                case 156:
                    i = -803754890;
                    break;
                case 157:
                    i = -719617668;
                    break;
                case 158:
                    i = -1040633578;
                    break;
                case 159:
                    i = -204394576;
                    break;
                case 160:
                    i = -645080709;
                    break;
                case 161:
                    i = 1294727408;
                    break;
                case 162:
                    i = 101176830;
                    break;
                case 163:
                    i = 757809523;
                    break;
                case 164:
                    i = -581892678;
                    break;
                case 165:
                    i = 750617045;
                    break;
                case 166:
                    i = 912745024;
                    break;
                case 167:
                    i = 1557982194;
                    break;
                case 168:
                    i = 2142005866;
                    break;
                case 169:
                    i = 1419256673;
                    break;
                case 170:
                    i = -1277134975;
                    break;
                case 171:
                    i = -1601764711;
                    break;
                case 172:
                    i = 1457912171;
                    break;
                case 173:
                    i = -2103444404;
                    break;
                case 174:
                    i = 337245484;
                    break;
                case 175:
                    i = 345487145;
                    break;
                case 176:
                    i = -349677223;
                    break;
                case 177:
                    i = -1697833146;
                    break;
                case 178:
                    i = -1238636864;
                    break;
                case 179:
                    i = 1348975938;
                    break;
                case 180:
                    i = -1925119063;
                    break;
                case 181:
                    i = 1576827839;
                    break;
                case 182:
                    i = 1401160607;
                    break;
                case 183:
                    i = -502127774;
                    break;
                case 184:
                    i = -216229941;
                    break;
                case 185:
                    i = -2019032633;
                    break;
                case 186:
                    i = -408050471;
                    break;
                case 187:
                    i = 3105608;
                    break;
                case 188:
                    i = -244199505;
                    break;
                case 189:
                    i = -1650085807;
                    break;
                case 190:
                    i = -1167651913;
                    break;
                case 191:
                    i = -47229146;
                    break;
                case 192:
                    i = 1698606852;
                    break;
                case 193:
                    i = -1762502010;
                    break;
                case 194:
                    i = 361392393;
                    break;
                case 195:
                    i = 1536489550;
                    break;
                case 196:
                    i = 1943136037;
                    break;
                case 197:
                    i = 159788433;
                    break;
                case 198:
                    i = 1274088358;
                    break;
                case 199:
                    i = 521288484;
                    break;
                case 200:
                    i = -548113548;
                    break;
                case 201:
                    i = 1216241393;
                    break;
                case 202:
                    i = 64716930;
                    break;
                case 203:
                    i = -72262809;
                    break;
                case 204:
                    i = -697963045;
                    break;
                case 205:
                    i = -725058258;
                    break;
                case 206:
                    i = 248623684;
                    break;
                case 207:
                    i = -451123713;
                    break;
                case 208:
                    i = -1851770208;
                    break;
                case 209:
                    i = -1607378626;
                    break;
                case 210:
                    i = -1768275794;
                    break;
                case 211:
                    i = -1008016694;
                    break;
                case 212:
                    i = 1476222283;
                    break;
                case 213:
                    i = -561874750;
                    break;
                case 214:
                    i = -1424451545;
                    break;
                case 215:
                    i = 2028527204;
                    break;
                case 216:
                    i = 1566881277;
                    break;
                case 217:
                    i = -948537146;
                    break;
                case 218:
                    i = -1412067361;
                    break;
                case 219:
                    i = 97109411;
                    break;
                case 220:
                    i = -78451617;
                    break;
                case 221:
                    i = -1610745140;
                    break;
                case 222:
                    i = 166628250;
                    break;
                case 223:
                    i = -1829980738;
                    break;
                case 224:
                    i = 1155682298;
                    break;
                case 225:
                    i = 1456725136;
                    break;
                case 226:
                    i = 543388665;
                    break;
                case 227:
                    i = -234923921;
                    break;
                case 228:
                    i = 330263635;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1057432064;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1854148725;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 950492587;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1401939625;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 731645090;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1400848676;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1674963528;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1362016034;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 997608109;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -812767517;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 177006069;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 2123518120;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1928691893;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1039090459;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1042315360;
                    break;
                case 244:
                    i = -367359464;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -772057904;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1708003080;
                    break;
                case 247:
                    i = -1860962126;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -550475033;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1062012398;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1517222362;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1993123871;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1061647758;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1548806193;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -761687061;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1148080207;
                    break;
                default:
                    i = -1135822645;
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
            f146a = objArr;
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
        return ((Object[]) f146a)[c];
    }
}
