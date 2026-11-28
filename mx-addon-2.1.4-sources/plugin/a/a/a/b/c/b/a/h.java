package a.a.a.b.c.b.a;

import a.a.a.a.b.a.C0031b;
import a.a.a.a.b.b.l;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.EnumC0171l;
import java.awt.Color;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_3728;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/b/a/h.class */
public class h extends d {
    private final a.a.a.b.a.b.b.h Vd;
    public boolean ME;
    private static boolean Vc;
    private static final C0031b Vb;
    private String MF;
    static Object Ve;

    @Override // a.a.a.b.c.b.a.d
    public boolean cg() {
        return !this.ME;
    }

    @Override // a.a.a.b.c.b.b
    public void ok(int key) {
        if (this.ME) {
            switch (key) {
                case 86:
                    if (class_3675.method_15987(Bh.method_22683().method_4490(), 341)) {
                        Cb(this.MF + class_3728.method_27556(Bh));
                        break;
                    }
                    break;
                case 256:
                    this.ME = false;
                    break;
                case avcodec.AV_CODEC_ID_VBN /* 257 */:
                case 335:
                    Ca();
                    break;
                case avcodec.AV_CODEC_ID_QOI /* 259 */:
                    Cb(IH(this.MF));
                    break;
            }
        }
    }

    @Override // a.a.a.b.c.b.a.d
    public void bd() {
        Cb(this.Vd.ab());
        this.ME = !this.ME;
    }

