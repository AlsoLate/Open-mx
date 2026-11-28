package a.a.a.b.c.b;

import a.a.a.a.b.a.o;
import a.a.a.a.b.a.t;
import a.a.a.a.b.b.c;
import a.a.a.a.b.b.l;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.EnumC0171l;
import a.a.a.b.a.h;
import a.a.a.b.c.b.a.d;
import a.a.a.b.c.b.a.k;
import a.a.a.b.c.i;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/b/a.class */
public class a extends a.a.a.b.a {
    private boolean yY;
    private int yW;
    private final List yH;
    private final o yQ;
    private final o yS;
    private int yK;
    protected class_332 yJ;
    private boolean yX;
    private final o yR;
    private int yV;
    public boolean yI;
    private int yL;
    private boolean kP;
    private int yU;
    private float yP;
    public float yM;
    private float yO;
    public float yN;
    private final h bs;
    private int yT;
    private final o qp;
    static Object yZ;

    private void so(int mouseX, int mouseY) {
        if (this.yI) {
            this.yK = this.yT + mouseX;
            this.yL = this.yU + mouseY;
            this.yM = this.yK;
            this.yN = this.yL;
        }
    }

    public void sx(int y) {
        this.yL = y;
    }

    public void sA(int height) {
        this.yW = height;
    }

    protected double sq() {
        return ((double) sv()) / 10.0d;
    }

    public h aZ() {
        return this.bs;
    }

    public int sy() {
        return this.yV;
    }

    public void lk(boolean open) {
        this.kP = open;
    }

    public final List sH() {
        return this.yH;
    }

    public void oa(int mouseX, int mouseY, int releaseButton) {
        if (releaseButton == 0) {
            this.yI = false;
            this.yM = this.yK;
            this.yN = this.yL;
        }
        if (this.kP) {
            sH().forEach(item -> {
                item.oa(mouseX, mouseY, releaseButton);
            });
        }
    }

    public int sw() {
        return this.yL;
    }

    public int sv() {
        return (int) (this.yN + this.yP);
    }

    public void sC(boolean hidden) {
        this.yX = hidden;
    }

    protected void sM(String text, double x, double y, Color color) {
        sN(text, x, y, color.hashCode());
    }

    private static Color sL(Color color) {
        return l.d(color, Math.round(color.getAlpha() * C0170k.lH().mk() * c.es()));
    }

    private float sK() {
        if (this.yY) {
            return 0.0f;
        }
        float fKD = 0.0f;
        for (k kVar : sH()) {
            if (!kVar.sB()) {
                kVar.ce();
                kVar.Xm = kVar.KE() * kVar.mG.a(kVar.Xl ? 1.0d : 0.0d, 200L, t.gR);
                fKD += kVar.KD() + 1.5f + ((float) kVar.Xm);
            }
        }
        return fKD;
    }

    public void sG() {
        this.qp.b();
    }

    public boolean sD() {
        return this.yY;
    }

    public a(String name, h category, int x, int y, boolean open) {
        super(name);
        this.yH = new ArrayList();
        this.yQ = new o();
        this.yR = new o();
        this.qp = new o();
        this.yS = new o();
        this.yX = false;
        this.yY = false;
        this.bs = category;
        su(x);
        sx(y);
        this.yM = this.yK;
        this.yN = this.yL;
        if (C0170k.lH() != null) {
            sz(C0170k.lH().lA.Q());
            sA(C0170k.lH().mf() + 5);
        } else {
            sz(93);
            sA(18);
        }
        this.kP = open;
        sn();
    }

    private boolean sJ(int mouseX, int mouseY) {
        int iQ = C0170k.lH().lB.Q();
        int iRound = Math.round(ss() + ((sy() - iQ) / 2.0f));
        int iSv = sv();
        return mouseX >= iRound && mouseX <= iRound + iQ && mouseY >= iSv && mouseY <= iSv + (lj() - 5);
    }

    public void sp() {
        if (C0170k.lH().lL.u() && !this.yI) {
            int iMax = Math.max(1, C0170k.lH().lM.Q());
            t tVar = (t) C0170k.lH().lN.al();
            this.yM = (float) this.yQ.a(this.yK, iMax, tVar);
            this.yN = (float) this.yR.a(this.yL, iMax, tVar);
            return;
        }
        this.yM = this.yK;
        this.yN = this.yL;
        this.yQ.b = this.yK;
        this.yQ.c = this.yK;
        this.yR.b = this.yL;
        this.yR.c = this.yL;
    }

