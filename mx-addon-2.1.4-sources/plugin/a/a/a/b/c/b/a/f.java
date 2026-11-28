package a.a.a.b.c.b.a;

import a.a.a.a.b.a.o;
import a.a.a.a.b.a.t;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.c.a.l;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/b/a/f.class */
public class f extends a.a.a.b.c.b.b {
    private final o yS;
    private final o In;
    private boolean NI;
    private String NH;
    private static final String NJ;
    static Object NK;

    @Override // a.a.a.b.c.b.b
    public int sy() {
        if (!C0170k.lH().mc()) {
            return (int) (a.a.a.b.c.b.b.Bh.field_1772.method_1727((String) Da((char) (-894500864))) + 4.0f + (this.NH.isEmpty() ? l.f189a.Y((String) Da((char) (-183435263))) : l.f189a.Y(this.NH)));
        }
        if (this.yV > 0) {
            return this.yV;
        }
        return 180;
    }

    public void CV(boolean focused) {
        this.NI = focused;
    }

    public void CY() {
        this.NH = (String) Da((char) (-797245438));
        this.NI = false;
    }

    public boolean sJ(int mouseX, int mouseY) {
        if (C0170k.lH().mc()) {
            float fSy = sy() / 2.0f;
            return ((float) mouseX) >= this.U - fSy && ((float) mouseX) <= this.U + fSy && ((float) mouseY) >= this.V && ((float) mouseY) <= this.V + ((float) this.yW);
        }
        float fMethod_1727 = a.a.a.b.c.b.b.Bh.field_1772.method_1727((String) Da((char) (-98631680))) + 4.0f + (this.NH.isEmpty() ? l.f189a.Y((String) Da((char) (-1337262079))) : l.f189a.Y(this.NH));
        return ((float) mouseX) >= this.U - (fMethod_1727 / 2.0f) && ((float) mouseX) <= this.U + (fMethod_1727 / 2.0f) && ((float) mouseY) >= this.V && ((float) mouseY) <= this.V + ((float) this.yW);
    }

