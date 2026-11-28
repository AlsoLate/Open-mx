package a.a.a.b.a.a.f;

import dev.mx.addon.Addon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_1657;
import net.minecraft.class_1739;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_6880;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/P.class */
public class P extends a.a.a.b.a.b {
    final Color Tq;
    private final a.a.a.b.a.b.b.a Tp;
    final Color Tr;
    final Color Ts;
    private final a.a.a.b.a.b.b.a iq;
    private final a.a.a.b.a.b.b.a Tm;
    private final a.a.a.b.a.b.b.a Tl;
    private final a.a.a.b.a.b.b.d Tn;
    public static P Tj;
    final DecimalFormat dT;
    private final a.a.a.b.a.b.b.d Tk;
    private final a.a.a.b.a.b.b.i wO;
    private final a.a.a.b.a.b.b.a wJ;
    private final a.a.a.b.a.b.b.f EA;
    private final a.a.a.b.a.b.b.a To;
    public static boolean $skidonion$187172187;

    static int xC(class_2338 pos) {
        AtomicInteger atomicInteger = new AtomicInteger();
        atomicInteger.set(-1);
        float f = 1.0f;
        for (Map.Entry entry : a.a.a.a.b.d.c.Ao().entrySet()) {
            if (!(((class_1799) entry.getValue()).method_7909() instanceof class_1739)) {
                float fMethod_8225 = class_1890.method_8225((class_6880) Bh.field_1687.method_30349().method_30530(class_1893.field_9131.method_58273()).method_40264(class_1893.field_9131).get(), (class_1799) entry.getValue());
                float fMethod_7924 = ((class_1799) entry.getValue()).method_7924(Bh.field_1687.method_8320(pos));
                if (fMethod_8225 + fMethod_7924 > f) {
                    f = fMethod_8225 + fMethod_7924;
                    atomicInteger.set(((Integer) entry.getKey()).intValue());
                }
            }
        }
        return atomicInteger.get();
    }

    static {
        ___.___(418, P.class);
        ____.___418_10(P.class);
    }

    static float HI(class_2680 state, class_1799 itemStack) {
        int iMethod_8225;
        float fXA = xA(state, itemStack);
        if (fXA > 1.0f && (iMethod_8225 = class_1890.method_8225((class_6880) Bh.field_1687.method_30349().method_30530(class_1893.field_9131.method_58273()).method_40264(class_1893.field_9131).get(), itemStack)) > 0 && !itemStack.method_7960()) {
            fXA += (float) (StrictMath.pow(iMethod_8225, 2.0d) + 1.0d);
        }
        return Math.max(fXA, 0.0f);
    }

    static float xy(class_2338 position, class_1799 itemStack) {
        class_2680 class_2680VarMethod_8320 = Bh.field_1687.method_8320(position);
        float fMethod_26214 = class_2680VarMethod_8320.method_26214(Bh.field_1687, position);
        if (fMethod_26214 < 0.0f) {
            return 0.0f;
        }
        return (HI(class_2680VarMethod_8320, itemStack) / fMethod_26214) / ((!class_2680VarMethod_8320.method_29291() || itemStack.method_7951(class_2680VarMethod_8320)) ? 30.0f : 100.0f);
    }

    static float xA(class_2680 state, class_1799 itemStack) {
        float fMethod_7924 = 1.0f;
        if (itemStack != null && !itemStack.method_7960()) {
            fMethod_7924 = 1.0f * itemStack.method_7924(state);
        }
        return fMethod_7924;
    }

