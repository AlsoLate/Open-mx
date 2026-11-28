package skidonion.ZZovm;

import java.util.Iterator;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/y.class */
class y implements Iterator<v> {
    final /* synthetic */ Iterator c;
    final /* synthetic */ Iterator d;
    final /* synthetic */ K e;

    y(K k, Iterator it, Iterator it2) {
        this.e = k;
        this.c = it;
        this.d = it2;
    }

    @Override // java.util.Iterator
    public native boolean hasNext();

    public native v b();

    @Override // java.util.Iterator
    public native void remove();

    @Override // java.util.Iterator
    public native /* bridge */ /* synthetic */ v next();

    static {
        ___.___(487, y.class);
        ____.___487_50(y.class);
    }
}
