package skidonion.ZZovm;

import java.io.IOException;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/F.class */
class F extends AbstractC0198c {
    private final String pA;
    private final boolean pB;
    private final boolean pC;
    private final boolean pD;

    F(String str) {
        this.pA = str;
        this.pB = "null".equals(str);
        this.pC = "true".equals(str);
        this.pD = "false".equals(str);
    }

    @Override // skidonion.ZZovm.AbstractC0198c
    native void ca(C0203h c0203h) throws IOException;

    @Override // skidonion.ZZovm.AbstractC0198c
    public native String toString();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native int hashCode();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean cu();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean cs();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean ct();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean cr();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean cy();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean equals(Object obj);

    static {
        ___.___(485, F.class);
        ____.___485_100(F.class);
    }
}
