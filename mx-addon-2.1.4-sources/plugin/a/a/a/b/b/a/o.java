package a.a.a.b.b.a;

import a.a.a.b.a.a.i.D;
import dev.mx.addon.Addon;
import java.io.File;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_634;
import net.minecraft.class_640;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/o.class */
public class o extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f151a;

    private void uf(String method, String group, String parameter) {
        if (method.equals((String) ug((char) (-1384513536)))) {
            if (Addon.q.P(group) == null) {
                EF((String) ug((char) (-1354563583)));
            }
            Addon.q.Q(group);
            new File(a.a.a.c.a.q.c((String) ug((char) 1269563394)), group + ".txt").delete();
            D.Ki.rY();
            EF((String) ug((char) (-1687093245)));
            return;
        }
        a.a.a.a.b.e.b bVarP = Addon.q.P(group);
        if (bVarP == null) {
            bVarP = new a.a.a.a.b.e.b(group);
            Addon.q.r.add(bVarP);
            D.Ki.rY();
        }
        byte b = -1;
        switch (method.hashCode()) {
            case -934610812:
                if (method.equals((String) ug((char) 1805516807))) {
                    b = 3;
                }
                break;
            case 96417:
                if (method.equals((String) ug((char) 106299398))) {
                    b = 2;
                }
                break;
            case 3322014:
                if (method.equals((String) ug((char) (-1240203259)))) {
                    b = 1;
                }
                break;
            case 108404047:
                if (method.equals((String) ug((char) (-626458620)))) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
                bVarP.i();
                EF((String) ug((char) (-557842424)));
                break;
            case 1:
                if (bVarP.c().isEmpty()) {
                    EF((String) ug((char) (-595918839)));
                } else {
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    boolean z = true;
                    boolean z2 = true;
                    for (a.a.a.a.b.e.a aVar : bVarP.c()) {
                        if (!z) {
                            sb.append((String) ug((char) 713293834));
                        }
                        sb.append(aVar.a());
                        z = false;
                        i++;
                        if (i > 3) {
                            EF(((String) (z2 ? ug((char) (-1198260213)) : ug((char) 1720254476))) + String.valueOf(sb));
                            sb = new StringBuilder();
                            z2 = false;
                            z = true;
                            i = 0;
                        }
                    }
                    if (z) {
                        EF("§a" + String.valueOf(sb));
                    }
                }
                break;
            case 2:
                if (parameter != null) {
                    bVarP.f(parameter);
                    EF("§f" + parameter + (Addon.q.L(parameter) ? (String) ug((char) 1852768269) : (String) ug((char) 1673527310)));
                } else {
                    EE();
                }
                break;
            case 3:
                if (parameter != null) {
                    bVarP.e(parameter);
                    EF("§f" + parameter + (Addon.q.L(parameter) ? (String) ug((char) 993787919) : (String) ug((char) (-1924792304))));
                } else {
                    EE();
                }
                break;
            default:
                EE();
                break;
        }
    }

    @Override // a.a.a.b.b.a
    public String[] K(int count, List seperated) {
        class_634 class_634VarMethod_1562;
        if (count == 1) {
            return new String[]{(String) ug((char) 1954414598), (String) ug((char) 173080583), (String) ug((char) (-873857019)), (String) ug((char) (-1354694656))};
        }
        if (count > 3) {
            return null;
        }
        if ((!((String) seperated.getLast()).equals((String) ug((char) (-1360592890))) && !((String) seperated.getLast()).equals((String) ug((char) (-622985209)))) || (class_634VarMethod_1562 = Bh.method_1562()) == null) {
            return null;
        }
        Collection collectionMethod_2880 = class_634VarMethod_1562.method_2880();
        String[] strArr = new String[collectionMethod_2880.size()];
        int i = 0;
        Iterator it = collectionMethod_2880.iterator();
        while (it.hasNext()) {
            int i2 = i;
            i++;
            strArr[i2] = ((class_640) it.next()).method_2966().getName();
        }
        return strArr;
    }

    @Override // a.a.a.b.b.a
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            EE();
        }
        String str = parameters[0];
        byte b = -1;
        switch (str.hashCode()) {
            case -934610812:
                if (str.equals((String) ug((char) (-152698873)))) {
                    b = 2;
                }
                break;
            case 96417:
                if (str.equals((String) ug((char) 2135228422))) {
                    b = 1;
                }
                break;
            case 99339:
                if (str.equals((String) ug((char) 1976041472))) {
                    b = 3;
                }
                break;
            case 3322014:
                if (str.equals((String) ug((char) (-1567096827)))) {
                    b = 4;
                }
                break;
            case 108404047:
                if (str.equals((String) ug((char) (-1633878012)))) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
                uf(parameters[0], (String) ug((char) 1770520593), parameters.length == 2 ? parameters[1] : null);
                break;
            case 3:
                if (parameters.length < 2) {
                    EE();
                } else {
                    uf((String) ug((char) 346357760), parameters[1], null);
                }
                break;
            case 4:
                if (Addon.q.r.isEmpty()) {
                    EF((String) ug((char) 142344201));
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (a.a.a.a.b.e.b bVar : Addon.q.r) {
                        boolean z = true;
                        boolean z2 = true;
                        int i = 0;
                        sb.append((String) ug((char) (-481427438))).append(bVar.d()).append((String) ug((char) 1625030675));
                        for (a.a.a.a.b.e.a aVar : bVar.c()) {
                            if (!z) {
                                sb.append((String) ug((char) (-1068630006)));
                            }
                            sb.append(aVar.a());
                            z = false;
                            i++;
                            if (i > 3) {
                                EF(((String) (z2 ? ug((char) 1528430603) : ug((char) (-392167412)))) + String.valueOf(sb));
                                sb = new StringBuilder();
                                z2 = false;
                                z = true;
                                i = 0;
                            }
                        }
                        sb.append((String) ug((char) (-386596845)));
                    }
                    EF("§a" + String.valueOf(sb));
                }
                break;
            default:
                if (parameters.length < 2) {
                    EE();
                } else {
                    uf(parameters[1], parameters[0], parameters.length > 2 ? parameters[2] : null);
                }
                break;
        }
    }

    public o() {
        super((String) ug((char) 2091909122), (String) ug((char) (-1017839596)));
    }

    static {
        int i;
        byte[] bytes = "à:\u0097ÈÎÐË¯\u008då¸\t\u00936¯¢»O²°PeJzmv8×yH(q\u0014EÚ/!Âïïï6³+>è\u000e]\nÆ¶ÔtYbæQ±\u001aÎÂì\u0007\"8o:f¯[_ìÆ\u0096\u0011ì0\u0014\n5¬£7ÏÈ¼\u001fíù5%Ì\nµZ-y5\u0011¦\u000b0Il\u009cíÑì\u000b\u0018Î«[ëÓ¨ñÍ\u0094\u000f&¦\u0005ì¬ê+/çzC\u0005K¿Ý\u0019Í/ \u0098 Ì~\u0001PSå(Xc+99þ\u001a®\u0001¯»«ýýBD$õ½-xí£b\u001bÏÓç\u0090½kÆ\u0095\u0010v0ýr½@\u0082f\u0097a¶>\u001aìÁæÄ\u008dñ\u0015\u0005óú¶\u001e1Ã\u0010\u0085z÷\u0080¬\u009dñ\u008e¸~æMU\u0084\u0095ñfPB2Ë\u0001:yÈâM\u007f3àÒÂ\u0016\u008d\t\"Q\u0089=g*j©w\u001e\u0000\u0016èx=<\u008dÍY\nØæ+iÆÍj3\u0010«\u0099ê\u0015vÏ<þëâR¸}¢Z©è\u001aÞ`ÙÑq\u0084·\u0085Ð)\u009d¼-§\u0006Ëú\u0086#b?¢\u0091¢ìì\u0083#)ü?¶r1\"áÎ\u0081\u0082f×ßÍêC~W\u0000Ö\u0091oÜ\t\u001agL\tj\u007f\u0081ëð;xq ZÙ\u0082àå{ÉËx¦{ýÓMvBÊ(`\u008e\u0084\u0086}3\u0097ò]\u008bg\u001d\u0085a\u008a¢\u0084^\u0085j\u0098\u008c$Ò".getBytes("ISO_8859_1");
        byte[] bytes2 = "\u009f\u001bdg?ÊÄ0".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1234893617;
                    break;
                case 1:
                    i = 264211334;
                    break;
                case 2:
                    i = 904415931;
                    break;
                case 3:
                    i = 328071501;
                    break;
                case 4:
                    i = -591633022;
                    break;
                case 5:
                    i = 340752701;
                    break;
                case 6:
                    i = 1806604044;
                    break;
                case 7:
                    i = -1781844302;
                    break;
                case 8:
                    i = -1491608940;
                    break;
                case 9:
                    i = -369639451;
                    break;
                case 10:
                    i = 426638292;
                    break;
                case 11:
                    i = 204299326;
                    break;
                case 12:
                    i = 137615713;
                    break;
                case 13:
                    i = 419667519;
                    break;
                case 14:
                    i = -1515922886;
                    break;
                case 15:
                    i = 74770483;
                    break;
                case 16:
                    i = -745549799;
                    break;
                case 17:
                    i = 1084289519;
                    break;
                case 18:
                    i = 395363432;
                    break;
                case 19:
                    i = -320711822;
                    break;
                case 20:
                    i = 2053885682;
                    break;
                case 21:
                    i = 500339432;
                    break;
                case 22:
                    i = -1156244274;
                    break;
                case 23:
                    i = 120436292;
                    break;
                case 24:
                    i = 194297516;
                    break;
                case 25:
                    i = 480458879;
                    break;
                case 26:
                    i = 897893883;
                    break;
                case 27:
                    i = 746098618;
                    break;
                case 28:
                    i = 373545838;
                    break;
                case 29:
                    i = -1111242048;
                    break;
                case 30:
                    i = -180912128;
                    break;
                case 31:
                    i = -66689648;
                    break;
                case 32:
                    i = -141874918;
                    break;
                case 33:
                    i = 1676439190;
                    break;
                case 34:
                    i = -819269965;
                    break;
                case 35:
                    i = -869329023;
                    break;
                case 36:
                    i = 923926872;
                    break;
                case 37:
                    i = 1678237177;
                    break;
                case 38:
                    i = 2105177116;
                    break;
                case 39:
                    i = -20443753;
                    break;
                case 40:
                    i = -1199435112;
                    break;
                case 41:
                    i = 1571075188;
                    break;
                case 42:
                    i = 913860569;
                    break;
                case 43:
                    i = 1315938910;
                    break;
                case 44:
                    i = 204888906;
                    break;
                case 45:
                    i = -694102901;
                    break;
                case 46:
                    i = 568738380;
                    break;
                case 47:
                    i = 184055104;
                    break;
                case 48:
                    i = 1220740332;
                    break;
                case 49:
                    i = 29296413;
                    break;
                case 50:
                    i = 1601228038;
                    break;
                case 51:
                    i = -1360495682;
                    break;
                case 52:
                    i = -653912018;
                    break;
                case 53:
                    i = 739737364;
                    break;
                case 54:
                    i = 712012830;
                    break;
                case 55:
                    i = -1998977939;
                    break;
                case 56:
                    i = 752779386;
                    break;
                case 57:
                    i = -44572380;
                    break;
                case 58:
                    i = 1782397944;
                    break;
                case 59:
                    i = -1882521579;
                    break;
                case 60:
                    i = 1856491740;
                    break;
                case 61:
                    i = -87037397;
                    break;
                case 62:
                    i = 1600718178;
                    break;
                case 63:
                    i = -1287043805;
                    break;
                case 64:
                    i = 1248768909;
                    break;
                case 65:
                    i = 1368650540;
                    break;
                case 66:
                    i = -1003871007;
                    break;
                case 67:
                    i = -969890617;
                    break;
                case 68:
                    i = -1900340192;
                    break;
                case 69:
                    i = 281990003;
                    break;
                case 70:
                    i = 2087412891;
                    break;
                case 71:
                    i = 1587148194;
                    break;
                case 72:
                    i = 1728739401;
                    break;
                case 73:
                    i = -1225726448;
                    break;
                case 74:
                    i = 664142129;
                    break;
                case 75:
                    i = -303526988;
                    break;
                case 76:
                    i = 652577534;
                    break;
                case 77:
                    i = 1258437617;
                    break;
                case 78:
                    i = -1904392353;
                    break;
                case 79:
                    i = -891969232;
                    break;
                case 80:
                    i = -417155370;
                    break;
                case 81:
                    i = 2067411224;
                    break;
                case 82:
                    i = -98908649;
                    break;
                case 83:
                    i = -1288719440;
                    break;
                case 84:
                    i = 2124339404;
                    break;
                case 85:
                    i = 861863685;
                    break;
                case 86:
                    i = 658853516;
                    break;
                case 87:
                    i = 1442700649;
                    break;
                case 88:
                    i = -507249111;
                    break;
                case 89:
                    i = 1687419494;
                    break;
                case 90:
                    i = 1736192717;
                    break;
                case 91:
                    i = 253078439;
                    break;
                case 92:
                    i = -2116647727;
                    break;
                case 93:
                    i = -446331096;
                    break;
                case 94:
                    i = -494701402;
                    break;
                case 95:
                    i = 355728643;
                    break;
                case 96:
                    i = -2089383658;
                    break;
                case 97:
                    i = 1078858181;
                    break;
                case 98:
                    i = 522511722;
                    break;
                case 99:
                    i = -913319088;
                    break;
                case 100:
                    i = 1280092863;
                    break;
                case 101:
                    i = 1491042193;
                    break;
                case 102:
                    i = 1983206058;
                    break;
                case 103:
                    i = -1779930570;
                    break;
                case 104:
                    i = 129399533;
                    break;
                case 105:
                    i = 678489711;
                    break;
                case 106:
                    i = -918794755;
                    break;
                case 107:
                    i = 847077092;
                    break;
                case 108:
                    i = -88591653;
                    break;
                case 109:
                    i = -1696027859;
                    break;
                case 110:
                    i = 1762669089;
                    break;
                case 111:
                    i = 1249084750;
                    break;
                case 112:
                    i = 1170110334;
                    break;
                case 113:
                    i = 926337327;
                    break;
                case 114:
                    i = 530539027;
                    break;
                case 115:
                    i = 689793364;
                    break;
                case 116:
                    i = -1877717136;
                    break;
                case 117:
                    i = -1382762037;
                    break;
                case 118:
                    i = -1774521917;
                    break;
                case 119:
                    i = 1874464734;
                    break;
                case 120:
                    i = -358708124;
                    break;
                case 121:
                    i = 1407368775;
                    break;
                case 122:
                    i = 373697355;
                    break;
                case 123:
                    i = 934954767;
                    break;
                case 124:
                    i = 1856982749;
                    break;
                case 125:
                    i = -1094437111;
                    break;
                case 126:
                    i = -663637417;
                    break;
                case 127:
                    i = -1950403839;
                    break;
                case 128:
                    i = -2529290;
                    break;
                case 129:
                    i = 11010632;
                    break;
                case 130:
                    i = -1512038748;
                    break;
                case 131:
                    i = -1081418241;
                    break;
                case 132:
                    i = 2111092337;
                    break;
                case 133:
                    i = 653953469;
                    break;
                case 134:
                    i = -1845665638;
                    break;
                case 135:
                    i = -12185735;
                    break;
                case 136:
                    i = 1258412270;
                    break;
                case 137:
                    i = -1785518433;
                    break;
                case 138:
                    i = -1699657309;
                    break;
                case 139:
                    i = -284376151;
                    break;
                case 140:
                    i = -1775456222;
                    break;
                case 141:
                    i = 692517609;
                    break;
                case 142:
                    i = 1244201143;
                    break;
                case 143:
                    i = -2031822542;
                    break;
                case 144:
                    i = 1746054608;
                    break;
                case 145:
                    i = 547843165;
                    break;
                case 146:
                    i = 1090144672;
                    break;
                case 147:
                    i = -2091323382;
                    break;
                case 148:
                    i = 942329723;
                    break;
                case 149:
                    i = -1114450236;
                    break;
                case 150:
                    i = 1142871689;
                    break;
                case 151:
                    i = -232026557;
                    break;
                case 152:
                    i = 1031460412;
                    break;
                case 153:
                    i = 933374908;
                    break;
                case 154:
                    i = -411755603;
                    break;
                case 155:
                    i = 590672197;
                    break;
                case 156:
                    i = -517597554;
                    break;
                case 157:
                    i = -957967039;
                    break;
                case 158:
                    i = -967354935;
                    break;
                case 159:
                    i = -910150652;
                    break;
                case 160:
                    i = -1911039140;
                    break;
                case 161:
                    i = 1679181711;
                    break;
                case 162:
                    i = -139414842;
                    break;
                case 163:
                    i = 2028121638;
                    break;
                case 164:
                    i = -1930142398;
                    break;
                case 165:
                    i = -143123448;
                    break;
                case 166:
                    i = -989601646;
                    break;
                case 167:
                    i = 395486951;
                    break;
                case 168:
                    i = -90659350;
                    break;
                case 169:
                    i = 1993453696;
                    break;
                case 170:
                    i = -749379485;
                    break;
                case 171:
                    i = 233883765;
                    break;
                case 172:
                    i = 321059246;
                    break;
                case 173:
                    i = 1284769730;
                    break;
                case 174:
                    i = -987798694;
                    break;
                case 175:
                    i = 109706021;
                    break;
                case 176:
                    i = -1191014085;
                    break;
                case 177:
                    i = -71369901;
                    break;
                case 178:
                    i = -1130620934;
                    break;
                case 179:
                    i = 1385004635;
                    break;
                case 180:
                    i = 405193045;
                    break;
                case 181:
                    i = 2092172216;
                    break;
                case 182:
                    i = 420392074;
                    break;
                case 183:
                    i = -1722977824;
                    break;
                case 184:
                    i = -1504519771;
                    break;
                case 185:
                    i = 1001718903;
                    break;
                case 186:
                    i = -813536009;
                    break;
                case 187:
                    i = 673064811;
                    break;
                case 188:
                    i = 1008556514;
                    break;
                case 189:
                    i = -363577330;
                    break;
                case 190:
                    i = 184199186;
                    break;
                case 191:
                    i = 1242230865;
                    break;
                case 192:
                    i = 460737160;
                    break;
                case 193:
                    i = -1243176106;
                    break;
                case 194:
                    i = 2022012473;
                    break;
                case 195:
                    i = -1122158723;
                    break;
                case 196:
                    i = 167366982;
                    break;
                case 197:
                    i = -1369839147;
                    break;
                case 198:
                    i = 609115178;
                    break;
                case 199:
                    i = -10675367;
                    break;
                case 200:
                    i = 470895491;
                    break;
                case 201:
                    i = -1092324876;
                    break;
                case 202:
                    i = -454199285;
                    break;
                case 203:
                    i = -2038374413;
                    break;
                case 204:
                    i = -348745014;
                    break;
                case 205:
                    i = 354201869;
                    break;
                case 206:
                    i = -2063417443;
                    break;
                case 207:
                    i = 1689448071;
                    break;
                case 208:
                    i = 181547504;
                    break;
                case 209:
                    i = -10314393;
                    break;
                case 210:
                    i = -1611375716;
                    break;
                case 211:
                    i = -1456722285;
                    break;
                case 212:
                    i = 224829873;
                    break;
                case 213:
                    i = 2036692139;
                    break;
                case 214:
                    i = 681727314;
                    break;
                case 215:
                    i = 1591407257;
                    break;
                case 216:
                    i = 206039506;
                    break;
                case 217:
                    i = -516632930;
                    break;
                case 218:
                    i = -279906171;
                    break;
                case 219:
                    i = 875351481;
                    break;
                case 220:
                    i = -1203754797;
                    break;
                case 221:
                    i = -1057760411;
                    break;
                case 222:
                    i = 170830671;
                    break;
                case 223:
                    i = 127138562;
                    break;
                case 224:
                    i = -1502155993;
                    break;
                case 225:
                    i = -1791878113;
                    break;
                case 226:
                    i = -1997458472;
                    break;
                case 227:
                    i = 583485048;
                    break;
                case 228:
                    i = 200956149;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = -564321765;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 1397854431;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1430616555;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -123304352;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 1089671030;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -353573194;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 999546476;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -2129094856;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1537876473;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 646196680;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = 1447122820;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 471887590;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 261863735;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -168060479;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = -2010251345;
                    break;
                case 244:
                    i = -872612184;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = -424092523;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 521529596;
                    break;
                case 247:
                    i = -1322159855;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -606295069;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1428411516;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = 1777799895;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 1329080885;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -136566879;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1574767834;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 1430065460;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -292385355;
                    break;
                default:
                    i = -162280928;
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
            Object[] objArr = new Object[21];
            f151a = objArr;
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

    private static Object ug(char c) {
        return ((Object[]) f151a)[c];
    }
}
