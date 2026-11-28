package a.a.a.b.a;

import a.a.a.a.a.a.C0021r;
import a.a.a.b.a.a.e.p;
import a.a.a.b.a.a.i.C0170k;
import a.a.a.b.a.a.i.C0172m;
import a.a.a.b.a.a.i.C0174o;
import a.a.a.b.a.a.i.H;
import a.a.a.b.a.a.i.Q;
import a.a.a.b.a.a.i.R;
import a.a.a.b.a.a.i.w;
import a.a.a.c.a.G;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.io.PrintWriter;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_4587;
import net.minecraft.class_7202;
import net.minecraft.class_7204;
import org.bytedeco.ffmpeg.global.avcodec;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/b.class */
public abstract class b extends a.a.a.b.a {
    private String bv;
    private final h bs;
    private final a.a.a.b.a.b.b.b bt;
    public final a.a.a.b.a.b.b.d bp;
    private final List bq;
    private final String br;
    protected boolean bu;
    static Object bw;

    public h aZ() {
        return this.bs;
    }

    public void bi() {
        if (a.a.a.b.a.a.e.k.zt.bb()) {
            a.a.a.b.a.a.e.k.zw.clear();
        }
    }

    public void z() {
    }

    public void bh(String icon, String message, int time, Boolean reversed, String id) {
        if (a.a.a.b.a.a.e.k.zt.bb()) {
            p pVar = new p(icon, message, time, reversed, id);
            a.a.a.b.a.a.e.k.zw.put(pVar.e != null ? pVar.e : String.valueOf(pVar.hashCode()), pVar);
        }
    }

    public void bn(String message) {
        Addon.e.b(new C0021r(message));
    }

    public static boolean bH() {
        return a.a.a.a.b.d.b.bH();
    }

    public a.a.a.b.a.b.b.g bE(a.a.a.b.a.b.b.g setting) {
        bw(setting);
        return setting;
    }

    public List bF() {
        return this.bq;
    }

    public void bt() {
    }

    private boolean aR() {
        return this instanceof C0170k;
    }

    public void v() {
    }

    public a.a.a.b.a.b.b.b bC(a.a.a.b.a.b.b.b setting) {
        bw(setting);
        return setting;
    }

    public void bk() {
        if (this.bu) {
            return;
        }
        if (!bG() && this.bp.u() && R.Xp.XI.u() && !aT()) {
            int iHashCode = R.Xp.Dt.u() ? hashCode() : -1;
            switch (i.f135a[((w) R.Xp.XH.al()).ordinal()]) {
                case 1:
                    G.HP("§2[+] §f" + aX(), iHashCode);
                    break;
                case 2:
                    G.HP(aZ().name().toLowerCase() + "." + aX().toLowerCase() + ".§aenable", iHashCode);
                    break;
                case 3:
                    G.HP(aX().toLowerCase() + " §aenabled", iHashCode);
                    break;
                case 4:
                    G.HP("§b" + aX() + " §aEnabled.", iHashCode);
                    break;
                case 5:
                    G.HP("§f" + aX() + " §aEnabled", iHashCode);
                    break;
                case 6:
                    G.HP("§7" + aX() + " toggled §aon", iHashCode);
                    break;
                case 7:
                    G.HP(aX() + " §a开启", iHashCode);
                    break;
                case 8:
                    G.HQ("§f[§b" + R.Xp.XG.ab() + "§f] [§3" + aX() + "§f] §7toggled §aon", iHashCode);
                    break;
                case 9:
                    G.HQ("§l" + aX() + " §aenabled.", iHashCode);
                    break;
            }
            bg((String) bK((char) (-2035679232)), aX() + " has been §aEnabled§f!", true, String.valueOf(iHashCode));
        }
        if (Addon.j != null) {
            Addon.j.AZ(this, true);
        }
        this.bu = true;
        Addon.x.ti(this, this::bq, this::bl);
        Addon.e.d(this);
        try {
            br();
            v();
        } catch (NullPointerException e) {
            Addon.d.log(Level.SEVERE, String.format((String) bK((char) 1931083777), gR()), (Throwable) e);
        }
    }

