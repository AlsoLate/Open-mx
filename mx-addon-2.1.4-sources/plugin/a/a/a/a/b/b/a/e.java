package a.a.a.a.b.b.a;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.uniform.SamplerUniform;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform2f;
import org.ladysnake.satin.api.managed.uniform.Uniform4f;
import org.lwjgl.opengl.GL30;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/a/e.class */
public class e {
    private class_276 i;
    public static final ManagedCoreShader j = null;
    private SamplerUniform h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uniform2f f41a;
    private Uniform4f g;
    private Uniform2f b;
    private Uniform1f c;
    private Uniform2f d;
    private Uniform1f f;
    private Uniform1f e;
    public static boolean $skidonion$1937531665;

    static {
        ___.___(339, e.class);
        ____.___339_00(e.class);
    }

    public void b() {
        class_276 class_276VarMethod_1522 = class_310.method_1551().method_1522();
        this.i.method_1235(false);
        GL30.glBindFramebuffer(36008, class_276VarMethod_1522.field_1476);
        GL30.glBlitFramebuffer(0, 0, class_276VarMethod_1522.field_1482, class_276VarMethod_1522.field_1481, 0, 0, class_276VarMethod_1522.field_1482, class_276VarMethod_1522.field_1481, 16384, 9729);
        class_276VarMethod_1522.method_1235(false);
        if (this.i != null && (this.i.field_1482 != a.a.a.a.b.a.Bh.method_22683().method_4489() || this.i.field_1481 != a.a.a.a.b.a.Bh.method_22683().method_4506())) {
            this.i.method_1234(a.a.a.a.b.a.Bh.method_22683().method_4489(), a.a.a.a.b.a.Bh.method_22683().method_4506(), class_310.field_1703);
        }
        this.d.set(class_276VarMethod_1522.field_1482, class_276VarMethod_1522.field_1481);
        this.h.set(this.i.method_30277());
        ManagedCoreShader managedCoreShader = j;
        Objects.requireNonNull(managedCoreShader);
        RenderSystem.setShader(managedCoreShader::getProgram);
    }

    protected void c() {
        this.d = j.findUniform2f((String) e((char) 466681858));
        this.e = j.findUniform1f((String) e((char) 579141635));
        this.f = j.findUniform1f((String) e((char) 1224212484));
        this.g = j.findUniform4f((String) e((char) (-2072772603)));
        this.f41a = j.findUniform2f((String) e((char) (-710279162)));
        this.b = j.findUniform2f((String) e((char) 1911947271));
        this.c = j.findUniform1f((String) e((char) (-1760362488)));
        this.h = j.findSampler((String) e((char) 1827930121));
        a.a.a.a.b.b.d.f42a.register((client, window) -> {
            if (this.i != null) {
                this.i.method_1234(window.method_4489(), window.method_4506(), class_310.field_1703);
            }
        });
    }

    public void a(float x, float y, float width, float height, float r, Color c1, float blurStrenth, float blurOpacity) {
        if (this.i == null) {
            this.i = new class_6367(a.a.a.a.b.a.Bh.method_22683().method_4486(), a.a.a.a.b.a.Bh.method_22683().method_4502(), false, class_310.field_1703);
        }
        float fMethod_4495 = (float) a.a.a.a.b.a.Bh.method_22683().method_4495();
        this.c.set(r * fMethod_4495);
        this.b.set(x * fMethod_4495, (((-y) * fMethod_4495) + (a.a.a.a.b.a.Bh.method_22683().method_4502() * fMethod_4495)) - (height * fMethod_4495));
        this.f41a.set(width * fMethod_4495, height * fMethod_4495);
        this.e.set(blurOpacity);
        this.f.set(blurStrenth);
        this.g.set(c1.getRed() / 255.0f, c1.getGreen() / 255.0f, c1.getBlue() / 255.0f, 1.0f);
        this.h.set(this.i.method_30277());
    }

    public e() {
        c();
    }

    private static native Object e(char c);
}
