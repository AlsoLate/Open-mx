package a.a.a.a.a.a;

import a.a.a.b.a.a.h.C0127ao;
import a.a.a.b.a.a.h.EnumC0138e;
import dev.mx.addon.asm.accessors.gs;
import dev.mx.addon.asm.mixins.np;
import net.minecraft.class_243;
import skidonion.ZZovm.AbstractC0198c;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/aa.class */
public class aa {
    private float g;
    private float d;
    private float e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final aa f15a = new aa();
    public float b;
    private class_243 c;
    private boolean f;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/a/aa$T.class */
    public interface T extends EnumC0138e.h, gs.A, C0127ao.o {
        public static final double dU = 0.8680251342301613d;
        public static final boolean dV = false;
        public static final double dX = 0.30473685635825387d;
        public static final char dW = 32419;

        int dR(char c, double d, boolean z);

        short dQ(char c);

        static char dT(long j, boolean z, long j2, char c, String str) {
            a.a.a.b.a.a.e.a.f.bv(AbstractC0198c.InterfaceC0003c.ce, dW, np.D.hS, (byte) 74);
            return (char) 35255;
        }

        static boolean dS(boolean z, float f) {
            return a.a.a.c.a.w.ac.z;
        }
    }

    public void h(float yaw, float pitch, float speed, float priority) {
        if (priority >= this.b) {
            this.f = true;
            this.b = priority;
            this.d = yaw;
            this.e = pitch;
            this.g = speed;
        }
    }

    public void g(class_243 target, float speed, float priority) {
        if (priority >= this.b) {
            this.f = false;
            this.b = priority;
            this.c = target;
            this.g = speed;
        }
    }

    private aa() {
    }

    public float f() {
        return this.e;
    }

    public static aa a() {
        f15a.b = 0.0f;
        f15a.c = null;
        f15a.d = 0.0f;
        f15a.e = 0.0f;
        f15a.f = false;
        f15a.g = 0.0f;
        return f15a;
    }

    public class_243 b() {
        return this.c;
    }

    public float c() {
        return this.g;
    }

    public float e() {
        return this.d;
    }

    public boolean d() {
        return this.f;
    }
}
