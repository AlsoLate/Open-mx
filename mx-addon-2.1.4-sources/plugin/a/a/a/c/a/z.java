package a.a.a.c.a;

import a.a.a.a.a.a.C0012i;
import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.aa;
import a.a.a.b.a.a.d.C0064a;
import a.a.a.b.a.a.h.C0127ao;
import a.a.a.b.a.a.h.EnumC0114ab;
import a.a.a.b.a.a.h.EnumC0156w;
import a.a.a.b.a.a.h.V;
import a.a.a.b.a.a.h.aN;
import a.a.a.b.a.a.h.aU;
import a.a.a.b.a.a.i.C0167h;
import com.google.common.base.Splitter;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.mixins.ci;
import dev.mx.addon.asm.mixins.qq;
import dev.mx.addon.asm.mixins.wz;
import dev.mx.addon.asm.mixins.xb;
import dev.mx.addon.asm.mixins.zw;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.apache.commons.io.IOUtils;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.AbstractC0198c;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/z.class */
public class z extends a.a.a.c.a {
    public static File w;
    private final Hashtable x = new Hashtable();
    public static File t;
    static Object y;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/z$K.class */
    public class K implements a.a.a.b.a.a.a.s.i {
        public static int nw = -646231927;
        public float nt = 0.2141236f;
        public char nv = 40138;
        public double nu = 0.6829633985083173d;

        K() {
        }

        public static float nq(float f, char c, boolean z, String str, char c2) {
            C0012i.AbstractC0000i.kQ = "And they rose up betimes in the morning, and sware one to another: and Isaac sent them away, and they departed from him in peace.";
            a.a.a.a.b.c.f.L.kG(aa.T.dU, EnumC0156w.E.t, (short) -8328, a.a.a.b.a.a.e.n.v.bF);
            zw.F.m866do(0.006638764298185884d, qq.K.fB, C0017n.InterfaceC0001n.W);
            return 0.7179598f;
        }

        public static char ns(char c, String str, int i, int i2) {
            EnumC0114ab.d.lK(a.a.a.b.a.a.f.y.g.i);
            C0025v.b.dM(a.a.a.b.a.a.f.y.g.f, a.a.a.b.a.l.G.eF, aN.d.nm, (short) -32650, a.a.a.b.a.a.b.u.w.fO);
            return V.i.dj;
        }

        public static double np(boolean z, String str) {
            C0167h.u.ny(0.4659969338353922d, wz.r.hD);
            a.a.a.a.b.a.x.B.nd = (byte) -108;
            xb.P.jl(a.a.a.b.c.b.a.e.b.fu, a.a.a.b.a.a.f.E.at.ii);
            return 0.26596895623927375d;
        }

        public static String nr(short s) {
            new a.a.a.a.b.h.g.y().nM(C0017n.InterfaceC0001n.X, a.a.a.b.a.a.b.B.l.dB, 562391504);
            aU.aN.gx = (short) 12360;
            nw = -2038440374;
            a.a.a.b.a.a.a.s.i.aQ(wz.r.hC, ci.g.mJ, C0127ao.o.aD, "And it came to pass at that time, that Judah went down from his brethren, and turned in to a certain Adullamite, whose name was Hirah.", 0.9213138250555709d);
            return "And Leah said, Happy am I, for the daughters will call me blessed: and she called his name Asher.";
        }

        @Override // a.a.a.b.a.a.a.s.i
        public double aO(boolean z, byte b, short s, float f) {
            wz.r.hB = -1181158127;
            return 0.06330926877444021d;
        }

        @Override // a.a.a.c.a.w.ac
        public char u(byte b, short s, char c) {
            xb.P.jj(skidonion.ZZovm.D.c.kn);
            a.a.a.b.a.a.h.K.g.kz(1616254862822738357L);
            new a.a.a.a.b.a.F.go().lx();
            return (char) 30502;
        }

        @Override // a.a.a.b.a.a.a.s.i
        public int aP(short s) {
            a.a.a.b.a.a.c.f.he.kg();
            C.o.gm(AbstractC0198c.InterfaceC0003c.cd);
            new a.a.a.a.b.a.q.K().lq((char) 47007, a.a.a.b.a.a.c.m.r.nJ, V.i.dk, (byte) 117, C0064a.X.hm);
            return a.a.a.a.a.a.A.G.iQ;
        }
    }

