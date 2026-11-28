package skidonion.ZZovm;

import java.io.IOException;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: skidonion.ZZovm.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/b.class */
class C0197b extends AbstractC0198c {
    private final String pu;

    C0197b(String str) {
        if (str == null) {
            throw new NullPointerException("string is null");
        }
        this.pu = str;
    }

    @Override // skidonion.ZZovm.AbstractC0198c
    public native String toString();

    @Override // skidonion.ZZovm.AbstractC0198c
    native void ca(C0203h c0203h) throws IOException;

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean cb();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native int cc();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native long cd();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native float ce();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native double cf();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native int hashCode();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean equals(Object obj);

    static {
        ___.___(486, C0197b.class);
        ____.___486_100(C0197b.class);
    }
}
