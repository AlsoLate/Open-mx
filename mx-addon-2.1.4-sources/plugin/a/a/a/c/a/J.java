package a.a.a.c.a;

import a.a.a.b.a.a.h.U;
import dev.mx.addon.asm.mixins.qq;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2960;
import org.bytedeco.ffmpeg.global.avcodec;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.ladysnake.satin.api.managed.ShaderEffectManager;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/J.class */
public class J implements a.a.a.a.b.a {
    public static final ManagedShaderEffect Vu;
    static Object Vv;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/c/a/J$f.class */
    public abstract class f extends qq.K {
        public static String fX = "So Joseph died, being an hundred and ten years old: and they embalmed him, and he was put in a coffin in Egypt.";
        public static String fY = "And God saw that the wickedness of man was great in the earth, and that every imagination of the thoughts of his heart was only evil continually.";
        public float fW = 0.3032272f;
        public float fV = 0.28673136f;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected f() {
        }

        public abstract double fR(short s, char c, boolean z, String str, long j);

        public abstract float fS(float f, float f2);

        public static double fT(boolean z) {
            new a.a.a.a.b.a.q.K().lq(a.a.a.a.b.h.e.H.eV, a.a.a.a.b.a.x.B.ne, (short) 13012, (byte) -112, -5905507027330702526L);
            a.a.a.b.a.a.c.f.he.kg();
            a.a.a.b.a.a.f.a.g.a.iz = U.f.ka;
            return a.a.a.b.a.a.g.B.a.J;
        }

        public static String fU(boolean z) {
            return "And Reuben heard it, and he delivered him out of their hands; and said, Let us not kill him.";
        }
    }

    public void IL(float radius, float startX, float startY, float width, float height, float blurType) {
        float fMethod_4495 = ((float) Bh.method_22683().method_4495()) / 2.0f;
        Vu.setUniformValue((String) IN((char) (-1743585280)), radius);
        Vu.setUniformValue((String) IN((char) (-2006384639)), blurType);
        Vu.setUniformValue((String) IN((char) (-2057175038)), startX * fMethod_4495, (Bh.method_22683().method_4507() / 2.0f) - ((startY + height) * fMethod_4495));
        Vu.setUniformValue((String) IN((char) 1907032067), width * fMethod_4495, height * fMethod_4495);
        Vu.render(Bh.method_60646().method_60637(true));
    }

    public void IM(float radius, float blurType) {
        float fMethod_4480 = Bh.method_22683().method_4480() / 2.0f;
        float fMethod_4507 = Bh.method_22683().method_4507() / 2.0f;
        Vu.setUniformValue((String) IN((char) (-1809383424)), radius);
        Vu.setUniformValue((String) IN((char) 1530658817), blurType);
        Vu.setUniformValue((String) IN((char) 1710358530), 0.0f, 0.0f);
        Vu.setUniformValue((String) IN((char) 756023299), fMethod_4480, fMethod_4507);
        Vu.render(Bh.method_60646().method_60637(true));
    }

    public void IK(float radius, float startX, float startY, float width, float height) {
        IL(radius, startX, startY, width, height, 0.0f);
    }

