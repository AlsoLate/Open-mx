package a.a.a.b.a.a.b;

import net.minecraft.class_2877;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/E.class */
public class E extends a.a.a.b.a.b {
    private boolean OD;
    private final String[] OC;
    private final a.a.a.b.a.b.b.d OG;
    private final a.a.a.b.a.b.b.d OF;
    private boolean OE;
    private final a.a.a.b.a.b.b.d OH;
    private final a.a.a.b.a.b.b.h OI;
    private static final int OB = 0;
    public static E OA;
    public static boolean $skidonion$1745226195;

    private native boolean En();

    private native void Er(String[] lines);

    @Override // a.a.a.b.a.b
    public void bt() {
        this.OE = false;
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        if (!this.OD) {
            return En() ? (String) Ex((char) 341377025) : (String) Ex((char) (-1793851390));
        }
        String strEu = Eu(this.OC);
        if (strEu.length() > 16) {
            strEu = strEu.substring(0, 16) + "...";
        }
        return strEu;
    }

    static {
        ___.___(359, E.class);
        ____.___359_40(E.class);
    }

    public E() {
        super((String) Ex((char) 1536229379), (String) Ex((char) 483393540), a.a.a.b.a.h.eG);
        this.OC = new String[]{(String) Ex((char) 1274085376), (String) Ex((char) 2000158720), (String) Ex((char) (-1958215680)), (String) Ex((char) (-248840192))};
        this.OD = false;
        this.OE = false;
        this.OF = bA(new a.a.a.b.a.b.b.d((String) Ex((char) (-397344763)), true)).l((String) Ex((char) (-14352378)));
        this.OG = bA(new a.a.a.b.a.b.b.d((String) Ex((char) (-677904377)), true)).l((String) Ex((char) (-1063583736)));
        this.OH = bA(new a.a.a.b.a.b.b.d((String) Ex((char) 511901705), true)).l((String) Ex((char) 478281738));
        this.OI = bx(new a.a.a.b.a.b.b.h((String) Ex((char) (-16515061)), (String) Ex((char) (-2107047936)))).l((String) Ex((char) 1455489036));
        aU((String) Ex((char) (-702611452)));
        OA = this;
    }

    @a.a.a.a.a.b.b
    public void Eo(a.a.a.a.a.a.Q event) {
        String[] strArrMethod_12508;
        if (this.OE) {
            return;
        }
        class_2877 class_2877VarO = event.o();
        if (!(class_2877VarO instanceof class_2877) || (strArrMethod_12508 = class_2877VarO.method_12508()) == null || strArrMethod_12508.length < 4) {
            return;
        }
        Er(strArrMethod_12508);
    }

    public void Eq() {
        this.OE = false;
    }

    private native void Es();

    @Override // a.a.a.b.a.b
    public void z() {
        Es();
    }

    @Override // a.a.a.b.a.b
    public void v() {
        Et();
    }

    private native boolean Ev(String[] lines);

    private native String Eu(String[] lines);

    public native String[] Ep(String[] current);

    private static native String Ew(String value);

    private native void Et();

    private static native Object Ex(char c);
}
