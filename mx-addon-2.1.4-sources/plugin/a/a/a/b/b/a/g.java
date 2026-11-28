package a.a.a.b.b.a;

import java.security.MessageDigest;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_2661;
import net.minecraft.class_412;
import net.minecraft.class_442;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/g.class */
public class g extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f145a;

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        return null;
    }

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        Bh.method_18859(() -> {
            if (Bh.field_1687 == null || Bh.method_1558() == null) {
                return;
            }
            class_642 class_642VarMethod_1558 = Bh.method_1558();
            new class_2661(class_2561.method_30163((String) lq((char) 1245642752))).method_11467(Bh.method_1562());
            class_412.method_36877(new class_442(), Bh, class_639.method_2950(class_642VarMethod_1558.field_3761), class_642VarMethod_1558, false, (class_9112) null);
        });
    }

    public g() {
        super((String) lq((char) 352452609), (String) lq((char) (-512163838)));
    }

    static {
        int i;
        byte[] bytes = "÷\u008a©¤$Ä#2G\u000bJ¡´\u0097Ï_\u0016lL\u0005¿û¬\u0015\u0086aîA)+D¾\u0089±ånGãÏ³}ðcë\u0015)V\u0097§/Æg\r8È8".getBytes("ISO_8859_1");
        byte[] bytes2 = "\b\u0096\u0099ìaJëD".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1153805674;
                    break;
                case 1:
                    i = 1350136192;
                    break;
                case 2:
                    i = -910766663;
                    break;
                case 3:
                    i = 361133788;
                    break;
                case 4:
                    i = 1818825299;
                    break;
                case 5:
                    i = -1326115493;
                    break;
                case 6:
                    i = -1125109640;
                    break;
                case 7:
                    i = 1045511302;
                    break;
                case 8:
                    i = -2020573652;
                    break;
                case 9:
                    i = 2098900999;
                    break;
                case 10:
                    i = -1782176732;
                    break;
                case 11:
                    i = -1930651422;
                    break;
                case 12:
                    i = 2013368095;
                    break;
                case 13:
                    i = 1118013125;
                    break;
                case 14:
                    i = 374261051;
                    break;
                case 15:
                    i = 17484811;
                    break;
                case 16:
                    i = -692507603;
                    break;
                case 17:
                    i = -692057123;
                    break;
                case 18:
                    i = -925350284;
                    break;
                case 19:
                    i = -1249932790;
                    break;
                case 20:
                    i = -1460180071;
                    break;
                case 21:
                    i = 1827381636;
                    break;
                case 22:
                    i = -1672977988;
                    break;
                case 23:
                    i = 1609665601;
                    break;
                case 24:
                    i = -1922619753;
                    break;
                case 25:
                    i = -1073909312;
                    break;
                case 26:
                    i = -1867568258;
                    break;
                case 27:
                    i = 114035534;
                    break;
                case 28:
                    i = 136639211;
                    break;
                case 29:
                    i = 310511288;
                    break;
                case 30:
                    i = -10870022;
                    break;
                case 31:
                    i = -1281463728;
                    break;
                case 32:
                    i = -1871678437;
                    break;
                case 33:
                    i = -1644194399;
                    break;
                case 34:
                    i = -1322419796;
                    break;
                case 35:
                    i = 641238891;
                    break;
                case 36:
                    i = 1879979700;
                    break;
                case 37:
                    i = -964623456;
                    break;
                case 38:
                    i = 332861717;
                    break;
                case 39:
                    i = -1531539014;
                    break;
                case 40:
                    i = -1039170095;
                    break;
                case 41:
                    i = 518138062;
                    break;
                case 42:
                    i = 63934783;
                    break;
                case 43:
                    i = 1318535089;
                    break;
                case 44:
                    i = 1638387;
                    break;
                case 45:
                    i = -1390815665;
                    break;
                case 46:
                    i = 861115950;
                    break;
                case 47:
                    i = 1898176003;
                    break;
                case 48:
                    i = -1718106581;
                    break;
                case 49:
                    i = -2107334184;
                    break;
                case 50:
                    i = -1362629590;
                    break;
                case 51:
                    i = 1646364172;
                    break;
                case 52:
                    i = 1122013280;
                    break;
                case 53:
                    i = 1543339426;
                    break;
                case 54:
                    i = 714686834;
                    break;
                case 55:
                    i = 1060595637;
                    break;
                case 56:
                    i = -1305277604;
                    break;
                case 57:
                    i = -1136683321;
                    break;
                case 58:
                    i = 114872177;
                    break;
                case 59:
                    i = -2064773316;
                    break;
                case 60:
                    i = -1051772286;
                    break;
                case 61:
                    i = -2082531808;
                    break;
                case 62:
                    i = 2128404910;
                    break;
                case 63:
                    i = -337114584;
                    break;
                case 64:
                    i = -1158557187;
                    break;
                case 65:
                    i = 765240187;
                    break;
                case 66:
                    i = -1740291278;
                    break;
                case 67:
                    i = 238307101;
                    break;
                case 68:
                    i = -2023244832;
                    break;
                case 69:
                    i = 917623525;
                    break;
                case 70:
                    i = -1305417970;
                    break;
                case 71:
                    i = 1973360458;
                    break;
                case 72:
                    i = 1907900134;
                    break;
                case 73:
                    i = 561177742;
                    break;
                case 74:
                    i = 1148414042;
                    break;
                case 75:
                    i = 1458488421;
                    break;
                case 76:
                    i = 317223891;
                    break;
                case 77:
                    i = -1333496920;
                    break;
                case 78:
                    i = 1953374847;
                    break;
                case 79:
                    i = 558170701;
                    break;
                case 80:
                    i = 970065389;
                    break;
                case 81:
                    i = 768211951;
                    break;
                case 82:
                    i = -1155919071;
                    break;
                case 83:
                    i = 1823392034;
                    break;
                case 84:
                    i = 1060268335;
                    break;
                case 85:
                    i = -1558422896;
                    break;
                case 86:
                    i = 1527562039;
                    break;
                case 87:
                    i = -1149229341;
                    break;
                case 88:
                    i = 1849101203;
                    break;
                case 89:
                    i = 438676806;
                    break;
                case 90:
                    i = -686572925;
                    break;
                case 91:
                    i = -139286106;
                    break;
                case 92:
                    i = 85858242;
                    break;
                case 93:
                    i = 649212077;
                    break;
                case 94:
                    i = -811096739;
                    break;
                case 95:
                    i = -464019768;
                    break;
                case 96:
                    i = -959782204;
                    break;
                case 97:
                    i = -241432678;
                    break;
                case 98:
                    i = -1875856056;
                    break;
                case 99:
                    i = -1282296482;
                    break;
                case 100:
                    i = 1353192114;
                    break;
                case 101:
                    i = -1670246667;
                    break;
                case 102:
                    i = 1646532732;
                    break;
                case 103:
                    i = 665593514;
                    break;
                case 104:
                    i = 119608711;
                    break;
                case 105:
                    i = 1968707423;
                    break;
                case 106:
                    i = 1151519238;
                    break;
                case 107:
                    i = -1307666158;
                    break;
                case 108:
                    i = -1046512529;
                    break;
                case 109:
                    i = 27344999;
                    break;
                case 110:
                    i = -1867009719;
                    break;
                case 111:
                    i = -1053225390;
                    break;
                case 112:
                    i = -1265613799;
                    break;
                case 113:
                    i = 982201628;
                    break;
                case 114:
                    i = 366743677;
                    break;
                case 115:
                    i = 1071856977;
                    break;
                case 116:
                    i = -406830748;
                    break;
                case 117:
                    i = 1821087903;
                    break;
                case 118:
                    i = 1699129259;
                    break;
                case 119:
                    i = 1326400310;
                    break;
                case 120:
                    i = -1063384321;
                    break;
                case 121:
                    i = 1561254795;
                    break;
                case 122:
                    i = -168093488;
                    break;
                case 123:
                    i = -1416131001;
                    break;
                case 124:
                    i = 1843606521;
                    break;
                case 125:
                    i = -1365619805;
                    break;
                case 126:
                    i = -53190710;
                    break;
                case 127:
                    i = 1639735784;
                    break;
                case 128:
                    i = -334644370;
                    break;
                case 129:
                    i = -700903360;
                    break;
                case 130:
                    i = -870420614;
                    break;
                case 131:
                    i = 1588943126;
                    break;
                case 132:
                    i = -1288838146;
                    break;
                case 133:
                    i = 1630954850;
                    break;
                case 134:
                    i = 721442635;
                    break;
                case 135:
                    i = -846211243;
                    break;
                case 136:
                    i = 639364185;
                    break;
                case 137:
                    i = 900029014;
                    break;
                case 138:
                    i = -952538008;
                    break;
                case 139:
                    i = -1309985335;
                    break;
                case 140:
                    i = -2073273551;
                    break;
                case 141:
                    i = -178731356;
                    break;
                case 142:
                    i = -255238209;
                    break;
                case 143:
                    i = -592437908;
                    break;
                case 144:
                    i = 1387319785;
                    break;
                case 145:
                    i = -1342943209;
                    break;
                case 146:
                    i = -1874571817;
                    break;
                case 147:
                    i = -1527741901;
                    break;
                case 148:
                    i = 50239893;
                    break;
                case 149:
                    i = -1209420432;
                    break;
                case 150:
                    i = 1796282661;
                    break;
                case 151:
                    i = 99743887;
                    break;
                case 152:
                    i = -1315740168;
                    break;
                case 153:
                    i = 902015496;
                    break;
                case 154:
                    i = -1914591191;
                    break;
                case 155:
                    i = 725383404;
                    break;
                case 156:
                    i = 1241770994;
                    break;
                case 157:
                    i = 525467824;
                    break;
                case 158:
                    i = 848942164;
                    break;
                case 159:
                    i = -1734095243;
                    break;
                case 160:
                    i = -1746443494;
                    break;
                case 161:
                    i = -1956581743;
                    break;
                case 162:
                    i = -724359257;
                    break;
                case 163:
                    i = 249707469;
                    break;
                case 164:
                    i = 229509257;
                    break;
                case 165:
                    i = 551528999;
                    break;
                case 166:
                    i = -461852403;
                    break;
                case 167:
                    i = -507573901;
                    break;
                case 168:
                    i = 1283462704;
                    break;
                case 169:
                    i = 670607510;
                    break;
                case 170:
                    i = -1311270985;
                    break;
                case 171:
                    i = -2094787787;
                    break;
                case 172:
                    i = 1139149046;
                    break;
                case 173:
                    i = -1092603633;
                    break;
                case 174:
                    i = -1355408504;
                    break;
                case 175:
                    i = -1422815123;
                    break;
                case 176:
                    i = -1630409354;
                    break;
                case 177:
                    i = -112971583;
                    break;
                case 178:
                    i = -221492934;
                    break;
                case 179:
                    i = 1620024611;
                    break;
                case 180:
                    i = -525523395;
                    break;
                case 181:
                    i = 2056411293;
                    break;
                case 182:
                    i = 1310100175;
                    break;
                case 183:
                    i = -1708046592;
                    break;
                case 184:
                    i = 1066199358;
                    break;
                case 185:
                    i = 116918073;
                    break;
                case 186:
                    i = 908836126;
                    break;
                case 187:
                    i = -1397415305;
                    break;
                case 188:
                    i = -740077420;
                    break;
                case 189:
                    i = -682521223;
                    break;
                case 190:
                    i = -783966335;
                    break;
                case 191:
                    i = -573855862;
                    break;
                case 192:
                    i = -114697993;
                    break;
                case 193:
                    i = 1467267787;
                    break;
                case 194:
                    i = -1857838161;
                    break;
                case 195:
                    i = 2144070160;
                    break;
                case 196:
                    i = -1050833183;
                    break;
                case 197:
                    i = -1499671277;
                    break;
                case 198:
                    i = -287472400;
                    break;
                case 199:
                    i = -752656673;
                    break;
                case 200:
                    i = -1510712062;
                    break;
                case 201:
                    i = 1702649997;
                    break;
                case 202:
                    i = -826530031;
                    break;
                case 203:
                    i = -1831489125;
                    break;
                case 204:
                    i = 1601580796;
                    break;
                case 205:
                    i = 1725649334;
                    break;
                case 206:
                    i = 1577363523;
                    break;
                case 207:
                    i = -1056044556;
                    break;
                case 208:
                    i = 677105109;
                    break;
                case 209:
                    i = -319906114;
                    break;
                case 210:
                    i = 1615500292;
                    break;
                case 211:
                    i = -1055711813;
                    break;
                case 212:
                    i = 58773044;
                    break;
                case 213:
                    i = -1728034491;
                    break;
                case 214:
                    i = -358890664;
                    break;
                case 215:
                    i = -1862011706;
                    break;
                case 216:
                    i = -1181427291;
                    break;
                case 217:
                    i = -758299771;
                    break;
                case 218:
                    i = -542556700;
                    break;
                case 219:
                    i = -1881453100;
                    break;
                case 220:
                    i = -1496569902;
                    break;
                case 221:
                    i = -1821322202;
                    break;
                case 222:
                    i = -2060047202;
                    break;
                case 223:
                    i = 2006184547;
                    break;
                case 224:
                    i = -1714026728;
                    break;
                case 225:
                    i = 1930128835;
                    break;
                case 226:
                    i = -1540440300;
                    break;
                case 227:
                    i = 1613265115;
                    break;
                case 228:
                    i = -1709459508;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 46989534;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1873379006;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -758301284;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1934033430;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1393998260;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -2086760463;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1164678040;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 818097476;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -75589289;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 287939896;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 558985217;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1819632471;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -1663154243;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1309464295;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1653009050;
                    break;
                case 244:
                    i = -405950971;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 959411817;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 926539404;
                    break;
                case 247:
                    i = -654276767;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 110357769;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 290723034;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -168844109;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1839251346;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -254088466;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -343319301;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -472597287;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 275838934;
                    break;
                default:
                    i = -2052729435;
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
            f145a = objArr;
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

    private static Object lq(char c) {
        return ((Object[]) f145a)[c];
    }
}
