package a.a.a.b.c;

import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.u;
import a.a.a.b.c.b.a.j;
import a.a.a.b.c.b.a.k;
import a.a.a.c.a.l;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/c/d.class */
public final class d {
    private a.a.a.b.a.b h;
    private static final int f;
    private static final float d;
    private float l;
    private static final float e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f172a;
    private float i;
    private float m;
    private static final int g;
    private float j;
    private static final float b;
    private static final float c;
    static Object w;
    private boolean k = false;
    private float n = 0.0f;
    private float o = 0.0f;
    private long p = 0;
    private boolean q = false;
    private final List r = new ArrayList();
    private boolean s = false;
    private float t = 0.0f;
    private boolean u = false;
    private long v = 0;

    public a.a.a.b.a.b e() {
        return this.h;
    }

    public boolean D(int mouseX, int mouseY, int mouseButton) {
        if (!b()) {
            return false;
        }
        if (mouseButton == 0 && C(mouseX, mouseY)) {
            i();
            return true;
        }
        if (mouseButton == 0 && A(mouseX, mouseY)) {
            this.k = true;
            this.l = this.i - mouseX;
            this.m = this.j - mouseY;
            return true;
        }
        if (C0170k.lH().mc() && !B(mouseX, mouseY)) {
            return z(mouseX, mouseY);
        }
        List listBF = this.h != null ? this.h.bF() : Collections.emptyList();
        for (int i = 0; i < this.r.size() && i < listBF.size(); i++) {
            a.a.a.b.c.b.b bVar = (a.a.a.b.c.b.b) this.r.get(i);
            if (!t((a.a.a.b.a.b.a) listBF.get(i))) {
                bVar.cf(mouseX, mouseY, mouseButton);
            }
        }
        return z(mouseX, mouseY);
    }