    static {
        int i;
        byte[] bytes = "ê¶0 þ\u0014Àëm3â§Àg2ÍÅI_\u008aNI\u009d}\u009dyè\\³\u009aò0Òß\u000fHí íÆoêâi\u0084\u0014Ö[½lØs_\u0083\u008a+ü2°]=\fÚÁ±Ã¢ý\u009fêz1".getBytes("ISO_8859_1");
        byte[] bytes2 = "8oí8½1\u0012\u0016".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 848462189;
                    break;
                case 1:
                    i = 1655759567;
                    break;
                case 2:
                    i = -1733449528;
                    break;
                case 3:
                    i = 671893096;
                    break;
                case 4:
                    i = -343229181;
                    break;
                case 5:
                    i = -501873483;
                    break;
                case 6:
                    i = -1366874092;
                    break;
                case 7:
                    i = 111235358;
                    break;
                case 8:
                    i = -178207639;
                    break;
                case 9:
                    i = -2042492475;
                    break;
                case 10:
                    i = -1163059140;
                    break;
                case 11:
                    i = -1739361074;
                    break;
                case 12:
                    i = 378249298;
                    break;
                case 13:
                    i = 2042235814;
                    break;
                case 14:
                    i = -2104371980;
                    break;
                case 15:
                    i = -1716314153;
                    break;
                case 16:
                    i = -1073606306;
                    break;
                case 17:
                    i = -1599252319;
                    break;
                case 18:
                    i = 601008833;
                    break;
                case 19:
                    i = -63477574;
                    break;
                case 20:
                    i = 1346278336;
                    break;
                case 21:
                    i = -385837152;
                    break;
                case 22:
                    i = -1361239101;
                    break;
                case 23:
                    i = -1317053796;
                    break;
                case 24:
                    i = -1538437615;
                    break;
                case 25:
                    i = -925649600;
                    break;
                case 26:
                    i = -25679632;
                    break;
                case 27:
                    i = 1263092202;
                    break;
                case 28:
                    i = 628608647;
                    break;
                case 29:
                    i = -816658996;
                    break;
                case 30:
                    i = 767696395;
                    break;
                case 31:
                    i = -2126504535;
                    break;
                case 32:
                    i = 2096930493;
                    break;
                case 33:
                    i = 269425132;
                    break;
                case 34:
                    i = 2016975540;
                    break;
                case 35:
                    i = -1559316156;
                    break;
                case 36:
                    i = -1115735480;
                    break;
                case 37:
                    i = -417386124;
                    break;
                case 38:
                    i = -312040698;
                    break;
                case 39:
                    i = -1339354137;
                    break;
                case 40:
                    i = -172037584;
                    break;
                case 41:
                    i = 555305309;
                    break;
                case 42:
                    i = -266152236;
                    break;
                case 43:
                    i = -423360690;
                    break;
                case 44:
                    i = 2011789871;
                    break;
                case 45:
                    i = 249930319;
                    break;
                case 46:
                    i = 941025001;
                    break;
                case 47:
                    i = -211386894;
                    break;
                case 48:
                    i = -2033653183;
                    break;
                case 49:
                    i = -408757327;
                    break;
                case 50:
                    i = -2209497;
                    break;
                case 51:
                    i = -762412389;
                    break;
                case 52:
                    i = -866550181;
                    break;
                case 53:
                    i = 329771778;
                    break;
                case 54:
                    i = 983694628;
                    break;
                case 55:
                    i = -273939828;
                    break;
                case 56:
                    i = -565720532;
                    break;
                case 57:
                    i = 1750371633;
                    break;
                case 58:
                    i = 1710476857;
                    break;
                case 59:
                    i = 292167961;
                    break;
                case 60:
                    i = -357781489;
                    break;
                case 61:
                    i = -434489617;
                    break;
                case 62:
                    i = -1609860497;
                    break;
                case 63:
                    i = 1552110341;
                    break;
                case 64:
                    i = 1549228314;
                    break;
                case 65:
                    i = 1848962024;
                    break;
                case 66:
                    i = -1414753467;
                    break;
                case 67:
                    i = -1000619096;
                    break;
                case 68:
                    i = 676572387;
                    break;
                case 69:
                    i = -181631086;
                    break;
                case 70:
                    i = 304355729;
                    break;
                case 71:
                    i = -163668747;
                    break;
                case 72:
                    i = 2019412658;
                    break;
                case 73:
                    i = -1750317523;
                    break;
                case 74:
                    i = 2100890426;
                    break;
                case 75:
                    i = 1890732511;
                    break;
                case 76:
                    i = 1574537391;
                    break;
                case 77:
                    i = 1640473943;
                    break;
                case 78:
                    i = 249265655;
                    break;
                case 79:
                    i = -2027764092;
                    break;
                case 80:
                    i = 552534904;
                    break;
                case 81:
                    i = -1700726145;
                    break;
                case 82:
                    i = 252834725;
                    break;
                case 83:
                    i = 2053145373;
                    break;
                case 84:
                    i = -170152926;
                    break;
                case 85:
                    i = -1596505990;
                    break;
                case 86:
                    i = -363004435;
                    break;
                case 87:
                    i = 862293343;
                    break;
                case 88:
                    i = 1771667613;
                    break;
                case 89:
                    i = 1281754387;
                    break;
                case 90:
                    i = -1748670194;
                    break;
                case 91:
                    i = 649718217;
                    break;
                case 92:
                    i = -1795933315;
                    break;
                case 93:
                    i = -369396448;
                    break;
                case 94:
                    i = 105479901;
                    break;
                case 95:
                    i = 1055612859;
                    break;
                case 96:
                    i = 608092371;
                    break;
                case 97:
                    i = 393604780;
                    break;
                case 98:
                    i = -643690970;
                    break;
                case 99:
                    i = -1558437017;
                    break;
                case 100:
                    i = -262599979;
                    break;
                case 101:
                    i = -2105828355;
                    break;
                case 102:
                    i = 1050698097;
                    break;
                case 103:
                    i = -1225846818;
                    break;
                case 104:
                    i = 1440304046;
                    break;
                case 105:
                    i = 238287509;
                    break;
                case 106:
                    i = -202229241;
                    break;
                case 107:
                    i = -1303418628;
                    break;
                case 108:
                    i = -1624167370;
                    break;
                case 109:
                    i = -1923850564;
                    break;
                case 110:
                    i = 1294565535;
                    break;
                case 111:
                    i = -990029001;
                    break;
                case 112:
                    i = -791528157;
                    break;
                case 113:
                    i = -1221741431;
                    break;
                case 114:
                    i = 934888704;
                    break;
                case 115:
                    i = 1923590234;
                    break;
                case 116:
                    i = 1893927138;
                    break;
                case 117:
                    i = -1971637063;
                    break;
                case 118:
                    i = 1819425813;
                    break;
                case 119:
                    i = -202492109;
                    break;
                case 120:
                    i = -1589090063;
                    break;
                case 121:
                    i = 76989163;
                    break;
                case 122:
                    i = -2010851847;
                    break;
                case 123:
                    i = 640712907;
                    break;
                case 124:
                    i = 417136937;
                    break;
                case 125:
                    i = 414259172;
                    break;
                case 126:
                    i = -743468236;
                    break;
                case 127:
                    i = 1522924161;
                    break;
                case 128:
                    i = 1642792458;
                    break;
                case 129:
                    i = -1510404841;
                    break;
                case 130:
                    i = -484161434;
                    break;
                case 131:
                    i = 91098986;
                    break;
                case 132:
                    i = -828723443;
                    break;
                case 133:
                    i = -562129824;
                    break;
                case 134:
                    i = -1122544383;
                    break;
                case 135:
                    i = 1957184880;
                    break;
                case 136:
                    i = 38402657;
                    break;
                case 137:
                    i = 139671064;
                    break;
                case 138:
                    i = 181937381;
                    break;
                case 139:
                    i = -327383097;
                    break;
                case 140:
                    i = -689395021;
                    break;
                case 141:
                    i = -1204606155;
                    break;
                case 142:
                    i = -2004722860;
                    break;
                case 143:
                    i = 1749471056;
                    break;
                case 144:
                    i = 29203914;
                    break;
                case 145:
                    i = -434151613;
                    break;
                case 146:
                    i = -322199490;
                    break;
                case 147:
                    i = 563649862;
                    break;
                case 148:
                    i = -911679524;
                    break;
                case 149:
                    i = 1778514943;
                    break;
                case 150:
                    i = 879351372;
                    break;
                case 151:
                    i = -1535773912;
                    break;
                case 152:
                    i = -1538776769;
                    break;
                case 153:
                    i = 1039941337;
                    break;
                case 154:
                    i = 1344943494;
                    break;
                case 155:
                    i = -1956986031;
                    break;
                case 156:
                    i = -845579934;
                    break;
                case 157:
                    i = 513131566;
                    break;
                case 158:
                    i = -678319930;
                    break;
                case 159:
                    i = 47256141;
                    break;
                case 160:
                    i = 823296899;
                    break;
                case 161:
                    i = -470645077;
                    break;
                case 162:
                    i = -2006760331;
                    break;
                case 163:
                    i = 1815031694;
                    break;
                case 164:
                    i = -236954378;
                    break;
                case 165:
                    i = -340380941;
                    break;
                case 166:
                    i = -34482734;
                    break;
                case 167:
                    i = 345556857;
                    break;
                case 168:
                    i = -597227848;
                    break;
                case 169:
                    i = -1500471972;
                    break;
                case 170:
                    i = 1710082690;
                    break;
                case 171:
                    i = 534035135;
                    break;
                case 172:
                    i = 1130179417;
                    break;
                case 173:
                    i = 1876459256;
                    break;
                case 174:
                    i = -877593013;
                    break;
                case 175:
                    i = -650843253;
                    break;
                case 176:
                    i = -1723118531;
                    break;
                case 177:
                    i = 777430011;
                    break;
                case 178:
                    i = 1662920566;
                    break;
                case 179:
                    i = 1726777226;
                    break;
                case 180:
                    i = 973333093;
                    break;
                case 181:
                    i = 1555389200;
                    break;
                case 182:
                    i = -1857950687;
                    break;
                case 183:
                    i = -519805722;
                    break;
                case 184:
                    i = -1323569494;
                    break;
                case 185:
                    i = 1395443396;
                    break;
                case 186:
                    i = 390065306;
                    break;
                case 187:
                    i = -2082176982;
                    break;
                case 188:
                    i = -1597899477;
                    break;
                case 189:
                    i = 1816016498;
                    break;
                case 190:
                    i = 200682968;
                    break;
                case 191:
                    i = -899364542;
                    break;
                case 192:
                    i = -1446268829;
                    break;
                case 193:
                    i = -1596068731;
                    break;
                case 194:
                    i = 1315293258;
                    break;
                case 195:
                    i = -876175136;
                    break;
                case 196:
                    i = 682636168;
                    break;
                case 197:
                    i = -829701200;
                    break;
                case 198:
                    i = -426261729;
                    break;
                case 199:
                    i = 438031931;
                    break;
                case 200:
                    i = -1247263596;
                    break;
                case 201:
                    i = 684763042;
                    break;
                case 202:
                    i = -1063160394;
                    break;
                case 203:
                    i = 1421282119;
                    break;
                case 204:
                    i = 1855109790;
                    break;
                case 205:
                    i = -1734353711;
                    break;
                case 206:
                    i = 769383548;
                    break;
                case 207:
                    i = -1416844083;
                    break;
                case 208:
                    i = -1580820261;
                    break;
                case 209:
                    i = -1938260869;
                    break;
                case 210:
                    i = 1200996979;
                    break;
                case 211:
                    i = 455802110;
                    break;
                case 212:
                    i = 1474962966;
                    break;
                case 213:
                    i = 487894912;
                    break;
                case 214:
                    i = 1421910925;
                    break;
                case 215:
                    i = 1482876307;
                    break;
                case 216:
                    i = -92753000;
                    break;
                case 217:
                    i = 1631157431;
                    break;
                case 218:
                    i = -1651202716;
                    break;
                case 219:
                    i = 1310883286;
                    break;
                case 220:
                    i = 1394003087;
                    break;
                case 221:
                    i = 1628651372;
                    break;
                case 222:
                    i = 354949822;
                    break;
                case 223:
                    i = 43874017;
                    break;
                case 224:
                    i = -412143961;
                    break;
                case 225:
                    i = -1413995145;
                    break;
                case 226:
                    i = 633036371;
                    break;
                case 227:
                    i = 1911485196;
                    break;
                case 228:
                    i = 877706413;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 288042500;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -247331272;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -551328518;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 325594276;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 902799011;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -121721060;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1336903570;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 527845897;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1927667862;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1519840962;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1169407856;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -846335847;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -274187483;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1985552214;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -67893778;
                    break;
                case 244:
                    i = 754132843;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -785455209;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1949948464;
                    break;
                case 247:
                    i = -217677239;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1961294866;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1638421531;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -410169986;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1533251755;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1044515080;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -890518822;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -230103246;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 344302424;
                    break;
                default:
                    i = 679067445;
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
            NK = objArr;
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
        NJ = (String) Da((char) 843120640);
    }

