package a.a.a.b.a.a.i;

import a.a.a.a.a.a.C0025v;
import a.a.a.b.a.a.h.aO;
import a.a.a.b.a.a.h.aU;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.wz;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import net.minecraft.class_124;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.i.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/h.class */
public class C0167h extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d kd;
    private final a.a.a.b.a.b.b.d jZ;
    public static C0167h jY;
    private final a.a.a.b.a.b.b.f kb;
    private final a.a.a.b.a.b.b.d ki;
    private final a.a.a.b.a.b.b.f ka;
    private final a.a.a.b.a.b.b.d kf;
    public final a.a.a.b.a.b.b.d kg;
    private final a.a.a.b.a.b.b.d aZ;
    private final a.a.a.b.a.b.b.d ke;
    private final a.a.a.b.a.b.b.a H;
    private final DecimalFormat dT;
    private final a.a.a.b.a.b.b.a kc;
    private final a.a.a.b.a.b.b.d kh;
    public static boolean $skidonion$1106080906;

    /* JADX INFO: renamed from: a.a.a.b.a.a.i.h$u */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/h$u.class */
    public class u {
        public static double nD = 0.2908562769584083d;
        public byte nB = 116;
        public int nC = 44379823;
        public String nA = "Therefore Sarah laughed within herself, saying, After I am waxed old shall I have pleasure, my lord being old also?  And the LORD said unto Abraham, Wherefore did Sarah laugh, saying, Shall I of a surety bear a child, which am old?  Is any thing too hard for the LORD? At the time appointed I will return unto thee, according to the time of life, and Sarah shall have a son.";

        public static void ny(double d, byte b) {
            a.a.a.a.b.c.f.L.kK = "And God heard the voice of the lad; and the angel of God called to Hagar out of heaven, and said unto her, What aileth thee, Hagar? fear not; for God hath heard the voice of the lad where he is.";
        }

        public static byte nz(boolean z, int i, short s, String str, String str2) {
            wz.r.hx(a.a.a.a.b.a.F.go.lG, (short) 18634, "And Bela died, and Jobab the son of Zerah of Bozrah reigned in his stead.", (short) -30265, a.a.a.b.a.a.h.C.H.mB);
            C0025v.b.dM(a.a.a.a.a.a.M.y.bb, 1127305956, (char) 61640, gb.v.bO, (short) -31925);
            a.a.a.b.a.a.h.K.g.kD = a.a.a.b.a.a.d.t.h.eN;
            skidonion.ZZovm.I.d.cQ();
            return (byte) -113;
        }

        public boolean nx(boolean z, char c, char c2) {
            a.a.a.b.a.a.b.G.a.ap(0.006896916256745711d, aO.s.eq, a.a.a.b.a.a.d.t.h.eL, aU.aN.gw);
            return a.a.a.b.a.a.c.B.g.ct;
        }
    }

    static {
        ___.___(91, C0167h.class);
        ____.___91_00(C0167h.class);
    }

    public static class_124 kR(class_1657 player) {
        double dMethod_6032 = player.method_6032() + player.method_6067();
        if (dMethod_6032 > 18.0d) {
            return class_124.field_1060;
        }
        if (dMethod_6032 > 16.0d) {
            return class_124.field_1077;
        }
        if (dMethod_6032 > 12.0d) {
            return class_124.field_1054;
        }
        if (dMethod_6032 > 8.0d) {
            return class_124.field_1065;
        }
        return dMethod_6032 > 4.0d ? class_124.field_1061 : class_124.field_1079;
    }

    public static class_124 kS(int totems) {
        if (jY.kg.u()) {
            return class_124.field_1061;
        }
        if (totems > 10) {
            return class_124.field_1079;
        }
        if (totems > 8) {
            return class_124.field_1061;
        }
        if (totems > 6) {
            return class_124.field_1065;
        }
        if (totems > 4) {
            return class_124.field_1054;
        }
        return totems > 2 ? class_124.field_1077 : class_124.field_1060;
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        int iAa;
        int iPe;
        int iQ = this.kb.Q();
        ArrayList<class_1657> arrayList = new ArrayList(Bh.field_1687.method_18456());
        arrayList.sort(Comparator.comparingDouble(player -> {
            return Bh.field_1724.method_5739(player);
        }));
        for (class_1657 class_1657Var : arrayList) {
            if (class_1657Var != Bh.field_1724) {
                StringBuilder sb = new StringBuilder();
                String str = this.kd.u() ? (String) kU((char) (-1529610240)) : (String) kU((char) (-943128575));
                if (this.ke.u()) {
                    sb.append(kR(class_1657Var));
                    sb.append(this.dT.format(class_1657Var.method_6032() + class_1657Var.method_6067()));
                    sb.append(str);
                }
                sb.append(class_124.field_1070);
                sb.append(class_1657Var.method_5477().getString());
                if (this.kh.u()) {
                    sb.append(str);
                    sb.append(class_124.field_1068);
                    sb.append(this.dT.format(Bh.field_1724.method_5739(class_1657Var)));
                    sb.append((String) kU((char) 1546256386));
                }
                if (this.ki.u()) {
                    if (class_1657Var.method_6059(class_1294.field_5909)) {
                        sb.append(str);
                        sb.append(class_124.field_1080);
                        sb.append((String) kU((char) 961871875));
                        sb.append(class_1657Var.method_6112(class_1294.field_5909).method_5578() + 1);
                        sb.append(str);
                        sb.append((class_1657Var.method_6112(class_1294.field_5909).method_5584() / 20) + 1);
                        sb.append((String) kU((char) (-1945894908)));
                    }
                    if (class_1657Var.method_6059(class_1294.field_5904)) {
                        sb.append(str);
                        sb.append(class_124.field_1075);
                        sb.append((String) kU((char) (-1097531389)));
                        sb.append(class_1657Var.method_6112(class_1294.field_5904).method_5578() + 1);
                        sb.append(str);
                        sb.append((class_1657Var.method_6112(class_1294.field_5904).method_5584() / 20) + 1);
                        sb.append((String) kU((char) (-1745420284)));
                    }
                    if (class_1657Var.method_6059(class_1294.field_5910)) {
                        sb.append(str);
                        sb.append(class_124.field_1079);
                        sb.append((String) kU((char) 1999568899));
                        sb.append(class_1657Var.method_6112(class_1294.field_5910).method_5578() + 1);
                        sb.append(str);
                        sb.append((class_1657Var.method_6112(class_1294.field_5910).method_5584() / 20) + 1);
                        sb.append((String) kU((char) 714080260));
                    }
                    if (class_1657Var.method_6059(class_1294.field_5907)) {
                        sb.append(str);
                        sb.append(class_124.field_1078);
                        sb.append((String) kU((char) (-1260060669)));
                        sb.append(class_1657Var.method_6112(class_1294.field_5907).method_5578() + 1);
                        sb.append(str);
                        sb.append((class_1657Var.method_6112(class_1294.field_5907).method_5584() / 20) + 1);
                        sb.append((String) kU((char) (-1084882940)));
                    }
                }
                if (this.kf.u() && (iPe = Addon.o.pe(class_1657Var)) > 0) {
                    sb.append(str);
                    sb.append(kS(iPe));
                    sb.append((String) kU((char) (-194379771)));
                    sb.append(iPe);
                }
                boolean zAu = Addon.p.au(class_1657Var);
                if (!zAu || this.kc.f) {
                    int rgb = zAu ? this.kc.a().getRGB() : this.H.a().getRGB();
                    if (this.jZ.u()) {
                        a.a.a.c.a.l.f189a.R(drawContext.method_51448(), sb.toString(), this.ka.Q(), iQ, rgb, this.aZ.u());
                    } else {
                        drawContext.method_51433(Bh.field_1772, sb.toString(), this.ka.Q(), iQ, rgb, this.aZ.u());
                    }
                    if (this.jZ.u()) {
                        iAa = (int) a.a.a.c.a.l.f189a.aa();
                    } else {
                        Objects.requireNonNull(Bh.field_1772);
                        iAa = 9;
                    }
                    iQ += iAa;
                }
            }
        }
    }

    public C0167h() {
        super((String) kU((char) (-1727332346)), a.a.a.b.a.h.eM);
        this.dT = new DecimalFormat((String) kU((char) (-1091633145)));
        this.jZ = bA(new a.a.a.b.a.b.b.d((String) kU((char) (-722468856)), true));
        this.aZ = bA(new a.a.a.b.a.b.b.d((String) kU((char) 300285961), true));
        this.ka = bz(new a.a.a.b.a.b.b.f((String) kU((char) (-1779892214)), 0, 0, 1500));
        this.kb = bz(new a.a.a.b.a.b.b.f((String) kU((char) 5701643), 100, 0, 1000));
        this.H = by(new a.a.a.b.a.b.b.a((String) kU((char) (-904986612)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)));
        this.kc = by(new a.a.a.b.a.b.b.a((String) kU((char) 1971322893)).f(true));
        this.kd = bA(new a.a.a.b.a.b.b.d((String) kU((char) (-26542066)), false));
        this.ke = bA(new a.a.a.b.a.b.b.d((String) kU((char) (-8257521)), true));
        this.kf = bA(new a.a.a.b.a.b.b.d((String) kU((char) 1629618192), true));
        this.kg = bA(new a.a.a.b.a.b.b.d((String) kU((char) 1765670929), false));
        this.kh = bA(new a.a.a.b.a.b.b.d((String) kU((char) 1984167954), true));
        this.ki = bA(new a.a.a.b.a.b.b.d((String) kU((char) (-1327300589)), true));
        aU((String) kU((char) (-81330156)));
        jY = this;
    }

    private static native Object kU(char c);
}
