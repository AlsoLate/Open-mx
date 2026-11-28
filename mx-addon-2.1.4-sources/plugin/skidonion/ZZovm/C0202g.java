package skidonion.ZZovm;

import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: skidonion.ZZovm.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/g.class */
public class C0202g extends RuntimeException {
    private final J py;

    C0202g(String str, J j) {
        super(str + " at " + j);
        this.py = j;
    }

    public native J cC();

    @Deprecated
    public native int cD();

    @Deprecated
    public native int cE();

    @Deprecated
    public native int cF();

    static {
        ___.___(496, C0202g.class);
        ____.___496_50(C0202g.class);
    }
}
