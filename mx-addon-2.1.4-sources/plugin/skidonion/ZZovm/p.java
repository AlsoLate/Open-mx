package skidonion.ZZovm;

import java.io.IOException;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/p.class */
class p extends AbstractC0198c {
    private final String pu;

    p(String str) {
        if (str == null) {
            throw new NullPointerException("string is null");
        }
        this.pu = str;
    }

    @Override // skidonion.ZZovm.AbstractC0198c
    native void ca(C0203h c0203h) throws IOException;

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean cq();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native String cx();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native int hashCode();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean equals(Object obj);

    static {
        ___.___(492, p.class);
        ____.___492_60(p.class);
    }
}
