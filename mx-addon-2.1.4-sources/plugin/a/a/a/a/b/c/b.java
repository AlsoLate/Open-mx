package a.a.a.a.b.c;

import java.awt.Font;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/c/b.class */
public class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c f50a;
    final float b;
    static Object c;

    @Override // a.a.a.a.b.c.h
    public void p(class_4587 matrices, String s, float x, float y, float r, float g, float b, float a2, boolean dropShadow) {
        e(matrices, s, x, y, r, g, b, a2);
    }

    @Override // a.a.a.a.b.c.h
    public float m(String text) {
        return l();
    }

    @Override // a.a.a.a.b.c.h
    public String q(String in, double width) {
        StringBuilder sb = new StringBuilder();
        for (char c2 : in.toCharArray()) {
            if (k(sb.toString() + c2) >= width) {
                return sb.toString();
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    @Override // a.a.a.a.b.c.h
    public void h(class_4587 matrices, String text, float x, float y, int i) {
        g(matrices, text, x - (k(text) / 2.0f), y, i);
    }

    @Override // a.a.a.a.b.c.h
    public void e(class_4587 matrices, String text, float x, float y, float r, float g, float b, float a2) {
        this.f50a.h(matrices, text, x, y - 3.0f, r, g, b, ((int) (a2 * 255.0f)) / 255.0f);
    }

    @Override // a.a.a.a.b.c.h
    public String r(String in, double width, boolean reverse) {
        return q(in, width);
    }

    @Override // a.a.a.a.b.c.h
    public float n() {
        return l();
    }

    @Override // a.a.a.a.b.c.h
    public void c(class_4587 matrices, String text, float x, float y, int color) {
        int i = color;
        if ((i & (-67108864)) == 0) {
            i |= -16777216;
        }
        e(matrices, text, x, y, ((i >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((i >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (i & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((i >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f);
    }

    @Override // a.a.a.a.b.c.h
    public void f(class_4587 matrices, String s, float x, float y, int offset, boolean hud) {
        this.f50a.j(matrices, s, x, y - 3.0f);
    }

    static {
        int i;
        byte[] bytes = "\rn\\\u0013¢\"×\u0090\u0013\u0087j\u0016\u0088ÖÍþ\u001d8*¤Vü%\u0093\u0094ïw\u000fé\u000f©\u0001\u0086¶¯×Ny»Sò\u0084þ\"\b!s?".getBytes("ISO_8859_1");
        byte[] bytes2 = "cÆóY}â\nò".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 483375281;
                    break;
                case 1:
                    i = 1931587196;
                    break;
                case 2:
                    i = -375138438;
                    break;
                case 3:
                    i = -1603077015;
                    break;
                case 4:
                    i = -1467651148;
                    break;
                case 5:
                    i = 1408400206;
                    break;
                case 6:
                    i = -903921556;
                    break;
                case 7:
                    i = 558871651;
                    break;
                case 8:
                    i = -614763892;
                    break;
                case 9:
                    i = -687028490;
                    break;
                case 10:
                    i = 1183554364;
                    break;
                case 11:
                    i = 2079282627;
                    break;
                case 12:
                    i = 1667617063;
                    break;
                case 13:
                    i = 1050741680;
                    break;
                case 14:
                    i = 392656583;
                    break;
                case 15:
                    i = -679231795;
                    break;
                case 16:
                    i = -1073075213;
                    break;
                case 17:
                    i = 1461623451;
                    break;
                case 18:
                    i = 1381500097;
                    break;
                case 19:
                    i = 1884222206;
                    break;
                case 20:
                    i = -1423749449;
                    break;
                case 21:
                    i = 1624886584;
                    break;
                case 22:
                    i = -1665601436;
                    break;
                case 23:
                    i = -1535270594;
                    break;
                case 24:
                    i = 1876996502;
                    break;
                case 25:
                    i = -193497372;
                    break;
                case 26:
                    i = -1347507530;
                    break;
                case 27:
                    i = -1474806006;
                    break;
                case 28:
                    i = 10991276;
                    break;
                case 29:
                    i = 693161414;
                    break;
                case 30:
                    i = 1034361071;
                    break;
                case 31:
                    i = -1799776009;
                    break;
                case 32:
                    i = 189122389;
                    break;
                case 33:
                    i = 1853054763;
                    break;
                case 34:
                    i = -947921175;
                    break;
                case 35:
                    i = -347867624;
                    break;
                case 36:
                    i = 136290761;
                    break;
                case 37:
                    i = -283854448;
                    break;
                case 38:
                    i = 1061732341;
                    break;
                case 39:
                    i = 1706838807;
                    break;
                case 40:
                    i = 1861966155;
                    break;
                case 41:
                    i = -1433802562;
                    break;
                case 42:
                    i = -1693730631;
                    break;
                case 43:
                    i = -1476068009;
                    break;
                case 44:
                    i = -808975947;
                    break;
                case 45:
                    i = -1974535957;
                    break;
                case 46:
                    i = -898902121;
                    break;
                case 47:
                    i = 1571304473;
                    break;
                case 48:
                    i = -1868631680;
                    break;
                case 49:
                    i = 648744362;
                    break;
                case 50:
                    i = 696712489;
                    break;
                case 51:
                    i = 729536303;
                    break;
                case 52:
                    i = -513275594;
                    break;
                case 53:
                    i = -935212121;
                    break;
                case 54:
                    i = 1234566066;
                    break;
                case 55:
                    i = 2078774944;
                    break;
                case 56:
                    i = 38505765;
                    break;
                case 57:
                    i = -1028973741;
                    break;
                case 58:
                    i = 797560158;
                    break;
                case 59:
                    i = 641181139;
                    break;
                case 60:
                    i = 162619866;
                    break;
                case 61:
                    i = -29981369;
                    break;
                case 62:
                    i = 1637600283;
                    break;
                case 63:
                    i = -1158869871;
                    break;
                case 64:
                    i = -1036600320;
                    break;
                case 65:
                    i = 1838133622;
                    break;
                case 66:
                    i = -508417260;
                    break;
                case 67:
                    i = 1923528299;
                    break;
                case 68:
                    i = 771797150;
                    break;
                case 69:
                    i = 55430005;
                    break;
                case 70:
                    i = -1831265811;
                    break;
                case 71:
                    i = 1498192568;
                    break;
                case 72:
                    i = 2086865481;
                    break;
                case 73:
                    i = 1271909175;
                    break;
                case 74:
                    i = 1193560911;
                    break;
                case 75:
                    i = -170350366;
                    break;
                case 76:
                    i = 1580756831;
                    break;
                case 77:
                    i = 627306085;
                    break;
                case 78:
                    i = -2007769882;
                    break;
                case 79:
                    i = -424715423;
                    break;
                case 80:
                    i = 1304543276;
                    break;
                case 81:
                    i = -1143415167;
                    break;
                case 82:
                    i = 64141071;
                    break;
                case 83:
                    i = 1563694886;
                    break;
                case 84:
                    i = -1917840117;
                    break;
                case 85:
                    i = 1098599425;
                    break;
                case 86:
                    i = -1185676342;
                    break;
                case 87:
                    i = 526628426;
                    break;
                case 88:
                    i = -379718663;
                    break;
                case 89:
                    i = 912983762;
                    break;
                case 90:
                    i = -1246216232;
                    break;
                case 91:
                    i = 1845616843;
                    break;
                case 92:
                    i = 57771250;
                    break;
                case 93:
                    i = 73319813;
                    break;
                case 94:
                    i = 1228540765;
                    break;
                case 95:
                    i = 2005674100;
                    break;
                case 96:
                    i = -1184177201;
                    break;
                case 97:
                    i = 1755202021;
                    break;
                case 98:
                    i = -2089958915;
                    break;
                case 99:
                    i = -1779437562;
                    break;
                case 100:
                    i = -1623270371;
                    break;
                case 101:
                    i = 2087600320;
                    break;
                case 102:
                    i = 10382542;
                    break;
                case 103:
                    i = -1792106814;
                    break;
                case 104:
                    i = 927967393;
                    break;
                case 105:
                    i = 228768286;
                    break;
                case 106:
                    i = 499496155;
                    break;
                case 107:
                    i = 1844290588;
                    break;
                case 108:
                    i = -2045082259;
                    break;
                case 109:
                    i = -1849213422;
                    break;
                case 110:
                    i = -771502244;
                    break;
                case 111:
                    i = -559523307;
                    break;
                case 112:
                    i = 1057632370;
                    break;
                case 113:
                    i = -24236842;
                    break;
                case 114:
                    i = 1096257700;
                    break;
                case 115:
                    i = -352077255;
                    break;
                case 116:
                    i = -1504993466;
                    break;
                case 117:
                    i = -1371831485;
                    break;
                case 118:
                    i = -1683611909;
                    break;
                case 119:
                    i = -1321570713;
                    break;
                case 120:
                    i = -1820094412;
                    break;
                case 121:
                    i = -1496824134;
                    break;
                case 122:
                    i = -1205535352;
                    break;
                case 123:
                    i = 185193149;
                    break;
                case 124:
                    i = -937905025;
                    break;
                case 125:
                    i = -624442619;
                    break;
                case 126:
                    i = -1087349791;
                    break;
                case 127:
                    i = -908409477;
                    break;
                case 128:
                    i = 581935011;
                    break;
                case 129:
                    i = -1947718388;
                    break;
                case 130:
                    i = -155002617;
                    break;
                case 131:
                    i = -446988653;
                    break;
                case 132:
                    i = -1917665758;
                    break;
                case 133:
                    i = -595825350;
                    break;
                case 134:
                    i = -1218229569;
                    break;
                case 135:
                    i = -398083619;
                    break;
                case 136:
                    i = -644748331;
                    break;
                case 137:
                    i = -535492495;
                    break;
                case 138:
                    i = -1280308772;
                    break;
                case 139:
                    i = 703522009;
                    break;
                case 140:
                    i = -636845825;
                    break;
                case 141:
                    i = 1728740955;
                    break;
                case 142:
                    i = 183955800;
                    break;
                case 143:
                    i = -1156039456;
                    break;
                case 144:
                    i = 25292054;
                    break;
                case 145:
                    i = 641440173;
                    break;
                case 146:
                    i = 1120148036;
                    break;
                case 147:
                    i = 1131342367;
                    break;
                case 148:
                    i = -1819661103;
                    break;
                case 149:
                    i = 1332110338;
                    break;
                case 150:
                    i = -616506684;
                    break;
                case 151:
                    i = -1316318189;
                    break;
                case 152:
                    i = 826844108;
                    break;
                case 153:
                    i = -945099247;
                    break;
                case 154:
                    i = 299873422;
                    break;
                case 155:
                    i = -2093286033;
                    break;
                case 156:
                    i = -1662167318;
                    break;
                case 157:
                    i = -986516496;
                    break;
                case 158:
                    i = -731302662;
                    break;
                case 159:
                    i = 1708892368;
                    break;
                case 160:
                    i = -705599826;
                    break;
                case 161:
                    i = 451549994;
                    break;
                case 162:
                    i = 1598611566;
                    break;
                case 163:
                    i = -126984795;
                    break;
                case 164:
                    i = 733037182;
                    break;
                case 165:
                    i = -35231160;
                    break;
                case 166:
                    i = 1949875204;
                    break;
                case 167:
                    i = -240341198;
                    break;
                case 168:
                    i = 946347112;
                    break;
                case 169:
                    i = -1009186924;
                    break;
                case 170:
                    i = 626857066;
                    break;
                case 171:
                    i = -716112440;
                    break;
                case 172:
                    i = 1490514335;
                    break;
                case 173:
                    i = 1759217564;
                    break;
                case 174:
                    i = 1942582593;
                    break;
                case 175:
                    i = -1546653777;
                    break;
                case 176:
                    i = -1371621343;
                    break;
                case 177:
                    i = -2056369616;
                    break;
                case 178:
                    i = 1115888726;
                    break;
                case 179:
                    i = -1865156734;
                    break;
                case 180:
                    i = -436956969;
                    break;
                case 181:
                    i = 2009115746;
                    break;
                case 182:
                    i = -1616627781;
                    break;
                case 183:
                    i = 1028349853;
                    break;
                case 184:
                    i = 1429472132;
                    break;
                case 185:
                    i = -1784408973;
                    break;
                case 186:
                    i = 394709338;
                    break;
                case 187:
                    i = 1140558608;
                    break;
                case 188:
                    i = -1245337481;
                    break;
                case 189:
                    i = 1125585810;
                    break;
                case 190:
                    i = -1860893315;
                    break;
                case 191:
                    i = 294803520;
                    break;
                case 192:
                    i = 1381351729;
                    break;
                case 193:
                    i = 1147548006;
                    break;
                case 194:
                    i = 835220716;
                    break;
                case 195:
                    i = 492350964;
                    break;
                case 196:
                    i = 1690675488;
                    break;
                case 197:
                    i = -692841388;
                    break;
                case 198:
                    i = -1967113662;
                    break;
                case 199:
                    i = 607628456;
                    break;
                case 200:
                    i = 249044109;
                    break;
                case 201:
                    i = 1318261288;
                    break;
                case 202:
                    i = 434786363;
                    break;
                case 203:
                    i = 653535985;
                    break;
                case 204:
                    i = -1015202169;
                    break;
                case 205:
                    i = -1099532680;
                    break;
                case 206:
                    i = 834831608;
                    break;
                case 207:
                    i = -1533393400;
                    break;
                case 208:
                    i = 1442603914;
                    break;
                case 209:
                    i = -2040403837;
                    break;
                case 210:
                    i = 182816661;
                    break;
                case 211:
                    i = 88953891;
                    break;
                case 212:
                    i = -1316555110;
                    break;
                case 213:
                    i = 2141313087;
                    break;
                case 214:
                    i = -68834381;
                    break;
                case 215:
                    i = -162633427;
                    break;
                case 216:
                    i = -2002708398;
                    break;
                case 217:
                    i = -1832922291;
                    break;
                case 218:
                    i = 682709742;
                    break;
                case 219:
                    i = -934394171;
                    break;
                case 220:
                    i = -41830487;
                    break;
                case 221:
                    i = 127017277;
                    break;
                case 222:
                    i = -223072104;
                    break;
                case 223:
                    i = -884641015;
                    break;
                case 224:
                    i = 1414877081;
                    break;
                case 225:
                    i = 1735793733;
                    break;
                case 226:
                    i = -924488993;
                    break;
                case 227:
                    i = 1633137700;
                    break;
                case 228:
                    i = 2070644651;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1128723825;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -629819933;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1292485444;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 2097765683;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1070889714;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -2096959256;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -741980048;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 2015273438;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -887640992;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -480364407;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -402130863;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1370937319;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1486005204;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 156017570;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1080846539;
                    break;
                case 244:
                    i = 233496144;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 2040932998;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -897966845;
                    break;
                case 247:
                    i = 339850123;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1436147452;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -732476902;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1046026765;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 2012520494;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1551538055;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -765763239;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1222571444;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 952130214;
                    break;
                default:
                    i = -2133475128;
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
            c = objArr;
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

    public c a() {
        return this.f50a;
    }

    @Override // a.a.a.a.b.c.h
    public void j(class_4587 matrices, String text, double x, double y, float r, float g, float b, float a2) {
        this.f50a.k(matrices, text, (float) x, (float) y, r, g, b, a2);
    }

    @Override // a.a.a.a.b.c.h
    public void g(class_4587 matrices, String text, float x, float y, int offset) {
        f(matrices, text, x, y, offset, false);
    }

    public float b() {
        return this.b;
    }

    @Override // a.a.a.a.b.c.h
    public float l() {
        return this.f50a.m((String) s((char) (-548339712)));
    }

    @Override // a.a.a.a.b.c.h
    public float k(String text) {
        return this.f50a.l(text);
    }

    @Override // a.a.a.a.b.c.h
    public void o(class_4587 matrices, String s, float x, float y, int color, boolean dropShadow) {
        c(matrices, s, x, y, color);
    }

    public b(Font fnt, float si) {
        this.f50a = new c(new Font[]{fnt}, si);
        this.b = si;
    }

    @Override // a.a.a.a.b.c.h
    public void i(class_4587 matrices, String text, double x, double y, int color) {
        int i = color;
        if ((i & (-67108864)) == 0) {
            i |= -16777216;
        }
        j(matrices, text, x, y, ((i >> 16) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((i >> 8) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, (i & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f, ((i >> 24) & avcodec.AV_CODEC_ID_SGA_VIDEO) / 255.0f);
    }

    @Override // a.a.a.a.b.c.h
    public void d(class_4587 matrices, String text, double x, double y, int color) {
        c(matrices, text, (float) x, (float) y, color);
    }

    private static Object s(char c2) {
        return ((Object[]) c)[c2];
    }
}
