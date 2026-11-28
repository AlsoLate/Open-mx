package a.a.a.b.c.f.a;

import a.a.a.a.b.b.c;
import a.a.a.b.c.b.a.h;
import a.a.a.c.a.C0187j;
import a.a.a.c.a.l;
import a.a.a.c.a.v;
import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1074;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_332;
import net.minecraft.class_3544;
import net.minecraft.class_3675;
import net.minecraft.class_757;
import net.minecraft.class_7923;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/f/a/a.class */
public class a extends a.a.a.b.c.f.b {
    private String f;
    private final ArrayList c;
    private boolean d;
    private final ArrayList b;
    private boolean e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.a.a.c.a f182a;
    static Object g;

    @Override // a.a.a.b.c.f.b
    public void d(char key, int keyCode) {
        if (class_3544.method_57175(key) && this.e) {
            this.f += key;
            f();
        }
    }

    static {
        int i;
        byte[] bytes = "e\npJp 6ê¸ÁIö\u0095¨\u009cZùÈ\u009b¾Æ¥¥°Ã7I\u008f$NrE\u0007\u0019_ {\u0099\u0019O(Dq\u0095$¨Ò1@fs\u008c»¦Þ·9Ä\u008d5\u000b\u0004Tön`\\\u0096\u0087PãBÂ,øa\u0007\u0002Òñ½K\u000e\u0015%\u001b\u00adû\r´\u0012\u0091éÄ\u001e\u008aää\u0093¼¢\u0017¿\u0004R5Á{/a¾uÁÇÁ\u0005G\u0011\u009e,".getBytes("ISO_8859_1");
        byte[] bytes2 = "Xè?\u0001ÿïx¾".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -673642733;
                    break;
                case 1:
                    i = -1779160903;
                    break;
                case 2:
                    i = -513047865;
                    break;
                case 3:
                    i = 957928981;
                    break;
                case 4:
                    i = -1000274096;
                    break;
                case 5:
                    i = 486304957;
                    break;
                case 6:
                    i = 1315971560;
                    break;
                case 7:
                    i = 1928982338;
                    break;
                case 8:
                    i = 252902622;
                    break;
                case 9:
                    i = -156628826;
                    break;
                case 10:
                    i = 4954540;
                    break;
                case 11:
                    i = -720047307;
                    break;
                case 12:
                    i = -1410798298;
                    break;
                case 13:
                    i = 744317489;
                    break;
                case 14:
                    i = -2051220892;
                    break;
                case 15:
                    i = -2146538642;
                    break;
                case 16:
                    i = 724136385;
                    break;
                case 17:
                    i = 1659126118;
                    break;
                case 18:
                    i = 82626858;
                    break;
                case 19:
                    i = 1130010079;
                    break;
                case 20:
                    i = -361297004;
                    break;
                case 21:
                    i = 1513386247;
                    break;
                case 22:
                    i = 1676360456;
                    break;
                case 23:
                    i = -996448820;
                    break;
                case 24:
                    i = 1296472256;
                    break;
                case 25:
                    i = -1803010621;
                    break;
                case 26:
                    i = -115440831;
                    break;
                case 27:
                    i = -1198342864;
                    break;
                case 28:
                    i = 1771350074;
                    break;
                case 29:
                    i = -717618310;
                    break;
                case 30:
                    i = 1450410381;
                    break;
                case 31:
                    i = -1466846286;
                    break;
                case 32:
                    i = -354760539;
                    break;
                case 33:
                    i = 2043440625;
                    break;
                case 34:
                    i = 1283945412;
                    break;
                case 35:
                    i = 175642011;
                    break;
                case 36:
                    i = -473751153;
                    break;
                case 37:
                    i = 711003142;
                    break;
                case 38:
                    i = 1088679963;
                    break;
                case 39:
                    i = 484806460;
                    break;
                case 40:
                    i = 539619804;
                    break;
                case 41:
                    i = 1253530117;
                    break;
                case 42:
                    i = -1493643865;
                    break;
                case 43:
                    i = 661654768;
                    break;
                case 44:
                    i = 1507966926;
                    break;
                case 45:
                    i = 2112513870;
                    break;
                case 46:
                    i = 235327254;
                    break;
                case 47:
                    i = 1976123920;
                    break;
                case 48:
                    i = -1532471323;
                    break;
                case 49:
                    i = -2050769764;
                    break;
                case 50:
                    i = 837383179;
                    break;
                case 51:
                    i = -822638575;
                    break;
                case 52:
                    i = -167256158;
                    break;
                case 53:
                    i = -1629605893;
                    break;
                case 54:
                    i = -1327681046;
                    break;
                case 55:
                    i = -714843657;
                    break;
                case 56:
                    i = -306142590;
                    break;
                case 57:
                    i = 222014385;
                    break;
                case 58:
                    i = 138603044;
                    break;
                case 59:
                    i = -607836059;
                    break;
                case 60:
                    i = -670211447;
                    break;
                case 61:
                    i = -174244440;
                    break;
                case 62:
                    i = -851931133;
                    break;
                case 63:
                    i = 1678339881;
                    break;
                case 64:
                    i = 1172126838;
                    break;
                case 65:
                    i = 2132597163;
                    break;
                case 66:
                    i = 1995052096;
                    break;
                case 67:
                    i = -356314422;
                    break;
                case 68:
                    i = -717521254;
                    break;
                case 69:
                    i = -226711747;
                    break;
                case 70:
                    i = -1359136875;
                    break;
                case 71:
                    i = 1898743490;
                    break;
                case 72:
                    i = -1093730303;
                    break;
                case 73:
                    i = -1986536095;
                    break;
                case 74:
                    i = -609367053;
                    break;
                case 75:
                    i = -1404938845;
                    break;
                case 76:
                    i = 702532734;
                    break;
                case 77:
                    i = -1919067977;
                    break;
                case 78:
                    i = 1314356728;
                    break;
                case 79:
                    i = -23335213;
                    break;
                case 80:
                    i = -269797712;
                    break;
                case 81:
                    i = 1853658121;
                    break;
                case 82:
                    i = 998587978;
                    break;
                case 83:
                    i = -1224091258;
                    break;
                case 84:
                    i = 2025566416;
                    break;
                case 85:
                    i = -1653493379;
                    break;
                case 86:
                    i = -563228536;
                    break;
                case 87:
                    i = 633192404;
                    break;
                case 88:
                    i = 1635444625;
                    break;
                case 89:
                    i = 539331423;
                    break;
                case 90:
                    i = 474491085;
                    break;
                case 91:
                    i = 1193468111;
                    break;
                case 92:
                    i = 965350397;
                    break;
                case 93:
                    i = 1168326435;
                    break;
                case 94:
                    i = -883322876;
                    break;
                case 95:
                    i = 1020519062;
                    break;
                case 96:
                    i = 1616213610;
                    break;
                case 97:
                    i = 1655994964;
                    break;
                case 98:
                    i = -917844143;
                    break;
                case 99:
                    i = -326822148;
                    break;
                case 100:
                    i = -451581810;
                    break;
                case 101:
                    i = -2075491858;
                    break;
                case 102:
                    i = 460371528;
                    break;
                case 103:
                    i = -1601657365;
                    break;
                case 104:
                    i = -1245671482;
                    break;
                case 105:
                    i = 615633664;
                    break;
                case 106:
                    i = -309864398;
                    break;
                case 107:
                    i = -805031412;
                    break;
                case 108:
                    i = -1030226162;
                    break;
                case 109:
                    i = -274023365;
                    break;
                case 110:
                    i = -550874492;
                    break;
                case 111:
                    i = -1941574748;
                    break;
                case 112:
                    i = 1760521141;
                    break;
                case 113:
                    i = -765371360;
                    break;
                case 114:
                    i = 1497491561;
                    break;
                case 115:
                    i = -551476191;
                    break;
                case 116:
                    i = 929083744;
                    break;
                case 117:
                    i = 182705493;
                    break;
                case 118:
                    i = -1171794357;
                    break;
                case 119:
                    i = 2048449869;
                    break;
                case 120:
                    i = 1086019812;
                    break;
                case 121:
                    i = -1084366689;
                    break;
                case 122:
                    i = -599319677;
                    break;
                case 123:
                    i = -509551761;
                    break;
                case 124:
                    i = -554315209;
                    break;
                case 125:
                    i = 877424438;
                    break;
                case 126:
                    i = -1758647087;
                    break;
                case 127:
                    i = 421804159;
                    break;
                case 128:
                    i = 896506589;
                    break;
                case 129:
                    i = -498211370;
                    break;
                case 130:
                    i = 1497382872;
                    break;
                case 131:
                    i = 906661645;
                    break;
                case 132:
                    i = 2133883631;
                    break;
                case 133:
                    i = 342205010;
                    break;
                case 134:
                    i = 1209116346;
                    break;
                case 135:
                    i = 132326167;
                    break;
                case 136:
                    i = 1673697854;
                    break;
                case 137:
                    i = 113475826;
                    break;
                case 138:
                    i = -1716130545;
                    break;
                case 139:
                    i = -1267750789;
                    break;
                case 140:
                    i = 554310873;
                    break;
                case 141:
                    i = -1600431293;
                    break;
                case 142:
                    i = 703837271;
                    break;
                case 143:
                    i = 633247667;
                    break;
                case 144:
                    i = 1532388853;
                    break;
                case 145:
                    i = 1234774387;
                    break;
                case 146:
                    i = -172660194;
                    break;
                case 147:
                    i = 18819040;
                    break;
                case 148:
                    i = 873884135;
                    break;
                case 149:
                    i = 960650506;
                    break;
                case 150:
                    i = -449220094;
                    break;
                case 151:
                    i = 2109168042;
                    break;
                case 152:
                    i = -732268098;
                    break;
                case 153:
                    i = 744337484;
                    break;
                case 154:
                    i = -1791011154;
                    break;
                case 155:
                    i = 1797697453;
                    break;
                case 156:
                    i = -1478260155;
                    break;
                case 157:
                    i = 646347141;
                    break;
                case 158:
                    i = 136839639;
                    break;
                case 159:
                    i = -2111405531;
                    break;
                case 160:
                    i = -248978572;
                    break;
                case 161:
                    i = -861850976;
                    break;
                case 162:
                    i = -320195335;
                    break;
                case 163:
                    i = 1287851689;
                    break;
                case 164:
                    i = 1404741146;
                    break;
                case 165:
                    i = -1136994788;
                    break;
                case 166:
                    i = -1977896750;
                    break;
                case 167:
                    i = -1881761617;
                    break;
                case 168:
                    i = 838381672;
                    break;
                case 169:
                    i = -734712482;
                    break;
                case 170:
                    i = 442677475;
                    break;
                case 171:
                    i = -970825425;
                    break;
                case 172:
                    i = -629491865;
                    break;
                case 173:
                    i = -1195490225;
                    break;
                case 174:
                    i = 1017837887;
                    break;
                case 175:
                    i = 1962357912;
                    break;
                case 176:
                    i = 704620857;
                    break;
                case 177:
                    i = -2018405080;
                    break;
                case 178:
                    i = -256644076;
                    break;
                case 179:
                    i = -1793472979;
                    break;
                case 180:
                    i = 1971826988;
                    break;
                case 181:
                    i = 124100910;
                    break;
                case 182:
                    i = -818001284;
                    break;
                case 183:
                    i = 112017273;
                    break;
                case 184:
                    i = -694328181;
                    break;
                case 185:
                    i = -254736968;
                    break;
                case 186:
                    i = -679403156;
                    break;
                case 187:
                    i = -1095722526;
                    break;
                case 188:
                    i = -1224213813;
                    break;
                case 189:
                    i = -350335871;
                    break;
                case 190:
                    i = 1357291671;
                    break;
                case 191:
                    i = -1505643031;
                    break;
                case 192:
                    i = 845782875;
                    break;
                case 193:
                    i = -2106196906;
                    break;
                case 194:
                    i = 463188936;
                    break;
                case 195:
                    i = -1180481605;
                    break;
                case 196:
                    i = 1625960019;
                    break;
                case 197:
                    i = -1170559390;
                    break;
                case 198:
                    i = 192738137;
                    break;
                case 199:
                    i = -181337370;
                    break;
                case 200:
                    i = 1061155674;
                    break;
                case 201:
                    i = -1133828239;
                    break;
                case 202:
                    i = -224486883;
                    break;
                case 203:
                    i = -885019508;
                    break;
                case 204:
                    i = -479381029;
                    break;
                case 205:
                    i = -1063598201;
                    break;
                case 206:
                    i = 710175902;
                    break;
                case 207:
                    i = -576918803;
                    break;
                case 208:
                    i = 1268960861;
                    break;
                case 209:
                    i = 1160822207;
                    break;
                case 210:
                    i = 1048170145;
                    break;
                case 211:
                    i = 1379731317;
                    break;
                case 212:
                    i = -215697162;
                    break;
                case 213:
                    i = -1851598302;
                    break;
                case 214:
                    i = -569805281;
                    break;
                case 215:
                    i = -2099052964;
                    break;
                case 216:
                    i = -1458584394;
                    break;
                case 217:
                    i = -1469517800;
                    break;
                case 218:
                    i = 286750661;
                    break;
                case 219:
                    i = -848201363;
                    break;
                case 220:
                    i = -340543975;
                    break;
                case 221:
                    i = 263330960;
                    break;
                case 222:
                    i = -1774743399;
                    break;
                case 223:
                    i = -1537627853;
                    break;
                case 224:
                    i = 1646210944;
                    break;
                case 225:
                    i = 1756718330;
                    break;
                case 226:
                    i = 193262706;
                    break;
                case 227:
                    i = -2037967948;
                    break;
                case 228:
                    i = 1639427466;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1291092523;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 2032141044;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 2054538360;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1064756589;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1545060215;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -146167554;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -351110583;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1537073298;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 643987930;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 2022395687;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 484098915;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1670807484;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1512522795;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1674944925;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -928180680;
                    break;
                case 244:
                    i = 643629382;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 595459696;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1114604050;
                    break;
                case 247:
                    i = 236415743;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 2136858081;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 464355947;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1523447993;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -755706935;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1605556804;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1767677864;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -752530892;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1609491732;
                    break;
                default:
                    i = -1621751020;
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
            Object[] objArr = new Object[9];
            g = objArr;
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

    private void f() {
        this.c.clear();
        t();
        int i = 0;
        for (class_1792 class_1792Var : class_7923.field_41178) {
            if (this.f.equals((String) i((char) (-1662976000))) || this.f.isEmpty() || class_1792Var.method_7876().contains(this.f) || class_1792Var.method_7848().getString().toLowerCase().contains(this.f.toLowerCase())) {
                this.c.add(new b(i, i * 20, class_1792Var, class_1792Var.method_7876()));
                i++;
            }
        }
    }

    private void e() {
        this.b.clear();
        int i = 0;
        for (class_1792 class_1792Var : class_7923.field_41178) {
            a.a.a.c.a aVar = this.f182a;
            if (!(aVar instanceof C0187j)) {
                a.a.a.c.a aVar2 = this.f182a;
                if ((aVar2 instanceof v) && ((v) aVar2).Y(class_1792Var.method_7876())) {
                    this.b.add(new b(i, i * 20, class_1792Var.method_8389(), class_1792Var.method_7876()));
                    i++;
                }
            } else if (((C0187j) aVar).G(class_1792Var.method_7876())) {
                this.b.add(new b(i, i * 20, class_1792Var.method_8389(), class_1792Var.method_7876()));
                i++;
            }
        }
    }

    @Override // a.a.a.b.c.f.b
    public void b(double mouseX, double mouseY, int button) {
        super.b(mouseX, mouseY, button);
        if (c.dM(mouseX, mouseY, k() + 8.0f, m() + 19.0f, 52.0d, 19.0d)) {
            this.d = true;
            t();
        }
        if (c.dM(mouseX, mouseY, k() + 54.0f, m() + 19.0f, 70.0d, 19.0d)) {
            this.d = false;
            t();
        }
        if (c.dM(mouseX, mouseY, (k() + o()) - 90.0f, m() + 3.0f, 70.0d, 10.0d)) {
            this.e = true;
            this.f = (String) i((char) (-121896959));
        }
        for (b bVar : Lists.newArrayList(this.d ? this.c : this.b)) {
            if (((int) (bVar.K + m() + 50.0f)) + s() <= m() + q()) {
                String strReplace = bVar.T().replace((String) i((char) (-115277822)), (String) i((char) (-845611007))).replace((String) i((char) 233439235), (String) i((char) (-1723990015)));
                if (c.dM(mouseX, mouseY, (k() + o()) - 20.0f, bVar.K + m() + 35.0f + s(), 10.0d, 10.0d)) {
                    boolean zAnyMatch = this.b.stream().anyMatch(sI -> {
                        return Objects.equals(sI.T(), bVar.M);
                    });
                    if (this.d && !zAnyMatch) {
                        a.a.a.c.a aVar = this.f182a;
                        if (aVar instanceof C0187j) {
                            C0187j c0187j = (C0187j) aVar;
                            if (!c0187j.G(strReplace)) {
                                c0187j.I(strReplace);
                                e();
                            }
                        } else {
                            a.a.a.c.a aVar2 = this.f182a;
                            if (aVar2 instanceof v) {
                                v vVar = (v) aVar2;
                                if (!vVar.Y(strReplace)) {
                                    vVar.I(strReplace);
                                    e();
                                }
                            }
                        }
                    }
                    a.a.a.c.a aVar3 = this.f182a;
                    if (aVar3 instanceof C0187j) {
                        ((C0187j) aVar3).H(strReplace);
                    } else {
                        a.a.a.c.a aVar4 = this.f182a;
                        if (aVar4 instanceof v) {
                            ((v) aVar4).H(strReplace);
                        }
                    }
                    e();
                }
            }
        }
    }

    public a(a.a.a.c.a manager) {
        this((a.a.a.a.b.a.Bh.method_22683().method_4486() / 2.0f) - 100.0f, (a.a.a.a.b.a.Bh.method_22683().method_4502() / 2.0f) - 150.0f, 200.0f, 300.0f, manager);
    }

    public a(float x, float y, float width, float height, a.a.a.c.a manager) {
        super(x, y, width, height);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = true;
        this.e = false;
        this.f = (String) i((char) 944898048);
        this.f182a = manager;
        e();
        int i = 0;
        for (class_2248 class_2248Var : class_7923.field_41175) {
            this.c.add(new b(i, i * 20, class_2248Var.method_8389(), class_2248Var.method_9539()));
            i++;
        }
        for (class_1792 class_1792Var : class_7923.field_41178) {
            this.c.add(new b(i, i * 20, class_1792Var, class_1792Var.method_7876()));
            i++;
        }
    }

    @Override // a.a.a.b.c.f.b
    public void c(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 70 && (class_3675.method_15987(a.a.a.a.b.a.Bh.method_22683().method_4490(), 341) || class_3675.method_15987(a.a.a.a.b.a.Bh.method_22683().method_4490(), 345))) {
            this.e = !this.e;
        }
        if (this.e) {
            switch (keyCode) {
                case 32:
                    this.f += " ";
                    break;
                case 256:
                    this.e = false;
                    this.f = (String) i((char) (-377159680));
                    f();
                    break;
                case avcodec.AV_CODEC_ID_QOI /* 259 */:
                    this.f = h.IH(this.f);
                    f();
                    if (Objects.equals(this.f, (String) i((char) 721682433))) {
                        this.e = false;
                        this.f = (String) i((char) (-1704591360));
                        break;
                    }
                    break;
            }
        }
    }

