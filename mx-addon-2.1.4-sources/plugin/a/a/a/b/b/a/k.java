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

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/k.class */
public class k extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f148a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
            return;
        }
        a.a.a.b.a.b bVarBh = Addon.j.Bh(parameters[0]);
        if (bVarBh == null) {
            EF((String) a((char) 624230400));
            return;
        }
        if (parameters.length == 1) {
            EF((String) a((char) (-1081475071)));
            return;
        }
        String str = parameters[1];
        if (str == null) {
            EF((String) a((char) 309133314));
        } else if (bVarBh.bp(str.toUpperCase())) {
            EF("§fBind for §r" + bVarBh.gR() + "§f set to §r" + str.toUpperCase());
        }
    }

    public k() {
        super((String) a((char) (-1917321213)), (String) a((char) 1598619652));
    }

    static {
        int i;
        byte[] bytes = "ê\u009c)\t^i*d¾äÈxå\u0082³^\u0085\u001d$|Qþ<¶ZÎe}\u0080\bÇ±f<æß\u0082m¿·YdöÖ\u0080AÎ±\\è\u0098\u0017\u001bÔ>Zë\n!8S\u0004\u0081\\¯a#¹gÃA²\u0018Àt\u0001UX rh\u0002B^ü\\\u00adÛø2ëÖÐA»,ýAÆã\u0083#\u009cÌ\u0015ílåIÞ:G\u0018\u0097ÔoäçS\u000bèëÕÄX\u0095©6\b\u0006\u001bË\t\u009b×<".getBytes("ISO_8859_1");
        byte[] bytes2 = ")\u008eãPí\u001a\u0091\u0090".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -464956282;
                    break;
                case 1:
                    i = 2144886172;
                    break;
                case 2:
                    i = 622244087;
                    break;
                case 3:
                    i = 320159546;
                    break;
                case 4:
                    i = 200233357;
                    break;
                case 5:
                    i = 110024155;
                    break;
                case 6:
                    i = 1755707889;
                    break;
                case 7:
                    i = -1719742140;
                    break;
                case 8:
                    i = 1263130960;
                    break;
                case 9:
                    i = -979348606;
                    break;
                case 10:
                    i = -378099573;
                    break;
                case 11:
                    i = 499683987;
                    break;
                case 12:
                    i = -1660668327;
                    break;
                case 13:
                    i = -723075700;
                    break;
                case 14:
                    i = -1453851377;
                    break;
                case 15:
                    i = 801919401;
                    break;
                case 16:
                    i = -1889037987;
                    break;
                case 17:
                    i = -1707659559;
                    break;
                case 18:
                    i = 1245341051;
                    break;
                case 19:
                    i = 828025403;
                    break;
                case 20:
                    i = 1769983719;
                    break;
                case 21:
                    i = -968309833;
                    break;
                case 22:
                    i = -1136561899;
                    break;
                case 23:
                    i = -1204472787;
                    break;
                case 24:
                    i = -510204270;
                    break;
                case 25:
                    i = 1497576096;
                    break;
                case 26:
                    i = -2122543441;
                    break;
                case 27:
                    i = 1509237019;
                    break;
                case 28:
                    i = 277007898;
                    break;
                case 29:
                    i = -832904299;
                    break;
                case 30:
                    i = 894178997;
                    break;
                case 31:
                    i = 1000160447;
                    break;
                case 32:
                    i = -1166137530;
                    break;
                case 33:
                    i = 839352901;
                    break;
                case 34:
                    i = 766422977;
                    break;
                case 35:
                    i = -1691398337;
                    break;
                case 36:
                    i = -1560002316;
                    break;
                case 37:
                    i = 1572683534;
                    break;
                case 38:
                    i = -636676988;
                    break;
                case 39:
                    i = 243942264;
                    break;
                case 40:
                    i = 1638738858;
                    break;
                case 41:
                    i = 1574971228;
                    break;
                case 42:
                    i = -1546082470;
                    break;
                case 43:
                    i = 290953314;
                    break;
                case 44:
                    i = 177138497;
                    break;
                case 45:
                    i = 1445745710;
                    break;
                case 46:
                    i = -608994049;
                    break;
                case 47:
                    i = 958658983;
                    break;
                case 48:
                    i = 829752000;
                    break;
                case 49:
                    i = 893708663;
                    break;
                case 50:
                    i = -534858209;
                    break;
                case 51:
                    i = -1675095842;
                    break;
                case 52:
                    i = 479188529;
                    break;
                case 53:
                    i = -1933116575;
                    break;
                case 54:
                    i = -2095686535;
                    break;
                case 55:
                    i = -1845238062;
                    break;
                case 56:
                    i = -447626588;
                    break;
                case 57:
                    i = -1084424833;
                    break;
                case 58:
                    i = -2133846597;
                    break;
                case 59:
                    i = 1996514190;
                    break;
                case 60:
                    i = 1430769186;
                    break;
                case 61:
                    i = -316523270;
                    break;
                case 62:
                    i = -45851954;
                    break;
                case 63:
                    i = -678444509;
                    break;
                case 64:
                    i = 1293439376;
                    break;
                case 65:
                    i = 258834120;
                    break;
                case 66:
                    i = -1098899972;
                    break;
                case 67:
                    i = -872475255;
                    break;
                case 68:
                    i = -978188725;
                    break;
                case 69:
                    i = 991227202;
                    break;
                case 70:
                    i = -1590236619;
                    break;
                case 71:
                    i = 282598338;
                    break;
                case 72:
                    i = 324686771;
                    break;
                case 73:
                    i = 581744448;
                    break;
                case 74:
                    i = 1642857044;
                    break;
                case 75:
                    i = -527166351;
                    break;
                case 76:
                    i = 401720893;
                    break;
                case 77:
                    i = -2073744026;
                    break;
                case 78:
                    i = -1182071040;
                    break;
                case 79:
                    i = -466268714;
                    break;
                case 80:
                    i = -508422301;
                    break;
                case 81:
                    i = -129745080;
                    break;
                case 82:
                    i = 1320097976;
                    break;
                case 83:
                    i = -211381540;
                    break;
                case 84:
                    i = -1374085077;
                    break;
                case 85:
                    i = -1899913884;
                    break;
                case 86:
                    i = -1755214548;
                    break;
                case 87:
                    i = 1595721462;
                    break;
                case 88:
                    i = 300458388;
                    break;
                case 89:
                    i = 1284235485;
                    break;
                case 90:
                    i = 1476898686;
                    break;
                case 91:
                    i = 1151875459;
                    break;
                case 92:
                    i = -950352544;
                    break;
                case 93:
                    i = -240093143;
                    break;
                case 94:
                    i = 1976111646;
                    break;
                case 95:
                    i = -538403324;
                    break;
                case 96:
                    i = 1193786128;
                    break;
                case 97:
                    i = -1211673111;
                    break;
                case 98:
                    i = -1154582360;
                    break;
                case 99:
                    i = 187670844;
                    break;
                case 100:
                    i = 1207491208;
                    break;
                case 101:
                    i = 392066517;
                    break;
                case 102:
                    i = 2136169161;
                    break;
                case 103:
                    i = 1871413043;
                    break;
                case 104:
                    i = -1096148201;
                    break;
                case 105:
                    i = -269429174;
                    break;
                case 106:
                    i = -922582520;
                    break;
                case 107:
                    i = 1240738149;
                    break;
                case 108:
                    i = 948103954;
                    break;
                case 109:
                    i = 309819672;
                    break;
                case 110:
                    i = 431511126;
                    break;
                case 111:
                    i = -563423253;
                    break;
                case 112:
                    i = -476341844;
                    break;
                case 113:
                    i = -1806012973;
                    break;
                case 114:
                    i = -16007907;
                    break;
                case 115:
                    i = -1832580335;
                    break;
                case 116:
                    i = 1362420848;
                    break;
                case 117:
                    i = 309532646;
                    break;
                case 118:
                    i = 1973991149;
                    break;
                case 119:
                    i = 1691968629;
                    break;
                case 120:
                    i = -1239715939;
                    break;
                case 121:
                    i = 959456459;
                    break;
                case 122:
                    i = 236328927;
                    break;
                case 123:
                    i = -1001008160;
                    break;
                case 124:
                    i = -293004072;
                    break;
                case 125:
                    i = 1124001402;
                    break;
                case 126:
                    i = 1127352556;
                    break;
                case 127:
                    i = 1558971977;
                    break;
                case 128:
                    i = -510487888;
                    break;
                case 129:
                    i = 1613037374;
                    break;
                case 130:
                    i = 317138132;
                    break;
                case 131:
                    i = -1158014708;
                    break;
                case 132:
                    i = -1672514227;
                    break;
                case 133:
                    i = 242262771;
                    break;
                case 134:
                    i = 1431726576;
                    break;
                case 135:
                    i = -391976770;
                    break;
                case 136:
                    i = -221244591;
                    break;
                case 137:
                    i = -1428895615;
                    break;
                case 138:
                    i = -1815064026;
                    break;
                case 139:
                    i = -1129672702;
                    break;
                case 140:
                    i = -52721911;
                    break;
                case 141:
                    i = 241836209;
                    break;
                case 142:
                    i = -239483356;
                    break;
                case 143:
                    i = -56559913;
                    break;
                case 144:
                    i = -90334843;
                    break;
                case 145:
                    i = -626743810;
                    break;
                case 146:
                    i = -1407207251;
                    break;
                case 147:
                    i = 573400874;
                    break;
                case 148:
                    i = 840687101;
                    break;
                case 149:
                    i = 1897467241;
                    break;
                case 150:
                    i = -2088325992;
                    break;
                case 151:
                    i = 1424729253;
                    break;
                case 152:
                    i = 230546933;
                    break;
                case 153:
                    i = 556566988;
                    break;
                case 154:
                    i = 749824839;
                    break;
                case 155:
                    i = 1618735927;
                    break;
                case 156:
                    i = 380387566;
                    break;
                case 157:
                    i = 1018987783;
                    break;
                case 158:
                    i = 1793894815;
                    break;
                case 159:
                    i = 1315766912;
                    break;
                case 160:
                    i = 2139572071;
                    break;
                case 161:
                    i = -613193928;
                    break;
                case 162:
                    i = 1596155219;
                    break;
                case 163:
                    i = 515879606;
                    break;
                case 164:
                    i = -2060118696;
                    break;
                case 165:
                    i = -1504022185;
                    break;
                case 166:
                    i = -1394983708;
                    break;
                case 167:
                    i = 2100438689;
                    break;
                case 168:
                    i = 1754041619;
                    break;
                case 169:
                    i = 294143164;
                    break;
                case 170:
                    i = -2022833469;
                    break;
                case 171:
                    i = 1988138837;
                    break;
                case 172:
                    i = -1532376881;
                    break;
                case 173:
                    i = -1546732063;
                    break;
                case 174:
                    i = 1490310439;
                    break;
                case 175:
                    i = 480239476;
                    break;
                case 176:
                    i = 117795269;
                    break;
                case 177:
                    i = -79557294;
                    break;
                case 178:
                    i = 904070046;
                    break;
                case 179:
                    i = -723605123;
                    break;
                case 180:
                    i = -1338487670;
                    break;
                case 181:
                    i = -56731207;
                    break;
                case 182:
                    i = -1794283587;
                    break;
                case 183:
                    i = 605536380;
                    break;
                case 184:
                    i = -890675404;
                    break;
                case 185:
                    i = 1513111988;
                    break;
                case 186:
                    i = -103469832;
                    break;
                case 187:
                    i = 888205764;
                    break;
                case 188:
                    i = -100949286;
                    break;
                case 189:
                    i = 1614285802;
                    break;
                case 190:
                    i = 1662912569;
                    break;
                case 191:
                    i = -540577427;
                    break;
                case 192:
                    i = 1810796654;
                    break;
                case 193:
                    i = -1341756112;
                    break;
                case 194:
                    i = 191523067;
                    break;
                case 195:
                    i = -1801209012;
                    break;
                case 196:
                    i = -138183818;
                    break;
                case 197:
                    i = 1938625686;
                    break;
                case 198:
                    i = 1510023144;
                    break;
                case 199:
                    i = 1788631630;
                    break;
                case 200:
                    i = 1004445278;
                    break;
                case 201:
                    i = 940341702;
                    break;
                case 202:
                    i = 291145186;
                    break;
                case 203:
                    i = -1766842557;
                    break;
                case 204:
                    i = 25354546;
                    break;
                case 205:
                    i = 1529585516;
                    break;
                case 206:
                    i = -1003116125;
                    break;
                case 207:
                    i = 1268095147;
                    break;
                case 208:
                    i = 66298463;
                    break;
                case 209:
                    i = 291356311;
                    break;
                case 210:
                    i = 1033664808;
                    break;
                case 211:
                    i = 1032251335;
                    break;
                case 212:
                    i = 154661994;
                    break;
                case 213:
                    i = 38078106;
                    break;
                case 214:
                    i = -886569471;
                    break;
                case 215:
                    i = -974240991;
                    break;
                case 216:
                    i = 539962890;
                    break;
                case 217:
                    i = 922808967;
                    break;
                case 218:
                    i = -1706803443;
                    break;
                case 219:
                    i = -1941391355;
                    break;
                case 220:
                    i = -60901393;
                    break;
                case 221:
                    i = 1112138355;
                    break;
                case 222:
                    i = -1689986405;
                    break;
                case 223:
                    i = 551158632;
                    break;
                case 224:
                    i = 937256912;
                    break;
                case 225:
                    i = -1172118158;
                    break;
                case 226:
                    i = -2045560266;
                    break;
                case 227:
                    i = -1541041734;
                    break;
                case 228:
                    i = -1354698806;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 436597515;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1235779119;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1221459106;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -424271509;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 838731686;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 243086322;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1514300337;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 716507597;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1449511651;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -65664736;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1315963611;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -431088362;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 2084095494;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 186899567;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 928861106;
                    break;
                case 244:
                    i = -182575781;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1783649509;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1258080259;
                    break;
                case 247:
                    i = 1300630958;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -875936228;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1211844103;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1660227951;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 305054996;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 2009004057;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1237440721;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -35947633;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1006616679;
                    break;
                default:
                    i = 973539267;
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
            f148a = objArr;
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
            if (lowerCase.equalsIgnoreCase(Addon.a() + "bind") || bVar.gR().toLowerCase().startsWith(lowerCase)) {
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
        return ((Object[]) f148a)[c];
    }
}
