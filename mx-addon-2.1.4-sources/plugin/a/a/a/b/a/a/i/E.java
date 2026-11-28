package a.a.a.b.a.a.i;

import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/E.class */
public final class E {
    public static final E jA = null;
    public static final E jz = null;
    public static final E jD = null;
    public static final E jC = null;
    public static final E jB = null;
    private final String jE;
    private static final /* synthetic */ E[] jF = null;
    public static final E jy = null;
    public static final E jx = null;
    public static boolean $skidonion$1081553091;

    static {
        ___.___(311, E.class);
        ____.___311_00(E.class);
    }

    private E(String str, int i, String displayName) {
        super(str, i);
        this.jE = displayName;
    }

    public String aU() {
        if (this == jD) {
            return (String) aW((char) (-545718259));
        }
        return (R.Xp == null || !R.Xp.Xx.u()) ? name() : this.jE;
    }

    public static E valueOf(String name) {
        return (E) Enum.valueOf(E.class, name);
    }

    private static /* synthetic */ E[] aV() {
        return new E[]{jx, jy, jz, jA, jB, jC, jD};
    }

    public static E[] values() {
        return (E[]) jF.clone();
    }

    private static native Object aW(char c);
}