    public int af(String setting, int defaultValue) {
        String str = (String) this.x.get(setting);
        return (str == null || !ak(str)) ? defaultValue : Integer.parseInt(str);
    }

    public String X(String setting, String defaultValue) {
        return this.x.get(setting) == null ? defaultValue : (String) this.x.get(setting);
    }

    public boolean al(String str) {
        return str.matches((String) am((char) (-1293287424)));
    }

    public float ag(String setting, float defaultValue) {
        String str = (String) this.x.get(setting);
        return (str == null || !al(str)) ? defaultValue : Float.parseFloat(str);
    }

    public boolean ai(String setting, boolean defaultValue) {
        return this.x.get(setting) != null ? Boolean.parseBoolean((String) this.x.get(setting)) : defaultValue;
    }

    static {
        int i;
        byte[] bytes = "\u008e÷Á2©ª\u0000\u001fJ\u008c¢T«{´ì$\u00963Y\u0088iºÀ\u0016W\u0015\u0093[=ê¶\u0013\u001aCbÔY\u0014D\u0096rÈn÷ïOÍbw(ÁÆ/Z°h\u0002ä\u0085Q\n«\u0094\u0099\u0018\u0097\"\u001a\u008c:\u0015×y2·Xa!a!\u0000\u0087Ò\u0094\u0003\u009c´\u0098è\u001dÿ¬Ê«\u0011ÂÉ&~Üsð\u0016¦íZÁ~ÎZ8\u0006b§d^±Ð<cò§2p\u0087\u0015Ë\u0014\u008fW\u0018\u0007\u0011ì\u0089°K\u000fßZNEJÚÓj\u009c\u000f\u009c\u0018ùrL\u009a\u000b\u0088\u0016.\bïVF¬8\u0080Ù\u0006]©\u0016½h\u009c\"D5V]\u0081·Ãûz\u0014\u0019\u00992\u0082ó\u0015A1fãN\u0002ù\u0014Ó\u0088\u008c¬j¾\u0016-ÎBø«Þ\u009fýµ·Zg\u0010õ<®\u0081*q5Ö¥Ä\u009b\u0003\u000b4J:l\u0093÷ósª\u001e¹\u008eQÅ³\u0084lØJ\u008a,\u00adjù«K\u001eçØ`¬øan1î;ü4Á9=CÔT\u0080EH&\u0016\u0091\rX:Þ\u000eaL-Ø\u0097ÆÏÊS\u0004\u0090Z\u000b\u001c\t(D\u001d+S\u0083ôÓI¡<\u0088·!S\u0089Â\nøÖ6þ\u0097S\u0081\u009c\u0095\u0086F×¤³\b8±c\u0092\u001fhL½\u0001\u008cx5ÃÎ\u0002¼ÝO¦\u009d0\u0096²ÑVEwNÒ\u0011Ò=X\u008e~Ã(\u0006f\u0080è0?\u0017g\u008b k)e\u001bÕê +\u0003õÍ%ùöó\u0013¬K\u0095ä}\u001d§p+\u009eÝ\u001f«Û\u0016Z&J`ï\u0092_ÀÊâ\u0089<´\u008f^æý¸@½\u0015Å\u0002¹\u0082¯3âL\u0090*»Ë¥\u0000\u0092ÂTh\u009b\u009fG\u0093¡BÍÂÝZ}¼åBÙ<\u001c°\u0098J.ñ)\u008aB+f".getBytes("ISO_8859_1");
        byte[] bytes2 = "´>ú\u001a\u0089ÍuÀ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -2051775981;
                    break;
                case 1:
                    i = -121294472;
                    break;
                case 2:
                    i = 1557460144;
                    break;
                case 3:
                    i = 1151499374;
                    break;
                case 4:
                    i = 359210882;
                    break;
                case 5:
                    i = 404979972;
                    break;
                case 6:
                    i = -1870169281;
                    break;
                case 7:
                    i = 1770920181;
                    break;
                case 8:
                    i = -700100547;
                    break;
                case 9:
                    i = -1744141606;
                    break;
                case 10:
                    i = 1798095444;
                    break;
                case 11:
                    i = 38508173;
                    break;
                case 12:
                    i = 348306820;
                    break;
                case 13:
                    i = 1889216247;
                    break;
                case 14:
                    i = 126566789;
                    break;
                case 15:
                    i = 582576982;
                    break;
                case 16:
                    i = -734514144;
                    break;
                case 17:
                    i = 1105591110;
                    break;
                case 18:
                    i = -1297207966;
                    break;
                case 19:
                    i = 38957510;
                    break;
                case 20:
                    i = -305435619;
                    break;
                case 21:
                    i = -1291212170;
                    break;
                case 22:
                    i = -1887292317;
                    break;
                case 23:
                    i = 2045399218;
                    break;
                case 24:
                    i = -1770205690;
                    break;
                case 25:
                    i = -2048311426;
                    break;
                case 26:
                    i = -13672851;
                    break;
                case 27:
                    i = -1714369510;
                    break;
                case 28:
                    i = 846889845;
                    break;
                case 29:
                    i = -1975581671;
                    break;
                case 30:
                    i = 2081396485;
                    break;
                case 31:
                    i = 314073681;
                    break;
                case 32:
                    i = 15290425;
                    break;
                case 33:
                    i = -69665917;
                    break;
                case 34:
                    i = 1327792576;
                    break;
                case 35:
                    i = 1251923752;
                    break;
                case 36:
                    i = -1759047041;
                    break;
                case 37:
                    i = 1494757366;
                    break;
                case 38:
                    i = 384210709;
                    break;
                case 39:
                    i = -105078213;
                    break;
                case 40:
                    i = 1853096174;
                    break;
                case 41:
                    i = -1600364012;
                    break;
                case 42:
                    i = 1433585382;
                    break;
                case 43:
                    i = -328579822;
                    break;
                case 44:
                    i = 1613556291;
                    break;
                case 45:
                    i = 731508157;
                    break;
                case 46:
                    i = 2059072873;
                    break;
                case 47:
                    i = 1144591292;
                    break;
                case 48:
                    i = -728618609;
                    break;
                case 49:
                    i = 233813632;
                    break;
                case 50:
                    i = 548484235;
                    break;
                case 51:
                    i = 779021216;
                    break;
                case 52:
                    i = 1941698004;
                    break;
                case 53:
                    i = 1374658645;
                    break;
                case 54:
                    i = 1789689486;
                    break;
                case 55:
                    i = 1189798441;
                    break;
                case 56:
                    i = 1091982517;
                    break;
                case 57:
                    i = 1546380953;
                    break;
                case 58:
                    i = -641643821;
                    break;
                case 59:
                    i = -1368198656;
                    break;
                case 60:
                    i = 1825299090;
                    break;
                case 61:
                    i = -675272144;
                    break;
                case 62:
                    i = 213342447;
                    break;
                case 63:
                    i = -2000085956;
                    break;
                case 64:
                    i = -1524114111;
                    break;
                case 65:
                    i = 1437941121;
                    break;
                case 66:
                    i = 518616147;
                    break;
                case 67:
                    i = 334009893;
                    break;
                case 68:
                    i = -244451655;
                    break;
                case 69:
                    i = 646636778;
                    break;
                case 70:
                    i = -185393805;
                    break;
                case 71:
                    i = -1397622845;
                    break;
                case 72:
                    i = -651310022;
                    break;
                case 73:
                    i = 1138957534;
                    break;
                case 74:
                    i = 1004227363;
                    break;
                case 75:
                    i = -665356311;
                    break;
                case 76:
                    i = -604528463;
                    break;
                case 77:
                    i = -2046910064;
                    break;
                case 78:
                    i = 514507678;
                    break;
                case 79:
                    i = 726183458;
                    break;
                case 80:
                    i = -1496906324;
                    break;
                case 81:
                    i = 91407440;
                    break;
                case 82:
                    i = 1649388289;
                    break;
                case 83:
                    i = -1469089374;
                    break;
                case 84:
                    i = 2076099094;
                    break;
                case 85:
                    i = -646134757;
                    break;
                case 86:
                    i = 1201101564;
                    break;
                case 87:
                    i = -595204936;
                    break;
                case 88:
                    i = 1865009621;
                    break;
                case 89:
                    i = 1322728215;
                    break;
                case 90:
                    i = 304255126;
                    break;
                case 91:
                    i = -1821951831;
                    break;
                case 92:
                    i = 1331871309;
                    break;
                case 93:
                    i = -298163213;
                    break;
                case 94:
                    i = -1597533467;
                    break;
                case 95:
                    i = -21192434;
                    break;
                case 96:
                    i = -1249607253;
                    break;
                case 97:
                    i = -319279525;
                    break;
                case 98:
                    i = 320393119;
                    break;
                case 99:
                    i = -1870134826;
                    break;
                case 100:
                    i = 534488442;
                    break;
                case 101:
                    i = -374244088;
                    break;
                case 102:
                    i = -268560055;
                    break;
                case 103:
                    i = -1625958025;
                    break;
                case 104:
                    i = 1849286241;
                    break;
                case 105:
                    i = -1557006613;
                    break;
                case 106:
                    i = -1111911692;
                    break;
                case 107:
                    i = 1024027831;
                    break;
                case 108:
                    i = 1355398521;
                    break;
                case 109:
                    i = -330023233;
                    break;
                case 110:
                    i = 194037435;
                    break;
                case 111:
                    i = 96764967;
                    break;
                case 112:
                    i = 1964132652;
                    break;
                case 113:
                    i = -978805078;
                    break;
                case 114:
                    i = -739921683;
                    break;
                case 115:
                    i = 379483571;
                    break;
                case 116:
                    i = -1883285685;
                    break;
                case 117:
                    i = -927706397;
                    break;
                case 118:
                    i = 303206397;
                    break;
                case 119:
                    i = 242501465;
                    break;
                case 120:
                    i = -172187446;
                    break;
                case 121:
                    i = 20973272;
                    break;
                case 122:
                    i = -719926168;
                    break;
                case 123:
                    i = -514445365;
                    break;
                case 124:
                    i = -914425531;
                    break;
                case 125:
                    i = -1013953286;
                    break;
                case 126:
                    i = -565028367;
                    break;
                case 127:
                    i = 599043174;
                    break;
                case 128:
                    i = -482852201;
                    break;
                case 129:
                    i = -624228188;
                    break;
                case 130:
                    i = -1922021118;
                    break;
                case 131:
                    i = 1504838940;
                    break;
                case 132:
                    i = 1902628690;
                    break;
                case 133:
                    i = -1384572878;
                    break;
                case 134:
                    i = -8876489;
                    break;
                case 135:
                    i = -362615554;
                    break;
                case 136:
                    i = -738036668;
                    break;
                case 137:
                    i = 1329839434;
                    break;
                case 138:
                    i = -1710485849;
                    break;
                case 139:
                    i = -837579987;
                    break;
                case 140:
                    i = -1265994030;
                    break;
                case 141:
                    i = 1258390296;
                    break;
                case 142:
                    i = -330462417;
                    break;
                case 143:
                    i = -2007743323;
                    break;
                case 144:
                    i = -1172240136;
                    break;
                case 145:
                    i = -1491156855;
                    break;
                case 146:
                    i = -1070787702;
                    break;
                case 147:
                    i = -1125917481;
                    break;
                case 148:
                    i = 656412778;
                    break;
                case 149:
                    i = -324416654;
                    break;
                case 150:
                    i = 1072880077;
                    break;
                case 151:
                    i = -675093599;
                    break;
                case 152:
                    i = -144416355;
                    break;
                case 153:
                    i = -16018264;
                    break;
                case 154:
                    i = 1078053596;
                    break;
                case 155:
                    i = 521572203;
                    break;
                case 156:
                    i = -664949841;
                    break;
                case 157:
                    i = 1274628036;
                    break;
                case 158:
                    i = -1919338826;
                    break;
                case 159:
                    i = -952148698;
                    break;
                case 160:
                    i = 1065008913;
                    break;
                case 161:
                    i = 1085541088;
                    break;
                case 162:
                    i = -1059041441;
                    break;
                case 163:
                    i = -1729482696;
                    break;
                case 164:
                    i = 2111699349;
                    break;
                case 165:
                    i = 1064835593;
                    break;
                case 166:
                    i = -1073909272;
                    break;
                case 167:
                    i = -1675052990;
                    break;
                case 168:
                    i = -1834033346;
                    break;
                case 169:
                    i = 1179435109;
                    break;
                case 170:
                    i = 153511729;
                    break;
                case 171:
                    i = 1695046655;
                    break;
                case 172:
                    i = -1793370991;
                    break;
                case 173:
                    i = -1686440251;
                    break;
                case 174:
                    i = 146151302;
                    break;
                case 175:
                    i = -873660660;
                    break;
                case 176:
                    i = 1567352669;
                    break;
                case 177:
                    i = -1408718009;
                    break;
                case 178:
                    i = -2061018617;
                    break;
                case 179:
                    i = 1885819355;
                    break;
                case 180:
                    i = -290187129;
                    break;
                case 181:
                    i = -1577912696;
                    break;
                case 182:
                    i = 446425124;
                    break;
                case 183:
                    i = -1500220852;
                    break;
                case 184:
                    i = 1910548372;
                    break;
                case 185:
                    i = 1656863201;
                    break;
                case 186:
                    i = 2052165369;
                    break;
                case 187:
                    i = -946916822;
                    break;
                case 188:
                    i = 343098585;
                    break;
                case 189:
                    i = -1212973840;
                    break;
                case 190:
                    i = -908647138;
                    break;
                case 191:
                    i = 458831950;
                    break;
                case 192:
                    i = 576464968;
                    break;
                case 193:
                    i = 1869117552;
                    break;
                case 194:
                    i = -453640481;
                    break;
                case 195:
                    i = 673495470;
                    break;
                case 196:
                    i = 1616345140;
                    break;
                case 197:
                    i = -1310709649;
                    break;
                case 198:
                    i = 861645875;
                    break;
                case 199:
                    i = 1984801453;
                    break;
                case 200:
                    i = 1010664747;
                    break;
                case 201:
                    i = 1661784878;
                    break;
                case 202:
                    i = 861633057;
                    break;
                case 203:
                    i = 1138461435;
                    break;
                case 204:
                    i = 1746023293;
                    break;
                case 205:
                    i = -227221729;
                    break;
                case 206:
                    i = 1021173520;
                    break;
                case 207:
                    i = 340994979;
                    break;
                case 208:
                    i = 76620367;
                    break;
                case 209:
                    i = -7215938;
                    break;
                case 210:
                    i = 1980219073;
                    break;
                case 211:
                    i = 70392374;
                    break;
                case 212:
                    i = -1783009009;
                    break;
                case 213:
                    i = -1223042096;
                    break;
                case 214:
                    i = -1786093588;
                    break;
                case 215:
                    i = -1327262973;
                    break;
                case 216:
                    i = -1598741305;
                    break;
                case 217:
                    i = 761186940;
                    break;
                case 218:
                    i = 673729845;
                    break;
                case 219:
                    i = -392619682;
                    break;
                case 220:
                    i = 1671794033;
                    break;
                case 221:
                    i = 1907741646;
                    break;
                case 222:
                    i = 1594529805;
                    break;
                case 223:
                    i = 527377356;
                    break;
                case 224:
                    i = -2036383308;
                    break;
                case 225:
                    i = -560031772;
                    break;
                case 226:
                    i = 1715808968;
                    break;
                case 227:
                    i = 1793619340;
                    break;
                case 228:
                    i = -1229620845;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1099944356;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1302338982;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -128904503;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1449270950;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1126084678;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1151817792;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 809757135;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1064518744;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1894430310;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1566625432;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -6512261;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 430868836;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -2043677470;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -98751294;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1362026019;
                    break;
                case 244:
                    i = -1613565686;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1880016736;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 836621927;
                    break;
                case 247:
                    i = -767244046;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1262249060;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -823812197;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1090096885;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -622762287;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1350934359;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1600257132;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -725650457;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1268749452;
                    break;
                default:
                    i = 1519609224;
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
            Object[] objArr = new Object[30];
            y = objArr;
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
        t = a((String) am((char) 1415249921));
        w = a((String) am((char) 1043595266));
    }

