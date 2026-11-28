package a.a.a.b.a.a.f;

import a.a.a.c.a.EnumC0181d;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/w.class */
public class w extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.f lY;
    private final a.a.a.b.a.b.b.d Ij;
    private final a.a.a.b.a.b.b.d vg;
    private final a.a.a.b.a.b.b.i ec;
    public final a.a.a.b.a.b.b.f HU;
    private final a.a.a.b.a.b.b.d Ik;
    public final a.a.a.b.a.b.b.a iq;
    public final a.a.a.b.a.b.b.f HZ;
    public static w HT;
    private final a.a.a.b.a.b.b.d Ii;
    public final a.a.a.b.a.b.b.f HV;
    public final a.a.a.b.a.b.b.a Ia;
    public final a.a.a.b.a.b.b.a Ic;
    public final a.a.a.b.a.b.b.f HX;
    public final a.a.a.b.a.b.b.f HW;
    private final a.a.a.b.a.b.b.d Ig;
    public final a.a.a.b.a.b.b.a Ib;
    private final a.a.a.b.a.b.b.d Ih;
    public final a.a.a.b.a.b.b.i j;
    public final a.a.a.b.a.b.b.a Id;
    private final a.a.a.b.a.b.b.d Il;
    public final a.a.a.b.a.b.b.f ad;
    private final a.a.a.b.a.b.b.d Ie;
    private final a.a.a.b.a.b.b.d If;
    public final a.a.a.b.a.b.b.f HY;
    private final a.a.a.b.a.b.b.d dE;
    public final a.a.a.b.a.b.b.f lF;
    public static boolean $skidonion$184761335;

    static {
        ___.___(283, w.class);
        ____.___283_00(w.class);
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return ((EnumC0181d) this.j.al()).name();
    }

    public boolean yL(class_1297 entity) {
        if (entity == null || Bh.field_1724 == null || class_3532.method_15355((float) Bh.field_1724.method_5707(entity.method_19538())) > this.HX.O()) {
            return false;
        }
        Objects.requireNonNull(entity);
        Objects.requireNonNull(entity);
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), class_1657.class, class_1511.class, class_1542.class).dynamicInvoker().invoke(entity, 0) /* invoke-custom */) {
            case 0:
                class_1657 class_1657Var = (class_1657) entity;
                if (entity == Bh.field_1724) {
                    return this.vg.u();
                }
                return Addon.p.au(class_1657Var) ? this.dE.u() : this.If.u();
            case 1:
                return this.Ig.u();
            case 2:
                return this.Ik.u();
            default:
                switch (C0076j.f98a[entity.method_5864().method_5891().ordinal()]) {
                    case 1:
                    case 2:
                        return this.Ih.u();
                    case 3:
                        return this.Ii.u();
                    case 4:
                    case 5:
                        return this.Ij.u();
                    default:
                        return this.Il.u();
                }
        }
    }

    @Override // a.a.a.b.a.b
    public void v() {
        Addon.t.pQ();
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (this.Ie.u()) {
            Addon.t.pJ(() -> {
                Bh.field_1773.IRenderHand(Bh.field_1773.method_19418(), Bh.method_60646().method_60637(true), matrixStack.method_23760().method_23761());
            }, (EnumC0181d) this.j.al());
        }
    }

    @Override // a.a.a.b.a.b
    public void bs() {
        Addon.t.pQ();
    }

    public w() {
        super((String) yN((char) (-1980956672)), a.a.a.b.a.h.eH);
        this.ec = bB(new a.a.a.b.a.b.b.i((String) yN((char) (-614793215)), EnumC0072f.aQ));
        this.j = bB(new a.a.a.b.a.b.b.i((String) yN((char) 200802306), EnumC0181d.aU, () -> {
            return this.ec.al() == EnumC0072f.aQ;
        }));
        this.ad = bz(new a.a.a.b.a.b.b.f((String) yN((char) (-680198141)), 4.0d, 0.0d, 20.0d, 0.1d, () -> {
            return this.ec.al() == EnumC0072f.aQ;
        }));
        this.iq = by(new a.a.a.b.a.b.b.a((String) yN((char) 256966660), () -> {
            return this.ec.al() == EnumC0072f.aQ;
        }));
        this.HU = bz(new a.a.a.b.a.b.b.f((String) yN((char) (-788594683)), 10.0d, 0.0d, 20.0d, () -> {
            return this.ec.al() == EnumC0072f.aQ;
        }));
        this.HV = bz(new a.a.a.b.a.b.b.f((String) yN((char) (-1905262586)), 150.0d, 0.0d, 300.0d, () -> {
            return this.ec.al() == EnumC0072f.aQ;
        }));
        this.lY = bz(new a.a.a.b.a.b.b.f((String) yN((char) (-1219756025)), 2.0d, 0.0d, 6.0d, () -> {
            return this.ec.al() == EnumC0072f.aQ;
        }));
        this.HW = bz(new a.a.a.b.a.b.b.f((String) yN((char) (-1136656376)), 1.0d, 0.0d, 1.0d, 0.01d, () -> {
            return this.ec.al() == EnumC0072f.aQ;
        }));
        this.lF = bz(new a.a.a.b.a.b.b.f((String) yN((char) (-494993399)), avcodec.AV_CODEC_ID_SGA_VIDEO, 0, avcodec.AV_CODEC_ID_SGA_VIDEO, () -> {
            return this.ec.al() == EnumC0072f.aQ;
        }));
        this.HX = bz(new a.a.a.b.a.b.b.f((String) yN((char) 1497104394), 64, 16, 512, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.HY = bz(new a.a.a.b.a.b.b.f((String) yN((char) 401211403), 0.5d, 0.0d, 4.0d, 0.009999999776482582d, () -> {
            return this.ec.al() == EnumC0072f.aS;
        }));
        this.HZ = bz(new a.a.a.b.a.b.b.f((String) yN((char) (-1157890036)), 10, 5, 30, () -> {
            return this.ec.al() == EnumC0072f.aS;
        }));
        this.Ia = by(new a.a.a.b.a.b.b.a((String) yN((char) (-903741427)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.ec.al() == EnumC0072f.aS;
        }));
        this.Ib = by(new a.a.a.b.a.b.b.a((String) yN((char) 847708174), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.ec.al() == EnumC0072f.aS;
        }));
        this.Ic = by(new a.a.a.b.a.b.b.a((String) yN((char) 398393359), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.ec.al() == EnumC0072f.aS;
        }));
        this.Id = by(new a.a.a.b.a.b.b.a((String) yN((char) (-2009464816)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO), () -> {
            return this.ec.al() == EnumC0072f.aS;
        }));
        this.Ie = bA(new a.a.a.b.a.b.b.d((String) yN((char) (-912195567)), true, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.vg = bA(new a.a.a.b.a.b.b.d((String) yN((char) 410583058), true, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.If = bA(new a.a.a.b.a.b.b.d((String) yN((char) (-1921318893)), true, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.dE = bA(new a.a.a.b.a.b.b.d((String) yN((char) (-283508716)), true, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.Ig = bA(new a.a.a.b.a.b.b.d((String) yN((char) (-769523691)), true, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.Ih = bA(new a.a.a.b.a.b.b.d((String) yN((char) (-861994986)), false, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.Ii = bA(new a.a.a.b.a.b.b.d((String) yN((char) 146407447), false, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.Ij = bA(new a.a.a.b.a.b.b.d((String) yN((char) (-626720744)), false, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.Ik = bA(new a.a.a.b.a.b.b.d((String) yN((char) (-824115175)), true, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        this.Il = bA(new a.a.a.b.a.b.b.d((String) yN((char) (-46202854)), false, () -> {
            return this.ec.al() == EnumC0072f.aR;
        }));
        aU((String) yN((char) (-146472933)));
        HT = this;
    }

    private static native Object yN(char c);
}