    static double xx(class_2338 pos, int slot, double damage) {
        return ((double) (((1.0f / xy(pos, Bh.field_1724.method_31548().method_5438(slot))) / 20.0f) * 1000.0f)) * damage;
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        for (a.a.a.c.a.E e : Addon.n.kj.values()) {
            if (e != null && e.a() != null) {
                class_1657 class_1657Var = (class_1657) e.a();
                double dG = 0.5d * (1.0d - e.c.g((a.a.a.a.b.a.t) this.wO.al()));
                class_238 class_238VarMethod_1002 = new class_238(e.f186a).method_1002(dG, dG, dG).method_1002(-dG, -dG, -dG);
                if (this.iq.f) {
                    a.a.a.a.b.b.o.Dn(matrixStack, class_238VarMethod_1002, HF(class_1657Var));
                }
                if (this.wJ.f) {
                    a.a.a.a.b.b.o.Do(matrixStack, class_238VarMethod_1002, HG(class_1657Var));
                }
                a.a.a.a.b.b.o.Dj(class_1657Var.method_5477().getString(), e.f186a.method_46558().method_1031(0.0d, this.Tk.u() ? 0.15d : 0.0d, 0.0d), -1);
                if (this.Tk.u()) {
                    a.a.a.a.b.b.o.Dk(class_2561.method_30163(e.f ? (String) HJ((char) 522452992) : e.g ? (String) HJ((char) (-150077439)) : this.dT.format(Math.min(1.0d, e.d.b() / e.e) * 100.0d)), e.f186a.method_46558().method_1031(0.0d, -0.15d, 0.0d), 0.0d, 0.0d, 1.0d, e.g ? Bh.field_1687.method_22347(e.f186a) ? this.Tr : this.Tq : a.a.a.a.b.b.l.a(this.Tq, this.Tr, e.d.b() / e.e));
                }
            }
        }
        if (this.Tn.u()) {
            for (int i = 0; i < Addon.n.kk.size(); i++) {
                a.a.a.c.a.E e2 = (a.a.a.c.a.E) Addon.n.kk.get(Integer.valueOf(i));
                if (e2 == null || e2.a() == null || Bh.field_1687.method_22347(e2.f186a)) {
                    Addon.n.kk.remove(Integer.valueOf(i));
                } else {
                    a.a.a.c.a.E e3 = (a.a.a.c.a.E) Addon.n.kj.get(Integer.valueOf(i));
                    if (e3 == null || !e3.f186a.equals(e2.f186a)) {
                        double dG2 = 0.5d * (1.0d - e2.c.g((a.a.a.a.b.a.t) this.wO.al()));
                        class_238 class_238VarMethod_1003 = new class_238(e2.f186a).method_1002(dG2, dG2, dG2).method_1002(-dG2, -dG2, -dG2);
                        if (this.Tp.f) {
                            a.a.a.a.b.b.o.Dn(matrixStack, class_238VarMethod_1003, this.Tp.a());
                        }
                        if (this.To.f) {
                            a.a.a.a.b.b.o.Do(matrixStack, class_238VarMethod_1003, this.To.a());
                        }
                        a.a.a.a.b.b.o.Dj(e2.a().method_5477().getString(), e2.f186a.method_46558().method_1031(0.0d, 0.15d, 0.0d), -1);
                        a.a.a.a.b.b.o.Dj((String) HJ((char) (-1894252542)), e2.f186a.method_46558().method_1031(0.0d, -0.15d, 0.0d), this.Ts.getRGB());
                    }
                }
            }
        }
    }

    public P() {
        super((String) HJ((char) (-868220925)), a.a.a.b.a.h.eH);
        this.Tk = bA(new a.a.a.b.a.b.b.d((String) HJ((char) (-51707900)), true));
        this.EA = bz(new a.a.a.b.a.b.b.f((String) HJ((char) (-576258043)), 1.0d, 0.0d, 2.0d, 0.01d));
        this.wJ = by(new a.a.a.b.a.b.b.a((String) HJ((char) 1527382022), new Color(198, 176, 12, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.iq = by(new a.a.a.b.a.b.b.a((String) HJ((char) 719781895), new Color(198, 176, 12, 78)).f(true));
        this.Tl = by(new a.a.a.b.a.b.b.a((String) HJ((char) 825491464), new Color(30, 45, 169, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.Tm = by(new a.a.a.b.a.b.b.a((String) HJ((char) (-1369243639)), new Color(30, 45, 169, 78)).f(true));
        this.wO = bB(new a.a.a.b.a.b.b.i((String) HJ((char) 1151795210), a.a.a.a.b.a.t.gR));
        this.Tn = bA(new a.a.a.b.a.b.b.d((String) HJ((char) (-858783733)), true));
        this.To = by(new a.a.a.b.a.b.b.a((String) HJ((char) (-899350516)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.Tp = by(new a.a.a.b.a.b.b.a((String) HJ((char) (-493223923)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.dT = new DecimalFormat((String) HJ((char) (-1961164786)));
        this.Tq = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 6, 6);
        this.Tr = new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, 12);
        this.Ts = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 179, 96);
        aU((String) HJ((char) (-1827405809)));
        Tj = this;
    }

    private Color HF(class_1657 player) {
        return Addon.p.au(player) ? this.Tm.a() : this.iq.a();
    }

    public static double HH(class_2338 pos, boolean extraBreak) {
        int iXC = xC(pos);
        if (iXC == -1) {
            iXC = Bh.field_1724.method_31548().field_7545;
        }
        return xx(pos, iXC, extraBreak ? 1.0d : Tj.EA.O());
    }

    private Color HG(class_1657 player) {
        return Addon.p.au(player) ? this.Tl.a() : this.wJ.a();
    }

    private static native Object HJ(char c);
}
