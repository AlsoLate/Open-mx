package a.a.a.b.a.a.f;

import a.a.a.a.a.a.C0006c;
import a.a.a.b.a.a.i.C0167h;
import com.google.common.collect.Maps;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.gj;
import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1934;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2703;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7828;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/O.class */
public class O extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a Jt;
    private final a.a.a.b.a.b.b.a vw;
    private final a.a.a.b.a.b.b.d ke;
    final Map Tc;
    private final a.a.a.b.a.b.b.a Ju;
    private final a.a.a.b.a.b.b.d dQ;
    private final a.a.a.b.a.b.b.d HQ;
    private final a.a.a.b.a.b.b.a iq;
    private final a.a.a.b.a.b.b.a wJ;
    public static boolean $skidonion$1920304111;

    static {
        ___.___(412, O.class);
        ____.___412_00(O.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        for (L l : this.Tc.values()) {
            a.a.a.a.b.b.m mVar = l.d;
            if (mVar != null) {
                class_1657 class_1657Var = mVar.f48a;
                if (Bh.field_1687 != null && Bh.field_1687.method_8393(class_1657Var.method_31476().field_9181, class_1657Var.method_31476().field_9180)) {
                    class_238 class_238VarMethod_30757 = ((gj) class_1657Var).getDimensions().method_30757(class_1657Var.method_19538());
                    if (this.wJ.f) {
                        a.a.a.a.b.b.o.Do(matrixStack, class_238VarMethod_30757, this.wJ.a());
                    }
                    if (this.iq.f) {
                        a.a.a.a.b.b.o.Dn(matrixStack, class_238VarMethod_30757, this.iq.a());
                    }
                    if (this.Jt.f || this.Ju.f) {
                        mVar.b(matrixStack, this.Jt, this.Ju, 1.0f);
                    }
                    if (this.vw.f) {
                        a.a.a.a.b.b.o.Di(class_1657Var.method_5477().getString() + (this.ke.u() ? String.valueOf(C0167h.kR(class_1657Var)) + " " + Hx(class_1657Var.method_6032() + class_1657Var.method_6067()) : (String) HA((char) (-858849280))) + ((!this.dQ.u() || Addon.o.pe(class_1657Var) <= 0) ? (String) HA((char) 2015035392) : String.valueOf(C0167h.kS(Addon.o.pe(class_1657Var))) + " -" + Addon.o.pe(class_1657Var)), new class_243(class_1657Var.method_23317(), ((gj) class_1657Var).getDimensions().method_30757(class_1657Var.method_19538()).field_1325 + 0.5d, class_1657Var.method_23321()), this.vw.a());
                    }
                } else if (l.b.d(300.0d)) {
                    l.d = null;
                }
            }
        }
    }

    public static float Hx(double value) {
        return new BigDecimal(value).setScale(1, RoundingMode.HALF_UP).floatValue();
    }

    public O() {
        super((String) HA((char) (-1687289855)), a.a.a.b.a.h.eH);
        this.wJ = by(new a.a.a.b.a.b.b.a((String) HA((char) (-476905470)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.iq = by(new a.a.a.b.a.b.b.a((String) HA((char) (-248184829)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.vw = by(new a.a.a.b.a.b.b.a((String) HA((char) (-784596988)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.Jt = by(new a.a.a.b.a.b.b.a((String) HA((char) (-1692008443)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.Ju = by(new a.a.a.b.a.b.b.a((String) HA((char) 833683462), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.Tc = Maps.newConcurrentMap();
        this.ke = bA(new a.a.a.b.a.b.b.d((String) HA((char) (-882114553)), true));
        this.dQ = bA(new a.a.a.b.a.b.b.d((String) HA((char) 65863688), true));
        this.HQ = bA(new a.a.a.b.a.b.b.d((String) HA((char) (-1044316151)), true));
        aU((String) HA((char) (-952827894)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    @a.a.a.a.a.b.b
    public void t(C0006c event) throws MatchException {
        if (bG()) {
            return;
        }
        class_2703 class_2703VarO = event.o();
        if (class_2703VarO instanceof class_2703) {
            class_2703 class_2703Var = class_2703VarO;
            if (class_2703Var.method_46327().contains(class_2703.class_5893.field_29136)) {
                for (class_2703.class_2705 class_2705Var : class_2703Var.method_46330()) {
                    if (class_2705Var.comp_1110() != class_1934.field_9219) {
                        for (UUID uuid : this.Tc.keySet()) {
                            if (uuid.equals(class_2705Var.comp_1107().getId())) {
                                L l = (L) this.Tc.get(uuid);
                                if (this.HQ.u()) {
                                    Bh.execute(() -> {
                                        bm("§f" + l.f90a + " §rLogged back at §f" + l.c.method_10263() + ", " + l.c.method_10264() + ", " + l.c.method_10260());
                                    });
                                }
                                this.Tc.remove(uuid);
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        class_7828 class_7828VarO = event.o();
        if (class_7828VarO instanceof class_7828) {
            try {
                for (UUID uuid2 : class_7828VarO.comp_1105()) {
                    for (class_746 class_746Var : Addon.x.tm()) {
                        if (class_746Var != Bh.field_1724 && class_746Var.method_5667().equals(uuid2) && !this.Tc.containsKey(uuid2)) {
                            a.a.a.a.b.b.m mVar = new a.a.a.a.b.b.m(class_746Var);
                            if (this.HQ.u()) {
                                Bh.execute(() -> {
                                    bm("§f" + class_746Var.method_5477().getString() + " §rLogged out at §f" + class_746Var.method_31477() + ", " + class_746Var.method_31478() + ", " + class_746Var.method_31479());
                                });
                            }
                            this.Tc.put(uuid2, new L(class_746Var.method_5477().getString(), mVar));
                        }
                    }
                }
            } catch (Throwable th) {
                throw new MatchException(th.toString(), th);
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.Tc.clear();
    }

    private static native Object HA(char c);
}
