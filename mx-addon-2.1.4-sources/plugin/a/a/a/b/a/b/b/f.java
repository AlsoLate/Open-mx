package a.a.a.b.a.b.b;

import java.security.MessageDigest;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b/b/f.class */
public class f extends a.a.a.b.a.b.a {
    private boolean u;
    private final double C;
    private double D;
    private Runnable t;
    private final double z;
    private final double A;
    private final double B;
    private String E;
    static Object F;

    static {
        int i;
        byte[] bytes = "\u000b¨v\u008e\u0094²G\u001eGNc\u001b G\u0010Â\u0087ß}¸·mGw?QØFIKô\u001eTfs¶@?Ø\u0018".getBytes("ISO_8859_1");
        byte[] bytes2 = "p3)h¾f\u0096\u0094".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1767121007;
                    break;
                case 1:
                    i = -1521609332;
                    break;
                case 2:
                    i = 1002990264;
                    break;
                case 3:
                    i = -1772780927;
                    break;
                case 4:
                    i = -468445271;
                    break;
                case 5:
                    i = 46319220;
                    break;
                case 6:
                    i = -1080040895;
                    break;
                case 7:
                    i = 1709447982;
                    break;
                case 8:
                    i = 1893771589;
                    break;
                case 9:
                    i = -551225867;
                    break;
                case 10:
                    i = 1757895250;
                    break;
                case 11:
                    i = -670334297;
                    break;
                case 12:
                    i = 410965147;
                    break;
                case 13:
                    i = 1603173127;
                    break;
                case 14:
                    i = 85557598;
                    break;
                case 15:
                    i = -1357056768;
                    break;
                case 16:
                    i = 2112434186;
                    break;
                case 17:
                    i = -2109635292;
                    break;
                case 18:
                    i = -1913284243;
                    break;
                case 19:
                    i = 743349589;
                    break;
                case 20:
                    i = -1216877917;
                    break;
                case 21:
                    i = -1500353657;
                    break;
                case 22:
                    i = -1998113204;
                    break;
                case 23:
                    i = 2056096202;
                    break;
                case 24:
                    i = 212731844;
                    break;
                case 25:
                    i = -167692736;
                    break;
                case 26:
                    i = 485854732;
                    break;
                case 27:
                    i = 1791058732;
                    break;
                case 28:
                    i = -1875950366;
                    break;
                case 29:
                    i = 2128977823;
                    break;
                case 30:
                    i = 46120937;
                    break;
                case 31:
                    i = 1437360828;
                    break;
                case 32:
                    i = 834873668;
                    break;
                case 33:
                    i = 771259939;
                    break;
                case 34:
                    i = -1376858939;
                    break;
                case 35:
                    i = 626263160;
                    break;
                case 36:
                    i = -444653893;
                    break;
                case 37:
                    i = 791806444;
                    break;
                case 38:
                    i = -1579333671;
                    break;
                case 39:
                    i = -1484422883;
                    break;
                case 40:
                    i = 1417321759;
                    break;
                case 41:
                    i = -1205594127;
                    break;
                case 42:
                    i = 215993853;
                    break;
                case 43:
                    i = 382934747;
                    break;
                case 44:
                    i = 101567735;
                    break;
                case 45:
                    i = -1167268368;
                    break;
                case 46:
                    i = 882431425;
                    break;
                case 47:
                    i = 1570092215;
                    break;
                case 48:
                    i = 1875648878;
                    break;
                case 49:
                    i = 1683310522;
                    break;
                case 50:
                    i = 1433765774;
                    break;
                case 51:
                    i = -1185930503;
                    break;
                case 52:
                    i = 326226159;
                    break;
                case 53:
                    i = -731146580;
                    break;
                case 54:
                    i = -1357348322;
                    break;
                case 55:
                    i = -1165459176;
                    break;
                case 56:
                    i = 236202784;
                    break;
                case 57:
                    i = -1423228094;
                    break;
                case 58:
                    i = 441635382;
                    break;
                case 59:
                    i = -268090822;
                    break;
                case 60:
                    i = -665698774;
                    break;
                case 61:
                    i = -1480195333;
                    break;
                case 62:
                    i = -1298496235;
                    break;
                case 63:
                    i = 177904915;
                    break;
                case 64:
                    i = -1522256023;
                    break;
                case 65:
                    i = -1288989401;
                    break;
                case 66:
                    i = -2014210814;
                    break;
                case 67:
                    i = -1030295505;
                    break;
                case 68:
                    i = -759334643;
                    break;
                case 69:
                    i = 1656318659;
                    break;
                case 70:
                    i = -1641606722;
                    break;
                case 71:
                    i = -140315224;
                    break;
                case 72:
                    i = 1381918059;
                    break;
                case 73:
                    i = 1389076435;
                    break;
                case 74:
                    i = -1903702687;
                    break;
                case 75:
                    i = 1104474861;
                    break;
                case 76:
                    i = 1160786306;
                    break;
                case 77:
                    i = -990041941;
                    break;
                case 78:
                    i = 1085471029;
                    break;
                case 79:
                    i = -1258010766;
                    break;
                case 80:
                    i = 878077209;
                    break;
                case 81:
                    i = -1233313619;
                    break;
                case 82:
                    i = 1637506394;
                    break;
                case 83:
                    i = -799211556;
                    break;
                case 84:
                    i = 906412582;
                    break;
                case 85:
                    i = 1958445744;
                    break;
                case 86:
                    i = 2080190219;
                    break;
                case 87:
                    i = 1107904894;
                    break;
                case 88:
                    i = -810435481;
                    break;
                case 89:
                    i = 1645205249;
                    break;
                case 90:
                    i = 120041785;
                    break;
                case 91:
                    i = 868283342;
                    break;
                case 92:
                    i = -1034759601;
                    break;
                case 93:
                    i = -1256156202;
                    break;
                case 94:
                    i = 112267344;
                    break;
                case 95:
                    i = -1888656815;
                    break;
                case 96:
                    i = -176075602;
                    break;
                case 97:
                    i = 486157641;
                    break;
                case 98:
                    i = 1133785803;
                    break;
                case 99:
                    i = 85101624;
                    break;
                case 100:
                    i = 240078822;
                    break;
                case 101:
                    i = 892418186;
                    break;
                case 102:
                    i = 60258063;
                    break;
                case 103:
                    i = 1796469901;
                    break;
                case 104:
                    i = -1584515294;
                    break;
                case 105:
                    i = -111480502;
                    break;
                case 106:
                    i = -356350235;
                    break;
                case 107:
                    i = 1375124678;
                    break;
                case 108:
                    i = 1793896682;
                    break;
                case 109:
                    i = 299638042;
                    break;
                case 110:
                    i = 1390457461;
                    break;
                case 111:
                    i = -1288686555;
                    break;
                case 112:
                    i = 617875621;
                    break;
                case 113:
                    i = 231089547;
                    break;
                case 114:
                    i = -2113821737;
                    break;
                case 115:
                    i = -2120053582;
                    break;
                case 116:
                    i = -47213943;
                    break;
                case 117:
                    i = -763967224;
                    break;
                case 118:
                    i = 1506882525;
                    break;
                case 119:
                    i = 2019528549;
                    break;
                case 120:
                    i = -1163773190;
                    break;
                case 121:
                    i = -1439769931;
                    break;
                case 122:
                    i = 700101878;
                    break;
                case 123:
                    i = -614234191;
                    break;
                case 124:
                    i = 1364956183;
                    break;
                case 125:
                    i = 454609818;
                    break;
                case 126:
                    i = 2086346523;
                    break;
                case 127:
                    i = 1685629373;
                    break;
                case 128:
                    i = 1476328932;
                    break;
                case 129:
                    i = -931127809;
                    break;
                case 130:
                    i = -116864524;
                    break;
                case 131:
                    i = 1586872273;
                    break;
                case 132:
                    i = -920348015;
                    break;
                case 133:
                    i = 210167756;
                    break;
                case 134:
                    i = -1418810863;
                    break;
                case 135:
                    i = -233775256;
                    break;
                case 136:
                    i = 505765355;
                    break;
                case 137:
                    i = 968292004;
                    break;
                case 138:
                    i = 1352948119;
                    break;
                case 139:
                    i = -165061102;
                    break;
                case 140:
                    i = -1050654120;
                    break;
                case 141:
                    i = -845127761;
                    break;
                case 142:
                    i = 973815006;
                    break;
                case 143:
                    i = -1090886414;
                    break;
                case 144:
                    i = 1513662748;
                    break;
                case 145:
                    i = -1735430360;
                    break;
                case 146:
                    i = 768382782;
                    break;
                case 147:
                    i = 1947845013;
                    break;
                case 148:
                    i = -1594759786;
                    break;
                case 149:
                    i = -2038413505;
                    break;
                case 150:
                    i = -1571064662;
                    break;
                case 151:
                    i = -1975719991;
                    break;
                case 152:
                    i = 1703360567;
                    break;
                case 153:
                    i = 1528214628;
                    break;
                case 154:
                    i = 823694467;
                    break;
                case 155:
                    i = 729296776;
                    break;
                case 156:
                    i = -1075154629;
                    break;
                case 157:
                    i = 700770371;
                    break;
                case 158:
                    i = 57010196;
                    break;
                case 159:
                    i = 1011535401;
                    break;
                case 160:
                    i = 183923251;
                    break;
                case 161:
                    i = 1957970147;
                    break;
                case 162:
                    i = -530960592;
                    break;
                case 163:
                    i = 1911297597;
                    break;
                case 164:
                    i = 991374423;
                    break;
                case 165:
                    i = -995150448;
                    break;
                case 166:
                    i = -417544031;
                    break;
                case 167:
                    i = -1368065380;
                    break;
                case 168:
                    i = 1332884586;
                    break;
                case 169:
                    i = -629401255;
                    break;
                case 170:
                    i = -1510155577;
                    break;
                case 171:
                    i = -875898108;
                    break;
                case 172:
                    i = 1433948668;
                    break;
                case 173:
                    i = -1291038495;
                    break;
                case 174:
                    i = 1339442790;
                    break;
                case 175:
                    i = -992008817;
                    break;
                case 176:
                    i = -1669760312;
                    break;
                case 177:
                    i = -472114561;
                    break;
                case 178:
                    i = 864693230;
                    break;
                case 179:
                    i = 136920736;
                    break;
                case 180:
                    i = -27642574;
                    break;
                case 181:
                    i = 1777483;
                    break;
                case 182:
                    i = 595054102;
                    break;
                case 183:
                    i = -730413089;
                    break;
                case 184:
                    i = 1428315891;
                    break;
                case 185:
                    i = -235514984;
                    break;
                case 186:
                    i = 943603757;
                    break;
                case 187:
                    i = 478692368;
                    break;
                case 188:
                    i = 1879746139;
                    break;
                case 189:
                    i = 1910500869;
                    break;
                case 190:
                    i = -908192878;
                    break;
                case 191:
                    i = 1018072954;
                    break;
                case 192:
                    i = -818976469;
                    break;
                case 193:
                    i = 3830950;
                    break;
                case 194:
                    i = -808062884;
                    break;
                case 195:
                    i = 570409378;
                    break;
                case 196:
                    i = -1604016432;
                    break;
                case 197:
                    i = 949495475;
                    break;
                case 198:
                    i = 994831005;
                    break;
                case 199:
                    i = -1828688519;
                    break;
                case 200:
                    i = -2096091059;
                    break;
                case 201:
                    i = -1055897159;
                    break;
                case 202:
                    i = -1459564426;
                    break;
                case 203:
                    i = 1879596697;
                    break;
                case 204:
                    i = 1772908756;
                    break;
                case 205:
                    i = 4199422;
                    break;
                case 206:
                    i = -890637696;
                    break;
                case 207:
                    i = -1132975897;
                    break;
                case 208:
                    i = 115819199;
                    break;
                case 209:
                    i = -1314568254;
                    break;
                case 210:
                    i = -1507786156;
                    break;
                case 211:
                    i = 1934050143;
                    break;
                case 212:
                    i = -411709600;
                    break;
                case 213:
                    i = 777827414;
                    break;
                case 214:
                    i = -1331621485;
                    break;
                case 215:
                    i = -674723436;
                    break;
                case 216:
                    i = 300902605;
                    break;
                case 217:
                    i = 539961782;
                    break;
                case 218:
                    i = -1505568754;
                    break;
                case 219:
                    i = -1996668845;
                    break;
                case 220:
                    i = -2138126897;
                    break;
                case 221:
                    i = 1786487232;
                    break;
                case 222:
                    i = -1260798596;
                    break;
                case 223:
                    i = -391310723;
                    break;
                case 224:
                    i = 1457140442;
                    break;
                case 225:
                    i = 2016779474;
                    break;
                case 226:
                    i = 930499508;
                    break;
                case 227:
                    i = -637824196;
                    break;
                case 228:
                    i = 2083029062;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 739967621;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1743394692;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -879081876;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 2097272312;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1219820446;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 787757383;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -364891293;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -843537805;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -320105912;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -29567390;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 385778544;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -511156989;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1613503712;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -2034665935;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1419491337;
                    break;
                case 244:
                    i = -129182248;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -895569658;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1098580087;
                    break;
                case 247:
                    i = 898985192;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 314451835;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 182922574;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1803662705;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -201145823;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -2025146828;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -676164259;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 105019349;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 865066118;
                    break;
                default:
                    i = 694792865;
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
            Object[] objArr = new Object[1];
            F = objArr;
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

    public f Y(Runnable task) {
        this.t = task;
        this.u = true;
        return this;
    }

    public f(String name, double value, double min, double max, double increment) {
        super(name);
        this.E = (String) aa((char) 15990784);
        this.t = null;
        this.u = false;
        this.D = value;
        this.z = value;
        this.A = min;
        this.B = max;
        this.C = increment;
    }

    public void R(double value) {
        this.D = U() < 0.0d ? value : Math.round(value / U()) * U();
        if (this.u) {
            this.t.run();
        }
    }

    public double U() {
        return this.C;
    }

    public f(String name, double value, double min, double max, BooleanSupplier visibilityIn) {
        this(name, value, min, max, 0.1d, visibilityIn);
    }

    public f(String name, double value, double min, double max, double increment, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.E = (String) aa((char) (-1205207040));
        this.t = null;
        this.u = false;
        this.D = value;
        this.z = value;
        this.A = min;
        this.B = max;
        this.C = increment;
    }

    public double S() {
        return this.A;
    }

    public f X(String suffix) {
        this.E = suffix;
        return this;
    }

    public f(String name, int value, int min, int max) {
        this(name, value, min, max, 1.0d);
    }

    public f(String name, int value, int min, int max, BooleanSupplier visibilityIn) {
        this(name, value, min, max, 1.0d, visibilityIn);
    }

    @Override // a.a.a.b.a.b.a
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public f l(String chinese) {
        super.l(chinese);
        return this;
    }

    public String W() {
        return this.E;
    }

    public int Q() {
        return (int) this.D;
    }

    public double N() {
        return this.z;
    }

    public float P() {
        return (float) this.D;
    }

    public double O() {
        return this.D;
    }

    public f(String name, double value, double min, double max) {
        this(name, value, min, max, 0.1d);
    }

    public double V() {
        return T() - S();
    }

    public double T() {
        return this.B;
    }

    private static Object aa(char c) {
        return ((Object[]) F)[c];
    }
}
