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
import net.minecraft.class_1802;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d/f.class */
public class f extends a.a.a.b.c.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f176a;

    @Override // a.a.a.b.c.e.a
    public void a(double mouseX, double mouseY) {
        if (y.Pd != null || !a.a.a.b.a.a.e.g.kR.bb() || mouseX < this.c || mouseX > this.c + this.e || mouseY < this.d || mouseY > this.d + this.f || !a.a.a.b.c.i.z) {
            return;
        }
        y.Pd = this;
    }

    public f() {
        this.e = 16;
        this.f = 16;
        this.c = Addon.l.af((String) a((char) 2069626880), 0);
        this.d = Addon.l.af((String) a((char) (-2107113471)), 150);
    }

    static {
        int i;
        byte[] bytes = " C\u0001Þí¿\u009e\u000bÜR[¿óâ\u0092Ê\tëv\u0000Í®ÿÓVü¬H\u0007\u0004ÄÀþ/[ê×G|\u0086ú«÷Z[x3\u0083ÓÉê\f\u0010M`-".getBytes("ISO_8859_1");
        byte[] bytes2 = "ÖyMäº@§z".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -339168578;
                    break;
                case 1:
                    i = 1691219806;
                    break;
                case 2:
                    i = -718067647;
                    break;
                case 3:
                    i = 1790911131;
                    break;
                case 4:
                    i = -1811935816;
                    break;
                case 5:
                    i = -1424759698;
                    break;
                case 6:
                    i = -1961801211;
                    break;
                case 7:
                    i = 1164605034;
                    break;
                case 8:
                    i = 309110931;
                    break;
                case 9:
                    i = -147303940;
                    break;
                case 10:
                    i = 1551051655;
                    break;
                case 11:
                    i = -1839622024;
                    break;
                case 12:
                    i = 1878547103;
                    break;
                case 13:
                    i = -1325737169;
                    break;
                case 14:
                    i = 1528021669;
                    break;
                case 15:
                    i = 633956422;
                    break;
                case 16:
                    i = -757604843;
                    break;
                case 17:
                    i = -1670352845;
                    break;
                case 18:
                    i = -1565383494;
                    break;
                case 19:
                    i = -490283896;
                    break;
                case 20:
                    i = 2069581053;
                    break;
                case 21:
                    i = -46952682;
                    break;
                case 22:
                    i = 1822753478;
                    break;
                case 23:
                    i = 1000957601;
                    break;
                case 24:
                    i = -949077780;
                    break;
                case 25:
                    i = -1947259399;
                    break;
                case 26:
                    i = 374015868;
                    break;
                case 27:
                    i = -55801542;
                    break;
                case 28:
                    i = -1939068842;
                    break;
                case 29:
                    i = 1119233308;
                    break;
                case 30:
                    i = -1287155849;
                    break;
                case 31:
                    i = 631280786;
                    break;
                case 32:
                    i = 1511277929;
                    break;
                case 33:
                    i = -111000959;
                    break;
                case 34:
                    i = -844430382;
                    break;
                case 35:
                    i = -625623725;
                    break;
                case 36:
                    i = -525248056;
                    break;
                case 37:
                    i = -1152175403;
                    break;
                case 38:
                    i = 2048577022;
                    break;
                case 39:
                    i = 350487879;
                    break;
                case 40:
                    i = 1580833730;
                    break;
                case 41:
                    i = -1936262110;
                    break;
                case 42:
                    i = 1292160356;
                    break;
                case 43:
                    i = -1683642071;
                    break;
                case 44:
                    i = -461647109;
                    break;
                case 45:
                    i = -1291137073;
                    break;
                case 46:
                    i = -1272540011;
                    break;
                case 47:
                    i = -891225097;
                    break;
                case 48:
                    i = -1549418222;
                    break;
                case 49:
                    i = 1369191851;
                    break;
                case 50:
                    i = -311362054;
                    break;
                case 51:
                    i = -1002834092;
                    break;
                case 52:
                    i = 1925841084;
                    break;
                case 53:
                    i = 1438647362;
                    break;
                case 54:
                    i = 1037357357;
                    break;
                case 55:
                    i = 1775430591;
                    break;
                case 56:
                    i = 1103733456;
                    break;
                case 57:
                    i = 313894104;
                    break;
                case 58:
                    i = 537755564;
                    break;
                case 59:
                    i = 352778996;
                    break;
                case 60:
                    i = 1198017502;
                    break;
                case 61:
                    i = -259884649;
                    break;
                case 62:
                    i = 558579583;
                    break;
                case 63:
                    i = -1927258572;
                    break;
                case 64:
                    i = -778592886;
                    break;
                case 65:
                    i = -419790864;
                    break;
                case 66:
                    i = -940701982;
                    break;
                case 67:
                    i = -1414025011;
                    break;
                case 68:
                    i = -143580414;
                    break;
                case 69:
                    i = 82346325;
                    break;
                case 70:
                    i = -1281938706;
                    break;
                case 71:
                    i = 763926412;
                    break;
                case 72:
                    i = -903604874;
                    break;
                case 73:
                    i = -2118556646;
                    break;
                case 74:
                    i = -1376803928;
                    break;
                case 75:
                    i = -363095734;
                    break;
                case 76:
                    i = 1720624302;
                    break;
                case 77:
                    i = 573796106;
                    break;
                case 78:
                    i = 1826440113;
                    break;
                case 79:
                    i = -1939075387;
                    break;
                case 80:
                    i = -1164926230;
                    break;
                case 81:
                    i = 2012978102;
                    break;
                case 82:
                    i = -1581164374;
                    break;
                case 83:
                    i = -1968417820;
                    break;
                case 84:
                    i = 1503642787;
                    break;
                case 85:
                    i = 1966619782;
                    break;
                case 86:
                    i = -1308654360;
                    break;
                case 87:
                    i = -1061568800;
                    break;
                case 88:
                    i = 704889522;
                    break;
                case 89:
                    i = 1119986492;
                    break;
                case 90:
                    i = 867421554;
                    break;
                case 91:
                    i = 1450512495;
                    break;
                case 92:
                    i = 2040731190;
                    break;
                case 93:
                    i = 1699118773;
                    break;
                case 94:
                    i = 1651189847;
                    break;
                case 95:
                    i = -2025112564;
                    break;
                case 96:
                    i = 2091853585;
                    break;
                case 97:
                    i = 1037243228;
                    break;
                case 98:
                    i = 320996872;
                    break;
                case 99:
                    i = 965073446;
                    break;
                case 100:
                    i = -737601395;
                    break;
                case 101:
                    i = 1636281648;
                    break;
                case 102:
                    i = -520050471;
                    break;
                case 103:
                    i = -1481007002;
                    break;
                case 104:
                    i = 1529253264;
                    break;
                case 105:
                    i = 1144767502;
                    break;
                case 106:
                    i = 92615449;
                    break;
                case 107:
                    i = -992173393;
                    break;
                case 108:
                    i = -1479535215;
                    break;
                case 109:
                    i = 932232643;
                    break;
                case 110:
                    i = 2068305927;
                    break;
                case 111:
                    i = -1779087843;
                    break;
                case 112:
                    i = -1081531933;
                    break;
                case 113:
                    i = -724544653;
                    break;
                case 114:
                    i = 444959711;
                    break;
                case 115:
                    i = -974248351;
                    break;
                case 116:
                    i = 420190100;
                    break;
                case 117:
                    i = -383778627;
                    break;
                case 118:
                    i = -2040395707;
                    break;
                case 119:
                    i = -131444363;
                    break;
                case 120:
                    i = -96501955;
                    break;
                case 121:
                    i = -632033203;
                    break;
                case 122:
                    i = 966408467;
                    break;
                case 123:
                    i = 1211670363;
                    break;
                case 124:
                    i = 918118659;
                    break;
                case 125:
                    i = -62823962;
                    break;
                case 126:
                    i = 1164719376;
                    break;
                case 127:
                    i = 1606159339;
                    break;
                case 128:
                    i = -1236257599;
                    break;
                case 129:
                    i = 1276737737;
                    break;
                case 130:
                    i = 1711954520;
                    break;
                case 131:
                    i = 847923520;
                    break;
                case 132:
                    i = -1727657693;
                    break;
                case 133:
                    i = -1370298609;
                    break;
                case 134:
                    i = -1320987585;
                    break;
                case 135:
                    i = -748614278;
                    break;
                case 136:
                    i = 1133304340;
                    break;
                case 137:
                    i = -583406727;
                    break;
                case 138:
                    i = 509674783;
                    break;
                case 139:
                    i = -1264209232;
                    break;
                case 140:
                    i = -1067249209;
                    break;
                case 141:
                    i = 1201900908;
                    break;
                case 142:
                    i = -2049138342;
                    break;
                case 143:
                    i = -1079363185;
                    break;
                case 144:
                    i = 857325636;
                    break;
                case 145:
                    i = -642113155;
                    break;
                case 146:
                    i = 212234056;
                    break;
                case 147:
                    i = -449979637;
                    break;
                case 148:
                    i = 1209047814;
                    break;
                case 149:
                    i = 178678008;
                    break;
                case 150:
                    i = -1918629749;
                    break;
                case 151:
                    i = -2105636639;
                    break;
                case 152:
                    i = -1592646540;
                    break;
                case 153:
                    i = 574218954;
                    break;
                case 154:
                    i = -722465199;
                    break;
                case 155:
                    i = 1124347652;
                    break;
                case 156:
                    i = -251876954;
                    break;
                case 157:
                    i = -554426368;
                    break;
                case 158:
                    i = -7170351;
                    break;
                case 159:
                    i = 223714942;
                    break;
                case 160:
                    i = 1548416960;
                    break;
                case 161:
                    i = -268026549;
                    break;
                case 162:
                    i = 807001420;
                    break;
                case 163:
                    i = 1216496538;
                    break;
                case 164:
                    i = -2078675985;
                    break;
                case 165:
                    i = -443239804;
                    break;
                case 166:
                    i = -386990686;
                    break;
                case 167:
                    i = 154877084;
                    break;
                case 168:
                    i = 2071346175;
                    break;
                case 169:
                    i = -1398195394;
                    break;
                case 170:
                    i = -1464162418;
                    break;
                case 171:
                    i = -499554201;
                    break;
                case 172:
                    i = -1919933080;
                    break;
                case 173:
                    i = -1723102846;
                    break;
                case 174:
                    i = 132788014;
                    break;
                case 175:
                    i = 2128966913;
                    break;
                case 176:
                    i = -718739735;
                    break;
                case 177:
                    i = -1320100387;
                    break;
                case 178:
                    i = 1084580376;
                    break;
                case 179:
                    i = 1713508194;
                    break;
                case 180:
                    i = -60286535;
                    break;
                case 181:
                    i = -85989948;
                    break;
                case 182:
                    i = 814348341;
                    break;
                case 183:
                    i = 1147649009;
                    break;
                case 184:
                    i = 1048928611;
                    break;
                case 185:
                    i = 866609111;
                    break;
                case 186:
                    i = -41313968;
                    break;
                case 187:
                    i = -1687881134;
                    break;
                case 188:
                    i = -996864689;
                    break;
                case 189:
                    i = -1902407461;
                    break;
                case 190:
                    i = 1368636800;
                    break;
                case 191:
                    i = 1498200557;
                    break;
                case 192:
                    i = 1787595397;
                    break;
                case 193:
                    i = -17366119;
                    break;
                case 194:
                    i = -612044557;
                    break;
                case 195:
                    i = 2116566833;
                    break;
                case 196:
                    i = -1149380768;
                    break;
                case 197:
                    i = -1652954933;
                    break;
                case 198:
                    i = 1936276135;
                    break;
                case 199:
                    i = -383713463;
                    break;
                case 200:
                    i = -1034464968;
                    break;
                case 201:
                    i = -642601650;
                    break;
                case 202:
                    i = -323507529;
                    break;
                case 203:
                    i = -1375069431;
                    break;
                case 204:
                    i = 157778499;
                    break;
                case 205:
                    i = 1103179749;
                    break;
                case 206:
                    i = -1760995731;
                    break;
                case 207:
                    i = -474450136;
                    break;
                case 208:
                    i = -1799693013;
                    break;
                case 209:
                    i = -1598131599;
                    break;
                case 210:
                    i = 2100184734;
                    break;
                case 211:
                    i = -516713005;
                    break;
                case 212:
                    i = -1268548704;
                    break;
                case 213:
                    i = 1140865013;
                    break;
                case 214:
                    i = 799477561;
                    break;
                case 215:
                    i = -105334890;
                    break;
                case 216:
                    i = -1978053957;
                    break;
                case 217:
                    i = 856752003;
                    break;
                case 218:
                    i = -357421108;
                    break;
                case 219:
                    i = 1227681709;
                    break;
                case 220:
                    i = -73182756;
                    break;
                case 221:
                    i = -1297459141;
                    break;
                case 222:
                    i = 227042228;
                    break;
                case 223:
                    i = 1395791705;
                    break;
                case 224:
                    i = 1600186663;
                    break;
                case 225:
                    i = 1099464666;
                    break;
                case 226:
                    i = -2142013673;
                    break;
                case 227:
                    i = -1847727817;
                    break;
                case 228:
                    i = 1951664852;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1808512013;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -182492749;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -2058248791;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1988353441;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -133379534;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 230531465;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 107205676;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 459473142;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -2054172816;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -913362536;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 594916453;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -2001480677;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1046012190;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 581534158;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1923576818;
                    break;
                case 244:
                    i = -640790371;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1617660380;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 638535126;
                    break;
                case 247:
                    i = -953172387;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1640387873;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 377063;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -822204896;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1948470742;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1264770667;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1404898396;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 2111734565;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1845729669;
                    break;
                default:
                    i = -390794016;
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
            f176a = objArr;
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
        if (a.a.a.b.a.a.e.g.kR.km.u()) {
            this.c = (this.g.method_22683().method_4480() / 4) - (this.e / 2);
            this.d = this.g.method_22683().method_4502() - this.f;
            if (this.g.field_1724.method_7337()) {
                this.d -= 28;
            } else {
                this.d -= 38;
            }
        }
        class_4587VarMethod_51448.method_22903();
        int iYV = a.a.a.a.b.d.c.yV(class_1802.field_8288);
        drawContext.method_51427(class_1802.field_8288.method_7854(), (this.c + this.e) - 16, (this.d + this.f) - 16);
        drawContext.method_51431(this.g.field_1772, class_1802.field_8288.method_7854(), (this.c + this.e) - 16, (this.d + this.f) - 16);
        class_327 class_327Var = this.g.field_1772;
        String strValueOf = String.valueOf(iYV);
        int iMethod_1727 = ((((this.c + this.e) - 16) + 16) - this.g.field_1772.method_1727(String.valueOf(iYV))) + 2;
        int i = ((this.d + this.f) - 16) + 16;
        Objects.requireNonNull(this.g.field_1772);
        drawContext.method_51433(class_327Var, strValueOf, iMethod_1727, (i - 9) + 2 + 2, new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO).getRGB(), true);
        class_4587VarMethod_51448.method_22909();
    }

    private static Object a(char c) {
        return ((Object[]) f176a)[c];
    }
}
