package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0020q;
import a.a.a.b.a.a.c.C0061b;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/v.class */
public class C0107v extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f rs;
    public final a.a.a.b.a.b.b.d iu;
    public final a.a.a.b.a.b.b.a H;
    private int rx;
    public final a.a.a.b.a.b.b.f rq;
    public final a.a.a.b.a.b.b.f rr;
    private class_2338 rw;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.f er;
    boolean rt;
    public final a.a.a.b.a.b.b.f kU;
    public static C0107v rm;
    private final a.a.a.b.a.b.b.f et;
    class_243 rv;
    public final a.a.a.b.a.b.b.d rp;
    public final a.a.a.b.a.b.b.d rn;
    private int ry;
    boolean ru;
    public final a.a.a.b.a.b.b.d ro;
    public static boolean $skidonion$1901211831;

    @a.a.a.a.a.b.b
    public void bX(a.a.a.a.a.a.V event) {
        int i;
        class_2350 class_2350VarHd;
        if (this.rp.u()) {
            return;
        }
        if (!Bh.field_1724.method_5805() || Bh.field_1724.method_6128()) {
            bl();
            return;
        }
        if (this.rx > 8) {
            bl();
            return;
        }
        if (this.rw == null) {
            bl();
            return;
        }
        class_243 class_243VarMethod_19538 = Bh.field_1724.method_19538();
        this.rv = new class_243(((double) this.rw.method_10263()) + 0.5d, Bh.field_1724.method_23318(), ((double) this.rw.method_10260()) + 0.5d);
        if (Addon.f.hc(this.rw) && (class_2350VarHd = Addon.f.hd(this.rw)) != null) {
            this.rv = this.rv.method_1019(new class_243(((double) class_2350VarHd.method_10163().method_10263()) * 0.5d, ((double) class_2350VarHd.method_10163().method_10264()) * 0.5d, ((double) class_2350VarHd.method_10163().method_10260()) * 0.5d));
        }
        this.ru = true;
        this.rt = true;
        float f = (gJ(class_243VarMethod_19538, this.rv).field_1343 / 180.0f) * 3.1415927f;
        double dMin = Math.min(0.2873d, class_243VarMethod_19538.method_1022(this.rv));
        double d = ((double) (-((float) Math.sin(f)))) * dMin;
        double dCos = ((double) ((float) Math.cos(f))) * dMin;
        event.N(d);
        event.P(dCos);
        if (Math.abs(d) < 0.1d && Math.abs(dCos) < 0.1d && class_243VarMethod_19538.field_1351 <= ((double) this.rw.method_10264()) + 0.5d) {
            bl();
        }
        if (Bh.field_1724.field_5976) {
            int i2 = this.rx + 1;
            i = i2;
            this.rx = i2;
        } else {
            i = 0;
        }
        this.rx = i;
    }

    @a.a.a.a.a.b.b
    public void u(a.a.a.a.a.a.U event) {
        int i;
        class_2350 class_2350VarHd;
        this.rw = Addon.f.hb((float) this.ew.O(), true, this.rn.u(), this.ro.u());
        if (this.rw == null) {
            bl();
            return;
        }
        this.ry++;
        if (this.ry > this.rs.O() - 1.0d) {
            bl();
            return;
        }
        this.ru = true;
        if (this.rp.u()) {
            if (!Bh.field_1724.method_5805() || Bh.field_1724.method_6128()) {
                bl();
                return;
            }
            if (this.rx > 8) {
                bl();
                return;
            }
            if (this.rw == null) {
                bl();
                return;
            }
            class_243 class_243VarMethod_19538 = Bh.field_1724.method_19538();
            this.rv = new class_243(((double) this.rw.method_10263()) + 0.5d, Bh.field_1724.method_23318(), ((double) this.rw.method_10260()) + 0.5d);
            if (Addon.f.hc(this.rw) && (class_2350VarHd = Addon.f.hd(this.rw)) != null) {
                this.rv = this.rv.method_1019(new class_243(((double) class_2350VarHd.method_10163().method_10263()) * 0.5d, ((double) class_2350VarHd.method_10163().method_10264()) * 0.5d, ((double) class_2350VarHd.method_10163().method_10260()) * 0.5d));
            }
            this.ru = true;
            this.rt = true;
            float f = (gJ(class_243VarMethod_19538, this.rv).field_1343 / 180.0f) * 3.1415927f;
            double dMin = Math.min(0.2873d, class_243VarMethod_19538.method_1022(this.rv));
            double d = ((double) (-((float) Math.sin(f)))) * dMin;
            double dCos = ((double) ((float) Math.cos(f))) * dMin;
            if (Math.abs(d) < 0.25d && Math.abs(dCos) < 0.25d && class_243VarMethod_19538.field_1351 <= ((double) this.rw.method_10264()) + 0.8d) {
                bl();
                return;
            }
            if (Bh.field_1724.field_5976) {
                int i2 = this.rx + 1;
                i = i2;
                this.rx = i2;
            } else {
                i = 0;
            }
            this.rx = i;
        }
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (this.rv == null || this.rw == null) {
            return;
        }
        GL11.glEnable(3042);
        Color colorA = this.H.a();
        class_243 class_243Var = new class_243(this.rv.field_1352, this.rw.method_10264(), this.rv.method_10215());
        if (this.iu.u()) {
            double d = 0.0d;
            while (true) {
                double d2 = d;
                if (d2 >= this.rq.O()) {
                    break;
                }
                oI(matrixStack, a.a.a.a.b.b.l.d(colorA, (int) Math.min(((double) (colorA.getAlpha() * 2)) / (this.rq.O() / 0.01d), 255.0d)), d2, class_243Var, this.rr.Q());
                d = d2 + 0.01d;
            }
        } else {
            oI(matrixStack, colorA, this.rq.O(), class_243Var, this.rr.Q());
        }
        GL11.glDisable(3042);
    }

    static {
        ___.___(146, C0107v.class);
        ____.___146_30(C0107v.class);
    }

    private static double gL(double angleIn) {
        double d = angleIn % 360.0d;
        if (d >= 180.0d) {
            d -= 360.0d;
        }
        if (d < -180.0d) {
            d += 360.0d;
        }
        return d;
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.ru = false;
        if (bG()) {
            bl();
        } else {
            this.rt = false;
            this.rw = Addon.f.hb((float) this.ew.O(), true, this.rn.u(), this.ro.u());
        }
    }

    @a.a.a.a.a.b.b(c = -99)
    public void lq(a.a.a.a.a.a.R event) {
        if (this.ru) {
            event.ai(this.kU.P());
        }
    }

    @a.a.a.a.a.b.b
    public void kM(C0006c event) {
        if (event.o() instanceof class_2708) {
            bl();
        }
    }

    public C0107v() {
        super((String) oK((char) 1748697088), (String) oK((char) 1308491776), a.a.a.b.a.h.eI);
        this.rn = bA(new a.a.a.b.a.b.b.d((String) oK((char) 1966081), true));
        this.kU = bz(new a.a.a.b.a.b.b.f((String) oK((char) 1105395714), 1.0d, 0.1d, 8.0d, 0.1d));
        this.ro = bA(new a.a.a.b.a.b.b.d((String) oK((char) 493027331), true));
        this.rp = bA(new a.a.a.b.a.b.b.d((String) oK((char) (-803340284)), false));
        this.H = by(new a.a.a.b.a.b.b.a((String) oK((char) 485163013), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)));
        this.rq = bz(new a.a.a.b.a.b.b.f((String) oK((char) 1343684614), 1.0d, 0.10000000149011612d, 2.5d));
        this.iu = bA(new a.a.a.b.a.b.b.d((String) oK((char) (-678100985)), true));
        this.rr = bz(new a.a.a.b.a.b.b.f((String) oK((char) (-84541432)), 180, 0, 360));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) oK((char) (-1729101815)), 5, 1, 50));
        this.rs = bz(new a.a.a.b.a.b.b.f((String) oK((char) (-1453195254)), 40, 0, 100));
        String str = (String) oK((char) (-1427832821));
        a.a.a.b.a.b.b.d dVar = this.rp;
        Objects.requireNonNull(dVar);
        this.er = bz(new a.a.a.b.a.b.b.f(str, 0.8d, 0.0d, 1.0d, 0.01d, dVar::u));
        String str2 = (String) oK((char) 1385758732);
        a.a.a.b.a.b.b.d dVar2 = this.rp;
        Objects.requireNonNull(dVar2);
        this.et = bz(new a.a.a.b.a.b.b.f(str2, 10, 0, 100, dVar2::u));
        this.rt = false;
        this.ru = false;
        aU((String) oK((char) 2094596109));
        rm = this;
    }

    @a.a.a.a.a.b.b
    public void al(a.a.a.a.a.a.aa event) {
        class_2350 class_2350VarHd;
        if (!this.rp.u() || this.rw == null) {
            return;
        }
        this.rv = new class_243(((double) this.rw.method_10263()) + 0.5d, Bh.field_1724.method_23318(), ((double) this.rw.method_10260()) + 0.5d);
        if (Addon.f.hc(this.rw) && (class_2350VarHd = Addon.f.hd(this.rw)) != null) {
            this.rv = this.rv.method_1019(new class_243(((double) class_2350VarHd.method_10163().method_10263()) * 0.5d, ((double) class_2350VarHd.method_10163().method_10264()) * 0.5d, ((double) class_2350VarHd.method_10163().method_10260()) * 0.5d));
        }
        event.g(this.rv, this.er.P(), this.et.P());
    }

    public static class_241 gJ(class_243 posFrom, class_243 posTo) {
        return gK(posTo.method_1020(posFrom));
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.rw = null;
        this.rx = 0;
        this.ry = 0;
        if (bG() || !this.rt || this.rp.u()) {
            return;
        }
        a.a.a.a.b.d.a.ad(0.0d);
        a.a.a.a.b.d.a.ah(0.0d);
    }

    private static class_241 gK(class_243 vec) {
        double dHypot = Math.hypot(vec.field_1352, vec.field_1350);
        return new class_241((float) gL(Math.toDegrees(Math.atan2(vec.field_1350, vec.field_1352)) - 90.0d), (float) gL(Math.toDegrees(-Math.atan2(vec.field_1351, dHypot))));
    }

    public static void oI(class_4587 matrixStack, Color color, double circleSize, class_243 pos, int segments) {
        class_243 class_243VarMethod_19326 = Bh.method_31975().field_4344.method_19326();
        RenderSystem.disableDepthTest();
        Matrix4f matrix4fMethod_23761 = matrixStack.method_23760().method_23761();
        RenderSystem.setShader(class_757::method_34540);
        float alpha = color.getAlpha() / 255.0f;
        float red = color.getRed() / 255.0f;
        float green = color.getGreen() / 255.0f;
        float blue = color.getBlue() / 255.0f;
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        double d = 0.0d;
        while (true) {
            double d2 = d;
            if (d2 >= 360.0d) {
                class_286.method_43433(class_287VarMethod_60827.method_60800());
                RenderSystem.enableDepthTest();
                return;
            } else {
                class_243 class_243VarMethod_1031 = new class_243(pos.field_1352 + (Math.sin(Math.toRadians(d2)) * circleSize), pos.field_1351, pos.field_1350 + (Math.cos(Math.toRadians(d2)) * circleSize)).method_1031(-class_243VarMethod_19326.field_1352, -class_243VarMethod_19326.field_1351, -class_243VarMethod_19326.field_1350);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) class_243VarMethod_1031.field_1352, (float) class_243VarMethod_1031.field_1351, (float) class_243VarMethod_1031.field_1350).method_22915(red, green, blue, alpha);
                d = d2 + (360.0d / ((double) segments));
            }
        }
    }

    @a.a.a.a.a.b.b(c = -999)
    public void oJ(C0020q e) {
        if (this.rp.u()) {
            if (!a.a.a.b.a.a.i.Q.Vv.IN()) {
                bm((String) oK((char) 954925070));
                bl();
            } else {
                if (Bh.field_1724.method_3144() || C0061b.ac.bb()) {
                    return;
                }
                Bh.field_1724.field_3913.field_3907 = 0.0f;
                Bh.field_1724.field_3913.field_3905 = 1.0f;
            }
        }
    }

    private static native Object oK(char c);
}
