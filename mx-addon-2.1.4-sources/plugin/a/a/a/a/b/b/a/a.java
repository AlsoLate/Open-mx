package a.a.a.a.b.b.a;

import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5944;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.ShaderEffectManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.slf4j.Logger;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/a/a.class */
public final class a implements AutoCloseable {
    private boolean C;
    private boolean z;
    private class_5944 D;
    private int u;
    private int r;
    private int E;
    private boolean A;
    private int s;
    private int F;
    private static final Logger m = null;
    private int w;
    private int t;
    private boolean y;
    private int x;
    private boolean B;
    private static final float n = 0.0f;
    private int v;
    public static boolean $skidonion$2087901376;
    private final int[] p = new int[2];
    private final int[] q = new int[2];
    private final ManagedCoreShader o = ShaderEffectManager.getInstance().manageCoreShader(class_2960.method_60655((String) H((char) 1231945731), (String) H((char) (-421855228))), class_290.field_1592, shader -> {
        this.D = null;
        this.y = false;
        this.C = false;
    });

    public void v(float blurStrength) {
        RenderSystem.assertOnRenderThread();
        if (this.B) {
            throw new IllegalStateException((String) H((char) (-2006646784)));
        }
        int i = this.x;
        this.x = i + 1;
        if (i != 0) {
            return;
        }
        if (this.z && this.A) {
            return;
        }
        this.A = true;
        this.y = false;
        class_276 class_276VarMethod_1522 = class_310.method_1551().method_1522();
        if (class_276VarMethod_1522 == null || class_276VarMethod_1522.field_1476 < 0 || class_276VarMethod_1522.field_1482 <= 0 || class_276VarMethod_1522.field_1481 <= 0) {
            return;
        }
        if (this.v != class_276VarMethod_1522.field_1482 || this.w != class_276VarMethod_1522.field_1481) {
            this.C = false;
        }
        this.v = class_276VarMethod_1522.field_1482;
        this.w = class_276VarMethod_1522.field_1481;
        class_5944 program = this.o.getProgram();
        if (program == null || this.C) {
            return;
        }
        try {
            f fVar = new f();
            try {
                GL13.glActiveTexture(33984);
                if (fVar.aF) {
                    GL33.glBindSampler(0, 0);
                }
                GL15.glBindBuffer(35052, 0);
                C((this.v + 1) / 2, (this.w + 1) / 2);
                D();
                B(program);
                GL11.glDisable(3089);
                GL30.glDisablei(3042, 0);
                GL11.glDisable(2929);
                GL11.glDisable(2960);
                GL11.glDisable(2884);
                GL11.glDisable(3058);
                GL11.glDisable(36281);
                GL11.glDisable(35977);
                GL11.glDepthMask(false);
                GL30.glColorMaski(0, true, true, true, true);
                GL11.glPolygonMode(1032, 6914);
                GL30.glBindFramebuffer(36008, class_276VarMethod_1522.field_1476);
                GL30.glBindFramebuffer(36009, this.q[0]);
                GL30.glBlitFramebuffer(0, 0, this.v, this.w, 0, 0, this.t, this.u, 16384, 9729);
                GL11.glViewport(0, 0, this.t, this.u);
                GL20.glUseProgram(program.method_1270());
                GL20.glUniform1i(this.E, 0);
                GL30.glBindVertexArray(this.r);
                float fMax = (Float.isFinite(blurStrength) ? Math.max(0.0f, Math.min(32.0f, blurStrength)) : 0.0f) / 8.0f;
                E(this.p[0], this.q[1], fMax / this.t, 0.0f);
                E(this.p[1], this.q[0], 0.0f, fMax / this.u);
                this.y = true;
                fVar.close();
            } catch (Throwable th) {
                try {
                    fVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (RuntimeException e) {
            this.y = false;
            this.C = true;
            m.warn((String) H((char) 2075459585), e);
        }
    }

    private void C(int targetWidth, int targetHeight) {
        if (this.t == targetWidth && this.u == targetHeight && this.p[0] != 0) {
            return;
        }
        int iGlGetInteger = GL11.glGetInteger(3379);
        if (targetWidth > iGlGetInteger || targetHeight > iGlGetInteger) {
            throw new IllegalStateException((String) H((char) (-559611902)));
        }
        this.t = 0;
        this.u = 0;
        for (int i = 0; i < this.p.length; i++) {
            if (this.p[i] == 0) {
                this.p[i] = GL11.glGenTextures();
            }
            if (this.q[i] == 0) {
                this.q[i] = GL30.glGenFramebuffers();
            }
            GL11.glBindTexture(3553, this.p[i]);
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            GL11.glTexParameteri(3553, 10242, 33071);
            GL11.glTexParameteri(3553, 10243, 33071);
            GL11.glTexParameteri(3553, 33085, 0);
            GL11.glTexImage2D(3553, 0, 32856, targetWidth, targetHeight, 0, 6408, 5121, (ByteBuffer) null);
            GL30.glBindFramebuffer(36160, this.q[i]);
            GL30.glFramebufferTexture2D(36160, 36064, 3553, this.p[i], 0);
            GL11.glReadBuffer(36064);
            GL11.glDrawBuffer(36064);
            int iGlCheckFramebufferStatus = GL30.glCheckFramebufferStatus(36160);
            if (iGlCheckFramebufferStatus != 36053) {
                throw new IllegalStateException("Incomplete liquid glass framebuffer: 0x" + Integer.toHexString(iGlCheckFramebufferStatus));
            }
        }
        this.t = targetWidth;
        this.u = targetHeight;
    }

    public int y() {
        if (x()) {
            return this.p[0];
        }
        return 0;
    }

    public void u() {
        RenderSystem.assertOnRenderThread();
        if (this.B) {
            return;
        }
        this.x = 0;
        this.z = true;
        this.y = false;
        this.A = false;
    }

    static {
        ___.___(76, a.class);
        ____.___76_40(a.class);
    }

    public int z() {
        return this.v;
    }

    private void B(class_5944 program) {
        if (this.D == program) {
            return;
        }
        int iGlGetUniformLocation = GL20.glGetUniformLocation(program.method_1270(), (String) H((char) (-1193803771)));
        int iGlGetUniformLocation2 = GL20.glGetUniformLocation(program.method_1270(), (String) H((char) 2114256902));
        if (iGlGetUniformLocation < 0 || iGlGetUniformLocation2 < 0) {
            throw new IllegalStateException((String) H((char) 610336775));
        }
        this.E = iGlGetUniformLocation;
        this.F = iGlGetUniformLocation2;
        this.D = program;
    }

    private void D() {
        if (this.r != 0) {
            return;
        }
        this.r = GL30.glGenVertexArrays();
        this.s = GL15.glGenBuffers();
        GL30.glBindVertexArray(this.r);
        GL15.glBindBuffer(34962, this.s);
        GL15.glBufferData(34962, new float[]{-1.0f, -1.0f, 0.0f, 3.0f, -1.0f, 0.0f, -1.0f, 3.0f, 0.0f}, 35044);
        GL20.glEnableVertexAttribArray(0);
        GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
    }

    public boolean x() {
        return !this.B && this.x > 0 && this.y;
    }

    public void w() {
        RenderSystem.assertOnRenderThread();
        if (this.x > 0) {
            int i = this.x - 1;
            this.x = i;
            if (i != 0 || this.z) {
                return;
            }
            this.y = false;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        RenderSystem.assertOnRenderThreadOrInit();
        if (this.B) {
            return;
        }
        this.B = true;
        this.x = 0;
        F();
        ShaderEffectManager.getInstance().dispose(this.o);
    }

    public void F() {
        RenderSystem.assertOnRenderThreadOrInit();
        if (this.x != 0) {
            return;
        }
        this.y = false;
        this.C = false;
        for (int i = 0; i < this.p.length; i++) {
            if (this.q[i] != 0) {
                GL30.glDeleteFramebuffers(this.q[i]);
                this.q[i] = 0;
            }
            if (this.p[i] != 0) {
                RenderSystem.deleteTexture(this.p[i]);
                this.p[i] = 0;
            }
        }
        if (this.r != 0) {
            GL30.glDeleteVertexArrays(this.r);
            this.r = 0;
        }
        if (this.s != 0) {
            GL15.glDeleteBuffers(this.s);
            this.s = 0;
        }
        this.u = 0;
        this.t = 0;
        this.w = 0;
        this.v = 0;
        this.D = null;
    }

    public int A() {
        return this.w;
    }

    private void E(int inputTexture, int outputFramebuffer, float stepX, float stepY) {
        GL30.glBindFramebuffer(36009, outputFramebuffer);
        GL11.glBindTexture(3553, inputTexture);
        GL20.glUniform2f(this.F, stepX, stepY);
        GL11.glDrawArrays(4, 0, 3);
    }

    private static native Object H(char c);
}
