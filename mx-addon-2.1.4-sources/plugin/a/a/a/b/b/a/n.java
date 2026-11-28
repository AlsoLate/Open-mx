package a.a.a.b.b.a;

import a.a.a.c.a.C0183f;
import dev.mx.addon.Addon;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1802;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/n.class */
public class n extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f150a;

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            C0183f.hr = new a.a.a.b.c.f.a(new a.a.a.b.c.f.a.a(Addon.h));
        }
        String str = parameters[0];
        byte b = -1;
        switch (str.hashCode()) {
            case -934610812:
                if (str.equals((String) a((char) (-634126332)))) {
                    b = 4;
                }
                break;
            case 96417:
                if (str.equals((String) a((char) 2111832067))) {
                    b = 3;
                }
                break;
            case 3322014:
                if (str.equals((String) a((char) 1165295618))) {
                    b = 2;
                }
                break;
            case 94746189:
                if (str.equals((String) a((char) 1164574721))) {
                    b = 1;
                }
                break;
            case 108404047:
                if (str.equals((String) a((char) 102563840))) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
                Addon.h.F();
                Addon.h.I(class_1802.field_8598.method_7876());
                Addon.h.I(class_1802.field_8603.method_7876());
                EF((String) a((char) (-1851654139)));
                break;
            case 1:
                Addon.h.F();
                EF((String) a((char) 125173766));
                break;
            case 2:
                if (!Addon.h.E().isEmpty()) {
                    Iterator it = Addon.h.E().iterator();
                    while (it.hasNext()) {
                        EF("§a" + ((String) it.next()));
                    }
                } else {
                    EF((String) a((char) 716963847));
                }
                break;
            case 3:
                if (parameters.length != 2) {
                    EE();
                } else {
                    Addon.h.I(parameters[1]);
                    EF("§f" + parameters[1] + (Addon.h.G(parameters[1]) ? (String) a((char) 608370696) : (String) a((char) (-228196343))));
                }
                break;
            case 4:
                if (parameters.length != 2) {
                    EE();
                } else {
                    Addon.h.H(parameters[1]);
                    EF("§f" + parameters[1] + (Addon.h.G(parameters[1]) ? (String) a((char) 1693450248) : (String) a((char) (-1726414839))));
                }
                break;
            default:
                if (parameters.length != 1) {
                    EE();
                } else {
                    EF("§f" + parameters[0] + (Addon.h.G(parameters[0]) ? (String) a((char) (-641859574)) : (String) a((char) (-3014645))));
                }
                break;
        }
    }

    public n() {
        super((String) a((char) 758579212), (String) a((char) 1893203981));
    }

    static {
        int i;
        byte[] bytes = "U\tð³lºþLº\u008f\u001duµðÐÙì;Ja;RáLTÉeªî\u0014ÞXb\u0087MO\u00adá\u0011»iBøúùu!1åÐ\f\u008b,Yë\f|&Ô\u008fe½!\u009dz|l\u0096Vá{®\u0006\u0017Î¬YævE·Ú³±ô}\u0093\u009cñ\u000b\u00929d\u001cqÑqP\u0098ù\u0091ëúG\u00925\u0019:\u008c\u0001\u0091\u001d¬\u00adzÆCÑVÖ|°\u008aÖ\u0012Ê\\£\u0082M$Ån@báîò.e\u001d£ò²\u0007kGw\\G\u0007<h0\u0091\r\u001d¦_îê48Ì\u0016Û\u001f¿fq¸\u0080\u001eD\\ß|8\u001aW]=ú£ï\u0081\u0019¾ w÷Ð\u0016ö£¾ÄË\u0018³²þáOE\u0013D\u0080Ë©9\u0086\u0087\u0015f\u0017º\u009e\u009aCeË¨Þôü\u000få\u0086±ºÛ\u000fL¶ó½\u0084\u0092\u0007v4<\u0087\n¬ô\u0099Ç.ñO\u008e\u008f\u001a¾êÏ½\u008a\u009aË6Éa§\u001dð\u0093P»¨¢(\u00820\u0083väs¦2·@yÊ¸}".getBytes("ISO_8859_1");
        byte[] bytes2 = "êg{Q¸7\u001ao".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1007159705;
                    break;
                case 1:
                    i = -337844033;
                    break;
                case 2:
                    i = -2015722304;
                    break;
                case 3:
                    i = -1302397800;
                    break;
                case 4:
                    i = -693945773;
                    break;
                case 5:
                    i = 639817806;
                    break;
                case 6:
                    i = 189728246;
                    break;
                case 7:
                    i = -2099276997;
                    break;
                case 8:
                    i = 771682709;
                    break;
                case 9:
                    i = -893956055;
                    break;
                case 10:
                    i = -1879695883;
                    break;
                case 11:
                    i = -909602033;
                    break;
                case 12:
                    i = -1385081635;
                    break;
                case 13:
                    i = -426106624;
                    break;
                case 14:
                    i = -1426591477;
                    break;
                case 15:
                    i = -2074938124;
                    break;
                case 16:
                    i = 67841784;
                    break;
                case 17:
                    i = 1295292994;
                    break;
                case 18:
                    i = 220503287;
                    break;
                case 19:
                    i = 832575585;
                    break;
                case 20:
                    i = 100493772;
                    break;
                case 21:
                    i = -978310486;
                    break;
                case 22:
                    i = 1663265414;
                    break;
                case 23:
                    i = 1323115652;
                    break;
                case 24:
                    i = -1680685668;
                    break;
                case 25:
                    i = 1954266450;
                    break;
                case 26:
                    i = 1155342355;
                    break;
                case 27:
                    i = -297838423;
                    break;
                case 28:
                    i = -142911262;
                    break;
                case 29:
                    i = 432007194;
                    break;
                case 30:
                    i = 1903889792;
                    break;
                case 31:
                    i = 264439986;
                    break;
                case 32:
                    i = 972855058;
                    break;
                case 33:
                    i = 989731454;
                    break;
                case 34:
                    i = -1531194502;
                    break;
                case 35:
                    i = -1257430360;
                    break;
                case 36:
                    i = 242357571;
                    break;
                case 37:
                    i = -1088985368;
                    break;
                case 38:
                    i = -1460006647;
                    break;
                case 39:
                    i = 90788098;
                    break;
                case 40:
                    i = 1429747453;
                    break;
                case 41:
                    i = 482057131;
                    break;
                case 42:
                    i = -1504674748;
                    break;
                case 43:
                    i = 702365615;
                    break;
                case 44:
                    i = -1109690743;
                    break;
                case 45:
                    i = 873051419;
                    break;
                case 46:
                    i = -2046165806;
                    break;
                case 47:
                    i = 1709931699;
                    break;
                case 48:
                    i = -453240101;
                    break;
                case 49:
                    i = -1053365245;
                    break;
                case 50:
                    i = -112994013;
                    break;
                case 51:
                    i = -836304644;
                    break;
                case 52:
                    i = 234836219;
                    break;
                case 53:
                    i = 128050373;
                    break;
                case 54:
                    i = -443342191;
                    break;
                case 55:
                    i = 1952606056;
                    break;
                case 56:
                    i = 207890930;
                    break;
                case 57:
                    i = -1492402706;
                    break;
                case 58:
                    i = -1176648940;
                    break;
                case 59:
                    i = -262910439;
                    break;
                case 60:
                    i = 656664438;
                    break;
                case 61:
                    i = 1208553800;
                    break;
                case 62:
                    i = 1001061406;
                    break;
                case 63:
                    i = 1966894367;
                    break;
                case 64:
                    i = 1189776396;
                    break;
                case 65:
                    i = -44492756;
                    break;
                case 66:
                    i = 1899376971;
                    break;
                case 67:
                    i = -1347724902;
                    break;
                case 68:
                    i = 1064152231;
                    break;
                case 69:
                    i = 1844544229;
                    break;
                case 70:
                    i = 1372210753;
                    break;
                case 71:
                    i = 474552228;
                    break;
                case 72:
                    i = 2046089480;
                    break;
                case 73:
                    i = 1802618021;
                    break;
                case 74:
                    i = 1000012652;
                    break;
                case 75:
                    i = 2006241117;
                    break;
                case 76:
                    i = 1149782872;
                    break;
                case 77:
                    i = -627517918;
                    break;
                case 78:
                    i = -407570802;
                    break;
                case 79:
                    i = 22700142;
                    break;
                case 80:
                    i = -210795706;
                    break;
                case 81:
                    i = 1669642912;
                    break;
                case 82:
                    i = -1191936944;
                    break;
                case 83:
                    i = 725656032;
                    break;
                case 84:
                    i = 1391660145;
                    break;
                case 85:
                    i = 1580415727;
                    break;
                case 86:
                    i = 226360225;
                    break;
                case 87:
                    i = -1566735812;
                    break;
                case 88:
                    i = 1794221874;
                    break;
                case 89:
                    i = -1053840456;
                    break;
                case 90:
                    i = 1513288820;
                    break;
                case 91:
                    i = -1729404235;
                    break;
                case 92:
                    i = -1375044179;
                    break;
                case 93:
                    i = 1691467217;
                    break;
                case 94:
                    i = -1336880848;
                    break;
                case 95:
                    i = 2114803599;
                    break;
                case 96:
                    i = -1876746377;
                    break;
                case 97:
                    i = -517106912;
                    break;
                case 98:
                    i = 906939117;
                    break;
                case 99:
                    i = -1304024492;
                    break;
                case 100:
                    i = 1965651359;
                    break;
                case 101:
                    i = 1477815009;
                    break;
                case 102:
                    i = -1628773672;
                    break;
                case 103:
                    i = -710914915;
                    break;
                case 104:
                    i = -1906382588;
                    break;
                case 105:
                    i = 328424630;
                    break;
                case 106:
                    i = -828009889;
                    break;
                case 107:
                    i = 1975717987;
                    break;
                case 108:
                    i = -1015324567;
                    break;
                case 109:
                    i = 2084762141;
                    break;
                case 110:
                    i = 1039055910;
                    break;
                case 111:
                    i = -1005330731;
                    break;
                case 112:
                    i = 852221641;
                    break;
                case 113:
                    i = 1179424561;
                    break;
                case 114:
                    i = 415099501;
                    break;
                case 115:
                    i = 1791505554;
                    break;
                case 116:
                    i = 1096408724;
                    break;
                case 117:
                    i = 260287435;
                    break;
                case 118:
                    i = 1065029319;
                    break;
                case 119:
                    i = 1652010204;
                    break;
                case 120:
                    i = 258324769;
                    break;
                case 121:
                    i = 164248714;
                    break;
                case 122:
                    i = -1531173774;
                    break;
                case 123:
                    i = 285955807;
                    break;
                case 124:
                    i = 1867493881;
                    break;
                case 125:
                    i = -1167155557;
                    break;
                case 126:
                    i = -189824457;
                    break;
                case 127:
                    i = -522577322;
                    break;
                case 128:
                    i = 179334321;
                    break;
                case 129:
                    i = -1642757938;
                    break;
                case 130:
                    i = 9551189;
                    break;
                case 131:
                    i = -1449656582;
                    break;
                case 132:
                    i = 471530946;
                    break;
                case 133:
                    i = 1898110908;
                    break;
                case 134:
                    i = 990467892;
                    break;
                case 135:
                    i = -1632076834;
                    break;
                case 136:
                    i = 1225771119;
                    break;
                case 137:
                    i = -1967604970;
                    break;
                case 138:
                    i = 1227992441;
                    break;
                case 139:
                    i = 1312962320;
                    break;
                case 140:
                    i = -2008492420;
                    break;
                case 141:
                    i = -1131774465;
                    break;
                case 142:
                    i = -1698571729;
                    break;
                case 143:
                    i = -2112562612;
                    break;
                case 144:
                    i = 1107128947;
                    break;
                case 145:
                    i = 1613781823;
                    break;
                case 146:
                    i = 1767079846;
                    break;
                case 147:
                    i = 1653069191;
                    break;
                case 148:
                    i = -1287381970;
                    break;
                case 149:
                    i = 60177717;
                    break;
                case 150:
                    i = -426203199;
                    break;
                case 151:
                    i = 106120319;
                    break;
                case 152:
                    i = 546777920;
                    break;
                case 153:
                    i = -1512708265;
                    break;
                case 154:
                    i = -1299236351;
                    break;
                case 155:
                    i = 119688947;
                    break;
                case 156:
                    i = 787590785;
                    break;
                case 157:
                    i = -729519888;
                    break;
                case 158:
                    i = -1867270214;
                    break;
                case 159:
                    i = -1103058247;
                    break;
                case 160:
                    i = 1145005574;
                    break;
                case 161:
                    i = -1552475880;
                    break;
                case 162:
                    i = 1427906284;
                    break;
                case 163:
                    i = 1607148746;
                    break;
                case 164:
                    i = -1607211818;
                    break;
                case 165:
                    i = 1585752035;
                    break;
                case 166:
                    i = -209761378;
                    break;
                case 167:
                    i = 1323652308;
                    break;
                case 168:
                    i = -750113440;
                    break;
                case 169:
                    i = -1442120985;
                    break;
                case 170:
                    i = -1178849736;
                    break;
                case 171:
                    i = 687135998;
                    break;
                case 172:
                    i = -1007721910;
                    break;
                case 173:
                    i = 1145760875;
                    break;
                case 174:
                    i = 12031683;
                    break;
                case 175:
                    i = 990174801;
                    break;
                case 176:
                    i = -688891078;
                    break;
                case 177:
                    i = -1154015209;
                    break;
                case 178:
                    i = -392263915;
                    break;
                case 179:
                    i = 1366984099;
                    break;
                case 180:
                    i = 1768632810;
                    break;
                case 181:
                    i = -1335658951;
                    break;
                case 182:
                    i = 604390748;
                    break;
                case 183:
                    i = 829278760;
                    break;
                case 184:
                    i = 1157832125;
                    break;
                case 185:
                    i = -208213297;
                    break;
                case 186:
                    i = -146632156;
                    break;
                case 187:
                    i = 176674317;
                    break;
                case 188:
                    i = 1411789719;
                    break;
                case 189:
                    i = 475649052;
                    break;
                case 190:
                    i = -1445081337;
                    break;
                case 191:
                    i = -226843671;
                    break;
                case 192:
                    i = -1323708121;
                    break;
                case 193:
                    i = -403252574;
                    break;
                case 194:
                    i = -291113242;
                    break;
                case 195:
                    i = 104583006;
                    break;
                case 196:
                    i = 1618730567;
                    break;
                case 197:
                    i = -1945826215;
                    break;
                case 198:
                    i = -1501783672;
                    break;
                case 199:
                    i = 1265019153;
                    break;
                case 200:
                    i = 473178744;
                    break;
                case 201:
                    i = 972421165;
                    break;
                case 202:
                    i = -1169725349;
                    break;
                case 203:
                    i = 1808267720;
                    break;
                case 204:
                    i = -1749922811;
                    break;
                case 205:
                    i = 378191046;
                    break;
                case 206:
                    i = 742516354;
                    break;
                case 207:
                    i = 408425551;
                    break;
                case 208:
                    i = 2131396389;
                    break;
                case 209:
                    i = 79644203;
                    break;
                case 210:
                    i = 2009613751;
                    break;
                case 211:
                    i = 1577986165;
                    break;
                case 212:
                    i = 424385259;
                    break;
                case 213:
                    i = 1995137634;
                    break;
                case 214:
                    i = -1682006733;
                    break;
                case 215:
                    i = -1203641211;
                    break;
                case 216:
                    i = 948372912;
                    break;
                case 217:
                    i = 1724728420;
                    break;
                case 218:
                    i = -298386959;
                    break;
                case 219:
                    i = -805381874;
                    break;
                case 220:
                    i = -525036710;
                    break;
                case 221:
                    i = 103391194;
                    break;
                case 222:
                    i = -81012170;
                    break;
                case 223:
                    i = -536919427;
                    break;
                case 224:
                    i = 2132821971;
                    break;
                case 225:
                    i = 1508476478;
                    break;
                case 226:
                    i = 189546096;
                    break;
                case 227:
                    i = -935717492;
                    break;
                case 228:
                    i = 2007675579;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -245457986;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -1909371212;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1145729424;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = 1360069965;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1054496869;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = 69543321;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 599060109;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1762429991;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1236440170;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1512404285;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 611405129;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 614840938;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = -26185333;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = 507768236;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1566934907;
                    break;
                case 244:
                    i = -1874925097;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -246967962;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -567174963;
                    break;
                case 247:
                    i = 1508465348;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -954554070;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1709619722;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 887206574;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -550000253;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 491762896;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1333037637;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 168009107;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = 858090212;
                    break;
                default:
                    i = 1841575415;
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
            Object[] objArr = new Object[14];
            f150a = objArr;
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

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        if (count != 1) {
            return null;
        }
        String lowerCase = ((String) seperated.getLast()).toLowerCase();
        ArrayList arrayList = new ArrayList();
        for (String str : List.of((String) a((char) (-836632573)), (String) a((char) 1996095492), (String) a((char) 537264130), (String) a((char) 1551171584), (String) a((char) 1857093633))) {
            if (lowerCase.equalsIgnoreCase(Addon.a() + "trade") || str.toLowerCase().startsWith(lowerCase)) {
                arrayList.add(str);
            }
        }
        String[] strArr = new String[arrayList.size()];
        int i = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i2 = i;
            i++;
            strArr[i2] = (String) it.next();
        }
        return strArr;
    }

    private static Object a(char c) {
        return ((Object[]) f150a)[c];
    }
}
