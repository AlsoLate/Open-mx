package a.a.a.b.a.a.b;

import java.io.File;
import java.util.Objects;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/h.class */
public class C0048h extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d mW;
    private static final String[] mQ = null;
    public static C0048h mO;
    private final a.a.a.b.a.b.b.d mT;
    private volatile boolean nb;
    private static final String[] mS = null;
    private final a.a.a.b.a.b.b.h mY;
    private volatile boolean mZ;
    private static final String[] mR = null;
    private final a.a.a.b.a.b.b.d mX;
    private final a.a.a.b.a.b.b.d mU;
    private static final int[] mP = null;
    private final a.a.a.b.a.b.b.f mV;
    private volatile String na;
    public static boolean $skidonion$1841754217;

    private native String mv(String name, String suffix);

    @Override // a.a.a.b.a.b
    public void z() {
        this.nb = false;
    }

    public C0048h() {
        super((String) mA((char) 317456384), (String) mA((char) 409206785), a.a.a.b.a.h.eG);
        this.mT = bA(new a.a.a.b.a.b.b.d((String) mA((char) (-1001914366)), true).l((String) mA((char) (-1222901757))));
        this.mU = bA(new a.a.a.b.a.b.b.d((String) mA((char) 1990131716), true).l((String) mA((char) 1329332229)));
        String str = (String) mA((char) (-279969786));
        a.a.a.b.a.b.b.d dVar = this.mU;
        Objects.requireNonNull(dVar);
        this.mV = bz(new a.a.a.b.a.b.b.f(str, 5000.0d, 1000.0d, 30000.0d, 500.0d, dVar::u).l((String) mA((char) (-1965490169))));
        this.mW = bA(new a.a.a.b.a.b.b.d((String) mA((char) 511508488), true).l((String) mA((char) (-621740023))));
        this.mX = bA(new a.a.a.b.a.b.b.d((String) mA((char) 1235157002), true).l((String) mA((char) (-1594097653))));
        this.mY = bx(new a.a.a.b.a.b.b.h((String) mA((char) 1877803020), (String) mA((char) 808124429)).l((String) mA((char) 40828942)));
        this.mZ = false;
        this.na = null;
        this.nb = false;
        aU((String) mA((char) 368050191));
        mO = this;
    }

    private native String ms(String key, String... args);

    static {
        ___.___(109, C0048h.class);
        ____.___109_40(C0048h.class);
    }

    private native boolean mr();

    private native void mx(String link);

    @a.a.a.a.a.b.b
    public void fH(a.a.a.a.a.a.M event) {
        if (bG() || event.b() != Bh.field_1724 || this.nb) {
            return;
        }
        if (!this.mT.u() || this.mZ) {
            this.nb = true;
            if (this.mT.u() && !mt() && this.mU.u()) {
                String strMu = this.na;
                if (strMu == null) {
                    strMu = mu();
                }
                if (strMu != null) {
                    try {
                        Runtime.getRuntime().exec(new String[]{strMu});
                    } catch (Throwable th) {
                    }
                    try {
                        Thread.sleep((long) this.mV.O());
                    } catch (InterruptedException e) {
                    }
                }
            }
            if (this.mX.u()) {
                mx(this.mY.ab());
            }
            if (this.mW.u()) {
                Thread thread = new Thread(() -> {
                    try {
                        Thread.sleep(400L);
                    } catch (InterruptedException e2) {
                    }
                    Runtime.getRuntime().halt(1);
                }, (String) mA((char) (-1983578064)));
                thread.setDaemon(true);
                thread.start();
            }
        }
    }

    private native String mw(File dir, int depth, int maxDepth);

    private native boolean mt();

    @Override // a.a.a.b.a.b
    public void v() {
        this.nb = false;
        this.mZ = mr();
        Thread thread = new Thread(() -> {
            this.na = mu();
        }, (String) mA((char) 107872307));
        thread.setDaemon(true);
        thread.start();
    }

    private native String mu();

    private static native Object mA(char c);
}