    public void aU(String chinese) {
        this.bv = chinese;
    }

    public void bu() {
        for (a.a.a.b.a.b.a aVar : bF()) {
            String str = gR() + "_" + aVar.H();
            Objects.requireNonNull(aVar);
            Objects.requireNonNull(aVar);
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), a.a.a.b.a.b.b.d.class, a.a.a.b.a.b.b.f.class, a.a.a.b.a.b.b.e.class, a.a.a.b.a.b.b.b.class, a.a.a.b.a.b.b.i.class, a.a.a.b.a.b.b.a.class, a.a.a.b.a.b.b.h.class).dynamicInvoker().invoke(aVar, 0) /* invoke-custom */) {
                case 0:
                    a.a.a.b.a.b.b.d dVar = (a.a.a.b.a.b.b.d) aVar;
                    dVar.x(Addon.l.ai(str, dVar.E()));
                    break;
                case 1:
                    a.a.a.b.a.b.b.f fVar = (a.a.a.b.a.b.b.f) aVar;
                    fVar.R(Addon.l.ag(str, (float) fVar.N()));
                    break;
                case 2:
                    a.a.a.b.a.b.b.e eVar = (a.a.a.b.a.b.b.e) aVar;
                    eVar.c(Addon.l.af(str, eVar.t()));
                    break;
                case 3:
                    a.a.a.b.a.b.b.b bVar = (a.a.a.b.a.b.b.b) aVar;
                    bVar.c(Addon.l.af(str, bVar.t()));
                    bVar.s(Addon.l.ah(str + "_hold"));
                    break;
                case 4:
                    ((a.a.a.b.a.b.b.i) aVar).ai(Addon.l.aj(str));
                    break;
                case 5:
                    a.a.a.b.a.b.b.a aVar2 = (a.a.a.b.a.b.b.a) aVar;
                    aVar2.b(new Color(Addon.l.af(str, aVar2.i().getRGB()), true));
                    aVar2.d(Addon.l.aj(str + "Rainbow") != null ? Addon.l.ai(str + "Rainbow", aVar2.k()) : Addon.l.ai(str + "Sync", aVar2.k()));
                    if (aVar2.e) {
                        aVar2.f = Addon.l.ai(str + "Boolean", aVar2.j());
                    }
                    break;
                case 6:
                    a.a.a.b.a.b.b.h hVar = (a.a.a.b.a.b.b.h) aVar;
                    hVar.ac(Addon.l.X(str, hVar.ae()));
                    break;
            }
        }
        boolean zAi = Addon.l.ai(gR() + "_state", this instanceof C0174o);
        if (zAi != this.bu) {
            bo(zAi);
        }
    }

    public a.a.a.b.a.b.b.h bx(a.a.a.b.a.b.b.h setting) {
        bw(setting);
        return setting;
    }

    public String aW() {
        return ak() == null ? (String) bK((char) (-1769930750)) : " §7[§f" + ak() + "§7]";
    }

    public void bl() {
        if (this.bu) {
            if (!bG() && this.bp.u() && R.Xp.XI.u() && !aT()) {
                int iHashCode = R.Xp.Dt.u() ? hashCode() : -1;
                switch (i.f135a[((w) R.Xp.XH.al()).ordinal()]) {
                    case 1:
                        G.HP("§4[-] §f" + aX(), iHashCode);
                        break;
                    case 2:
                        G.HP(aZ().name().toLowerCase() + "." + aX().toLowerCase() + ".§cdisable", iHashCode);
                        break;
                    case 3:
                        G.HP(aX().toLowerCase() + " §cdisabled", iHashCode);
                        break;
                    case 4:
                        G.HP("§b" + aX() + " §cDisabled.", iHashCode);
                        break;
                    case 5:
                        G.HP("§f" + aX() + " §cDisabled", iHashCode);
                        break;
                    case 6:
                        G.HP("§7" + aX() + " toggled §coff", iHashCode);
                        break;
                    case 7:
                        G.HP(aX() + " §c关闭", iHashCode);
                        break;
                    case 8:
                        G.HQ("§f[§b" + R.Xp.XG.ab() + "§f] [§3" + aX() + "§f] §7toggled §coff", iHashCode);
                        break;
                    case 9:
                        G.HQ("§l" + aX() + " §cdisabled.", iHashCode);
                        break;
                }
                bg((String) bK((char) (-757858301)), aX() + " has been §cDisabled§f!", true, String.valueOf(iHashCode));
            }
            if (Addon.j != null) {
                Addon.j.AZ(this, false);
            }
            this.bu = false;
            Addon.x.tj(this);
            Addon.e.j(this);
            br();
            z();
        }
    }

    public void am() {
    }

    public String aX() {
        return (!R.Xp.Xx.u() || this.bv == null) ? gR() : this.bv;
    }

    public a.a.a.b.a.b.b.e bD(a.a.a.b.a.b.b.e setting) {
        bw(setting);
        return setting;
    }

    public boolean bb() {
        return this.bu;
    }

    public boolean aT() {
        return false;
    }

    public b(String name, h category) {
        this(name, (String) bK((char) 1623785474), category);
    }

    public void D(class_332 drawContext, float tickDelta) {
    }

    private boolean aS() {
        return (this instanceof H) || (this instanceof C0172m) || (this instanceof Q) || (this instanceof R) || (this instanceof C0174o);
    }

    public void br() {
    }

    public void bs() {
    }

    public void bw(a.a.a.b.a.b.a setting) {
        this.bq.add(setting);
    }

    public void bf(String title, String message) {
        if (a.a.a.b.a.a.e.k.zt.bb()) {
            p pVar = new p(title, message);
            a.a.a.b.a.a.e.k.zw.put(pVar.e != null ? pVar.e : String.valueOf(pVar.hashCode()), pVar);
        }
    }

    public a.a.a.b.a.b.b.f bz(a.a.a.b.a.b.b.f setting) {
        bw(setting);
        return setting;
    }

    public b(String name, String description, h category) {
        super(name);
        this.bq = new ArrayList();
        this.bs = category;
        this.br = description;
        this.bt = bC(new a.a.a.b.a.b.b.b((String) bK((char) (-1834418172)), aR() ? 344 : -1)).l((String) bK((char) (-1756561403)));
        this.bp = bA(new a.a.a.b.a.b.b.d((String) bK((char) 1602486278), !aS())).l((String) bK((char) 754188295));
    }

    public String aV() {
        return aX() + aW();
    }

    public a.a.a.b.a.b.b.i bB(a.a.a.b.a.b.b.i setting) {
        bw(setting);
        return setting;
    }

    public void bj() {
        if (a.a.a.b.a.a.e.k.zt.bb()) {
            a.a.a.b.a.a.e.k.zw.entrySet().removeIf(entry -> {
                return ((p) entry.getValue()).f85a == a.a.a.b.a.a.e.e.bn;
            });
        }
    }

    public boolean bp(String rkey) {
        if (rkey.equalsIgnoreCase((String) bK((char) (-784531448)))) {
            this.bt.c(-1);
            return true;
        }
        try {
            int iMethod_1444 = class_3675.method_15981("key.keyboard." + rkey.toLowerCase()).method_1444();
            if (rkey.equalsIgnoreCase((String) bK((char) 216137736))) {
                iMethod_1444 = -1;
            }
            if (iMethod_1444 == 0) {
                return false;
            }
            this.bt.c(iMethod_1444);
            return true;
        } catch (NumberFormatException e) {
            if (bG()) {
                return false;
            }
            bm((String) bK((char) (-343408631)));
            return false;
        }
    }

    public boolean bc() {
        return !bb();
    }

    public void bd() {
        if (bb()) {
            bl();
        } else {
            bk();
        }
    }

    public String aY() {
        return this.br;
    }

    public String ak() {
        return null;
    }

    public void be(String message) {
        if (a.a.a.b.a.a.e.k.zt.bb()) {
            p pVar = new p(message);
            a.a.a.b.a.a.e.k.zw.put(pVar.e != null ? pVar.e : String.valueOf(pVar.hashCode()), pVar);
        }
    }

    static {
        int i;
        byte[] bytes = "gÊkÜÇ\u0085åâ\")ØBB°ß\u008eàãE¨\u009a.?ç\u0086½\u0006»Dáª\u0012D·\u001d \u009aEÂdæÏ±\\Õ\u0015ð!é2¬î\u008eÚÂ\u0005\u0003¬§ÕâÇê\u0007õ\u0088\u009dÍ\u0015\u0005¨¸ü\u008d\u0003\u009e¤Õ¢êÝe\u009c\u0098\u009d\u008aO\u0006.`C;ZÁ½\u009eÅ\u0093B¸FÎc\u0019=_\u0083Åi\\\t7".getBytes("ISO_8859_1");
        byte[] bytes2 = "~G\u008bs©\u008eêÑ".getBytes("ISO_8859_1");
        int i2 = 0;
        int length = bytes.length;
        do {
            switch (bytes[i2] & 255) {
                case 0:
                    i = 1574723694;
                    break;
                case 1:
                    i = 1369570403;
                    break;
                case 2:
                    i = -949855603;
                    break;
                case 3:
                    i = 1945347784;
                    break;
                case 4:
                    i = -1503230361;
                    break;
                case 5:
                    i = -467776385;
                    break;
                case 6:
                    i = 76627018;
                    break;
                case 7:
                    i = 124718264;
                    break;
                case 8:
                    i = -340881747;
                    break;
                case 9:
                    i = 992933679;
                    break;
                case 10:
                    i = 1996039546;
                    break;
                case 11:
                    i = -744161709;
                    break;
                case 12:
                    i = -484163831;
                    break;
                case 13:
                    i = -528927728;
                    break;
                case 14:
                    i = 1629740141;
                    break;
                case 15:
                    i = 1063966892;
                    break;
                case 16:
                    i = 93566046;
                    break;
                case 17:
                    i = 696724406;
                    break;
                case 18:
                    i = 239954796;
                    break;
                case 19:
                    i = 1892780287;
                    break;
                case 20:
                    i = -1377677924;
                    break;
                case 21:
                    i = -1233898345;
                    break;
                case 22:
                    i = 13444305;
                    break;
                case 23:
                    i = 258671160;
                    break;
                case 24:
                    i = -1984222990;
                    break;
                case 25:
                    i = -694599373;
                    break;
                case 26:
                    i = -1355175910;
                    break;
                case 27:
                    i = 382658395;
                    break;
                case 28:
                    i = 992982203;
                    break;
                case 29:
                    i = -2034386695;
                    break;
                case 30:
                    i = -162915973;
                    break;
                case 31:
                    i = 77569852;
                    break;
                case 32:
                    i = 1469386642;
                    break;
                case 33:
                    i = -203412766;
                    break;
                case 34:
                    i = -1057694290;
                    break;
                case 35:
                    i = 261262211;
                    break;
                case 36:
                    i = 1697596218;
                    break;
                case 37:
                    i = 1189978355;
                    break;
                case 38:
                    i = 1433310018;
                    break;
                case 39:
                    i = -770500887;
                    break;
                case 40:
                    i = 315071031;
                    break;
                case 41:
                    i = -537563379;
                    break;
                case 42:
                    i = 716314438;
                    break;
                case 43:
                    i = 1145162273;
                    break;
                case 44:
                    i = 576427379;
                    break;
                case 45:
                    i = 768787546;
                    break;
                case 46:
                    i = 1097125940;
                    break;
                case 47:
                    i = -1282563394;
                    break;
                case 48:
                    i = -1494858175;
                    break;
                case 49:
                    i = -1994103911;
                    break;
                case 50:
                    i = 846760083;
                    break;
                case 51:
                    i = -617131553;
                    break;
                case 52:
                    i = -1927408150;
                    break;
                case 53:
                    i = 704530390;
                    break;
                case 54:
                    i = -1608607820;
                    break;
                case 55:
                    i = 1844652757;
                    break;
                case 56:
                    i = 2082287387;
                    break;
                case 57:
                    i = -1371005973;
                    break;
                case 58:
                    i = 2025204880;
                    break;
                case 59:
                    i = 1859642320;
                    break;
                case 60:
                    i = -41212842;
                    break;
                case 61:
                    i = 511097349;
                    break;
                case 62:
                    i = -1315314790;
                    break;
                case 63:
                    i = 605382437;
                    break;
                case 64:
                    i = 1631746997;
                    break;
                case 65:
                    i = -830588945;
                    break;
                case 66:
                    i = 1464796977;
                    break;
                case 67:
                    i = 1238394290;
                    break;
                case 68:
                    i = -824885635;
                    break;
                case 69:
                    i = 1958547068;
                    break;
                case 70:
                    i = 1004218658;
                    break;
                case 71:
                    i = 1546935252;
                    break;
                case 72:
                    i = -1946171710;
                    break;
                case 73:
                    i = -545750567;
                    break;
                case 74:
                    i = 1093331797;
                    break;
                case 75:
                    i = 1318534971;
                    break;
                case 76:
                    i = 1246313701;
                    break;
                case 77:
                    i = -1903340307;
                    break;
                case 78:
                    i = 1992238610;
                    break;
                case 79:
                    i = 531044311;
                    break;
                case 80:
                    i = -1274696394;
                    break;
                case 81:
                    i = 1366773898;
                    break;
                case 82:
                    i = -1652306144;
                    break;
                case 83:
                    i = 1363872575;
                    break;
                case 84:
                    i = -639263990;
                    break;
                case 85:
                    i = -989506801;
                    break;
                case 86:
                    i = 1694908073;
                    break;
                case 87:
                    i = 325505996;
                    break;
                case 88:
                    i = 981163799;
                    break;
                case 89:
                    i = -13186080;
                    break;
                case 90:
                    i = 7780768;
                    break;
                case 91:
                    i = -1270313021;
                    break;
                case 92:
                    i = 350150007;
                    break;
                case 93:
                    i = -300225942;
                    break;
                case 94:
                    i = -767856748;
                    break;
                case 95:
                    i = -982101237;
                    break;
                case 96:
                    i = -2095299027;
                    break;
                case 97:
                    i = 1733881217;
                    break;
                case 98:
                    i = -1869006727;
                    break;
                case 99:
                    i = 152178766;
                    break;
                case 100:
                    i = 1889728104;
                    break;
                case 101:
                    i = -729005724;
                    break;
                case 102:
                    i = -1084698304;
                    break;
                case 103:
                    i = 811572474;
                    break;
                case 104:
                    i = 548778783;
                    break;
                case 105:
                    i = -199859199;
                    break;
                case 106:
                    i = -543856336;
                    break;
                case 107:
                    i = 1348596222;
                    break;
                case 108:
                    i = 1630389492;
                    break;
                case 109:
                    i = -1447834481;
                    break;
                case 110:
                    i = -1572100570;
                    break;
                case 111:
                    i = -1555955925;
                    break;
                case 112:
                    i = 989244865;
                    break;
                case 113:
                    i = 624965197;
                    break;
                case 114:
                    i = 2047775294;
                    break;
                case 115:
                    i = 897752209;
                    break;
                case 116:
                    i = 2076220920;
                    break;
                case 117:
                    i = 1005198688;
                    break;
                case 118:
                    i = 2126117653;
                    break;
                case 119:
                    i = -768972026;
                    break;
                case 120:
                    i = -1614562045;
                    break;
                case 121:
                    i = 668746667;
                    break;
                case 122:
                    i = -112178558;
                    break;
                case 123:
                    i = 1246086919;
                    break;
                case 124:
                    i = -1085345378;
                    break;
                case 125:
                    i = -1486911210;
                    break;
                case 126:
                    i = -2002004119;
                    break;
                case 127:
                    i = -810543451;
                    break;
                case 128:
                    i = 1182848733;
                    break;
                case 129:
                    i = -974747312;
                    break;
                case 130:
                    i = 1871327784;
                    break;
                case 131:
                    i = -634061177;
                    break;
                case 132:
                    i = 2117201316;
                    break;
                case 133:
                    i = 1251449051;
                    break;
                case 134:
                    i = -1275462392;
                    break;
                case 135:
                    i = 370111047;
                    break;
                case 136:
                    i = -1476179118;
                    break;
                case 137:
                    i = -1610530423;
                    break;
                case 138:
                    i = -1650836330;
                    break;
                case 139:
                    i = 1691714726;
                    break;
                case 140:
                    i = -2064302005;
                    break;
                case 141:
                    i = 49301692;
                    break;
                case 142:
                    i = 1302609484;
                    break;
                case 143:
                    i = -1824688464;
                    break;
                case 144:
                    i = 840814621;
                    break;
                case 145:
                    i = 1377684265;
                    break;
                case 146:
                    i = 2141685108;
                    break;
                case 147:
                    i = 806977624;
                    break;
                case 148:
                    i = 38724593;
                    break;
                case 149:
                    i = 417275694;
                    break;
                case 150:
                    i = 2121356743;
                    break;
                case 151:
                    i = -525520287;
                    break;
                case 152:
                    i = 1241026948;
                    break;
                case 153:
                    i = 2070439338;
                    break;
                case 154:
                    i = 1678753234;
                    break;
                case 155:
                    i = -1386709904;
                    break;
                case 156:
                    i = 1687418252;
                    break;
                case 157:
                    i = -825356532;
                    break;
                case 158:
                    i = 1618631649;
                    break;
                case 159:
                    i = 1824634482;
                    break;
                case 160:
                    i = -995666340;
                    break;
                case 161:
                    i = -1593787715;
                    break;
                case 162:
                    i = -295100860;
                    break;
                case 163:
                    i = -1670826891;
                    break;
                case 164:
                    i = -650335360;
                    break;
                case 165:
                    i = 952248262;
                    break;
                case 166:
                    i = 595838833;
                    break;
                case 167:
                    i = 1629898914;
                    break;
                case 168:
                    i = 2041558969;
                    break;
                case 169:
                    i = -1974913418;
                    break;
                case 170:
                    i = 513472488;
                    break;
                case 171:
                    i = -239684584;
                    break;
                case 172:
                    i = 1531529797;
                    break;
                case 173:
                    i = -566879747;
                    break;
                case 174:
                    i = -1773797752;
                    break;
                case 175:
                    i = 2122772208;
                    break;
                case 176:
                    i = -1754177178;
                    break;
                case 177:
                    i = 81213738;
                    break;
                case 178:
                    i = -1303460618;
                    break;
                case 179:
                    i = -2056599966;
                    break;
                case 180:
                    i = 1167733751;
                    break;
                case 181:
                    i = -1429043737;
                    break;
                case 182:
                    i = 1292334485;
                    break;
                case 183:
                    i = -77381661;
                    break;
                case 184:
                    i = -1381865212;
                    break;
                case 185:
                    i = -179434897;
                    break;
                case 186:
                    i = -46410626;
                    break;
                case 187:
                    i = 2064101685;
                    break;
                case 188:
                    i = 780993225;
                    break;
                case 189:
                    i = -571595757;
                    break;
                case 190:
                    i = -2010489550;
                    break;
                case 191:
                    i = -1326084668;
                    break;
                case 192:
                    i = -162417413;
                    break;
                case 193:
                    i = 967746855;
                    break;
                case 194:
                    i = -1559263499;
                    break;
                case 195:
                    i = 571165245;
                    break;
                case 196:
                    i = 1785772395;
                    break;
                case 197:
                    i = -67127826;
                    break;
                case 198:
                    i = -275781243;
                    break;
                case 199:
                    i = -2039980516;
                    break;
                case 200:
                    i = 1109485379;
                    break;
                case 201:
                    i = 686184152;
                    break;
                case 202:
                    i = 1945373982;
                    break;
                case 203:
                    i = -915059236;
                    break;
                case 204:
                    i = -224199816;
                    break;
                case 205:
                    i = 1080803992;
                    break;
                case 206:
                    i = 838016167;
                    break;
                case 207:
                    i = 399780168;
                    break;
                case 208:
                    i = 279670885;
                    break;
                case 209:
                    i = 1789272089;
                    break;
                case 210:
                    i = 184011697;
                    break;
                case 211:
                    i = -1588916045;
                    break;
                case 212:
                    i = -1754768485;
                    break;
                case 213:
                    i = -1319620100;
                    break;
                case 214:
                    i = -1717753397;
                    break;
                case 215:
                    i = 197098001;
                    break;
                case 216:
                    i = -901638488;
                    break;
                case 217:
                    i = 2043477478;
                    break;
                case 218:
                    i = -1277741178;
                    break;
                case 219:
                    i = 1316126621;
                    break;
                case 220:
                    i = 1389476031;
                    break;
                case 221:
                    i = -1032869691;
                    break;
                case 222:
                    i = -1307220972;
                    break;
                case 223:
                    i = 1729842059;
                    break;
                case 224:
                    i = -998333746;
                    break;
                case 225:
                    i = 1659823263;
                    break;
                case 226:
                    i = -1947509874;
                    break;
                case 227:
                    i = 1182690560;
                    break;
                case 228:
                    i = 1262528467;
                    break;
                case avcodec.AV_CODEC_ID_SVG /* 229 */:
                    i = 1723776351;
                    break;
                case avcodec.AV_CODEC_ID_GDV /* 230 */:
                    i = 749651151;
                    break;
                case avcodec.AV_CODEC_ID_FITS /* 231 */:
                    i = 1962264100;
                    break;
                case avcodec.AV_CODEC_ID_IMM4 /* 232 */:
                    i = -1219489830;
                    break;
                case avcodec.AV_CODEC_ID_PROSUMER /* 233 */:
                    i = 935503031;
                    break;
                case avcodec.AV_CODEC_ID_MWSC /* 234 */:
                    i = -935405789;
                    break;
                case avcodec.AV_CODEC_ID_WCMV /* 235 */:
                    i = 1648767716;
                    break;
                case avcodec.AV_CODEC_ID_RASC /* 236 */:
                    i = -1805847094;
                    break;
                case avcodec.AV_CODEC_ID_HYMT /* 237 */:
                    i = -1928004529;
                    break;
                case avcodec.AV_CODEC_ID_ARBC /* 238 */:
                    i = 1276440663;
                    break;
                case avcodec.AV_CODEC_ID_AGM /* 239 */:
                    i = -2074262983;
                    break;
                case avcodec.AV_CODEC_ID_LSCR /* 240 */:
                    i = -1938042146;
                    break;
                case avcodec.AV_CODEC_ID_VP4 /* 241 */:
                    i = 1065390636;
                    break;
                case avcodec.AV_CODEC_ID_IMM5 /* 242 */:
                    i = -1995736115;
                    break;
                case avcodec.AV_CODEC_ID_MVDV /* 243 */:
                    i = 1466078548;
                    break;
                case 244:
                    i = 93137934;
                    break;
                case avcodec.AV_CODEC_ID_CDTOONS /* 245 */:
                    i = 1167308873;
                    break;
                case avcodec.AV_CODEC_ID_MV30 /* 246 */:
                    i = 1094378657;
                    break;
                case 247:
                    i = -735206982;
                    break;
                case avcodec.AV_CODEC_ID_PFM /* 248 */:
                    i = -4018599;
                    break;
                case avcodec.AV_CODEC_ID_MOBICLIP /* 249 */:
                    i = 595328748;
                    break;
                case avcodec.AV_CODEC_ID_PHOTOCD /* 250 */:
                    i = -1457360733;
                    break;
                case avcodec.AV_CODEC_ID_IPU /* 251 */:
                    i = -236318545;
                    break;
                case avcodec.AV_CODEC_ID_ARGO /* 252 */:
                    i = -1924909231;
                    break;
                case avcodec.AV_CODEC_ID_CRI /* 253 */:
                    i = 978627330;
                    break;
                case avcodec.AV_CODEC_ID_SIMBIOSIS_IMX /* 254 */:
                    i = 239934813;
                    break;
                case avcodec.AV_CODEC_ID_SGA_VIDEO /* 255 */:
                    i = -2117995840;
                    break;
                default:
                    i = 1511757564;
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
            Object[] objArr = new Object[10];
            bw = objArr;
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

    public void bm(String message) {
        G.bm(message);
    }

    public void bo(boolean state) {
        if (this.bu == state) {
            return;
        }
        if (state) {
            bk();
        } else {
            bl();
        }
    }

    public a.a.a.b.a.b.b.b ba() {
        return this.bt;
    }

    public a.a.a.b.a.b.b.a by(a.a.a.b.a.b.b.a setting) {
        bw(setting);
        return setting;
    }

    public void bg(String icon, String message, Boolean isIcon, String id) {
        if (a.a.a.b.a.a.e.k.zt.bb()) {
            p pVar = new p(icon, message, isIcon.booleanValue(), id);
            a.a.a.b.a.a.e.k.zw.put(pVar.e != null ? pVar.e : String.valueOf(pVar.hashCode()), pVar);
        }
    }

    public a.a.a.b.a.b.b.d bA(a.a.a.b.a.b.b.d setting) {
        bw(setting);
        return setting;
    }

    public static void bI(class_7204 packetCreator) {
        if (Bh.method_1562() == null || Bh.field_1687 == null) {
            return;
        }
        class_7202 class_7202VarMethod_41937 = Bh.field_1687.method_41925().method_41937();
        try {
            Bh.method_1562().method_52787(packetCreator.predict(class_7202VarMethod_41937.method_41942()));
            if (class_7202VarMethod_41937 != null) {
                class_7202VarMethod_41937.close();
            }
        } catch (Throwable th) {
            if (class_7202VarMethod_41937 != null) {
                try {
                    class_7202VarMethod_41937.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static boolean bG() {
        return Bh.field_1724 == null || Bh.field_1724.field_3913 == null || Bh.field_1687 == null;
    }

    public void bq() {
    }

    public void bv(PrintWriter options, PrintWriter bindings) {
        for (a.a.a.b.a.b.a aVar : bF()) {
            String str = gR() + "_" + aVar.H();
            Objects.requireNonNull(aVar);
            Objects.requireNonNull(aVar);
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), a.a.a.b.a.b.b.d.class, a.a.a.b.a.b.b.f.class, a.a.a.b.a.b.b.e.class, a.a.a.b.a.b.b.b.class, a.a.a.b.a.b.b.i.class, a.a.a.b.a.b.b.a.class, a.a.a.b.a.b.b.h.class).dynamicInvoker().invoke(aVar, 0) /* invoke-custom */) {
                case 0:
                    options.println(str + ":" + ((a.a.a.b.a.b.b.d) aVar).u());
                    break;
                case 1:
                    options.println(str + ":" + ((a.a.a.b.a.b.b.f) aVar).O());
                    break;
                case 2:
                    bindings.println(str + ":" + ((a.a.a.b.a.b.b.e) aVar).m());
                    break;
                case 3:
                    a.a.a.b.a.b.b.b bVar = (a.a.a.b.a.b.b.b) aVar;
                    bindings.println(str + ":" + bVar.m());
                    bindings.println(str + "_hold:" + bVar.r());
                    break;
                case 4:
                    options.println(str + ":" + ((a.a.a.b.a.b.b.i) aVar).al().name());
                    break;
                case 5:
                    a.a.a.b.a.b.b.a aVar2 = (a.a.a.b.a.b.b.a) aVar;
                    options.println(str + ":" + aVar2.a().getRGB());
                    options.println(str + "Rainbow:" + aVar2.d);
                    if (aVar2.e) {
                        options.println(str + "Boolean:" + aVar2.f);
                    }
                    break;
                case 6:
                    options.println(str + ":" + ((a.a.a.b.a.b.b.h) aVar).ab());
                    break;
            }
        }
        options.println(gR() + "_state:" + bb());
    }

    public void M(class_4587 matrixStack) {
    }

    private static Object bK(char c) {
        return ((Object[]) bw)[c];
    }
}
