package skidonion.ZZovm;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/K.class */
public class K extends AbstractC0198c implements Iterable<v> {
    private final List<String> pS;
    private final List<AbstractC0198c> pz;
    private transient I pT;

    public K() {
        this.pS = new ArrayList();
        this.pz = new ArrayList();
        this.pT = new I();
    }

    public K(K k) {
        this(k, false);
    }

    private K(K k, boolean z) {
        if (k == null) {
            throw new NullPointerException("object is null");
        }
        if (z) {
            this.pS = Collections.unmodifiableList(k.pS);
            this.pz = Collections.unmodifiableList(k.pz);
        } else {
            this.pS = new ArrayList(k.pS);
            this.pz = new ArrayList(k.pz);
        }
        this.pT = new I();
        ee();
    }

    @Deprecated
    public static native K dB(Reader reader) throws IOException;

    @Deprecated
    public static native K dC(String str);

    public static native K dD(K k);

    public native K dE(String str, int i);

    public native K dF(String str, long j);

    public native K dG(String str, float f);

    public native K dH(String str, double d);

    public native K dI(String str, boolean z);

    public native K dJ(String str, String str2);

    public native K dK(String str, AbstractC0198c abstractC0198c);

    public native K dL(String str, int i);

    public native K dM(String str, long j);

    public native K dN(String str, float f);

    public native K dO(String str, double d);

    public native K dP(String str, boolean z);

    public native K dQ(String str, String str2);

    public native K dR(String str, AbstractC0198c abstractC0198c);

    public native K dS(String str);

    public native boolean dT(String str);

    public native K dU(K k);

    public native AbstractC0198c dV(String str);

    public native int dW(String str, int i);

    public native long dX(String str, long j);

    public native float dY(String str, float f);

    public native double dZ(String str, double d);

    public native boolean ea(String str, boolean z);

    public native String eb(String str, String str2);

    public native int size();

    public native boolean isEmpty();

    public native List<String> ec();

    @Override // java.lang.Iterable
    public native Iterator<v> iterator();

    @Override // skidonion.ZZovm.AbstractC0198c
    native void ca(C0203h c0203h) throws IOException;

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean co();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native K cv();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native int hashCode();

    @Override // skidonion.ZZovm.AbstractC0198c
    public native boolean equals(Object obj);

    native int ed(String str);

    private native synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException;

    private native void ee();

    static {
        ___.___(490, K.class);
        ____.___490_420(K.class);
    }
}
