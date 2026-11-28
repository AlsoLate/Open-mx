package a.a.a.b.c;

import a.a.a.b.a.a.b.C;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1277;
import net.minecraft.class_1733;
import net.minecraft.class_1747;
import net.minecraft.class_1767;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2480;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3872;
import net.minecraft.class_495;
import net.minecraft.class_757;
import net.minecraft.class_9334;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/h.class */
public class h extends class_495 {
    private final class_1799[] k;
    private final class_1799 l;
    private final class_2960 j;
    static Object m;

    static {
        int i;
        byte[] bytes = "ó~VÌ\u0094o\u009b\u0002\u0012\u0004Nmõ>w¾KÀ\u0089 BË<©Ï\b\u0006Å\u0090Ù\u0087\u0002\u0098j\u001f\u008e\u0018cÝ¦Kxèñ?|»\u008bp&»àW÷_´\u000b\u00ad¼\u0080O;Oð½8\u000e\u00ad(\u008d¥\u0099\u00137Ì.ÙÓî¿".getBytes("ISO_8859_1");
        byte[] bytes2 = "Åv[Y½\u008e\u001fi".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 337874205;
                    break;
                case 1:
                    i = -2137144550;
                    break;
                case 2:
                    i = -1911316117;
                    break;
                case 3:
                    i = 1107542129;
                    break;
                case 4:
                    i = 576883162;
                    break;
                case 5:
                    i = 973709090;
                    break;
                case 6:
                    i = -1386981818;
                    break;
                case 7:
                    i = 970743436;
                    break;
                case 8:
                    i = 429718023;
                    break;
                case 9:
                    i = -805792923;
                    break;
                case 10:
                    i = -1210527288;
                    break;
                case 11:
                    i = 1512929304;
                    break;
                case 12:
                    i = 131444302;
                    break;
                case 13:
                    i = -1494244560;
                    break;
                case 14:
                    i = 603499185;
                    break;
                case 15:
                    i = -806516521;
                    break;
                case 16:
                    i = 1684656369;
                    break;
                case 17:
                    i = -413426645;
                    break;
                case 18:
                    i = 2035052911;
                    break;
                case 19:
                    i = -1979283012;
                    break;
                case 20:
                    i = 809575937;
                    break;
                case 21:
                    i = -1384240687;
                    break;
                case 22:
                    i = 641183378;
                    break;
                case 23:
                    i = -1375916528;
                    break;
                case 24:
                    i = 2061996394;
                    break;
                case 25:
                    i = -813786432;
                    break;
                case 26:
                    i = 1308519298;
                    break;
                case 27:
                    i = 505273470;
                    break;
                case 28:
                    i = -2074923014;
                    break;
                case 29:
                    i = -448716138;
                    break;
                case 30:
                    i = -1882472423;
                    break;
                case 31:
                    i = 1385813701;
                    break;
                case 32:
                    i = 461090022;
                    break;
                case 33:
                    i = 244288449;
                    break;
                case 34:
                    i = 1668420051;
                    break;
                case 35:
                    i = -2000602404;
                    break;
                case 36:
                    i = -551774075;
                    break;
                case 37:
                    i = 55223371;
                    break;
                case 38:
                    i = -536547234;
                    break;
                case 39:
                    i = 1059895657;
                    break;
                case 40:
                    i = 558225472;
                    break;
                case 41:
                    i = 1728836594;
                    break;
                case 42:
                    i = -839392916;
                    break;
                case 43:
                    i = -713810333;
                    break;
                case 44:
                    i = 754615585;
                    break;
                case 45:
                    i = 169044482;
                    break;
                case 46:
                    i = 2037147017;
                    break;
                case 47:
                    i = 272441636;
                    break;
                case 48:
                    i = -263206966;
                    break;
                case 49:
                    i = -1663753034;
                    break;
                case 50:
                    i = 890049110;
                    break;
                case 51:
                    i = -113241724;
                    break;
                case 52:
                    i = -897414230;
                    break;
                case 53:
                    i = -1908970435;
                    break;
                case 54:
                    i = 964336350;
                    break;
                case 55:
                    i = -1131000387;
                    break;
                case 56:
                    i = -1114365907;
                    break;
                case 57:
                    i = 114400059;
                    break;
                case 58:
                    i = 338362156;
                    break;
                case 59:
                    i = -1954504759;
                    break;
                case 60:
                    i = 594219513;
                    break;
                case 61:
                    i = -1451196022;
                    break;
                case 62:
                    i = 703228534;
                    break;
                case 63:
                    i = 1595010490;
                    break;
                case 64:
                    i = 2021052693;
                    break;
                case 65:
                    i = 1806528217;
                    break;
                case 66:
                    i = -1607446076;
                    break;
                case 67:
                    i = -2062756540;
                    break;
                case 68:
                    i = -693498993;
                    break;
                case 69:
                    i = 837882933;
                    break;
                case 70:
                    i = -193796320;
                    break;
                case 71:
                    i = -452384966;
                    break;
                case 72:
                    i = 1955114169;
                    break;
                case 73:
                    i = 680249145;
                    break;
                case 74:
                    i = 2093876805;
                    break;
                case 75:
                    i = -1109372365;
                    break;
                case 76:
                    i = 1380186977;
                    break;
                case 77:
                    i = 247523078;
                    break;
                case 78:
                    i = 1358039169;
                    break;
                case 79:
                    i = 2041459528;
                    break;
                case 80:
                    i = 867193828;
                    break;
                case 81:
                    i = -390369157;
                    break;
                case 82:
                    i = -1331542921;
                    break;
                case 83:
                    i = 61204653;
                    break;
                case 84:
                    i = -293253490;
                    break;
                case 85:
                    i = 293465759;
                    break;
                case 86:
                    i = -581819738;
                    break;
                case 87:
                    i = -1932492212;
                    break;
                case 88:
                    i = -636322543;
                    break;
                case 89:
                    i = 1170240079;
                    break;
                case 90:
                    i = -1310000717;
                    break;
                case 91:
                    i = -842675210;
                    break;
                case 92:
                    i = 228589074;
                    break;
                case 93:
                    i = -1916589560;
                    break;
                case 94:
                    i = -1380699661;
                    break;
                case 95:
                    i = -506628929;
                    break;
                case 96:
                    i = -430735607;
                    break;
                case 97:
                    i = 2135212109;
                    break;
                case 98:
                    i = -117813249;
                    break;
                case 99:
                    i = -975612667;
                    break;
                case 100:
                    i = -1444443395;
                    break;
                case 101:
                    i = 104310294;
                    break;
                case 102:
                    i = 1789457872;
                    break;
                case 103:
                    i = 699377047;
                    break;
                case 104:
                    i = -1039390152;
                    break;
                case 105:
                    i = 448918058;
                    break;
                case 106:
                    i = 1087827483;
                    break;
                case 107:
                    i = -1784262167;
                    break;
                case 108:
                    i = 170212440;
                    break;
                case 109:
                    i = -1446546590;
                    break;
                case 110:
                    i = 42130370;
                    break;
                case 111:
                    i = 1237239100;
                    break;
                case 112:
                    i = -1618215056;
                    break;
                case 113:
                    i = -1560930925;
                    break;
                case 114:
                    i = -2119036800;
                    break;
                case 115:
                    i = -1375477127;
                    break;
                case 116:
                    i = 146718949;
                    break;
                case 117:
                    i = 138987347;
                    break;
                case 118:
                    i = -905266852;
                    break;
                case 119:
                    i = -1778255287;
                    break;
                case 120:
                    i = -482170818;
                    break;
                case 121:
                    i = -277511249;
                    break;
                case 122:
                    i = -1138925787;
                    break;
                case 123:
                    i = 72019690;
                    break;
                case 124:
                    i = 2007567288;
                    break;
                case 125:
                    i = 1509890292;
                    break;
                case 126:
                    i = 1747015330;
                    break;
                case 127:
                    i = -176758034;
                    break;
                case 128:
                    i = 141215831;
                    break;
                case 129:
                    i = 1424741898;
                    break;
                case 130:
                    i = -550850731;
                    break;
                case 131:
                    i = 372514855;
                    break;
                case 132:
                    i = -1335783217;
                    break;
                case 133:
                    i = -240233012;
                    break;
                case 134:
                    i = 253216306;
                    break;
                case 135:
                    i = 469701880;
                    break;
                case 136:
                    i = -1982849638;
                    break;
                case 137:
                    i = -555885501;
                    break;
                case 138:
                    i = 1860139442;
                    break;
                case 139:
                    i = -565871542;
                    break;
                case 140:
                    i = 1281869588;
                    break;
                case 141:
                    i = -181392794;
                    break;
                case 142:
                    i = 1439209326;
                    break;
                case 143:
                    i = -1002029477;
                    break;
                case 144:
                    i = -657790692;
                    break;
                case 145:
                    i = 1006545753;
                    break;
                case 146:
                    i = 329658973;
                    break;
                case 147:
                    i = -986613114;
                    break;
                case 148:
                    i = 1475413731;
                    break;
                case 149:
                    i = 1153258917;
                    break;
                case 150:
                    i = 2042349275;
                    break;
                case 151:
                    i = 438487216;
                    break;
                case 152:
                    i = -708135887;
                    break;
                case 153:
                    i = 1449769376;
                    break;
                case 154:
                    i = -425235209;
                    break;
                case 155:
                    i = 113883648;
                    break;
                case 156:
                    i = 231776806;
                    break;
                case 157:
                    i = -1923282775;
                    break;
                case 158:
                    i = -220230360;
                    break;
                case 159:
                    i = 1412633260;
                    break;
                case 160:
                    i = -1895147505;
                    break;
                case 161:
                    i = -1454109673;
                    break;
                case 162:
                    i = 573884590;
                    break;
                case 163:
                    i = 1936147843;
                    break;
                case 164:
                    i = 1355705581;
                    break;
                case 165:
                    i = -550739646;
                    break;
                case 166:
                    i = 144703006;
                    break;
                case 167:
                    i = -776390652;
                    break;
                case 168:
                    i = 1128752224;
                    break;
                case 169:
                    i = 1174827310;
                    break;
                case 170:
                    i = -659571844;
                    break;
                case 171:
                    i = -253077422;
                    break;
                case 172:
                    i = -1545243760;
                    break;
                case 173:
                    i = -999297900;
                    break;
                case 174:
                    i = -2023265067;
                    break;
                case 175:
                    i = -268997150;
                    break;
                case 176:
                    i = -946420425;
                    break;
                case 177:
                    i = 573755482;
                    break;
                case 178:
                    i = 2006326497;
                    break;
                case 179:
                    i = -1598828931;
                    break;
                case 180:
                    i = 1478826667;
                    break;
                case 181:
                    i = -1029621491;
                    break;
                case 182:
                    i = -858675868;
                    break;
                case 183:
                    i = 814670832;
                    break;
                case 184:
                    i = 2024851924;
                    break;
                case 185:
                    i = -1175027019;
                    break;
                case 186:
                    i = 664702069;
                    break;
                case 187:
                    i = 440010942;
                    break;
                case 188:
                    i = 70157075;
                    break;
                case 189:
                    i = 1659534779;
                    break;
                case 190:
                    i = 538705778;
                    break;
                case 191:
                    i = 950223943;
                    break;
                case 192:
                    i = -783390041;
                    break;
                case 193:
                    i = 1209778260;
                    break;
                case 194:
                    i = -1911642666;
                    break;
                case 195:
                    i = -1139052127;
                    break;
                case 196:
                    i = 512246711;
                    break;
                case 197:
                    i = 1539460717;
                    break;
                case 198:
                    i = -1281609269;
                    break;
                case 199:
                    i = -1497056860;
                    break;
                case 200:
                    i = -1737363473;
                    break;
                case 201:
                    i = -680779364;
                    break;
                case 202:
                    i = 246741772;
                    break;
                case 203:
                    i = -1345286319;
                    break;
                case 204:
                    i = -1052613089;
                    break;
                case 205:
                    i = 966352525;
                    break;
                case 206:
                    i = -1152910435;
                    break;
                case 207:
                    i = -1142782872;
                    break;
                case 208:
                    i = 1538578923;
                    break;
                case 209:
                    i = 942023860;
                    break;
                case 210:
                    i = 1899033497;
                    break;
                case 211:
                    i = -564158063;
                    break;
                case 212:
                    i = 849660323;
                    break;
                case 213:
                    i = -255043701;
                    break;
                case 214:
                    i = -1147689227;
                    break;
                case 215:
                    i = 1506289351;
                    break;
                case 216:
                    i = -1829428249;
                    break;
                case 217:
                    i = 1961348844;
                    break;
                case 218:
                    i = -1217240104;
                    break;
                case 219:
                    i = -1095511425;
                    break;
                case 220:
                    i = -874397491;
                    break;
                case 221:
                    i = 390839707;
                    break;
                case 222:
                    i = -1823651176;
                    break;
                case 223:
                    i = -404284248;
                    break;
                case 224:
                    i = 1543229279;
                    break;
                case 225:
                    i = -1163897149;
                    break;
                case 226:
                    i = 110822403;
                    break;
                case 227:
                    i = -1736836142;
                    break;
                case 228:
                    i = 1007094644;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 548135392;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -907351705;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1164911935;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 905364732;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -950345674;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -1096042994;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -1868239736;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -223929047;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -611391493;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1541496144;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 234297320;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -2048917384;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -604746338;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1084723252;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1761913041;
                    break;
                case 244:
                    i = -1292585786;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1684350197;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1799221867;
                    break;
                case 247:
                    i = 473452147;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -164883491;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -586279457;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1846986531;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 374421626;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -313868665;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -278015167;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -2030207490;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1688117966;
                    break;
                default:
                    i = -178656049;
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
            m = objArr;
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

    public boolean method_25406(double mouseX, double mouseY, int button) {
        return false;
    }

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        if (keyCode != 256 && !a.a.a.a.b.a.Bh.field_1690.field_1822.method_1417(keyCode, scanCode)) {
            return false;
        }
        method_25419();
        return true;
    }