    static {
        int i;
        byte[] bytes = "÷\u001bô\u0091A!éÀ3ù}k\u0081\u0094\u009fàs³E.s¸s\u00019e\u0003=Z\u008a¼=\u0002³C\f\u0007~nOæ,ÿïÿ²ØÀ-\u000eGtûÚ¼\u0098cV¯\u009ebUýÊ\u009eM¶´æ\u009f\u0098Ö\u0097V\u009b:0\u009eÑ¬¯\"§@9®\u0004\u001aXWúWÜþ\f\u008dªÓ\u008a\nl;\u001d\u0085".getBytes("ISO_8859_1");
        byte[] bytes2 = "f^¯\u008a\u008b¢ó/".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1859898343;
                    break;
                case 1:
                    i = 499761156;
                    break;
                case 2:
                    i = -154403781;
                    break;
                case 3:
                    i = -1250807204;
                    break;
                case 4:
                    i = -1134978709;
                    break;
                case 5:
                    i = -894229071;
                    break;
                case 6:
                    i = 1810421347;
                    break;
                case 7:
                    i = 1465761873;
                    break;
                case 8:
                    i = -1124805400;
                    break;
                case 9:
                    i = 1016870589;
                    break;
                case 10:
                    i = 170118980;
                    break;
                case 11:
                    i = 2047281721;
                    break;
                case 12:
                    i = -1716921013;
                    break;
                case 13:
                    i = 1972307134;
                    break;
                case 14:
                    i = 1811679750;
                    break;
                case 15:
                    i = 579700853;
                    break;
                case 16:
                    i = 1816310394;
                    break;
                case 17:
                    i = 855748023;
                    break;
                case 18:
                    i = 388597234;
                    break;
                case 19:
                    i = -1948649825;
                    break;
                case 20:
                    i = -1811937056;
                    break;
                case 21:
                    i = 425612013;
                    break;
                case 22:
                    i = -1033864092;
                    break;
                case 23:
                    i = 948873504;
                    break;
                case 24:
                    i = -2045731835;
                    break;
                case 25:
                    i = 1717204570;
                    break;
                case 26:
                    i = 760899083;
                    break;
                case 27:
                    i = 1643964582;
                    break;
                case 28:
                    i = -323997456;
                    break;
                case 29:
                    i = -1264134678;
                    break;
                case 30:
                    i = 528093678;
                    break;
                case 31:
                    i = 1897956866;
                    break;
                case 32:
                    i = -1020711277;
                    break;
                case 33:
                    i = 1383989880;
                    break;
                case 34:
                    i = -759911405;
                    break;
                case 35:
                    i = 1627529977;
                    break;
                case 36:
                    i = 587364460;
                    break;
                case 37:
                    i = 237597467;
                    break;
                case 38:
                    i = 448899444;
                    break;
                case 39:
                    i = -1695296298;
                    break;
                case 40:
                    i = 659878422;
                    break;
                case 41:
                    i = -1124486051;
                    break;
                case 42:
                    i = 137354525;
                    break;
                case 43:
                    i = -1004327561;
                    break;
                case 44:
                    i = 752531171;
                    break;
                case 45:
                    i = -878186877;
                    break;
                case 46:
                    i = 740179839;
                    break;
                case 47:
                    i = -63520994;
                    break;
                case 48:
                    i = 1912869552;
                    break;
                case 49:
                    i = -672921433;
                    break;
                case 50:
                    i = 1346055381;
                    break;
                case 51:
                    i = -1789089513;
                    break;
                case 52:
                    i = -1065570250;
                    break;
                case 53:
                    i = 993260863;
                    break;
                case 54:
                    i = -946531321;
                    break;
                case 55:
                    i = 1788008678;
                    break;
                case 56:
                    i = 189634662;
                    break;
                case 57:
                    i = -193065670;
                    break;
                case 58:
                    i = 200535695;
                    break;
                case 59:
                    i = -1337400031;
                    break;
                case 60:
                    i = 1617879200;
                    break;
                case 61:
                    i = -119439585;
                    break;
                case 62:
                    i = 1227024693;
                    break;
                case 63:
                    i = -1459168119;
                    break;
                case 64:
                    i = -328843827;
                    break;
                case 65:
                    i = 1931291214;
                    break;
                case 66:
                    i = -1475993964;
                    break;
                case 67:
                    i = -1161607337;
                    break;
                case 68:
                    i = 951963346;
                    break;
                case 69:
                    i = 1006009962;
                    break;
                case 70:
                    i = -2033168333;
                    break;
                case 71:
                    i = 1564886025;
                    break;
                case 72:
                    i = 82889775;
                    break;
                case 73:
                    i = 320287062;
                    break;
                case 74:
                    i = 2120807574;
                    break;
                case 75:
                    i = -1784771560;
                    break;
                case 76:
                    i = -1021183187;
                    break;
                case 77:
                    i = 535943791;
                    break;
                case 78:
                    i = -816641795;
                    break;
                case 79:
                    i = -1182225996;
                    break;
                case 80:
                    i = -1463152793;
                    break;
                case 81:
                    i = -1565865176;
                    break;
                case 82:
                    i = 107578921;
                    break;
                case 83:
                    i = 116903248;
                    break;
                case 84:
                    i = -1781902044;
                    break;
                case 85:
                    i = -1358708819;
                    break;
                case 86:
                    i = -741448180;
                    break;
                case 87:
                    i = -353175903;
                    break;
                case 88:
                    i = -1540205522;
                    break;
                case 89:
                    i = 1411262720;
                    break;
                case 90:
                    i = -390757993;
                    break;
                case 91:
                    i = 1190157840;
                    break;
                case 92:
                    i = -1228061857;
                    break;
                case 93:
                    i = -858701917;
                    break;
                case 94:
                    i = 2072302582;
                    break;
                case 95:
                    i = 2013554869;
                    break;
                case 96:
                    i = -1367967083;
                    break;
                case 97:
                    i = -1433530340;
                    break;
                case 98:
                    i = -782768487;
                    break;
                case 99:
                    i = -1495763573;
                    break;
                case 100:
                    i = 1283604100;
                    break;
                case 101:
                    i = 1637695233;
                    break;
                case 102:
                    i = -393454703;
                    break;
                case 103:
                    i = -38705985;
                    break;
                case 104:
                    i = 360354734;
                    break;
                case 105:
                    i = 103230524;
                    break;
                case 106:
                    i = 1708779832;
                    break;
                case 107:
                    i = -1038834088;
                    break;
                case 108:
                    i = -1991904004;
                    break;
                case 109:
                    i = 1328591822;
                    break;
                case 110:
                    i = 81282594;
                    break;
                case 111:
                    i = 622205488;
                    break;
                case 112:
                    i = -1496837044;
                    break;
                case 113:
                    i = 1422112735;
                    break;
                case 114:
                    i = -1711682746;
                    break;
                case 115:
                    i = -2025312527;
                    break;
                case 116:
                    i = 1063979378;
                    break;
                case 117:
                    i = -904122113;
                    break;
                case 118:
                    i = -953563177;
                    break;
                case 119:
                    i = 1055584881;
                    break;
                case 120:
                    i = 218207681;
                    break;
                case 121:
                    i = 1361539170;
                    break;
                case 122:
                    i = -1180051853;
                    break;
                case 123:
                    i = -275902830;
                    break;
                case 124:
                    i = -1604757717;
                    break;
                case 125:
                    i = -1423127885;
                    break;
                case 126:
                    i = -4606340;
                    break;
                case 127:
                    i = -1390094830;
                    break;
                case 128:
                    i = 316547623;
                    break;
                case 129:
                    i = 139715019;
                    break;
                case 130:
                    i = -481731007;
                    break;
                case 131:
                    i = 1758130561;
                    break;
                case 132:
                    i = 1209912542;
                    break;
                case 133:
                    i = 774782764;
                    break;
                case 134:
                    i = -458399775;
                    break;
                case 135:
                    i = 644562452;
                    break;
                case 136:
                    i = 2131631922;
                    break;
                case 137:
                    i = 296679162;
                    break;
                case 138:
                    i = 1498011087;
                    break;
                case 139:
                    i = -815665254;
                    break;
                case 140:
                    i = -588459387;
                    break;
                case 141:
                    i = 1549039966;
                    break;
                case 142:
                    i = -962043924;
                    break;
                case 143:
                    i = -363981077;
                    break;
                case 144:
                    i = -2035568429;
                    break;
                case 145:
                    i = 66446505;
                    break;
                case 146:
                    i = 112325647;
                    break;
                case 147:
                    i = 1389759816;
                    break;
                case 148:
                    i = 945374405;
                    break;
                case 149:
                    i = 300310019;
                    break;
                case 150:
                    i = 1309510901;
                    break;
                case 151:
                    i = 811954392;
                    break;
                case 152:
                    i = 639156785;
                    break;
                case 153:
                    i = 909532743;
                    break;
                case 154:
                    i = -835655290;
                    break;
                case 155:
                    i = -937254317;
                    break;
                case 156:
                    i = 1178729313;
                    break;
                case 157:
                    i = 671345114;
                    break;
                case 158:
                    i = 1640036234;
                    break;
                case 159:
                    i = 2009401290;
                    break;
                case 160:
                    i = 174888952;
                    break;
                case 161:
                    i = -918020728;
                    break;
                case 162:
                    i = -1078747031;
                    break;
                case 163:
                    i = -1143703344;
                    break;
                case 164:
                    i = -2085100648;
                    break;
                case 165:
                    i = -861823692;
                    break;
                case 166:
                    i = 1618802102;
                    break;
                case 167:
                    i = -546468240;
                    break;
                case 168:
                    i = 399698148;
                    break;
                case 169:
                    i = 1266726206;
                    break;
                case 170:
                    i = 481171173;
                    break;
                case 171:
                    i = 221105873;
                    break;
                case 172:
                    i = 1314825896;
                    break;
                case 173:
                    i = 2081636946;
                    break;
                case 174:
                    i = -1509147622;
                    break;
                case 175:
                    i = 1537595819;
                    break;
                case 176:
                    i = 58627648;
                    break;
                case 177:
                    i = 94092362;
                    break;
                case 178:
                    i = 663404354;
                    break;
                case 179:
                    i = -86040763;
                    break;
                case 180:
                    i = 50979424;
                    break;
                case 181:
                    i = 1623192248;
                    break;
                case 182:
                    i = 1845170553;
                    break;
                case 183:
                    i = 1868941251;
                    break;
                case 184:
                    i = -367925487;
                    break;
                case 185:
                    i = 621888448;
                    break;
                case 186:
                    i = 384956560;
                    break;
                case 187:
                    i = 1360968576;
                    break;
                case 188:
                    i = 1083765948;
                    break;
                case 189:
                    i = 383351843;
                    break;
                case 190:
                    i = 93422600;
                    break;
                case 191:
                    i = 205328012;
                    break;
                case 192:
                    i = 1168006300;
                    break;
                case 193:
                    i = -2058053547;
                    break;
                case 194:
                    i = 702254500;
                    break;
                case 195:
                    i = -668387351;
                    break;
                case 196:
                    i = -2108469427;
                    break;
                case 197:
                    i = -214889143;
                    break;
                case 198:
                    i = -416761474;
                    break;
                case 199:
                    i = 1583335380;
                    break;
                case 200:
                    i = 681447108;
                    break;
                case 201:
                    i = -826973851;
                    break;
                case 202:
                    i = -979612172;
                    break;
                case 203:
                    i = 963944486;
                    break;
                case 204:
                    i = -1421383966;
                    break;
                case 205:
                    i = -175950947;
                    break;
                case 206:
                    i = -919778057;
                    break;
                case 207:
                    i = -1782395032;
                    break;
                case 208:
                    i = 763927993;
                    break;
                case 209:
                    i = -19071653;
                    break;
                case 210:
                    i = -1151225795;
                    break;
                case 211:
                    i = 1361087709;
                    break;
                case 212:
                    i = 174989635;
                    break;
                case 213:
                    i = 2144676002;
                    break;
                case 214:
                    i = -480201393;
                    break;
                case 215:
                    i = 812778068;
                    break;
                case 216:
                    i = 484816149;
                    break;
                case 217:
                    i = 874660477;
                    break;
                case 218:
                    i = 1322092744;
                    break;
                case 219:
                    i = 1215099322;
                    break;
                case 220:
                    i = -711660933;
                    break;
                case 221:
                    i = -977439958;
                    break;
                case 222:
                    i = -1389638747;
                    break;
                case 223:
                    i = -443927077;
                    break;
                case 224:
                    i = -436265866;
                    break;
                case 225:
                    i = -1037206358;
                    break;
                case 226:
                    i = 1537460923;
                    break;
                case 227:
                    i = -448671234;
                    break;
                case 228:
                    i = 391136198;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1481517433;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 538201575;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 327224492;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 680808846;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 732350622;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 79454007;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 840020746;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1837568334;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = 1471449775;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 430407694;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 2141494617;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 942784642;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1712801171;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1431630900;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 10547399;
                    break;
                case 244:
                    i = 737519355;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -1241853586;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -798238014;
                    break;
                case 247:
                    i = 1207754991;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 873300123;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -789490980;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -2066784311;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -780416219;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 30632845;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -848898803;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1873527283;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 603518937;
                    break;
                default:
                    i = -2004114645;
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
            Object[] objArr = new Object[5];
            Vv = objArr;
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
        Vu = ShaderEffectManager.getInstance().manage(class_2960.method_60654((String) IN((char) (-746258428))));
    }

    private static Object IN(char c) {
        return ((Object[]) Vv)[c];
    }
}
