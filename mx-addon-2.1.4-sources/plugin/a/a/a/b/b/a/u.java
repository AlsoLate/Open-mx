package a.a.a.b.b.a;

import a.a.a.a.a.a.A;
import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.C0029z;
import a.a.a.a.a.a.S;
import a.a.a.a.a.a.aa;
import a.a.a.b.a.a.g.Y;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.a.a.h.U;
import a.a.a.b.a.a.h.V;
import a.a.a.c.a.B;
import a.a.a.c.a.C;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.sx;
import dev.mx.addon.asm.mixins.bq;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.xb;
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
import skidonion.ZZovm.D;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/u.class */
public class u extends a.a.a.b.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Object f157a;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/b/a/u$n.class */
    public class n {
        public static int mv = 739859488;
        public char mu = 52985;
        public String ms = "Behold, Rebekah is before thee, take her, and go, and let her be thy master's son's wife, as the LORD hath spoken.";
        public int mt = -458576079;

        public static double mr(char c, short s) {
            return a.a.a.c.a.w.ac.A;
        }

        public int mq(int i) {
            a.a.a.b.a.a.c.f.he.ki = xb.P.jm;
            bq.hm.bT(aa.T.dU, 0.16360861f, D.c.kp);
            C0029z.v.jx = "And he put them in ward in the house of the captain of the guard, into the prison, the place where Joseph was bound.";
            a.a.a.b.c.b.a.e.b.fu = V.i.dm;
            return 1914211123;
        }

        public String mo(float f, byte b, int i, short s) {
            gb.v.bL(0.858843f, S.K.mm);
            a.a.a.a.b.b.h.K.kS("And it came to pass after these things, that his master's wife cast her eyes upon Joseph; and she said, Lie with me.", a.a.a.b.a.a.d.t.h.eM, B.InterfaceC0002B.cn, 0.7913773f);
            return sx.v.gi;
        }

        public char mp(byte b, float f) {
            C0017n.InterfaceC0001n.U(-1808767261, a.a.a.a.b.c.h.g.Q, 0.60859835f);
            return (char) 26095;
        }

        public float mn() {
            A.G.iQ = EnumC0138e.h.al;
            U.f.kb = true;
            Y.g.lb(0.18257701f, a.a.a.b.a.a.c.B.g.cv, a.a.a.b.a.a.c.f.he.kj);
            return 0.12943316f;
        }
    }

    private void uf(String method, String group, String parameter) {
        a.a.a.a.b.g.b bVarAx = Addon.p.ax(group);
        if (bVarAx == null) {
            bVarAx = new a.a.a.a.b.g.b(group);
            Addon.p.B.add(bVarAx);
            a.a.a.b.a.a.i.t.yq.rY();
        }
        byte b = -1;
        switch (method.hashCode()) {
            case -934610812:
                if (method.equals((String) a((char) (-449970173)))) {
                    b = 3;
                }
                break;
            case 96417:
                if (method.equals((String) a((char) (-1770127358)))) {
                    b = 2;
                }
                break;
            case 99339:
                if (method.equals((String) a((char) (-607846396)))) {
                    b = 4;
                }
                break;
            case 3322014:
                if (method.equals((String) a((char) (-89980927)))) {
                    b = 1;
                }
                break;
            case 108404047:
                if (method.equals((String) a((char) (-326500352)))) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
                bVarAx.j();
                EF((String) a((char) (-1243086843)));
                break;
            case 1:
                if (bVarAx.d().isEmpty()) {
                    EF((String) a((char) 1613561862));
                } else {
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    boolean z = true;
                    boolean z2 = true;
                    for (a.a.a.a.b.g.d dVar : bVarAx.d()) {
                        if (!z) {
                            sb.append((String) a((char) (-1391525881)));
                        }
                        sb.append(dVar.a());
                        z = false;
                        i++;
                        if (i > 3) {
                            EF(((String) (z2 ? a((char) 1334706184) : a((char) 2033582089))) + String.valueOf(sb));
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
                    bVarAx.g(parameter);
                    EF("§f" + parameter + (Addon.p.at(parameter) ? (String) a((char) 2079653898) : (String) a((char) (-1061486581))));
                } else {
                    EE();
                }
                break;
            case 3:
                if (parameter != null) {
                    bVarAx.f(parameter);
                    EF("§f" + parameter + (Addon.p.at(parameter) ? (String) a((char) (-371654646)) : (String) a((char) 413270027)));
                } else {
                    EE();
                }
                break;
            case 4:
                Addon.p.Q(group);
                new File(C.c((String) a((char) (-1308753908))), group + ".txt").delete();
                EF((String) a((char) 566427661));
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
            return new String[]{(String) a((char) 341901314), (String) a((char) (-2123366397)), (String) a((char) 1921318913)};
        }
        if (count > 3) {
            return null;
        }
        if ((!((String) seperated.getLast()).equals((String) a((char) (-585957374))) && !((String) seperated.getLast()).equals((String) a((char) 1511915523))) || (class_634VarMethod_1562 = Bh.method_1562()) == null) {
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
                if (str.equals((String) a((char) 661192707))) {
                    b = 2;
                }
                break;
            case 96417:
                if (str.equals((String) a((char) 518193154))) {
                    b = 1;
                }
                break;
            case 3322014:
                if (str.equals((String) a((char) 1005256705))) {
                    b = 3;
                }
                break;
            case 108404047:
                if (str.equals((String) a((char) 1786314752))) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
                uf(parameters[0], (String) a((char) (-663748594)), parameters.length == 2 ? parameters[1] : null);
                break;
            case 3:
                if (Addon.p.B.isEmpty()) {
                    EF((String) a((char) (-315424762)));
                } else {
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    boolean z = false;
                    for (a.a.a.a.b.g.b bVar : Addon.p.B) {
                        boolean z2 = true;
                        boolean z3 = true;
                        sb.append((String) a((char) 408485903)).append(bVar.e()).append((String) a((char) (-2107047920)));
                        for (a.a.a.a.b.g.d dVar : bVar.d()) {
                            if (!z2) {
                                sb.append((String) a((char) 1869152263));
                            }
                            sb.append(dVar.a());
                            z2 = false;
                            i++;
                            if (i > 3) {
                                EF(((String) (z3 ? a((char) (-1297219576)) : a((char) (-718077943)))) + String.valueOf(sb));
                                sb = new StringBuilder();
                                z3 = false;
                                z = true;
                                z2 = true;
                                i = 0;
                            }
                        }
                        sb.append((String) a((char) 626262032));
                    }
                    if (z) {
                        EF("§a" + String.valueOf(sb));
                    }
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

    public u() {
        super((String) a((char) 882245644), (String) a((char) (-1760100335)));
    }

    static {
        int i;
        byte[] bytes = "¾'½ÈôÝÁ\u0082¾ÝOã+&}\u001a\u0015íÀ\u0093~\u0094\u0081Æ\u0086¶£C@àQ\u008a(7ÌöI¥\u0011.>\u009fÌ\u001aeÓ\u0012;\u001a@_\u008aéÍýê\\\u0086gB9®\u0080ÆÈ:\u0013\u0012¥^\u000bN\u0098Å\u000f7\u0014\u0004\u0096z¾¹¡ì\\,¬ÞU\u0083\u0080o_¸ \u009d\u000b+\u001c.ÑæÊÁYÍ\u0002éMï]Ë~ËürZu=`h]G\n7økËX¤;\u001eAZÔ\u0094\u009f\u007f9®\u008d\u007f\u0005°\u0002_òA!\u0095åÂ@\u001bu§éz¨/bë]©1 \u009f\u0097\"ò|^bC[u¹1@b\u0013j\u0005 \n|6êÙ\u00adjy\r\u0019¥L3Ã`\u00adóù·e§µÕ\u0094\u001d¶>x!´\u001a\u009e\u0085\u008cÏ8î=\u001bs\u009fsÒxâáÝ£)·\u001cImz7ú¼\u001b\u0088ÆÕ\u0087³D\u00920Óóìûq3\u000f\u0081\u001f/ú\u001b\u008eiÐésr³Û»¨\u001b\\ÖÒi\u0080\u0015ª¡?i6o\u000b\u009bÄ@C\u008a½\u0016ó\u0017\u008b".getBytes("ISO_8859_1");
        byte[] bytes2 = "íz¢\u0099à\t`0".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = -1077109605;
                    break;
                case 1:
                    i = 144986939;
                    break;
                case 2:
                    i = -530129904;
                    break;
                case 3:
                    i = -458136926;
                    break;
                case 4:
                    i = -1760455698;
                    break;
                case 5:
                    i = 1632030030;
                    break;
                case 6:
                    i = -1295779901;
                    break;
                case 7:
                    i = 191943910;
                    break;
                case 8:
                    i = 113493357;
                    break;
                case 9:
                    i = 1341900361;
                    break;
                case 10:
                    i = -1930723679;
                    break;
                case 11:
                    i = -2047300813;
                    break;
                case 12:
                    i = -1487242837;
                    break;
                case 13:
                    i = 1851653082;
                    break;
                case 14:
                    i = -1861148026;
                    break;
                case 15:
                    i = 533844318;
                    break;
                case 16:
                    i = 1759897855;
                    break;
                case 17:
                    i = 1679854996;
                    break;
                case 18:
                    i = 1909300405;
                    break;
                case 19:
                    i = -1966604794;
                    break;
                case 20:
                    i = 1279706266;
                    break;
                case 21:
                    i = 28601615;
                    break;
                case 22:
                    i = -756352955;
                    break;
                case 23:
                    i = -223864709;
                    break;
                case 24:
                    i = 1265564105;
                    break;
                case 25:
                    i = -1000079390;
                    break;
                case 26:
                    i = -1463592505;
                    break;
                case 27:
                    i = -396019204;
                    break;
                case 28:
                    i = 2087204372;
                    break;
                case 29:
                    i = 1854849046;
                    break;
                case 30:
                    i = 1157200704;
                    break;
                case 31:
                    i = -963351943;
                    break;
                case 32:
                    i = 1736651878;
                    break;
                case 33:
                    i = 2130184621;
                    break;
                case 34:
                    i = 1308782286;
                    break;
                case 35:
                    i = -876990133;
                    break;
                case 36:
                    i = -237186636;
                    break;
                case 37:
                    i = -1514588072;
                    break;
                case 38:
                    i = -1066638558;
                    break;
                case 39:
                    i = -1763413511;
                    break;
                case 40:
                    i = 1083470167;
                    break;
                case 41:
                    i = 1033429920;
                    break;
                case 42:
                    i = 893808843;
                    break;
                case 43:
                    i = -608285738;
                    break;
                case 44:
                    i = 1491155149;
                    break;
                case 45:
                    i = -2104633547;
                    break;
                case 46:
                    i = 751416116;
                    break;
                case 47:
                    i = 1542650628;
                    break;
                case 48:
                    i = -1544941016;
                    break;
                case 49:
                    i = 55446250;
                    break;
                case 50:
                    i = -1213975867;
                    break;
                case 51:
                    i = 126868215;
                    break;
                case 52:
                    i = -1390501899;
                    break;
                case 53:
                    i = 1094108141;
                    break;
                case 54:
                    i = 4874261;
                    break;
                case 55:
                    i = -1805318680;
                    break;
                case 56:
                    i = -1660062323;
                    break;
                case 57:
                    i = -925068247;
                    break;
                case 58:
                    i = 1622945141;
                    break;
                case 59:
                    i = -1738058795;
                    break;
                case 60:
                    i = -342471701;
                    break;
                case 61:
                    i = 1265040968;
                    break;
                case 62:
                    i = -1669922808;
                    break;
                case 63:
                    i = -468872095;
                    break;
                case 64:
                    i = 1092420281;
                    break;
                case 65:
                    i = 2126825886;
                    break;
                case 66:
                    i = -1038221194;
                    break;
                case 67:
                    i = 1523469981;
                    break;
                case 68:
                    i = 1498195119;
                    break;
                case 69:
                    i = 906193524;
                    break;
                case 70:
                    i = 687248617;
                    break;
                case 71:
                    i = 679633356;
                    break;
                case 72:
                    i = 826786073;
                    break;
                case 73:
                    i = 1021645074;
                    break;
                case 74:
                    i = -68224129;
                    break;
                case 75:
                    i = -171680959;
                    break;
                case 76:
                    i = -1055533934;
                    break;
                case 77:
                    i = -545906306;
                    break;
                case 78:
                    i = 448879128;
                    break;
                case 79:
                    i = -1700047773;
                    break;
                case 80:
                    i = -1158446085;
                    break;
                case 81:
                    i = -1860420967;
                    break;
                case 82:
                    i = -1708803448;
                    break;
                case 83:
                    i = -239361053;
                    break;
                case 84:
                    i = 891680847;
                    break;
                case 85:
                    i = 463871315;
                    break;
                case 86:
                    i = 1781117384;
                    break;
                case 87:
                    i = 1943456701;
                    break;
                case 88:
                    i = 172989164;
                    break;
                case 89:
                    i = -276496476;
                    break;
                case 90:
                    i = 1038931055;
                    break;
                case 91:
                    i = -2070455759;
                    break;
                case 92:
                    i = 323412623;
                    break;
                case 93:
                    i = 1070410228;
                    break;
                case 94:
                    i = -1771237362;
                    break;
                case 95:
                    i = 337426642;
                    break;
                case 96:
                    i = -95018420;
                    break;
                case 97:
                    i = 1076160927;
                    break;
                case 98:
                    i = 721327655;
                    break;
                case 99:
                    i = -216660946;
                    break;
                case 100:
                    i = 1154836617;
                    break;
                case 101:
                    i = 765866080;
                    break;
                case 102:
                    i = -104921766;
                    break;
                case 103:
                    i = -686125985;
                    break;
                case 104:
                    i = -1417815540;
                    break;
                case 105:
                    i = 1730706930;
                    break;
                case 106:
                    i = 957076229;
                    break;
                case 107:
                    i = 995197802;
                    break;
                case 108:
                    i = -169328346;
                    break;
                case 109:
                    i = 850250844;
                    break;
                case 110:
                    i = -1660923479;
                    break;
                case 111:
                    i = -1689129189;
                    break;
                case 112:
                    i = 815696857;
                    break;
                case 113:
                    i = 1845935583;
                    break;
                case 114:
                    i = -645941023;
                    break;
                case 115:
                    i = -952172790;
                    break;
                case 116:
                    i = 1229094840;
                    break;
                case 117:
                    i = 762261560;
                    break;
                case 118:
                    i = -1366030292;
                    break;
                case 119:
                    i = 2142521617;
                    break;
                case 120:
                    i = 1338638637;
                    break;
                case 121:
                    i = -1524239194;
                    break;
                case 122:
                    i = -634207311;
                    break;
                case 123:
                    i = 425235383;
                    break;
                case 124:
                    i = -520911373;
                    break;
                case 125:
                    i = -266904134;
                    break;
                case 126:
                    i = -66796279;
                    break;
                case 127:
                    i = -2111494949;
                    break;
                case 128:
                    i = -1961126171;
                    break;
                case 129:
                    i = -1361325250;
                    break;
                case 130:
                    i = 1306441843;
                    break;
                case 131:
                    i = -1059400454;
                    break;
                case 132:
                    i = 1841733218;
                    break;
                case 133:
                    i = -993481870;
                    break;
                case 134:
                    i = 1382805841;
                    break;
                case 135:
                    i = 2029866112;
                    break;
                case 136:
                    i = 1673545309;
                    break;
                case 137:
                    i = -438114852;
                    break;
                case 138:
                    i = -1956269950;
                    break;
                case 139:
                    i = 1715479140;
                    break;
                case 140:
                    i = -639362148;
                    break;
                case 141:
                    i = 1298701312;
                    break;
                case 142:
                    i = 1976374530;
                    break;
                case 143:
                    i = 1490604991;
                    break;
                case 144:
                    i = 263805806;
                    break;
                case 145:
                    i = -90224807;
                    break;
                case 146:
                    i = -2059520253;
                    break;
                case 147:
                    i = 1810090027;
                    break;
                case 148:
                    i = 222692892;
                    break;
                case 149:
                    i = -1243478065;
                    break;
                case 150:
                    i = 1943486825;
                    break;
                case 151:
                    i = -684075413;
                    break;
                case 152:
                    i = -1457806090;
                    break;
                case 153:
                    i = -204686537;
                    break;
                case 154:
                    i = -761891088;
                    break;
                case 155:
                    i = 1912009910;
                    break;
                case 156:
                    i = -1126015707;
                    break;
                case 157:
                    i = 1427474625;
                    break;
                case 158:
                    i = 1925087187;
                    break;
                case 159:
                    i = 1103763540;
                    break;
                case 160:
                    i = 869089281;
                    break;
                case 161:
                    i = -126876331;
                    break;
                case 162:
                    i = -1543475028;
                    break;
                case 163:
                    i = 137458354;
                    break;
                case 164:
                    i = 799861712;
                    break;
                case 165:
                    i = 1710378507;
                    break;
                case 166:
                    i = -1054910329;
                    break;
                case 167:
                    i = -783978438;
                    break;
                case 168:
                    i = -1258032648;
                    break;
                case 169:
                    i = 1780849547;
                    break;
                case 170:
                    i = -2051452624;
                    break;
                case 171:
                    i = -85440449;
                    break;
                case 172:
                    i = 1725079448;
                    break;
                case 173:
                    i = 2003905597;
                    break;
                case 174:
                    i = -669096079;
                    break;
                case 175:
                    i = -698942083;
                    break;
                case 176:
                    i = -33158596;
                    break;
                case 177:
                    i = -534274381;
                    break;
                case 178:
                    i = 1105053181;
                    break;
                case 179:
                    i = -193721038;
                    break;
                case 180:
                    i = -1596947337;
                    break;
                case 181:
                    i = -1888747438;
                    break;
                case 182:
                    i = 892731222;
                    break;
                case 183:
                    i = -571262640;
                    break;
                case 184:
                    i = -1175460773;
                    break;
                case 185:
                    i = -2069548512;
                    break;
                case 186:
                    i = 1830644749;
                    break;
                case 187:
                    i = -1626265558;
                    break;
                case 188:
                    i = -1052230161;
                    break;
                case 189:
                    i = -1047826669;
                    break;
                case 190:
                    i = 1835262692;
                    break;
                case 191:
                    i = 1375259792;
                    break;
                case 192:
                    i = -998249842;
                    break;
                case 193:
                    i = 793055960;
                    break;
                case 194:
                    i = 683626666;
                    break;
                case 195:
                    i = 245614558;
                    break;
                case 196:
                    i = -1045161697;
                    break;
                case 197:
                    i = 683991837;
                    break;
                case 198:
                    i = -1616314492;
                    break;
                case 199:
                    i = 706886342;
                    break;
                case 200:
                    i = -836030950;
                    break;
                case 201:
                    i = 1491961788;
                    break;
                case 202:
                    i = 1829336467;
                    break;
                case 203:
                    i = -49694016;
                    break;
                case 204:
                    i = -245584098;
                    break;
                case 205:
                    i = -954013851;
                    break;
                case 206:
                    i = 2030914680;
                    break;
                case 207:
                    i = -124625513;
                    break;
                case 208:
                    i = -671313270;
                    break;
                case 209:
                    i = -1372872401;
                    break;
                case 210:
                    i = -1084394320;
                    break;
                case 211:
                    i = 1323569260;
                    break;
                case 212:
                    i = 1966216552;
                    break;
                case 213:
                    i = -858665149;
                    break;
                case 214:
                    i = 1352247559;
                    break;
                case 215:
                    i = -58347611;
                    break;
                case 216:
                    i = 536904781;
                    break;
                case 217:
                    i = -1764505090;
                    break;
                case 218:
                    i = -1885591412;
                    break;
                case 219:
                    i = 1778552388;
                    break;
                case 220:
                    i = 711628987;
                    break;
                case 221:
                    i = 749381735;
                    break;
                case 222:
                    i = 2113524977;
                    break;
                case 223:
                    i = -319657817;
                    break;
                case 224:
                    i = -1388363398;
                    break;
                case 225:
                    i = -2102026589;
                    break;
                case 226:
                    i = -1734186372;
                    break;
                case 227:
                    i = 567995872;
                    break;
                case 228:
                    i = -922151721;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 834045241;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = -239571260;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = -601792458;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -930631000;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 746398595;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -2014256784;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1639313700;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -441658735;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -26996406;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1111953127;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -326511581;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = 1435292565;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1293631150;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -523183938;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1199327185;
                    break;
                case 244:
                    i = 1011677078;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 2070509857;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = -716937145;
                    break;
                case 247:
                    i = -1904613050;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = 773303063;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 1800373893;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -2021118014;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = 357382785;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = 2143389140;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 1099735005;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = -2001567286;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -1521087934;
                    break;
                default:
                    i = 1464849634;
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
            Object[] objArr = new Object[18];
            f157a = objArr;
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
        return ((Object[]) f157a)[c];
    }
}