    @Override // a.a.a.b.c.b.a.d, a.a.a.b.c.b.b
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton != 0 || !sJ(mouseX, mouseY) || !class_3675.method_15987(Bh.method_22683().method_4490(), 340)) {
            super.cf(mouseX, mouseY, mouseButton);
            return;
        }
        this.ME = false;
        this.MF = (String) IJ((char) 1191051264);
        this.Vd.ad(this.Vd.ae());
        uv();
    }

    static {
        int i;
        byte[] bytes = "\u009cN½¹Nq$¤BÑ:î\u009a¼8íyet\"\u0083ÀÀ\u0093\u0085ø\b\u0084½»l2\b¤}¡j\u0011ò\u008e\u0084IZÔÄ`ì}w\u001e¸g¤6ú¤".getBytes("ISO_8859_1");
        byte[] bytes2 = "FWË6DN>¶".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 319819877;
                    break;
                case 1:
                    i = -1663966804;
                    break;
                case 2:
                    i = 496157214;
                    break;
                case 3:
                    i = 957172651;
                    break;
                case 4:
                    i = 343990530;
                    break;
                case 5:
                    i = -930231779;
                    break;
                case 6:
                    i = 1410698195;
                    break;
                case 7:
                    i = 34471412;
                    break;
                case 8:
                    i = -1241439331;
                    break;
                case 9:
                    i = -1707959628;
                    break;
                case 10:
                    i = -488729453;
                    break;
                case 11:
                    i = 831670806;
                    break;
                case 12:
                    i = 1181968462;
                    break;
                case 13:
                    i = 1799011603;
                    break;
                case 14:
                    i = -1146750807;
                    break;
                case 15:
                    i = -1349796494;
                    break;
                case 16:
                    i = 1103444040;
                    break;
                case 17:
                    i = 1461573266;
                    break;
                case 18:
                    i = 1218913849;
                    break;
                case 19:
                    i = -1725286881;
                    break;
                case 20:
                    i = 223432134;
                    break;
                case 21:
                    i = 2030566502;
                    break;
                case 22:
                    i = 652276696;
                    break;
                case 23:
                    i = -1565219770;
                    break;
                case 24:
                    i = 1210478023;
                    break;
                case 25:
                    i = 1251324882;
                    break;
                case 26:
                    i = -283837496;
                    break;
                case 27:
                    i = 1272389071;
                    break;
                case 28:
                    i = -648335527;
                    break;
                case 29:
                    i = -1036491556;
                    break;
                case 30:
                    i = 1800986504;
                    break;
                case 31:
                    i = -583420723;
                    break;
                case 32:
                    i = -263700286;
                    break;
                case 33:
                    i = 803170540;
                    break;
                case 34:
                    i = 2101279730;
                    break;
                case 35:
                    i = 897952013;
                    break;
                case 36:
                    i = -1777860081;
                    break;
                case 37:
                    i = 1438503939;
                    break;
                case 38:
                    i = 1187224320;
                    break;
                case 39:
                    i = -164303070;
                    break;
                case 40:
                    i = 104042209;
                    break;
                case 41:
                    i = 163946149;
                    break;
                case 42:
                    i = -377039212;
                    break;
                case 43:
                    i = -270398225;
                    break;
                case 44:
                    i = -473794423;
                    break;
                case 45:
                    i = -1091251463;
                    break;
                case 46:
                    i = -475362239;
                    break;
                case 47:
                    i = 1888276559;
                    break;
                case 48:
                    i = 930341529;
                    break;
                case 49:
                    i = -1541808342;
                    break;
                case 50:
                    i = -349227432;
                    break;
                case 51:
                    i = -1632993183;
                    break;
                case 52:
                    i = 2088547600;
                    break;
                case 53:
                    i = -864009229;
                    break;
                case 54:
                    i = 1327594044;
                    break;
                case 55:
                    i = -1877061546;
                    break;
                case 56:
                    i = 1872761607;
                    break;
                case 57:
                    i = -699985162;
                    break;
                case 58:
                    i = -1265254237;
                    break;
                case 59:
                    i = -1499374646;
                    break;
                case 60:
                    i = -913025359;
                    break;
                case 61:
                    i = 1043802642;
                    break;
                case 62:
                    i = 1267610647;
                    break;
                case 63:
                    i = -1443922065;
                    break;
                case 64:
                    i = 149434784;
                    break;
                case 65:
                    i = -1845033574;
                    break;
                case 66:
                    i = -658839237;
                    break;
                case 67:
                    i = 2105585242;
                    break;
                case 68:
                    i = 1187039229;
                    break;
                case 69:
                    i = -1000963745;
                    break;
                case 70:
                    i = -1546972105;
                    break;
                case 71:
                    i = 1911337228;
                    break;
                case 72:
                    i = 771934095;
                    break;
                case 73:
                    i = 1502416477;
                    break;
                case 74:
                    i = 704747227;
                    break;
                case 75:
                    i = 2073129653;
                    break;
                case 76:
                    i = 1258679440;
                    break;
                case 77:
                    i = 241769411;
                    break;
                case 78:
                    i = -2127675019;
                    break;
                case 79:
                    i = -688770674;
                    break;
                case 80:
                    i = 1544775792;
                    break;
                case 81:
                    i = 280474253;
                    break;
                case 82:
                    i = 1934660069;
                    break;
                case 83:
                    i = 1237864356;
                    break;
                case 84:
                    i = 904206211;
                    break;
                case 85:
                    i = 1150785915;
                    break;
                case 86:
                    i = 1312804472;
                    break;
                case 87:
                    i = -1809543525;
                    break;
                case 88:
                    i = 1818528608;
                    break;
                case 89:
                    i = 1025206333;
                    break;
                case 90:
                    i = 671074472;
                    break;
                case 91:
                    i = 1099557124;
                    break;
                case 92:
                    i = -867808783;
                    break;
                case 93:
                    i = 710045484;
                    break;
                case 94:
                    i = 1596498977;
                    break;
                case 95:
                    i = -1126600833;
                    break;
                case 96:
                    i = -284246537;
                    break;
                case 97:
                    i = -1325899839;
                    break;
                case 98:
                    i = -1975819002;
                    break;
                case 99:
                    i = -713507113;
                    break;
                case 100:
                    i = -975974148;
                    break;
                case 101:
                    i = 1434974968;
                    break;
                case 102:
                    i = -266061048;
                    break;
                case 103:
                    i = 781385954;
                    break;
                case 104:
                    i = -387506496;
                    break;
                case 105:
                    i = 1299013580;
                    break;
                case 106:
                    i = 1388751651;
                    break;
                case 107:
                    i = -454124692;
                    break;
                case 108:
                    i = 683813707;
                    break;
                case 109:
                    i = 1507369105;
                    break;
                case 110:
                    i = 159327812;
                    break;
                case 111:
                    i = 47179612;
                    break;
                case 112:
                    i = 944713303;
                    break;
                case 113:
                    i = 7976404;
                    break;
                case 114:
                    i = -1740068304;
                    break;
                case 115:
                    i = -1375495333;
                    break;
                case 116:
                    i = 389954830;
                    break;
                case 117:
                    i = -2089088617;
                    break;
                case 118:
                    i = 2146201067;
                    break;
                case 119:
                    i = -793653431;
                    break;
                case 120:
                    i = -37752717;
                    break;
                case 121:
                    i = 1671441564;
                    break;
                case 122:
                    i = -1886600004;
                    break;
                case 123:
                    i = -331041279;
                    break;
                case 124:
                    i = 519821417;
                    break;
                case 125:
                    i = -1044225603;
                    break;
                case 126:
                    i = -1757693914;
                    break;
                case 127:
                    i = -860062012;
                    break;
                case 128:
                    i = 1714049925;
                    break;
                case 129:
                    i = 1748835943;
                    break;
                case 130:
                    i = -1050608160;
                    break;
                case 131:
                    i = -1803819989;
                    break;
                case 132:
                    i = -258042975;
                    break;
                case 133:
                    i = -1384599873;
                    break;
                case 134:
                    i = -994425003;
                    break;
                case 135:
                    i = -1691385716;
                    break;
                case 136:
                    i = 512161278;
                    break;
                case 137:
                    i = 1323404683;
                    break;
                case 138:
                    i = 2113674930;
                    break;
                case 139:
                    i = -2010396134;
                    break;
                case 140:
                    i = -1577652742;
                    break;
                case 141:
                    i = 729756214;
                    break;
                case 142:
                    i = -1379352520;
                    break;
                case 143:
                    i = -138650101;
                    break;
                case 144:
                    i = -1993396795;
                    break;
                case 145:
                    i = -1085975673;
                    break;
                case 146:
                    i = -1458198378;
                    break;
                case 147:
                    i = -1918828523;
                    break;
                case 148:
                    i = 1129170826;
                    break;
                case 149:
                    i = 140960805;
                    break;
                case 150:
                    i = -965752482;
                    break;
                case 151:
                    i = 731604922;
                    break;
                case 152:
                    i = -2032570614;
                    break;
                case 153:
                    i = 916609599;
                    break;
                case 154:
                    i = 1964611568;
                    break;
                case 155:
                    i = -742729241;
                    break;
                case 156:
                    i = -1657263747;
                    break;
                case 157:
                    i = 234024853;
                    break;
                case 158:
                    i = -486707645;
                    break;
                case 159:
                    i = -1455355797;
                    break;
                case 160:
                    i = 1179842130;
                    break;
                case 161:
                    i = 713747977;
                    break;
                case 162:
                    i = 1193406842;
                    break;
                case 163:
                    i = 1255001881;
                    break;
                case 164:
                    i = 1638750778;
                    break;
                case 165:
                    i = 2142719008;
                    break;
                case 166:
                    i = -1493867655;
                    break;
                case 167:
                    i = 188069474;
                    break;
                case 168:
                    i = 391169446;
                    break;
                case 169:
                    i = 780997652;
                    break;
                case 170:
                    i = -929026195;
                    break;
                case 171:
                    i = 641820487;
                    break;
                case 172:
                    i = -128367693;
                    break;
                case 173:
                    i = -1606065762;
                    break;
                case 174:
                    i = -86112023;
                    break;
                case 175:
                    i = 567436533;
                    break;
                case 176:
                    i = -1376652772;
                    break;
                case 177:
                    i = 590674558;
                    break;
                case 178:
                    i = 518023209;
                    break;
                case 179:
                    i = -322191898;
                    break;
                case 180:
                    i = 1399138783;
                    break;
                case 181:
                    i = -593970200;
                    break;
                case 182:
                    i = -1716238795;
                    break;
                case 183:
                    i = -1310486834;
                    break;
                case 184:
                    i = -1647490175;
                    break;
                case 185:
                    i = -180325675;
                    break;
                case 186:
                    i = 1540380975;
                    break;
                case 187:
                    i = -1754494412;
                    break;
                case 188:
                    i = -416238374;
                    break;
                case 189:
                    i = 2142621246;
                    break;
                case 190:
                    i = 1443904320;
                    break;
                case 191:
                    i = 74764404;
                    break;
                case 192:
                    i = 346308176;
                    break;
                case 193:
                    i = -1139441327;
                    break;
                case 194:
                    i = 2125739815;
                    break;
                case 195:
                    i = 1636421614;
                    break;
                case 196:
                    i = -189447685;
                    break;
                case 197:
                    i = 1554828056;
                    break;
                case 198:
                    i = -297488315;
                    break;
                case 199:
                    i = 1850150417;
                    break;
                case 200:
                    i = 102046370;
                    break;
                case 201:
                    i = 382596845;
                    break;
                case 202:
                    i = -961327517;
                    break;
                case 203:
                    i = 382729329;
                    break;
                case 204:
                    i = -745697861;
                    break;
                case 205:
                    i = -1317894695;
                    break;
                case 206:
                    i = 637758381;
                    break;
                case 207:
                    i = -2085408900;
                    break;
                case 208:
                    i = 182886122;
                    break;
                case 209:
                    i = 2137660804;
                    break;
                case 210:
                    i = -1402571198;
                    break;
                case 211:
                    i = -575162697;
                    break;
                case 212:
                    i = -841242063;
                    break;
                case 213:
                    i = -1589549103;
                    break;
                case 214:
                    i = 1666203725;
                    break;
                case 215:
                    i = -1006935468;
                    break;
                case 216:
                    i = 801561060;
                    break;
                case 217:
                    i = -335775562;
                    break;
                case 218:
                    i = -1831708727;
                    break;
                case 219:
                    i = -1210898661;
                    break;
                case 220:
                    i = 1837581482;
                    break;
                case 221:
                    i = 158627108;
                    break;
                case 222:
                    i = 1003291800;
                    break;
                case 223:
                    i = 625802103;
                    break;
                case 224:
                    i = -795388761;
                    break;
                case 225:
                    i = 2111867496;
                    break;
                case 226:
                    i = 595032110;
                    break;
                case 227:
                    i = 860150824;
                    break;
                case 228:
                    i = -812762440;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 537813811;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 916996816;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 284481183;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1721799646;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 793688394;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1415717835;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 318912686;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1352563840;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1063172230;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -2034710523;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 227038594;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -515447251;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1742681309;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1248073942;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 96695727;
                    break;
                case 244:
                    i = 1636328931;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 2121728953;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1483734082;
                    break;
                case 247:
                    i = -1962613933;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1172667137;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 550368100;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1528688278;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -574410642;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -503055498;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 979509836;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1752357968;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 52958002;
                    break;
                default:
                    i = 1985804398;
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
            Object[] objArr = new Object[3];
            Ve = objArr;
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
        Vb = new C0031b();
    }

    public h(a.a.a.b.a.b.b.h setting) {
        super(setting.H());
        this.MF = (String) IJ((char) (-1203503104));
        this.Vd = setting;
    }

    public void Cb(String newString) {
        this.MF = newString;
    }

    @Override // a.a.a.b.c.b.a.d, a.a.a.b.c.b.b
    public void cd(class_332 context, int mouseX, int mouseY, float partialTicks) {
        int rgb;
        String str;
        boolean zSJ = sJ(mouseX, mouseY);
        double dSq = sq();
        float f = this.yV + 7.0f;
        float f2 = this.yW - 0.5f;
        if (C0170k.lH().mc()) {
            yR(context, f, f2, yO(zSJ), yP(this.ME));
            float fUA = uA(this.V, f2);
            if (!this.ME) {
                if (zSJ && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) {
                    yS((String) IJ((char) 859176961), this.U + 6.0f, fUA, f - 12.0f, a.a.a.a.b.b.i.h);
                    return;
                } else {
                    yS(this.Vd.J() + ": " + this.Vd.ab(), this.U + 6.0f, fUA, f - 12.0f, a.a.a.a.b.b.i.i);
                    return;
                }
            }
            String strSubstring = this.MF + II();
            while (true) {
                str = strSubstring;
                if (str.isEmpty() || oO(str) <= f - 12.0f) {
                    break;
                } else {
                    strSubstring = str.substring(str.offsetByCodePoints(0, 1));
                }
            }
            yS(str, this.U + 6.0f, fUA, f - 12.0f, a.a.a.a.b.b.i.h);
            return;
        }
        if (C0170k.lH().mn.al() == EnumC0171l.dB && cg()) {
            a.a.a.a.b.b.c.dL(context.method_51448(), this.U, this.V, f, f2, C0170k.lH().lP(), C0170k.lH().lQ(), !zSJ ? C0170k.lH().ml() : C0170k.lH().mm());
        } else {
            Color colorLV = C0170k.lH().lV(dSq);
            class_4587 class_4587VarMethod_51448 = context.method_51448();
            float f3 = this.U;
            float f4 = this.V;
            float f5 = this.U + f;
            float f6 = (this.V + this.yW) - 0.5f;
            if (cg()) {
                rgb = !zSJ ? l.d(colorLV, C0170k.lH().ml()).getRGB() : l.d(colorLV, C0170k.lH().mm()).getRGB();
            } else {
                rgb = !zSJ ? Ip : Io;
            }
            a.a.a.a.b.b.c.dy(class_4587VarMethod_51448, f3, f4, f5, f6, rgb);
        }
        float fUA2 = uA(this.V, this.yW - 0.5f);
        if (this.ME) {
            sN(this.MF + II(), this.U + 2.3f, fUA2, cg() ? Ir : Iq);
        } else if (sJ(mouseX, mouseY) && class_3675.method_15987(Bh.method_22683().method_4490(), 340)) {
            sN((String) IJ((char) 1711407105), this.U + 2.3f, fUA2, Ir);
        } else {
            sN(this.Vd.J() + ": " + String.valueOf(class_124.field_1080) + this.Vd.ab(), this.U + 2.3f, fUA2, cg() ? Ir : Iq);
        }
    }

    public static String IH(String str) {
        String strSubstring = (String) IJ((char) 1184694272);
        if (str != null && !str.isEmpty()) {
            strSubstring = str.substring(0, str.length() - 1);
        }
        return strSubstring;
    }

    @Override // a.a.a.b.c.b.b
    public void oj(char typedChar, int keyCode) {
        if (this.ME) {
            Cb(this.MF + typedChar);
        }
    }

    private void Ca() {
        if (this.MF.isEmpty()) {
            this.Vd.ad(this.Vd.ae());
        } else {
            this.Vd.ad(this.MF);
        }
        yT();
    }

    public static String II() {
        if (Vb.h(500L)) {
            Vc = !Vc;
            Vb.a();
        }
        return Vc ? (String) IJ((char) 1955266562) : (String) IJ((char) (-942997504));
    }

    @Override // a.a.a.b.c.b.b
    public void ce() {
        sC(!this.Vd.F());
    }

    private static Object IJ(char c) {
        return ((Object[]) Ve)[c];
    }
}
