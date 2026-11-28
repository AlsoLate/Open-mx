package a.a.a.b.a.a.b;

import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.a.C0025v;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/m.class */
public class C0053m extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.f aY;
    private final a.a.a.b.a.b.b.f pr;
    private final a.a.a.b.a.b.b.d qQ;
    private final List qR;
    private final a.a.a.b.a.b.b.d qJ;
    private final a.a.a.b.a.b.b.f qL;
    private final a.a.a.b.a.b.b.f qK;
    private final a.a.a.b.a.b.b.f qN;
    private static final class_2960 qG = null;
    private final a.a.a.b.a.b.b.f qP;
    private static final class_2960 qH = null;
    private final a.a.a.b.a.b.b.d qM;
    private final a.a.a.b.a.b.b.d qI;
    private final a.a.a.b.a.b.b.i j;
    private final a.a.a.b.a.b.b.f qO;
    public static boolean $skidonion$24926353;

    private native void ou(class_4587 matrices, float x, float y, float width, float height);

    @a.a.a.a.a.b.b
    public void G(C0025v event) {
        if (Bh.field_1687 == null || this.j.al() != EnumC0050j.dJ) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.qR.removeIf(effect -> {
            return ((double) (jCurrentTimeMillis - effect.d)) > this.qP.O() * 1000.0d;
        });
    }

    private static /* synthetic */ void ow() {
        try {
            Bh.method_1531().method_4619(qG);
            Bh.method_1531().method_4619(qH);
        } catch (Throwable th) {
        }
    }

    private native void os(class_1657 player, int layers);

    @Override // a.a.a.b.a.b
    public void v() {
        oq();
    }

    static {
        ___.___(142, C0053m.class);
        ____.___142_150(C0053m.class);
    }

    @a.a.a.a.a.b.b
    public void fH(a.a.a.a.a.a.M event) {
        class_1657 class_1657VarB = event.b();
        if (bG() || class_1657VarB == null) {
            return;
        }
        if (this.j.al() == EnumC0050j.dI) {
            os(class_1657VarB, Math.max(1, (int) Math.round(this.pr.O())));
            return;
        }
        if (this.j.al() == EnumC0050j.dJ) {
            double dMethod_23317 = class_1657VarB.method_23317();
            double dMethod_23318 = class_1657VarB.method_23318();
            double dMethod_23321 = class_1657VarB.method_23321();
            boolean z = false;
            for (C0051k c0051k : this.qR) {
                if (Math.abs(c0051k.f77a - dMethod_23317) < 0.5d && Math.abs(c0051k.b - dMethod_23318) < 0.5d && Math.abs(c0051k.c - dMethod_23321) < 0.5d) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return;
            }
            this.qR.add(new C0051k(dMethod_23317, dMethod_23318 + 1.0d, dMethod_23321, System.currentTimeMillis()));
        }
    }

    @a.a.a.a.a.b.b
    public void or(C0010g event) {
        class_4587 class_4587Var;
        if (Bh.field_1687 == null || this.j.al() != EnumC0050j.dJ || (class_4587Var = event.b) == null || this.qR.isEmpty()) {
            return;
        }
        RenderSystem.setShader(class_757::method_34542);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (C0051k c0051k : this.qR) {
                if (!this.qQ.u() || (jCurrentTimeMillis / 200) % 2 == 0) {
                    ot(class_4587Var, c0051k.f77a, c0051k.b, c0051k.c, 1.0f);
                }
            }
        } finally {
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private native void ot(class_4587 matrixStack, double x, double y, double z, float alpha);

    private native void oq();

    public C0053m() {
        super((String) ox((char) (-1700528125)), a.a.a.b.a.h.eG);
        this.qR = new ArrayList();
        this.j = bB(new a.a.a.b.a.b.b.i((String) ox((char) 718405636), EnumC0050j.dI));
        this.qI = bA(new a.a.a.b.a.b.b.d((String) ox((char) 179896325), true, () -> {
            return this.j.al() == EnumC0050j.dI;
        }));
        this.qJ = bA(new a.a.a.b.a.b.b.d((String) ox((char) (-1235025914)), true, () -> {
            return this.j.al() == EnumC0050j.dI;
        }).B());
        this.qK = bz(new a.a.a.b.a.b.b.f((String) ox((char) (-60620793)), 1.0d, 0.0d, 2.0d, 0.1d, () -> {
            return this.j.al() == EnumC0050j.dI && this.qJ.y();
        }));
        this.qL = bz(new a.a.a.b.a.b.b.f((String) ox((char) 273940488), 1.0d, 0.0d, 2.0d, 0.1d, () -> {
            return this.j.al() == EnumC0050j.dI && this.qJ.y();
        }));
        this.qM = bA(new a.a.a.b.a.b.b.d((String) ox((char) (-1484521463)), false, () -> {
            return this.j.al() == EnumC0050j.dI;
        }).B());
        this.qN = bz(new a.a.a.b.a.b.b.f((String) ox((char) (-376373238)), 1.0d, 0.0d, 2.0d, 0.1d, () -> {
            return this.j.al() == EnumC0050j.dI && this.qM.y();
        }));
        this.qO = bz(new a.a.a.b.a.b.b.f((String) ox((char) (-259653621)), 1.0d, 0.0d, 2.0d, 0.1d, () -> {
            return this.j.al() == EnumC0050j.dI && this.qM.y();
        }));
        this.pr = bz(new a.a.a.b.a.b.b.f((String) ox((char) 1844314124), 1.0d, 1.0d, 10.0d, 1.0d, () -> {
            return this.j.al() == EnumC0050j.dI;
        }));
        this.qP = bz(new a.a.a.b.a.b.b.f((String) ox((char) 1777598477), 3.0d, 1.0d, 10.0d, 0.1d, () -> {
            return this.j.al() == EnumC0050j.dJ;
        }));
        this.aY = bz(new a.a.a.b.a.b.b.f((String) ox((char) (-1439563762)), 1.0d, 0.1d, 3.0d, 0.1d, () -> {
            return this.j.al() == EnumC0050j.dJ;
        }));
        this.qQ = bA(new a.a.a.b.a.b.b.d((String) ox((char) 894763023), true, () -> {
            return this.j.al() == EnumC0050j.dJ;
        }));
        aU((String) ox((char) 595591184));
    }

    private static native Object ox(char c);
}
