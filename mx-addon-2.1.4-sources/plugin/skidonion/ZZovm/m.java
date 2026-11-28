package skidonion.ZZovm;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/m.class */
public class m extends AbstractC0198c implements Iterable<AbstractC0198c> {
    private final List<AbstractC0198c> pz;

    public m() {
        this.pz = new ArrayList();
    }

    public m(m mVar) {
        this(mVar, false);
    }

    private m(m mVar, boolean z) {
        if (mVar == null) {
            throw new NullPointerException("array is null");
        }
        if (z) {
            this.pz = Collections.unmodifiableList(mVar.pz);
        } else {
            this.pz = new ArrayList(mVar.pz);
        }
    }

    @Deprecated
    public static native m cG(Reader reader) throws IOException;

    @Deprecated
    public static native m cH(String str);

    public static native m cI(m mVar);

    public native m cJ(int i);

    public native m cK(long j);

    public native m cL(float f);

    public native m cM(double d);

    public native m cN(boolean z);

    public native m cO(String str);

    public native m cP(AbstractC0198c abstractC0198c);

    public native m cQ(int i, int i2);

    public native m cR(int i, long j);

    public native m cS(int i, float f);

    public native m cT(int i, double d);

    public native m cU(int i, boolean z);

    public native m cV(int i, String str);

    public native m cW(int i, AbstractC0198c abstractC0198c);

    public native m cX(int i);

    public native int size();

    public native boolean isEmpty();

    public native AbstractC0198c cY(int i);

    public native List<AbstractC0198c> cZ();

    @Override // java.lang.Iterable
    public native Iterator<AbstractC0198c> iterator();

    @Override // skidonion.ZZovm.AbstractC0198c
    native void ca(C0203h c0203h) throws IOException;

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean cp();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native m cw();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native int hashCode();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean equals(Object obj);

    static {
        ___.___(483, m.class);
        ____.___483_310(m.class);
    }
}
