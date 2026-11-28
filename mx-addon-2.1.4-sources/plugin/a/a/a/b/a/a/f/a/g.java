package a.a.a.b.a.a.f.a;

import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.a.P;
import a.a.a.b.a.a.f.E;
import a.a.a.b.a.a.h.EnumC0156w;
import a.a.a.b.a.a.h.aP;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.asm.mixins.oi;
import java.util.Objects;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_291;
import net.minecraft.class_293;
import net.minecraft.class_4587;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform3f;
import skidonion.ZZovm.I;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/a/g.class */
public class g {
    private class_291 q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ManagedCoreShader f95a = null;
    public static boolean $skidonion$455452395;
    private long l = -1;
    private float m = 0.45f;
    private float n = 1.0f;
    private float o = 100.0f;
    private float p = 40.0f;
    private final int r = 24;
    private final int s = 48;
    private final float t = 800.0f;
    private final Uniform3f b = f95a.findUniform3f((String) h((char) 1968046082));
    private final Uniform1f c = f95a.findUniform1f((String) h((char) 628883459));
    private final Uniform3f d = f95a.findUniform3f((String) h((char) 998440964));
    private final Uniform3f e = f95a.findUniform3f((String) h((char) 338427909));
    private final Uniform3f f = f95a.findUniform3f((String) h((char) 1680932870));
    private final Uniform3f g = f95a.findUniform3f((String) h((char) 1266352135));
    private final Uniform1f h = f95a.findUniform1f((String) h((char) (-377946104)));
    private final Uniform1f i = f95a.findUniform1f((String) h((char) 1910308873));
    private final Uniform1f j = f95a.findUniform1f((String) h((char) (-1361510390)));
    private final Uniform1f k = f95a.findUniform1f((String) h((char) 1750859787));

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/a/g$a.class */
    public abstract class a {
        public static boolean iz = true;
        public int iy = -2001882023;
        public long ix = -6093596360232142235L;

        a() {
        }

        public abstract float it(short s, char c, double d, int i);

        public static double iw(boolean z, float f) {
            return 0.060085043226053125d;
        }

        public static String iu(short s, float f, char c, short s2) {
            C0010g.y.gy(oi.aj.ae);
            P.F.bg((char) 44351, EnumC0156w.E.r, 0.3273148f, I.d.cV);
            aP.d.ma(E.at.ih, "We are all one man's sons; we are true men, thy servants are no spies.");
            return a.a.a.b.a.a.c.f.he.kh;
        }

        public static double iv() {
            return 0.2592355462339647d;
        }
    }

    public void c(float v) {
        this.o = v;
    }

    public void b(float v) {
        this.n = v;
    }

    private void f() {
        if (this.q != null) {
            return;
        }
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        for (int i = 0; i < 24; i++) {
            float f = (i / 24.0f) * 1.5707964f;
            float f2 = ((i + 1) / 24.0f) * 1.5707964f;
            for (int i2 = 0; i2 < 48; i2++) {
                float f3 = (i2 / 48.0f) * 6.2831855f;
                float f4 = ((i2 + 1) / 48.0f) * 6.2831855f;
                float f5 = i2 / 48.0f;
                float f6 = (i2 + 1) / 48.0f;
                float f7 = 1.0f - (i / 24.0f);
                float f8 = 1.0f - ((i + 1) / 24.0f);
                Vector3f vector3fG = g(f, f3);
                Vector3f vector3fG2 = g(f, f4);
                Vector3f vector3fG3 = g(f2, f4);
                Vector3f vector3fG4 = g(f2, f3);
                class_287VarMethod_60827.method_22912(vector3fG.x, vector3fG.y, vector3fG.z).method_22913(f5, f7);
                class_287VarMethod_60827.method_22912(vector3fG2.x, vector3fG2.y, vector3fG2.z).method_22913(f6, f7);
                class_287VarMethod_60827.method_22912(vector3fG3.x, vector3fG3.y, vector3fG3.z).method_22913(f6, f8);
                class_287VarMethod_60827.method_22912(vector3fG4.x, vector3fG4.y, vector3fG4.z).method_22913(f5, f8);
            }
        }
        class_9801 class_9801VarMethod_60800 = class_287VarMethod_60827.method_60800();
        this.q = new class_291(class_291.class_8555.field_44793);
        this.q.method_1353();
        this.q.method_1352(class_9801VarMethod_60800);
        class_291.method_1354();
    }

    public void e(class_4587 matrices, Matrix4f projectionMatrix, class_243 cameraPos) {
        if (cameraPos == null) {
            return;
        }
        if (this.l < 0) {
            this.l = System.currentTimeMillis();
        }
        float fCurrentTimeMillis = (System.currentTimeMillis() - this.l) / 1000.0f;
        float fMethod_8532 = (float) ((((a.a.a.a.b.a.Bh.field_1687 != null ? a.a.a.a.b.a.Bh.field_1687.method_8532() : 6000L) % 24000) / 24000.0d) * 3.141592653589793d * 2.0d);
        float fCos = (float) Math.cos(fMethod_8532);
        float fSin = (float) Math.sin(fMethod_8532);
        float fSqrt = (float) Math.sqrt((fCos * fCos) + (fSin * fSin) + (0.3f * 0.3f));
        this.e.set(fCos / fSqrt, fSin / fSqrt, 0.3f / fSqrt);
        this.b.set((float) cameraPos.field_1352, (float) cameraPos.field_1351, (float) cameraPos.field_1350);
        this.c.set(fCurrentTimeMillis);
        this.d.set(1.0f, 0.0f, 0.5f);
        this.f.set(1.0f, 1.0f, 1.0f);
        this.g.set(0.55f, 0.6f, 0.7f);
        this.h.set(this.m);
        this.i.set(this.n);
        this.j.set(this.o);
        this.k.set(this.p);
        f();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        ManagedCoreShader managedCoreShader = f95a;
        Objects.requireNonNull(managedCoreShader);
        RenderSystem.setShader(managedCoreShader::getProgram);
        this.q.method_1353();
        this.q.method_34427(matrices.method_23760().method_23761(), projectionMatrix, f95a.getProgram());
        class_291.method_1354();
        RenderSystem.depthMask(true);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.disableBlend();
    }

    public void d(float v) {
        this.p = v;
    }

    private Vector3f g(float phi, float theta) {
        return new Vector3f(((float) (Math.sin(phi) * Math.cos(theta))) * 800.0f, ((float) Math.cos(phi)) * 800.0f, ((float) (Math.sin(phi) * Math.sin(theta))) * 800.0f);
    }

    static {
        ___.___(440, g.class);
        ____.___440_60(g.class);
    }

    public void a(float v) {
        this.m = v;
    }

    private static native Object h(char c);
}
