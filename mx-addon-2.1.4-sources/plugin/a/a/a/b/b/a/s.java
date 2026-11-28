package a.a.a.b.b.a;

import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_243;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/s.class */
public class s extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f155a;

    private boolean gP(String str) {
        return str.matches((String) a((char) (-1639579648)));
    }

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        return new String[]{(String) a((char) 1196032001)};
    }

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        double dMethod_23317;
        double dMethod_23318;
        double dMethod_23321;
        if (parameters.length != 3) {
            EE();
            return;
        }
        if (gP(parameters[0])) {
            dMethod_23317 = Double.parseDouble(parameters[0]);
        } else if (!parameters[0].startsWith((String) a((char) 176553986))) {
            EE();
            return;
        } else if (gP(parameters[0].replace((String) a((char) 833093634), (String) a((char) (-231473149))))) {
            dMethod_23317 = Bh.field_1724.method_23317() + Double.parseDouble(parameters[0].replace((String) a((char) (-1811480574)), (String) a((char) 1128792067)));
        } else {
            if (!parameters[0].replace((String) a((char) (-853016574)), (String) a((char) (-361562109))).isEmpty()) {
                EE();
                return;
            }
            dMethod_23317 = Bh.field_1724.method_23317();
        }
        if (gP(parameters[1])) {
            dMethod_23318 = Double.parseDouble(parameters[1]);
        } else if (!parameters[1].startsWith((String) a((char) (-577372158)))) {
            EE();
            return;
        } else if (gP(parameters[1].replace((String) a((char) 426442754), (String) a((char) 1765605379)))) {
            dMethod_23318 = Bh.field_1724.method_23318() + Double.parseDouble(parameters[1].replace((String) a((char) 735838210), (String) a((char) (-1176961021))));
        } else {
            if (!parameters[1].replace((String) a((char) 490668034), (String) a((char) (-1544159229))).isEmpty()) {
                EE();
                return;
            }
            dMethod_23318 = Bh.field_1724.method_23318();
        }
        if (gP(parameters[2])) {
            dMethod_23321 = Double.parseDouble(parameters[2]);
        } else if (!parameters[2].startsWith((String) a((char) 517931010))) {
            EE();
            return;
        } else if (gP(parameters[2].replace((String) a((char) 304414722), (String) a((char) (-477102077))))) {
            dMethod_23321 = Bh.field_1724.method_23321() + Double.parseDouble(parameters[2].replace((String) a((char) (-905904126)), (String) a((char) (-1652228093))));
        } else {
            if (!parameters[2].replace((String) a((char) (-1075052542)), (String) a((char) (-57933821))).isEmpty()) {
                EE();
                return;
            }
            dMethod_23321 = Bh.field_1724.method_23321();
        }
        float[] fArrCF = a.a.a.c.a.x.CF(new class_243(dMethod_23317, dMethod_23318, dMethod_23321));
        Bh.field_1724.method_36456(fArrCF[0]);
        Bh.field_1724.method_36457(fArrCF[1]);
        DecimalFormat decimalFormat = new DecimalFormat((String) a((char) 1627455492));
        EF("§fAim to §eX:" + decimalFormat.format(dMethod_23317) + " Y:" + decimalFormat.format(dMethod_23318) + " Z:" + decimalFormat.format(dMethod_23321));
    }

    public s() {
        super((String) a((char) (-825229307)), (String) a((char) 2030567430));
    }

    static {
        int i;
        byte[] bytes = "&ÒÕìË÷sJLjùÂ| \u009e\u009f]\u009bÖÎ\u008fÎ½-\u0017\u008eÇêÁfÈC\u001e\u0093úí0\u009d6S²\u0004´ÖvoyÍÔP\u009d\u0087\u0017'k\u0010òÈ\bôY*Ä\u0086©Q\u0087Aq¨ÐµaÌÞ²í>\u0095d".getBytes("ISO_8859_1");
        byte[] bytes2 = "cöV\u0004µúÂ^".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -211250228;
                    break;
                case 1:
                    i = -842396226;
                    break;
                case 2:
                    i = 1749727293;
                    break;
                case 3:
                    i = 686360318;
                    break;
                case 4:
                    i = -84569158;
                    break;
                case 5:
                    i = 751083987;
                    break;
                case 6:
                    i = -1240027920;
                    break;
                case 7:
                    i = 1687652212;
                    break;
                case 8:
                    i = -1135104204;
                    break;
                case 9:
                    i = -1587572480;
                    break;
                case 10:
                    i = 1968038340;
                    break;
                case 11:
                    i = 1436126374;
                    break;
                case 12:
                    i = 2138341766;
                    break;
                case 13:
                    i = 1749139751;
                    break;
                case 14:
                    i = -1610005715;
                    break;
                case 15:
                    i = 674821266;
                    break;
                case 16:
                    i = -1291440867;
                    break;
                case 17:
                    i = -374329805;
                    break;
                case 18:
                    i = -1703747907;
                    break;
                case 19:
                    i = 532313635;
                    break;
                case 20:
                    i = 438220466;
                    break;
                case 21:
                    i = 926488903;
                    break;
                case 22:
                    i = 2120843078;
                    break;
                case 23:
                    i = 447625775;
                    break;
                case 24:
                    i = -2106836463;
                    break;
                case 25:
                    i = -1676541669;
                    break;
                case 26:
                    i = 2137035895;
                    break;
                case 27:
                    i = -692430677;
                    break;
                case 28:
                    i = -52728070;
                    break;
                case 29:
                    i = 1369255909;
                    break;
                case 30:
                    i = 1833670612;
                    break;
                case 31:
                    i = 745251546;
                    break;
                case 32:
                    i = -29955780;
                    break;
                case 33:
                    i = -2053906339;
                    break;
                case 34:
                    i = -1234707455;
                    break;
                case 35:
                    i = 1299933627;
                    break;
                case 36:
                    i = 1882657237;
                    break;
                case 37:
                    i = -878820759;
                    break;
                case 38:
                    i = 1705941887;
                    break;
                case 39:
                    i = -172028706;
                    break;
                case 40:
                    i = -1369452968;
                    break;
                case 41:
                    i = 284350634;
                    break;
                case 42:
                    i = 1508146960;
                    break;
                case 43:
                    i = 1390448751;
                    break;
                case 44:
                    i = 440809557;
                    break;
                case 45:
                    i = 975898064;
                    break;
                case 46:
                    i = -1629807203;
                    break;
                case 47:
                    i = 1733134531;
                    break;
                case 48:
                    i = 1638528279;
                    break;
                case 49:
                    i = -1038961650;
                    break;
                case 50:
                    i = 1925976421;
                    break;
                case 51:
                    i = -1145304861;
                    break;
                case 52:
                    i = -1821178701;
                    break;
                case 53:
                    i = 1209367095;
                    break;
                case 54:
                    i = 201109713;
                    break;
                case 55:
                    i = 377192181;
                    break;
                case 56:
                    i = -1604446658;
                    break;
                case 57:
                    i = -833905220;
                    break;
                case 58:
                    i = -766211065;
                    break;
                case 59:
                    i = -1832808435;
                    break;
                case 60:
                    i = 506381188;
                    break;
                case 61:
                    i = 105764134;
                    break;
                case 62:
                    i = 343944722;
                    break;
                case 63:
                    i = 578906998;
                    break;
                case 64:
                    i = -371184607;
                    break;
                case 65:
                    i = 287229466;
                    break;
                case 66:
                    i = -1680029464;
                    break;
                case 67:
                    i = 895363140;
                    break;
                case 68:
                    i = 1002564273;
                    break;
                case 69:
                    i = 1575318118;
                    break;
                case 70:
                    i = 755028793;
                    break;
                case 71:
                    i = -986766774;
                    break;
                case 72:
                    i = -1594339412;
                    break;
                case 73:
                    i = 1025780655;
                    break;
                case 74:
                    i = 2004924981;
                    break;
                case 75:
                    i = 1586980688;
                    break;
                case 76:
                    i = 632576220;
                    break;
                case 77:
                    i = 1858851801;
                    break;
                case 78:
                    i = 634268065;
                    break;
                case 79:
                    i = 1084205791;
                    break;
                case 80:
                    i = 1810424522;
                    break;
                case 81:
                    i = -1857857586;
                    break;
                case 82:
                    i = 1224968393;
                    break;
                case 83:
                    i = 1666471917;
                    break;
                case 84:
                    i = -393744584;
                    break;
                case 85:
                    i = 1383579636;
                    break;
                case 86:
                    i = -615201904;
                    break;
                case 87:
                    i = 23045707;
                    break;
                case 88:
                    i = -1767106976;
                    break;
                case 89:
                    i = -1970714419;
                    break;
                case 90:
                    i = 1375300464;
                    break;
                case 91:
                    i = 766633817;
                    break;
                case 92:
                    i = -104892624;
                    break;
                case 93:
                    i = -1376887711;
                    break;
                case 94:
                    i = 1945355672;
                    break;
                case 95:
                    i = 2059946985;
                    break;
                case 96:
                    i = -1225608384;
                    break;
                case 97:
                    i = 53302786;
                    break;
                case 98:
                    i = -648322595;
                    break;
                case 99:
                    i = -683348816;
                    break;
                case 100:
                    i = -1469326937;
                    break;
                case 101:
                    i = -1160090861;
                    break;
                case 102:
                    i = 2114535926;
                    break;
                case 103:
                    i = 2039540066;
                    break;
                case 104:
                    i = 1790851861;
                    break;
                case 105:
                    i = -275303798;
                    break;
                case 106:
                    i = -839994495;
                    break;
                case 107:
                    i = 476820404;
                    break;
                case 108:
                    i = -1262902586;
                    break;
                case 109:
                    i = -207255072;
                    break;
                case 110:
                    i = 272588892;
                    break;
                case 111:
                    i = 1725498908;
                    break;
                case 112:
                    i = -1951378173;
                    break;
                case 113:
                    i = 1920463210;
                    break;
                case 114:
                    i = 1546273089;
                    break;
                case 115:
                    i = 1158749270;
                    break;
                case 116:
                    i = -1338450703;
                    break;
                case 117:
                    i = 1522894112;
                    break;
                case 118:
                    i = -2057019855;
                    break;
                case 119:
                    i = 1009583505;
                    break;
                case 120:
                    i = -1704358392;
                    break;
                case 121:
                    i = 1363684743;
                    break;
                case 122:
                    i = 461613765;
                    break;
                case 123:
                    i = -1987882808;
                    break;
                case 124:
                    i = -2049362947;
                    break;
                case 125:
                    i = 1773126351;
                    break;
                case 126:
                    i = -1940434449;
                    break;
                case 127:
                    i = -1220059893;
                    break;
                case 128:
                    i = 1989240326;
                    break;
                case 129:
                    i = -356701811;
                    break;
                case 130:
                    i = 1246641684;
                    break;
                case 131:
                    i = 1816134221;
                    break;
                case 132:
                    i = -1378587540;
                    break;
                case 133:
                    i = 270839461;
                    break;
                case 134:
                    i = 198428715;
                    break;
                case 135:
                    i = -1299159623;
                    break;
                case 136:
                    i = -1318997892;
                    break;
                case 137:
                    i = -1324935068;
                    break;
                case 138:
                    i = -1969898241;
                    break;
                case 139:
                    i = -69715838;
                    break;
                case 140:
                    i = 520170104;
                    break;
                case 141:
                    i = -792377537;
                    break;
                case 142:
                    i = -920243372;
                    break;
                case 143:
                    i = 1704896759;
                    break;
                case 144:
                    i = -372293695;
                    break;
                case 145:
                    i = -773169531;
                    break;
                case 146:
                    i = -1247876209;
                    break;
                case 147:
                    i = 1917695446;
                    break;
                case 148:
                    i = 71829022;
                    break;
                case 149:
                    i = -198922974;
                    break;
                case 150:
                    i = -669835527;
                    break;
                case 151:
                    i = -1220947599;
                    break;
                case 152:
                    i = -1431706134;
                    break;
                case 153:
                    i = 654702729;
                    break;
                case 154:
                    i = -1493698330;
                    break;
                case 155:
                    i = 831251648;
                    break;
                case 156:
                    i = -1707804591;
                    break;
                case 157:
                    i = -3683860;
                    break;
                case 158:
                    i = -1719977062;
                    break;
                case 159:
                    i = -1197333569;
                    break;
                case 160:
                    i = 877511387;
                    break;
                case 161:
                    i = -1059528610;
                    break;
                case 162:
                    i = 1396877385;
                    break;
                case 163:
                    i = -1361160105;
                    break;
                case 164:
                    i = 1574897785;
                    break;
                case 165:
                    i = 449117852;
                    break;
                case 166:
                    i = 1971731722;
                    break;
                case 167:
                    i = -669089994;
                    break;
                case 168:
                    i = 1958732192;
                    break;
                case 169:
                    i = 1599638967;
                    break;
                case 170:
                    i = 438460275;
                    break;
                case 171:
                    i = 2038882451;
                    break;
                case 172:
                    i = -476030917;
                    break;
                case 173:
                    i = -839519976;
                    break;
                case 174:
                    i = -1923185880;
                    break;
                case 175:
                    i = 1460863598;
                    break;
                case 176:
                    i = 844114217;
                    break;
                case 177:
                    i = -215318622;
                    break;
                case 178:
                    i = 100134551;
                    break;
                case 179:
                    i = 718611756;
                    break;
                case 180:
                    i = 1096317682;
                    break;
                case 181:
                    i = -1712496968;
                    break;
                case 182:
                    i = 1472696908;
                    break;
                case 183:
                    i = 371336570;
                    break;
                case 184:
                    i = 370841998;
                    break;
                case 185:
                    i = -757932984;
                    break;
                case 186:
                    i = -1756022837;
                    break;
                case 187:
                    i = -1201545988;
                    break;
                case 188:
                    i = -181201140;
                    break;
                case 189:
                    i = 824375107;
                    break;
                case 190:
                    i = 2065260428;
                    break;
                case 191:
                    i = -669352344;
                    break;
                case 192:
                    i = -721299331;
                    break;
                case 193:
                    i = -1486218158;
                    break;
                case 194:
                    i = -850222605;
                    break;
                case 195:
                    i = 1397719982;
                    break;
                case 196:
                    i = -1758665502;
                    break;
                case 197:
                    i = -1056480915;
                    break;
                case 198:
                    i = 1047161243;
                    break;
                case 199:
                    i = -1296890797;
                    break;
                case 200:
                    i = 788337499;
                    break;
                case 201:
                    i = 883672351;
                    break;
                case 202:
                    i = 1462786094;
                    break;
                case 203:
                    i = -1179469625;
                    break;
                case 204:
                    i = 1892739481;
                    break;
                case 205:
                    i = -1728958621;
                    break;
                case 206:
                    i = -1695373432;
                    break;
                case 207:
                    i = -2108167900;
                    break;
                case 208:
                    i = -573363036;
                    break;
                case 209:
                    i = 141572118;
                    break;
                case 210:
                    i = 1055744414;
                    break;
                case 211:
                    i = -1585180053;
                    break;
                case 212:
                    i = 1273501994;
                    break;
                case 213:
                    i = -1441005586;
                    break;
                case 214:
                    i = 1307655839;
                    break;
                case 215:
                    i = -594935895;
                    break;
                case 216:
                    i = -711116590;
                    break;
                case 217:
                    i = -840724505;
                    break;
                case 218:
                    i = -406946335;
                    break;
                case 219:
                    i = -1363306524;
                    break;
                case 220:
                    i = 1712666181;
                    break;
                case 221:
                    i = -803825585;
                    break;
                case 222:
                    i = 1251937842;
                    break;
                case 223:
                    i = 714258213;
                    break;
                case 224:
                    i = 1789545687;
                    break;
                case 225:
                    i = 2030798262;
                    break;
                case 226:
                    i = -292627752;
                    break;
                case 227:
                    i = 948288578;
                    break;
                case 228:
                    i = 2090273685;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -1921703000;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1829238001;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1284416871;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 161390723;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = -1083279166;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 1442092683;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -74846082;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 1353379081;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -325685755;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -848991340;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1662031766;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 803731637;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1525511035;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 1782780441;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -1175796352;
                    break;
                case 244:
                    i = -632710995;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -2134688021;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -460154278;
                    break;
                case 247:
                    i = 601834232;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 1004627534;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1680034143;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -173730653;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -1285842318;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1674030987;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 403880250;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -1644753413;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 1821342212;
                    break;
                default:
                    i = 2101369020;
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
            Object[] objArr = new Object[7];
            f155a = objArr;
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

    private static Object a(char c) {
        return ((Object[]) f155a)[c];
    }
}
