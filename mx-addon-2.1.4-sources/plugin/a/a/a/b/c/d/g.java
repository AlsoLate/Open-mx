package a.a.a.b.c.d;

import a.a.a.b.a.a.e.t;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.C0173n;
import a.a.a.c.a.y;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/g.class */
public class g extends a.a.a.b.c.e.a {
    public static boolean q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f177a;

    @Override // a.a.a.b.c.e.a
    public void b(class_332 drawContext, float partialTicks, Color color) {
        if (t.UG.bb()) {
            class_4587 class_4587VarMethod_51448 = drawContext.method_51448();
            class_4587VarMethod_51448.method_22903();
            float fMk = C0170k.lH().mk();
            if (fMk <= 0.001f) {
                class_4587VarMethod_51448.method_22909();
                return;
            }
            a.a.a.a.b.b.c.eW(class_4587VarMethod_51448, this.c, this.d, this.e, this.f, C0173n.rD.rH.P(), fMk);
            int iRound = Math.round(200.0f * fMk);
            if (!a.a.a.a.b.b.c.eP()) {
                a.a.a.a.b.b.c.dG(class_4587VarMethod_51448, this.c, this.d, this.e, this.f, new Color(0, 0, 0, 0), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, iRound));
            }
            if (q && a.a.a.b.c.i.z) {
                int iEz = Addon.A.Ez();
                int iEA = Addon.A.EA();
                this.e = Math.max(40, iEz - this.c);
                this.f = Math.max(70, iEA - this.d);
            } else {
                q = false;
            }
            float f = this.c + this.e;
            float f2 = this.d + this.f;
            r(class_4587VarMethod_51448, f - 8.0f, f2, f, f2 - 8.0f, f, f2, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, iRound));
            class_4587VarMethod_51448.method_22909();
        }
    }

    private void r(class_4587 matrices, float x1, float y1, float x2, float y2, float x3, float y3, Color c) {
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27379, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrices.method_23760().method_23761(), x1, y1, 0.0f).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrices.method_23760().method_23761(), x2, y2, 0.0f).method_39415(c.getRGB());
        class_287VarMethod_60827.method_22918(matrices.method_23760().method_23761(), x3, y3, 0.0f).method_39415(c.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        if (t.UG.bb() && y.Pd == null && a.a.a.b.c.i.z) {
            if (mouseX >= (this.c + this.e) - 8 && mouseY >= (this.d + this.f) - 8 && mouseX <= this.c + this.e + 8 && mouseY <= this.d + this.f + 8) {
                q = true;
            } else {
                if (mouseX < this.c || mouseX > this.c + this.e || mouseY < this.d || mouseY > this.d + this.f) {
                    return;
                }
                y.Pd = this;
            }
        }
    }

    public g() {
        this.e = (int) Addon.l.ag((String) a((char) (-534118400)), 70.0f);
        this.f = (int) Addon.l.ag((String) a((char) 155189249), 130.0f);
        this.c = (int) Addon.l.ag((String) a((char) (-309002238)), 50.0f);
        this.d = (int) Addon.l.ag((String) a((char) (-1356595197)), 50.0f);
    }

    static {
        int i;
        byte[] bytes = "Xl¶\u0007{fæÊèÉ`¬ï\u0086\u001e\u0001IÍìáÖU{±z\u009fØ1\u001c¯\u0087\u001cµµdÐoª\u0096¡x\n÷8å>'h\u0082°\u0083Ä(è3E\u001b\u0089\u0086YÃó\u0084\u009c\u00ad'GÉÕ®8Dò9K\u0087Ú\u0094\u0012\u007f,8 q6\u0088\u001c\u0016\u0019\u008aõõªý\u0097¢".getBytes("ISO_8859_1");
        byte[] bytes2 = "î1íÆm¡[\u0089".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -557628062;
                    break;
                case 1:
                    i = 353289555;
                    break;
                case 2:
                    i = 2031914929;
                    break;
                case 3:
                    i = -27449184;
                    break;
                case 4:
                    i = -1394306683;
                    break;
                case 5:
                    i = 393185360;
                    break;
                case 6:
                    i = 2069893258;
                    break;
                case 7:
                    i = -1540540363;
                    break;
                case 8:
                    i = 596783747;
                    break;
                case 9:
                    i = 371673462;
                    break;
                case 10:
                    i = -1262173229;
                    break;
                case 11:
                    i = -1192997012;
                    break;
                case 12:
                    i = 1819592115;
                    break;
                case 13:
                    i = 1511006135;
                    break;
                case 14:
                    i = -1422596543;
                    break;
                case 15:
                    i = 1705868182;
                    break;
                case 16:
                    i = 760831410;
                    break;
                case 17:
                    i = -108498771;
                    break;
                case 18:
                    i = -992852873;
                    break;
                case 19:
                    i = 45858436;
                    break;
                case 20:
                    i = 612901493;
                    break;
                case 21:
                    i = -1740076127;
                    break;
                case 22:
                    i = -1156978072;
                    break;
                case 23:
                    i = -245580441;
                    break;
                case 24:
                    i = 784012390;
                    break;
                case 25:
                    i = 1395429783;
                    break;
                case 26:
                    i = 974426070;
                    break;
                case 27:
                    i = -1062490403;
                    break;
                case 28:
                    i = 472089872;
                    break;
                case 29:
                    i = 43580028;
                    break;
                case 30:
                    i = 408928678;
                    break;
                case 31:
                    i = 420998251;
                    break;
                case 32:
                    i = -1009712293;
                    break;
                case 33:
                    i = 1171195412;
                    break;
                case 34:
                    i = -1971700039;
                    break;
                case 35:
                    i = 710129038;
                    break;
                case 36:
                    i = 548716417;
                    break;
                case 37:
                    i = -1796607039;
                    break;
                case 38:
                    i = 2095064048;
                    break;
                case 39:
                    i = -1552616124;
                    break;
                case 40:
                    i = -1918326205;
                    break;
                case 41:
                    i = -309015943;
                    break;
                case 42:
                    i = 1672073390;
                    break;
                case 43:
                    i = 257631140;
                    break;
                case 44:
                    i = -1903045265;
                    break;
                case 45:
                    i = -887876115;
                    break;
                case 46:
                    i = 317368079;
                    break;
                case 47:
                    i = -1794469936;
                    break;
                case 48:
                    i = -534127527;
                    break;
                case 49:
                    i = -1405231602;
                    break;
                case 50:
                    i = -1346697862;
                    break;
                case 51:
                    i = -169955280;
                    break;
                case 52:
                    i = -1368175802;
                    break;
                case 53:
                    i = -726815034;
                    break;
                case 54:
                    i = 1136338204;
                    break;
                case 55:
                    i = 1736067841;
                    break;
                case 56:
                    i = -6726470;
                    break;
                case 57:
                    i = -1859548588;
                    break;
                case 58:
                    i = -1718435428;
                    break;
                case 59:
                    i = -562725765;
                    break;
                case 60:
                    i = 1178304042;
                    break;
                case 61:
                    i = -1660413494;
                    break;
                case 62:
                    i = -1832147643;
                    break;
                case 63:
                    i = 641139219;
                    break;
                case 64:
                    i = 522811396;
                    break;
                case 65:
                    i = 1454859555;
                    break;
                case 66:
                    i = 1285786050;
                    break;
                case 67:
                    i = -345547919;
                    break;
                case 68:
                    i = -207808609;
                    break;
                case 69:
                    i = -276368148;
                    break;
                case 70:
                    i = -61611128;
                    break;
                case 71:
                    i = -1371437738;
                    break;
                case 72:
                    i = 1313523459;
                    break;
                case 73:
                    i = 1439640474;
                    break;
                case 74:
                    i = 571771414;
                    break;
                case 75:
                    i = -2115078561;
                    break;
                case 76:
                    i = 1735557171;
                    break;
                case 77:
                    i = 465248775;
                    break;
                case 78:
                    i = 1728600578;
                    break;
                case 79:
                    i = -78272413;
                    break;
                case 80:
                    i = -961616678;
                    break;
                case 81:
                    i = 1603891208;
                    break;
                case 82:
                    i = 1804677333;
                    break;
                case 83:
                    i = -1113703909;
                    break;
                case 84:
                    i = -522684611;
                    break;
                case 85:
                    i = -1075078815;
                    break;
                case 86:
                    i = -612701422;
                    break;
                case 87:
                    i = -2109630991;
                    break;
                case 88:
                    i = -1724953561;
                    break;
                case 89:
                    i = -1531768110;
                    break;
                case 90:
                    i = 306401929;
                    break;
                case 91:
                    i = 927568599;
                    break;
                case 92:
                    i = 1465754871;
                    break;
                case 93:
                    i = -873066972;
                    break;
                case 94:
                    i = 1572800485;
                    break;
                case 95:
                    i = 358709494;
                    break;
                case 96:
                    i = -1945486815;
                    break;
                case 97:
                    i = -1335522222;
                    break;
                case 98:
                    i = -826677810;
                    break;
                case 99:
                    i = 839023271;
                    break;
                case 100:
                    i = -1680257902;
                    break;
                case 101:
                    i = 1639013453;
                    break;
                case 102:
                    i = 2016638097;
                    break;
                case 103:
                    i = -1250332989;
                    break;
                case 104:
                    i = 422027691;
                    break;
                case 105:
                    i = 95291173;
                    break;
                case 106:
                    i = -725725797;
                    break;
                case 107:
                    i = 973921879;
                    break;
                case 108:
                    i = 1471875746;
                    break;
                case 109:
                    i = -214183802;
                    break;
                case 110:
                    i = -1064067776;
                    break;
                case 111:
                    i = -26750749;
                    break;
                case 112:
                    i = -547868933;
                    break;
                case 113:
                    i = 454905071;
                    break;
                case 114:
                    i = 1817848701;
                    break;
                case 115:
                    i = 585024621;
                    break;
                case 116:
                    i = 988125742;
                    break;
                case 117:
                    i = -488688103;
                    break;
                case 118:
                    i = -491622044;
                    break;
                case 119:
                    i = -1805005819;
                    break;
                case 120:
                    i = -2050990496;
                    break;
                case 121:
                    i = 1239055616;
                    break;
                case 122:
                    i = 395300520;
                    break;
                case 123:
                    i = 445107840;
                    break;
                case 124:
                    i = -664355884;
                    break;
                case 125:
                    i = -210452882;
                    break;
                case 126:
                    i = 109106363;
                    break;
                case 127:
                    i = 334251240;
                    break;
                case 128:
                    i = 81895983;
                    break;
                case 129:
                    i = -1017996015;
                    break;
                case 130:
                    i = -1836635829;
                    break;
                case 131:
                    i = 974784682;
                    break;
                case 132:
                    i = -1432480667;
                    break;
                case 133:
                    i = 192064861;
                    break;
                case 134:
                    i = -1186881743;
                    break;
                case 135:
                    i = -1960637480;
                    break;
                case 136:
                    i = -2064411769;
                    break;
                case 137:
                    i = -933303735;
                    break;
                case 138:
                    i = 842094647;
                    break;
                case 139:
                    i = -1813117489;
                    break;
                case 140:
                    i = 2007316875;
                    break;
                case 141:
                    i = 671998460;
                    break;
                case 142:
                    i = -603115026;
                    break;
                case 143:
                    i = 1910532684;
                    break;
                case 144:
                    i = -2055260698;
                    break;
                case 145:
                    i = 736890394;
                    break;
                case 146:
                    i = -475742337;
                    break;
                case 147:
                    i = 1104957296;
                    break;
                case 148:
                    i = -687165812;
                    break;
                case 149:
                    i = -518446586;
                    break;
                case 150:
                    i = 2080805698;
                    break;
                case 151:
                    i = 1768355298;
                    break;
                case 152:
                    i = -831631216;
                    break;
                case 153:
                    i = -1569975563;
                    break;
                case 154:
                    i = 1421060660;
                    break;
                case 155:
                    i = 1590044379;
                    break;
                case 156:
                    i = -365818592;
                    break;
                case 157:
                    i = -1987295791;
                    break;
                case 158:
                    i = -488365830;
                    break;
                case 159:
                    i = -886066741;
                    break;
                case 160:
                    i = -1090465742;
                    break;
                case 161:
                    i = 2124229775;
                    break;
                case 162:
                    i = -1669361593;
                    break;
                case 163:
                    i = 671583545;
                    break;
                case 164:
                    i = 1894460245;
                    break;
                case 165:
                    i = -874700998;
                    break;
                case 166:
                    i = -1599222152;
                    break;
                case 167:
                    i = 853446108;
                    break;
                case 168:
                    i = -346407427;
                    break;
                case 169:
                    i = 1131370740;
                    break;
                case 170:
                    i = 285921823;
                    break;
                case 171:
                    i = -1129535307;
                    break;
                case 172:
                    i = 1142053133;
                    break;
                case 173:
                    i = -1668003725;
                    break;
                case 174:
                    i = -908920053;
                    break;
                case 175:
                    i = -1126225506;
                    break;
                case 176:
                    i = -1650902438;
                    break;
                case 177:
                    i = -502086328;
                    break;
                case 178:
                    i = -720692929;
                    break;
                case 179:
                    i = 293891512;
                    break;
                case 180:
                    i = -397692929;
                    break;
                case 181:
                    i = -2134397507;
                    break;
                case 182:
                    i = 653905340;
                    break;
                case 183:
                    i = -1469847131;
                    break;
                case 184:
                    i = -1146412112;
                    break;
                case 185:
                    i = -1837560372;
                    break;
                case 186:
                    i = 259931148;
                    break;
                case 187:
                    i = -1167417000;
                    break;
                case 188:
                    i = 1529571577;
                    break;
                case 189:
                    i = 1902440344;
                    break;
                case 190:
                    i = -1641405890;
                    break;
                case 191:
                    i = 1757502545;
                    break;
                case 192:
                    i = -951212301;
                    break;
                case 193:
                    i = -204258626;
                    break;
                case 194:
                    i = -1396458878;
                    break;
                case 195:
                    i = 442705448;
                    break;
                case 196:
                    i = 1969049507;
                    break;
                case 197:
                    i = 393583722;
                    break;
                case 198:
                    i = -1355410664;
                    break;
                case 199:
                    i = -144705762;
                    break;
                case 200:
                    i = 703627530;
                    break;
                case 201:
                    i = -1982413677;
                    break;
                case 202:
                    i = -12795159;
                    break;
                case 203:
                    i = 1700829950;
                    break;
                case 204:
                    i = 1016937613;
                    break;
                case 205:
                    i = -1194905920;
                    break;
                case 206:
                    i = 2005009642;
                    break;
                case 207:
                    i = 1690179131;
                    break;
                case 208:
                    i = -1033289017;
                    break;
                case 209:
                    i = -1160580377;
                    break;
                case 210:
                    i = -1816868062;
                    break;
                case 211:
                    i = -1613740631;
                    break;
                case 212:
                    i = 1217568556;
                    break;
                case 213:
                    i = -274670375;
                    break;
                case 214:
                    i = 1401831945;
                    break;
                case 215:
                    i = 1010587215;
                    break;
                case 216:
                    i = -1230300378;
                    break;
                case 217:
                    i = 702651982;
                    break;
                case 218:
                    i = 336903625;
                    break;
                case 219:
                    i = 1900370923;
                    break;
                case 220:
                    i = -304013649;
                    break;
                case 221:
                    i = 863060028;
                    break;
                case 222:
                    i = -555469539;
                    break;
                case 223:
                    i = 1269709236;
                    break;
                case 224:
                    i = -537605663;
                    break;
                case 225:
                    i = -1480828007;
                    break;
                case 226:
                    i = 555919893;
                    break;
                case 227:
                    i = 819823661;
                    break;
                case 228:
                    i = 989872952;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1268630981;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -985062796;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -991354731;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1004107571;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -67069212;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1571809806;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 188268670;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -223595619;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 14544732;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1839695575;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 2093714870;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -214821845;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 2011991114;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 685296584;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -2095148234;
                    break;
                case 244:
                    i = -1744731790;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -993236289;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1860679647;
                    break;
                case 247:
                    i = 1081523479;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -875117602;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1696667708;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1447801506;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -685079304;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1352009184;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1835537236;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -2049582999;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -692810092;
                    break;
                default:
                    i = 521905499;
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
            Object[] objArr = new Object[4];
            f177a = objArr;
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
        q = false;
    }

    private static Object a(char c) {
        return ((Object[]) f177a)[c];
    }
}
