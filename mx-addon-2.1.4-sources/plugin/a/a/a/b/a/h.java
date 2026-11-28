package a.a.a.b.a;

import a.a.a.b.a.a.b.B;
import a.a.a.c.a.C;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.AbstractC0198c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/h.class */
public abstract class h {
    public static final h eN;
    private static final /* synthetic */ h[] eO;
    public static final h eM;
    public static final h eF;
    public static final h eL;
    public static final h eG;
    public static final h eH;
    public static final h eI;
    public static final h eK;
    public static final h eJ;
    static Object eP;

    static {
        int i;
        byte[] bytes = "\u0019ä\r\u009d~>\u0014llØt\u0015í#ñ\u0097Ãá\u008a\u008fþ\u0012O\u001aôb÷³chæÅ\u008593Ä¢÷Co\u0011\u0016\u0011ø\u009e.öÇ¥4&P¬\u0096xZc¤j¢\u009bÆ\u000bõã\u0096\u0098MÀ9©uº®s\u00173\u0080\"\u0096ü\"t]±\u000eî¹P#uîÎ\u008a{¶¨ö×\fXvÑ\u0017".getBytes("ISO_8859_1");
        byte[] bytes2 = "ðûALö\u0012fY".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1508262050;
                    break;
                case 1:
                    i = -1239201648;
                    break;
                case 2:
                    i = -1358968062;
                    break;
                case 3:
                    i = 1114112180;
                    break;
                case 4:
                    i = 1056881793;
                    break;
                case 5:
                    i = 711432488;
                    break;
                case 6:
                    i = 705048808;
                    break;
                case 7:
                    i = -1900143875;
                    break;
                case 8:
                    i = -184188654;
                    break;
                case 9:
                    i = 969977873;
                    break;
                case 10:
                    i = 1208334052;
                    break;
                case 11:
                    i = -873769154;
                    break;
                case 12:
                    i = -901384131;
                    break;
                case 13:
                    i = -276718991;
                    break;
                case 14:
                    i = -897761828;
                    break;
                case 15:
                    i = 1993719764;
                    break;
                case 16:
                    i = -640527732;
                    break;
                case 17:
                    i = -1522797396;
                    break;
                case 18:
                    i = -166548426;
                    break;
                case 19:
                    i = 368762956;
                    break;
                case 20:
                    i = -2122797821;
                    break;
                case 21:
                    i = -53953601;
                    break;
                case 22:
                    i = -852545153;
                    break;
                case 23:
                    i = 892833116;
                    break;
                case 24:
                    i = 134765159;
                    break;
                case 25:
                    i = 370267063;
                    break;
                case 26:
                    i = 343722544;
                    break;
                case 27:
                    i = 617298309;
                    break;
                case 28:
                    i = 1973852909;
                    break;
                case 29:
                    i = -465451136;
                    break;
                case 30:
                    i = -760407859;
                    break;
                case 31:
                    i = 678987558;
                    break;
                case 32:
                    i = -234584832;
                    break;
                case 33:
                    i = -612065095;
                    break;
                case 34:
                    i = 1559083562;
                    break;
                case 35:
                    i = 1133255324;
                    break;
                case 36:
                    i = 893251100;
                    break;
                case 37:
                    i = -1352800447;
                    break;
                case 38:
                    i = -51462812;
                    break;
                case 39:
                    i = 497930604;
                    break;
                case 40:
                    i = -1035765799;
                    break;
                case 41:
                    i = 1546986579;
                    break;
                case 42:
                    i = -2002527244;
                    break;
                case 43:
                    i = -638591991;
                    break;
                case 44:
                    i = 724580202;
                    break;
                case 45:
                    i = -1359254454;
                    break;
                case 46:
                    i = -1758357693;
                    break;
                case 47:
                    i = 416442550;
                    break;
                case 48:
                    i = -1693612043;
                    break;
                case 49:
                    i = 820107380;
                    break;
                case 50:
                    i = 1443066611;
                    break;
                case 51:
                    i = -1507208165;
                    break;
                case 52:
                    i = 1133375774;
                    break;
                case 53:
                    i = 608301522;
                    break;
                case 54:
                    i = -585579248;
                    break;
                case 55:
                    i = -1606377950;
                    break;
                case 56:
                    i = 846352915;
                    break;
                case 57:
                    i = -933860390;
                    break;
                case 58:
                    i = -2039876286;
                    break;
                case 59:
                    i = -982679467;
                    break;
                case 60:
                    i = -136668008;
                    break;
                case 61:
                    i = -1535916878;
                    break;
                case 62:
                    i = -2111824837;
                    break;
                case 63:
                    i = 1273590481;
                    break;
                case 64:
                    i = -1896489487;
                    break;
                case 65:
                    i = 1045796317;
                    break;
                case 66:
                    i = 880105431;
                    break;
                case 67:
                    i = 1815642507;
                    break;
                case 68:
                    i = 731604735;
                    break;
                case 69:
                    i = -2096190428;
                    break;
                case 70:
                    i = -357284920;
                    break;
                case 71:
                    i = 70496543;
                    break;
                case 72:
                    i = 328287136;
                    break;
                case 73:
                    i = -864598826;
                    break;
                case 74:
                    i = -147753811;
                    break;
                case 75:
                    i = 1324442072;
                    break;
                case 76:
                    i = 266493985;
                    break;
                case 77:
                    i = -556404366;
                    break;
                case 78:
                    i = 545381749;
                    break;
                case 79:
                    i = 799859482;
                    break;
                case 80:
                    i = 2078865648;
                    break;
                case 81:
                    i = 1630866583;
                    break;
                case 82:
                    i = -1562542212;
                    break;
                case 83:
                    i = -2103102307;
                    break;
                case 84:
                    i = -1697101271;
                    break;
                case 85:
                    i = 664780399;
                    break;
                case 86:
                    i = 1808648629;
                    break;
                case 87:
                    i = 167122955;
                    break;
                case 88:
                    i = -472213690;
                    break;
                case 89:
                    i = 1990128188;
                    break;
                case 90:
                    i = 473664945;
                    break;
                case 91:
                    i = 216924152;
                    break;
                case 92:
                    i = -24712178;
                    break;
                case 93:
                    i = 335531801;
                    break;
                case 94:
                    i = 602434851;
                    break;
                case 95:
                    i = -2120847041;
                    break;
                case 96:
                    i = 2009351395;
                    break;
                case 97:
                    i = 930251241;
                    break;
                case 98:
                    i = -1617156967;
                    break;
                case 99:
                    i = 1900802309;
                    break;
                case 100:
                    i = -261752208;
                    break;
                case 101:
                    i = 120155840;
                    break;
                case 102:
                    i = -1190260063;
                    break;
                case 103:
                    i = 1167951790;
                    break;
                case 104:
                    i = -181953335;
                    break;
                case 105:
                    i = 1586376428;
                    break;
                case 106:
                    i = 286778202;
                    break;
                case 107:
                    i = 1232826772;
                    break;
                case 108:
                    i = -2123590964;
                    break;
                case 109:
                    i = -660421577;
                    break;
                case 110:
                    i = 843468881;
                    break;
                case 111:
                    i = 524262949;
                    break;
                case 112:
                    i = -1249233321;
                    break;
                case 113:
                    i = 33231774;
                    break;
                case 114:
                    i = 1739142488;
                    break;
                case 115:
                    i = 1569847204;
                    break;
                case 116:
                    i = -1129758298;
                    break;
                case 117:
                    i = -928811609;
                    break;
                case 118:
                    i = 1511296845;
                    break;
                case 119:
                    i = 1322624022;
                    break;
                case 120:
                    i = -1749699828;
                    break;
                case 121:
                    i = -1475939515;
                    break;
                case 122:
                    i = 152573550;
                    break;
                case 123:
                    i = -1075071182;
                    break;
                case 124:
                    i = 1084398507;
                    break;
                case 125:
                    i = 758681596;
                    break;
                case 126:
                    i = -1660187789;
                    break;
                case 127:
                    i = 1726678799;
                    break;
                case 128:
                    i = -1111925196;
                    break;
                case 129:
                    i = -1708617696;
                    break;
                case 130:
                    i = -118888837;
                    break;
                case 131:
                    i = 674502925;
                    break;
                case 132:
                    i = -1912445436;
                    break;
                case 133:
                    i = 227003339;
                    break;
                case 134:
                    i = 764803709;
                    break;
                case 135:
                    i = 188962682;
                    break;
                case 136:
                    i = -1068540536;
                    break;
                case 137:
                    i = 1722307786;
                    break;
                case 138:
                    i = 281497623;
                    break;
                case 139:
                    i = 672335669;
                    break;
                case 140:
                    i = -733130050;
                    break;
                case 141:
                    i = 1909201089;
                    break;
                case 142:
                    i = 1485189886;
                    break;
                case 143:
                    i = 218215946;
                    break;
                case 144:
                    i = -1433963379;
                    break;
                case 145:
                    i = -414759723;
                    break;
                case 146:
                    i = 352992647;
                    break;
                case 147:
                    i = -615971097;
                    break;
                case 148:
                    i = -1683406417;
                    break;
                case 149:
                    i = -1478132899;
                    break;
                case 150:
                    i = 373221471;
                    break;
                case 151:
                    i = -1738793585;
                    break;
                case 152:
                    i = -891727418;
                    break;
                case 153:
                    i = -262256633;
                    break;
                case 154:
                    i = 1550178657;
                    break;
                case 155:
                    i = 1682186059;
                    break;
                case 156:
                    i = -923525473;
                    break;
                case 157:
                    i = 496386299;
                    break;
                case 158:
                    i = -863568928;
                    break;
                case 159:
                    i = -1954255262;
                    break;
                case 160:
                    i = 687894379;
                    break;
                case 161:
                    i = 19907908;
                    break;
                case 162:
                    i = -304437681;
                    break;
                case 163:
                    i = -579363242;
                    break;
                case 164:
                    i = 531449720;
                    break;
                case 165:
                    i = -1161334138;
                    break;
                case 166:
                    i = -447065511;
                    break;
                case 167:
                    i = -1716431336;
                    break;
                case 168:
                    i = 977503582;
                    break;
                case 169:
                    i = -345670304;
                    break;
                case 170:
                    i = 1818797182;
                    break;
                case 171:
                    i = 1728091476;
                    break;
                case 172:
                    i = -1821145297;
                    break;
                case 173:
                    i = -680611442;
                    break;
                case 174:
                    i = 1464453633;
                    break;
                case 175:
                    i = -1871642717;
                    break;
                case 176:
                    i = 1074367426;
                    break;
                case 177:
                    i = 1827981928;
                    break;
                case 178:
                    i = -466517682;
                    break;
                case 179:
                    i = -1621016902;
                    break;
                case 180:
                    i = 1897503862;
                    break;
                case 181:
                    i = 32459566;
                    break;
                case 182:
                    i = 2084318484;
                    break;
                case 183:
                    i = -256928393;
                    break;
                case 184:
                    i = -1763818688;
                    break;
                case 185:
                    i = 618865546;
                    break;
                case 186:
                    i = -1862475298;
                    break;
                case 187:
                    i = 626860987;
                    break;
                case 188:
                    i = -1517072441;
                    break;
                case 189:
                    i = -871321686;
                    break;
                case 190:
                    i = -1683864131;
                    break;
                case 191:
                    i = 270242755;
                    break;
                case 192:
                    i = 508059933;
                    break;
                case 193:
                    i = 547681401;
                    break;
                case 194:
                    i = 38843035;
                    break;
                case 195:
                    i = -1203759393;
                    break;
                case 196:
                    i = 792535304;
                    break;
                case 197:
                    i = -1109121357;
                    break;
                case 198:
                    i = 1567618054;
                    break;
                case 199:
                    i = 584183601;
                    break;
                case 200:
                    i = -871155924;
                    break;
                case 201:
                    i = 2098250597;
                    break;
                case 202:
                    i = -1785754296;
                    break;
                case 203:
                    i = 723123842;
                    break;
                case 204:
                    i = 339770723;
                    break;
                case 205:
                    i = 1597237074;
                    break;
                case 206:
                    i = -211000663;
                    break;
                case 207:
                    i = -528743996;
                    break;
                case 208:
                    i = 1877865963;
                    break;
                case 209:
                    i = 991995192;
                    break;
                case 210:
                    i = 449786010;
                    break;
                case 211:
                    i = -1497795991;
                    break;
                case 212:
                    i = 253134375;
                    break;
                case 213:
                    i = 22377017;
                    break;
                case 214:
                    i = 648756099;
                    break;
                case 215:
                    i = -213299463;
                    break;
                case 216:
                    i = -1501397262;
                    break;
                case 217:
                    i = 1979451639;
                    break;
                case 218:
                    i = -1655111543;
                    break;
                case 219:
                    i = -1519443515;
                    break;
                case 220:
                    i = -2140443410;
                    break;
                case 221:
                    i = -1803992943;
                    break;
                case 222:
                    i = -1623132371;
                    break;
                case 223:
                    i = 40835279;
                    break;
                case 224:
                    i = -43662263;
                    break;
                case 225:
                    i = -1660696342;
                    break;
                case 226:
                    i = -1257858392;
                    break;
                case 227:
                    i = -1427894596;
                    break;
                case 228:
                    i = 467950032;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1557250119;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1400619725;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -182992902;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1401141862;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 836408708;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 2045542053;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = -108225387;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = 864674413;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -852776613;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = -1938928941;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -34867486;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1813457584;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -811358024;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 805617627;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1854039782;
                    break;
                case 244:
                    i = 2077825007;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 634491621;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -1326682347;
                    break;
                case 247:
                    i = 446677654;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 51059859;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = -302919690;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 80464353;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1003416496;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1598220338;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = -1210783174;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -902520533;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -164802158;
                    break;
                default:
                    i = 2029308242;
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
            eP = objArr;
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
        final String str = (String) aa((char) 1842610176);
        final int i14 = 0;
        eF = new h(str, i14) { // from class: a.a.a.b.a.c

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f130a;

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) a((char) (-497483776));
            }

