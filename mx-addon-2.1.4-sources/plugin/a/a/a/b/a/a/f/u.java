package a.a.a.b.a.a.f;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import org.bytedeco.ffmpeg.global.avcodec;
import org.joml.Matrix4f;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/u.class */
public class u extends a.a.a.b.a.b {
    private final Map GC;
    private final a.a.a.b.a.b.b.f sa;
    private final a.a.a.b.a.b.b.d lw;
    private final a.a.a.b.a.b.b.f lF;
    private final Map GE;
    public static u Gx;
    private final Set GD;
    private final a.a.a.b.a.b.b.f ew;
    private static final class_3414 Gy = null;
    private final a.a.a.b.a.b.b.f lh;
    private final a.a.a.b.a.b.b.f GB;
    private static final class_2960 Gz = null;
    private final a.a.a.b.a.b.b.f GA;
    public static boolean $skidonion$945046398;

    @Override // a.a.a.b.a.b
    public void am() {
        if (bG()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        double dO = this.ew.O();
        double d = dO * dO;
        for (class_1657 class_1657Var : Bh.field_1687.method_18456()) {
            if (class_1657Var != Bh.field_1724 && class_1657Var.method_5805() && (Addon.p == null || !Addon.p.au(class_1657Var))) {
                if (Bh.field_1724.method_5858(class_1657Var) <= d) {
                    if (yh(class_1657Var)) {
                        if (!this.GE.containsKey(class_1657Var.method_5667())) {
                            this.GE.put(class_1657Var.method_5667(), Long.valueOf(jCurrentTimeMillis));
                        }
                        if (!this.GD.contains(class_1657Var.method_5667()) && jCurrentTimeMillis - ((Long) this.GE.get(class_1657Var.method_5667())).longValue() >= ((long) this.GB.O())) {
                            this.GD.add(class_1657Var.method_5667());
                            this.GC.put(class_1657Var.method_5667(), Long.valueOf(jCurrentTimeMillis));
                            if (this.lw.u()) {
                                a.a.a.a.b.d.d.c(Gy, 1.0f, 1.0f);
                            }
                        }
                    } else {
                        this.GE.remove(class_1657Var.method_5667());
                        this.GD.remove(class_1657Var.method_5667());
                        this.GC.remove(class_1657Var.method_5667());
                    }
                }
            }
        }
        Iterator it = this.GC.entrySet().iterator();
        while (it.hasNext()) {
            if (jCurrentTimeMillis - ((Long) ((Map.Entry) it.next()).getValue()).longValue() > ((long) this.GA.O())) {
                it.remove();
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.GC.clear();
        this.GD.clear();
        this.GE.clear();
    }

    private void yi(double x, double y, double z, float a2, long ageMs) {
        try {
            class_243 class_243VarMethod_19326 = Bh.field_1773.method_19418().method_19326();
            float fMethod_19330 = Bh.field_1773.method_19418().method_19330();
            float fMethod_19329 = Bh.field_1773.method_19418().method_19329();
            class_4587 class_4587Var = new class_4587();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(fMethod_19329));
            class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(fMethod_19330 + 180.0f));
            class_4587Var.method_22904(x - class_243VarMethod_19326.field_1352, y - class_243VarMethod_19326.field_1351, z - class_243VarMethod_19326.field_1350);
            class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(-fMethod_19330));
            class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(fMethod_19329));
            double dO = 0.0245d * this.lh.O();
            class_4587Var.method_22905((float) dO, (float) dO, (float) dO);
            float fMin = a2 * (1.0f - Math.min(1.0f, ageMs / ((float) this.GA.O())));
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, fMin);
            RenderSystem.setShaderTexture(0, Gz);
            ou(class_4587Var, -32.0f, -32.0f, 64.0f, 64.0f);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        } catch (Throwable th) {
        }
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (bG() || this.GC.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (class_1657 class_1657Var : Bh.field_1687.method_18456()) {
            Long l = (Long) this.GC.get(class_1657Var.method_5667());
            if (l != null && jCurrentTimeMillis - l.longValue() <= ((long) this.GA.O())) {
                yi(class_1657Var.method_23317(), class_1657Var.method_23318() + this.sa.O(), class_1657Var.method_23321(), (float) this.lF.O(), jCurrentTimeMillis - l.longValue());
            }
        }
    }

    private boolean yh(class_1297 entity) {
        class_238 class_238VarMethod_1014 = entity.method_5829().method_1014(-0.01d);
        int iFloor = (int) Math.floor(class_238VarMethod_1014.field_1323);
        int iFloor2 = (int) Math.floor(class_238VarMethod_1014.field_1322);
        int iFloor3 = (int) Math.floor(class_238VarMethod_1014.field_1321);
        int iFloor4 = (int) Math.floor(class_238VarMethod_1014.field_1320);
        int iFloor5 = (int) Math.floor(class_238VarMethod_1014.field_1325);
        int iFloor6 = (int) Math.floor(class_238VarMethod_1014.field_1324);
        for (int i = iFloor; i <= iFloor4; i++) {
            for (int i2 = iFloor2; i2 <= iFloor5; i2++) {
                for (int i3 = iFloor3; i3 <= iFloor6; i3++) {
                    if (Bh.field_1687.method_8320(new class_2338(i, i2, i3)).method_27852(class_2246.field_9987)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void ou(class_4587 ms, float f, float f2, float f3, float f4) {
        RenderSystem.setShader(class_757::method_34542);
        Matrix4f matrix4fMethod_23761 = ms.method_23760().method_23761();
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2 + f4, 0.0f).method_22913(0.0f, 0.0f);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + f3, f2 + f4, 0.0f).method_22913(1.0f, 0.0f);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + f3, f2, 0.0f).method_22913(1.0f, 1.0f);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_22913(0.0f, 1.0f);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_QOI, u.class);
        ____.___259_60(u.class);
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.GC.clear();
        this.GD.clear();
        this.GE.clear();
    }

    public u() {
        super((String) yj((char) 297664515), (String) yj((char) 382271492), a.a.a.b.a.h.eH);
        this.ew = bz(new a.a.a.b.a.b.b.f((String) yj((char) 1783758853), 10.0d, 1.0d, 32.0d, 1.0d).l((String) yj((char) (-1570439162))));
        this.lF = bz(new a.a.a.b.a.b.b.f((String) yj((char) 523567111), 1.0d, 0.1d, 1.0d, 0.05d).l((String) yj((char) (-232652792))));
        this.lh = bz(new a.a.a.b.a.b.b.f((String) yj((char) (-1536950263)), 2.0d, 0.3d, 3.0d, 0.1d).l((String) yj((char) (-1862533110))));
        this.sa = bz(new a.a.a.b.a.b.b.f((String) yj((char) 1238695947), 1.2d, 0.0d, 3.0d, 0.1d).l((String) yj((char) 1009975308)));
        this.GA = bz(new a.a.a.b.a.b.b.f((String) yj((char) 892665869), 1000.0d, 200.0d, 3000.0d, 100.0d).l((String) yj((char) (-342491122))));
        this.GB = bz(new a.a.a.b.a.b.b.f((String) yj((char) (-1811087345)), 100.0d, 0.0d, 5000.0d, 100.0d).l((String) yj((char) (-1020264432))));
        this.lw = bA(new a.a.a.b.a.b.b.d((String) yj((char) 354222097), true).l((String) yj((char) 460324882)));
        this.GC = new HashMap();
        this.GD = new HashSet();
        this.GE = new HashMap();
        aU((String) yj((char) (-1950679021)));
        Gx = this;
    }

    private static native Object yj(char c);
}
