package skidonion.ZZovm;

import java.io.IOException;
import java.io.Reader;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/n.class */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f203a = 1000;
    private static final int b = 10;
    private static final int c = 1024;
    private final t<Object, Object> d;
    private Reader e;
    private char[] f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private StringBuilder m;
    private int n;
    private int o;

    public n(t<?, ?> tVar) {
        if (tVar == null) {
            throw new NullPointerException("handler is null");
        }
        this.d = tVar;
        tVar.b = this;
    }

    public native void a(String str);

    public native void b(Reader reader) throws IOException;

    public native void c(Reader reader, int i) throws IOException;

    private native void d() throws IOException;

    private native void e() throws IOException;

    private native void f() throws IOException;

    private native String g() throws IOException;

    private native void h() throws IOException;

    private native void i() throws IOException;

    private native void j() throws IOException;

    private native void k(char c2) throws IOException;

    private native void l() throws IOException;

    private native String m() throws IOException;

    private native void n() throws IOException;

    private native void o() throws IOException;

    private native boolean p() throws IOException;

    private native boolean q() throws IOException;

    private native boolean r(char c2) throws IOException;

    private native boolean s() throws IOException;

    private native void t() throws IOException;

    private native void u() throws IOException;

    private native void v();

    private native void w();

    private native String x();

    native J y();

    private native C0202g z(String str);

    private native C0202g A(String str);

    private native boolean B();

    private native boolean C();

    private native boolean D();

    private native boolean E();

    static {
        ___.___(491, n.class);
        ____.___491_320(n.class);
    }
}
