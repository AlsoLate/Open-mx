package a.a.a.b.c.f;

import a.a.a.a.b.a.C0030a;
import a.a.a.a.b.a.w;
import a.a.a.a.b.b.c;
import a.a.a.a.b.b.l;
import a.a.a.b.a.a.i.C0170k;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/f/b.class */
public class b {
    private float o;
    private float i;
    private final String g;
    private float l;
    private boolean t = true;
    private float k;
    private boolean q;
    private boolean r;
    private float j;
    private boolean p;
    private float m;
    private final class_2960 h;
    private float n;
    private boolean s;
    static Object u;

    protected float k() {
        return this.i;
    }

    public boolean v() {
        return this.t;
    }

    protected void u(float maxElementsHeight) {
        this.o = maxElementsHeight;
    }

    protected float s() {
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(int i) {
        if (this.q) {
            this.m += i * 2;
            this.m = C0030a.a(this.m, (-this.o) + (q() - 40.0f), 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(int keyCode, int scanCode, int modifiers) {
    }

    protected float o() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d(char key, int keyCode) {
    }

    protected void r(float height) {
        this.l = height;
    }

    protected float q() {
        return this.l;
    }

    protected void n(float y) {
        this.j = y;
    }

    protected b(float x, float y, float width, float height) {
        l(x);
        n(y);
        p(width);
        r(height);
        this.g = (String) y((char) (-735248384));
        this.h = null;
    }

    protected void l(float x) {
        this.i = x;
    }

    protected void p(float width) {
        this.k = width;
    }

    public void j(double mouseX, double mouseY, int button) {
        this.p = false;
        this.r = false;
        this.s = false;
        a.h = null;
    }

    public class_2960 x() {
        return this.h;
    }

    protected float m() {
        return this.j;
    }

    public void w(boolean visible) {
        this.t = visible;
    }

    protected void t() {
        this.n = 0.0f;
        this.m = 0.0f;
    }

    protected void a(class_332 context, int mouseX, int mouseY) {
        this.n = w.uV(this.n, this.m, 12.0f);
        Color color = new Color(-983868581, true);
        RenderSystem.enableBlend();
        c.dH(context.method_51448(), this.i, this.j, this.k + 10.0f, this.l, -1072689136);
        c.dI(context.method_51448(), this.i + 0.5f, this.j, this.k + 9.0f, 16.0f, new Color(1593835520, true));
        Color colorLV = C0170k.lH().lV((((double) this.i) + ((double) this.j)) / 20.0d);
        c.dB(context.method_51448(), this.i + 2.0f, this.j + 16.0f, ((this.i + 2.0f) + (this.k / 2.0f)) - 2.0f, this.j + 16.5f, l.d(colorLV, 0), colorLV);
        c.dB(context.method_51448(), ((this.i + 2.0f) + (this.k / 2.0f)) - 2.0f, this.j + 16.0f, ((this.i + 2.0f) + this.k) - 4.0f, this.j + 16.5f, colorLV, l.d(colorLV, 0));
        a.a.a.c.a.l.f189a.P(context.method_51448(), this.g, this.i + 4.0f, this.j + 5.5f, -1);
        c.dG(context.method_51448(), (this.i + this.k) - 4.0f, this.j + 3.0f, 10.0f, 10.0f, c.dM((double) mouseX, (double) mouseY, (double) ((this.i + this.k) - 4.0f), (double) (this.j + 3.0f), 10.0d, 10.0d) ? new Color(-982026377, true) : new Color(-984131753, true), color);
        float fQ = (q() - 35.0f) / this.o;
        c.dG(context.method_51448(), this.i + this.k, this.j + 19.0f, 6.0f, q() - 34.0f, c.dM((double) mouseX, (double) mouseY, (double) (this.i + this.k), (double) (this.j + 19.0f), 6.0d, (double) (q() - 34.0f)) ? new Color(1595085587, true) : new Color(1593835520, true), color);
        c.dI(context.method_51448(), this.i + this.k, Math.max((this.j + 19.0f) - (this.m * fQ), this.j + 19.0f), 6.0f, Math.min((q() - 34.0f) * fQ, q() - 34.0f), new Color(-1590611663, true));
        c.dF(context.method_51448(), (this.i + this.k) - 2.0f, this.j + 5.0f, this.i + this.k + 4.0f, this.j + 11.0f, -1);
        c.dF(context.method_51448(), (this.i + this.k) - 2.0f, this.j + 11.0f, this.i + this.k + 4.0f, this.j + 5.0f, -1);
        RenderSystem.disableBlend();
        if (this.s) {
            this.m = -((((mouseY - this.j) - 19.0f) / (q() - 34.0f)) * this.o);
            this.m = C0030a.a(this.m, (-this.o) + (q() - 40.0f), 0.0f);
        }
        this.q = c.dM(mouseX, mouseY, k(), m(), o(), q());
        c.dF(context.method_51448(), k() + o(), (m() + q()) - 3.0f, k() + o() + 7.0f, (m() + q()) - 10.0f, color.getRGB());
        c.dF(context.method_51448(), k() + o() + 5.0f, (m() + q()) - 3.0f, k() + o() + 7.0f, (m() + q()) - 5.0f, color.getRGB());
    }

    static {
        int i;
        byte[] bytes = "\u008fÕæDãÜ!$\u0084\u0003,\u000f³«Åù?·Ä\u0018h²Rªu+Ê1ÿY\u007fÀÑ6$¡\\7Å®".getBytes("ISO_8859_1");
        byte[] bytes2 = "«W\u0086ç¦Å³È".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1025427153;
                    break;
                case 1:
                    i = -1836128686;
                    break;
                case 2:
                    i = 2080066700;
                    break;
                case 3:
                    i = 1198416098;
                    break;
                case 4:
                    i = 1784830203;
                    break;
                case 5:
                    i = -750982001;
                    break;
                case 6:
                    i = -1324144101;
                    break;
                case 7:
                    i = 880892801;
                    break;
                case 8:
                    i = -2015379729;
                    break;
                case 9:
                    i = -1286710539;
                    break;
                case 10:
                    i = 919044426;
                    break;
                case 11:
                    i = 139862992;
                    break;
                case 12:
                    i = -2001121993;
                    break;
                case 13:
                    i = 718258972;
                    break;
                case 14:
                    i = 2131190259;
                    break;
                case 15:
                    i = -1377916381;
                    break;
                case 16:
                    i = 1633628774;
                    break;
                case 17:
                    i = -1552718238;
                    break;
                case 18:
                    i = 2035519910;
                    break;
                case 19:
                    i = -1021773442;
                    break;
                case 20:
                    i = -503917666;
                    break;
                case 21:
                    i = 52460273;
                    break;
                case 22:
                    i = 321978124;
                    break;
                case 23:
                    i = -927280677;
                    break;
                case 24:
                    i = -1055389513;
                    break;
                case 25:
                    i = -884805171;
                    break;
                case 26:
                    i = 1402428924;
                    break;
                case 27:
                    i = -256838350;
                    break;
                case 28:
                    i = -908968732;
                    break;
                case 29:
                    i = -116025303;
                    break;
                case 30:
                    i = 900179188;
                    break;
                case 31:
                    i = -211441808;
                    break;
                case 32:
                    i = -2062664419;
                    break;
                case 33:
                    i = 1312613760;
                    break;
                case 34:
                    i = -1283626589;
                    break;
                case 35:
                    i = 1826117979;
                    break;
                case 36:
                    i = 1650119891;
                    break;
                case 37:
                    i = -777455574;
                    break;
                case 38:
                    i = -1213644034;
                    break;
                case 39:
                    i = 785030413;
                    break;
                case 40:
                    i = 1316979036;
                    break;
                case 41:
                    i = -2095476786;
                    break;
                case 42:
                    i = -904812835;
                    break;
                case 43:
                    i = 1122290644;
                    break;
                case 44:
                    i = -535697982;
                    break;
                case 45:
                    i = 1074197001;
                    break;
                case 46:
                    i = -690288972;
                    break;
                case 47:
                    i = 955709507;
                    break;
                case 48:
                    i = -1325420856;
                    break;
                case 49:
                    i = -748742218;
                    break;
                case 50:
                    i = -355530383;
                    break;
                case 51:
                    i = -392093783;
                    break;
                case 52:
                    i = 415768633;
                    break;
                case 53:
                    i = -1162438466;
                    break;
                case 54:
                    i = -339336653;
                    break;
                case 55:
                    i = 1022863682;
                    break;
                case 56:
                    i = -1824682997;
                    break;
                case 57:
                    i = -1216280056;
                    break;
                case 58:
                    i = 1544944399;
                    break;
                case 59:
                    i = -1838698492;
                    break;
                case 60:
                    i = -1806154555;
                    break;
                case 61:
                    i = 836568404;
                    break;
                case 62:
                    i = 20602189;
                    break;
                case 63:
                    i = -445601537;
                    break;
                case 64:
                    i = 271182173;
                    break;
                case 65:
                    i = 1891360105;
                    break;
                case 66:
                    i = -1491758582;
                    break;
                case 67:
                    i = -1308669914;
                    break;
                case 68:
                    i = 1603870528;
                    break;
                case 69:
                    i = -387074625;
                    break;
                case 70:
                    i = 1031828297;
                    break;
                case 71:
                    i = 965731601;
                    break;
                case 72:
                    i = -2072313750;
                    break;
                case 73:
                    i = 1444849043;
                    break;
                case 74:
                    i = -1263430028;
                    break;
                case 75:
                    i = -1610836218;
                    break;
                case 76:
                    i = -752820591;
                    break;
                case 77:
                    i = -296094206;
                    break;
                case 78:
                    i = 2038844432;
                    break;
                case 79:
                    i = 1044237487;
                    break;
                case 80:
                    i = 969289370;
                    break;
                case 81:
                    i = 108314732;
                    break;
                case 82:
                    i = 1815045560;
                    break;
                case 83:
                    i = -441827869;
                    break;
                case 84:
                    i = 1488169414;
                    break;
                case 85:
                    i = -1408147004;
                    break;
                case 86:
                    i = -43058456;
                    break;
                case 87:
                    i = -273854183;
                    break;
                case 88:
                    i = 1302985547;
                    break;
                case 89:
                    i = -1795056105;
                    break;
                case 90:
                    i = -1749838436;
                    break;
                case 91:
                    i = -1682348658;
                    break;
                case 92:
                    i = -76049588;
                    break;
                case 93:
                    i = -739939919;
                    break;
                case 94:
                    i = 489721785;
                    break;
                case 95:
                    i = -911371030;
                    break;
                case 96:
                    i = 146959122;
                    break;
                case 97:
                    i = -750742448;
                    break;
                case 98:
                    i = -1982172128;
                    break;
                case 99:
                    i = -667097005;
                    break;
                case 100:
                    i = 944232299;
                    break;
                case 101:
                    i = 2065823462;
                    break;
                case 102:
                    i = 1529462700;
                    break;
                case 103:
                    i = -1084288892;
                    break;
                case 104:
                    i = -698241290;
                    break;
                case 105:
                    i = 773505283;
                    break;
                case 106:
                    i = 1593135064;
                    break;
                case 107:
                    i = 884017842;
                    break;
                case 108:
                    i = 348219858;
                    break;
                case 109:
                    i = -1863511089;
                    break;
                case 110:
                    i = -908504630;
                    break;
                case 111:
                    i = 892230538;
                    break;
                case 112:
                    i = 1934035849;
                    break;
                case 113:
                    i = 826606297;
                    break;
                case 114:
                    i = -1145663644;
                    break;
                case 115:
                    i = 185712385;
                    break;
                case 116:
                    i = -52243216;
                    break;
                case 117:
                    i = -79714168;
                    break;
                case 118:
                    i = -1591647986;
                    break;
                case 119:
                    i = 1245083335;
                    break;
                case 120:
                    i = -1228001232;
                    break;
                case 121:
                    i = -1481116049;
                    break;
                case 122:
                    i = -1705598421;
                    break;
                case 123:
                    i = 658606382;
                    break;
                case 124:
                    i = 1213818000;
                    break;
                case 125:
                    i = -1903605345;
                    break;
                case 126:
                    i = 1589671323;
                    break;
                case 127:
                    i = -2140359865;
                    break;
                case 128:
                    i = -1890532002;
                    break;
                case 129:
                    i = 2087982195;
                    break;
                case 130:
                    i = 242988391;
                    break;
                case 131:
                    i = 1346558011;
                    break;
                case 132:
                    i = -1848267914;
                    break;
                case 133:
                    i = -1001319989;
                    break;
                case 134:
                    i = 1424645416;
                    break;
                case 135:
                    i = -1657267139;
                    break;
                case 136:
                    i = 1739870379;
                    break;
                case 137:
                    i = -217854020;
                    break;
                case 138:
                    i = -412204417;
                    break;
                case 139:
                    i = 990252252;
                    break;
                case 140:
                    i = 1006718120;
                    break;
                case 141:
                    i = -1922723718;
                    break;
                case 142:
                    i = 1026222498;
                    break;
                case 143:
                    i = 1851161402;
                    break;
                case 144:
                    i = 828272613;
                    break;
                case 145:
                    i = -1955739091;
                    break;
                case 146:
                    i = -1083939467;
                    break;
                case 147:
                    i = 785249902;
                    break;
                case 148:
                    i = -1729095177;
                    break;
                case 149:
                    i = -596785887;
                    break;
                case 150:
                    i = 1090283520;
                    break;
                case 151:
                    i = -114234766;
                    break;
                case 152:
                    i = -1157013793;
                    break;
                case 153:
                    i = -376890092;
                    break;
                case 154:
                    i = 1441664121;
                    break;
                case 155:
                    i = -512953240;
                    break;
                case 156:
                    i = 707167608;
                    break;
                case 157:
                    i = -1913836079;
                    break;
                case 158:
                    i = -323225002;
                    break;
                case 159:
                    i = 2097278375;
                    break;
                case 160:
                    i = -768423015;
                    break;
                case 161:
                    i = 1675995455;
                    break;
                case 162:
                    i = 181136576;
                    break;
                case 163:
                    i = -673408423;
                    break;
                case 164:
                    i = 1485790906;
                    break;
                case 165:
                    i = 588046269;
                    break;
                case 166:
                    i = -1394231451;
                    break;
                case 167:
                    i = -1703990409;
                    break;
                case 168:
                    i = -367066757;
                    break;
                case 169:
                    i = 1924824188;
                    break;
                case 170:
                    i = -306490771;
                    break;
                case 171:
                    i = -437131113;
                    break;
                case 172:
                    i = -721756454;
                    break;
                case 173:
                    i = 1555806187;
                    break;
                case 174:
                    i = -926769972;
                    break;
                case 175:
                    i = -445076904;
                    break;
                case 176:
                    i = -1465230699;
                    break;
                case 177:
                    i = 327960771;
                    break;
                case 178:
                    i = 520140973;
                    break;
                case 179:
                    i = 1043338672;
                    break;
                case 180:
                    i = -1962866557;
                    break;
                case 181:
                    i = 620205109;
                    break;
                case 182:
                    i = 1223840582;
                    break;
                case 183:
                    i = 551526485;
                    break;
                case 184:
                    i = -966588594;
                    break;
                case 185:
                    i = 1518200041;
                    break;
                case 186:
                    i = 733688234;
                    break;
                case 187:
                    i = -520362573;
                    break;
                case 188:
                    i = -1319019679;
                    break;
                case 189:
                    i = 1548854168;
                    break;
                case 190:
                    i = -612712136;
                    break;
                case 191:
                    i = 1684459940;
                    break;
                case 192:
                    i = 614803510;
                    break;
                case 193:
                    i = -696458080;
                    break;
                case 194:
                    i = -1471502911;
                    break;
                case 195:
                    i = 548509007;
                    break;
                case 196:
                    i = 205113750;
                    break;
                case 197:
                    i = 301973413;
                    break;
                case 198:
                    i = -1840813544;
                    break;
                case 199:
                    i = 2039383693;
                    break;
                case 200:
                    i = -642568096;
                    break;
                case 201:
                    i = 565984214;
                    break;
                case 202:
                    i = -1974281965;
                    break;
                case 203:
                    i = 1583304326;
                    break;
                case 204:
                    i = -424735238;
                    break;
                case 205:
                    i = 1695340565;
                    break;
                case 206:
                    i = 1279435806;
                    break;
                case 207:
                    i = -861009785;
                    break;
                case 208:
                    i = 939827039;
                    break;
                case 209:
                    i = -198250680;
                    break;
                case 210:
                    i = -1423618414;
                    break;
                case 211:
                    i = 421934599;
                    break;
                case 212:
                    i = -1562360989;
                    break;
                case 213:
                    i = -847612692;
                    break;
                case 214:
                    i = -1267557651;
                    break;
                case 215:
                    i = 1787605566;
                    break;
                case 216:
                    i = -2092628958;
                    break;
                case 217:
                    i = 1375002781;
                    break;
                case 218:
                    i = 1788601681;
                    break;
                case 219:
                    i = -394003039;
                    break;
                case 220:
                    i = 4184884;
                    break;
                case 221:
                    i = -731563195;
                    break;
                case 222:
                    i = 96739017;
                    break;
                case 223:
                    i = -1529048742;
                    break;
                case 224:
                    i = 448616696;
                    break;
                case 225:
                    i = -68444962;
                    break;
                case 226:
                    i = -1582407954;
                    break;
                case 227:
                    i = 463386;
                    break;
                case 228:
                    i = 1638652153;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1384026549;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 762136750;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 574134240;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1579261826;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 483738134;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -213081051;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1764709077;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1843353921;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 611141117;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 2031218737;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1351112929;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1996285471;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1237808645;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 289923211;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 914183399;
                    break;
                case 244:
                    i = 1578598036;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -454604249;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1189877180;
                    break;
                case 247:
                    i = 1793809797;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 2117435948;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1356097917;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1168871900;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1863171113;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 805671410;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1533637828;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1564927401;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -2037513285;
                    break;
                default:
                    i = 711175398;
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
            u = objArr;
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(double mouseX, double mouseY, int button) {
        if (c.dM(mouseX, mouseY, (this.i + this.k) - 4.0f, this.j + 3.0f, 10.0d, 10.0d)) {
            w(false);
            return;
        }
        if (c.dM(mouseX, mouseY, this.i, this.j, this.k, 10.0d)) {
            if (a.h == null) {
                this.p = true;
            }
            if (a.h == null) {
                a.h = this;
            }
            a.g = this;
            return;
        }
        if (c.dM(mouseX, mouseY, this.i + this.k, (this.j + this.l) - 10.0f, 10.0d, 10.0d)) {
            a.g = this;
            this.r = true;
        } else if (c.dM(mouseX, mouseY, this.i + this.k, this.j + 19.0f, 6.0d, q() - 34.0f)) {
            a.g = this;
            this.s = true;
        }
    }

    private static Object y(char c) {
        return ((Object[]) u)[c];
    }
}
