package a.a.a.b.a.a.f.a;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/a/c.class */
public class c {
    private static final String O = null;
    private static final int t = 0;
    private static final int s = 0;
    private static final String P = null;
    public static boolean $skidonion$2116008929;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f92a = -1;
    private int b = -1;
    private int c = -1;
    private int d = 0;
    private int e = -1;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private int j = -1;
    private int k = -1;
    private int l = -1;
    private int m = -1;
    private int n = -1;
    private int o = -1;
    private int p = -1;
    private boolean q = false;
    private long r = -1;
    private float u = 0.2f;
    private float v = 0.5f;
    private float w = 0.15f;
    private float x = 0.55f;
    private float y = 0.6f;
    private float z = 0.28f;
    private float A = 0.16f;
    private float B = 0.38f;
    private float C = 1.0f;
    private float D = 0.62f;
    private float E = 0.25f;
    private float F = 0.55f;
    private float G = 0.25f;
    private float H = 0.15f;
    private float I = 1.0f;
    private float J = 0.85f;
    private float K = 0.5f;
    private float L = 1.0f;
    private float M = 0.85f;
    private float N = 0.45f;

    static {
        ___.___(219, c.class);
        ____.___219_00(c.class);
    }

    private Vector3f n(float phi, float theta) {
        return new Vector3f((float) (Math.sin(phi) * Math.cos(theta)), (float) Math.cos(phi), (float) (Math.sin(phi) * Math.sin(theta)));
    }

    public void a(float v) {
        this.u = v;
    }