    protected void sN(String text, double x, double y, int color) {
        if (!C0170k.lH().mc() || (color >>> 24) >= 4) {
            boolean zB = a.a.a.c.a.l.b();
            if (a.a.a.c.a.l.a()) {
                a.a.a.c.a.l.f189a.R(this.yJ.method_51448(), text, (int) x, (int) y, color, zB);
            } else {
                this.yJ.method_51433(Bh.field_1772, text, (int) x, (int) y, color, zB);
            }
        }
    }

    public boolean sB() {
        return this.yX;
    }

    public int lj() {
        C0170k c0170kLH = C0170k.lH();
        return (c0170kLH == null || !c0170kLH.mc()) ? this.yW : Math.max(this.yW, c0170kLH.mf() + 5);
    }

    public void sE(boolean filtered) {
        this.yY = filtered;
    }

    public void su(int x) {
        this.yK = x;
    }

    public void oj(char typedChar, int keyCode) {
        if (this.kP) {
            sH().forEach(item -> {
                item.oj(typedChar, keyCode);
            });
        }
    }

    public void ok(int key) {
        if (this.kP) {
            sH().forEach(item -> {
                item.ok(key);
            });
        }
    }

    public int ss() {
        return (int) (this.yM + this.yO);
    }

    public void sr(k button) {
        this.yH.add(button);
    }

    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton != 0 || !sJ(mouseX, mouseY)) {
            if (mouseButton == 1 && sJ(mouseX, mouseY)) {
                this.kP = !this.kP;
                b.uv();
                return;
            } else {
                if (this.kP) {
                    sH().forEach(item -> {
                        item.cf(mouseX, mouseY, mouseButton);
                    });
                    return;
                }
                return;
            }
        }
        if (C0170k.lH().lO.u()) {
            su(ss());
            sx(sv());
            this.yM = this.yK;
            this.yN = this.yL;
            this.yQ.b = this.yK;
            this.yQ.c = this.yK;
            this.yR.b = this.yL;
            this.yR.c = this.yL;
        }
        this.yT = ss() - mouseX;
        this.yU = sv() - mouseY;
        i.o().A().forEach(component -> {
            if (component.yI) {
                component.yI = false;
            }
        });
        this.yI = true;
    }

    public void sz(int width) {
        this.yV = width;
    }

    static {
        int i;
        byte[] bytes = "B\u0089%]a\u0011_©\u0012vÈS²\r'\u009a tOfÁAwôd+é×\u00adô\u009b¦&ï\u0018r~t\u0016ã".getBytes("ISO_8859_1");
        byte[] bytes2 = "Yei\u0098yCÜ@".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -2001254997;
                    break;
                case 1:
                    i = -1072489241;
                    break;
                case 2:
                    i = 1440048219;
                    break;
                case 3:
                    i = -348132925;
                    break;
                case 4:
                    i = 277861709;
                    break;
                case 5:
                    i = 1018961549;
                    break;
                case 6:
                    i = -1232698602;
                    break;
                case 7:
                    i = -147925606;
                    break;
                case 8:
                    i = 1850118090;
                    break;
                case 9:
                    i = -1675674419;
                    break;
                case 10:
                    i = 593119697;
                    break;
                case 11:
                    i = 420906532;
                    break;
                case 12:
                    i = -1705197386;
                    break;
                case 13:
                    i = -1904298894;
                    break;
                case 14:
                    i = 153193354;
                    break;
                case 15:
                    i = 467430069;
                    break;
                case 16:
                    i = 580474407;
                    break;
                case 17:
                    i = 250836447;
                    break;
                case 18:
                    i = 655243368;
                    break;
                case 19:
                    i = -186665716;
                    break;
                case 20:
                    i = 499907943;
                    break;
                case 21:
                    i = -1001269740;
                    break;
                case 22:
                    i = -704981840;
                    break;
                case 23:
                    i = 1347931323;
                    break;
                case 24:
                    i = 1547387180;
                    break;
                case 25:
                    i = -270253324;
                    break;
                case 26:
                    i = 951880422;
                    break;
                case 27:
                    i = 506625018;
                    break;
                case 28:
                    i = -1347357366;
                    break;
                case 29:
                    i = -975555075;
                    break;
                case 30:
                    i = 581020543;
                    break;
                case 31:
                    i = 2095729804;
                    break;
                case 32:
                    i = 1067857921;
                    break;
                case 33:
                    i = -1168435691;
                    break;
                case 34:
                    i = -1961456359;
                    break;
                case 35:
                    i = -631190927;
                    break;
                case 36:
                    i = 1514321337;
                    break;
                case 37:
                    i = 1427230158;
                    break;
                case 38:
                    i = 1283923886;
                    break;
                case 39:
                    i = -347104393;
                    break;
                case 40:
                    i = 402199534;
                    break;
                case 41:
                    i = -1526785555;
                    break;
                case 42:
                    i = -1053580553;
                    break;
                case 43:
                    i = -1684103301;
                    break;
                case 44:
                    i = -1614502872;
                    break;
                case 45:
                    i = -189920173;
                    break;
                case 46:
                    i = 1729324049;
                    break;
                case 47:
                    i = 874289085;
                    break;
                case 48:
                    i = 1940573830;
                    break;
                case 49:
                    i = -188271383;
                    break;
                case 50:
                    i = -465016946;
                    break;
                case 51:
                    i = 939193866;
                    break;
                case 52:
                    i = 442810013;
                    break;
                case 53:
                    i = 498354202;
                    break;
                case 54:
                    i = -1403827630;
                    break;
                case 55:
                    i = 1967449205;
                    break;
                case 56:
                    i = -767798194;
                    break;
                case 57:
                    i = -2117110600;
                    break;
                case 58:
                    i = -1016662908;
                    break;
                case 59:
                    i = 714379313;
                    break;
                case 60:
                    i = -193894028;
                    break;
                case 61:
                    i = -38368629;
                    break;
                case 62:
                    i = 355450339;
                    break;
                case 63:
                    i = 684284510;
                    break;
                case 64:
                    i = -299183063;
                    break;
                case 65:
                    i = -2062829444;
                    break;
                case 66:
                    i = -279304102;
                    break;
                case 67:
                    i = 1555333295;
                    break;
                case 68:
                    i = 1984483993;
                    break;
                case 69:
                    i = -328033267;
                    break;
                case 70:
                    i = 442589191;
                    break;
                case 71:
                    i = 165231384;
                    break;
                case 72:
                    i = 346337380;
                    break;
                case 73:
                    i = -818828115;
                    break;
                case 74:
                    i = -185726974;
                    break;
                case 75:
                    i = 1069060487;
                    break;
                case 76:
                    i = 1906565665;
                    break;
                case 77:
                    i = 617445310;
                    break;
                case 78:
                    i = -745395722;
                    break;
                case 79:
                    i = 904936997;
                    break;
                case 80:
                    i = -356324294;
                    break;
                case 81:
                    i = 2054429471;
                    break;
                case 82:
                    i = -1338563057;
                    break;
                case 83:
                    i = 1945598163;
                    break;
                case 84:
                    i = -467748779;
                    break;
                case 85:
                    i = 308606974;
                    break;
                case 86:
                    i = 643768175;
                    break;
                case 87:
                    i = 515600188;
                    break;
                case 88:
                    i = 1984512306;
                    break;
                case 89:
                    i = 32082398;
                    break;
                case 90:
                    i = -1817500852;
                    break;
                case 91:
                    i = -737618160;
                    break;
                case 92:
                    i = -987709408;
                    break;
                case 93:
                    i = -1305354189;
                    break;
                case 94:
                    i = 2066486944;
                    break;
                case 95:
                    i = -254880875;
                    break;
                case 96:
                    i = 1043246557;
                    break;
                case 97:
                    i = 1790454236;
                    break;
                case 98:
                    i = -2044971516;
                    break;
                case 99:
                    i = 2132479457;
                    break;
                case 100:
                    i = -1786360248;
                    break;
                case 101:
                    i = 435435339;
                    break;
                case 102:
                    i = 2046528218;
                    break;
                case 103:
                    i = -898243360;
                    break;
                case 104:
                    i = -579821121;
                    break;
                case 105:
                    i = -731835568;
                    break;
                case 106:
                    i = -1964388974;
                    break;
                case 107:
                    i = 1749081144;
                    break;
                case 108:
                    i = -240265735;
                    break;
                case 109:
                    i = 929294175;
                    break;
                case 110:
                    i = -1514372975;
                    break;
                case 111:
                    i = 2099830336;
                    break;
                case 112:
                    i = 1894954342;
                    break;
                case 113:
                    i = 1455741705;
                    break;
                case 114:
                    i = -1074251117;
                    break;
                case 115:
                    i = 65067326;
                    break;
                case 116:
                    i = 415932357;
                    break;
                case 117:
                    i = 1029683452;
                    break;
                case 118:
                    i = 1220573606;
                    break;
                case 119:
                    i = -1687103382;
                    break;
                case 120:
                    i = -546507433;
                    break;
                case 121:
                    i = -1917098245;
                    break;
                case 122:
                    i = 1564568468;
                    break;
                case 123:
                    i = -407851679;
                    break;
                case 124:
                    i = 379528887;
                    break;
                case 125:
                    i = 43291667;
                    break;
                case 126:
                    i = 155942213;
                    break;
                case 127:
                    i = 1145351453;
                    break;
                case 128:
                    i = 413841649;
                    break;
                case 129:
                    i = -1822875088;
                    break;
                case 130:
                    i = 1242610028;
                    break;
                case 131:
                    i = -1796854340;
                    break;
                case 132:
                    i = -16715863;
                    break;
                case 133:
                    i = -900259546;
                    break;
                case 134:
                    i = -1452267352;
                    break;
                case 135:
                    i = 1948826316;
                    break;
                case 136:
                    i = 261883010;
                    break;
                case 137:
                    i = 1933278678;
                    break;
                case 138:
                    i = -1942239389;
                    break;
                case 139:
                    i = 797456561;
                    break;
                case 140:
                    i = 1959263390;
                    break;
                case 141:
                    i = -1918262410;
                    break;
                case 142:
                    i = -374746242;
                    break;
                case 143:
                    i = -1550096980;
                    break;
                case 144:
                    i = 1627099106;
                    break;
                case 145:
                    i = 1383512483;
                    break;
                case 146:
                    i = 1307208122;
                    break;
                case 147:
                    i = -1727435876;
                    break;
                case 148:
                    i = -2012492545;
                    break;
                case 149:
                    i = -542623676;
                    break;
                case 150:
                    i = 1105643118;
                    break;
                case 151:
                    i = 563640891;
                    break;
                case 152:
                    i = 1317749035;
                    break;
                case 153:
                    i = -1593899771;
                    break;
                case 154:
                    i = 1992270936;
                    break;
                case 155:
                    i = 1066836561;
                    break;
                case 156:
                    i = -774902272;
                    break;
                case 157:
                    i = -170567805;
                    break;
                case 158:
                    i = 687111993;
                    break;
                case 159:
                    i = -398634213;
                    break;
                case 160:
                    i = -181842634;
                    break;
                case 161:
                    i = -1431899144;
                    break;
                case 162:
                    i = -579486375;
                    break;
                case 163:
                    i = -154973091;
                    break;
                case 164:
                    i = -1786634404;
                    break;
                case 165:
                    i = 838905390;
                    break;
                case 166:
                    i = -293599679;
                    break;
                case 167:
                    i = -1596467476;
                    break;
                case 168:
                    i = 1782570390;
                    break;
                case 169:
                    i = -955437456;
                    break;
                case 170:
                    i = -415281394;
                    break;
                case 171:
                    i = 1501400987;
                    break;
                case 172:
                    i = -1695811061;
                    break;
                case 173:
                    i = -926792064;
                    break;
                case 174:
                    i = -1071886328;
                    break;
                case 175:
                    i = 736770626;
                    break;
                case 176:
                    i = -1152301096;
                    break;
                case 177:
                    i = 957582911;
                    break;
                case 178:
                    i = 41909656;
                    break;
                case 179:
                    i = -2005649568;
                    break;
                case 180:
                    i = 1702509223;
                    break;
                case 181:
                    i = -993790558;
                    break;
                case 182:
                    i = 1308668758;
                    break;
                case 183:
                    i = 1223534918;
                    break;
                case 184:
                    i = -1599940245;
                    break;
                case 185:
                    i = -2017888996;
                    break;
                case 186:
                    i = -894751916;
                    break;
                case 187:
                    i = -1822918029;
                    break;
                case 188:
                    i = 1744538843;
                    break;
                case 189:
                    i = -1269617484;
                    break;
                case 190:
                    i = -1468961371;
                    break;
                case 191:
                    i = -388127532;
                    break;
                case 192:
                    i = 306719511;
                    break;
                case 193:
                    i = -1150058553;
                    break;
                case 194:
                    i = -882553475;
                    break;
                case 195:
                    i = 2124778384;
                    break;
                case 196:
                    i = -700912686;
                    break;
                case 197:
                    i = -1007351447;
                    break;
                case 198:
                    i = 1527003058;
                    break;
                case 199:
                    i = 1305887105;
                    break;
                case 200:
                    i = -720301326;
                    break;
                case 201:
                    i = 1952087530;
                    break;
                case 202:
                    i = -920108285;
                    break;
                case 203:
                    i = -1562902795;
                    break;
                case 204:
                    i = -1073113660;
                    break;
                case 205:
                    i = -436814491;
                    break;
                case 206:
                    i = 2134043269;
                    break;
                case 207:
                    i = 1498363112;
                    break;
                case 208:
                    i = -2095313811;
                    break;
                case 209:
                    i = 1053542086;
                    break;
                case 210:
                    i = 772687283;
                    break;
                case 211:
                    i = 356448122;
                    break;
                case 212:
                    i = 868518435;
                    break;
                case 213:
                    i = -332118801;
                    break;
                case 214:
                    i = 2079208395;
                    break;
                case 215:
                    i = 1371384563;
                    break;
                case 216:
                    i = -1978706494;
                    break;
                case 217:
                    i = -447424707;
                    break;
                case 218:
                    i = -1182081786;
                    break;
                case 219:
                    i = -439276209;
                    break;
                case 220:
                    i = 1076992303;
                    break;
                case 221:
                    i = 646933977;
                    break;
                case 222:
                    i = 1814190528;
                    break;
                case 223:
                    i = -140053545;
                    break;
                case 224:
                    i = 389706872;
                    break;
                case 225:
                    i = -1073464009;
                    break;
                case 226:
                    i = -634946908;
                    break;
                case 227:
                    i = 1085259821;
                    break;
                case 228:
                    i = -799275193;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 768683760;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1302327607;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -110232150;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -266179542;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 712628129;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 680855176;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -314517345;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -2048345548;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1094704;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 337336098;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1268407864;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1002802670;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1531995364;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1403294913;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 940317397;
                    break;
                case 244:
                    i = -388890743;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 2012237029;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -751665378;
                    break;
                case 247:
                    i = -1192118549;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1697959351;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -793091773;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1828266338;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 264431511;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 2108347023;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 2028455545;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1599136459;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1228864049;
                    break;
                default:
                    i = -1639273346;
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
            yZ = objArr;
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

    public void cd(class_332 context, int mouseX, int mouseY, float partialTicks) {
        boolean z;
        this.yJ = context;
        so(mouseX, mouseY);
        sp();
        int iSs = ss();
        int iSv = sv();
        int iLj = lj();
        float fSK = sK() - 2.0f;
        double dA = this.qp.a(this.kP ? 1.0d : 0.0d, C0170k.lH().mc() ? 220L : 200L, t.gR);
        float f = (float) (((double) fSK) * dA);
        int iQ = C0170k.lH().lB.Q();
        float f2 = iSs + ((this.yV - iQ) / 2.0f);
        float f3 = iSv;
        float f4 = iQ;
        float f5 = iLj - 5.0f;
        double dSq = sq();
        int iMn = C0170k.lH().mn();
        boolean zMi = C0170k.lH().mi();
        boolean zMc = C0170k.lH().mc();
        if (zMc) {
            float fA = (float) this.yS.a(sJ(mouseX, mouseY) ? 1.0d : 0.0d, 120L, t.gR);
            if (dA > 0.01d && f > 0.0f) {
                c.eu(context.method_51448(), iSs, iSv, this.yV, iLj + f, 14.0f, 0.18f);
            }
            c.eu(context.method_51448(), f2, f3, f4, f5, 14.0f, 0.18f + (0.06999999f * fA));
            c.dO(context.method_51448(), (f2 + f4) - 11.0f, f3 + (f5 / 2.0f), 2.0f + (fA * 0.3f), sL(l.a(a.a.a.a.b.b.i.i, a.a.a.a.b.b.i.k, dA)), 20);
        } else if (zMi) {
            float fMk = C0170k.lH().mk();
            int iRound = Math.round(150.0f * fMk);
            int iRound2 = Math.round(60.0f * fMk);
            int iRound3 = Math.round(10.0f * fMk);
            int iRound4 = Math.round(170.0f * fMk);
            int iRound5 = Math.round(180.0f * fMk);
            c.dI(context.method_51448(), f2, f3, f4, f5, new Color(10, 22, 32, iRound));
            c.eA(context.method_51448(), f2, f3, f4, f5, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, iRound2), new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, iRound3));
            c.dU(context.method_51448(), f2, f3, f4, f5, 2.0f, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, iRound4), 8);
            float fSin = (float) ((Math.sin(System.currentTimeMillis() / 400.0d) * 0.5d) + 0.5d);
            float f6 = (f2 + f4) - 12.0f;
            float f7 = f3 + (f5 / 2.0f);
            c.dO(context.method_51448(), f6, f7, 2.5f + fSin, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, iRound5), 24);
            c.dO(context.method_51448(), f6, f7, 4.5f + (fSin * 3.0f), new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, iRound2), 24);
        } else if (C0170k.lH().mn.al() == EnumC0171l.dB) {
            c.dL(context.method_51448(), f2, f3, f4, f5, C0170k.lH().lP(), C0170k.lH().lQ(), iMn);
        } else {
            c.dI(context.method_51448(), f2, f3, f4, f5, l.d(C0170k.lH().lV(dSq), iMn));
        }
        if (!zMi && !zMc) {
            c.dG(context.method_51448(), f2, f3, f4, f5, new Color(0, 0, 0, 0), new Color(C0170k.lH().mv.a().getRGB()));
        }
        if (dA > 0.01d) {
            if (zMi) {
                c.dI(context.method_51448(), iSs, (iSv + iLj) - 5.0f, this.yV, ((iSv + iLj) + f) - ((iSv + iLj) - 5.0f), new Color(6, 16, 26, Math.round(90.0f * C0170k.lH().mk())));
            } else if (!zMc && C0170k.lH().mz.f) {
                c.dI(context.method_51448(), iSs, (iSv + iLj) - 5.0f, this.yV, ((iSv + iLj) + f) - ((iSv + iLj) - 5.0f), l.d(C0170k.lH().mz.a(), C0170k.lH().mo()));
                c.dG(context.method_51448(), iSs, (iSv + iLj) - 5.0f, this.yV, ((iSv + iLj) + f) - ((iSv + iLj) - 5.0f), new Color(0, 0, 0, 0), new Color(C0170k.lH().mv.a().getRGB()));
            }
            if (!zMc && C0170k.lH().mi.u()) {
                float f8 = (iSv + iLj) - 5.0f;
                float f9 = iSv + iLj + f;
                float f10 = iSs + 0.2f;
                float f11 = iSs + this.yV;
                int iMn2 = C0170k.lH().mn();
                if (C0170k.lH().mn.al() != EnumC0171l.dB) {
                    float f12 = f8;
                    while (true) {
                        float f13 = f12;
                        if (f13 >= f9) {
                            break;
                        }
                        float fMin = Math.min(f13 + 2.0f, f9);
                        int iE = l.e(C0170k.lH().lV(((double) f13) * 0.25d).getRGB(), iMn2);
                        c.dF(context.method_51448(), f10, fMin, f10, f13, iE);
                        c.dF(context.method_51448(), f11, fMin, f11, f13, iE);
                        f12 = f13 + 2.0f;
                    }
                } else {
                    c.dL(context.method_51448(), f10, f8, 1.0f, f9 - f8, C0170k.lH().lP(), C0170k.lH().lQ(), iMn2);
                    c.dL(context.method_51448(), f11 - 1.0f, f8, 1.0f, f9 - f8, C0170k.lH().lP(), C0170k.lH().lQ(), iMn2);
                }
                c.dF(context.method_51448(), iSs, f9, iSs + this.yV, f9, l.e(C0170k.lH().lV(((double) f9) * 0.25d).getRGB(), iMn2));
            }
        }
        float fAa = f3 + ((f5 - a.a.a.c.a.l.c.aa()) / 2.0f);
        int rgb = zMc ? sL(a.a.a.a.b.b.i.i).getRGB() : d.Ir;
        if (!zMc || (rgb >>> 24) >= 4) {
            a.a.a.c.a.l.c.P(context.method_51448(), this.bs.j(), f2 + 6.0f, fAa, rgb);
        }
        float fAa2 = f3 + ((f5 - (a.a.a.c.a.l.a() ? a.a.a.c.a.l.f189a.aa() : 9.0f)) / 2.0f) + C0170k.lH().lE.Q();
        String strGR = gR();
        if (zMc) {
            float fMax = Math.max(0.0f, f4 - 38.0f);
            boolean z2 = false;
            while (true) {
                z = z2;
                if (strGR.isEmpty()) {
                    break;
                }
                if ((a.a.a.c.a.l.a() ? a.a.a.c.a.l.f189a.Y(strGR + (z ? (String) sT((char) (-142671872)) : (String) sT((char) (-1862336511)))) : Bh.field_1772.method_1727(strGR + (z ? (String) sT((char) (-667746304)) : (String) sT((char) 1216741377)))) <= fMax) {
                    break;
                }
                strGR = strGR.substring(0, strGR.offsetByCodePoints(strGR.length(), -1));
                z2 = true;
            }
            if (z && !strGR.isEmpty()) {
                strGR = strGR + "…";
            }
        }
        sN(strGR, f2 + 20.0f, fAa2, zMc ? sL(a.a.a.a.b.b.i.h).getRGB() : d.Ir);
        if (dA > 0.01d) {
            int i = iSs - 1;
            int i2 = (int) ((iSv + iLj) - 6.0f);
            int i3 = iSs + this.yV + 1;
            int iRound6 = ((int) Math.round(((double) (iSv + iLj)) + ((double) f))) + 1;
            if (zMc) {
                c.er(context, i, i2, i3, iRound6);
            } else {
                context.method_44379(i, i2, i3, iRound6);
            }
            try {
                float fSv = (sv() + lj()) - 3.0f;
                for (k kVar : sH()) {
                    if (!kVar.sB()) {
                        kVar.uu(iSs + 2.0f, fSv);
                        kVar.sz(sy() - 4);
                        if (kVar.Xm > 0.0d || kVar.Xl) {
                            int i4 = ((int) kVar.U) - 1;
                            int i5 = ((int) kVar.V) - 1;
                            int iSy = (int) (kVar.U + kVar.sy() + 1.0f);
                            int iKD = ((int) (((double) (fSv + kVar.KD() + 1.5f)) + kVar.Xm)) + 1;
                            if (zMc) {
                                c.er(context, i4, i5, iSy, iKD);
                            } else {
                                context.method_44379(i4, i5, iSy, iKD);
                            }
                            try {
                                kVar.cd(context, mouseX, mouseY, partialTicks);
                                context.method_44380();
                            } catch (Throwable th) {
                                context.method_44380();
                                throw th;
                            }
                        } else {
                            kVar.cd(context, mouseX, mouseY, partialTicks);
                        }
                        fSv += kVar.KD() + 1.5f + ((float) kVar.Xm);
                    }
                }
                context.method_44380();
            } catch (Throwable th2) {
                context.method_44380();
                throw th2;
            }
        }
    }

    public boolean sF() {
        return this.kP;
    }

    public void sn() {
    }

    public void sI(float x, float y) {
        this.yO = x;
        this.yP = y;
    }

    public int st() {
        return this.yK;
    }

    private static Object sT(char c) {
        return ((Object[]) yZ)[c];
    }
}
