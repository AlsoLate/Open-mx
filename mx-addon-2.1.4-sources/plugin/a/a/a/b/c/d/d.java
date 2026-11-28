package a.a.a.b.c.d;

import a.a.a.a.b.b.n;
import a.a.a.b.a.a.e.r;
import a.a.a.c.a.y;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_304;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/d.class */
public class d extends a.a.a.b.c.e.a {
    static Object q;
    int l = 0;
    int m = 0;
    boolean n = false;
    ArrayList p = new ArrayList();
    private final class_304 h = new class_304((String) a((char) (-1371996160)), avcodec.AV_CODEC_ID_PDV, (String) a((char) (-744292351)));
    private final class_304 i = new class_304((String) a((char) (-1827733502)), avcodec.AV_CODEC_ID_VQC, (String) a((char) 1239678977));
    private final class_304 j = new class_304((String) a((char) 1646657539), avcodec.AV_CODEC_ID_MEDIA100, (String) a((char) (-925958143)));
    private final class_304 k = new class_304((String) a((char) (-1489240060)), avcodec.AV_CODEC_ID_WBMP, (String) a((char) (-1098514431)));
    a.a.a.b.a.h[] o = a.a.a.b.a.h.values();

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        if (y.Pd == null && r.Sm.bb()) {
            if (mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f && a.a.a.b.c.i.z) {
                y.Pd = this;
            }
            if (this.h.method_1434()) {
                if (this.n) {
                    if (this.m == 0) {
                        this.m = this.p.size() - 1;
                    } else {
                        this.m--;
                    }
                } else if (this.l == 0) {
                    this.l = this.o.length - 1;
                } else {
                    this.l--;
                }
                this.h.method_23481(false);
                return;
            }
            if (this.i.method_1434()) {
                if (this.n) {
                    this.m = (this.m + 1) % this.p.size();
                } else {
                    this.l = (this.l + 1) % this.o.length;
                }
                this.i.method_23481(false);
                return;
            }
            if (!this.k.method_1434()) {
                if (this.j.method_1434()) {
                    if (this.n) {
                        this.m = 0;
                        this.p.clear();
                        this.n = false;
                    }
                    this.j.method_23481(false);
                    return;
                }
                return;
            }
            if (this.n || this.c == (-this.e)) {
                ((a.a.a.b.a.b) this.p.get(this.m)).bd();
            } else {
                this.n = true;
                if (this.p.isEmpty()) {
                    for (a.a.a.b.a.b bVar : Addon.j.AU()) {
                        if (bVar.aZ() == this.o[this.l]) {
                            this.p.add(bVar);
                        }
                    }
                }
            }
            this.k.method_23481(false);
        }
    }

    public d() {
        this.c = Addon.l.af((String) a((char) 1239547909), 0);
        this.d = Addon.l.af((String) a((char) 1386872838), 30);
        this.e = 150;
        this.f = 30;
    }

    static {
        int i;
        byte[] bytes = "¯»*¼{z \u0016y\u0000O\u0004åã.Öolj;\u0018\u0081ì°\u0093\u0005¹I4\u0096\u0085VõÊÞßÐþÑ³æ\u0091BüêÍÐÓ}\u00020\u0019Wô:Ê²Ãjog\u0003\u0004@\u0096Bÿ\u0000Ù´øNåÍ¬\u0085c8æ'\u0081\\ÉÜÝ-Zj½õ¦Ì{©TÆ¹gxsx\u0006\n\u009c\u009e×ØDM¾\u0003\u0088Aô\u0083¿YN\u0089QÕ\u009d\u009bg\u0006`,\u009dý¦ò$IdO\u001d".getBytes("ISO_8859_1");
        byte[] bytes2 = "PI²ró\"4\u0082".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1045132199;
                    break;
                case 1:
                    i = -1050283291;
                    break;
                case 2:
                    i = -902510725;
                    break;
                case 3:
                    i = 234820447;
                    break;
                case 4:
                    i = 369330215;
                    break;
                case 5:
                    i = 1270755382;
                    break;
                case 6:
                    i = 396823122;
                    break;
                case 7:
                    i = 168679750;
                    break;
                case 8:
                    i = 1101901566;
                    break;
                case 9:
                    i = 481576792;
                    break;
                case 10:
                    i = -216916667;
                    break;
                case 11:
                    i = 199567664;
                    break;
                case 12:
                    i = 2005017023;
                    break;
                case 13:
                    i = -1781125292;
                    break;
                case 14:
                    i = -1376853169;
                    break;
                case 15:
                    i = -1230863302;
                    break;
                case 16:
                    i = -323859223;
                    break;
                case 17:
                    i = -1803426161;
                    break;
                case 18:
                    i = -2054236335;
                    break;
                case 19:
                    i = -2134018064;
                    break;
                case 20:
                    i = -470324417;
                    break;
                case 21:
                    i = -524070438;
                    break;
                case 22:
                    i = -1818005586;
                    break;
                case 23:
                    i = -1881003114;
                    break;
                case 24:
                    i = -1070971815;
                    break;
                case 25:
                    i = -431945925;
                    break;
                case 26:
                    i = 417408587;
                    break;
                case 27:
                    i = -2137443477;
                    break;
                case 28:
                    i = -1186840026;
                    break;
                case 29:
                    i = -1556053432;
                    break;
                case 30:
                    i = -966965079;
                    break;
                case 31:
                    i = -1053209644;
                    break;
                case 32:
                    i = 1864148454;
                    break;
                case 33:
                    i = 423598193;
                    break;
                case 34:
                    i = -1498303273;
                    break;
                case 35:
                    i = -556333804;
                    break;
                case 36:
                    i = 1481813431;
                    break;
                case 37:
                    i = 1680496773;
                    break;
                case 38:
                    i = 920788851;
                    break;
                case 39:
                    i = -1137603297;
                    break;
                case 40:
                    i = 1852824821;
                    break;
                case 41:
                    i = -32407491;
                    break;
                case 42:
                    i = 1152557944;
                    break;
                case 43:
                    i = 135984818;
                    break;
                case 44:
                    i = -632834541;
                    break;
                case 45:
                    i = 1052199360;
                    break;
                case 46:
                    i = 1826064192;
                    break;
                case 47:
                    i = 357424099;
                    break;
                case 48:
                    i = -985882580;
                    break;
                case 49:
                    i = 1301100993;
                    break;
                case 50:
                    i = 56796886;
                    break;
                case 51:
                    i = 91825377;
                    break;
                case 52:
                    i = -1119891305;
                    break;
                case 53:
                    i = 186066415;
                    break;
                case 54:
                    i = -1135422387;
                    break;
                case 55:
                    i = -664386552;
                    break;
                case 56:
                    i = 1399610103;
                    break;
                case 57:
                    i = -917195526;
                    break;
                case 58:
                    i = 1164846281;
                    break;
                case 59:
                    i = -1649586219;
                    break;
                case 60:
                    i = 916313534;
                    break;
                case 61:
                    i = 1930684091;
                    break;
                case 62:
                    i = -438828045;
                    break;
                case 63:
                    i = -1230132683;
                    break;
                case 64:
                    i = 377826076;
                    break;
                case 65:
                    i = 1160024685;
                    break;
                case 66:
                    i = 526412925;
                    break;
                case 67:
                    i = -1363593333;
                    break;
                case 68:
                    i = 247760676;
                    break;
                case 69:
                    i = -745681568;
                    break;
                case 70:
                    i = -1181106656;
                    break;
                case 71:
                    i = -875869824;
                    break;
                case 72:
                    i = 1321564142;
                    break;
                case 73:
                    i = 1835248313;
                    break;
                case 74:
                    i = -745080330;
                    break;
                case 75:
                    i = -1442594567;
                    break;
                case 76:
                    i = -1467306354;
                    break;
                case 77:
                    i = 1290589116;
                    break;
                case 78:
                    i = -552837320;
                    break;
                case 79:
                    i = 984746237;
                    break;
                case 80:
                    i = -923726863;
                    break;
                case 81:
                    i = 1957485926;
                    break;
                case 82:
                    i = 1252575022;
                    break;
                case 83:
                    i = -1807551966;
                    break;
                case 84:
                    i = 485081115;
                    break;
                case 85:
                    i = -840866743;
                    break;
                case 86:
                    i = 840832777;
                    break;
                case 87:
                    i = -1910531674;
                    break;
                case 88:
                    i = -76428717;
                    break;
                case 89:
                    i = -1890762726;
                    break;
                case 90:
                    i = 2092153412;
                    break;
                case 91:
                    i = 163234296;
                    break;
                case 92:
                    i = 564729550;
                    break;
                case 93:
                    i = 890138956;
                    break;
                case 94:
                    i = 1067847798;
                    break;
                case 95:
                    i = -1678938106;
                    break;
                case 96:
                    i = 397275594;
                    break;
                case 97:
                    i = 1223724830;
                    break;
                case 98:
                    i = 474091259;
                    break;
                case 99:
                    i = -1902466664;
                    break;
                case 100:
                    i = -939017967;
                    break;
                case 101:
                    i = -545862053;
                    break;
                case 102:
                    i = 1255977302;
                    break;
                case 103:
                    i = -1516403958;
                    break;
                case 104:
                    i = -1430920469;
                    break;
                case 105:
                    i = 1307965674;
                    break;
                case 106:
                    i = 2008670053;
                    break;
                case 107:
                    i = -494660265;
                    break;
                case 108:
                    i = -22628286;
                    break;
                case 109:
                    i = 449306474;
                    break;
                case 110:
                    i = -303109965;
                    break;
                case 111:
                    i = -1815290965;
                    break;
                case 112:
                    i = -357856957;
                    break;
                case 113:
                    i = 925314160;
                    break;
                case 114:
                    i = 1921563699;
                    break;
                case 115:
                    i = 629382632;
                    break;
                case 116:
                    i = 674631435;
                    break;
                case 117:
                    i = -69495784;
                    break;
                case 118:
                    i = -671185334;
                    break;
                case 119:
                    i = 1970666101;
                    break;
                case 120:
                    i = 1485130673;
                    break;
                case 121:
                    i = 1137429216;
                    break;
                case 122:
                    i = -1417852019;
                    break;
                case 123:
                    i = 1543967133;
                    break;
                case 124:
                    i = 111551843;
                    break;
                case 125:
                    i = 185319534;
                    break;
                case 126:
                    i = 1663151104;
                    break;
                case 127:
                    i = -550696292;
                    break;
                case 128:
                    i = -267483357;
                    break;
                case 129:
                    i = -1286401231;
                    break;
                case 130:
                    i = 1644232703;
                    break;
                case 131:
                    i = 1184518421;
                    break;
                case 132:
                    i = -1327510168;
                    break;
                case 133:
                    i = 288402753;
                    break;
                case 134:
                    i = -1120712539;
                    break;
                case 135:
                    i = 1639965540;
                    break;
                case 136:
                    i = -1169709196;
                    break;
                case 137:
                    i = -1660030450;
                    break;
                case 138:
                    i = 1881398401;
                    break;
                case 139:
                    i = -1854605370;
                    break;
                case 140:
                    i = 1195697581;
                    break;
                case 141:
                    i = 291836791;
                    break;
                case 142:
                    i = 646357434;
                    break;
                case 143:
                    i = 316922425;
                    break;
                case 144:
                    i = 948419930;
                    break;
                case 145:
                    i = -1179430200;
                    break;
                case 146:
                    i = -1146336718;
                    break;
                case 147:
                    i = 388158749;
                    break;
                case 148:
                    i = -1585743143;
                    break;
                case 149:
                    i = 619271058;
                    break;
                case 150:
                    i = 1506800587;
                    break;
                case 151:
                    i = 232482631;
                    break;
                case 152:
                    i = -922634197;
                    break;
                case 153:
                    i = -1884765009;
                    break;
                case 154:
                    i = -727908910;
                    break;
                case 155:
                    i = 1355889883;
                    break;
                case 156:
                    i = 1044743608;
                    break;
                case 157:
                    i = 2143290067;
                    break;
                case 158:
                    i = -1999364965;
                    break;
                case 159:
                    i = -448948785;
                    break;
                case 160:
                    i = -678485449;
                    break;
                case 161:
                    i = -666274423;
                    break;
                case 162:
                    i = 333636744;
                    break;
                case 163:
                    i = 369826271;
                    break;
                case 164:
                    i = 1416048524;
                    break;
                case 165:
                    i = 1574817614;
                    break;
                case 166:
                    i = 2041665554;
                    break;
                case 167:
                    i = 977880158;
                    break;
                case 168:
                    i = 1742894050;
                    break;
                case 169:
                    i = -1046120798;
                    break;
                case 170:
                    i = 1897739700;
                    break;
                case 171:
                    i = 2095963762;
                    break;
                case 172:
                    i = 31304322;
                    break;
                case 173:
                    i = -100226015;
                    break;
                case 174:
                    i = 953356530;
                    break;
                case 175:
                    i = 292437693;
                    break;
                case 176:
                    i = 1216539843;
                    break;
                case 177:
                    i = -445427158;
                    break;
                case 178:
                    i = 1924233965;
                    break;
                case 179:
                    i = 52510156;
                    break;
                case 180:
                    i = 1021878212;
                    break;
                case 181:
                    i = -122532092;
                    break;
                case 182:
                    i = -2082294658;
                    break;
                case 183:
                    i = 116791393;
                    break;
                case 184:
                    i = 137629462;
                    break;
                case 185:
                    i = 1798174100;
                    break;
                case 186:
                    i = 261994883;
                    break;
                case 187:
                    i = 656126591;
                    break;
                case 188:
                    i = 1487412896;
                    break;
                case 189:
                    i = -493748907;
                    break;
                case 190:
                    i = -1975015976;
                    break;
                case 191:
                    i = 972481895;
                    break;
                case 192:
                    i = -1716872955;
                    break;
                case 193:
                    i = -795287418;
                    break;
                case 194:
                    i = 381332144;
                    break;
                case 195:
                    i = 1081990915;
                    break;
                case 196:
                    i = -1521406201;
                    break;
                case 197:
                    i = 1670492085;
                    break;
                case 198:
                    i = -536332263;
                    break;
                case 199:
                    i = -1627801711;
                    break;
                case 200:
                    i = 1806768035;
                    break;
                case 201:
                    i = 1092924281;
                    break;
                case 202:
                    i = -1285555876;
                    break;
                case 203:
                    i = -1248938884;
                    break;
                case 204:
                    i = -231021972;
                    break;
                case 205:
                    i = 74348772;
                    break;
                case 206:
                    i = -2011316684;
                    break;
                case 207:
                    i = 1862202506;
                    break;
                case 208:
                    i = -1642200332;
                    break;
                case 209:
                    i = 971899295;
                    break;
                case 210:
                    i = -207840548;
                    break;
                case 211:
                    i = -1558024724;
                    break;
                case 212:
                    i = 2118516674;
                    break;
                case 213:
                    i = -29602548;
                    break;
                case 214:
                    i = -879910340;
                    break;
                case 215:
                    i = -1832224984;
                    break;
                case 216:
                    i = -432179966;
                    break;
                case 217:
                    i = 1968207617;
                    break;
                case 218:
                    i = -931843991;
                    break;
                case 219:
                    i = -1418307561;
                    break;
                case 220:
                    i = 828456094;
                    break;
                case 221:
                    i = -1737160094;
                    break;
                case 222:
                    i = 718902078;
                    break;
                case 223:
                    i = 1033994701;
                    break;
                case 224:
                    i = -1483708147;
                    break;
                case 225:
                    i = -1102555695;
                    break;
                case 226:
                    i = -723877795;
                    break;
                case 227:
                    i = -406096785;
                    break;
                case 228:
                    i = -802422356;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 996858159;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 395887815;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1709474202;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1073510265;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1495019157;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -2075527459;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -406202224;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 955894061;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 37214881;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1280063652;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1831771728;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1996518178;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 604571879;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1313487492;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1089925161;
                    break;
                case 244:
                    i = -1615330407;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 545596880;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -2000675949;
                    break;
                case 247:
                    i = 350560764;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1728761734;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1877653930;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1070214488;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1875412751;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 746098102;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -507308507;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 831272133;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -815749872;
                    break;
                default:
                    i = -481906285;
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
            q = objArr;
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

    @Override // a.a.a.b.c.e.a
    public void b(class_332 drawContext, float partialTicks, Color color) {
        class_4587 class_4587VarMethod_51448 = drawContext.method_51448();
        class_4587VarMethod_51448.method_22903();
        if (r.Sm.bb()) {
            a.a.a.a.b.b.c.eh(class_4587VarMethod_51448, this.c, this.d, this.e, this.f * this.o.length, new Color(30, 30, 30), 0.4f);
            for (int i = 0; i < this.o.length; i++) {
                if (this.l == i) {
                    n.zK(drawContext, "> §f" + this.o[i].name(), this.c + 8, this.d + (this.f * i) + 8, color.getRGB());
                } else {
                    n.zK(drawContext, this.o[i].name(), this.c + 8, this.d + (this.f * i) + 8, 16777215);
                }
            }
            if (this.n) {
                a.a.a.a.b.b.c.eh(class_4587VarMethod_51448, this.c + this.e, this.d + (this.f * this.l), 165.0f, this.f * this.p.size(), new Color(30, 30, 30), 0.4f);
                for (int i2 = 0; i2 < this.p.size(); i2++) {
                    if (this.m != i2) {
                        n.zK(drawContext, ((a.a.a.b.a.b) this.p.get(i2)).gR(), this.c + this.e + 5, this.d + (i2 * this.f) + (this.l * this.f) + 8, ((a.a.a.b.a.b) this.p.get(i2)).bb() ? color.getRGB() : 16777215);
                    } else if (((a.a.a.b.a.b) this.p.get(i2)).bb()) {
                        n.zK(drawContext, "> " + ((a.a.a.b.a.b) this.p.get(i2)).gR(), this.c + this.e + 5, this.d + (i2 * this.f) + (this.l * this.f) + 8, color.getRGB());
                    } else {
                        n.zK(drawContext, "> §f" + ((a.a.a.b.a.b) this.p.get(i2)).gR(), this.c + this.e + 5, this.d + (i2 * this.f) + (this.l * this.f) + 8, color.getRGB());
                    }
                }
            }
        }
        class_4587VarMethod_51448.method_22909();
    }

    private static Object a(char c) {
        return ((Object[]) q)[c];
    }
}