    public void u(class_332 context, int mouseX, int mouseY) {
        d();
        if (this.h == null) {
            return;
        }
        float fMj = (float) C0170k.lH().mj();
        float f2 = fMj * this.t;
        if (f2 <= 0.01f) {
            return;
        }
        if (this.k) {
            this.i = this.l + mouseX;
            this.j = this.m + mouseY;
        }
        this.q = z(mouseX, mouseY);
        List listBF = this.h != null ? this.h.bF() : Collections.emptyList();
        for (int i = 0; i < this.r.size() && i < listBF.size(); i++) {
            ((a.a.a.b.c.b.b) this.r.get(i)).ce();
        }
        s();
        if (C0170k.lH().mc()) {
            v(context, mouseX, mouseY, listBF, fMj);
            return;
        }
        float fSin = 0.75f + (0.25f * ((float) Math.sin(System.currentTimeMillis() / 900.0d)));
        float fO = o();
        float fL = l();
        float fQ = q();
        float f3 = (this.q ? 1.0f : 0.85f) * f2;
        float f4 = 0.965f + (0.035f * this.t);
        float f5 = this.i + (fO * 0.5f);
        float f6 = this.j + (fQ * 0.5f);
        w(context, f2);
        context.method_51448().method_22903();
        try {
            context.method_51448().method_46416(f5, f6, 0.0f);
            context.method_51448().method_22905(f4, f4, 1.0f);
            context.method_51448().method_46416(-f5, -f6, 0.0f);
            a.a.a.a.b.b.c.dI(context.method_51448(), this.i, this.j, fO, fQ, new Color(8, 16, 26, (int) (228.0f * f3)));
            context.method_44379((int) this.i, (int) (this.j + fL), (int) (this.i + fO), (int) (this.j + fQ));
            try {
                a.a.a.a.b.b.c.dI(context.method_51448(), this.i, this.j + fL, fO, fQ - fL, new Color(6, 16, 26, (int) (90.0f * f3)));
                x(context.method_51448(), (int) this.i, (int) (this.j + fL), (int) fO, (int) (fQ - fL), fSin);
                a.a.a.b.c.b.b.yJ = context;
                for (int i2 = 0; i2 < this.r.size() && i2 < listBF.size(); i2++) {
                    a.a.a.b.c.b.b bVar = (a.a.a.b.c.b.b) this.r.get(i2);
                    if (!bVar.sB()) {
                        bVar.cd(context, mouseX, mouseY, 0.0f);
                    }
                }
                context.method_44380();
                a.a.a.a.b.b.c.eA(context.method_51448(), this.i, this.j, fO, fL, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (60.0f * fSin)), new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (10.0f * fSin)));
                a.a.a.a.b.b.c.dU(context.method_51448(), this.i, this.j, fO, fL, 2.0f, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (170.0f * fSin)), 8);
                l.c.P(context.method_51448(), this.h.aZ() != null ? this.h.aZ().j() : (String) I((char) (-325451776)), this.i + 6.0f, this.j + ((fL - l.c.aa()) / 2.0f), a.a.a.b.c.b.a.d.Ir);
                H(context, this.h.aX(), this.i + 20.0f, this.j + ((fL - (l.a() ? l.f189a.aa() : 9.0f)) / 2.0f), new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (255.0f * f3)));
                float fSin2 = (float) ((Math.sin(System.currentTimeMillis() / 400.0d) * 0.5d) + 0.5d);
                float f7 = (this.i + fO) - 18.0f;
                float f8 = this.j + (fL / 2.0f);
                a.a.a.a.b.b.c.dO(context.method_51448(), f7, f8, 2.5f + fSin2, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (180.0f * f3)), 24);
                a.a.a.a.b.b.c.dO(context.method_51448(), f7, f8, 4.5f + (fSin2 * 3.0f), new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (60.0f * f3)), 24);
                float f9 = (this.i + fO) - 8.0f;
                float f10 = this.j + (fL / 2.0f);
                this.s = ((float) mouseX) >= f9 - 5.0f && ((float) mouseX) <= f9 + 5.0f && ((float) mouseY) >= f10 - 5.0f && ((float) mouseY) <= f10 + 5.0f;
                int rgb = this.s ? new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (230.0f * f3)).getRGB() : new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (170.0f * f3)).getRGB();
                a.a.a.a.b.b.c.dF(context.method_51448(), f9 - 3.0f, f10 - 3.0f, f9 + 3.0f, f10 + 3.0f, rgb);
                a.a.a.a.b.b.c.dF(context.method_51448(), f9 - 3.0f, f10 + 3.0f, f9 + 3.0f, f10 - 3.0f, rgb);
                float fN = n();
                if (fN > p()) {
                    float f11 = (fQ - fL) - 6.0f;
                    float fMax = Math.max(18.0f, f11 * (p() / fN));
                    float fP = fN - p();
                    float f12 = this.j + fL + 3.0f + ((f11 - fMax) * (fP <= 0.0f ? 0.0f : this.n / fP));
                    float f13 = ((this.i + fO) - 2.5f) - 1.5f;
                    a.a.a.a.b.b.c.dZ(context.method_51448(), f13, this.j + fL + 3.0f, 2.5f, f11, 1.25f, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (34.0f * f3)));
                    a.a.a.a.b.b.c.dZ(context.method_51448(), f13, f12, 2.5f, fMax, 1.25f, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (170.0f * f3)));
                }
                a.a.a.a.b.b.c.dU(context.method_51448(), this.i, this.j, fO, fQ, 2.0f, new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (170.0f * fSin * f2)), 8);
                context.method_51448().method_22909();
            } catch (Throwable th) {
                context.method_44380();
                throw th;
            }
        } catch (Throwable th2) {
            context.method_51448().method_22909();
            throw th2;
        }
    }

    private float p() {
        if (C0170k.lH().mc()) {
            return Math.max(40.0f, Math.min(220.0f, (a.a.a.b.c.b.b.Bh.method_22683().method_4502() - l()) - 18.0f));
        }
        return 220.0f;
    }

    private boolean t(a.a.a.b.a.b.a setting) {
        return !setting.F();
    }

    static {
        int i;
        byte[] bytes = "4æ\u0092\n\u0080wYR\u008dbõ*éÐ³0·>Â¬wS¿\u001b\u0095\u001bÓO\u0000GÆ\u0012æÑ\u008eBII\u0002[{'Ä´V\u001f¶`".getBytes("ISO_8859_1");
        byte[] bytes2 = "¼-¢°Ú\u0019\u009cZ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -2777384;
                    break;
                case 1:
                    i = -1616291279;
                    break;
                case 2:
                    i = -1046450479;
                    break;
                case 3:
                    i = -812639179;
                    break;
                case 4:
                    i = 482479150;
                    break;
                case 5:
                    i = 1562504902;
                    break;
                case 6:
                    i = -90471644;
                    break;
                case 7:
                    i = -236565521;
                    break;
                case 8:
                    i = 1215565278;
                    break;
                case 9:
                    i = -503486635;
                    break;
                case 10:
                    i = 1042214439;
                    break;
                case 11:
                    i = -797223751;
                    break;
                case 12:
                    i = 523171005;
                    break;
                case 13:
                    i = -1558365532;
                    break;
                case 14:
                    i = -200350449;
                    break;
                case 15:
                    i = 132068329;
                    break;
                case 16:
                    i = 915718720;
                    break;
                case 17:
                    i = 1723335136;
                    break;
                case 18:
                    i = 563495370;
                    break;
                case 19:
                    i = -522267806;
                    break;
                case 20:
                    i = -1143508686;
                    break;
                case 21:
                    i = -1205403237;
                    break;
                case 22:
                    i = -410596351;
                    break;
                case 23:
                    i = -1863209528;
                    break;
                case 24:
                    i = 130656539;
                    break;
                case 25:
                    i = -1298761855;
                    break;
                case 26:
                    i = 197887546;
                    break;
                case 27:
                    i = 282556714;
                    break;
                case 28:
                    i = -1462979217;
                    break;
                case 29:
                    i = 505667097;
                    break;
                case 30:
                    i = 2001782971;
                    break;
                case 31:
                    i = -1507011114;
                    break;
                case 32:
                    i = 69394293;
                    break;
                case 33:
                    i = -236605766;
                    break;
                case 34:
                    i = 798067909;
                    break;
                case 35:
                    i = 130550484;
                    break;
                case 36:
                    i = 1493855208;
                    break;
                case 37:
                    i = -83072521;
                    break;
                case 38:
                    i = 976765395;
                    break;
                case 39:
                    i = 1310542226;
                    break;
                case 40:
                    i = 1098309100;
                    break;
                case 41:
                    i = -704320335;
                    break;
                case 42:
                    i = -1389043471;
                    break;
                case 43:
                    i = -1426321644;
                    break;
                case 44:
                    i = 998461707;
                    break;
                case 45:
                    i = -25146868;
                    break;
                case 46:
                    i = -2054079594;
                    break;
                case 47:
                    i = 351113422;
                    break;
                case 48:
                    i = -586024879;
                    break;
                case 49:
                    i = 1858452000;
                    break;
                case 50:
                    i = -2040023654;
                    break;
                case 51:
                    i = -1265219923;
                    break;
                case 52:
                    i = -306570119;
                    break;
                case 53:
                    i = -906536380;
                    break;
                case 54:
                    i = -1762665684;
                    break;
                case 55:
                    i = 1677399794;
                    break;
                case 56:
                    i = 862399662;
                    break;
                case 57:
                    i = 406505898;
                    break;
                case 58:
                    i = -841510446;
                    break;
                case 59:
                    i = 44868137;
                    break;
                case 60:
                    i = -1994345755;
                    break;
                case 61:
                    i = -1421681449;
                    break;
                case 62:
                    i = 2018952005;
                    break;
                case 63:
                    i = -1126059063;
                    break;
                case 64:
                    i = 916209417;
                    break;
                case 65:
                    i = 1439167770;
                    break;
                case 66:
                    i = 265737725;
                    break;
                case 67:
                    i = -1061953904;
                    break;
                case 68:
                    i = 532130977;
                    break;
                case 69:
                    i = -45039727;
                    break;
                case 70:
                    i = -924435038;
                    break;
                case 71:
                    i = -1170226111;
                    break;
                case 72:
                    i = -2046087544;
                    break;
                case 73:
                    i = -75149116;
                    break;
                case 74:
                    i = 1959004795;
                    break;
                case 75:
                    i = -274949613;
                    break;
                case 76:
                    i = -777506317;
                    break;
                case 77:
                    i = 1331885550;
                    break;
                case 78:
                    i = 190199178;
                    break;
                case 79:
                    i = -21704624;
                    break;
                case 80:
                    i = 1376971439;
                    break;
                case 81:
                    i = 1464285831;
                    break;
                case 82:
                    i = -921106229;
                    break;
                case 83:
                    i = 994315330;
                    break;
                case 84:
                    i = -1563289377;
                    break;
                case 85:
                    i = -2027104940;
                    break;
                case 86:
                    i = 985989481;
                    break;
                case 87:
                    i = 148686843;
                    break;
                case 88:
                    i = 1758553869;
                    break;
                case 89:
                    i = 584947137;
                    break;
                case 90:
                    i = 1783359052;
                    break;
                case 91:
                    i = 2115651293;
                    break;
                case 92:
                    i = 1552442112;
                    break;
                case 93:
                    i = -1903653301;
                    break;
                case 94:
                    i = 765788686;
                    break;
                case 95:
                    i = 961135706;
                    break;
                case 96:
                    i = 27327791;
                    break;
                case 97:
                    i = -379847903;
                    break;
                case 98:
                    i = 317439463;
                    break;
                case 99:
                    i = -836764333;
                    break;
                case 100:
                    i = 1425408981;
                    break;
                case 101:
                    i = -1044991872;
                    break;
                case 102:
                    i = -1110243578;
                    break;
                case 103:
                    i = 901671739;
                    break;
                case 104:
                    i = -26012594;
                    break;
                case 105:
                    i = 830279051;
                    break;
                case 106:
                    i = -1549583331;
                    break;
                case 107:
                    i = 1889399399;
                    break;
                case 108:
                    i = -354095849;
                    break;
                case 109:
                    i = 1062846340;
                    break;
                case 110:
                    i = -1004565124;
                    break;
                case 111:
                    i = 992660584;
                    break;
                case 112:
                    i = 1667375276;
                    break;
                case 113:
                    i = 796053990;
                    break;
                case 114:
                    i = 1376454757;
                    break;
                case 115:
                    i = -1674060104;
                    break;
                case 116:
                    i = -505314225;
                    break;
                case 117:
                    i = 1872745619;
                    break;
                case 118:
                    i = -1261123715;
                    break;
                case 119:
                    i = -567418819;
                    break;
                case 120:
                    i = -1240139720;
                    break;
                case 121:
                    i = -122282860;
                    break;
                case 122:
                    i = 427159341;
                    break;
                case 123:
                    i = -2093157342;
                    break;
                case 124:
                    i = -1879814500;
                    break;
                case 125:
                    i = -1806936004;
                    break;
                case 126:
                    i = 302217392;
                    break;
                case 127:
                    i = 807244131;
                    break;
                case 128:
                    i = -808621057;
                    break;
                case 129:
                    i = 883363606;
                    break;
                case 130:
                    i = -450826506;
                    break;
                case 131:
                    i = -1168641938;
                    break;
                case 132:
                    i = -76809793;
                    break;
                case 133:
                    i = -141311938;
                    break;
                case 134:
                    i = -140468208;
                    break;
                case 135:
                    i = 1020743476;
                    break;
                case 136:
                    i = 1849439299;
                    break;
                case 137:
                    i = 219195040;
                    break;
                case 138:
                    i = -1368326894;
                    break;
                case 139:
                    i = -1308575063;
                    break;
                case 140:
                    i = -1670270056;
                    break;
                case 141:
                    i = 1543203621;
                    break;
                case 142:
                    i = -1128401749;
                    break;
                case 143:
                    i = 1541094497;
                    break;
                case 144:
                    i = 2020882282;
                    break;
                case 145:
                    i = -1310633744;
                    break;
                case 146:
                    i = -1255622717;
                    break;
                case 147:
                    i = -1554934294;
                    break;
                case 148:
                    i = 1935791098;
                    break;
                case 149:
                    i = -1548779728;
                    break;
                case 150:
                    i = 73869879;
                    break;
                case 151:
                    i = -579607207;
                    break;
                case 152:
                    i = 2123829069;
                    break;
                case 153:
                    i = 464167119;
                    break;
                case 154:
                    i = 180342107;
                    break;
                case 155:
                    i = 52551743;
                    break;
                case 156:
                    i = -1977431573;
                    break;
                case 157:
                    i = 1107353996;
                    break;
                case 158:
                    i = -1611787865;
                    break;
                case 159:
                    i = 854361470;
                    break;
                case 160:
                    i = 1947528886;
                    break;
                case 161:
                    i = -658897384;
                    break;
                case 162:
                    i = -448380263;
                    break;
                case 163:
                    i = 1216898161;
                    break;
                case 164:
                    i = -1007392077;
                    break;
                case 165:
                    i = -302171997;
                    break;
                case 166:
                    i = 1404010527;
                    break;
                case 167:
                    i = -820517499;
                    break;
                case 168:
                    i = 93964980;
                    break;
                case 169:
                    i = -1730371980;
                    break;
                case 170:
                    i = -1854045111;
                    break;
                case 171:
                    i = -1775814652;
                    break;
                case 172:
                    i = 342984101;
                    break;
                case 173:
                    i = 961741946;
                    break;
                case 174:
                    i = -426045909;
                    break;
                case 175:
                    i = -1565933431;
                    break;
                case 176:
                    i = 889314808;
                    break;
                case 177:
                    i = -601879460;
                    break;
                case 178:
                    i = 1729187033;
                    break;
                case 179:
                    i = -1612500442;
                    break;
                case 180:
                    i = -742536573;
                    break;
                case 181:
                    i = 586399708;
                    break;
                case 182:
                    i = -469263909;
                    break;
                case 183:
                    i = 1176812572;
                    break;
                case 184:
                    i = 384790838;
                    break;
                case 185:
                    i = -1591580856;
                    break;
                case 186:
                    i = -719695457;
                    break;
                case 187:
                    i = -118955294;
                    break;
                case 188:
                    i = -350617742;
                    break;
                case 189:
                    i = 2032538775;
                    break;
                case 190:
                    i = 513714462;
                    break;
                case 191:
                    i = -1721830708;
                    break;
                case 192:
                    i = -1495531207;
                    break;
                case 193:
                    i = 801322566;
                    break;
                case 194:
                    i = 2018822805;
                    break;
                case 195:
                    i = -803132925;
                    break;
                case 196:
                    i = 39356158;
                    break;
                case 197:
                    i = -486923332;
                    break;
                case 198:
                    i = 1382584766;
                    break;
                case 199:
                    i = -555808680;
                    break;
                case 200:
                    i = -1480677781;
                    break;
                case 201:
                    i = 625442728;
                    break;
                case 202:
                    i = 800374538;
                    break;
                case 203:
                    i = 58152544;
                    break;
                case 204:
                    i = -1410582507;
                    break;
                case 205:
                    i = -1252927822;
                    break;
                case 206:
                    i = 994275741;
                    break;
                case 207:
                    i = 529783672;
                    break;
                case 208:
                    i = 1889654722;
                    break;
                case 209:
                    i = -1220353977;
                    break;
                case 210:
                    i = 1329737972;
                    break;
                case 211:
                    i = 1553127055;
                    break;
                case 212:
                    i = -896826012;
                    break;
                case 213:
                    i = 1273971208;
                    break;
                case 214:
                    i = 340720435;
                    break;
                case 215:
                    i = -240602793;
                    break;
                case 216:
                    i = 1438807903;
                    break;
                case 217:
                    i = -1160266313;
                    break;
                case 218:
                    i = 1684473059;
                    break;
                case 219:
                    i = -1142524042;
                    break;
                case 220:
                    i = 279048326;
                    break;
                case 221:
                    i = 2067472858;
                    break;
                case 222:
                    i = -1139338747;
                    break;
                case 223:
                    i = -1820849266;
                    break;
                case 224:
                    i = 403845202;
                    break;
                case 225:
                    i = 1579187564;
                    break;
                case 226:
                    i = 2048445047;
                    break;
                case 227:
                    i = -248039934;
                    break;
                case 228:
                    i = -2029399307;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -743091315;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1467534736;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -1445005899;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1714891207;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1445734687;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1854427245;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 50111091;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 2110289023;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -599690422;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1827711646;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -680332548;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 56819038;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -780785401;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1220476381;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1338193278;
                    break;
                case 244:
                    i = 650539472;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 482442150;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -743593747;
                    break;
                case 247:
                    i = -799247064;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -1717891738;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 279572672;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -471719964;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 180731897;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 1606315981;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -827294959;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1948980054;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -2066224547;
                    break;
                default:
                    i = -1773396057;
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
            w = objArr;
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
        g = 150;
        f = 150;
        e = 2.5f;
        d = 9.0f;
        c = 220.0f;
        b = 150.0f;
        f172a = new d();
    }

    public boolean F(int mouseX, int mouseY, double verticalAmount) {
        if (!b() || !z(mouseX, mouseY)) {
            return false;
        }
        float fMax = Math.max(0.0f, n() - p());
        if (fMax <= 0.0f) {
            return true;
        }
        this.o -= (float) (verticalAmount * 16.0d);
        if (this.o > fMax) {
            this.o = fMax;
        }
        if (this.o >= 0.0f) {
            return true;
        }
        this.o = 0.0f;
        return true;
    }

    private void r() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.p == 0) {
            this.p = jCurrentTimeMillis;
        }
        float fMin = Math.min(0.05f, (jCurrentTimeMillis - this.p) / 1000.0f);
        this.p = jCurrentTimeMillis;
        float fExp = (float) (1.0d - Math.exp((-14.0d) * ((double) fMin)));
        float f2 = this.o - this.n;
        if (Math.abs(f2) < 0.05f) {
            this.n = this.o;
        } else {
            this.n += f2 * fExp;
        }
    }

    private float q() {
        return l() + p() + 6.0f;
    }

    public List f() {
        return this.r;
    }

    public boolean b() {
        return this.h != null && C0170k.lH().md();
    }

    public void k(float x, float y) {
        float fO = o();
        float fQ = q();
        int iMethod_4486 = a.a.a.b.c.b.b.Bh.method_22683().method_4486();
        int iMethod_4502 = a.a.a.b.c.b.b.Bh.method_22683().method_4502();
        if (x + fO > iMethod_4486) {
            x = (iMethod_4486 - fO) - 2.0f;
        }
        if (y + fQ > iMethod_4502) {
            y = (iMethod_4502 - fQ) - 2.0f;
        }
        if (x < 2.0f) {
            x = 2.0f;
        }
        if (y < 2.0f) {
            y = 2.0f;
        }
        this.i = x;
        this.j = y;
        this.k = false;
    }

    private float m() {
        return C0170k.lH().me();
    }

    public static d a() {
        return f172a;
    }

    private float o() {
        return 150.0f;
    }

    private void s() {
        float fL = l();
        float fM = m();
        float f2 = 0.0f;
        float fO = o();
        float fMax = Math.max(0.0f, n() - p());
        if (this.o > fMax) {
            this.o = fMax;
        }
        if (this.o < 0.0f) {
            this.o = 0.0f;
        }
        r();
        List listBF = this.h != null ? this.h.bF() : Collections.emptyList();
        for (int i = 0; i < this.r.size() && i < listBF.size(); i++) {
            a.a.a.b.c.b.b bVar = (a.a.a.b.c.b.b) this.r.get(i);
            bVar.sA((int) fM);
            bVar.sz((int) ((fO - 6.0f) - 9.0f));
            bVar.uu(this.i + 3.0f, ((this.j + fL) + f2) - this.n);
            float fUy = (float) bVar.uy();
            f2 += fUy + (fUy > 0.5f ? 2.0f : 0.0f);
        }
    }

    private boolean C(int mouseX, int mouseY) {
        if (!b()) {
            return false;
        }
        float fO = o();
        float fL = l();
        float f2 = (this.i + fO) - 8.0f;
        float f3 = this.j + (fL / 2.0f);
        return ((float) mouseX) >= f2 - 5.0f && ((float) mouseX) <= f2 + 5.0f && ((float) mouseY) >= f3 - 5.0f && ((float) mouseY) <= f3 + 5.0f;
    }

    private void H(class_332 context, String text, float x, float y, Color color) {
        if (!C0170k.lH().mc() || color.getAlpha() >= 4) {
            boolean z = !C0170k.lH().mc() && l.b();
            if (l.a()) {
                l.f189a.R(context.method_51448(), text, (int) x, (int) y, color.getRGB(), z);
            } else {
                context.method_51433(a.a.a.b.c.b.b.Bh.field_1772, text, (int) x, (int) y, color.getRGB(), z);
            }
        }
    }

    private boolean A(int mouseX, int mouseY) {
        boolean z;
        if (!b()) {
            return false;
        }
        float fO = o();
        float fL = l();
        if (C0170k.lH().mc()) {
            z = ((float) mouseY) < this.j + fL;
        } else {
            z = ((float) mouseY) <= this.j + fL;
        }
        return ((float) mouseX) >= this.i && ((float) mouseX) <= this.i + fO && ((float) mouseY) >= this.j && z;
    }

    public boolean G(int keyCode, int scanCode, int modifiers) {
        if (!b()) {
            return false;
        }
        if (keyCode == 256) {
            i();
            return true;
        }
        boolean z = false;
        for (a.a.a.b.c.b.b bVar : this.r) {
            if (!bVar.sB()) {
                bVar.ok(keyCode);
                z = true;
            }
        }
        return z;
    }

    public void g() {
        if (Addon.j != null) {
            for (a.a.a.b.a.b bVar : Addon.j.AU()) {
                if (bVar != null) {
                    for (a.a.a.b.a.b.a aVar : bVar.bF()) {
                        if (aVar instanceof a.a.a.b.a.b.b.d) {
                            a.a.a.b.a.b.b.d dVar = (a.a.a.b.a.b.b.d) aVar;
                            if (dVar.A() && dVar.y()) {
                                dVar.z(false);
                            }
                        }
                    }
                }
            }
        }
        for (a.a.a.b.c.b.b bVar2 : this.r) {
            if (bVar2 instanceof a.a.a.b.c.b.a.b) {
                ((a.a.a.b.c.b.a.b) bVar2).lk(false);
            }
        }
        if (i.o() != null) {
            Iterator it = i.o().A().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((a.a.a.b.c.b.a) it.next()).sH().iterator();
                while (it2.hasNext()) {
                    ((k) it2.next()).KO();
                }
            }
        }
    }

    private float l() {
        return C0170k.lH().mf();
    }

    private void d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        float fMin = this.v == 0 ? 0.016f : Math.min(0.1f, (jCurrentTimeMillis - this.v) / 1000.0f);
        if (C0170k.lH().mc() && this.v != 0) {
            fMin = Math.max(0.0f, (jCurrentTimeMillis - this.v) / 1000.0f);
        }
        this.v = jCurrentTimeMillis;
        float f2 = (this.u || this.h == null) ? 0.0f : 1.0f;
        float f3 = f2;
        int iMax = (this.u || C0170k.lH().mc()) ? 150 : Math.max(150, C0170k.lH().lJ.Q());
        float f4 = fMin / (iMax / 1000.0f);
        if (this.t < f3) {
            this.t = Math.min(f3, this.t + f4);
        } else if (this.t > f3) {
            this.t = Math.max(f3, this.t - f4);
        }
        if (!this.u || this.t > 0.001f) {
            return;
        }
        this.u = false;
        this.h = null;
        this.r.clear();
        this.n = 0.0f;
        this.o = 0.0f;
        this.k = false;
        this.q = false;
    }

    public void y(class_332 context) {
        if (!C0170k.lH().mc() && b() && C0170k.lH().lW.u()) {
            try {
                Addon.u.IM(14.0f, ((u) C0170k.lH().lX.al()).ordinal());
            } catch (Throwable th) {
            }
        }
    }

    private void w(class_332 context, float fade) {
        int iMethod_4486 = a.a.a.b.c.b.b.Bh.method_22683().method_4486();
        int iMethod_4502 = a.a.a.b.c.b.b.Bh.method_22683().method_4502();
        int iMax = Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (140.0f * fade)));
        if (iMax <= 0) {
            return;
        }
        Color color = new Color(6, 14, 24, iMax);
        float f2 = 0.965f + (0.035f * this.t);
        float fO = o() * f2;
        float fQ = q() * f2;
        float fO2 = this.i + (o() * 0.5f);
        float fQ2 = this.j + (q() * 0.5f);
        float f3 = fO2 - (fO * 0.5f);
        float f4 = fQ2 - (fQ * 0.5f);
        float f5 = fO2 + (fO * 0.5f);
        float f6 = fQ2 + (fQ * 0.5f);
        class_4587 class_4587VarMethod_51448 = context.method_51448();
        if (f4 > 0.0f) {
            a.a.a.a.b.b.c.dI(class_4587VarMethod_51448, 0.0f, 0.0f, iMethod_4486, f4, color);
        }
        if (f6 < iMethod_4502) {
            a.a.a.a.b.b.c.dI(class_4587VarMethod_51448, 0.0f, f6, iMethod_4486, iMethod_4502 - f6, color);
        }
        float fMax = Math.max(0.0f, f4);
        float fMin = Math.min(iMethod_4502, f6);
        if (fMin > fMax) {
            if (f3 > 0.0f) {
                a.a.a.a.b.b.c.dI(class_4587VarMethod_51448, 0.0f, fMax, f3, fMin - fMax, color);
            }
            if (f5 < iMethod_4486) {
                a.a.a.a.b.b.c.dI(class_4587VarMethod_51448, f5, fMax, iMethod_4486 - f5, fMin - fMax, color);
            }
        }
    }

    private float n() {
        float fLj = 0.0f;
        if (this.h == null) {
            return 0.0f;
        }
        List listBF = this.h.bF();
        for (int i = 0; i < this.r.size() && i < listBF.size(); i++) {
            if (!t((a.a.a.b.a.b.a) listBF.get(i))) {
                fLj += ((a.a.a.b.c.b.b) this.r.get(i)).lj() + 2.0f;
            }
        }
        return fLj;
    }

    public boolean h(a.a.a.b.a.b module) {
        if (module == null) {
            return false;
        }
        if (C0170k.lH().mc()) {
            this.v = System.currentTimeMillis();
        }
        this.h = module;
        this.r.clear();
        for (a.a.a.b.a.b.a aVar : module.bF()) {
            if (aVar instanceof a.a.a.b.a.b.b.g) {
                this.r.add(new a.a.a.b.c.b.a.a((a.a.a.b.a.b.b.g) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.d) {
                this.r.add(new j((a.a.a.b.a.b.b.d) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.b) {
                this.r.add(new a.a.a.b.c.b.a.i((a.a.a.b.a.b.b.b) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.h) {
                this.r.add(new a.a.a.b.c.b.a.h((a.a.a.b.a.b.b.h) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.f) {
                this.r.add(new a.a.a.b.c.b.a.e((a.a.a.b.a.b.b.f) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.i) {
                this.r.add(new a.a.a.b.c.b.a.b((a.a.a.b.a.b.b.i) aVar));
            }
            if (aVar instanceof a.a.a.b.a.b.b.a) {
                this.r.add(new a.a.a.b.c.b.a.c((a.a.a.b.a.b.b.a) aVar));
            }
        }
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0L;
        this.k = false;
        this.q = true;
        this.u = false;
        float fM = m();
        for (a.a.a.b.c.b.b bVar : this.r) {
            bVar.sA((int) fM);
            bVar.ce();
            bVar.uz();
        }
        return true;
    }

    public boolean z(int mouseX, int mouseY) {
        if (b()) {
            return ((float) mouseX) >= this.i && ((float) mouseX) <= this.i + o() && ((float) mouseY) >= this.j && ((float) mouseY) <= this.j + q();
        }
        return false;
    }

    public void j() {
        this.u = false;
        this.t = 0.0f;
        this.h = null;
        this.r.clear();
        this.k = false;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0L;
        this.q = false;
    }

    private void x(class_4587 matrices, int x, int y, int w2, int h, float breathe) {
        if (w2 <= 0 || h <= 0) {
            return;
        }
        float fCurrentTimeMillis = (System.currentTimeMillis() / 100.0f) % 14;
        int rgb = new Color(0, avcodec.AV_CODEC_ID_SVG, avcodec.AV_CODEC_ID_SGA_VIDEO, Math.max(0, Math.min(avcodec.AV_CODEC_ID_SGA_VIDEO, (int) (26.0f * breathe)))).getRGB();
        float f2 = x - fCurrentTimeMillis;
        while (true) {
            float f3 = f2;
            if (f3 >= x + w2) {
                break;
            }
            a.a.a.a.b.b.c.dF(matrices, f3, y, f3, y + h, rgb);
            f2 = f3 + 14;
        }
        float f4 = y - fCurrentTimeMillis;
        while (true) {
            float f5 = f4;
            if (f5 >= y + h) {
                return;
            }
            a.a.a.a.b.b.c.dF(matrices, x, f5, x + w2, f5, rgb);
            f4 = f5 + 14;
        }
    }

    public boolean E(int mouseX, int mouseY, int releaseButton) {
        if (!b()) {
            return false;
        }
        if (releaseButton == 0 && this.k) {
            this.k = false;
            return true;
        }
        boolean z = z(mouseX, mouseY);
        boolean zMc = C0170k.lH().mc();
        if (z || zMc) {
            List listBF = this.h != null ? this.h.bF() : Collections.emptyList();
            for (int i = 0; i < this.r.size() && i < listBF.size(); i++) {
                a.a.a.b.c.b.b bVar = (a.a.a.b.c.b.b) this.r.get(i);
                if (zMc || !t((a.a.a.b.a.b.a) listBF.get(i))) {
                    bVar.oa(mouseX, mouseY, releaseButton);
                }
            }
        }
        return z;
    }

    private void v(class_332 context, int mouseX, int mouseY, List settings, float guiAlpha) {
        float fMax = Math.max(0.0f, Math.min(1.0f, this.t));
        float f2 = fMax * fMax * (3.0f - (2.0f * fMax));
        float fMax2 = Math.max(0.0f, Math.min(1.0f, guiAlpha * f2));
        if (fMax2 <= 0.001f) {
            return;
        }
        float fO = o();
        float fQ = q();
        float fL = l();
        class_4587 class_4587VarMethod_51448 = context.method_51448();
        float fEt = a.a.a.a.b.b.c.et(f2);
        try {
            class_4587VarMethod_51448.method_22903();
            try {
                a.a.a.a.b.b.c.ew(class_4587VarMethod_51448, this.i, this.j, fO, fQ, 14.0f, 0.18f, 6.0f, 1.2f, 0.85f, 0.55f, a.a.a.a.b.b.i.f45a);
                context.method_44379((int) Math.ceil(this.i + 3.0f), (int) Math.ceil(this.j + fL), (int) Math.floor((this.i + fO) - 4.0f), (int) Math.floor(this.j + fL + p()));
                try {
                    a.a.a.b.c.b.b.yJ = context;
                    boolean zB = B(mouseX, mouseY);
                    for (int i = 0; i < this.r.size() && i < settings.size(); i++) {
                        a.a.a.b.c.b.b bVar = (a.a.a.b.c.b.b) this.r.get(i);
                        if (!bVar.sB()) {
                            if (!zB) {
                                bVar.oa(mouseX, mouseY, 0);
                            }
                            bVar.cd(context, mouseX, zB ? mouseY : -1073741824, 0.0f);
                        }
                    }
                    context.method_44380();
                    Color colorA = a.a.a.a.b.b.i.a(a.a.a.a.b.b.i.i, fMax2);
                    l.c.P(class_4587VarMethod_51448, this.h.aZ() != null ? this.h.aZ().j() : (String) I((char) 135593984), this.i + 8.0f, this.j + ((fL - l.c.aa()) / 2.0f), colorA.getRGB());
                    float fAa = l.a() ? l.f189a.aa() : 9.0f;
                    float f3 = (this.i + fO) - 8.0f;
                    float f4 = this.j + (fL / 2.0f);
                    context.method_44379((int) Math.ceil(this.i + 24.0f), (int) Math.ceil(this.j + 3.0f), (int) Math.floor(f3 - 8.0f), (int) Math.floor((this.j + fL) - 3.0f));
                    try {
                        H(context, this.h.aX(), this.i + 24.0f, this.j + 6.0f, a.a.a.a.b.b.i.a(a.a.a.a.b.b.i.h, fMax2));
                        H(context, (String) I((char) (-2061041663)), this.i + 24.0f, ((this.j + fL) - fAa) - 6.0f, colorA);
                        context.method_44380();
                        this.s = C(mouseX, mouseY);
                        if (this.s) {
                            a.a.a.a.b.b.c.dZ(class_4587VarMethod_51448, f3 - 5.0f, f4 - 5.0f, 10.0f, 10.0f, 4.0f, a.a.a.a.b.b.i.a(a.a.a.a.b.b.i.f, 0.1f * fMax2));
                        }
                        int rgb = a.a.a.a.b.b.i.a(this.s ? a.a.a.a.b.b.i.h : a.a.a.a.b.b.i.i, fMax2).getRGB();
                        a.a.a.a.b.b.c.dF(class_4587VarMethod_51448, f3 - 2.5f, f4 - 2.5f, f3 + 2.5f, f4 + 2.5f, rgb);
                        a.a.a.a.b.b.c.dF(class_4587VarMethod_51448, f3 - 2.5f, f4 + 2.5f, f3 + 2.5f, f4 - 2.5f, rgb);
                        float fN = n();
                        if (fN > p()) {
                            float fP = p() - 6.0f;
                            float fMax3 = Math.max(18.0f, fP * (p() / fN));
                            float fMax4 = Math.max(0.0f, Math.min(1.0f, this.n / (fN - p())));
                            float f5 = this.j + fL + 3.0f;
                            float f6 = f5 + ((fP - fMax3) * fMax4);
                            float f7 = ((this.i + fO) - 2.5f) - 1.5f;
                            a.a.a.a.b.b.c.dZ(class_4587VarMethod_51448, f7, f5, 2.5f, fP, 1.25f, a.a.a.a.b.b.i.a(a.a.a.a.b.b.i.i, 0.1f * fMax2));
                            a.a.a.a.b.b.c.dZ(class_4587VarMethod_51448, f7, f6, 2.5f, fMax3, 1.25f, a.a.a.a.b.b.i.a(a.a.a.a.b.b.i.i, (this.q ? 0.55f : 0.35f) * fMax2));
                        }
                        class_4587VarMethod_51448.method_22909();
                        a.a.a.a.b.b.c.et(fEt);
                    } catch (Throwable th) {
                        context.method_44380();
                        throw th;
                    }
                } catch (Throwable th2) {
                    context.method_44380();
                    throw th2;
                }
            } catch (Throwable th3) {
                class_4587VarMethod_51448.method_22909();
                throw th3;
            }
        } catch (Throwable th4) {
            a.a.a.a.b.b.c.et(fEt);
            throw th4;
        }
    }

    private boolean B(int mouseX, int mouseY) {
        return b() && mouseX >= ((int) Math.ceil((double) (this.i + 3.0f))) && mouseX < ((int) Math.floor((double) ((this.i + o()) - 4.0f))) && mouseY >= ((int) Math.ceil((double) (this.j + l()))) && mouseY < ((int) Math.floor((double) ((this.j + l()) + p())));
    }

    public float c() {
        return this.t;
    }

    public void i() {
        if (this.h != null || this.u) {
            this.u = true;
            this.k = false;
            this.q = false;
        }
    }

    private d() {
    }

    private static Object I(char c2) {
        return ((Object[]) w)[c2];
    }
}