    public boolean ak(String str) {
        return Pattern.compile((String) am((char) (-484179965))).matcher(str).matches();
    }

    public boolean ah(String setting) {
        return Boolean.parseBoolean((String) this.x.get(setting));
    }

    public String aj(String setting) {
        return (String) this.x.get(setting);
    }

    public void U() {
        this.x.clear();
        Splitter splitterOn = Splitter.on(':');
        try {
            if (t.exists()) {
                FileInputStream fileInputStream = new FileInputStream(t);
                try {
                    for (String str : IOUtils.readLines(fileInputStream, StandardCharsets.UTF_8)) {
                        try {
                            Iterator it = splitterOn.limit(2).split(str).iterator();
                            this.x.put((String) it.next(), (String) it.next());
                        } catch (Exception e) {
                            System.out.println("Skipping bad option: " + str);
                        }
                    }
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (w.exists()) {
                FileInputStream fileInputStream2 = new FileInputStream(w);
                try {
                    for (String str2 : IOUtils.readLines(fileInputStream2, StandardCharsets.UTF_8)) {
                        try {
                            Iterator it2 = splitterOn.limit(2).split(str2).iterator();
                            this.x.put((String) it2.next(), (String) it2.next());
                        } catch (Exception e2) {
                            System.out.println("Skipping bad binding: " + str2);
                        }
                    }
                    fileInputStream2.close();
                } catch (Throwable th3) {
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            System.out.println((String) am((char) (-1992491004)));
        }
        Iterator it3 = Addon.j.AT().iterator();
        while (it3.hasNext()) {
            ((a.a.a.b.a.b) it3.next()).bu();
        }
        for (a.a.a.b.c.b.a aVar : a.a.a.b.c.i.o().A()) {
            aVar.su(Addon.l.af(aVar.gR() + "_x", aVar.st()));
            aVar.sx(Addon.l.af(aVar.gR() + "_y", aVar.sw()));
            aVar.lk(Addon.l.ai(aVar.gR() + "_open", aVar.sF()));
        }
        Addon.A.OS.l(Addon.l.af((String) am((char) 515112965), Addon.A.OS.h()));
        Addon.A.OS.m(Addon.l.af((String) am((char) (-29949946)), Addon.A.OS.i()));
        Addon.A.OT.l(Addon.l.af((String) am((char) 567607303), Addon.A.OT.h()));
        Addon.A.OT.m(Addon.l.af((String) am((char) 1262026760), Addon.A.OT.i()));
        Addon.A.OU.l(Addon.l.af((String) am((char) (-56819703)), Addon.A.OU.h()));
        Addon.A.OU.m(Addon.l.af((String) am((char) 1738080266), Addon.A.OU.i()));
        Addon.A.OV.l(Addon.l.af((String) am((char) (-1836842997)), Addon.A.OV.h()));
        Addon.A.OV.m(Addon.l.af((String) am((char) 2100232204), Addon.A.OV.i()));
        Addon.A.OW.l(Addon.l.af((String) am((char) 739966989), Addon.A.OW.h()));
        Addon.A.OW.m(Addon.l.af((String) am((char) 358940686), Addon.A.OW.i()));
        Addon.A.OX.l(Addon.l.af((String) am((char) (-994508785)), Addon.A.OX.h()));
        Addon.A.OX.m(Addon.l.af((String) am((char) 1454178320), Addon.A.OX.i()));
        Addon.A.OY.l(Addon.l.af((String) am((char) (-175112175)), Addon.A.OY.h()));
        Addon.A.OY.m(Addon.l.af((String) am((char) (-1387266030)), Addon.A.OY.i()));
        Addon.A.OZ.l(Addon.l.af((String) am((char) 1632763923), Addon.A.OZ.h()));
        Addon.A.OZ.m(Addon.l.af((String) am((char) (-1076232172)), Addon.A.OZ.i()));
        Addon.A.Pa.l(Addon.l.af((String) am((char) (-2135687147)), Addon.A.Pa.h()));
        Addon.A.Pa.m(Addon.l.af((String) am((char) 1626931222), Addon.A.Pa.i()));
        Addon.A.Pb.l(Addon.l.af((String) am((char) 605224983), Addon.A.Pb.h()));
        Addon.A.Pb.m(Addon.l.af((String) am((char) 293797912), Addon.A.Pb.i()));
        Addon.A.Pb.n(Addon.l.af((String) am((char) 1109721113), Addon.A.Pb.k()));
        Addon.A.Pb.o(Addon.l.af((String) am((char) 302907418), Addon.A.Pb.j()));
        Addon.A.Pc.l(Addon.l.af((String) am((char) (-1684340709)), Addon.A.Pc.h()));
        Addon.A.Pc.m(Addon.l.af((String) am((char) (-822738916)), Addon.A.Pc.i()));
        a.a.a.b.c.i.o().q(true);
    }

    public void K() {
        PrintWriter printWriter = null;
        PrintWriter printWriter2 = null;
        try {
            try {
                printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(t), StandardCharsets.UTF_8));
                printWriter2 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(w), StandardCharsets.UTF_8));
                for (a.a.a.b.c.b.a aVar : a.a.a.b.c.i.o().A()) {
                    printWriter.println(aVar.gR() + "_x:" + aVar.st());
                    printWriter.println(aVar.gR() + "_y:" + aVar.sw());
                    aVar.sp();
                    printWriter.println(aVar.gR() + "_open:" + aVar.sF());
                }
                printWriter.println("armor_x:" + Addon.A.OS.h());
                printWriter.println("armor_y:" + Addon.A.OS.i());
                printWriter.println("totem_x:" + Addon.A.OT.h());
                printWriter.println("totem_y:" + Addon.A.OT.i());
                printWriter.println("turtle_x:" + Addon.A.OU.h());
                printWriter.println("turtle_y:" + Addon.A.OU.i());
                printWriter.println("ingamehud_x:" + Addon.A.OV.h());
                printWriter.println("ingamehud_y:" + Addon.A.OV.i());
                printWriter.println("playerinfo_x:" + Addon.A.OW.h());
                printWriter.println("playerinfo_y:" + Addon.A.OW.i());
                printWriter.println("targethud_x:" + Addon.A.OX.h());
                printWriter.println("targethud_y:" + Addon.A.OX.i());
                printWriter.println("radar_x:" + Addon.A.OY.h());
                printWriter.println("radar_y:" + Addon.A.OY.i());
                printWriter.println("potion_x:" + Addon.A.OZ.h());
                printWriter.println("potion_y:" + Addon.A.OZ.i());
                printWriter.println("watermark_x:" + Addon.A.Pa.h());
                printWriter.println("watermark_y:" + Addon.A.Pa.i());
                printWriter.println("playerdoll_x:" + Addon.A.Pb.h());
                printWriter.println("playerdoll_y:" + Addon.A.Pb.i());
                printWriter.println("playerdoll_w:" + Addon.A.Pb.k());
                printWriter.println("playerdoll_h:" + Addon.A.Pb.j());
                printWriter.println("inventoryviewer_x:" + Addon.A.Pc.h());
                printWriter.println("inventoryviewer_y:" + Addon.A.Pc.i());
                Iterator it = Addon.j.AT().iterator();
                while (it.hasNext()) {
                    ((a.a.a.b.a.b) it.next()).bv(printWriter, printWriter2);
                }
                printWriter.close();
                printWriter2.close();
                IOUtils.closeQuietly(printWriter);
                IOUtils.closeQuietly(printWriter2);
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println((String) am((char) (-2028470243)));
                IOUtils.closeQuietly(printWriter);
                IOUtils.closeQuietly(printWriter2);
            }
        } catch (Throwable th) {
            IOUtils.closeQuietly(printWriter);
            IOUtils.closeQuietly(printWriter2);
            throw th;
        }
    }

    private static Object am(char c) {
        return ((Object[]) y)[c];
    }
}
