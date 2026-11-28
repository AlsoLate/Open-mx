package a.a.a.a.b.b.a;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryStack;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/a/f.class */
final class f implements AutoCloseable {
    private final int aG;
    private final boolean aF;
    private final int aH;
    private final int am = GL11.glGetInteger(36010);
    private final int an = GL11.glGetInteger(36006);
    private final int ao = GL11.glGetInteger(35725);
    private final int ap = GL11.glGetInteger(34016);
    private final int r = GL11.glGetInteger(34229);
    private final int aq = GL11.glGetInteger(34964);
    private final int ar = GL11.glGetInteger(35055);
    private final int[] as = new int[4];
    private final int[] at = new int[4];
    private final int[] au = new int[2];
    private final boolean av = GL30.glIsEnabledi(3042, 0);
    private final boolean aw = GL11.glIsEnabled(2929);
    private final boolean ax = GL11.glIsEnabled(2960);
    private final boolean ay = GL11.glIsEnabled(2884);
    private final boolean az = GL11.glIsEnabled(3089);
    private final boolean aA = GL11.glIsEnabled(3058);
    private final boolean aB = GL11.glIsEnabled(36281);
    private final boolean aC = GL11.glIsEnabled(35977);
    private final boolean aD = GL11.glGetBoolean(2930);
    private final boolean[] aE = new boolean[4];

    @Override // java.lang.AutoCloseable
    public void close() {
        GL30.glBindFramebuffer(36008, this.am);
        GL30.glBindFramebuffer(36009, this.an);
        GL11.glViewport(this.as[0], this.as[1], this.as[2], this.as[3]);
        GL11.glScissor(this.at[0], this.at[1], this.at[2], this.at[3]);
        GL20.glUseProgram(this.ao);
        GL30.glBindVertexArray(this.r);
        GL15.glBindBuffer(34962, this.aq);
        GL15.glBindBuffer(35052, this.ar);
        GL13.glActiveTexture(33984);
        GL11.glBindTexture(3553, this.aG);
        if (this.aF) {
            GL33.glBindSampler(0, this.aH);
        }
        GL13.glActiveTexture(this.ap);
        GL11.glDepthMask(this.aD);
        GL30.glColorMaski(0, this.aE[0], this.aE[1], this.aE[2], this.aE[3]);
        if (this.au[1] == 0 || this.au[0] == this.au[1]) {
            GL11.glPolygonMode(1032, this.au[0]);
        } else {
            GL11.glPolygonMode(1028, this.au[0]);
            GL11.glPolygonMode(1029, this.au[1]);
        }
        if (this.av) {
            GL30.glEnablei(3042, 0);
        } else {
            GL30.glDisablei(3042, 0);
        }
        ao(2929, this.aw);
        ao(2960, this.ax);
        ao(2884, this.ay);
        ao(3089, this.az);
        ao(3058, this.aA);
        ao(36281, this.aB);
        ao(35977, this.aC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    f() {
        this.aF = GL.getCapabilities().OpenGL33 || GL.getCapabilities().GL_ARB_sampler_objects;
        GL11.glGetIntegerv(2978, this.as);
        GL11.glGetIntegerv(3088, this.at);
        GL11.glGetIntegerv(2880, this.au);
        MemoryStack memoryStackStackPush = MemoryStack.stackPush();
        try {
            ByteBuffer byteBufferMalloc = memoryStackStackPush.malloc(4);
            GL30.glGetBooleani_v(3107, 0, byteBufferMalloc);
            for (int i = 0; i < this.aE.length; i++) {
                this.aE[i] = byteBufferMalloc.get(i) != 0;
            }
            if (memoryStackStackPush != null) {
                memoryStackStackPush.close();
            }
            GL13.glActiveTexture(33984);
            try {
                this.aG = GL11.glGetInteger(32873);
                this.aH = this.aF ? GL30.glGetIntegeri(35097, 0) : 0;
            } finally {
                GL13.glActiveTexture(this.ap);
            }
        } catch (Throwable th) {
            if (memoryStackStackPush != null) {
                try {
                    memoryStackStackPush.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static {
        ___.___(438, f.class);
        ____.___438_20(f.class);
    }

    private static void ao(int capability, boolean enabled) {
        if (enabled) {
            GL11.glEnable(capability);
        } else {
            GL11.glDisable(capability);
        }
    }
}
