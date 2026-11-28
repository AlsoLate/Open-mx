package a.a.a.b.a.b.b;

import java.security.MessageDigest;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b/i.class */
public class i extends a.a.a.b.a.b.a {
    private Enum K;
    private final Enum J;
    private boolean u;
    private Runnable t;
    static Object L;

    public i ao(Runnable task) {
        this.t = task;
        this.u = true;
        return this;
    }

    public void ai(String enumString) {
        a.a.a.b.a.b.b bVar = new a.a.a.b.a.b.b();
        if (enumString == null) {
            this.K = this.J;
            return;
        }
        Enum enumC = bVar.c(this.J, enumString);
        if (enumC == null && ((String) as((char) (-2040332288))).equalsIgnoreCase(enumString)) {
            enumC = bVar.c(this.J, (String) as((char) 1286275073));
        }
        this.K = enumC != null ? enumC : this.J;
    }

    public i(String name, Enum defaultValue) {
        super(name);
        this.t = null;
        this.u = false;
        this.K = defaultValue;
        this.J = defaultValue;
    }

    public Enum al() {
        return this.K;
    }

    static {
        int i;
        byte[] bytes = "\u008e\u009b\u0092j\u000e\\ß\u0084\u0001ý\u0094Ù\u0090\f\u009f£Â\u008aÍÁÜÎ0\u000eb\u001a\\Òn\u00875\u001c\u009d²é\u001b\u000e\u0015ö\u0085Ì\u009cvÎez»Ã|gxaÖúÿÞ".getBytes("ISO_8859_1");
        byte[] bytes2 = "V\u001cç´§Ýc\u0092".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -832583045;
                    break;
                case 1:
                    i = 1150107577;
                    break;
                case 2:
                    i = 1386105377;
                    break;
                case 3:
                    i = -1403312389;
                    break;
                case 4:
                    i = 2102283688;
                    break;
                case 5:
                    i = -1415931479;
                    break;
                case 6:
                    i = -884257353;
                    break;
                case 7:
                    i = -1187007583;
                    break;
                case 8:
                    i = -428673626;
                    break;
                case 9:
                    i = 1734582413;
                    break;
                case 10:
                    i = -305743353;
                    break;
                case 11:
                    i = -1584060144;
                    break;
                case 12:
                    i = 1994715770;
                    break;
                case 13:
                    i = 2100882346;
                    break;
                case 14:
                    i = 20718835;
                    break;
                case 15:
                    i = -774912916;
                    break;
                case 16:
                    i = 244615996;
                    break;
                case 17:
                    i = -92712985;
                    break;
                case 18:
                    i = 841457384;
                    break;
                case 19:
                    i = 1796463566;
                    break;
                case 20:
                    i = -1149096423;
                    break;
                case 21:
                    i = 1659320905;
                    break;
                case 22:
                    i = 536342225;
                    break;
                case 23:
                    i = -379688445;
                    break;
                case 24:
                    i = -1059734836;
                    break;
                case 25:
                    i = -932834384;
                    break;
                case 26:
                    i = -1541878894;
                    break;
                case 27:
                    i = -849171818;
                    break;
                case 28:
                    i = 1374924842;
                    break;
                case 29:
                    i = -1307152700;
                    break;
                case 30:
                    i = 787834644;
                    break;
                case 31:
                    i = 10589799;
                    break;
                case 32:
                    i = 459547998;
                    break;
                case 33:
                    i = 1625368387;
                    break;
                case 34:
                    i = 432260195;
                    break;
                case 35:
                    i = 1494983490;
                    break;
                case 36:
                    i = 574203645;
                    break;
                case 37:
                    i = 1206829542;
                    break;
                case 38:
                    i = 1240312166;
                    break;
                case 39:
                    i = -1689512845;
                    break;
                case 40:
                    i = -589012508;
                    break;
                case 41:
                    i = -376861687;
                    break;
                case 42:
                    i = -185326965;
                    break;
                case 43:
                    i = 1344316387;
                    break;
                case 44:
                    i = -2143271959;
                    break;
                case 45:
                    i = -1178699229;
                    break;
                case 46:
                    i = -168368674;
                    break;
                case 47:
                    i = 1620536647;
                    break;
                case 48:
                    i = 124974688;
                    break;
                case 49:
                    i = 1224321121;
                    break;
                case 50:
                    i = 953750452;
                    break;
                case 51:
                    i = -2066194784;
                    break;
                case 52:
                    i = 1461242322;
                    break;
                case 53:
                    i = 924382189;
                    break;
                case 54:
                    i = 1183916288;
                    break;
                case 55:
                    i = -2143384840;
                    break;
                case 56:
                    i = 1116602935;
                    break;
                case 57:
                    i = 1279275862;
                    break;
                case 58:
                    i = 46786004;
                    break;
                case 59:
                    i = -501666894;
                    break;
                case 60:
                    i = 252980898;
                    break;
                case 61:
                    i = 1700784474;
                    break;
                case 62:
                    i = 2027361055;
                    break;
                case 63:
                    i = -1959578419;
                    break;
                case 64:
                    i = 443111560;
                    break;
                case 65:
                    i = -1877445103;
                    break;
                case 66:
                    i = -44063031;
                    break;
                case 67:
                    i = -1247039611;
                    break;
                case 68:
                    i = 1935755976;
                    break;
                case 69:
                    i = -105829220;
                    break;
                case 70:
                    i = 2135228729;
                    break;
                case 71:
                    i = 1318608107;
                    break;
                case 72:
                    i = -915456365;
                    break;
                case 73:
                    i = 142334518;
                    break;
                case 74:
                    i = 1031129983;
                    break;
                case 75:
                    i = 1787774486;
                    break;
                case 76:
                    i = 235969290;
                    break;
                case 77:
                    i = -1150120018;
                    break;
                case 78:
                    i = 348633842;
                    break;
                case 79:
                    i = -959760872;
                    break;
                case 80:
                    i = 1324331855;
                    break;
                case 81:
                    i = -93928140;
                    break;
                case 82:
                    i = -1729891968;
                    break;
                case 83:
                    i = 459951559;
                    break;
                case 84:
                    i = -1415605796;
                    break;
                case 85:
                    i = -420073360;
                    break;
                case 86:
                    i = 1376097372;
                    break;
                case 87:
                    i = 1870996238;
                    break;
                case 88:
                    i = 876628538;
                    break;
                case 89:
                    i = 485149830;
                    break;
                case 90:
                    i = -285037908;
                    break;
                case 91:
                    i = 1221603782;
                    break;
                case 92:
                    i = -110267877;
                    break;
                case 93:
                    i = -1661923599;
                    break;
                case 94:
                    i = 1813219390;
                    break;
                case 95:
                    i = 224423066;
                    break;
                case 96:
                    i = -2016505612;
                    break;
                case 97:
                    i = 1609051144;
                    break;
                case 98:
                    i = 189617021;
                    break;
                case 99:
                    i = 172446207;
                    break;
                case 100:
                    i = 2092681011;
                    break;
                case 101:
                    i = 683537327;
                    break;
                case 102:
                    i = 940069045;
                    break;
                case 103:
                    i = -1941320196;
                    break;
                case 104:
                    i = 1139213538;
                    break;
                case 105:
                    i = -2012701125;
                    break;
                case 106:
                    i = -1028453704;
                    break;
                case 107:
                    i = 1144567042;
                    break;
                case 108:
                    i = 1914462667;
                    break;
                case 109:
                    i = 1822860686;
                    break;
                case 110:
                    i = 1260363597;
                    break;
                case 111:
                    i = -1247228390;
                    break;
                case 112:
                    i = -1926061276;
                    break;
                case 113:
                    i = 1758818974;
                    break;
                case 114:
                    i = -1402428945;
                    break;
                case 115:
                    i = -936146669;
                    break;
                case 116:
                    i = 2137974735;
                    break;
                case 117:
                    i = -1330810220;
                    break;
                case 118:
                    i = 325018981;
                    break;
                case 119:
                    i = 1346957499;
                    break;
                case 120:
                    i = -215155441;
                    break;
                case 121:
                    i = 117636620;
                    break;
                case 122:
                    i = 1598927594;
                    break;
                case 123:
                    i = -936479039;
                    break;
                case 124:
                    i = -2066745921;
                    break;
                case 125:
                    i = 1704001911;
                    break;
                case 126:
                    i = 284239040;
                    break;
                case 127:
                    i = -1286757291;
                    break;
                case 128:
                    i = 588570654;
                    break;
                case 129:
                    i = 1447779889;
                    break;
                case 130:
                    i = 1832302668;
                    break;
                case 131:
                    i = -1330592582;
                    break;
                case 132:
                    i = 1125896400;
                    break;
                case 133:
                    i = 721714711;
                    break;
                case 134:
                    i = 1822511956;
                    break;
                case 135:
                    i = -189064836;
                    break;
                case 136:
                    i = 1276743487;
                    break;
                case 137:
                    i = -1754103153;
                    break;
                case 138:
                    i = 1840134980;
                    break;
                case 139:
                    i = 1359824493;
                    break;
                case 140:
                    i = 15114923;
                    break;
                case 141:
                    i = -1923740875;
                    break;
                case 142:
                    i = -2076782079;
                    break;
                case 143:
                    i = -1554131602;
                    break;
                case 144:
                    i = -909735635;
                    break;
                case 145:
                    i = -1806857227;
                    break;
                case 146:
                    i = 1241452110;
                    break;
                case 147:
                    i = 874063148;
                    break;
                case 148:
                    i = -787721956;
                    break;
                case 149:
                    i = 2080214491;
                    break;
                case 150:
                    i = -1449888903;
                    break;
                case 151:
                    i = 1796939584;
                    break;
                case 152:
                    i = -2014320461;
                    break;
                case 153:
                    i = 417823706;
                    break;
                case 154:
                    i = -1533436937;
                    break;
                case 155:
                    i = 789081720;
                    break;
                case 156:
                    i = -1606821995;
                    break;
                case 157:
                    i = 1875754137;
                    break;
                case 158:
                    i = 1037469925;
                    break;
                case 159:
                    i = 435435657;
                    break;
                case 160:
                    i = -106873050;
                    break;
                case 161:
                    i = 303903907;
                    break;
                case 162:
                    i = -1507442419;
                    break;
                case 163:
                    i = 2002416822;
                    break;
                case 164:
                    i = -1189987103;
                    break;
                case 165:
                    i = -1799254914;
                    break;
                case 166:
                    i = -2049012606;
                    break;
                case 167:
                    i = 994470815;
                    break;
                case 168:
                    i = 1792089409;
                    break;
                case 169:
                    i = -1421163744;
                    break;
                case 170:
                    i = -1294549916;
                    break;
                case 171:
                    i = 67110380;
                    break;
                case 172:
                    i = 13700619;
                    break;
                case 173:
                    i = 278914725;
                    break;
                case 174:
                    i = 301914250;
                    break;
                case 175:
                    i = -435035541;
                    break;
                case 176:
                    i = -354742055;
                    break;
                case 177:
                    i = -1646001220;
                    break;
                case 178:
                    i = -1966561313;
                    break;
                case 179:
                    i = -1725600926;
                    break;
                case 180:
                    i = -930318743;
                    break;
                case 181:
                    i = -1393579069;
                    break;
                case 182:
                    i = 1454924375;
                    break;
                case 183:
                    i = 1783714564;
                    break;
                case 184:
                    i = 201473061;
                    break;
                case 185:
                    i = -1491956781;
                    break;
                case 186:
                    i = 545982058;
                    break;
                case 187:
                    i = -1588970096;
                    break;
                case 188:
                    i = -1317480153;
                    break;
                case 189:
                    i = -1074394153;
                    break;
                case 190:
                    i = 549230896;
                    break;
                case 191:
                    i = 1085044909;
                    break;
                case 192:
                    i = 981371126;
                    break;
                case 193:
                    i = -1062016906;
                    break;
                case 194:
                    i = 18407506;
                    break;
                case 195:
                    i = -510589360;
                    break;
                case 196:
                    i = -858781954;
                    break;
                case 197:
                    i = 767111389;
                    break;
                case 198:
                    i = -492485816;
                    break;
                case 199:
                    i = -15769679;
                    break;
                case 200:
                    i = 2077643869;
                    break;
                case 201:
                    i = 1279995909;
                    break;
                case 202:
                    i = -2133135013;
                    break;
                case 203:
                    i = 712028690;
                    break;
                case 204:
                    i = -767690588;
                    break;
                case 205:
                    i = -1086248041;
                    break;
                case 206:
                    i = 1997829894;
                    break;
                case 207:
                    i = 468745811;
                    break;
                case 208:
                    i = -41499911;
                    break;
                case 209:
                    i = -673914740;
                    break;
                case 210:
                    i = 25321797;
                    break;
                case 211:
                    i = 1630655814;
                    break;
                case 212:
                    i = 32843125;
                    break;
                case 213:
                    i = -611236309;
                    break;
                case 214:
                    i = -701588496;
                    break;
                case 215:
                    i = -112221283;
                    break;
                case 216:
                    i = -130248992;
                    break;
                case 217:
                    i = -2055993269;
                    break;
                case 218:
                    i = -1932617990;
                    break;
                case 219:
                    i = -1579041640;
                    break;
                case 220:
                    i = 164389249;
                    break;
                case 221:
                    i = -485256502;
                    break;
                case 222:
                    i = 1772126658;
                    break;
                case 223:
                    i = 129476743;
                    break;
                case 224:
                    i = 320829496;
                    break;
                case 225:
                    i = 1752550461;
                    break;
                case 226:
                    i = -1332737239;
                    break;
                case 227:
                    i = -995799694;
                    break;
                case 228:
                    i = 252202517;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 191942870;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 514032174;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -791869763;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1594738194;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1529884701;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 8011687;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1150664522;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -793618277;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1626429352;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 296860350;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1613965272;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -955707023;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -358794190;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -493439919;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1636898143;
                    break;
                case 244:
                    i = -1331736956;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -257019544;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1277408679;
                    break;
                case 247:
                    i = -791504427;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -598157016;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -171220620;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1399518609;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1504213123;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1401387461;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 686081135;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1779061713;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1144389854;
                    break;
                default:
                    i = 354464536;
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
            Object[] objArr = new Object[2];
            L = objArr;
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

    public void ak() {
        this.K = this.J;
    }

    public boolean aq(Enum mode) {
        return al() == mode;
    }

    public Enum ar() {
        return this.J;
    }

    public void aj() {
        this.K = a.a.a.b.a.b.b.b(this.K);
        if (this.u) {
            this.t.run();
        }
    }

    @Override // a.a.a.b.a.b.a
    /* JADX INFO: renamed from: ap, reason: merged with bridge method [inline-methods] */
    public i l(String chinese) {
        super.l(chinese);
        return this;
    }

    public void am(Enum value) {
        this.K = value;
    }

    public i(String name, Enum defaultValue, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.t = null;
        this.u = false;
        this.K = defaultValue;
        this.J = defaultValue;
    }

    public void an(String value) {
        for (Enum r0 : (Enum[]) this.K.getDeclaringClass().getEnumConstants()) {
            if (r0.name().equalsIgnoreCase(value)) {
                this.K = r0;
                if (this.u) {
                    this.t.run();
                }
            }
        }
    }

    private static Object as(char c) {
        return ((Object[]) L)[c];
    }
}
