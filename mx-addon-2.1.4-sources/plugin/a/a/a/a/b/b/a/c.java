package a.a.a.a.b.b.a;

import a.a.a.b.a.a.i.H;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform2f;
import org.ladysnake.satin.api.managed.uniform.Uniform4f;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/a/c.class */
public class c {
    public static final ManagedCoreShader h = null;
    private Uniform4f d;
    private Uniform4f e;
    private Uniform4f g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uniform2f f40a;
    private Uniform2f b;
    private Uniform1f c;
    private Uniform4f f;
    public static boolean $skidonion$1594928634;

    static {
        ___.___(175, c.class);
        ____.___175_00(c.class);
    }

    public void b(float x, float y, float width, float height, float r, float alpha, Color c1, Color c2, Color c3, Color c4) {
        int iIntValue = ((Integer) a.a.a.a.b.a.Bh.field_1690.method_42474().method_41753()).intValue();
        this.c.set(r * iIntValue);
        this.b.set(x * iIntValue, (((-y) * iIntValue) + (a.a.a.a.b.a.Bh.method_22683().method_4502() * iIntValue)) - (height * iIntValue));
        this.f40a.set(width * iIntValue, height * iIntValue);
        this.d.set(c1.getRed() / 255.0f, c1.getGreen() / 255.0f, c1.getBlue() / 255.0f, alpha);
        this.e.set(c2.getRed() / 255.0f, c2.getGreen() / 255.0f, c2.getBlue() / 255.0f, alpha);
        this.f.set(c3.getRed() / 255.0f, c3.getGreen() / 255.0f, c3.getBlue() / 255.0f, alpha);
        this.g.set(c4.getRed() / 255.0f, c4.getGreen() / 255.0f, c4.getBlue() / 255.0f, alpha);
    }

    public void c() {
        ManagedCoreShader managedCoreShader = h;
        Objects.requireNonNull(managedCoreShader);
        RenderSystem.setShader(managedCoreShader::getProgram);
    }

    public void a(float x, float y, float width, float height, float r, float alpha) {
        float fMethod_4495 = (float) a.a.a.a.b.a.Bh.method_22683().method_4495();
        this.c.set(r * fMethod_4495);
        this.b.set(x * fMethod_4495, (((-y) * fMethod_4495) + (a.a.a.a.b.a.Bh.method_22683().method_4502() * fMethod_4495)) - (height * fMethod_4495));
        this.f40a.set(width * fMethod_4495, height * fMethod_4495);
        Color colorLV = H.MH.lV(270.0d);
        Color colorLV2 = H.MH.lV(0.0d);
        Color colorLV3 = H.MH.lV(180.0d);
        Color colorLV4 = H.MH.lV(90.0d);
        this.d.set(colorLV.getRed() / 255.0f, colorLV.getGreen() / 255.0f, colorLV.getBlue() / 255.0f, alpha);
        this.e.set(colorLV2.getRed() / 255.0f, colorLV2.getGreen() / 255.0f, colorLV2.getBlue() / 255.0f, alpha);
        this.f.set(colorLV3.getRed() / 255.0f, colorLV3.getGreen() / 255.0f, colorLV3.getBlue() / 255.0f, alpha);
        this.g.set(colorLV4.getRed() / 255.0f, colorLV4.getGreen() / 255.0f, colorLV4.getBlue() / 255.0f, alpha);
    }

    protected void d() {
        this.f40a = h.findUniform2f((String) e((char) (-267190270)));
        this.b = h.findUniform2f((String) e((char) 1294270467));
        this.c = h.findUniform1f((String) e((char) (-1179582460)));
        this.d = h.findUniform4f((String) e((char) 370802693));
        this.e = h.findUniform4f((String) e((char) (-1149042682)));
        this.f = h.findUniform4f((String) e((char) (-431292409)));
        this.g = h.findUniform4f((String) e((char) (-350027768)));
    }

    public c() {
        d();
    }

    private static native Object e(char c);
}