            static {
                int i15;
                byte[] bytes3 = "Ê?\u009f\u00002zÿÀ+\u0091y<\t¸Þ\u0013\u008eþþ\t\u008bTÿáQf\u009a\u008b\t³]\u00ad\u0013\u0006\u008c\u000f7Æ\u0015g".getBytes("ISO_8859_1");
                byte[] bytes4 = "ó\u0087uN\u001b\u001d:D".getBytes("ISO_8859_1");
                int i16 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i16] & 255) {
                        case 0:
                            i15 = 1215751360;
                            break;
                        case 1:
                            i15 = 1754484662;
                            break;
                        case 2:
                            i15 = 784928271;
                            break;
                        case 3:
                            i15 = 1254123322;
                            break;
                        case 4:
                            i15 = 2008764369;
                            break;
                        case 5:
                            i15 = 2034555137;
                            break;
                        case 6:
                            i15 = -749077258;
                            break;
                        case 7:
                            i15 = -132010029;
                            break;
                        case 8:
                            i15 = 167549369;
                            break;
                        case 9:
                            i15 = 968368970;
                            break;
                        case 10:
                            i15 = 29917368;
                            break;
                        case 11:
                            i15 = 367437726;
                            break;
                        case 12:
                            i15 = -1394505030;
                            break;
                        case 13:
                            i15 = 103987359;
                            break;
                        case 14:
                            i15 = -1951402087;
                            break;
                        case 15:
                            i15 = 338874413;
                            break;
                        case 16:
                            i15 = -1082335197;
                            break;
                        case 17:
                            i15 = 1645355966;
                            break;
                        case 18:
                            i15 = 812979479;
                            break;
                        case 19:
                            i15 = -134554912;
                            break;
                        case 20:
                            i15 = 1045713976;
                            break;
                        case 21:
                            i15 = -1357002223;
                            break;
                        case 22:
                            i15 = -406993855;
                            break;
                        case 23:
                            i15 = -2051675646;
                            break;
                        case 24:
                            i15 = -286597622;
                            break;
                        case 25:
                            i15 = 1883341679;
                            break;
                        case 26:
                            i15 = 827700265;
                            break;
                        case 27:
                            i15 = -1458197775;
                            break;
                        case 28:
                            i15 = -1684529916;
                            break;
                        case 29:
                            i15 = -1870729955;
                            break;
                        case 30:
                            i15 = 1882594280;
                            break;
                        case 31:
                            i15 = 856913045;
                            break;
                        case 32:
                            i15 = 1487999202;
                            break;
                        case 33:
                            i15 = -1657738663;
                            break;
                        case 34:
                            i15 = 483092767;
                            break;
                        case 35:
                            i15 = -1848644285;
                            break;
                        case 36:
                            i15 = 363100615;
                            break;
                        case 37:
                            i15 = 1755170225;
                            break;
                        case 38:
                            i15 = -84151671;
                            break;
                        case 39:
                            i15 = -609885696;
                            break;
                        case 40:
                            i15 = 1508871517;
                            break;
                        case 41:
                            i15 = 76146304;
                            break;
                        case 42:
                            i15 = -1759585450;
                            break;
                        case 43:
                            i15 = -274186367;
                            break;
                        case 44:
                            i15 = 351660582;
                            break;
                        case 45:
                            i15 = 1833309991;
                            break;
                        case 46:
                            i15 = -1170031679;
                            break;
                        case 47:
                            i15 = 1154378839;
                            break;
                        case 48:
                            i15 = 319935191;
                            break;
                        case 49:
                            i15 = -506349582;
                            break;
                        case 50:
                            i15 = -1374171282;
                            break;
                        case 51:
                            i15 = 1972465525;
                            break;
                        case 52:
                            i15 = -1746913250;
                            break;
                        case 53:
                            i15 = -1504020646;
                            break;
                        case 54:
                            i15 = 1942596726;
                            break;
                        case 55:
                            i15 = -1964007753;
                            break;
                        case 56:
                            i15 = 270410928;
                            break;
                        case 57:
                            i15 = -2132254404;
                            break;
                        case 58:
                            i15 = 726712135;
                            break;
                        case 59:
                            i15 = 1458812977;
                            break;
                        case 60:
                            i15 = -358392696;
                            break;
                        case 61:
                            i15 = 1839090852;
                            break;
                        case 62:
                            i15 = 42213736;
                            break;
                        case 63:
                            i15 = -549995557;
                            break;
                        case 64:
                            i15 = -1168080299;
                            break;
                        case 65:
                            i15 = -303819851;
                            break;
                        case 66:
                            i15 = 280525817;
                            break;
                        case 67:
                            i15 = 1789577796;
                            break;
                        case 68:
                            i15 = 2030367958;
                            break;
                        case 69:
                            i15 = -1521412574;
                            break;
                        case 70:
                            i15 = 2101413250;
                            break;
                        case 71:
                            i15 = 1852108988;
                            break;
                        case 72:
                            i15 = 1834165772;
                            break;
                        case 73:
                            i15 = 897770048;
                            break;
                        case 74:
                            i15 = 1895030790;
                            break;
                        case 75:
                            i15 = 2060101343;
                            break;
                        case 76:
                            i15 = 259018876;
                            break;
                        case 77:
                            i15 = 276108306;
                            break;
                        case 78:
                            i15 = 1562595407;
                            break;
                        case 79:
                            i15 = -940747253;
                            break;
                        case 80:
                            i15 = -1561947294;
                            break;
                        case 81:
                            i15 = 883739258;
                            break;
                        case 82:
                            i15 = -1718510509;
                            break;
                        case 83:
                            i15 = -449492147;
                            break;
                        case 84:
                            i15 = -539032154;
                            break;
                        case 85:
                            i15 = -119853199;
                            break;
                        case 86:
                            i15 = -956460248;
                            break;
                        case 87:
                            i15 = -533412272;
                            break;
                        case 88:
                            i15 = 1300968786;
                            break;
                        case 89:
                            i15 = -1967126723;
                            break;
                        case 90:
                            i15 = -1857945153;
                            break;
                        case 91:
                            i15 = 1749756867;
                            break;
                        case 92:
                            i15 = 621550757;
                            break;
                        case 93:
                            i15 = -129091091;
                            break;
                        case 94:
                            i15 = -1427991654;
                            break;
                        case 95:
                            i15 = -1279625120;
                            break;
                        case 96:
                            i15 = 547263825;
                            break;
                        case 97:
                            i15 = 1067564798;
                            break;
                        case 98:
                            i15 = 1082453025;
                            break;
                        case 99:
                            i15 = 1447066308;
                            break;
                        case 100:
                            i15 = 1286850416;
                            break;
                        case 101:
                            i15 = 1266121940;
                            break;
                        case 102:
                            i15 = -981665522;
                            break;
                        case 103:
                            i15 = -1536657147;
                            break;
                        case 104:
                            i15 = 975051260;
                            break;
                        case 105:
                            i15 = 332196867;
                            break;
                        case 106:
                            i15 = 931117197;
                            break;
                        case 107:
                            i15 = 1893811940;
                            break;
                        case 108:
                            i15 = 669100245;
                            break;
                        case 109:
                            i15 = -1906928036;
                            break;
                        case 110:
                            i15 = -1358951667;
                            break;
                        case 111:
                            i15 = -445715267;
                            break;
                        case 112:
                            i15 = 1522618423;
                            break;
                        case 113:
                            i15 = 1037678328;
                            break;
                        case 114:
                            i15 = -403881093;
                            break;
                        case 115:
                            i15 = 1590584383;
                            break;
                        case 116:
                            i15 = -1097879592;
                            break;
                        case 117:
                            i15 = 593931495;
                            break;
                        case 118:
                            i15 = 197360865;
                            break;
                        case 119:
                            i15 = -1386931116;
                            break;
                        case 120:
                            i15 = -1679960080;
                            break;
                        case 121:
                            i15 = -1909000021;
                            break;
                        case 122:
                            i15 = 1448739374;
                            break;
                        case 123:
                            i15 = 41756559;
                            break;
                        case 124:
                            i15 = 169310777;
                            break;
                        case 125:
                            i15 = -808786300;
                            break;
                        case 126:
                            i15 = -1562622698;
                            break;
                        case 127:
                            i15 = 1898602904;
                            break;
                        case 128:
                            i15 = 1555482845;
                            break;
                        case 129:
                            i15 = -1894764520;
                            break;
                        case 130:
                            i15 = -1172429466;
                            break;
                        case 131:
                            i15 = -92016689;
                            break;
                        case 132:
                            i15 = 137910136;
                            break;
                        case 133:
                            i15 = 1209809809;
                            break;
                        case 134:
                            i15 = -1757113837;
                            break;
                        case 135:
                            i15 = 520147078;
                            break;
                        case 136:
                            i15 = -216416856;
                            break;
                        case 137:
                            i15 = 999928208;
                            break;
                        case 138:
                            i15 = 1070058927;
                            break;
                        case 139:
                            i15 = 972914058;
                            break;
                        case 140:
                            i15 = 1320404363;
                            break;
                        case 141:
                            i15 = -2102225372;
                            break;
                        case 142:
                            i15 = 1080345449;
                            break;
                        case 143:
                            i15 = 689683477;
                            break;
                        case 144:
                            i15 = -2056562404;
                            break;
                        case 145:
                            i15 = 1463627210;
                            break;
                        case 146:
                            i15 = 635916560;
                            break;
                        case 147:
                            i15 = -150133287;
                            break;
                        case 148:
                            i15 = -2050846477;
                            break;
                        case 149:
                            i15 = -1518125661;
                            break;
                        case 150:
                            i15 = 655323647;
                            break;
                        case 151:
                            i15 = 914099918;
                            break;
                        case 152:
                            i15 = 1451586507;
                            break;
                        case 153:
                            i15 = 1113623002;
                            break;
                        case 154:
                            i15 = -1200648347;
                            break;
                        case 155:
                            i15 = 617465176;
                            break;
                        case 156:
                            i15 = -169575762;
                            break;
                        case 157:
                            i15 = 1324258619;
                            break;
                        case 158:
                            i15 = 2084737459;
                            break;
                        case 159:
                            i15 = 2025087326;
                            break;
                        case 160:
                            i15 = -1240940980;
                            break;
                        case 161:
                            i15 = 1740703002;
                            break;
                        case 162:
                            i15 = 1125930235;
                            break;
                        case 163:
                            i15 = 1295355081;
                            break;
                        case 164:
                            i15 = -1546883000;
                            break;
                        case 165:
                            i15 = -904450518;
                            break;
                        case 166:
                            i15 = -146825568;
                            break;
                        case 167:
                            i15 = -97584074;
                            break;
                        case 168:
                            i15 = -1174139326;
                            break;
                        case 169:
                            i15 = 43823154;
                            break;
                        case 170:
                            i15 = -275722388;
                            break;
                        case 171:
                            i15 = -424108909;
                            break;
                        case 172:
                            i15 = 1265326439;
                            break;
                        case 173:
                            i15 = 2023498401;
                            break;
                        case 174:
                            i15 = 1758253964;
                            break;
                        case 175:
                            i15 = -1286632661;
                            break;
                        case 176:
                            i15 = -518838919;
                            break;
                        case 177:
                            i15 = 186921870;
                            break;
                        case 178:
                            i15 = -1474292127;
                            break;
                        case 179:
                            i15 = 817130997;
                            break;
                        case 180:
                            i15 = -379885954;
                            break;
                        case 181:
                            i15 = 1557185996;
                            break;
                        case 182:
                            i15 = 2041675316;
                            break;
                        case 183:
                            i15 = -669336717;
                            break;
                        case 184:
                            i15 = -1101588099;
                            break;
                        case 185:
                            i15 = -1947278555;
                            break;
                        case 186:
                            i15 = -2072921431;
                            break;
                        case 187:
                            i15 = 955125635;
                            break;
                        case 188:
                            i15 = 1747845614;
                            break;
                        case 189:
                            i15 = 952868813;
                            break;
                        case 190:
                            i15 = -88123731;
                            break;
                        case 191:
                            i15 = -1689414017;
                            break;
                        case 192:
                            i15 = -622182764;
                            break;
                        case 193:
                            i15 = -2140460336;
                            break;
                        case 194:
                            i15 = -109810656;
                            break;
                        case 195:
                            i15 = -340972567;
                            break;
                        case 196:
                            i15 = 1969111861;
                            break;
                        case 197:
                            i15 = 669434036;
                            break;
                        case 198:
                            i15 = -453318165;
                            break;
                        case 199:
                            i15 = -1760642973;
                            break;
                        case 200:
                            i15 = 179416300;
                            break;
                        case 201:
                            i15 = -1585103765;
                            break;
                        case 202:
                            i15 = 38842675;
                            break;
                        case 203:
                            i15 = -146937500;
                            break;
                        case 204:
                            i15 = 2011823516;
                            break;
                        case 205:
                            i15 = -242524734;
                            break;
                        case 206:
                            i15 = -1464525762;
                            break;
                        case 207:
                            i15 = 648237637;
                            break;
                        case 208:
                            i15 = -1934734227;
                            break;
                        case 209:
                            i15 = 855515145;
                            break;
                        case 210:
                            i15 = -1135761673;
                            break;
                        case 211:
                            i15 = -622620758;
                            break;
                        case 212:
                            i15 = 550720133;
                            break;
                        case 213:
                            i15 = -1788691741;
                            break;
                        case 214:
                            i15 = -1297631838;
                            break;
                        case 215:
                            i15 = 1070725751;
                            break;
                        case 216:
                            i15 = 1898936905;
                            break;
                        case 217:
                            i15 = -114490395;
                            break;
                        case 218:
                            i15 = 2077874343;
                            break;
                        case 219:
                            i15 = -1333394149;
                            break;
                        case 220:
                            i15 = 336386568;
                            break;
                        case 221:
                            i15 = -1169789029;
                            break;
                        case 222:
                            i15 = 510063694;
                            break;
                        case 223:
                            i15 = -975351046;
                            break;
                        case 224:
                            i15 = -360106811;
                            break;
                        case 225:
                            i15 = -64691555;
                            break;
                        case 226:
                            i15 = 891954118;
                            break;
                        case 227:
                            i15 = 530848187;
                            break;
                        case 228:
                            i15 = -1231920396;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i15 = -1165364078;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i15 = 1706707035;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i15 = -482315220;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i15 = 1596972363;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i15 = -1569161754;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i15 = 790669746;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i15 = 1867816298;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i15 = 1152397063;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i15 = 24607708;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i15 = 2091778760;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i15 = -1298711318;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i15 = 1314622303;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i15 = -82402956;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i15 = 1533925908;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i15 = -597667815;
                            break;
                        case 244:
                            i15 = -239412564;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i15 = 1327114354;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i15 = 846211398;
                            break;
                        case 247:
                            i15 = 1650218119;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i15 = 1519709181;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i15 = -1023886186;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i15 = 1528660527;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i15 = 801020894;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i15 = -122047337;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i15 = 1085245394;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i15 = -548776977;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i15 = 174529072;
                            break;
                        default:
                            i15 = 399355201;
                            break;
                    }
                    int i17 = i16;
                    i16++;
                    bytes3[i17] = (byte) i15;
                } while (i16 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i18 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i18);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                do {
                    i20 |= bArrDoFinal2[i18 + i19] ^ bArrDigest2[i19];
                    i19++;
                } while (i19 != 32);
                if (i20 == 0) {
                    Object[] objArr2 = new Object[1];
                    f130a = objArr2;
                    int i22 = 0;
                    do {
                        int i23 = i22;
                        int i24 = i22 + 1;
                        int i25 = i24 + 1;
                        int i26 = (bArrDoFinal2[i23] & 255) | ((bArrDoFinal2[i24] & 255) << 8);
                        byte[] bArr2 = new byte[i26];
                        System.arraycopy(bArrDoFinal2, i25, bArr2, 0, i26);
                        i22 = i25 + i26;
                        int i27 = i21;
                        i21++;
                        objArr2[i27] = new String(bArr2, "UTF-8").intern();
                    } while (i22 != i18);
                }
            }

            private static Object a(char c) {
                return ((Object[]) f130a)[c];
            }
        };
        final String str2 = (String) aa((char) (-1072496639));
        final int i15 = 1;
        eG = new h(str2, i15) { // from class: a.a.a.b.a.j

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f136a;

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) a((char) (-225181696));
            }

            static {
                int i16;
                byte[] bytes3 = "1Þc·\b(b&æÞ\u0002ÔçÅ\u0087\u008e\u0092Té¡!ü\bwu²¹«¦l\u007f\u0013Q¤¸%\u001d·\u001aq".getBytes("ISO_8859_1");
                byte[] bytes4 = "Ú¶\r«\nÎ\u008d<".getBytes("ISO_8859_1");
                int i17 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i17] & 255) {
                        case 0:
                            i16 = 325277782;
                            break;
                        case 1:
                            i16 = 805883725;
                            break;
                        case 2:
                            i16 = 902957365;
                            break;
                        case 3:
                            i16 = 1718607565;
                            break;
                        case 4:
                            i16 = 2080756235;
                            break;
                        case 5:
                            i16 = -439467790;
                            break;
                        case 6:
                            i16 = -1832382476;
                            break;
                        case 7:
                            i16 = -1848772909;
                            break;
                        case 8:
                            i16 = -1976605472;
                            break;
                        case 9:
                            i16 = 1895792897;
                            break;
                        case 10:
                            i16 = 1205550928;
                            break;
                        case 11:
                            i16 = -111672995;
                            break;
                        case 12:
                            i16 = -1974801707;
                            break;
                        case 13:
                            i16 = -511029220;
                            break;
                        case 14:
                            i16 = 1254302351;
                            break;
                        case 15:
                            i16 = -1261907374;
                            break;
                        case 16:
                            i16 = -1775182191;
                            break;
                        case 17:
                            i16 = -60306070;
                            break;
                        case 18:
                            i16 = -472638984;
                            break;
                        case 19:
                            i16 = -321323564;
                            break;
                        case 20:
                            i16 = 1725328646;
                            break;
                        case 21:
                            i16 = 1852013741;
                            break;
                        case 22:
                            i16 = -1293338007;
                            break;
                        case 23:
                            i16 = -731483292;
                            break;
                        case 24:
                            i16 = 602627096;
                            break;
                        case 25:
                            i16 = -1257177775;
                            break;
                        case 26:
                            i16 = -2019394388;
                            break;
                        case 27:
                            i16 = -1509776150;
                            break;
                        case 28:
                            i16 = 1154868224;
                            break;
                        case 29:
                            i16 = 245028831;
                            break;
                        case 30:
                            i16 = -587919614;
                            break;
                        case 31:
                            i16 = -485785979;
                            break;
                        case 32:
                            i16 = 1003091288;
                            break;
                        case 33:
                            i16 = 1894113020;
                            break;
                        case 34:
                            i16 = -1549541916;
                            break;
                        case 35:
                            i16 = 1522999917;
                            break;
                        case 36:
                            i16 = -1481935210;
                            break;
                        case 37:
                            i16 = -601222930;
                            break;
                        case 38:
                            i16 = 470971664;
                            break;
                        case 39:
                            i16 = 1128342708;
                            break;
                        case 40:
                            i16 = -230594284;
                            break;
                        case 41:
                            i16 = 1037762485;
                            break;
                        case 42:
                            i16 = -1639652418;
                            break;
                        case 43:
                            i16 = 371432177;
                            break;
                        case 44:
                            i16 = 2017075374;
                            break;
                        case 45:
                            i16 = -1010363558;
                            break;
                        case 46:
                            i16 = -352107761;
                            break;
                        case 47:
                            i16 = -1867157757;
                            break;
                        case 48:
                            i16 = -304162230;
                            break;
                        case 49:
                            i16 = -973717624;
                            break;
                        case 50:
                            i16 = -1824519870;
                            break;
                        case 51:
                            i16 = 2060098856;
                            break;
                        case 52:
                            i16 = -1739099230;
                            break;
                        case 53:
                            i16 = -179962108;
                            break;
                        case 54:
                            i16 = 122439020;
                            break;
                        case 55:
                            i16 = -66429535;
                            break;
                        case 56:
                            i16 = -29027921;
                            break;
                        case 57:
                            i16 = -28726714;
                            break;
                        case 58:
                            i16 = 1448437059;
                            break;
                        case 59:
                            i16 = -994416846;
                            break;
                        case 60:
                            i16 = -578493675;
                            break;
                        case 61:
                            i16 = 1490252197;
                            break;
                        case 62:
                            i16 = -1269022038;
                            break;
                        case 63:
                            i16 = 377342146;
                            break;
                        case 64:
                            i16 = -581280124;
                            break;
                        case 65:
                            i16 = 771467471;
                            break;
                        case 66:
                            i16 = -1450349039;
                            break;
                        case 67:
                            i16 = 1835595994;
                            break;
                        case 68:
                            i16 = -1638750361;
                            break;
                        case 69:
                            i16 = -1916725602;
                            break;
                        case 70:
                            i16 = -975236445;
                            break;
                        case 71:
                            i16 = -1045158797;
                            break;
                        case 72:
                            i16 = 1512634583;
                            break;
                        case 73:
                            i16 = 599162367;
                            break;
                        case 74:
                            i16 = -950477671;
                            break;
                        case 75:
                            i16 = -512757688;
                            break;
                        case 76:
                            i16 = 1208889369;
                            break;
                        case 77:
                            i16 = 350131263;
                            break;
                        case 78:
                            i16 = 78561338;
                            break;
                        case 79:
                            i16 = 1999636005;
                            break;
                        case 80:
                            i16 = -617350580;
                            break;
                        case 81:
                            i16 = 555292828;
                            break;
                        case 82:
                            i16 = 1495241033;
                            break;
                        case 83:
                            i16 = -371046577;
                            break;
                        case 84:
                            i16 = -996270247;
                            break;
                        case 85:
                            i16 = -845626893;
                            break;
                        case 86:
                            i16 = -1105937294;
                            break;
                        case 87:
                            i16 = 1111523255;
                            break;
                        case 88:
                            i16 = 1547889991;
                            break;
                        case 89:
                            i16 = -1660735973;
                            break;
                        case 90:
                            i16 = -1290757638;
                            break;
                        case 91:
                            i16 = -961163610;
                            break;
                        case 92:
                            i16 = -760356974;
                            break;
                        case 93:
                            i16 = -631691783;
                            break;
                        case 94:
                            i16 = -783472520;
                            break;
                        case 95:
                            i16 = -1771026117;
                            break;
                        case 96:
                            i16 = -907682438;
                            break;
                        case 97:
                            i16 = 2127997929;
                            break;
                        case 98:
                            i16 = -1236978288;
                            break;
                        case 99:
                            i16 = 2062187783;
                            break;
                        case 100:
                            i16 = -729104026;
                            break;
                        case 101:
                            i16 = 1440732983;
                            break;
                        case 102:
                            i16 = 1534993491;
                            break;
                        case 103:
                            i16 = -1547714475;
                            break;
                        case 104:
                            i16 = -483130678;
                            break;
                        case 105:
                            i16 = -569872283;
                            break;
                        case 106:
                            i16 = 176748183;
                            break;
                        case 107:
                            i16 = 1985584212;
                            break;
                        case 108:
                            i16 = 72657816;
                            break;
                        case 109:
                            i16 = 9543716;
                            break;
                        case 110:
                            i16 = 915748653;
                            break;
                        case 111:
                            i16 = -382489361;
                            break;
                        case 112:
                            i16 = -1735984316;
                            break;
                        case 113:
                            i16 = -1566940638;
                            break;
                        case 114:
                            i16 = 2035870990;
                            break;
                        case 115:
                            i16 = -1672039395;
                            break;
                        case 116:
                            i16 = 1852071298;
                            break;
                        case 117:
                            i16 = 838102853;
                            break;
                        case 118:
                            i16 = -608386617;
                            break;
                        case 119:
                            i16 = -1920803817;
                            break;
                        case 120:
                            i16 = 875861209;
                            break;
                        case 121:
                            i16 = -1671902995;
                            break;
                        case 122:
                            i16 = 334226567;
                            break;
                        case 123:
                            i16 = -1584640855;
                            break;
                        case 124:
                            i16 = -1928773765;
                            break;
                        case 125:
                            i16 = -405526737;
                            break;
                        case 126:
                            i16 = -564428319;
                            break;
                        case 127:
                            i16 = 1961660214;
                            break;
                        case 128:
                            i16 = 2022252641;
                            break;
                        case 129:
                            i16 = -940246434;
                            break;
                        case 130:
                            i16 = 1985326702;
                            break;
                        case 131:
                            i16 = -557939779;
                            break;
                        case 132:
                            i16 = -486489971;
                            break;
                        case 133:
                            i16 = -1043747523;
                            break;
                        case 134:
                            i16 = 550513859;
                            break;
                        case 135:
                            i16 = 578925533;
                            break;
                        case 136:
                            i16 = 1149525976;
                            break;
                        case 137:
                            i16 = -2108203380;
                            break;
                        case 138:
                            i16 = -367559073;
                            break;
                        case 139:
                            i16 = 22900286;
                            break;
                        case 140:
                            i16 = 2085177829;
                            break;
                        case 141:
                            i16 = 354309065;
                            break;
                        case 142:
                            i16 = 408619902;
                            break;
                        case 143:
                            i16 = 845867880;
                            break;
                        case 144:
                            i16 = 1058733061;
                            break;
                        case 145:
                            i16 = 1539488182;
                            break;
                        case 146:
                            i16 = 1655659342;
                            break;
                        case 147:
                            i16 = 1980845419;
                            break;
                        case 148:
                            i16 = -818758069;
                            break;
                        case 149:
                            i16 = 172330873;
                            break;
                        case 150:
                            i16 = -236472842;
                            break;
                        case 151:
                            i16 = -1577752088;
                            break;
                        case 152:
                            i16 = 2130611931;
                            break;
                        case 153:
                            i16 = 362990267;
                            break;
                        case 154:
                            i16 = 1324914310;
                            break;
                        case 155:
                            i16 = 78285168;
                            break;
                        case 156:
                            i16 = 298748791;
                            break;
                        case 157:
                            i16 = -496566176;
                            break;
                        case 158:
                            i16 = 766038713;
                            break;
                        case 159:
                            i16 = 695246132;
                            break;
                        case 160:
                            i16 = 590231518;
                            break;
                        case 161:
                            i16 = 387988518;
                            break;
                        case 162:
                            i16 = 40851755;
                            break;
                        case 163:
                            i16 = -669020452;
                            break;
                        case 164:
                            i16 = -1172224208;
                            break;
                        case 165:
                            i16 = 414368807;
                            break;
                        case 166:
                            i16 = 1404563195;
                            break;
                        case 167:
                            i16 = -1557746414;
                            break;
                        case 168:
                            i16 = 1456589184;
                            break;
                        case 169:
                            i16 = 1305732299;
                            break;
                        case 170:
                            i16 = 162088540;
                            break;
                        case 171:
                            i16 = 411199392;
                            break;
                        case 172:
                            i16 = -1984436552;
                            break;
                        case 173:
                            i16 = 276439066;
                            break;
                        case 174:
                            i16 = -1205116305;
                            break;
                        case 175:
                            i16 = -637944204;
                            break;
                        case 176:
                            i16 = 1226932395;
                            break;
                        case 177:
                            i16 = 20139305;
                            break;
                        case 178:
                            i16 = 362094315;
                            break;
                        case 179:
                            i16 = 1343762865;
                            break;
                        case 180:
                            i16 = 931296679;
                            break;
                        case 181:
                            i16 = 1715894048;
                            break;
                        case 182:
                            i16 = -514572096;
                            break;
                        case 183:
                            i16 = 560992470;
                            break;
                        case 184:
                            i16 = 945571891;
                            break;
                        case 185:
                            i16 = -1735354082;
                            break;
                        case 186:
                            i16 = 1230209649;
                            break;
                        case 187:
                            i16 = 268198856;
                            break;
                        case 188:
                            i16 = -2062127154;
                            break;
                        case 189:
                            i16 = -949449531;
                            break;
                        case 190:
                            i16 = 118907645;
                            break;
                        case 191:
                            i16 = -935793998;
                            break;
                        case 192:
                            i16 = -854680924;
                            break;
                        case 193:
                            i16 = -1261982322;
                            break;
                        case 194:
                            i16 = -1631928963;
                            break;
                        case 195:
                            i16 = -1409689156;
                            break;
                        case 196:
                            i16 = 1320852609;
                            break;
                        case 197:
                            i16 = 1757028138;
                            break;
                        case 198:
                            i16 = 1317827875;
                            break;
                        case 199:
                            i16 = -848015095;
                            break;
                        case 200:
                            i16 = -1456742488;
                            break;
                        case 201:
                            i16 = 1207088112;
                            break;
                        case 202:
                            i16 = -975723382;
                            break;
                        case 203:
                            i16 = 1887681990;
                            break;
                        case 204:
                            i16 = -270631031;
                            break;
                        case 205:
                            i16 = -762589341;
                            break;
                        case 206:
                            i16 = -647354928;
                            break;
                        case 207:
                            i16 = 1078433434;
                            break;
                        case 208:
                            i16 = 1018982188;
                            break;
                        case 209:
                            i16 = -2034244143;
                            break;
                        case 210:
                            i16 = 1543339163;
                            break;
                        case 211:
                            i16 = 1761097099;
                            break;
                        case 212:
                            i16 = 668949239;
                            break;
                        case 213:
                            i16 = -1124511220;
                            break;
                        case 214:
                            i16 = 2093895259;
                            break;
                        case 215:
                            i16 = 1485352575;
                            break;
                        case 216:
                            i16 = -1474161985;
                            break;
                        case 217:
                            i16 = -1472024675;
                            break;
                        case 218:
                            i16 = -1758003369;
                            break;
                        case 219:
                            i16 = -1483282301;
                            break;
                        case 220:
                            i16 = -2059616651;
                            break;
                        case 221:
                            i16 = 622722002;
                            break;
                        case 222:
                            i16 = -143180340;
                            break;
                        case 223:
                            i16 = -1500880956;
                            break;
                        case 224:
                            i16 = -1305141100;
                            break;
                        case 225:
                            i16 = 1784289841;
                            break;
                        case 226:
                            i16 = -1960156872;
                            break;
                        case 227:
                            i16 = 64311306;
                            break;
                        case 228:
                            i16 = 1067362402;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i16 = -1729916237;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i16 = -880079371;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i16 = -1353500868;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i16 = -1631837293;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i16 = 973508067;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i16 = -54365722;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i16 = 1861934055;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i16 = 1397700665;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i16 = -194676612;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i16 = 1952843073;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i16 = -372680468;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i16 = 5279;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i16 = -1337402882;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i16 = 1378796045;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i16 = 1378803478;
                            break;
                        case 244:
                            i16 = -1559631329;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i16 = 1898061942;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i16 = -1927213598;
                            break;
                        case 247:
                            i16 = 1486689838;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i16 = 1954488896;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i16 = -849044543;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i16 = -1928533215;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i16 = -463315307;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i16 = -549295341;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i16 = -193670648;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i16 = -1597885008;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i16 = -335782726;
                            break;
                        default:
                            i16 = -1610610504;
                            break;
                    }
                    int i18 = i17;
                    i17++;
                    bytes3[i18] = (byte) i16;
                } while (i17 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i19 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i19);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                do {
                    i21 |= bArrDoFinal2[i19 + i20] ^ bArrDigest2[i20];
                    i20++;
                } while (i20 != 32);
                if (i21 == 0) {
                    Object[] objArr2 = new Object[1];
                    f136a = objArr2;
                    int i23 = 0;
                    do {
                        int i24 = i23;
                        int i25 = i23 + 1;
                        int i26 = i25 + 1;
                        int i27 = (bArrDoFinal2[i24] & 255) | ((bArrDoFinal2[i25] & 255) << 8);
                        byte[] bArr2 = new byte[i27];
                        System.arraycopy(bArrDoFinal2, i26, bArr2, 0, i27);
                        i23 = i26 + i27;
                        int i28 = i22;
                        i22++;
                        objArr2[i28] = new String(bArr2, "UTF-8").intern();
                    } while (i23 != i19);
                }
            }

            private static Object a(char c) {
                return ((Object[]) f136a)[c];
            }
        };
        final String str3 = (String) aa((char) 834535426);
        final int i16 = 2;
        eH = new h(str3, i16) { // from class: a.a.a.b.a.g

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f134a;

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) a((char) 1802043392);
            }

            static {
                int i17;
                byte[] bytes3 = "Õ\u001b+\u0094êÚ¾\u0004{\u0080À6Kp\u0018wVñµrÁ0isé³}\u0013O\u0089 -ô¬ý±uè\u00916".getBytes("ISO_8859_1");
                byte[] bytes4 = "Þ¾R\u0015{;ü&".getBytes("ISO_8859_1");
                int i18 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i18] & 255) {
                        case 0:
                            i17 = -100902964;
                            break;
                        case 1:
                            i17 = -1371136886;
                            break;
                        case 2:
                            i17 = -619066615;
                            break;
                        case 3:
                            i17 = -2033254329;
                            break;
                        case 4:
                            i17 = 466580818;
                            break;
                        case 5:
                            i17 = 594884374;
                            break;
                        case 6:
                            i17 = -302776330;
                            break;
                        case 7:
                            i17 = -2078314778;
                            break;
                        case 8:
                            i17 = 1901220781;
                            break;
                        case 9:
                            i17 = 1868637986;
                            break;
                        case 10:
                            i17 = -1294864634;
                            break;
                        case 11:
                            i17 = 1952713648;
                            break;
                        case 12:
                            i17 = -1452389119;
                            break;
                        case 13:
                            i17 = -785184425;
                            break;
                        case 14:
                            i17 = 166314967;
                            break;
                        case 15:
                            i17 = -303832331;
                            break;
                        case 16:
                            i17 = 2111002626;
                            break;
                        case 17:
                            i17 = -1188814360;
                            break;
                        case 18:
                            i17 = -2127270616;
                            break;
                        case 19:
                            i17 = -40398392;
                            break;
                        case 20:
                            i17 = -1661515718;
                            break;
                        case 21:
                            i17 = 1411580815;
                            break;
                        case 22:
                            i17 = -196817900;
                            break;
                        case 23:
                            i17 = -1059739382;
                            break;
                        case 24:
                            i17 = -900520960;
                            break;
                        case 25:
                            i17 = -85611237;
                            break;
                        case 26:
                            i17 = 812937944;
                            break;
                        case 27:
                            i17 = 7196123;
                            break;
                        case 28:
                            i17 = 906083819;
                            break;
                        case 29:
                            i17 = -1028196927;
                            break;
                        case 30:
                            i17 = -197668302;
                            break;
                        case 31:
                            i17 = -358941073;
                            break;
                        case 32:
                            i17 = 1500570719;
                            break;
                        case 33:
                            i17 = -731982560;
                            break;
                        case 34:
                            i17 = -1790718301;
                            break;
                        case 35:
                            i17 = -1832333125;
                            break;
                        case 36:
                            i17 = -2046240622;
                            break;
                        case 37:
                            i17 = 1533701090;
                            break;
                        case 38:
                            i17 = 457898785;
                            break;
                        case 39:
                            i17 = -1515294994;
                            break;
                        case 40:
                            i17 = -893131171;
                            break;
                        case 41:
                            i17 = -15612048;
                            break;
                        case 42:
                            i17 = -1128722172;
                            break;
                        case 43:
                            i17 = 821931573;
                            break;
                        case 44:
                            i17 = 283790249;
                            break;
                        case 45:
                            i17 = 1665585872;
                            break;
                        case 46:
                            i17 = 1010256047;
                            break;
                        case 47:
                            i17 = 1460904848;
                            break;
                        case 48:
                            i17 = -591082667;
                            break;
                        case 49:
                            i17 = 1029301927;
                            break;
                        case 50:
                            i17 = -2127774703;
                            break;
                        case 51:
                            i17 = -604281091;
                            break;
                        case 52:
                            i17 = 794464780;
                            break;
                        case 53:
                            i17 = -111808126;
                            break;
                        case 54:
                            i17 = 119144473;
                            break;
                        case 55:
                            i17 = 820706603;
                            break;
                        case 56:
                            i17 = -1334488252;
                            break;
                        case 57:
                            i17 = -1124129011;
                            break;
                        case 58:
                            i17 = 132085948;
                            break;
                        case 59:
                            i17 = -1183995019;
                            break;
                        case 60:
                            i17 = -965689366;
                            break;
                        case 61:
                            i17 = 276606635;
                            break;
                        case 62:
                            i17 = -135120548;
                            break;
                        case 63:
                            i17 = -1460797536;
                            break;
                        case 64:
                            i17 = 839431319;
                            break;
                        case 65:
                            i17 = 2087108303;
                            break;
                        case 66:
                            i17 = 1903913204;
                            break;
                        case 67:
                            i17 = -343575415;
                            break;
                        case 68:
                            i17 = 1772871027;
                            break;
                        case 69:
                            i17 = -1233640387;
                            break;
                        case 70:
                            i17 = -1332056173;
                            break;
                        case 71:
                            i17 = -383875879;
                            break;
                        case 72:
                            i17 = 1879999539;
                            break;
                        case 73:
                            i17 = 1253777444;
                            break;
                        case 74:
                            i17 = 2009235355;
                            break;
                        case 75:
                            i17 = -1588502256;
                            break;
                        case 76:
                            i17 = -2028740155;
                            break;
                        case 77:
                            i17 = 737610798;
                            break;
                        case 78:
                            i17 = -1951390564;
                            break;
                        case 79:
                            i17 = 540201769;
                            break;
                        case 80:
                            i17 = -1730007634;
                            break;
                        case 81:
                            i17 = -324710788;
                            break;
                        case 82:
                            i17 = -352587015;
                            break;
                        case 83:
                            i17 = -741348810;
                            break;
                        case 84:
                            i17 = -816305588;
                            break;
                        case 85:
                            i17 = 386494757;
                            break;
                        case 86:
                            i17 = -1306815155;
                            break;
                        case 87:
                            i17 = -24612425;
                            break;
                        case 88:
                            i17 = -866058599;
                            break;
                        case 89:
                            i17 = -932088122;
                            break;
                        case 90:
                            i17 = 32682938;
                            break;
                        case 91:
                            i17 = -1088068785;
                            break;
                        case 92:
                            i17 = -1509060675;
                            break;
                        case 93:
                            i17 = 1180743282;
                            break;
                        case 94:
                            i17 = -1054244097;
                            break;
                        case 95:
                            i17 = -1146630753;
                            break;
                        case 96:
                            i17 = -299320784;
                            break;
                        case 97:
                            i17 = 1035526244;
                            break;
                        case 98:
                            i17 = 932641760;
                            break;
                        case 99:
                            i17 = -358625003;
                            break;
                        case 100:
                            i17 = 141428193;
                            break;
                        case 101:
                            i17 = 286912697;
                            break;
                        case 102:
                            i17 = 459865922;
                            break;
                        case 103:
                            i17 = -1214070690;
                            break;
                        case 104:
                            i17 = 719373829;
                            break;
                        case 105:
                            i17 = 1978347071;
                            break;
                        case 106:
                            i17 = 26536802;
                            break;
                        case 107:
                            i17 = 2104657504;
                            break;
                        case 108:
                            i17 = 54249527;
                            break;
                        case 109:
                            i17 = 1544325460;
                            break;
                        case 110:
                            i17 = 1388272820;
                            break;
                        case 111:
                            i17 = 718786461;
                            break;
                        case 112:
                            i17 = -246422547;
                            break;
                        case 113:
                            i17 = 206629065;
                            break;
                        case 114:
                            i17 = 57815953;
                            break;
                        case 115:
                            i17 = -1319920266;
                            break;
                        case 116:
                            i17 = -2102778854;
                            break;
                        case 117:
                            i17 = -1294517992;
                            break;
                        case 118:
                            i17 = -1234955398;
                            break;
                        case 119:
                            i17 = 1575243109;
                            break;
                        case 120:
                            i17 = -1237290779;
                            break;
                        case 121:
                            i17 = 1700880156;
                            break;
                        case 122:
                            i17 = -2113612461;
                            break;
                        case 123:
                            i17 = 1868903199;
                            break;
                        case 124:
                            i17 = 23969113;
                            break;
                        case 125:
                            i17 = -1339733308;
                            break;
                        case 126:
                            i17 = -206121915;
                            break;
                        case 127:
                            i17 = -1831910664;
                            break;
                        case 128:
                            i17 = -126531263;
                            break;
                        case 129:
                            i17 = -293219115;
                            break;
                        case 130:
                            i17 = -1017844542;
                            break;
                        case 131:
                            i17 = -2028699847;
                            break;
                        case 132:
                            i17 = 1582725106;
                            break;
                        case 133:
                            i17 = 635842750;
                            break;
                        case 134:
                            i17 = -450783562;
                            break;
                        case 135:
                            i17 = 532096047;
                            break;
                        case 136:
                            i17 = -1607389996;
                            break;
                        case 137:
                            i17 = -928776056;
                            break;
                        case 138:
                            i17 = -1220834696;
                            break;
                        case 139:
                            i17 = 2044245169;
                            break;
                        case 140:
                            i17 = -367730639;
                            break;
                        case 141:
                            i17 = 326201595;
                            break;
                        case 142:
                            i17 = 511228824;
                            break;
                        case 143:
                            i17 = 982279796;
                            break;
                        case 144:
                            i17 = 68334339;
                            break;
                        case 145:
                            i17 = -1861625097;
                            break;
                        case 146:
                            i17 = -1118787983;
                            break;
                        case 147:
                            i17 = -1979993759;
                            break;
                        case 148:
                            i17 = -1861404598;
                            break;
                        case 149:
                            i17 = 2094061144;
                            break;
                        case 150:
                            i17 = -2104801883;
                            break;
                        case 151:
                            i17 = -1667051456;
                            break;
                        case 152:
                            i17 = -1824073052;
                            break;
                        case 153:
                            i17 = 362068988;
                            break;
                        case 154:
                            i17 = -1661331257;
                            break;
                        case 155:
                            i17 = -1781102486;
                            break;
                        case 156:
                            i17 = -547751855;
                            break;
                        case 157:
                            i17 = -1549075728;
                            break;
                        case 158:
                            i17 = 836049885;
                            break;
                        case 159:
                            i17 = 1948493504;
                            break;
                        case 160:
                            i17 = 1666456957;
                            break;
                        case 161:
                            i17 = -1037186441;
                            break;
                        case 162:
                            i17 = -861035562;
                            break;
                        case 163:
                            i17 = 1277938791;
                            break;
                        case 164:
                            i17 = 2136996954;
                            break;
                        case 165:
                            i17 = -142075438;
                            break;
                        case 166:
                            i17 = 1854234476;
                            break;
                        case 167:
                            i17 = 279619847;
                            break;
                        case 168:
                            i17 = -1509943273;
                            break;
                        case 169:
                            i17 = 2130033518;
                            break;
                        case 170:
                            i17 = -172485105;
                            break;
                        case 171:
                            i17 = 1904849773;
                            break;
                        case 172:
                            i17 = -1114231704;
                            break;
                        case 173:
                            i17 = 1349204765;
                            break;
                        case 174:
                            i17 = -1505046556;
                            break;
                        case 175:
                            i17 = 1469570937;
                            break;
                        case 176:
                            i17 = 1511115047;
                            break;
                        case 177:
                            i17 = -2017862146;
                            break;
                        case 178:
                            i17 = 974878085;
                            break;
                        case 179:
                            i17 = 1105072081;
                            break;
                        case 180:
                            i17 = -1906130365;
                            break;
                        case 181:
                            i17 = -1409702266;
                            break;
                        case 182:
                            i17 = -1365755287;
                            break;
                        case 183:
                            i17 = 1407199846;
                            break;
                        case 184:
                            i17 = 1609716199;
                            break;
                        case 185:
                            i17 = 2123135507;
                            break;
                        case 186:
                            i17 = 576075166;
                            break;
                        case 187:
                            i17 = 1957038459;
                            break;
                        case 188:
                            i17 = -1926228331;
                            break;
                        case 189:
                            i17 = -1297437890;
                            break;
                        case 190:
                            i17 = 1683163451;
                            break;
                        case 191:
                            i17 = 610711680;
                            break;
                        case 192:
                            i17 = 2037272964;
                            break;
                        case 193:
                            i17 = -1667594879;
                            break;
                        case 194:
                            i17 = 1092980209;
                            break;
                        case 195:
                            i17 = 224639075;
                            break;
                        case 196:
                            i17 = 1847264045;
                            break;
                        case 197:
                            i17 = -1078348270;
                            break;
                        case 198:
                            i17 = 1277021602;
                            break;
                        case 199:
                            i17 = 589904587;
                            break;
                        case 200:
                            i17 = -1575366502;
                            break;
                        case 201:
                            i17 = 1838716621;
                            break;
                        case 202:
                            i17 = -1953182117;
                            break;
                        case 203:
                            i17 = -314342478;
                            break;
                        case 204:
                            i17 = 1708970954;
                            break;
                        case 205:
                            i17 = 64272545;
                            break;
                        case 206:
                            i17 = -2068780474;
                            break;
                        case 207:
                            i17 = 1590226952;
                            break;
                        case 208:
                            i17 = -1676102177;
                            break;
                        case 209:
                            i17 = -211730964;
                            break;
                        case 210:
                            i17 = 468438979;
                            break;
                        case 211:
                            i17 = 236671380;
                            break;
                        case 212:
                            i17 = 500351654;
                            break;
                        case 213:
                            i17 = -1614750170;
                            break;
                        case 214:
                            i17 = 1492338220;
                            break;
                        case 215:
                            i17 = 1731887627;
                            break;
                        case 216:
                            i17 = -2092053057;
                            break;
                        case 217:
                            i17 = 1755225516;
                            break;
                        case 218:
                            i17 = -1773244502;
                            break;
                        case 219:
                            i17 = 1781370339;
                            break;
                        case 220:
                            i17 = -465235827;
                            break;
                        case 221:
                            i17 = 1097831715;
                            break;
                        case 222:
                            i17 = 63246520;
                            break;
                        case 223:
                            i17 = -39408422;
                            break;
                        case 224:
                            i17 = -1221432981;
                            break;
                        case 225:
                            i17 = 446257992;
                            break;
                        case 226:
                            i17 = -1373692914;
                            break;
                        case 227:
                            i17 = -681968818;
                            break;
                        case 228:
                            i17 = -347103617;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i17 = -482483586;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i17 = -1011968708;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i17 = 1858451637;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i17 = 1910014120;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i17 = -75047181;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i17 = 1534489327;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i17 = -2019141933;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i17 = -1827790854;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i17 = -900199703;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i17 = 820323507;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i17 = 1044367495;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i17 = -254186952;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i17 = -1611604906;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i17 = 675407755;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i17 = 1950926230;
                            break;
                        case 244:
                            i17 = -303178365;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i17 = -964983756;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i17 = -463994805;
                            break;
                        case 247:
                            i17 = 1356591440;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i17 = 724773852;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i17 = 1393572382;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i17 = -1663334516;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i17 = -1281482530;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i17 = -397999218;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i17 = 43074766;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i17 = -491296183;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i17 = -225958102;
                            break;
                        default:
                            i17 = -1386853922;
                            break;
                    }
                    int i19 = i18;
                    i18++;
                    bytes3[i19] = (byte) i17;
                } while (i18 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i20 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i20);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                do {
                    i22 |= bArrDoFinal2[i20 + i21] ^ bArrDigest2[i21];
                    i21++;
                } while (i21 != 32);
                if (i22 == 0) {
                    Object[] objArr2 = new Object[1];
                    f134a = objArr2;
                    int i24 = 0;
                    do {
                        int i25 = i24;
                        int i26 = i24 + 1;
                        int i27 = i26 + 1;
                        int i28 = (bArrDoFinal2[i25] & 255) | ((bArrDoFinal2[i26] & 255) << 8);
                        byte[] bArr2 = new byte[i28];
                        System.arraycopy(bArrDoFinal2, i27, bArr2, 0, i28);
                        i24 = i27 + i28;
                        int i29 = i23;
                        i23++;
                        objArr2[i29] = new String(bArr2, "UTF-8").intern();
                    } while (i24 != i20);
                }
            }

            private static Object a(char c) {
                return ((Object[]) f134a)[c];
            }
        };
        final String str4 = (String) aa((char) (-1712455677));
        final int i17 = 3;
        eI = new h(str4, i17) { // from class: a.a.a.b.a.k

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f137a;

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) a((char) (-205389824));
            }

            static {
                int i18;
                byte[] bytes3 = "\u0099\u00adûAfH§s.ò\u009aR\u0003\u0005XÐ½DG,ÉÙ!g\u0094jN\u0001ÝæÔQ9JÒðóuÞ\u001d".getBytes("ISO_8859_1");
                byte[] bytes4 = "_ oÈU\u00033L".getBytes("ISO_8859_1");
                int i19 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i19] & 255) {
                        case 0:
                            i18 = -207251346;
                            break;
                        case 1:
                            i18 = -1662871513;
                            break;
                        case 2:
                            i18 = -610293803;
                            break;
                        case 3:
                            i18 = 1763956480;
                            break;
                        case 4:
                            i18 = -2023151920;
                            break;
                        case 5:
                            i18 = 1644247433;
                            break;
                        case 6:
                            i18 = -1650407327;
                            break;
                        case 7:
                            i18 = -1461237403;
                            break;
                        case 8:
                            i18 = -468207464;
                            break;
                        case 9:
                            i18 = -760377369;
                            break;
                        case 10:
                            i18 = 238108300;
                            break;
                        case 11:
                            i18 = 1659899636;
                            break;
                        case 12:
                            i18 = 1883465099;
                            break;
                        case 13:
                            i18 = -907003125;
                            break;
                        case 14:
                            i18 = -373397165;
                            break;
                        case 15:
                            i18 = 1926935143;
                            break;
                        case 16:
                            i18 = -925060093;
                            break;
                        case 17:
                            i18 = -912154755;
                            break;
                        case 18:
                            i18 = 846774723;
                            break;
                        case 19:
                            i18 = -1246660415;
                            break;
                        case 20:
                            i18 = 2096028096;
                            break;
                        case 21:
                            i18 = -431713270;
                            break;
                        case 22:
                            i18 = 2086021495;
                            break;
                        case 23:
                            i18 = 626599318;
                            break;
                        case 24:
                            i18 = 1605770770;
                            break;
                        case 25:
                            i18 = 101154461;
                            break;
                        case 26:
                            i18 = 30079906;
                            break;
                        case 27:
                            i18 = 1176508088;
                            break;
                        case 28:
                            i18 = -1474366308;
                            break;
                        case 29:
                            i18 = -1632509002;
                            break;
                        case 30:
                            i18 = 659934283;
                            break;
                        case 31:
                            i18 = 415427141;
                            break;
                        case 32:
                            i18 = -1734309674;
                            break;
                        case 33:
                            i18 = 1475611023;
                            break;
                        case 34:
                            i18 = 387478171;
                            break;
                        case 35:
                            i18 = 1151035619;
                            break;
                        case 36:
                            i18 = -531776007;
                            break;
                        case 37:
                            i18 = -722386737;
                            break;
                        case 38:
                            i18 = -1938110662;
                            break;
                        case 39:
                            i18 = -605854164;
                            break;
                        case 40:
                            i18 = -366742167;
                            break;
                        case 41:
                            i18 = 1882512122;
                            break;
                        case 42:
                            i18 = 1484403914;
                            break;
                        case 43:
                            i18 = 1883162429;
                            break;
                        case 44:
                            i18 = 38735101;
                            break;
                        case 45:
                            i18 = 600636333;
                            break;
                        case 46:
                            i18 = 1410534404;
                            break;
                        case 47:
                            i18 = -178460608;
                            break;
                        case 48:
                            i18 = 2123260062;
                            break;
                        case 49:
                            i18 = -616188627;
                            break;
                        case 50:
                            i18 = 2103389077;
                            break;
                        case 51:
                            i18 = -1951198421;
                            break;
                        case 52:
                            i18 = -681649240;
                            break;
                        case 53:
                            i18 = 1777479950;
                            break;
                        case 54:
                            i18 = -1613270750;
                            break;
                        case 55:
                            i18 = -212419579;
                            break;
                        case 56:
                            i18 = 122310262;
                            break;
                        case 57:
                            i18 = -1399274746;
                            break;
                        case 58:
                            i18 = -824440040;
                            break;
                        case 59:
                            i18 = 1612166598;
                            break;
                        case 60:
                            i18 = 1157405817;
                            break;
                        case 61:
                            i18 = -2056113580;
                            break;
                        case 62:
                            i18 = -310272849;
                            break;
                        case 63:
                            i18 = 1365742135;
                            break;
                        case 64:
                            i18 = -1211927224;
                            break;
                        case 65:
                            i18 = 1673239135;
                            break;
                        case 66:
                            i18 = -1377844194;
                            break;
                        case 67:
                            i18 = 463268659;
                            break;
                        case 68:
                            i18 = -1792693216;
                            break;
                        case 69:
                            i18 = -1742886265;
                            break;
                        case 70:
                            i18 = -1358985824;
                            break;
                        case 71:
                            i18 = 32912998;
                            break;
                        case 72:
                            i18 = -443847106;
                            break;
                        case 73:
                            i18 = 2082675365;
                            break;
                        case 74:
                            i18 = 1632538680;
                            break;
                        case 75:
                            i18 = 849962778;
                            break;
                        case 76:
                            i18 = 1036045466;
                            break;
                        case 77:
                            i18 = 1210297522;
                            break;
                        case 78:
                            i18 = -127499105;
                            break;
                        case 79:
                            i18 = 361403391;
                            break;
                        case 80:
                            i18 = 263224318;
                            break;
                        case 81:
                            i18 = -1482156762;
                            break;
                        case 82:
                            i18 = 742754837;
                            break;
                        case 83:
                            i18 = 732249544;
                            break;
                        case 84:
                            i18 = -699617999;
                            break;
                        case 85:
                            i18 = -1281457140;
                            break;
                        case 86:
                            i18 = -972556428;
                            break;
                        case 87:
                            i18 = 264835037;
                            break;
                        case 88:
                            i18 = -1686610451;
                            break;
                        case 89:
                            i18 = -352400273;
                            break;
                        case 90:
                            i18 = -1291267236;
                            break;
                        case 91:
                            i18 = -423353563;
                            break;
                        case 92:
                            i18 = -81555788;
                            break;
                        case 93:
                            i18 = 955798180;
                            break;
                        case 94:
                            i18 = -2025231293;
                            break;
                        case 95:
                            i18 = -149804116;
                            break;
                        case 96:
                            i18 = 1760638374;
                            break;
                        case 97:
                            i18 = -1296877222;
                            break;
                        case 98:
                            i18 = 1130254822;
                            break;
                        case 99:
                            i18 = 73990131;
                            break;
                        case 100:
                            i18 = -1243224175;
                            break;
                        case 101:
                            i18 = -917403975;
                            break;
                        case 102:
                            i18 = -853383237;
                            break;
                        case 103:
                            i18 = 285245666;
                            break;
                        case 104:
                            i18 = 2114615873;
                            break;
                        case 105:
                            i18 = 2121541829;
                            break;
                        case 106:
                            i18 = -1420365815;
                            break;
                        case 107:
                            i18 = 100451417;
                            break;
                        case 108:
                            i18 = -1562498655;
                            break;
                        case 109:
                            i18 = 894639468;
                            break;
                        case 110:
                            i18 = 895594259;
                            break;
                        case 111:
                            i18 = -1958805707;
                            break;
                        case 112:
                            i18 = 1797783400;
                            break;
                        case 113:
                            i18 = -273210240;
                            break;
                        case 114:
                            i18 = -406289782;
                            break;
                        case 115:
                            i18 = -1504534139;
                            break;
                        case 116:
                            i18 = 1936688731;
                            break;
                        case 117:
                            i18 = -938036110;
                            break;
                        case 118:
                            i18 = -300142625;
                            break;
                        case 119:
                            i18 = 91328151;
                            break;
                        case 120:
                            i18 = -1201600796;
                            break;
                        case 121:
                            i18 = -536925125;
                            break;
                        case 122:
                            i18 = 435823473;
                            break;
                        case 123:
                            i18 = -1342995739;
                            break;
                        case 124:
                            i18 = -1646145448;
                            break;
                        case 125:
                            i18 = -1894880349;
                            break;
                        case 126:
                            i18 = 1994877508;
                            break;
                        case 127:
                            i18 = 237627940;
                            break;
                        case 128:
                            i18 = -1629658245;
                            break;
                        case 129:
                            i18 = -1571797285;
                            break;
                        case 130:
                            i18 = -498781970;
                            break;
                        case 131:
                            i18 = 1223351171;
                            break;
                        case 132:
                            i18 = 52192489;
                            break;
                        case 133:
                            i18 = -518612716;
                            break;
                        case 134:
                            i18 = -1748929438;
                            break;
                        case 135:
                            i18 = 706928530;
                            break;
                        case 136:
                            i18 = -1912425156;
                            break;
                        case 137:
                            i18 = -1164323637;
                            break;
                        case 138:
                            i18 = 1940706335;
                            break;
                        case 139:
                            i18 = 1156499496;
                            break;
                        case 140:
                            i18 = 321006409;
                            break;
                        case 141:
                            i18 = 303779158;
                            break;
                        case 142:
                            i18 = -540504971;
                            break;
                        case 143:
                            i18 = -365179805;
                            break;
                        case 144:
                            i18 = -2140952621;
                            break;
                        case 145:
                            i18 = 622968004;
                            break;
                        case 146:
                            i18 = 1924014040;
                            break;
                        case 147:
                            i18 = -1879212304;
                            break;
                        case 148:
                            i18 = -2124374478;
                            break;
                        case 149:
                            i18 = -1006919858;
                            break;
                        case 150:
                            i18 = 1612985641;
                            break;
                        case 151:
                            i18 = -370245164;
                            break;
                        case 152:
                            i18 = -257735854;
                            break;
                        case 153:
                            i18 = -1086690355;
                            break;
                        case 154:
                            i18 = -137712570;
                            break;
                        case 155:
                            i18 = 751436994;
                            break;
                        case 156:
                            i18 = -366744831;
                            break;
                        case 157:
                            i18 = -258681220;
                            break;
                        case 158:
                            i18 = -1044256386;
                            break;
                        case 159:
                            i18 = 1295604497;
                            break;
                        case 160:
                            i18 = 1388207456;
                            break;
                        case 161:
                            i18 = -2117232930;
                            break;
                        case 162:
                            i18 = -594551638;
                            break;
                        case 163:
                            i18 = -1819130133;
                            break;
                        case 164:
                            i18 = -490594615;
                            break;
                        case 165:
                            i18 = -1675667073;
                            break;
                        case 166:
                            i18 = 1187469866;
                            break;
                        case 167:
                            i18 = 2050475004;
                            break;
                        case 168:
                            i18 = 1382874768;
                            break;
                        case 169:
                            i18 = 92658969;
                            break;
                        case 170:
                            i18 = -803430387;
                            break;
                        case 171:
                            i18 = 2000187991;
                            break;
                        case 172:
                            i18 = -833659830;
                            break;
                        case 173:
                            i18 = 440889259;
                            break;
                        case 174:
                            i18 = -1025752461;
                            break;
                        case 175:
                            i18 = 1474490510;
                            break;
                        case 176:
                            i18 = -1148325013;
                            break;
                        case 177:
                            i18 = 933309987;
                            break;
                        case 178:
                            i18 = -1905800003;
                            break;
                        case 179:
                            i18 = 398042951;
                            break;
                        case 180:
                            i18 = 2028810543;
                            break;
                        case 181:
                            i18 = -206842268;
                            break;
                        case 182:
                            i18 = 397264558;
                            break;
                        case 183:
                            i18 = 1354039088;
                            break;
                        case 184:
                            i18 = -573679128;
                            break;
                        case 185:
                            i18 = 1035338833;
                            break;
                        case 186:
                            i18 = -70711944;
                            break;
                        case 187:
                            i18 = 1381757593;
                            break;
                        case 188:
                            i18 = -335089844;
                            break;
                        case 189:
                            i18 = -995351971;
                            break;
                        case 190:
                            i18 = 1296916609;
                            break;
                        case 191:
                            i18 = -1255646265;
                            break;
                        case 192:
                            i18 = 1895777599;
                            break;
                        case 193:
                            i18 = 1173713650;
                            break;
                        case 194:
                            i18 = -729401424;
                            break;
                        case 195:
                            i18 = -1859281267;
                            break;
                        case 196:
                            i18 = 638391318;
                            break;
                        case 197:
                            i18 = -508497618;
                            break;
                        case 198:
                            i18 = -263362783;
                            break;
                        case 199:
                            i18 = -548573223;
                            break;
                        case 200:
                            i18 = 2076932381;
                            break;
                        case 201:
                            i18 = 1756625514;
                            break;
                        case 202:
                            i18 = 375889160;
                            break;
                        case 203:
                            i18 = -1800416273;
                            break;
                        case 204:
                            i18 = 1619119670;
                            break;
                        case 205:
                            i18 = 676850835;
                            break;
                        case 206:
                            i18 = -105047346;
                            break;
                        case 207:
                            i18 = -1510952494;
                            break;
                        case 208:
                            i18 = -2101401409;
                            break;
                        case 209:
                            i18 = -817677609;
                            break;
                        case 210:
                            i18 = 1217682484;
                            break;
                        case 211:
                            i18 = -741965284;
                            break;
                        case 212:
                            i18 = 1466466948;
                            break;
                        case 213:
                            i18 = 674078412;
                            break;
                        case 214:
                            i18 = 661013638;
                            break;
                        case 215:
                            i18 = 1124792144;
                            break;
                        case 216:
                            i18 = 1372834490;
                            break;
                        case 217:
                            i18 = 191260423;
                            break;
                        case 218:
                            i18 = 1278847223;
                            break;
                        case 219:
                            i18 = -683169971;
                            break;
                        case 220:
                            i18 = -1788187727;
                            break;
                        case 221:
                            i18 = -1193340682;
                            break;
                        case 222:
                            i18 = 1424911170;
                            break;
                        case 223:
                            i18 = -831120196;
                            break;
                        case 224:
                            i18 = 116523373;
                            break;
                        case 225:
                            i18 = -370436655;
                            break;
                        case 226:
                            i18 = 1857978760;
                            break;
                        case 227:
                            i18 = -2017209584;
                            break;
                        case 228:
                            i18 = 541214799;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i18 = 655179791;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i18 = 415076535;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i18 = -752879102;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i18 = -1608807176;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i18 = 305386686;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i18 = 210106293;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i18 = -580775702;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i18 = 21042140;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i18 = 1546412436;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i18 = -1580433239;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i18 = 1379249633;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i18 = 875515610;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i18 = 1941182850;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i18 = 830604524;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i18 = -1024914631;
                            break;
                        case 244:
                            i18 = 234738517;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i18 = -921112096;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i18 = -1782794573;
                            break;
                        case 247:
                            i18 = -1123997199;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i18 = 695820795;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i18 = -642189067;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i18 = 1259926811;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i18 = 1179620208;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i18 = 92436391;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i18 = 1716295518;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i18 = 2027669626;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i18 = 192095767;
                            break;
                        default:
                            i18 = 830553104;
                            break;
                    }
                    int i20 = i19;
                    i19++;
                    bytes3[i20] = (byte) i18;
                } while (i19 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i21 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i21);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                do {
                    i23 |= bArrDoFinal2[i21 + i22] ^ bArrDigest2[i22];
                    i22++;
                } while (i22 != 32);
                if (i23 == 0) {
                    Object[] objArr2 = new Object[1];
                    f137a = objArr2;
                    int i25 = 0;
                    do {
                        int i26 = i25;
                        int i27 = i25 + 1;
                        int i28 = i27 + 1;
                        int i29 = (bArrDoFinal2[i26] & 255) | ((bArrDoFinal2[i27] & 255) << 8);
                        byte[] bArr2 = new byte[i29];
                        System.arraycopy(bArrDoFinal2, i28, bArr2, 0, i29);
                        i25 = i28 + i29;
                        int i30 = i24;
                        i24++;
                        objArr2[i30] = new String(bArr2, "UTF-8").intern();
                    } while (i25 != i21);
                }
            }

            private static Object a(char c) {
                return ((Object[]) f137a)[c];
            }
        };
        final String str5 = (String) aa((char) 104005636);
        final int i18 = 4;
        eJ = new h(str5, i18) { // from class: a.a.a.b.a.f

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f133a;

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) a((char) (-2005401600));
            }

            static {
                int i19;
                byte[] bytes3 = "´å\u0018§ó\u009by\u0006\u001bÃâW(W¸\u0089÷\u0091\u0011É`7Z=¢$\u001d~Sb\u0005PùZ\u009fê\u0095þ\u0085N".getBytes("ISO_8859_1");
                byte[] bytes4 = "ã¸ÎÃ;P\u008b ".getBytes("ISO_8859_1");
                int i20 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i20] & 255) {
                        case 0:
                            i19 = 102122953;
                            break;
                        case 1:
                            i19 = -35399289;
                            break;
                        case 2:
                            i19 = 1847183465;
                            break;
                        case 3:
                            i19 = -684267544;
                            break;
                        case 4:
                            i19 = -686820307;
                            break;
                        case 5:
                            i19 = -746760783;
                            break;
                        case 6:
                            i19 = -1423822751;
                            break;
                        case 7:
                            i19 = 442872098;
                            break;
                        case 8:
                            i19 = 1322290455;
                            break;
                        case 9:
                            i19 = -673008917;
                            break;
                        case 10:
                            i19 = 1559182348;
                            break;
                        case 11:
                            i19 = -1870310283;
                            break;
                        case 12:
                            i19 = 510842412;
                            break;
                        case 13:
                            i19 = -16613389;
                            break;
                        case 14:
                            i19 = -21985033;
                            break;
                        case 15:
                            i19 = 820196596;
                            break;
                        case 16:
                            i19 = 1499432671;
                            break;
                        case 17:
                            i19 = -655438641;
                            break;
                        case 18:
                            i19 = -1410771210;
                            break;
                        case 19:
                            i19 = -430312284;
                            break;
                        case 20:
                            i19 = -196485378;
                            break;
                        case 21:
                            i19 = 30449279;
                            break;
                        case 22:
                            i19 = 1767880360;
                            break;
                        case 23:
                            i19 = 1680844139;
                            break;
                        case 24:
                            i19 = 412463491;
                            break;
                        case 25:
                            i19 = -1838774514;
                            break;
                        case 26:
                            i19 = -2084431739;
                            break;
                        case 27:
                            i19 = -1686454575;
                            break;
                        case 28:
                            i19 = 388218486;
                            break;
                        case 29:
                            i19 = 1670608300;
                            break;
                        case 30:
                            i19 = -1499156901;
                            break;
                        case 31:
                            i19 = -596964019;
                            break;
                        case 32:
                            i19 = 2112588688;
                            break;
                        case 33:
                            i19 = -230680318;
                            break;
                        case 34:
                            i19 = 411862196;
                            break;
                        case 35:
                            i19 = -353167148;
                            break;
                        case 36:
                            i19 = -2137514977;
                            break;
                        case 37:
                            i19 = -1843240861;
                            break;
                        case 38:
                            i19 = 2010525530;
                            break;
                        case 39:
                            i19 = -450780401;
                            break;
                        case 40:
                            i19 = -405853266;
                            break;
                        case 41:
                            i19 = -1155273392;
                            break;
                        case 42:
                            i19 = 883062249;
                            break;
                        case 43:
                            i19 = 1111641313;
                            break;
                        case 44:
                            i19 = 1528874106;
                            break;
                        case 45:
                            i19 = -10906319;
                            break;
                        case 46:
                            i19 = 634609036;
                            break;
                        case 47:
                            i19 = 399995140;
                            break;
                        case 48:
                            i19 = -2129169459;
                            break;
                        case 49:
                            i19 = 1544240962;
                            break;
                        case 50:
                            i19 = 248019964;
                            break;
                        case 51:
                            i19 = 1408161507;
                            break;
                        case 52:
                            i19 = -306226955;
                            break;
                        case 53:
                            i19 = 1886170897;
                            break;
                        case 54:
                            i19 = -785290194;
                            break;
                        case 55:
                            i19 = -1904885229;
                            break;
                        case 56:
                            i19 = -1669541300;
                            break;
                        case 57:
                            i19 = -711124003;
                            break;
                        case 58:
                            i19 = -1237723344;
                            break;
                        case 59:
                            i19 = 1011383494;
                            break;
                        case 60:
                            i19 = 342990083;
                            break;
                        case 61:
                            i19 = -1769172130;
                            break;
                        case 62:
                            i19 = -1799200066;
                            break;
                        case 63:
                            i19 = 1778673940;
                            break;
                        case 64:
                            i19 = -784756488;
                            break;
                        case 65:
                            i19 = 683909263;
                            break;
                        case 66:
                            i19 = 1133411409;
                            break;
                        case 67:
                            i19 = 560151003;
                            break;
                        case 68:
                            i19 = -88714925;
                            break;
                        case 69:
                            i19 = 1778030741;
                            break;
                        case 70:
                            i19 = 1720114875;
                            break;
                        case 71:
                            i19 = 1566101971;
                            break;
                        case 72:
                            i19 = 1614001255;
                            break;
                        case 73:
                            i19 = -13396244;
                            break;
                        case 74:
                            i19 = 699213119;
                            break;
                        case 75:
                            i19 = 244644024;
                            break;
                        case 76:
                            i19 = 1940166817;
                            break;
                        case 77:
                            i19 = 165873941;
                            break;
                        case 78:
                            i19 = 1398601257;
                            break;
                        case 79:
                            i19 = 1990517196;
                            break;
                        case 80:
                            i19 = 861041586;
                            break;
                        case 81:
                            i19 = -606054939;
                            break;
                        case 82:
                            i19 = 1983608869;
                            break;
                        case 83:
                            i19 = -889184502;
                            break;
                        case 84:
                            i19 = 2035806190;
                            break;
                        case 85:
                            i19 = 345567984;
                            break;
                        case 86:
                            i19 = 704521779;
                            break;
                        case 87:
                            i19 = 370125718;
                            break;
                        case 88:
                            i19 = -1696518460;
                            break;
                        case 89:
                            i19 = 647364289;
                            break;
                        case 90:
                            i19 = -1925301091;
                            break;
                        case 91:
                            i19 = 301263590;
                            break;
                        case 92:
                            i19 = 330479157;
                            break;
                        case 93:
                            i19 = -2062729362;
                            break;
                        case 94:
                            i19 = -367114069;
                            break;
                        case 95:
                            i19 = -624822533;
                            break;
                        case 96:
                            i19 = -954071928;
                            break;
                        case 97:
                            i19 = -751567664;
                            break;
                        case 98:
                            i19 = -270820426;
                            break;
                        case 99:
                            i19 = -483159094;
                            break;
                        case 100:
                            i19 = 616123561;
                            break;
                        case 101:
                            i19 = 597372124;
                            break;
                        case 102:
                            i19 = 1421714786;
                            break;
                        case 103:
                            i19 = 1393592465;
                            break;
                        case 104:
                            i19 = -562957443;
                            break;
                        case 105:
                            i19 = 977396279;
                            break;
                        case 106:
                            i19 = -361661685;
                            break;
                        case 107:
                            i19 = -1738977732;
                            break;
                        case 108:
                            i19 = 1594340385;
                            break;
                        case 109:
                            i19 = -2122055488;
                            break;
                        case 110:
                            i19 = -889188570;
                            break;
                        case 111:
                            i19 = 1739476030;
                            break;
                        case 112:
                            i19 = 2057341369;
                            break;
                        case 113:
                            i19 = -170358286;
                            break;
                        case 114:
                            i19 = -1703813806;
                            break;
                        case 115:
                            i19 = 201462722;
                            break;
                        case 116:
                            i19 = -115094243;
                            break;
                        case 117:
                            i19 = 1202986878;
                            break;
                        case 118:
                            i19 = 1092292230;
                            break;
                        case 119:
                            i19 = -854570774;
                            break;
                        case 120:
                            i19 = 1247617894;
                            break;
                        case 121:
                            i19 = 991530651;
                            break;
                        case 122:
                            i19 = -1732815019;
                            break;
                        case 123:
                            i19 = 1718172642;
                            break;
                        case 124:
                            i19 = -2035409195;
                            break;
                        case 125:
                            i19 = 1521182572;
                            break;
                        case 126:
                            i19 = 1798118597;
                            break;
                        case 127:
                            i19 = 1097685202;
                            break;
                        case 128:
                            i19 = -1914979056;
                            break;
                        case 129:
                            i19 = 900666224;
                            break;
                        case 130:
                            i19 = -1186753718;
                            break;
                        case 131:
                            i19 = 311617242;
                            break;
                        case 132:
                            i19 = -1095554377;
                            break;
                        case 133:
                            i19 = -157098333;
                            break;
                        case 134:
                            i19 = 1913647623;
                            break;
                        case 135:
                            i19 = 17025248;
                            break;
                        case 136:
                            i19 = 672356071;
                            break;
                        case 137:
                            i19 = 1611520840;
                            break;
                        case 138:
                            i19 = -1113987149;
                            break;
                        case 139:
                            i19 = -163038591;
                            break;
                        case 140:
                            i19 = -593535247;
                            break;
                        case 141:
                            i19 = 1883877885;
                            break;
                        case 142:
                            i19 = 1853351287;
                            break;
                        case 143:
                            i19 = -1517374937;
                            break;
                        case 144:
                            i19 = 137878541;
                            break;
                        case 145:
                            i19 = -1334597284;
                            break;
                        case 146:
                            i19 = -1960313619;
                            break;
                        case 147:
                            i19 = 1181772331;
                            break;
                        case 148:
                            i19 = -1214807175;
                            break;
                        case 149:
                            i19 = -1212971976;
                            break;
                        case 150:
                            i19 = -1594731701;
                            break;
                        case 151:
                            i19 = -1726664045;
                            break;
                        case 152:
                            i19 = -1051611108;
                            break;
                        case 153:
                            i19 = -1210319033;
                            break;
                        case 154:
                            i19 = 1936620033;
                            break;
                        case 155:
                            i19 = 948999161;
                            break;
                        case 156:
                            i19 = -1573401216;
                            break;
                        case 157:
                            i19 = 340921624;
                            break;
                        case 158:
                            i19 = -577430417;
                            break;
                        case 159:
                            i19 = 1602053997;
                            break;
                        case 160:
                            i19 = 1075098694;
                            break;
                        case 161:
                            i19 = 2103778877;
                            break;
                        case 162:
                            i19 = 1608242903;
                            break;
                        case 163:
                            i19 = 1635542085;
                            break;
                        case 164:
                            i19 = -1560580495;
                            break;
                        case 165:
                            i19 = -770439574;
                            break;
                        case 166:
                            i19 = -361679845;
                            break;
                        case 167:
                            i19 = 1032669390;
                            break;
                        case 168:
                            i19 = -1319571942;
                            break;
                        case 169:
                            i19 = -169910696;
                            break;
                        case 170:
                            i19 = 1066082434;
                            break;
                        case 171:
                            i19 = -931029788;
                            break;
                        case 172:
                            i19 = -1680948770;
                            break;
                        case 173:
                            i19 = -1056740966;
                            break;
                        case 174:
                            i19 = -1608893753;
                            break;
                        case 175:
                            i19 = 792937823;
                            break;
                        case 176:
                            i19 = -707348621;
                            break;
                        case 177:
                            i19 = 1954601130;
                            break;
                        case 178:
                            i19 = -380048744;
                            break;
                        case 179:
                            i19 = -1785179895;
                            break;
                        case 180:
                            i19 = -2054290103;
                            break;
                        case 181:
                            i19 = 2046624040;
                            break;
                        case 182:
                            i19 = 1943349436;
                            break;
                        case 183:
                            i19 = -1297040963;
                            break;
                        case 184:
                            i19 = 839416202;
                            break;
                        case 185:
                            i19 = 1459050853;
                            break;
                        case 186:
                            i19 = -1056948846;
                            break;
                        case 187:
                            i19 = -933098323;
                            break;
                        case 188:
                            i19 = -93151108;
                            break;
                        case 189:
                            i19 = 1415268261;
                            break;
                        case 190:
                            i19 = -1287647744;
                            break;
                        case 191:
                            i19 = -1480577223;
                            break;
                        case 192:
                            i19 = -1017903520;
                            break;
                        case 193:
                            i19 = 2085791704;
                            break;
                        case 194:
                            i19 = -768500324;
                            break;
                        case 195:
                            i19 = -1795050329;
                            break;
                        case 196:
                            i19 = -391054506;
                            break;
                        case 197:
                            i19 = -642871800;
                            break;
                        case 198:
                            i19 = 562356628;
                            break;
                        case 199:
                            i19 = 1754362007;
                            break;
                        case 200:
                            i19 = 635269794;
                            break;
                        case 201:
                            i19 = -880730855;
                            break;
                        case 202:
                            i19 = -1059709637;
                            break;
                        case 203:
                            i19 = -619296626;
                            break;
                        case 204:
                            i19 = 1825107031;
                            break;
                        case 205:
                            i19 = 1306298326;
                            break;
                        case 206:
                            i19 = -697740403;
                            break;
                        case 207:
                            i19 = 1230334772;
                            break;
                        case 208:
                            i19 = 1621461027;
                            break;
                        case 209:
                            i19 = 727223712;
                            break;
                        case 210:
                            i19 = -504331712;
                            break;
                        case 211:
                            i19 = -1436391009;
                            break;
                        case 212:
                            i19 = -2125813468;
                            break;
                        case 213:
                            i19 = -1824453432;
                            break;
                        case 214:
                            i19 = 936231758;
                            break;
                        case 215:
                            i19 = -506207825;
                            break;
                        case 216:
                            i19 = -539638267;
                            break;
                        case 217:
                            i19 = -748324988;
                            break;
                        case 218:
                            i19 = 214858806;
                            break;
                        case 219:
                            i19 = -269831052;
                            break;
                        case 220:
                            i19 = 1746032507;
                            break;
                        case 221:
                            i19 = 1269448242;
                            break;
                        case 222:
                            i19 = -1502791174;
                            break;
                        case 223:
                            i19 = -570101565;
                            break;
                        case 224:
                            i19 = 2136732765;
                            break;
                        case 225:
                            i19 = -906325574;
                            break;
                        case 226:
                            i19 = 947644004;
                            break;
                        case 227:
                            i19 = 898953504;
                            break;
                        case 228:
                            i19 = 1866210607;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i19 = -1739983551;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i19 = -17796797;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i19 = -1771545020;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i19 = -365478890;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i19 = -1187340952;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i19 = -978707217;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i19 = -711850663;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i19 = -95235959;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i19 = 1140227882;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i19 = 1621490194;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i19 = 1543814576;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i19 = -48700469;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i19 = 35033502;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i19 = 1769825054;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i19 = 572311046;
                            break;
                        case 244:
                            i19 = -2038748021;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i19 = 1951706534;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i19 = -1015979974;
                            break;
                        case 247:
                            i19 = 926441983;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i19 = 1295680693;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i19 = 427427663;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i19 = 166876607;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i19 = -917009032;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i19 = -1231186023;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i19 = 935670130;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i19 = -960272300;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i19 = -741990439;
                            break;
                        default:
                            i19 = 1854661306;
                            break;
                    }
                    int i21 = i20;
                    i20++;
                    bytes3[i21] = (byte) i19;
                } while (i20 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i22 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i22);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                do {
                    i24 |= bArrDoFinal2[i22 + i23] ^ bArrDigest2[i23];
                    i23++;
                } while (i23 != 32);
                if (i24 == 0) {
                    Object[] objArr2 = new Object[1];
                    f133a = objArr2;
                    int i26 = 0;
                    do {
                        int i27 = i26;
                        int i28 = i26 + 1;
                        int i29 = i28 + 1;
                        int i30 = (bArrDoFinal2[i27] & 255) | ((bArrDoFinal2[i28] & 255) << 8);
                        byte[] bArr2 = new byte[i30];
                        System.arraycopy(bArrDoFinal2, i29, bArr2, 0, i30);
                        i26 = i29 + i30;
                        int i31 = i25;
                        i25++;
                        objArr2[i31] = new String(bArr2, "UTF-8").intern();
                    } while (i26 != i22);
                }
            }

            private static Object a(char c) {
                return ((Object[]) f133a)[c];
            }
        };
        final String str6 = (String) aa((char) 1229389829);
        final int i19 = 5;
        eK = new h(str6, i19) { // from class: a.a.a.b.a.e

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f132a;

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) a((char) 208732160);
            }

            static {
                int i20;
                byte[] bytes3 = "1S\u008b±\u001a¦\u001a\u0082mJÒå\u009b\u0002zTÈ\u001e\u0002À\tãi¼ÃÊ\u001bþ!\u00ad\u001fâr\u0085\u0092æhª¤3".getBytes("ISO_8859_1");
                byte[] bytes4 = "<ï\u0007\u0010/Ò\u0012u".getBytes("ISO_8859_1");
                int i21 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i21] & 255) {
                        case 0:
                            i20 = -1988403513;
                            break;
                        case 1:
                            i20 = -1232915245;
                            break;
                        case 2:
                            i20 = -1424580682;
                            break;
                        case 3:
                            i20 = -797622274;
                            break;
                        case 4:
                            i20 = -1795132398;
                            break;
                        case 5:
                            i20 = -1869273344;
                            break;
                        case 6:
                            i20 = -138415702;
                            break;
                        case 7:
                            i20 = -589416832;
                            break;
                        case 8:
                            i20 = 1409469536;
                            break;
                        case 9:
                            i20 = 1393132386;
                            break;
                        case 10:
                            i20 = -394014000;
                            break;
                        case 11:
                            i20 = -1895254459;
                            break;
                        case 12:
                            i20 = -1736734884;
                            break;
                        case 13:
                            i20 = 1712915009;
                            break;
                        case 14:
                            i20 = -2096524101;
                            break;
                        case 15:
                            i20 = 549833983;
                            break;
                        case 16:
                            i20 = -1175665117;
                            break;
                        case 17:
                            i20 = 137283083;
                            break;
                        case 18:
                            i20 = -2122327832;
                            break;
                        case 19:
                            i20 = 1161948983;
                            break;
                        case 20:
                            i20 = 359999536;
                            break;
                        case 21:
                            i20 = -945825163;
                            break;
                        case 22:
                            i20 = -1693247593;
                            break;
                        case 23:
                            i20 = 797800668;
                            break;
                        case 24:
                            i20 = 1635359619;
                            break;
                        case 25:
                            i20 = -1062242300;
                            break;
                        case 26:
                            i20 = -870789257;
                            break;
                        case 27:
                            i20 = -1798084802;
                            break;
                        case 28:
                            i20 = 139728408;
                            break;
                        case 29:
                            i20 = 492043887;
                            break;
                        case 30:
                            i20 = -2001174895;
                            break;
                        case 31:
                            i20 = 621310827;
                            break;
                        case 32:
                            i20 = 859583739;
                            break;
                        case 33:
                            i20 = -1759930792;
                            break;
                        case 34:
                            i20 = -777254514;
                            break;
                        case 35:
                            i20 = -2096655460;
                            break;
                        case 36:
                            i20 = -1836531406;
                            break;
                        case 37:
                            i20 = -1145245820;
                            break;
                        case 38:
                            i20 = 1145390364;
                            break;
                        case 39:
                            i20 = 1118861452;
                            break;
                        case 40:
                            i20 = -2135447175;
                            break;
                        case 41:
                            i20 = 1944687520;
                            break;
                        case 42:
                            i20 = 2105449974;
                            break;
                        case 43:
                            i20 = -470831880;
                            break;
                        case 44:
                            i20 = -1130632217;
                            break;
                        case 45:
                            i20 = -1641236818;
                            break;
                        case 46:
                            i20 = -809945528;
                            break;
                        case 47:
                            i20 = 467616491;
                            break;
                        case 48:
                            i20 = 1793551349;
                            break;
                        case 49:
                            i20 = 1608945735;
                            break;
                        case 50:
                            i20 = 741013870;
                            break;
                        case 51:
                            i20 = 749360689;
                            break;
                        case 52:
                            i20 = 1111546390;
                            break;
                        case 53:
                            i20 = 1477544750;
                            break;
                        case 54:
                            i20 = -802992182;
                            break;
                        case 55:
                            i20 = 818729256;
                            break;
                        case 56:
                            i20 = 91487764;
                            break;
                        case 57:
                            i20 = -178786777;
                            break;
                        case 58:
                            i20 = 1534434124;
                            break;
                        case 59:
                            i20 = 1777078584;
                            break;
                        case 60:
                            i20 = -1353901747;
                            break;
                        case 61:
                            i20 = 2003159293;
                            break;
                        case 62:
                            i20 = 1287958762;
                            break;
                        case 63:
                            i20 = 505186875;
                            break;
                        case 64:
                            i20 = -912900394;
                            break;
                        case 65:
                            i20 = 1408118475;
                            break;
                        case 66:
                            i20 = -631585725;
                            break;
                        case 67:
                            i20 = -751601510;
                            break;
                        case 68:
                            i20 = 1320666273;
                            break;
                        case 69:
                            i20 = -541575872;
                            break;
                        case 70:
                            i20 = -554850447;
                            break;
                        case 71:
                            i20 = -1241309159;
                            break;
                        case 72:
                            i20 = -1981073108;
                            break;
                        case 73:
                            i20 = -596042394;
                            break;
                        case 74:
                            i20 = 1097287733;
                            break;
                        case 75:
                            i20 = 1448303294;
                            break;
                        case 76:
                            i20 = -1358794802;
                            break;
                        case 77:
                            i20 = 1518771303;
                            break;
                        case 78:
                            i20 = 1237762263;
                            break;
                        case 79:
                            i20 = 793726441;
                            break;
                        case 80:
                            i20 = 1052416361;
                            break;
                        case 81:
                            i20 = -1027255965;
                            break;
                        case 82:
                            i20 = -1414631727;
                            break;
                        case 83:
                            i20 = -2109957867;
                            break;
                        case 84:
                            i20 = -911372071;
                            break;
                        case 85:
                            i20 = -1226527056;
                            break;
                        case 86:
                            i20 = 1702357821;
                            break;
                        case 87:
                            i20 = 366960154;
                            break;
                        case 88:
                            i20 = -1334731469;
                            break;
                        case 89:
                            i20 = 893058091;
                            break;
                        case 90:
                            i20 = -1594960583;
                            break;
                        case 91:
                            i20 = 1798429433;
                            break;
                        case 92:
                            i20 = 765101535;
                            break;
                        case 93:
                            i20 = 1470708680;
                            break;
                        case 94:
                            i20 = -2057326538;
                            break;
                        case 95:
                            i20 = -817001228;
                            break;
                        case 96:
                            i20 = 1012177925;
                            break;
                        case 97:
                            i20 = 1930954326;
                            break;
                        case 98:
                            i20 = -508005000;
                            break;
                        case 99:
                            i20 = 2110721574;
                            break;
                        case 100:
                            i20 = -428007177;
                            break;
                        case 101:
                            i20 = -56903331;
                            break;
                        case 102:
                            i20 = 88896774;
                            break;
                        case 103:
                            i20 = 1440557075;
                            break;
                        case 104:
                            i20 = -1381423659;
                            break;
                        case 105:
                            i20 = -1419804568;
                            break;
                        case 106:
                            i20 = 1319481179;
                            break;
                        case 107:
                            i20 = -1181827644;
                            break;
                        case 108:
                            i20 = 1035914748;
                            break;
                        case 109:
                            i20 = -396617431;
                            break;
                        case 110:
                            i20 = 1978257233;
                            break;
                        case 111:
                            i20 = 1123194213;
                            break;
                        case 112:
                            i20 = 1809490566;
                            break;
                        case 113:
                            i20 = -405250452;
                            break;
                        case 114:
                            i20 = 1945723018;
                            break;
                        case 115:
                            i20 = 1991716803;
                            break;
                        case 116:
                            i20 = -613073841;
                            break;
                        case 117:
                            i20 = 1107226578;
                            break;
                        case 118:
                            i20 = -187438153;
                            break;
                        case 119:
                            i20 = 1637881004;
                            break;
                        case 120:
                            i20 = 207328186;
                            break;
                        case 121:
                            i20 = -1732933146;
                            break;
                        case 122:
                            i20 = 1530140284;
                            break;
                        case 123:
                            i20 = -1361486877;
                            break;
                        case 124:
                            i20 = 1078895930;
                            break;
                        case 125:
                            i20 = -1231558769;
                            break;
                        case 126:
                            i20 = -1727856977;
                            break;
                        case 127:
                            i20 = -921609683;
                            break;
                        case 128:
                            i20 = -1387964947;
                            break;
                        case 129:
                            i20 = -1899938831;
                            break;
                        case 130:
                            i20 = 611470219;
                            break;
                        case 131:
                            i20 = -1169446596;
                            break;
                        case 132:
                            i20 = 194353779;
                            break;
                        case 133:
                            i20 = -332624166;
                            break;
                        case 134:
                            i20 = -2139042035;
                            break;
                        case 135:
                            i20 = -304087199;
                            break;
                        case 136:
                            i20 = 1543011464;
                            break;
                        case 137:
                            i20 = 1394978704;
                            break;
                        case 138:
                            i20 = -1851413266;
                            break;
                        case 139:
                            i20 = -1739946099;
                            break;
                        case 140:
                            i20 = 44983362;
                            break;
                        case 141:
                            i20 = 1288267346;
                            break;
                        case 142:
                            i20 = -124107773;
                            break;
                        case 143:
                            i20 = 815445925;
                            break;
                        case 144:
                            i20 = 826260516;
                            break;
                        case 145:
                            i20 = -718463220;
                            break;
                        case 146:
                            i20 = 503020707;
                            break;
                        case 147:
                            i20 = 581486938;
                            break;
                        case 148:
                            i20 = 1504704216;
                            break;
                        case 149:
                            i20 = 229854079;
                            break;
                        case 150:
                            i20 = 1845432383;
                            break;
                        case 151:
                            i20 = 789142740;
                            break;
                        case 152:
                            i20 = -1162387472;
                            break;
                        case 153:
                            i20 = 1469256571;
                            break;
                        case 154:
                            i20 = 1946287901;
                            break;
                        case 155:
                            i20 = 20569680;
                            break;
                        case 156:
                            i20 = 1325034366;
                            break;
                        case 157:
                            i20 = 468660308;
                            break;
                        case 158:
                            i20 = 1317100656;
                            break;
                        case 159:
                            i20 = -2064135501;
                            break;
                        case 160:
                            i20 = -1082437690;
                            break;
                        case 161:
                            i20 = 1614872511;
                            break;
                        case 162:
                            i20 = 358544313;
                            break;
                        case 163:
                            i20 = -866135522;
                            break;
                        case 164:
                            i20 = -974316785;
                            break;
                        case 165:
                            i20 = -996532622;
                            break;
                        case 166:
                            i20 = -899180407;
                            break;
                        case 167:
                            i20 = -1198422187;
                            break;
                        case 168:
                            i20 = 1818079054;
                            break;
                        case 169:
                            i20 = 781201696;
                            break;
                        case 170:
                            i20 = -819388014;
                            break;
                        case 171:
                            i20 = -1855513395;
                            break;
                        case 172:
                            i20 = 790509306;
                            break;
                        case 173:
                            i20 = -2067034102;
                            break;
                        case 174:
                            i20 = 1870808556;
                            break;
                        case 175:
                            i20 = -979877770;
                            break;
                        case 176:
                            i20 = 2049442335;
                            break;
                        case 177:
                            i20 = -445968160;
                            break;
                        case 178:
                            i20 = 641136228;
                            break;
                        case 179:
                            i20 = -694531948;
                            break;
                        case 180:
                            i20 = -1229588237;
                            break;
                        case 181:
                            i20 = 1778128490;
                            break;
                        case 182:
                            i20 = -327688185;
                            break;
                        case 183:
                            i20 = 436146704;
                            break;
                        case 184:
                            i20 = -290920766;
                            break;
                        case 185:
                            i20 = 669494175;
                            break;
                        case 186:
                            i20 = 1056191169;
                            break;
                        case 187:
                            i20 = 1345807272;
                            break;
                        case 188:
                            i20 = 1674537514;
                            break;
                        case 189:
                            i20 = -785756919;
                            break;
                        case 190:
                            i20 = -419900517;
                            break;
                        case 191:
                            i20 = -575363611;
                            break;
                        case 192:
                            i20 = -1349494761;
                            break;
                        case 193:
                            i20 = 1614125233;
                            break;
                        case 194:
                            i20 = -460282897;
                            break;
                        case 195:
                            i20 = -1297005402;
                            break;
                        case 196:
                            i20 = -1912557643;
                            break;
                        case 197:
                            i20 = 540550550;
                            break;
                        case 198:
                            i20 = -1278379433;
                            break;
                        case 199:
                            i20 = 245766068;
                            break;
                        case 200:
                            i20 = 1012700093;
                            break;
                        case 201:
                            i20 = 1241063553;
                            break;
                        case 202:
                            i20 = 999944877;
                            break;
                        case 203:
                            i20 = 1910937218;
                            break;
                        case 204:
                            i20 = -798168930;
                            break;
                        case 205:
                            i20 = 1245346306;
                            break;
                        case 206:
                            i20 = -336577567;
                            break;
                        case 207:
                            i20 = 1363457355;
                            break;
                        case 208:
                            i20 = -1965460641;
                            break;
                        case 209:
                            i20 = -1569865612;
                            break;
                        case 210:
                            i20 = 1548910997;
                            break;
                        case 211:
                            i20 = -935804508;
                            break;
                        case 212:
                            i20 = 1812046639;
                            break;
                        case 213:
                            i20 = -1934297628;
                            break;
                        case 214:
                            i20 = 1311090190;
                            break;
                        case 215:
                            i20 = 1427670917;
                            break;
                        case 216:
                            i20 = 804548300;
                            break;
                        case 217:
                            i20 = 300545683;
                            break;
                        case 218:
                            i20 = -1990765384;
                            break;
                        case 219:
                            i20 = 330079556;
                            break;
                        case 220:
                            i20 = -591275342;
                            break;
                        case 221:
                            i20 = -654554728;
                            break;
                        case 222:
                            i20 = 415542493;
                            break;
                        case 223:
                            i20 = 1412016809;
                            break;
                        case 224:
                            i20 = -1259921186;
                            break;
                        case 225:
                            i20 = 2073977096;
                            break;
                        case 226:
                            i20 = -144240310;
                            break;
                        case 227:
                            i20 = 1920921792;
                            break;
                        case 228:
                            i20 = 1077970981;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i20 = -902253790;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i20 = 195092937;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i20 = -2092270660;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i20 = 922378841;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i20 = -508940921;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i20 = 593234395;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i20 = -1948860133;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i20 = 229426541;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i20 = -574433054;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i20 = -1907829690;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i20 = 1082953299;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i20 = 912519321;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i20 = -186723166;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i20 = -2085922353;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i20 = -1669365666;
                            break;
                        case 244:
                            i20 = -1978566655;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i20 = -522919043;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i20 = 185233835;
                            break;
                        case 247:
                            i20 = 1818919335;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i20 = -956259551;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i20 = 952970548;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i20 = -84208699;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i20 = 852816797;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i20 = 1437243209;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i20 = 734659570;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i20 = 1802467194;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i20 = -1586460143;
                            break;
                        default:
                            i20 = 736967895;
                            break;
                    }
                    int i22 = i21;
                    i21++;
                    bytes3[i22] = (byte) i20;
                } while (i21 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i23 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i23);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                do {
                    i25 |= bArrDoFinal2[i23 + i24] ^ bArrDigest2[i24];
                    i24++;
                } while (i24 != 32);
                if (i25 == 0) {
                    Object[] objArr2 = new Object[1];
                    f132a = objArr2;
                    int i27 = 0;
                    do {
                        int i28 = i27;
                        int i29 = i27 + 1;
                        int i30 = i29 + 1;
                        int i31 = (bArrDoFinal2[i28] & 255) | ((bArrDoFinal2[i29] & 255) << 8);
                        byte[] bArr2 = new byte[i31];
                        System.arraycopy(bArrDoFinal2, i30, bArr2, 0, i31);
                        i27 = i30 + i31;
                        int i32 = i26;
                        i26++;
                        objArr2[i32] = new String(bArr2, "UTF-8").intern();
                    } while (i27 != i23);
                }
            }

            private static Object a(char c) {
                return ((Object[]) f132a)[c];
            }
        };
        final String str7 = (String) aa((char) 1828651014);
        final int i20 = 6;
        eL = new h(str7, i20) { // from class: a.a.a.b.a.d

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f131a;

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) a((char) (-2141782016));
            }

            static {
                int i21;
                byte[] bytes3 = "41\u0098\\½ûP\u001c\u00adU\u009eôÕU&\nð\u0015çÊ?ó|^P!\u0005\u0085b,ÝÆÜ\u009e\t\u0002)Ú\u008b\u008b".getBytes("ISO_8859_1");
                byte[] bytes4 = "S\u000bTÚì\u009b4Ì".getBytes("ISO_8859_1");
                int i22 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i22] & 255) {
                        case 0:
                            i21 = 759063909;
                            break;
                        case 1:
                            i21 = -821523679;
                            break;
                        case 2:
                            i21 = -905905583;
                            break;
                        case 3:
                            i21 = 1996772194;
                            break;
                        case 4:
                            i21 = -1736663829;
                            break;
                        case 5:
                            i21 = -699131758;
                            break;
                        case 6:
                            i21 = 1516344872;
                            break;
                        case 7:
                            i21 = 880227754;
                            break;
                        case 8:
                            i21 = -649254511;
                            break;
                        case 9:
                            i21 = -589012163;
                            break;
                        case 10:
                            i21 = -516462434;
                            break;
                        case 11:
                            i21 = 257415722;
                            break;
                        case 12:
                            i21 = 393662839;
                            break;
                        case 13:
                            i21 = -1233512100;
                            break;
                        case 14:
                            i21 = -1019036349;
                            break;
                        case 15:
                            i21 = -723751834;
                            break;
                        case 16:
                            i21 = -2119871491;
                            break;
                        case 17:
                            i21 = -389207515;
                            break;
                        case 18:
                            i21 = -1841201573;
                            break;
                        case 19:
                            i21 = -680606321;
                            break;
                        case 20:
                            i21 = -1027593364;
                            break;
                        case 21:
                            i21 = -1468507684;
                            break;
                        case 22:
                            i21 = -1865061444;
                            break;
                        case 23:
                            i21 = -1471281610;
                            break;
                        case 24:
                            i21 = -448429674;
                            break;
                        case 25:
                            i21 = -239478301;
                            break;
                        case 26:
                            i21 = -138689709;
                            break;
                        case 27:
                            i21 = -1506386522;
                            break;
                        case 28:
                            i21 = -415588742;
                            break;
                        case 29:
                            i21 = 375503996;
                            break;
                        case 30:
                            i21 = 2000277994;
                            break;
                        case 31:
                            i21 = -31501156;
                            break;
                        case 32:
                            i21 = -930846988;
                            break;
                        case 33:
                            i21 = 1351566317;
                            break;
                        case 34:
                            i21 = 1977942478;
                            break;
                        case 35:
                            i21 = -784116348;
                            break;
                        case 36:
                            i21 = 261079272;
                            break;
                        case 37:
                            i21 = 1416248586;
                            break;
                        case 38:
                            i21 = -316371774;
                            break;
                        case 39:
                            i21 = 1638483047;
                            break;
                        case 40:
                            i21 = -161812321;
                            break;
                        case 41:
                            i21 = -99216024;
                            break;
                        case 42:
                            i21 = -1758082016;
                            break;
                        case 43:
                            i21 = -2037165005;
                            break;
                        case 44:
                            i21 = 1500400012;
                            break;
                        case 45:
                            i21 = 821049217;
                            break;
                        case 46:
                            i21 = -111422987;
                            break;
                        case 47:
                            i21 = -1161529515;
                            break;
                        case 48:
                            i21 = 1550037969;
                            break;
                        case 49:
                            i21 = -972823742;
                            break;
                        case 50:
                            i21 = -227159831;
                            break;
                        case 51:
                            i21 = -104851597;
                            break;
                        case 52:
                            i21 = -1719537523;
                            break;
                        case 53:
                            i21 = -1380339162;
                            break;
                        case 54:
                            i21 = 297756751;
                            break;
                        case 55:
                            i21 = 1564339439;
                            break;
                        case 56:
                            i21 = -991319952;
                            break;
                        case 57:
                            i21 = -2073476913;
                            break;
                        case 58:
                            i21 = 2117662984;
                            break;
                        case 59:
                            i21 = 726017188;
                            break;
                        case 60:
                            i21 = 1830784494;
                            break;
                        case 61:
                            i21 = -1361588050;
                            break;
                        case 62:
                            i21 = -2073725738;
                            break;
                        case 63:
                            i21 = 1443378777;
                            break;
                        case 64:
                            i21 = 60832453;
                            break;
                        case 65:
                            i21 = -1021907737;
                            break;
                        case 66:
                            i21 = -1997643081;
                            break;
                        case 67:
                            i21 = -2101278964;
                            break;
                        case 68:
                            i21 = 2111803103;
                            break;
                        case 69:
                            i21 = -941475214;
                            break;
                        case 70:
                            i21 = -1433005973;
                            break;
                        case 71:
                            i21 = -1691662542;
                            break;
                        case 72:
                            i21 = -1562466211;
                            break;
                        case 73:
                            i21 = 80483640;
                            break;
                        case 74:
                            i21 = -2014636083;
                            break;
                        case 75:
                            i21 = -281074243;
                            break;
                        case 76:
                            i21 = -928987564;
                            break;
                        case 77:
                            i21 = -193156387;
                            break;
                        case 78:
                            i21 = -1800423936;
                            break;
                        case 79:
                            i21 = -1581988010;
                            break;
                        case 80:
                            i21 = 1081651598;
                            break;
                        case 81:
                            i21 = -734028513;
                            break;
                        case 82:
                            i21 = 320514756;
                            break;
                        case 83:
                            i21 = -1022419808;
                            break;
                        case 84:
                            i21 = -1364362878;
                            break;
                        case 85:
                            i21 = -178750418;
                            break;
                        case 86:
                            i21 = -180453184;
                            break;
                        case 87:
                            i21 = 1126890875;
                            break;
                        case 88:
                            i21 = -762407681;
                            break;
                        case 89:
                            i21 = -1923712245;
                            break;
                        case 90:
                            i21 = -1371564880;
                            break;
                        case 91:
                            i21 = 178827889;
                            break;
                        case 92:
                            i21 = -184759989;
                            break;
                        case 93:
                            i21 = 1059345403;
                            break;
                        case 94:
                            i21 = -791663430;
                            break;
                        case 95:
                            i21 = -901494778;
                            break;
                        case 96:
                            i21 = -34710374;
                            break;
                        case 97:
                            i21 = -283564084;
                            break;
                        case 98:
                            i21 = 1944938483;
                            break;
                        case 99:
                            i21 = -1332520944;
                            break;
                        case 100:
                            i21 = -1698010278;
                            break;
                        case 101:
                            i21 = -451161793;
                            break;
                        case 102:
                            i21 = -548472655;
                            break;
                        case 103:
                            i21 = 1961174343;
                            break;
                        case 104:
                            i21 = -2132770742;
                            break;
                        case 105:
                            i21 = -1992682959;
                            break;
                        case 106:
                            i21 = 1369887237;
                            break;
                        case 107:
                            i21 = 1517041588;
                            break;
                        case 108:
                            i21 = -1644253200;
                            break;
                        case 109:
                            i21 = -1389799523;
                            break;
                        case 110:
                            i21 = -1695723716;
                            break;
                        case 111:
                            i21 = -1213805384;
                            break;
                        case 112:
                            i21 = 1987695865;
                            break;
                        case 113:
                            i21 = -532727482;
                            break;
                        case 114:
                            i21 = 1204384314;
                            break;
                        case 115:
                            i21 = -1922181687;
                            break;
                        case 116:
                            i21 = 1495322665;
                            break;
                        case 117:
                            i21 = -2016683241;
                            break;
                        case 118:
                            i21 = -1343470650;
                            break;
                        case 119:
                            i21 = 359158966;
                            break;
                        case 120:
                            i21 = -540229072;
                            break;
                        case 121:
                            i21 = -1281311022;
                            break;
                        case 122:
                            i21 = 187790884;
                            break;
                        case 123:
                            i21 = 1394295770;
                            break;
                        case 124:
                            i21 = 600679723;
                            break;
                        case 125:
                            i21 = -97334185;
                            break;
                        case 126:
                            i21 = -540617762;
                            break;
                        case 127:
                            i21 = 1806462615;
                            break;
                        case 128:
                            i21 = 1905516179;
                            break;
                        case 129:
                            i21 = 695112985;
                            break;
                        case 130:
                            i21 = 2042564760;
                            break;
                        case 131:
                            i21 = 1223744455;
                            break;
                        case 132:
                            i21 = 1139576468;
                            break;
                        case 133:
                            i21 = -1522398571;
                            break;
                        case 134:
                            i21 = 1905004022;
                            break;
                        case 135:
                            i21 = 717597715;
                            break;
                        case 136:
                            i21 = 506445921;
                            break;
                        case 137:
                            i21 = -1018216626;
                            break;
                        case 138:
                            i21 = -1909999539;
                            break;
                        case 139:
                            i21 = -1069770846;
                            break;
                        case 140:
                            i21 = 186433691;
                            break;
                        case 141:
                            i21 = -126884297;
                            break;
                        case 142:
                            i21 = -126750069;
                            break;
                        case 143:
                            i21 = 252927473;
                            break;
                        case 144:
                            i21 = 890386285;
                            break;
                        case 145:
                            i21 = -387343479;
                            break;
                        case 146:
                            i21 = -490913627;
                            break;
                        case 147:
                            i21 = 1434446334;
                            break;
                        case 148:
                            i21 = 823449921;
                            break;
                        case 149:
                            i21 = 1269774409;
                            break;
                        case 150:
                            i21 = -1863633968;
                            break;
                        case 151:
                            i21 = -1764692177;
                            break;
                        case 152:
                            i21 = 972079732;
                            break;
                        case 153:
                            i21 = -2079605360;
                            break;
                        case 154:
                            i21 = 1578415608;
                            break;
                        case 155:
                            i21 = 821900679;
                            break;
                        case 156:
                            i21 = 418302090;
                            break;
                        case 157:
                            i21 = 265782649;
                            break;
                        case 158:
                            i21 = -1278624643;
                            break;
                        case 159:
                            i21 = -1640370023;
                            break;
                        case 160:
                            i21 = -950508259;
                            break;
                        case 161:
                            i21 = -1558127197;
                            break;
                        case 162:
                            i21 = 1471614722;
                            break;
                        case 163:
                            i21 = -195900866;
                            break;
                        case 164:
                            i21 = -1264975343;
                            break;
                        case 165:
                            i21 = -2126696031;
                            break;
                        case 166:
                            i21 = 1714949671;
                            break;
                        case 167:
                            i21 = 1107594607;
                            break;
                        case 168:
                            i21 = -377700052;
                            break;
                        case 169:
                            i21 = 1455969964;
                            break;
                        case 170:
                            i21 = 1581627907;
                            break;
                        case 171:
                            i21 = 860190034;
                            break;
                        case 172:
                            i21 = 653134710;
                            break;
                        case 173:
                            i21 = 1282131174;
                            break;
                        case 174:
                            i21 = -594318622;
                            break;
                        case 175:
                            i21 = 1718923976;
                            break;
                        case 176:
                            i21 = 1599899765;
                            break;
                        case 177:
                            i21 = 127905077;
                            break;
                        case 178:
                            i21 = -876813474;
                            break;
                        case 179:
                            i21 = 941400709;
                            break;
                        case 180:
                            i21 = 437733654;
                            break;
                        case 181:
                            i21 = -516668603;
                            break;
                        case 182:
                            i21 = -1653552725;
                            break;
                        case 183:
                            i21 = 126464542;
                            break;
                        case 184:
                            i21 = 429209680;
                            break;
                        case 185:
                            i21 = 1368502997;
                            break;
                        case 186:
                            i21 = 2143132584;
                            break;
                        case 187:
                            i21 = -1104015886;
                            break;
                        case 188:
                            i21 = -44553189;
                            break;
                        case 189:
                            i21 = -998142803;
                            break;
                        case 190:
                            i21 = -782849317;
                            break;
                        case 191:
                            i21 = -989300610;
                            break;
                        case 192:
                            i21 = 528492896;
                            break;
                        case 193:
                            i21 = 171748224;
                            break;
                        case 194:
                            i21 = 1795804347;
                            break;
                        case 195:
                            i21 = 1066860760;
                            break;
                        case 196:
                            i21 = 39364359;
                            break;
                        case 197:
                            i21 = 228905943;
                            break;
                        case 198:
                            i21 = -1292522369;
                            break;
                        case 199:
                            i21 = -211526719;
                            break;
                        case 200:
                            i21 = -1133317870;
                            break;
                        case 201:
                            i21 = 2017563047;
                            break;
                        case 202:
                            i21 = 312212506;
                            break;
                        case 203:
                            i21 = 1827743598;
                            break;
                        case 204:
                            i21 = -1082264603;
                            break;
                        case 205:
                            i21 = 1611407807;
                            break;
                        case 206:
                            i21 = 48887064;
                            break;
                        case 207:
                            i21 = -657954114;
                            break;
                        case 208:
                            i21 = 2017266531;
                            break;
                        case 209:
                            i21 = -376546336;
                            break;
                        case 210:
                            i21 = -737879457;
                            break;
                        case 211:
                            i21 = 1760619945;
                            break;
                        case 212:
                            i21 = -771446750;
                            break;
                        case 213:
                            i21 = 513075800;
                            break;
                        case 214:
                            i21 = -112234317;
                            break;
                        case 215:
                            i21 = -1547476602;
                            break;
                        case 216:
                            i21 = -415442387;
                            break;
                        case 217:
                            i21 = -956998776;
                            break;
                        case 218:
                            i21 = 2147001860;
                            break;
                        case 219:
                            i21 = 1795387405;
                            break;
                        case 220:
                            i21 = -1210638407;
                            break;
                        case 221:
                            i21 = 1240249594;
                            break;
                        case 222:
                            i21 = 1857214433;
                            break;
                        case 223:
                            i21 = 391649455;
                            break;
                        case 224:
                            i21 = -811206642;
                            break;
                        case 225:
                            i21 = -73159177;
                            break;
                        case 226:
                            i21 = -751410373;
                            break;
                        case 227:
                            i21 = 2132933956;
                            break;
                        case 228:
                            i21 = 1582968853;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i21 = 2008139043;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i21 = -584479310;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i21 = -562786503;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i21 = 2060636853;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i21 = 122204224;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i21 = 1899157204;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i21 = 853616234;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i21 = -1867894244;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i21 = -1807355445;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i21 = 1771718372;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i21 = -149846456;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i21 = 1253807692;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i21 = 1509987786;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i21 = 1194417016;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i21 = 572612057;
                            break;
                        case 244:
                            i21 = -2063444977;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i21 = -1383766532;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i21 = 1551927305;
                            break;
                        case 247:
                            i21 = -1417893501;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i21 = -722700349;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i21 = -1454114204;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i21 = -1447786188;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i21 = -2147276077;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i21 = 1179141356;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i21 = -657223063;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i21 = 1354034964;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i21 = 512705025;
                            break;
                        default:
                            i21 = -711642258;
                            break;
                    }
                    int i23 = i22;
                    i22++;
                    bytes3[i23] = (byte) i21;
                } while (i22 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i24 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i24);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                do {
                    i26 |= bArrDoFinal2[i24 + i25] ^ bArrDigest2[i25];
                    i25++;
                } while (i25 != 32);
                if (i26 == 0) {
                    Object[] objArr2 = new Object[1];
                    f131a = objArr2;
                    int i28 = 0;
                    do {
                        int i29 = i28;
                        int i30 = i28 + 1;
                        int i31 = i30 + 1;
                        int i32 = (bArrDoFinal2[i29] & 255) | ((bArrDoFinal2[i30] & 255) << 8);
                        byte[] bArr2 = new byte[i32];
                        System.arraycopy(bArrDoFinal2, i31, bArr2, 0, i32);
                        i28 = i31 + i32;
                        int i33 = i27;
                        i27++;
                        objArr2[i33] = new String(bArr2, "UTF-8").intern();
                    } while (i28 != i24);
                }
            }

            private static Object a(char c) {
                return ((Object[]) f131a)[c];
            }
        };
        final String str8 = (String) aa((char) 214761479);
        final int i21 = 7;
        eM = new h(str8, i21) { // from class: a.a.a.b.a.a

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f68a;

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) k((char) (-647364608));
            }

            static {
                int i22;
                byte[] bytes3 = "\u009e\u001e`£]áu\u0010áX\u0083\u0089¼4ls øÐ-6\u008a\u0011q\u000eÑ\u001a1%>'\u0019¢h#&¼CÄ:".getBytes("ISO_8859_1");
                byte[] bytes4 = "\u0018\bâô¸ë\u000b'".getBytes("ISO_8859_1");
                int i23 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i23] & 255) {
                        case 0:
                            i22 = 1758190931;
                            break;
                        case 1:
                            i22 = 1389114944;
                            break;
                        case 2:
                            i22 = 1032290747;
                            break;
                        case 3:
                            i22 = 94321278;
                            break;
                        case 4:
                            i22 = -2024795608;
                            break;
                        case 5:
                            i22 = -102120195;
                            break;
                        case 6:
                            i22 = -1915311497;
                            break;
                        case 7:
                            i22 = -991871856;
                            break;
                        case 8:
                            i22 = 849082729;
                            break;
                        case 9:
                            i22 = -1565377747;
                            break;
                        case 10:
                            i22 = -1961047864;
                            break;
                        case 11:
                            i22 = -1928153272;
                            break;
                        case 12:
                            i22 = -130462451;
                            break;
                        case 13:
                            i22 = -971176710;
                            break;
                        case 14:
                            i22 = -1812704742;
                            break;
                        case 15:
                            i22 = -932370695;
                            break;
                        case 16:
                            i22 = 520746921;
                            break;
                        case 17:
                            i22 = 291095217;
                            break;
                        case 18:
                            i22 = 1695491894;
                            break;
                        case 19:
                            i22 = -1511172552;
                            break;
                        case 20:
                            i22 = -613005921;
                            break;
                        case 21:
                            i22 = -1274861198;
                            break;
                        case 22:
                            i22 = -980189686;
                            break;
                        case 23:
                            i22 = 173498175;
                            break;
                        case 24:
                            i22 = -1507551918;
                            break;
                        case 25:
                            i22 = -530336822;
                            break;
                        case 26:
                            i22 = -1262376276;
                            break;
                        case 27:
                            i22 = 1423260628;
                            break;
                        case 28:
                            i22 = 709695634;
                            break;
                        case 29:
                            i22 = 2007837015;
                            break;
                        case 30:
                            i22 = 1464431733;
                            break;
                        case 31:
                            i22 = -1096644227;
                            break;
                        case 32:
                            i22 = -422481242;
                            break;
                        case 33:
                            i22 = -1433384049;
                            break;
                        case 34:
                            i22 = -705886450;
                            break;
                        case 35:
                            i22 = 1329488919;
                            break;
                        case 36:
                            i22 = -2023137596;
                            break;
                        case 37:
                            i22 = 431100705;
                            break;
                        case 38:
                            i22 = 108691755;
                            break;
                        case 39:
                            i22 = 46562804;
                            break;
                        case 40:
                            i22 = -692939815;
                            break;
                        case 41:
                            i22 = -45062713;
                            break;
                        case 42:
                            i22 = -1559966348;
                            break;
                        case 43:
                            i22 = 1420609260;
                            break;
                        case 44:
                            i22 = 939758843;
                            break;
                        case 45:
                            i22 = 1480596582;
                            break;
                        case 46:
                            i22 = 1154960564;
                            break;
                        case 47:
                            i22 = 137063587;
                            break;
                        case 48:
                            i22 = -305777391;
                            break;
                        case 49:
                            i22 = -997536159;
                            break;
                        case 50:
                            i22 = -2010685471;
                            break;
                        case 51:
                            i22 = -940511196;
                            break;
                        case 52:
                            i22 = 941088334;
                            break;
                        case 53:
                            i22 = 261273931;
                            break;
                        case 54:
                            i22 = 373422815;
                            break;
                        case 55:
                            i22 = 968396145;
                            break;
                        case 56:
                            i22 = 213580635;
                            break;
                        case 57:
                            i22 = 1963436214;
                            break;
                        case 58:
                            i22 = -1256015494;
                            break;
                        case 59:
                            i22 = -148813566;
                            break;
                        case 60:
                            i22 = -565833242;
                            break;
                        case 61:
                            i22 = -1419784566;
                            break;
                        case 62:
                            i22 = 2017796103;
                            break;
                        case 63:
                            i22 = -1252499819;
                            break;
                        case 64:
                            i22 = -2110627648;
                            break;
                        case 65:
                            i22 = 1043586846;
                            break;
                        case 66:
                            i22 = 1314393971;
                            break;
                        case 67:
                            i22 = -682503167;
                            break;
                        case 68:
                            i22 = -1120594111;
                            break;
                        case 69:
                            i22 = -2096240234;
                            break;
                        case 70:
                            i22 = 629572994;
                            break;
                        case 71:
                            i22 = -325814714;
                            break;
                        case 72:
                            i22 = -1603568299;
                            break;
                        case 73:
                            i22 = 808365576;
                            break;
                        case 74:
                            i22 = -343393924;
                            break;
                        case 75:
                            i22 = -682849450;
                            break;
                        case 76:
                            i22 = -1852598375;
                            break;
                        case 77:
                            i22 = -1429893137;
                            break;
                        case 78:
                            i22 = -1428179868;
                            break;
                        case 79:
                            i22 = -1045764730;
                            break;
                        case 80:
                            i22 = 1242571496;
                            break;
                        case 81:
                            i22 = 793982161;
                            break;
                        case 82:
                            i22 = -892148018;
                            break;
                        case 83:
                            i22 = -758364246;
                            break;
                        case 84:
                            i22 = 353368854;
                            break;
                        case 85:
                            i22 = 867145769;
                            break;
                        case 86:
                            i22 = 252076164;
                            break;
                        case 87:
                            i22 = 12526512;
                            break;
                        case 88:
                            i22 = 975060129;
                            break;
                        case 89:
                            i22 = -1028647331;
                            break;
                        case 90:
                            i22 = -579686021;
                            break;
                        case 91:
                            i22 = 503068924;
                            break;
                        case 92:
                            i22 = 2145499054;
                            break;
                        case 93:
                            i22 = 234004048;
                            break;
                        case 94:
                            i22 = -1058105621;
                            break;
                        case 95:
                            i22 = -1492610058;
                            break;
                        case 96:
                            i22 = -1876457013;
                            break;
                        case 97:
                            i22 = 1193228519;
                            break;
                        case 98:
                            i22 = 989851946;
                            break;
                        case 99:
                            i22 = 389935352;
                            break;
                        case 100:
                            i22 = 1539173948;
                            break;
                        case 101:
                            i22 = -1086229057;
                            break;
                        case 102:
                            i22 = 475053361;
                            break;
                        case 103:
                            i22 = 69243349;
                            break;
                        case 104:
                            i22 = 1466016131;
                            break;
                        case 105:
                            i22 = -722502729;
                            break;
                        case 106:
                            i22 = -1757123578;
                            break;
                        case 107:
                            i22 = -1418201543;
                            break;
                        case 108:
                            i22 = 206658628;
                            break;
                        case 109:
                            i22 = -385041188;
                            break;
                        case 110:
                            i22 = -1761775933;
                            break;
                        case 111:
                            i22 = 1674712135;
                            break;
                        case 112:
                            i22 = 1413499965;
                            break;
                        case 113:
                            i22 = 844273941;
                            break;
                        case 114:
                            i22 = 233426210;
                            break;
                        case 115:
                            i22 = -1083247524;
                            break;
                        case 116:
                            i22 = 446273059;
                            break;
                        case 117:
                            i22 = 698971696;
                            break;
                        case 118:
                            i22 = -1796664634;
                            break;
                        case 119:
                            i22 = -1727209953;
                            break;
                        case 120:
                            i22 = 1637100142;
                            break;
                        case 121:
                            i22 = -2130639902;
                            break;
                        case 122:
                            i22 = -158536133;
                            break;
                        case 123:
                            i22 = 2129358265;
                            break;
                        case 124:
                            i22 = -508061396;
                            break;
                        case 125:
                            i22 = 1006549641;
                            break;
                        case 126:
                            i22 = -199666702;
                            break;
                        case 127:
                            i22 = 1960721868;
                            break;
                        case 128:
                            i22 = 191341662;
                            break;
                        case 129:
                            i22 = -238691339;
                            break;
                        case 130:
                            i22 = 2063595241;
                            break;
                        case 131:
                            i22 = 682493560;
                            break;
                        case 132:
                            i22 = -1256871573;
                            break;
                        case 133:
                            i22 = 1502374695;
                            break;
                        case 134:
                            i22 = -1663146484;
                            break;
                        case 135:
                            i22 = -292463662;
                            break;
                        case 136:
                            i22 = -485213598;
                            break;
                        case 137:
                            i22 = -1394281885;
                            break;
                        case 138:
                            i22 = 1489321890;
                            break;
                        case 139:
                            i22 = 208952878;
                            break;
                        case 140:
                            i22 = -117801520;
                            break;
                        case 141:
                            i22 = -891484151;
                            break;
                        case 142:
                            i22 = -972942056;
                            break;
                        case 143:
                            i22 = -2074534353;
                            break;
                        case 144:
                            i22 = 1028265320;
                            break;
                        case 145:
                            i22 = 1250747802;
                            break;
                        case 146:
                            i22 = -1911744626;
                            break;
                        case 147:
                            i22 = 378566477;
                            break;
                        case 148:
                            i22 = -270286968;
                            break;
                        case 149:
                            i22 = 1119128192;
                            break;
                        case 150:
                            i22 = 668378818;
                            break;
                        case 151:
                            i22 = 639998782;
                            break;
                        case 152:
                            i22 = -1476138050;
                            break;
                        case 153:
                            i22 = -1429784301;
                            break;
                        case 154:
                            i22 = -1312800283;
                            break;
                        case 155:
                            i22 = 1926540993;
                            break;
                        case 156:
                            i22 = 809622939;
                            break;
                        case 157:
                            i22 = 411978132;
                            break;
                        case 158:
                            i22 = 206540105;
                            break;
                        case 159:
                            i22 = -830008687;
                            break;
                        case 160:
                            i22 = 1805729398;
                            break;
                        case 161:
                            i22 = -1197960187;
                            break;
                        case 162:
                            i22 = 1566661293;
                            break;
                        case 163:
                            i22 = -2032777581;
                            break;
                        case 164:
                            i22 = -814800281;
                            break;
                        case 165:
                            i22 = -1220803995;
                            break;
                        case 166:
                            i22 = 93188019;
                            break;
                        case 167:
                            i22 = -943684457;
                            break;
                        case 168:
                            i22 = -677324047;
                            break;
                        case 169:
                            i22 = -1472003546;
                            break;
                        case 170:
                            i22 = 1590623284;
                            break;
                        case 171:
                            i22 = -1043825883;
                            break;
                        case 172:
                            i22 = 1341925967;
                            break;
                        case 173:
                            i22 = -1665671771;
                            break;
                        case 174:
                            i22 = 394982382;
                            break;
                        case 175:
                            i22 = 2104217169;
                            break;
                        case 176:
                            i22 = -256528206;
                            break;
                        case 177:
                            i22 = -1931720876;
                            break;
                        case 178:
                            i22 = 1597029284;
                            break;
                        case 179:
                            i22 = -2039336571;
                            break;
                        case 180:
                            i22 = 1252760603;
                            break;
                        case 181:
                            i22 = 410750192;
                            break;
                        case 182:
                            i22 = 1288300256;
                            break;
                        case 183:
                            i22 = -1521394144;
                            break;
                        case 184:
                            i22 = 1395653516;
                            break;
                        case 185:
                            i22 = -1247132305;
                            break;
                        case 186:
                            i22 = 1268313995;
                            break;
                        case 187:
                            i22 = -1040176925;
                            break;
                        case 188:
                            i22 = -1699267350;
                            break;
                        case 189:
                            i22 = -1913751593;
                            break;
                        case 190:
                            i22 = 20720131;
                            break;
                        case 191:
                            i22 = 2085974020;
                            break;
                        case 192:
                            i22 = -1040927207;
                            break;
                        case 193:
                            i22 = 536310401;
                            break;
                        case 194:
                            i22 = 321212927;
                            break;
                        case 195:
                            i22 = -1732918001;
                            break;
                        case 196:
                            i22 = -1892136738;
                            break;
                        case 197:
                            i22 = 1622997203;
                            break;
                        case 198:
                            i22 = -1446969790;
                            break;
                        case 199:
                            i22 = -828579310;
                            break;
                        case 200:
                            i22 = -411212432;
                            break;
                        case 201:
                            i22 = 1850825146;
                            break;
                        case 202:
                            i22 = 1034445453;
                            break;
                        case 203:
                            i22 = -272733133;
                            break;
                        case 204:
                            i22 = 1154295254;
                            break;
                        case 205:
                            i22 = -651515876;
                            break;
                        case 206:
                            i22 = -2115302216;
                            break;
                        case 207:
                            i22 = -2075422210;
                            break;
                        case 208:
                            i22 = 1134176709;
                            break;
                        case 209:
                            i22 = 1113796523;
                            break;
                        case 210:
                            i22 = 1965401760;
                            break;
                        case 211:
                            i22 = -2120127799;
                            break;
                        case 212:
                            i22 = -740924576;
                            break;
                        case 213:
                            i22 = 1051835567;
                            break;
                        case 214:
                            i22 = 1425395820;
                            break;
                        case 215:
                            i22 = 1987988892;
                            break;
                        case 216:
                            i22 = 502277839;
                            break;
                        case 217:
                            i22 = -1965130752;
                            break;
                        case 218:
                            i22 = 1537913164;
                            break;
                        case 219:
                            i22 = -1726322377;
                            break;
                        case 220:
                            i22 = 1894056536;
                            break;
                        case 221:
                            i22 = 528577229;
                            break;
                        case 222:
                            i22 = -1978350404;
                            break;
                        case 223:
                            i22 = 1650611847;
                            break;
                        case 224:
                            i22 = -1704050792;
                            break;
                        case 225:
                            i22 = 1394854495;
                            break;
                        case 226:
                            i22 = -296812494;
                            break;
                        case 227:
                            i22 = -2074575891;
                            break;
                        case 228:
                            i22 = -164357160;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i22 = 1001228981;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i22 = -1215927990;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i22 = -359895463;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i22 = -1171123484;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i22 = -425890648;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i22 = 1164223197;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i22 = 1357230608;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i22 = -1907898774;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i22 = -752822115;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i22 = 1125455194;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i22 = -1192133986;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i22 = 681007883;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i22 = -1510059211;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i22 = -1188841875;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i22 = 1723419717;
                            break;
                        case 244:
                            i22 = 1628135613;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i22 = 631560871;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i22 = 32479219;
                            break;
                        case 247:
                            i22 = -31280007;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i22 = 829133114;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i22 = -1059654950;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i22 = 1364898551;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i22 = 657876291;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i22 = 906564059;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i22 = -862950371;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i22 = 1560521855;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i22 = -1129355244;
                            break;
                        default:
                            i22 = 578805810;
                            break;
                    }
                    int i24 = i23;
                    i23++;
                    bytes3[i24] = (byte) i22;
                } while (i23 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i25 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i25);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                do {
                    i27 |= bArrDoFinal2[i25 + i26] ^ bArrDigest2[i26];
                    i26++;
                } while (i26 != 32);
                if (i27 == 0) {
                    Object[] objArr2 = new Object[1];
                    f68a = objArr2;
                    int i29 = 0;
                    do {
                        int i30 = i29;
                        int i31 = i29 + 1;
                        int i32 = i31 + 1;
                        int i33 = (bArrDoFinal2[i30] & 255) | ((bArrDoFinal2[i31] & 255) << 8);
                        byte[] bArr2 = new byte[i33];
                        System.arraycopy(bArrDoFinal2, i32, bArr2, 0, i33);
                        i29 = i32 + i33;
                        int i34 = i28;
                        i28++;
                        objArr2[i34] = new String(bArr2, "UTF-8").intern();
                    } while (i29 != i25);
                }
            }

            private static Object k(char c) {
                return ((Object[]) f68a)[c];
            }
        };
        final String str9 = (String) aa((char) (-1652424696));
        final int i22 = 8;
        eN = new h(str9, i22) { // from class: a.a.a.b.a.l

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static Object f138a;

            /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/l$G.class */
            public interface G extends AbstractC0198c.InterfaceC0003c, a.a.a.a.b.c.e.mx {
                public static final short eG = -1468;
                public static final long eE = 7940079483077831746L;
                public static final int eF = 810473990;
                public static final short eH = 3028;

                double eC(long j);

                char eA();

                void eB();

                static long eD(float f, char c, int i) {
                    new C.m().lh();
                    return B.v.iZ;
                }
            }

            @Override // a.a.a.b.a.h
            public String j() {
                return (String) a((char) (-1326776320));
            }

            static {
                int i23;
                byte[] bytes3 = "¹¥~³\u009aãG¦z\u00840\u008a\t?(û\u001a®±8ÁYÙ-éãèÈOqªè[}pù8]`ð".getBytes("ISO_8859_1");
                byte[] bytes4 = "5½ÛêZXV3".getBytes("ISO_8859_1");
                int i24 = 0;
                int length3 = bytes3.length;
                do {
                    switch (bytes3[i24] & 255) {
                        case 0:
                            i23 = -1837840712;
                            break;
                        case 1:
                            i23 = 971689431;
                            break;
                        case 2:
                            i23 = 1970201397;
                            break;
                        case 3:
                            i23 = -1491383626;
                            break;
                        case 4:
                            i23 = 1909693563;
                            break;
                        case 5:
                            i23 = -2146174083;
                            break;
                        case 6:
                            i23 = 292822025;
                            break;
                        case 7:
                            i23 = -1885344042;
                            break;
                        case 8:
                            i23 = -1418387072;
                            break;
                        case 9:
                            i23 = 567978748;
                            break;
                        case 10:
                            i23 = 1455435945;
                            break;
                        case 11:
                            i23 = 1788591787;
                            break;
                        case 12:
                            i23 = 1839775452;
                            break;
                        case 13:
                            i23 = -673821253;
                            break;
                        case 14:
                            i23 = -267382320;
                            break;
                        case 15:
                            i23 = -1013499647;
                            break;
                        case 16:
                            i23 = -1983756049;
                            break;
                        case 17:
                            i23 = 1013440000;
                            break;
                        case 18:
                            i23 = -1640748794;
                            break;
                        case 19:
                            i23 = 689473591;
                            break;
                        case 20:
                            i23 = 1447757684;
                            break;
                        case 21:
                            i23 = -2121846632;
                            break;
                        case 22:
                            i23 = -578567470;
                            break;
                        case 23:
                            i23 = 1248496230;
                            break;
                        case 24:
                            i23 = -1088713845;
                            break;
                        case 25:
                            i23 = 16651197;
                            break;
                        case 26:
                            i23 = 1353434781;
                            break;
                        case 27:
                            i23 = -289093653;
                            break;
                        case 28:
                            i23 = 1893881428;
                            break;
                        case 29:
                            i23 = 1997626823;
                            break;
                        case 30:
                            i23 = 47793163;
                            break;
                        case 31:
                            i23 = -1767598318;
                            break;
                        case 32:
                            i23 = 125135377;
                            break;
                        case 33:
                            i23 = 788871492;
                            break;
                        case 34:
                            i23 = -1807445871;
                            break;
                        case 35:
                            i23 = -663295902;
                            break;
                        case 36:
                            i23 = -1148508395;
                            break;
                        case 37:
                            i23 = -504676103;
                            break;
                        case 38:
                            i23 = 153745469;
                            break;
                        case 39:
                            i23 = 934630713;
                            break;
                        case 40:
                            i23 = 257497154;
                            break;
                        case 41:
                            i23 = -2013381884;
                            break;
                        case 42:
                            i23 = -125217717;
                            break;
                        case 43:
                            i23 = -124746952;
                            break;
                        case 44:
                            i23 = 543006125;
                            break;
                        case 45:
                            i23 = -55010570;
                            break;
                        case 46:
                            i23 = 2111176520;
                            break;
                        case 47:
                            i23 = 627899865;
                            break;
                        case 48:
                            i23 = 1770228086;
                            break;
                        case 49:
                            i23 = -2096102711;
                            break;
                        case 50:
                            i23 = -1688934555;
                            break;
                        case 51:
                            i23 = -300482527;
                            break;
                        case 52:
                            i23 = 572334043;
                            break;
                        case 53:
                            i23 = -216961211;
                            break;
                        case 54:
                            i23 = -1300312166;
                            break;
                        case 55:
                            i23 = -1109073560;
                            break;
                        case 56:
                            i23 = -433711856;
                            break;
                        case 57:
                            i23 = 2042549433;
                            break;
                        case 58:
                            i23 = -1466369204;
                            break;
                        case 59:
                            i23 = -716760905;
                            break;
                        case 60:
                            i23 = -1189971454;
                            break;
                        case 61:
                            i23 = 1086866183;
                            break;
                        case 62:
                            i23 = 135711367;
                            break;
                        case 63:
                            i23 = 130026196;
                            break;
                        case 64:
                            i23 = -1469405404;
                            break;
                        case 65:
                            i23 = 1254617555;
                            break;
                        case 66:
                            i23 = -2021980667;
                            break;
                        case 67:
                            i23 = 405609391;
                            break;
                        case 68:
                            i23 = -1529700991;
                            break;
                        case 69:
                            i23 = 592030659;
                            break;
                        case 70:
                            i23 = 1821895750;
                            break;
                        case 71:
                            i23 = 1575857825;
                            break;
                        case 72:
                            i23 = -1994556391;
                            break;
                        case 73:
                            i23 = 1432064044;
                            break;
                        case 74:
                            i23 = 595145025;
                            break;
                        case 75:
                            i23 = 755764601;
                            break;
                        case 76:
                            i23 = -1913396581;
                            break;
                        case 77:
                            i23 = -1460721396;
                            break;
                        case 78:
                            i23 = 1932756986;
                            break;
                        case 79:
                            i23 = 1700229161;
                            break;
                        case 80:
                            i23 = -1885440365;
                            break;
                        case 81:
                            i23 = -64019654;
                            break;
                        case 82:
                            i23 = 612983746;
                            break;
                        case 83:
                            i23 = 2141032106;
                            break;
                        case 84:
                            i23 = -252451856;
                            break;
                        case 85:
                            i23 = -882943054;
                            break;
                        case 86:
                            i23 = -687009417;
                            break;
                        case 87:
                            i23 = 270890377;
                            break;
                        case 88:
                            i23 = -1938031336;
                            break;
                        case 89:
                            i23 = -1792938347;
                            break;
                        case 90:
                            i23 = -1788588195;
                            break;
                        case 91:
                            i23 = -1720412357;
                            break;
                        case 92:
                            i23 = -238033089;
                            break;
                        case 93:
                            i23 = -883589859;
                            break;
                        case 94:
                            i23 = 1758592746;
                            break;
                        case 95:
                            i23 = 2105689562;
                            break;
                        case 96:
                            i23 = 727280743;
                            break;
                        case 97:
                            i23 = -949097674;
                            break;
                        case 98:
                            i23 = 1802411941;
                            break;
                        case 99:
                            i23 = 487392497;
                            break;
                        case 100:
                            i23 = -435038180;
                            break;
                        case 101:
                            i23 = -1251331889;
                            break;
                        case 102:
                            i23 = 1606463639;
                            break;
                        case 103:
                            i23 = -1207403289;
                            break;
                        case 104:
                            i23 = 604181783;
                            break;
                        case 105:
                            i23 = -543225985;
                            break;
                        case 106:
                            i23 = -1611521258;
                            break;
                        case 107:
                            i23 = 1313991873;
                            break;
                        case 108:
                            i23 = -1722561428;
                            break;
                        case 109:
                            i23 = -1867013572;
                            break;
                        case 110:
                            i23 = -957320756;
                            break;
                        case 111:
                            i23 = -1337700005;
                            break;
                        case 112:
                            i23 = -1932406948;
                            break;
                        case 113:
                            i23 = -1916100128;
                            break;
                        case 114:
                            i23 = 244914343;
                            break;
                        case 115:
                            i23 = -1297822171;
                            break;
                        case 116:
                            i23 = 243014768;
                            break;
                        case 117:
                            i23 = 963835078;
                            break;
                        case 118:
                            i23 = 1206681254;
                            break;
                        case 119:
                            i23 = 1408427182;
                            break;
                        case 120:
                            i23 = -1296033174;
                            break;
                        case 121:
                            i23 = -675191281;
                            break;
                        case 122:
                            i23 = 425557650;
                            break;
                        case 123:
                            i23 = -911241840;
                            break;
                        case 124:
                            i23 = -969666737;
                            break;
                        case 125:
                            i23 = 1389690339;
                            break;
                        case 126:
                            i23 = -470537976;
                            break;
                        case 127:
                            i23 = 1307140691;
                            break;
                        case 128:
                            i23 = 1171442687;
                            break;
                        case 129:
                            i23 = -969575890;
                            break;
                        case 130:
                            i23 = 643725784;
                            break;
                        case 131:
                            i23 = -7653518;
                            break;
                        case 132:
                            i23 = 1633358504;
                            break;
                        case 133:
                            i23 = 216816030;
                            break;
                        case 134:
                            i23 = 1165098816;
                            break;
                        case 135:
                            i23 = -842139427;
                            break;
                        case 136:
                            i23 = 448220973;
                            break;
                        case 137:
                            i23 = 2031013475;
                            break;
                        case 138:
                            i23 = 1749927988;
                            break;
                        case 139:
                            i23 = -1073373090;
                            break;
                        case 140:
                            i23 = -864518329;
                            break;
                        case 141:
                            i23 = -1271741354;
                            break;
                        case 142:
                            i23 = 863766753;
                            break;
                        case 143:
                            i23 = -1307798110;
                            break;
                        case 144:
                            i23 = 1018788638;
                            break;
                        case 145:
                            i23 = -597151441;
                            break;
                        case 146:
                            i23 = 107432190;
                            break;
                        case 147:
                            i23 = 34590411;
                            break;
                        case 148:
                            i23 = -9570521;
                            break;
                        case 149:
                            i23 = 570411802;
                            break;
                        case 150:
                            i23 = 1500452177;
                            break;
                        case 151:
                            i23 = -1850638786;
                            break;
                        case 152:
                            i23 = -1921847921;
                            break;
                        case 153:
                            i23 = 753800525;
                            break;
                        case 154:
                            i23 = -1524331989;
                            break;
                        case 155:
                            i23 = -1180748541;
                            break;
                        case 156:
                            i23 = -1024702220;
                            break;
                        case 157:
                            i23 = 775081392;
                            break;
                        case 158:
                            i23 = 83302861;
                            break;
                        case 159:
                            i23 = 1863560723;
                            break;
                        case 160:
                            i23 = -1177158295;
                            break;
                        case 161:
                            i23 = -677764016;
                            break;
                        case 162:
                            i23 = -2061600883;
                            break;
                        case 163:
                            i23 = 1569439124;
                            break;
                        case 164:
                            i23 = -613618697;
                            break;
                        case 165:
                            i23 = 867058152;
                            break;
                        case 166:
                            i23 = -1256810816;
                            break;
                        case 167:
                            i23 = 1333332733;
                            break;
                        case 168:
                            i23 = -562677137;
                            break;
                        case 169:
                            i23 = 100985268;
                            break;
                        case 170:
                            i23 = -372309238;
                            break;
                        case 171:
                            i23 = 372547454;
                            break;
                        case 172:
                            i23 = 1873937749;
                            break;
                        case 173:
                            i23 = -1837211489;
                            break;
                        case 174:
                            i23 = 1426005322;
                            break;
                        case 175:
                            i23 = -1893833934;
                            break;
                        case 176:
                            i23 = -818904765;
                            break;
                        case 177:
                            i23 = 1439160685;
                            break;
                        case 178:
                            i23 = 1042609456;
                            break;
                        case 179:
                            i23 = 955650336;
                            break;
                        case 180:
                            i23 = 2131691096;
                            break;
                        case 181:
                            i23 = -607843966;
                            break;
                        case 182:
                            i23 = -976431480;
                            break;
                        case 183:
                            i23 = -1941091883;
                            break;
                        case 184:
                            i23 = -1735092548;
                            break;
                        case 185:
                            i23 = -827741939;
                            break;
                        case 186:
                            i23 = 2031859552;
                            break;
                        case 187:
                            i23 = 1807335001;
                            break;
                        case 188:
                            i23 = -1040462294;
                            break;
                        case 189:
                            i23 = -54196338;
                            break;
                        case 190:
                            i23 = -361291599;
                            break;
                        case 191:
                            i23 = 795454837;
                            break;
                        case 192:
                            i23 = 2075286509;
                            break;
                        case 193:
                            i23 = 680457038;
                            break;
                        case 194:
                            i23 = -1731641630;
                            break;
                        case 195:
                            i23 = 724308666;
                            break;
                        case 196:
                            i23 = 1572103910;
                            break;
                        case 197:
                            i23 = 1336318880;
                            break;
                        case 198:
                            i23 = -1048036733;
                            break;
                        case 199:
                            i23 = -383691679;
                            break;
                        case 200:
                            i23 = 1462537033;
                            break;
                        case 201:
                            i23 = -680972411;
                            break;
                        case 202:
                            i23 = -1500250652;
                            break;
                        case 203:
                            i23 = 1969247076;
                            break;
                        case 204:
                            i23 = 1776765682;
                            break;
                        case 205:
                            i23 = -238068289;
                            break;
                        case 206:
                            i23 = 946734129;
                            break;
                        case 207:
                            i23 = -81323950;
                            break;
                        case 208:
                            i23 = 716378078;
                            break;
                        case 209:
                            i23 = 547223790;
                            break;
                        case 210:
                            i23 = -1685919197;
                            break;
                        case 211:
                            i23 = 166563564;
                            break;
                        case 212:
                            i23 = 1706311675;
                            break;
                        case 213:
                            i23 = 552036524;
                            break;
                        case 214:
                            i23 = 1282786950;
                            break;
                        case 215:
                            i23 = 1126432270;
                            break;
                        case 216:
                            i23 = 608624072;
                            break;
                        case 217:
                            i23 = -1298094984;
                            break;
                        case 218:
                            i23 = -1478913892;
                            break;
                        case 219:
                            i23 = 130960888;
                            break;
                        case 220:
                            i23 = 1602076198;
                            break;
                        case 221:
                            i23 = -1461330524;
                            break;
                        case 222:
                            i23 = -1111157921;
                            break;
                        case 223:
                            i23 = 1254626757;
                            break;
                        case 224:
                            i23 = 1894343967;
                            break;
                        case 225:
                            i23 = -726129002;
                            break;
                        case 226:
                            i23 = -713934212;
                            break;
                        case 227:
                            i23 = -1332926377;
                            break;
                        case 228:
                            i23 = -1051792530;
                            break;
                        case avcodec.AV_CODEC_ID_SVG /* 229 */:
                            i23 = -1631671437;
                            break;
                        case avcodec.AV_CODEC_ID_GDV /* 230 */:
                            i23 = 283226318;
                            break;
                        case avcodec.AV_CODEC_ID_FITS /* 231 */:
                            i23 = 321202216;
                            break;
                        case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                            i23 = -593913549;
                            break;
                        case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                            i23 = 1244351690;
                            break;
                        case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                            i23 = -1199038324;
                            break;
                        case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                            i23 = -1081599468;
                            break;
                        case avcodec.AV_CODEC_ID_RASC /* 236 */:
                            i23 = 1775771243;
                            break;
                        case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                            i23 = -1131694925;
                            break;
                        case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                            i23 = -610626593;
                            break;
                        case avcodec.AV_CODEC_ID_AGM /* 239 */:
                            i23 = -323140418;
                            break;
                        case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                            i23 = 666924666;
                            break;
                        case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                            i23 = 1900887642;
                            break;
                        case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                            i23 = -421285500;
                            break;
                        case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                            i23 = 324316868;
                            break;
                        case 244:
                            i23 = -129762317;
                            break;
                        case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                            i23 = -1253361739;
                            break;
                        case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                            i23 = 1650716405;
                            break;
                        case 247:
                            i23 = -1326511478;
                            break;
                        case avcodec.AV_CODEC_ID_PFM /* 248 */:
                            i23 = -630248926;
                            break;
                        case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                            i23 = -64726295;
                            break;
                        case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                            i23 = 966451875;
                            break;
                        case avcodec.AV_CODEC_ID_IPU /* 251 */:
                            i23 = 1586428389;
                            break;
                        case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                            i23 = -144237711;
                            break;
                        case avcodec.AV_CODEC_ID_CRI /* 253 */:
                            i23 = -1081241317;
                            break;
                        case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                            i23 = 1534610897;
                            break;
                        case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                            i23 = -592851303;
                            break;
                        default:
                            i23 = 1209057043;
                            break;
                    }
                    int i25 = i24;
                    i24++;
                    bytes3[i25] = (byte) i23;
                } while (i24 != length3);
                Cipher cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                cipher2.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes4)), new IvParameterSpec(new byte[8]));
                byte[] bArrDoFinal2 = cipher2.doFinal(bytes3);
                int length4 = bArrDoFinal2.length;
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.reset();
                int i26 = length4 - 32;
                messageDigest2.update(bArrDoFinal2, 0, i26);
                byte[] bArrDigest2 = messageDigest2.digest();
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                do {
                    i28 |= bArrDoFinal2[i26 + i27] ^ bArrDigest2[i27];
                    i27++;
                } while (i27 != 32);
                if (i28 == 0) {
                    Object[] objArr2 = new Object[1];
                    f138a = objArr2;
                    int i30 = 0;
                    do {
                        int i31 = i30;
                        int i32 = i30 + 1;
                        int i33 = i32 + 1;
                        int i34 = (bArrDoFinal2[i31] & 255) | ((bArrDoFinal2[i32] & 255) << 8);
                        byte[] bArr2 = new byte[i34];
                        System.arraycopy(bArrDoFinal2, i33, bArr2, 0, i34);
                        i30 = i33 + i34;
                        int i35 = i29;
                        i29++;
                        objArr2[i35] = new String(bArr2, "UTF-8").intern();
                    } while (i30 != i26);
                }
            }

            private static Object a(char c) {
                return ((Object[]) f138a)[c];
            }
        };
        eO = Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    h(String str, int i) {
        super(str, i);
    }

    public abstract String j();

    public static h valueOf(String name) {
        return (h) Enum.valueOf(h.class, name);
    }

    private static /* synthetic */ h[] Z() {
        return new h[]{eF, eG, eH, eI, eJ, eK, eL, eM, eN};
    }

    public static h[] values() {
        return (h[]) eO.clone();
    }

    private static Object aa(char c) {
        return ((Object[]) eP)[c];
    }
}