    private void l() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 32; i++) {
            float f = (i / 32.0f) * 3.1415927f;
            float f2 = ((i + 1) / 32.0f) * 3.1415927f;
            for (int i2 = 0; i2 < 64; i2++) {
                float f3 = (i2 / 64.0f) * 6.2831855f;
                float f4 = ((i2 + 1) / 64.0f) * 6.2831855f;
                Vector3f vector3fN = n(f, f3);
                Vector3f vector3fN2 = n(f, f4);
                Vector3f vector3fN3 = n(f2, f4);
                Vector3f vector3fN4 = n(f2, f3);
                m(arrayList, vector3fN);
                m(arrayList, vector3fN2);
                m(arrayList, vector3fN3);
                m(arrayList, vector3fN);
                m(arrayList, vector3fN3);
                m(arrayList, vector3fN4);
            }
        }
        float[] fArr = new float[arrayList.size()];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            fArr[i3] = ((Float) arrayList.get(i3)).floatValue();
        }
        this.d = fArr.length / 3;
        this.b = GL30.glGenVertexArrays();
        this.c = GL30.glGenBuffers();
        GL30.glBindVertexArray(this.b);
        GL30.glBindBuffer(34962, this.c);
        GL30.glBufferData(34962, fArr, 35044);
        GL20.glEnableVertexAttribArray(0);
        GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
        GL30.glBindVertexArray(0);
    }

    private void k() {
        if (this.q) {
            return;
        }
        try {
            int iO = o(35633, (String) q((char) (-2108620799)));
            int iO2 = o(35632, (String) q((char) (-1148649472)));
            this.f92a = GL20.glCreateProgram();
            GL20.glAttachShader(this.f92a, iO);
            GL20.glAttachShader(this.f92a, iO2);
            GL20.glBindAttribLocation(this.f92a, 0, (String) q((char) (-1115815934)));
            GL20.glLinkProgram(this.f92a);
            if (GL20.glGetProgrami(this.f92a, 35714) == 0) {
                throw new RuntimeException("Shader link error: " + GL20.glGetProgramInfoLog(this.f92a));
            }
            GL20.glDeleteShader(iO);
            GL20.glDeleteShader(iO2);
            this.e = GL20.glGetUniformLocation(this.f92a, (String) q((char) 1357053955));
            this.f = GL20.glGetUniformLocation(this.f92a, (String) q((char) 1418592260));
            this.g = GL20.glGetUniformLocation(this.f92a, (String) q((char) 88604677));
            this.h = GL20.glGetUniformLocation(this.f92a, (String) q((char) (-1628307450)));
            this.i = GL20.glGetUniformLocation(this.f92a, (String) q((char) (-1859715065)));
            this.j = GL20.glGetUniformLocation(this.f92a, (String) q((char) (-588972024)));
            this.k = GL20.glGetUniformLocation(this.f92a, (String) q((char) (-307757047)));
            this.l = GL20.glGetUniformLocation(this.f92a, (String) q((char) (-1460535286)));
            this.m = GL20.glGetUniformLocation(this.f92a, (String) q((char) (-84934645)));
            this.n = GL20.glGetUniformLocation(this.f92a, (String) q((char) (-1455292404)));
            this.o = GL20.glGetUniformLocation(this.f92a, (String) q((char) 1456734221));
            this.p = GL20.glGetUniformLocation(this.f92a, (String) q((char) (-1036124146)));
            l();
            this.r = System.currentTimeMillis();
            this.q = true;
            System.out.println("[SunsetSky] 着色器初始化成功, program=" + this.f92a + ", vertexCount=" + this.d + ", uProjMat=" + this.e + ", uRotMat=" + this.f);
        } catch (Exception e) {
            System.err.println("[SunsetSky] 着色器初始化失败: " + e.getMessage());
            e.printStackTrace();
            this.q = false;
        }
    }

    public void g(float r, float g, float b) {
        this.C = r;
        this.D = g;
        this.E = b;
    }

    public void d(float v) {
        this.x = v;
    }

    public void b(float v) {
        this.v = v;
    }

    public void i(float r, float g, float b) {
        this.I = r;
        this.J = g;
        this.K = b;
    }

    public void p(class_4587 matrices, Matrix4f projectionMatrix) {
        k();
        if (!this.q || this.f92a < 0) {
            return;
        }
        float fCurrentTimeMillis = (System.currentTimeMillis() - this.r) / 1000.0f;
        Matrix4f matrix4f = new Matrix4f();
        if (a.a.a.a.b.a.Bh.field_1773.method_19418() != null) {
            matrix4f.rotation(new Quaternionf(a.a.a.a.b.a.Bh.field_1773.method_19418().method_23767())).invert();
        } else {
            matrix4f.identity();
        }
        float f = this.u * 1.5707964f;
        float f2 = this.v * 6.2831855f;
        float fCos = (float) (Math.cos(f) * Math.sin(f2));
        float fSin = (float) Math.sin(f);
        float fCos2 = (float) (Math.cos(f) * Math.cos(f2));
        float fSqrt = (float) Math.sqrt((fCos * fCos) + (fSin * fSin) + (fCos2 * fCos2));
        if (fSqrt < 0.001f) {
            fSqrt = 1.0f;
        }
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        GL20.glUseProgram(this.f92a);
        if (this.g >= 0) {
            GL20.glUniform1f(this.g, fCurrentTimeMillis);
        }
        if (this.e >= 0) {
            float[] fArr = new float[16];
            projectionMatrix.get(fArr);
            GL20.glUniformMatrix4fv(this.e, false, fArr);
        }
        if (this.f >= 0) {
            float[] fArr2 = new float[16];
            matrix4f.get(fArr2);
            GL20.glUniformMatrix4fv(this.f, false, fArr2);
        }
        if (this.h >= 0) {
            GL20.glUniform3f(this.h, fCos / fSqrt, fSin / fSqrt, fCos2 / fSqrt);
        }
        if (this.i >= 0) {
            GL20.glUniform1f(this.i, this.w);
        }
        if (this.j >= 0) {
            GL20.glUniform1f(this.j, this.x);
        }
        if (this.k >= 0) {
            GL20.glUniform1f(this.k, this.y);
        }
        if (this.l >= 0) {
            GL20.glUniform3f(this.l, this.z, this.A, this.B);
        }
        if (this.m >= 0) {
            GL20.glUniform3f(this.m, this.C, this.D, this.E);
        }
        if (this.n >= 0) {
            GL20.glUniform3f(this.n, this.F, this.G, this.H);
        }
        if (this.o >= 0) {
            GL20.glUniform3f(this.o, this.I, this.J, this.K);
        }
        if (this.p >= 0) {
            GL20.glUniform3f(this.p, this.L, this.M, this.N);
        }
        GL30.glBindVertexArray(this.b);
        GL11.glDrawArrays(4, 0, this.d);
        GL30.glBindVertexArray(0);
        GL20.glUseProgram(0);
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void m(ArrayList verts, Vector3f p) {
        verts.add(Float.valueOf(p.x));
        verts.add(Float.valueOf(p.y));
        verts.add(Float.valueOf(p.z));
    }

    private int o(int type, String source) {
        int iGlCreateShader = GL20.glCreateShader(type);
        GL20.glShaderSource(iGlCreateShader, source);
        GL20.glCompileShader(iGlCreateShader);
        if (GL20.glGetShaderi(iGlCreateShader, 35713) != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GL20.glGetShaderInfoLog(iGlCreateShader);
        GL20.glDeleteShader(iGlCreateShader);
        throw new RuntimeException("Shader compile error: " + strGlGetShaderInfoLog);
    }

    public void e(float v) {
        this.y = v;
    }

    public void c(float v) {
        this.w = v;
    }

    public void j(float r, float g, float b) {
        this.L = r;
        this.M = g;
        this.N = b;
    }

    public void f(float r, float g, float b) {
        this.z = r;
        this.A = g;
        this.B = b;
    }

    public void h(float r, float g, float b) {
        this.F = r;
        this.G = g;
        this.H = b;
    }

    private static native Object q(char c);
}
