package a.a.a.b.c.d;

import a.a.a.b.a.a.i.C0173n;
import a.a.a.c.a.y;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1802;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/j.class */
public class j extends a.a.a.b.c.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f180a;

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        if (y.Pd != null || !a.a.a.b.a.a.e.h.pm.bb() || mouseX < this.c || mouseX > this.c + this.e || mouseY < this.d || mouseY > this.d + this.f || !a.a.a.b.c.i.z) {
            return;
        }
        y.Pd = this;
    }

    public j() {
        this.e = 16;
        this.f = 16;
        this.c = Addon.l.af((String) a((char) (-238026752)), 0);
        this.d = Addon.l.af((String) a((char) (-703266815)), 150);
    }

    static {
        int i;
        byte[] bytes = "ÞVé³um©Ô$-6nß\u0089\u009fEýÒ)[Å{Êvé%(\u001cúg\u0010\u0084à\fôÍõÚä\u0004@\u0085jî6P\u009a^U²\u001b~\u0096\u001c}D".getBytes("ISO_8859_1");
        byte[] bytes2 = "ù9Ä\u001bÀûºë".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -679678241;
                    break;
                case 1:
                    i = 661661874;
                    break;
                case 2:
                    i = 984887705;
                    break;
                case 3:
                    i = -1115233011;
                    break;
                case 4:
                    i = 711225931;
                    break;
                case 5:
                    i = -551418531;
                    break;
                case 6:
                    i = 926600119;
                    break;
                case 7:
                    i = 2067516887;
                    break;
                case 8:
                    i = -1929848916;
                    break;
                case 9:
                    i = -141035334;
                    break;
                case 10:
                    i = 1427279413;
                    break;
                case 11:
                    i = 477355610;
                    break;
                case 12:
                    i = -1149785771;
                    break;
                case 13:
                    i = -1269408740;
                    break;
                case 14:
                    i = -1486053882;
                    break;
                case 15:
                    i = 2132648906;
                    break;
                case 16:
                    i = -1381494136;
                    break;
                case 17:
                    i = 616119385;
                    break;
                case 18:
                    i = 250014031;
                    break;
                case 19:
                    i = 1649965300;
                    break;
                case 20:
                    i = 241655717;
                    break;
                case 21:
                    i = 1259406098;
                    break;
                case 22:
                    i = 83807195;
                    break;
                case 23:
                    i = 667103764;
                    break;
                case 24:
                    i = -1449416681;
                    break;
                case 25:
                    i = -1681007171;
                    break;
                case 26:
                    i = 1282078804;
                    break;
                case 27:
                    i = 1033129867;
                    break;
                case 28:
                    i = 1571547413;
                    break;
                case 29:
                    i = 1324309618;
                    break;
                case 30:
                    i = 572828341;
                    break;
                case 31:
                    i = -381850188;
                    break;
                case 32:
                    i = -978367668;
                    break;
                case 33:
                    i = -214748863;
                    break;
                case 34:
                    i = 820273441;
                    break;
                case 35:
                    i = 2017655157;
                    break;
                case 36:
                    i = -1065654559;
                    break;
                case 37:
                    i = -1361639186;
                    break;
                case 38:
                    i = 710324108;
                    break;
                case 39:
                    i = -636729219;
                    break;
                case 40:
                    i = 953400839;
                    break;
                case 41:
                    i = 2054089594;
                    break;
                case 42:
                    i = 982637800;
                    break;
                case 43:
                    i = -1862299953;
                    break;
                case 44:
                    i = -1837450804;
                    break;
                case 45:
                    i = -661475642;
                    break;
                case 46:
                    i = 1134386800;
                    break;
                case 47:
                    i = -1233097431;
                    break;
                case 48:
                    i = -251208408;
                    break;
                case 49:
                    i = 1580878237;
                    break;
                case 50:
                    i = -328700646;
                    break;
                case 51:
                    i = 1671365634;
                    break;
                case 52:
                    i = 644157715;
                    break;
                case 53:
                    i = 617226314;
                    break;
                case 54:
                    i = -1868742405;
                    break;
                case 55:
                    i = 1253097518;
                    break;
                case 56:
                    i = -1843713840;
                    break;
                case 57:
                    i = -1521638746;
                    break;
                case 58:
                    i = 1234346440;
                    break;
                case 59:
                    i = 1005278998;
                    break;
                case 60:
                    i = 367788186;
                    break;
                case 61:
                    i = -982530766;
                    break;
                case 62:
                    i = -462031577;
                    break;
                case 63:
                    i = -206722004;
                    break;
                case 64:
                    i = -1565464776;
                    break;
                case 65:
                    i = 530986748;
                    break;
                case 66:
                    i = 853797084;
                    break;
                case 67:
                    i = 598312464;
                    break;
                case 68:
                    i = -950917631;
                    break;
                case 69:
                    i = -235055101;
                    break;
                case 70:
                    i = -909750316;
                    break;
                case 71:
                    i = -1814278430;
                    break;
                case 72:
                    i = 1174591661;
                    break;
                case 73:
                    i = 524310933;
                    break;
                case 74:
                    i = -894306233;
                    break;
                case 75:
                    i = 1551129424;
                    break;
                case 76:
                    i = -1887278688;
                    break;
                case 77:
                    i = 1578760799;
                    break;
                case 78:
                    i = -1771602768;
                    break;
                case 79:
                    i = 698572630;
                    break;
                case 80:
                    i = 1399353848;
                    break;
                case 81:
                    i = -159390429;
                    break;
                case 82:
                    i = 1606828481;
                    break;
                case 83:
                    i = -1120532453;
                    break;
                case 84:
                    i = 765836510;
                    break;
                case 85:
                    i = 1082363223;
                    break;
                case 86:
                    i = 632374916;
                    break;
                case 87:
                    i = 852752955;
                    break;
                case 88:
                    i = 380613239;
                    break;
                case 89:
                    i = -977205003;
                    break;
                case 90:
                    i = 72970551;
                    break;
                case 91:
                    i = 441094782;
                    break;
                case 92:
                    i = 997816608;
                    break;
                case 93:
                    i = 1364550647;
                    break;
                case 94:
                    i = 2069454346;
                    break;
                case 95:
                    i = 712520302;
                    break;
                case 96:
                    i = -2035253018;
                    break;
                case 97:
                    i = 382423407;
                    break;
                case 98:
                    i = -498398782;
                    break;
                case 99:
                    i = -158005320;
                    break;
                case 100:
                    i = -1813493718;
                    break;
                case 101:
                    i = 805715548;
                    break;
                case 102:
                    i = 20953157;
                    break;
                case 103:
                    i = -1175359671;
                    break;
                case 104:
                    i = 1237031970;
                    break;
                case 105:
                    i = 572596445;
                    break;
                case 106:
                    i = -1845033720;
                    break;
                case 107:
                    i = 2064747975;
                    break;
                case 108:
                    i = -1616406431;
                    break;
                case 109:
                    i = -1833460437;
                    break;
                case 110:
                    i = 1253701807;
                    break;
                case 111:
                    i = -1450139131;
                    break;
                case 112:
                    i = 1908875452;
                    break;
                case 113:
                    i = 1600475981;
                    break;
                case 114:
                    i = 902531267;
                    break;
                case 115:
                    i = 430848681;
                    break;
                case 116:
                    i = -304370932;
                    break;
                case 117:
                    i = 2041601009;
                    break;
                case 118:
                    i = 1211100959;
                    break;
                case 119:
                    i = 940722917;
                    break;
                case 120:
                    i = 1954189065;
                    break;
                case 121:
                    i = 793859510;
                    break;
                case 122:
                    i = -549409949;
                    break;
                case 123:
                    i = 1333052042;
                    break;
                case 124:
                    i = 2097424329;
                    break;
                case 125:
                    i = 1662819876;
                    break;
                case 126:
                    i = -1642387887;
                    break;
                case 127:
                    i = 1135100928;
                    break;
                case 128:
                    i = -2055440194;
                    break;
                case 129:
                    i = 49639439;
                    break;
                case 130:
                    i = -778811122;
                    break;
                case 131:
                    i = -1320227597;
                    break;
                case 132:
                    i = -1632418216;
                    break;
                case 133:
                    i = 611128638;
                    break;
                case 134:
                    i = 1656454513;
                    break;
                case 135:
                    i = -1703186991;
                    break;
                case 136:
                    i = 597927528;
                    break;
                case 137:
                    i = 1631417182;
                    break;
                case 138:
                    i = -2037651663;
                    break;
                case 139:
                    i = -839917230;
                    break;
                case 140:
                    i = 1859226215;
                    break;
                case 141:
                    i = -1611692173;
                    break;
                case 142:
                    i = -569190954;
                    break;
                case 143:
                    i = -607185061;
                    break;
                case 144:
                    i = 1542315074;
                    break;
                case 145:
                    i = -1863079123;
                    break;
                case 146:
                    i = -113333706;
                    break;
                case 147:
                    i = 1991001112;
                    break;
                case 148:
                    i = 1836058752;
                    break;
                case 149:
                    i = 108703860;
                    break;
                case 150:
                    i = 133811520;
                    break;
                case 151:
                    i = -1909437546;
                    break;
                case 152:
                    i = -10605249;
                    break;
                case 153:
                    i = 2059151505;
                    break;
                case 154:
                    i = -1654040370;
                    break;
                case 155:
                    i = -1337254267;
                    break;
                case 156:
                    i = -395624476;
                    break;
                case 157:
                    i = -1236831933;
                    break;
                case 158:
                    i = 1751093562;
                    break;
                case 159:
                    i = 1918556499;
                    break;
                case 160:
                    i = -886778137;
                    break;
                case 161:
                    i = -1950198732;
                    break;
                case 162:
                    i = -1769049933;
                    break;
                case 163:
                    i = -468084309;
                    break;
                case 164:
                    i = -2006941845;
                    break;
                case 165:
                    i = 290541198;
                    break;
                case 166:
                    i = -1375292647;
                    break;
                case 167:
                    i = -1514259162;
                    break;
                case 168:
                    i = 1286780153;
                    break;
                case 169:
                    i = -15542242;
                    break;
                case 170:
                    i = 911493692;
                    break;
                case 171:
                    i = -389314464;
                    break;
                case 172:
                    i = -2101877012;
                    break;
                case 173:
                    i = -690471356;
                    break;
                case 174:
                    i = -934209124;
                    break;
                case 175:
                    i = -624144117;
                    break;
                case 176:
                    i = 496647934;
                    break;
                case 177:
                    i = -119809815;
                    break;
                case 178:
                    i = -2049748339;
                    break;
                case 179:
                    i = 569557889;
                    break;
                case 180:
                    i = -1463490964;
                    break;
                case 181:
                    i = -1528969955;
                    break;
                case 182:
                    i = -1863517710;
                    break;
                case 183:
                    i = -931410384;
                    break;
                case 184:
                    i = -312468329;
                    break;
                case 185:
                    i = 1275948958;
                    break;
                case 186:
                    i = -1580841597;
                    break;
                case 187:
                    i = 1142378873;
                    break;
                case 188:
                    i = -901817693;
                    break;
                case 189:
                    i = 1203202734;
                    break;
                case 190:
                    i = 443869604;
                    break;
                case 191:
                    i = -173498051;
                    break;
                case 192:
                    i = -1315093568;
                    break;
                case 193:
                    i = -1743482369;
                    break;
                case 194:
                    i = -36795245;
                    break;
                case 195:
                    i = 1119512225;
                    break;
                case 196:
                    i = -1483262294;
                    break;
                case 197:
                    i = 1729129675;
                    break;
                case 198:
                    i = -1990921054;
                    break;
                case 199:
                    i = 809241446;
                    break;
                case 200:
                    i = 1058318701;
                    break;
                case 201:
                    i = -1448465558;
                    break;
                case 202:
                    i = 926850341;
                    break;
                case 203:
                    i = -1932646745;
                    break;
                case 204:
                    i = -18564734;
                    break;
                case 205:
                    i = -252388624;
                    break;
                case 206:
                    i = -192491671;
                    break;
                case 207:
                    i = 1397134926;
                    break;
                case 208:
                    i = -2137095623;
                    break;
                case 209:
                    i = -1359963834;
                    break;
                case 210:
                    i = -65245235;
                    break;
                case 211:
                    i = 57428091;
                    break;
                case 212:
                    i = 343357560;
                    break;
                case 213:
                    i = 1556081337;
                    break;
                case 214:
                    i = 737611737;
                    break;
                case 215:
                    i = 2054543058;
                    break;
                case 216:
                    i = 2064323196;
                    break;
                case 217:
                    i = -598118282;
                    break;
                case 218:
                    i = -1353842205;
                    break;
                case 219:
                    i = 97876448;
                    break;
                case 220:
                    i = 1984198616;
                    break;
                case 221:
                    i = -2130203644;
                    break;
                case 222:
                    i = 1789229549;
                    break;
                case 223:
                    i = 1687157700;
                    break;
                case 224:
                    i = 1331629666;
                    break;
                case 225:
                    i = -1794272294;
                    break;
                case 226:
                    i = -551424378;
                    break;
                case 227:
                    i = -2063360571;
                    break;
                case 228:
                    i = -1615162949;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1088423857;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -355311882;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1847643119;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1997245743;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 114399359;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1470501001;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1347999229;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1850314518;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -972093272;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 181077394;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -1632181605;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -2013034353;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1856012595;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1770113798;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1271571757;
                    break;
                case 244:
                    i = 1755371364;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1460436949;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 824651243;
                    break;
                case 247:
                    i = 1971100911;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -388962488;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -394870128;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1439899240;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 310258079;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 2029254245;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 417787527;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -410414145;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 920583572;
                    break;
                default:
                    i = -16045906;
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
            f180a = objArr;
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
        if (Addon.A.EC() && C0173n.rD.bb()) {
            if (a.a.a.a.b.b.c.eP()) {
                a.a.a.a.b.b.c.eR(class_4587VarMethod_51448, this.c, this.d, this.e, this.f);
            } else {
                a.a.a.a.b.b.c.dI(drawContext.method_51448(), this.c, this.d, this.e, this.f, new Color(0, 0, 0, 70));
            }
        }
        if (this.g.field_1724 == null) {
            return;
        }
        if (a.a.a.b.a.a.e.h.pm.km.u()) {
            this.c = (this.g.method_22683().method_4480() / 4) - (this.e / 2);
            this.d = this.g.method_22683().method_4502() - this.f;
            int i = a.a.a.b.a.a.e.g.kR.bb() ? 16 : 0;
            if (this.g.field_1724.method_7337()) {
                this.d -= 28 + i;
            } else {
                this.d -= 38 + i;
            }
        }
        class_4587VarMethod_51448.method_22903();
        int iAh = a.a.a.a.b.d.c.Ah((class_1291) class_1294.field_5907.comp_349());
        drawContext.method_51427(class_1802.field_8436.method_7854(), (this.c + this.e) - 16, (this.d + this.f) - 16);
        drawContext.method_51431(this.g.field_1772, class_1802.field_8436.method_7854(), (this.c + this.e) - 16, (this.d + this.f) - 16);
        class_327 class_327Var = this.g.field_1772;
        String strValueOf = String.valueOf(iAh);
        int iMethod_1727 = ((((this.c + this.e) - 16) + 16) - this.g.field_1772.method_1727(String.valueOf(iAh))) + 2;
        int i2 = ((this.d + this.f) - 16) + 16;
        Objects.requireNonNull(this.g.field_1772);
        drawContext.method_51433(class_327Var, strValueOf, iMethod_1727, (i2 - 9) + 2 + 2, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO).getRGB(), true);
        class_4587VarMethod_51448.method_22909();
    }

    private static Object a(char c) {
        return ((Object[]) f180a)[c];
    }
}
