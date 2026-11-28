package a.a.a.b.c.d;

import a.a.a.a.b.b.l;
import a.a.a.a.b.b.n;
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
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/i.class */
public class i extends a.a.a.b.c.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f179a;

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        if (y.Pd != null || !a.a.a.b.a.a.e.f.kl.bb() || mouseX < this.c || mouseX > this.c + this.e || mouseY < this.d || mouseY > this.d + this.f || !a.a.a.b.c.i.z) {
            return;
        }
        y.Pd = this;
    }

    public i() {
        this.e = 80;
        this.f = 34;
        this.c = (int) Addon.l.ag((String) a((char) (-1525743616)), 0.0f);
        this.d = (int) Addon.l.ag((String) a((char) 473694209), 200.0f);
    }

    static {
        int i;
        byte[] bytes = "J\u0087£A>\u0006Þâw)\u001f\u0096¾Ouà¦\u0086{X9û4x6\u0017}d\u0016ºEJ\u0014uO\\zûvwz½&J\u0010í\u0095h°\u001bð\u0018§\u000bðv".getBytes("ISO_8859_1");
        byte[] bytes2 = "b\"±/\u001dÌ\u009f\u0090".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 338760376;
                    break;
                case 1:
                    i = -584046358;
                    break;
                case 2:
                    i = 1801930793;
                    break;
                case 3:
                    i = 1530681694;
                    break;
                case 4:
                    i = 2137601314;
                    break;
                case 5:
                    i = 1477427225;
                    break;
                case 6:
                    i = 225055636;
                    break;
                case 7:
                    i = 1247582971;
                    break;
                case 8:
                    i = 437093517;
                    break;
                case 9:
                    i = 1518499600;
                    break;
                case 10:
                    i = 1322327342;
                    break;
                case 11:
                    i = 733922809;
                    break;
                case 12:
                    i = -355863851;
                    break;
                case 13:
                    i = 1699998982;
                    break;
                case 14:
                    i = -1288278267;
                    break;
                case 15:
                    i = -1156940479;
                    break;
                case 16:
                    i = -1819112465;
                    break;
                case 17:
                    i = 643178971;
                    break;
                case 18:
                    i = 1782143467;
                    break;
                case 19:
                    i = 1347745114;
                    break;
                case 20:
                    i = -1802738876;
                    break;
                case 21:
                    i = -1561642083;
                    break;
                case 22:
                    i = 166481735;
                    break;
                case 23:
                    i = -300207549;
                    break;
                case 24:
                    i = -1994081941;
                    break;
                case 25:
                    i = 1333384506;
                    break;
                case 26:
                    i = 740389965;
                    break;
                case 27:
                    i = -1139140997;
                    break;
                case 28:
                    i = 1568678083;
                    break;
                case 29:
                    i = 1343420339;
                    break;
                case 30:
                    i = 1342558354;
                    break;
                case 31:
                    i = -253287718;
                    break;
                case 32:
                    i = 1387575582;
                    break;
                case 33:
                    i = 88168805;
                    break;
                case 34:
                    i = -200908791;
                    break;
                case 35:
                    i = -1393092867;
                    break;
                case 36:
                    i = 870312008;
                    break;
                case 37:
                    i = -1049778483;
                    break;
                case 38:
                    i = 1140422878;
                    break;
                case 39:
                    i = -454176613;
                    break;
                case 40:
                    i = -1101464092;
                    break;
                case 41:
                    i = -138687090;
                    break;
                case 42:
                    i = 1480204112;
                    break;
                case 43:
                    i = -253426394;
                    break;
                case 44:
                    i = 692566794;
                    break;
                case 45:
                    i = -1862166762;
                    break;
                case 46:
                    i = 856322148;
                    break;
                case 47:
                    i = 1359858399;
                    break;
                case 48:
                    i = 905888167;
                    break;
                case 49:
                    i = 112660649;
                    break;
                case 50:
                    i = -177398099;
                    break;
                case 51:
                    i = 2146107912;
                    break;
                case 52:
                    i = -538494593;
                    break;
                case 53:
                    i = -490370767;
                    break;
                case 54:
                    i = 720737041;
                    break;
                case 55:
                    i = 1839274873;
                    break;
                case 56:
                    i = -775138545;
                    break;
                case 57:
                    i = -970840046;
                    break;
                case 58:
                    i = 1074884208;
                    break;
                case 59:
                    i = 1354350492;
                    break;
                case 60:
                    i = 1009410419;
                    break;
                case 61:
                    i = -613588889;
                    break;
                case 62:
                    i = -549109572;
                    break;
                case 63:
                    i = -1920968794;
                    break;
                case 64:
                    i = -1643202406;
                    break;
                case 65:
                    i = -559890238;
                    break;
                case 66:
                    i = -352205470;
                    break;
                case 67:
                    i = 1745260075;
                    break;
                case 68:
                    i = -179138113;
                    break;
                case 69:
                    i = -1419187931;
                    break;
                case 70:
                    i = 1649806628;
                    break;
                case 71:
                    i = 1143877822;
                    break;
                case 72:
                    i = -1664313455;
                    break;
                case 73:
                    i = -1721650516;
                    break;
                case 74:
                    i = -1172943487;
                    break;
                case 75:
                    i = 1158154071;
                    break;
                case 76:
                    i = -1262886853;
                    break;
                case 77:
                    i = 474394030;
                    break;
                case 78:
                    i = 156647037;
                    break;
                case 79:
                    i = -273832643;
                    break;
                case 80:
                    i = 878212904;
                    break;
                case 81:
                    i = -158685210;
                    break;
                case 82:
                    i = 43076917;
                    break;
                case 83:
                    i = -139053848;
                    break;
                case 84:
                    i = -256196200;
                    break;
                case 85:
                    i = 1659688749;
                    break;
                case 86:
                    i = -1312158289;
                    break;
                case 87:
                    i = -624642822;
                    break;
                case 88:
                    i = -847491215;
                    break;
                case 89:
                    i = -2050309116;
                    break;
                case 90:
                    i = -1366453167;
                    break;
                case 91:
                    i = 1605390347;
                    break;
                case 92:
                    i = -1787429357;
                    break;
                case 93:
                    i = 358230559;
                    break;
                case 94:
                    i = 643745848;
                    break;
                case 95:
                    i = 1118676065;
                    break;
                case 96:
                    i = 1561880019;
                    break;
                case 97:
                    i = -655990758;
                    break;
                case 98:
                    i = 1406714321;
                    break;
                case 99:
                    i = 1290411495;
                    break;
                case 100:
                    i = -621740811;
                    break;
                case 101:
                    i = -2032074493;
                    break;
                case 102:
                    i = -1877558056;
                    break;
                case 103:
                    i = 695787384;
                    break;
                case 104:
                    i = 1984920500;
                    break;
                case 105:
                    i = -800204342;
                    break;
                case 106:
                    i = -773630980;
                    break;
                case 107:
                    i = 2105721561;
                    break;
                case 108:
                    i = 1564889877;
                    break;
                case 109:
                    i = 2047764748;
                    break;
                case 110:
                    i = -1206391766;
                    break;
                case 111:
                    i = 77683814;
                    break;
                case 112:
                    i = 1268403849;
                    break;
                case 113:
                    i = 840002397;
                    break;
                case 114:
                    i = -172978447;
                    break;
                case 115:
                    i = -1100531220;
                    break;
                case 116:
                    i = -1461538738;
                    break;
                case 117:
                    i = 196034803;
                    break;
                case 118:
                    i = 1571266123;
                    break;
                case 119:
                    i = 93688880;
                    break;
                case 120:
                    i = -1235459141;
                    break;
                case 121:
                    i = -205250983;
                    break;
                case 122:
                    i = -705681090;
                    break;
                case 123:
                    i = -962440569;
                    break;
                case 124:
                    i = -234352274;
                    break;
                case 125:
                    i = -156930060;
                    break;
                case 126:
                    i = 186430777;
                    break;
                case 127:
                    i = -264828546;
                    break;
                case 128:
                    i = -170644729;
                    break;
                case 129:
                    i = 1612694082;
                    break;
                case 130:
                    i = -190065243;
                    break;
                case 131:
                    i = -1082374884;
                    break;
                case 132:
                    i = -1676588461;
                    break;
                case 133:
                    i = -729863562;
                    break;
                case 134:
                    i = -1546461719;
                    break;
                case 135:
                    i = 831678281;
                    break;
                case 136:
                    i = 1468033672;
                    break;
                case 137:
                    i = -914621035;
                    break;
                case 138:
                    i = -1221423773;
                    break;
                case 139:
                    i = -842280987;
                    break;
                case 140:
                    i = -1976575711;
                    break;
                case 141:
                    i = -889043130;
                    break;
                case 142:
                    i = 1550352756;
                    break;
                case 143:
                    i = 793911930;
                    break;
                case 144:
                    i = 1683290576;
                    break;
                case 145:
                    i = -898996536;
                    break;
                case 146:
                    i = 1881913984;
                    break;
                case 147:
                    i = 1528489121;
                    break;
                case 148:
                    i = -258076179;
                    break;
                case 149:
                    i = 723362296;
                    break;
                case 150:
                    i = -305030179;
                    break;
                case 151:
                    i = -1767000412;
                    break;
                case 152:
                    i = 2136528909;
                    break;
                case 153:
                    i = 772387570;
                    break;
                case 154:
                    i = 184296404;
                    break;
                case 155:
                    i = 1333850500;
                    break;
                case 156:
                    i = -2105570781;
                    break;
                case 157:
                    i = -504197272;
                    break;
                case 158:
                    i = -1693890021;
                    break;
                case 159:
                    i = -942183338;
                    break;
                case 160:
                    i = 461866958;
                    break;
                case 161:
                    i = 2044850506;
                    break;
                case 162:
                    i = 1659286645;
                    break;
                case 163:
                    i = -413881718;
                    break;
                case 164:
                    i = 1709829802;
                    break;
                case 165:
                    i = 1088972278;
                    break;
                case 166:
                    i = 275529791;
                    break;
                case 167:
                    i = 1495971042;
                    break;
                case 168:
                    i = -804277115;
                    break;
                case 169:
                    i = -1151608251;
                    break;
                case 170:
                    i = 1939016736;
                    break;
                case 171:
                    i = 1377266732;
                    break;
                case 172:
                    i = 1288703296;
                    break;
                case 173:
                    i = -1912862077;
                    break;
                case 174:
                    i = 990247554;
                    break;
                case 175:
                    i = 329059799;
                    break;
                case 176:
                    i = -1689697630;
                    break;
                case 177:
                    i = -1423628649;
                    break;
                case 178:
                    i = -605823150;
                    break;
                case 179:
                    i = -767808164;
                    break;
                case 180:
                    i = 1858683488;
                    break;
                case 181:
                    i = 29204166;
                    break;
                case 182:
                    i = -178598862;
                    break;
                case 183:
                    i = -1204585699;
                    break;
                case 184:
                    i = -1778611409;
                    break;
                case 185:
                    i = 1897135956;
                    break;
                case 186:
                    i = -1622724654;
                    break;
                case 187:
                    i = -1481900971;
                    break;
                case 188:
                    i = -454087678;
                    break;
                case 189:
                    i = 1420701342;
                    break;
                case 190:
                    i = -830948553;
                    break;
                case 191:
                    i = 1417582007;
                    break;
                case 192:
                    i = 836045452;
                    break;
                case 193:
                    i = 1398505214;
                    break;
                case 194:
                    i = -1393932103;
                    break;
                case 195:
                    i = -1456859744;
                    break;
                case 196:
                    i = 374059599;
                    break;
                case 197:
                    i = -1041271418;
                    break;
                case 198:
                    i = 1062807464;
                    break;
                case 199:
                    i = -362866033;
                    break;
                case 200:
                    i = -551992470;
                    break;
                case 201:
                    i = 1680027756;
                    break;
                case 202:
                    i = 2004587895;
                    break;
                case 203:
                    i = 318339984;
                    break;
                case 204:
                    i = 2022792095;
                    break;
                case 205:
                    i = 1903670987;
                    break;
                case 206:
                    i = 1507673838;
                    break;
                case 207:
                    i = -1248520267;
                    break;
                case 208:
                    i = -1627258154;
                    break;
                case 209:
                    i = -791429947;
                    break;
                case 210:
                    i = -748404480;
                    break;
                case 211:
                    i = -1150931380;
                    break;
                case 212:
                    i = -434636947;
                    break;
                case 213:
                    i = -1875141581;
                    break;
                case 214:
                    i = 1542418362;
                    break;
                case 215:
                    i = 1742448320;
                    break;
                case 216:
                    i = -1723143077;
                    break;
                case 217:
                    i = -827684682;
                    break;
                case 218:
                    i = 1688448023;
                    break;
                case 219:
                    i = -1877743113;
                    break;
                case 220:
                    i = 794267361;
                    break;
                case 221:
                    i = -117427607;
                    break;
                case 222:
                    i = -1735183412;
                    break;
                case 223:
                    i = 1251160374;
                    break;
                case 224:
                    i = 1154899055;
                    break;
                case 225:
                    i = 1080457921;
                    break;
                case 226:
                    i = 548842695;
                    break;
                case 227:
                    i = -114002689;
                    break;
                case 228:
                    i = 1532735894;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 885449486;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -672249540;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1396460722;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 343838896;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 421512331;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -868965904;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -2113437132;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1072236003;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -972712484;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1500231261;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -565895385;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -496096305;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 815578521;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -418622275;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -263838113;
                    break;
                case 244:
                    i = -1219546024;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 639420051;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 194982827;
                    break;
                case 247:
                    i = -236233092;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -2053504567;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -1246375200;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 764062721;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -967061902;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1088348904;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1732393452;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1000419388;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1590374479;
                    break;
                default:
                    i = 372651503;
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
            f179a = objArr;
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
        if (a.a.a.b.a.a.e.f.kl.bb()) {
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
            if (a.a.a.b.a.a.e.f.kl.km.u()) {
                this.c = (this.g.method_22683().method_4480() / 4) + 12;
                this.d = this.g.method_22683().method_4502() - this.f;
                if (this.g.field_1724.method_7337()) {
                    this.d -= 25;
                } else if (!this.g.field_1724.method_52535() || this.g.field_1724.method_5669() >= this.g.field_1724.method_5748()) {
                    this.d -= 38;
                } else {
                    this.d -= 48;
                }
            }
            int i = 0;
            for (class_1799 class_1799Var : this.g.field_1724.method_31548().field_7548) {
                i += 20;
                class_1799 class_1799VarE = a.a.a.a.b.b.e.e(class_1799Var);
                if (!class_1799Var.method_7960()) {
                    class_4587VarMethod_51448.method_22903();
                    int iZo = a.a.a.a.b.d.b.zo(class_1799Var);
                    int i2 = this.f / 2;
                    drawContext.method_51427(class_1799VarE, (this.c + this.e) - i, this.d + i2);
                    drawContext.method_51431(this.g.field_1772, class_1799VarE, (this.c + this.e) - i, this.d + i2);
                    float f = ((this.c + this.e) + 2) - i;
                    double d = this.d + i2;
                    Objects.requireNonNull(this.g.field_1772);
                    n.zJ(drawContext, iZo + "%", f, (float) (d - (9.0d / 4.0d)), l.a(new Color(196, 0, 0), new Color(0, 227, 0), iZo / 100.0f).getRGB(), 0.5f, true);
                    class_4587VarMethod_51448.method_22909();
                }
            }
        }
    }

    private static Object a(char c) {
        return ((Object[]) f179a)[c];
    }
}
