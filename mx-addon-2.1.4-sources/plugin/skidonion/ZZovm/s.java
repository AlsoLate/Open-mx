package skidonion.ZZovm;

import java.util.Iterator;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/s.class */
class s implements Iterator<AbstractC0198c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f206a;
    final /* synthetic */ m b;

    s(m mVar, Iterator it) {
        this.b = mVar;
        this.f206a = it;
    }

    @Override // java.util.Iterator
    public native boolean hasNext();

    public native AbstractC0198c a();

    @Override // java.util.Iterator
    public native void remove();

    @Override // java.util.Iterator
    public native /* bridge */ /* synthetic */ AbstractC0198c next();

    static {
        ___.___(482, s.class);
        ____.___482_50(s.class);
    }
}
