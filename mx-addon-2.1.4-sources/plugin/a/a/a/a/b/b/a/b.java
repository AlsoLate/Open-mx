package a.a.a.a.b.b.a;

import a.a.a.b.a.a.i.C0173n;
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

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/a/b.class */
public class b {
    private Uniform1f d;
    private Uniform4f i;
    private Uniform4f k;
    private Uniform1f e;
    private Uniform1f g;
    public static final ManagedCoreShader l = null;
    private Uniform4f j;
    private Uniform1f f;
    private Uniform4f h;
    private Uniform2f b;
    private Uniform1f c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uniform2f f39a;
    public static boolean $skidonion$71710990;

    public void b() {
        ManagedCoreShader managedCoreShader = l;
        Objects.requireNonNull(managedCoreShader);
        RenderSystem.setShader(managedCoreShader::getProgram);
    }

    public void c() {
        this.f39a = l.findUniform2f((String) d((char) (-52756480)));
        this.b = l.findUniform2f((String) d((char) 1837498369));
        this.c = l.findUniform1f((String) d((char) 1557200898));
        this.d = l.findUniform1f((String) d((char) (-453050365)));
        this.e = l.findUniform1f((String) d((char) 1730281476));
        this.h = l.findUniform4f((String) d((char) 1108213765));
        this.i = l.findUniform4f((String) d((char) (-1557135354)));
        this.j = l.findUniform4f((String) d((char) 919732231));
        this.k = l.findUniform4f((String) d((char) (-1583022072)));
        this.f = l.findUniform1f((String) d((char) 727646217));
        this.g = l.findUniform1f((String) d((char) (-1382219766)));
    }

    public void a(float x, float y, float width, float height, float r, float externalAlpha, float internalAlpha) {
        float fMethod_4495 = (float) a.a.a.a.b.a.Bh.method_22683().method_4495();
        this.c.set(r * fMethod_4495);
        this.b.set(x * fMethod_4495, (((-y) * fMethod_4495) + (a.a.a.a.b.a.Bh.method_22683().method_4502() * fMethod_4495)) - (height * fMethod_4495));
        this.f39a.set(width * fMethod_4495, height * fMethod_4495);
        Color colorLV = H.MH.lV(270.0d);
        Color colorLV2 = H.MH.lV(0.0d);
        Color colorLV3 = H.MH.lV(180.0d);
        Color colorLV4 = H.MH.lV(90.0d);
        this.h.set(colorLV.getRed() / 255.0f, colorLV.getGreen() / 255.0f, colorLV.getBlue() / 255.0f, externalAlpha);
        this.i.set(colorLV2.getRed() / 255.0f, colorLV2.getGreen() / 255.0f, colorLV2.getBlue() / 255.0f, externalAlpha);
        this.j.set(colorLV3.getRed() / 255.0f, colorLV3.getGreen() / 255.0f, colorLV3.getBlue() / 255.0f, externalAlpha);
        this.k.set(colorLV4.getRed() / 255.0f, colorLV4.getGreen() / 255.0f, colorLV4.getBlue() / 255.0f, externalAlpha);
        this.d.set(C0173n.rD.rI.P());
        this.f.set(C0173n.rD.rJ.P());
        this.g.set(C0173n.rD.rK.P());
        this.e.set(internalAlpha);
    }

    public b() {
        c();
    }

    static {
        ___.___(124, b.class);
        ____.___124_40(b.class);
    }

    private static native Object d(char c);
}