    public f() {
        super((String) Da((char) (-1897791485)));
        this.NH = (String) Da((char) 1787297794);
        this.NI = false;
        this.yS = new o();
        this.In = new o();
    }

    private int CZ() {
        if (l.a()) {
            return (int) l.f189a.aa();
        }
        return 9;
    }

    @Override // a.a.a.b.c.b.b
    public void oj(char typedChar, int keyCode) {
        if (typedChar == '\b') {
            if (this.NH.isEmpty()) {
                return;
            }
            this.NH = this.NH.substring(0, this.NH.length() - 1);
        } else if (typedChar != 27) {
            this.NH += String.valueOf(typedChar);
        }
    }

    @Override // a.a.a.b.c.b.b
    public void cd(class_332 context, int mouseX, int mouseY, float partialTicks) {
        String strSubstring;
        String str;
        boolean zB = l.b();
        if (!C0170k.lH().mc()) {
            float fMethod_1727 = Bh.field_1772.method_1727((String) Da((char) 655949824));
            float fY = this.U - (((fMethod_1727 + 4.0f) + (this.NH.isEmpty() ? l.f189a.Y((String) Da((char) 98631681)) : l.f189a.Y(this.NH))) / 2.0f);
            float f = this.V + ((this.yW - 9.0f) / 2.0f);
            int i = this.NI ? 16777215 : 8947848;
            context.method_51433(Bh.field_1772, (String) Da((char) 1753219072), (int) fY, (int) f, i, zB);
            float f2 = fY + fMethod_1727 + 4.0f;
            float fCZ = this.V + ((this.yW - CZ()) / 2.0f);
            if (this.NH.isEmpty()) {
                if (l.a()) {
                    l.f189a.R(context.method_51448(), (String) Da((char) 81920001), (int) f2, (int) fCZ, i, zB);
                    return;
                } else {
                    context.method_51433(a.a.a.b.c.b.b.Bh.field_1772, (String) Da((char) (-1733951487)), (int) f2, (int) fCZ, i, zB);
                    return;
                }
            }
            if (l.a()) {
                l.f189a.R(context.method_51448(), this.NH, (int) f2, (int) fCZ, i, zB);
                return;
            } else {
                context.method_51433(a.a.a.b.c.b.b.Bh.field_1772, this.NH, (int) f2, (int) fCZ, i, zB);
                return;
            }
        }
        float fSy = sy();
        float f3 = this.U - (fSy / 2.0f);
        float fA = (float) this.yS.a(sJ(mouseX, mouseY) ? 1.0d : 0.0d, 120L, t.gR);
        float fA2 = (float) this.In.a(this.NI ? 1.0d : 0.0d, 140L, t.gR);
        a.a.a.a.b.b.c.ew(context.method_51448(), f3, this.V, fSy, this.yW, 999.0f, 0.18f + (0.06999999f * fA), 6.0f, 1.2f, 0.85f, 0.55f, a.a.a.a.b.b.l.a(a.a.a.a.b.b.i.f45a, a.a.a.a.b.b.i.k, fA2 * 0.12f));
        if (fA2 > 0.001f) {
            a.a.a.a.b.b.c.dV(context.method_51448(), f3, this.V, fSy, this.yW, 999.0f, d.sL(a.a.a.a.b.b.l.d(a.a.a.a.b.b.i.k, Math.round(fA2 * 140.0f))), 20, 0.8f);
        }
        float f4 = f3 + 13.0f;
        float f5 = (this.V + (this.yW / 2.0f)) - 1.0f;
        a.a.a.a.b.b.c.dV(context.method_51448(), f4 - 3.0f, f5 - 3.0f, 6.0f, 6.0f, 3.0f, d.sL(a.a.a.a.b.b.i.i), 16, 1.0f);
        a.a.a.a.b.b.c.dF(context.method_51448(), f4 + 2.2f, f5 + 2.2f, f4 + 5.0f, f5 + 5.0f, d.sL(a.a.a.a.b.b.i.i).getRGB());
        if (!this.NH.isEmpty() || this.NI) {
            strSubstring = this.NH + (this.NI ? h.II() : (String) Da((char) (-1789263870)));
        } else {
            strSubstring = (String) Da((char) (-297533436));
        }
        while (true) {
            str = strSubstring;
            if (str.isEmpty() || oO(str) <= fSy - 37.0f) {
                break;
            } else {
                strSubstring = str.substring(str.offsetByCodePoints(0, 1));
            }
        }
        float fCZ2 = this.V + ((this.yW - CZ()) / 2.0f);
        int rgb = d.sL((!this.NH.isEmpty() || this.NI) ? a.a.a.a.b.b.i.h : a.a.a.a.b.b.i.i).getRGB();
        if ((rgb >>> 24) < 4) {
            return;
        }
        if (l.a()) {
            l.f189a.R(context.method_51448(), str, (int) (f3 + 26.0f), (int) fCZ2, rgb, zB);
        } else {
            context.method_51433(a.a.a.b.c.b.b.Bh.field_1772, str, (int) (f3 + 26.0f), (int) fCZ2, rgb, zB);
        }
    }

    public boolean CU() {
        return this.NI;
    }

    public void CX(String text) {
        this.NH = text;
    }

    @Override // a.a.a.b.c.b.b
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0) {
            this.NI = sJ(mouseX, mouseY);
        }
    }

    public String CW() {
        return this.NH;
    }

    private static Object Da(char c) {
        return ((Object[]) NK)[c];
    }
}