    @Override // a.a.a.b.c.f.b
    public void a(class_332 context, int mouseX, int mouseY) {
        super.a(context, mouseX, mouseY);
        c.dI(context.method_51448(), (k() + o()) - 90.0f, m() + 3.0f, 70.0f, 10.0f, c.dM((double) mouseX, (double) mouseY, (double) ((k() + o()) - 90.0f), (double) (m() + 3.0f), 70.0d, 10.0d) ? new Color(-981236861, true) : new Color(-984131753, true));
        l.b.P(context.method_51448(), this.f, (k() + o()) - 86.0f, m() + 7.0f, new Color(14013909).getRGB());
        RenderSystem.setShader(class_757::method_34540);
        int rgb = this.d ? new Color(14013909).getRGB() : Color.GRAY.getRGB();
        int rgb2 = this.d ? Color.GRAY.getRGB() : new Color(12434877).getRGB();
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        class_287VarMethod_60827.method_22912(k() + 1.5f, m() + 29.0f, 0.0f).method_39415(Color.DARK_GRAY.getRGB());
        class_287VarMethod_60827.method_22912(k() + 8.0f, m() + 29.0f, 0.0f).method_39415(rgb);
        class_287VarMethod_60827.method_22912(k() + 8.0f, m() + 19.0f, 0.0f).method_39415(rgb);
        class_287VarMethod_60827.method_22912(k() + 48.0f, m() + 19.0f, 0.0f).method_39415(rgb);
        class_287VarMethod_60827.method_22912(k() + 54.0f, m() + 29.0f, 0.0f).method_39415(rgb);
        class_287VarMethod_60827.method_22912(k() + 52.0f, m() + 25.0f, 0.0f).method_39415(rgb2);
        class_287VarMethod_60827.method_22912(k() + 52.0f, m() + 19.0f, 0.0f).method_39415(rgb2);
        class_287VarMethod_60827.method_22912(k() + 92.0f, m() + 19.0f, 0.0f).method_39415(rgb2);
        class_287VarMethod_60827.method_22912(k() + 100.0f, m() + 29.0f, 0.0f).method_39415(Color.GRAY.getRGB());
        class_287VarMethod_60827.method_22912((k() + o()) - 1.0f, m() + 29.0f, 0.0f).method_39415(Color.DARK_GRAY.getRGB());
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        l.b.P(context.method_51448(), (String) i((char) (-277151740)), k() + 25.0f, m() + 25.0f, rgb);
        l.b.P(context.method_51448(), (String) i((char) (-506003451)), k() + 60.0f, m() + 25.0f, rgb2);
        if (!this.d && this.b.isEmpty()) {
            l.f189a.W(context.method_51448(), (String) i((char) 224133126), k() + (o() / 2.0f), m() + (q() / 2.0f), new Color(12434877).getRGB());
        }
        context.method_44379((int) k(), (int) (m() + 30.0f), (int) (k() + o()), (int) ((m() + q()) - 1.0f));
        for (b bVar : this.d ? this.c : this.b) {
            if (bVar.K + m() + 25.0f + s() <= m() + q() && bVar.K + s() + m() + 10.0f >= m()) {
                context.method_51448().method_22903();
                context.method_51448().method_46416(k() + 6.0f, bVar.K + m() + 32.0f + s(), 0.0f);
                context.method_51427(bVar.S().method_7854(), 0, 0);
                context.method_51448().method_22909();
                l.f189a.P(context.method_51448(), class_1074.method_4662(bVar.T(), new Object[0]), k() + 26.0f, bVar.K + m() + 38.0f + s(), new Color(12434877).getRGB());
                c.dI(context.method_51448(), (k() + o()) - 20.0f, bVar.K + m() + 35.0f + s(), 11.0f, 11.0f, c.dM((double) mouseX, (double) mouseY, (double) ((k() + o()) - 20.0f), (double) (((bVar.K + m()) + 35.0f) + s()), 11.0d, 11.0d) ? new Color(-981828998, true) : new Color(-984131753, true));
                boolean zAnyMatch = this.b.stream().anyMatch(sI -> {
                    return Objects.equals(sI.M, bVar.M);
                });
                if (!this.d || zAnyMatch) {
                    l.f189a.P(context.method_51448(), (String) i((char) (-1734148088)), ((double) (k() + o())) - 16.5d, ((double) (bVar.K + m())) + 37.5d + ((double) s()), -1);
                } else {
                    l.f189a.P(context.method_51448(), (String) i((char) 58982407), (k() + o()) - 17.0f, bVar.K + m() + 37.0f + s(), -1);
                }
            }
        }
        u((this.d ? this.c : this.b).size() * 20);
        context.method_44380();
    }

    private static Object i(char c) {
        return ((Object[]) g)[c];
    }
}
