package a.a.a.a.b.b.a;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import org.joml.Matrix4f;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.ShaderEffectManager;
import org.ladysnake.satin.api.managed.uniform.SamplerUniform;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform2f;
import org.ladysnake.satin.api.managed.uniform.Uniform4f;
import org.ladysnake.satin.api.managed.uniform.UniformMat4;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/a/d.class */
public final class d implements AutoCloseable {
    private boolean B;
    public static final float P = 0.0f;
    public static boolean $skidonion$194436361;
    private final long aa = System.nanoTime();
    private final Matrix4f ak = new Matrix4f();
    private boolean al = true;
    private final ManagedCoreShader Q = ShaderEffectManager.getInstance().manageCoreShader(class_2960.method_60655((String) ao((char) (-774438912)), (String) ao((char) (-1981087743))), class_290.field_1592);
    private final UniformMat4 R = this.Q.findUniformMat4((String) ao((char) (-490274814)));
    private final Uniform2f S = this.Q.findUniform2f((String) ao((char) (-297795581)));
    private final Uniform2f T = this.Q.findUniform2f((String) ao((char) (-1638203388)));
    private final Uniform2f U = this.Q.findUniform2f((String) ao((char) 1631780869));
    private final Uniform1f V = this.Q.findUniform1f((String) ao((char) (-1535967226)));
    private final Uniform1f W = this.Q.findUniform1f((String) ao((char) (-1740636153)));
    private final Uniform1f X = this.Q.findUniform1f((String) ao((char) (-1857814520)));
    private final Uniform1f Y = this.Q.findUniform1f((String) ao((char) 382926857));
    private final Uniform1f Z = this.Q.findUniform1f((String) ao((char) (-1507318)));
    private final Uniform1f ab = this.Q.findUniform1f((String) ao((char) (-1726742517)));
    private final Uniform1f ac = this.Q.findUniform1f((String) ao((char) 1298792460));
    private final Uniform1f ad = this.Q.findUniform1f((String) ao((char) (-1886912499)));
    private final Uniform1f ae = this.Q.findUniform1f((String) ao((char) 1519321102));
    private final Uniform4f af = this.Q.findUniform4f((String) ao((char) 1473576975));
    private final Uniform4f ag = this.Q.findUniform4f((String) ao((char) (-1182466032)));
    private final Uniform4f ah = this.Q.findUniform4f((String) ao((char) 159973393));
    private final Uniform4f ai = this.Q.findUniform4f((String) ao((char) (-2077687790)));
    private final SamplerUniform aj = this.Q.findSampler((String) ao((char) 1398865939));

    @Override // java.lang.AutoCloseable
    public void close() {
        RenderSystem.assertOnRenderThreadOrInit();
        if (this.B) {
            return;
        }
        this.B = true;
        ShaderEffectManager.getInstance().dispose(this.Q);
    }

    static {
        ___.___(256, d.class);
        ____.___256_10(d.class);
    }

    private static float am(float value, float fallback) {
        return Float.isFinite(value) ? value : fallback;
    }

    private static float al(float value, float minimum, float maximum) {
        return Math.max(minimum, Math.min(maximum, am(value, minimum)));
    }

    private static void ak(Uniform4f uniform, Color tint, float red, float green, float blue, float amount) {
        float f = 1.0f - amount;
        uniform.set(((tint.getRed() / 255.0f) * f) + (red * amount), ((tint.getGreen() / 255.0f) * f) + (green * amount), ((tint.getBlue() / 255.0f) * f) + (blue * amount), 1.0f);
    }

    public boolean x() {
        return (this.B || this.Q.getProgram() == null) ? false : true;
    }

    public void ah(class_4587 matrices, float x, float y, float width, float height, float radius, float alpha, float blurStrength, float refraction, float borderThickness, float highlightStrength, Color tint, a background) {
        RenderSystem.assertOnRenderThread();
        if (this.B) {
            throw new IllegalStateException((String) ao((char) (-1602945004)));
        }
        Objects.requireNonNull(matrices, (String) ao((char) (-833617899)));
        Objects.requireNonNull(tint, (String) ao((char) (-337379306)));
        this.ak.set(matrices.method_23760().method_23761());
        float fDeterminant = this.ak.determinant();
        this.al = Float.isFinite(fDeterminant) && Math.abs(fDeterminant) > 1.0E-8f && Float.isFinite(x) && Float.isFinite(y) && Float.isFinite(width) && Float.isFinite(height) && width > 0.0f && height > 0.0f;
        if (this.al) {
            this.ak.invert();
        } else {
            this.ak.identity();
        }
        this.R.set(this.ak);
        this.S.set(am(x, 0.0f), am(y, 0.0f));
        float fMax = Math.max(0.001f, am(width, 0.001f));
        float fMax2 = Math.max(0.001f, am(height, 0.001f));
        this.T.set(fMax, fMax2);
        this.V.set(al(radius, 0.0f, Math.min(fMax, fMax2) * 0.5f));
        this.W.set(al(alpha, 0.0f, 1.0f));
        this.X.set(this.al ? 1.0f : 0.0f);
        this.Y.set(al(blurStrength, 0.0f, 32.0f));
        this.Z.set((float) ((((System.nanoTime() - this.aa) * 1.0E-9d) * 0.32d) % 6.283185307179586d));
        this.ab.set(al(refraction, 0.0f, 8.0f));
        this.ac.set(al(borderThickness, 0.0f, 4.0f));
        this.ad.set(al(highlightStrength, 0.0f, 2.0f));
        ak(this.af, tint, 0.9f, 0.95f, 1.0f, 0.18f);
        ak(this.ag, tint, 0.77f, 0.86f, 1.0f, 0.1f);
        ak(this.ah, tint, 0.66f, 0.77f, 0.94f, 0.07f);
        ak(this.ai, tint, 0.92f, 0.84f, 0.98f, 0.12f);
        boolean z = background != null && background.x();
        this.ae.set(z ? 1.0f : 0.0f);
        this.aj.set(z ? background.y() : 0);
        if (z) {
            this.U.set(Math.max(1, background.z()), Math.max(1, background.A()));
        } else {
            class_276 class_276VarMethod_1522 = class_310.method_1551().method_1522();
            this.U.set(class_276VarMethod_1522 == null ? 1.0f : Math.max(1, class_276VarMethod_1522.field_1482), class_276VarMethod_1522 == null ? 1.0f : Math.max(1, class_276VarMethod_1522.field_1481));
        }
    }

    public void aj() {
        RenderSystem.assertOnRenderThread();
        class_5944 program = this.B ? null : this.Q.getProgram();
        if (program == null) {
            throw new IllegalStateException((String) ao((char) (-654376937)));
        }
        RenderSystem.setShader(() -> {
            return program;
        });
    }

    public void ai(float value) {
        RenderSystem.assertOnRenderThread();
        this.X.set(this.al ? al(value, 0.0f, 1.0f) : 0.0f);
    }

    private static native Object ao(char c);
}