    protected void method_2389(class_332 context, float delta, int mouseX, int mouseY) {
        Color colorM = m(this.l);
        RenderSystem.setShader(class_757::method_34542);
        RenderSystem.setShaderColor(colorM.getRed() / 255.0f, colorM.getGreen() / 255.0f, colorM.getBlue() / 255.0f, colorM.getAlpha() / 255.0f);
        context.method_25302(this.j, (this.field_22789 - this.field_2792) / 2, (this.field_22790 - this.field_2779) / 2, 0, 0, this.field_2792, this.field_2779);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public h(class_1799 storageBlock, class_1799[] contents) {
        super(new class_1733(0, a.a.a.a.b.a.Bh.field_1724.method_31548(), new class_1277(contents)), a.a.a.a.b.a.Bh.field_1724.method_31548(), storageBlock.method_7964());
        this.j = class_2960.method_60654((String) n((char) 1740636160));
        this.k = contents;
        this.l = storageBlock;
    }

    public static Color m(class_1799 shulkerItem) {
        class_1747 class_1747VarMethod_7909 = shulkerItem.method_7909();
        if (class_1747VarMethod_7909 instanceof class_1747) {
            class_2480 class_2480VarMethod_7711 = class_1747VarMethod_7909.method_7711();
            if (class_2480VarMethod_7711 instanceof class_2480) {
                class_1767 class_1767VarMethod_10528 = class_2480VarMethod_7711.method_10528();
                return class_1767VarMethod_10528 == null ? Color.WHITE : new Color(class_1767VarMethod_10528.method_7787());
            }
        }
        return Color.WHITE;
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        if (button != 2 || this.field_2787 == null || this.field_2787.method_7677().method_7960() || !a.a.a.a.b.a.Bh.field_1724.field_7512.method_34255().method_7960()) {
            return false;
        }
        class_1799 class_1799VarMethod_7677 = this.field_2787.method_7677();
        if (C.BT(class_1799VarMethod_7677) || class_1799VarMethod_7677.method_7909() == class_1802.field_8466) {
            return C.BV(this.field_2787.method_7677(), this.k, false);
        }
        if (class_1799VarMethod_7677.method_57824(class_9334.field_49606) == null && class_1799VarMethod_7677.method_57824(class_9334.field_49653) == null) {
            return false;
        }
        method_25419();
        a.a.a.a.b.a.Bh.method_1507(new class_3872(class_3872.class_3931.method_17562(class_1799VarMethod_7677)));
        return true;
    }

    public boolean method_16803(int keyCode, int scanCode, int modifiers) {
        if (keyCode != 256) {
            return false;
        }
        method_25419();
        return true;
    }

    private static Object n(char c) {
        return ((Object[]) m)[c];
    }
}
