package skidonion.ZZovm;

import java.util.concurrent.atomic.AtomicInteger;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/C.class */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f194a = null;
    private final AtomicInteger d;
    private long e;
    private final byte[] f;
    private final int[] b = new int[16];
    private final byte[] c = new byte[64];
    private final int[] g = new int[16];

    public C(byte[] bArr, byte[] bArr2, long j) {
        this.g[0] = b(f194a, 0);
        this.g[1] = b(f194a, 4);
        this.g[2] = b(f194a, 8);
        this.g[3] = b(f194a, 12);
        this.g[4] = b(bArr, 0);
        this.g[5] = b(bArr, 4);
        this.g[6] = b(bArr, 8);
        this.g[7] = b(bArr, 12);
        this.g[8] = b(bArr, 16);
        this.g[9] = b(bArr, 20);
        this.g[10] = b(bArr, 24);
        this.g[11] = b(bArr, 28);
        this.g[12] = (int) (j & 4294967295L);
        this.g[13] = b(bArr2, 0) + ((int) (j >>> 32));
        this.g[14] = b(bArr2, 4);
        this.g[15] = b(bArr2, 8);
        this.e = j;
        this.f = bArr2;
        this.d = new AtomicInteger(64);
    }

    private static native int a(int i, int i2);

    private static native int b(byte[] bArr, int i);

    private static native void c(int i, byte[] bArr, int i2);

    private static native void d(int[] iArr, int i, int i2, int i3, int i4);

    private native void e();

    public native byte[] f(byte[] bArr);

    public native void g(long j);

    public native long h();

    public native void i(long j);

    static {
        ___.___(514, C.class);
        ____.___514_100(C.class);
    }
}
