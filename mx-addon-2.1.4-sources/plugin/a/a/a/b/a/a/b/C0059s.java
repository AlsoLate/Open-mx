package a.a.a.b.a.a.b;

import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;
import net.minecraft.class_640;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/s.class */
public class C0059s extends a.a.a.b.a.b {
    private final Random lp;
    final a.a.a.b.a.b.b.h AD;
    private final a.a.a.b.a.b.b.d AF;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.f AE;
    private final a.a.a.b.a.b.b.d eH;
    private final C0031b O;
    public final a.a.a.b.a.b.b.d AC;
    private static final String AB = null;
    public static boolean $skidonion$1899108143;

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.O.d(this.bA.O())) {
            this.O.a();
            String strUd = ud(this.AE.Q());
            if (!strUd.isEmpty()) {
                strUd = " " + strUd;
            }
            if (!this.AF.u()) {
                if (this.AD.ab().startsWith((String) ue((char) 774701056))) {
                    Bh.method_1562().method_45731(this.AD.ab().replaceFirst((String) ue((char) (-1933312000)), (String) ue((char) (-1324154879))) + strUd);
                    return;
                } else {
                    Bh.method_1562().method_45729(this.AD.ab() + strUd);
                    return;
                }
            }
            ArrayList arrayList = new ArrayList(Bh.method_1562().method_2880());
            int size = arrayList.size();
            if (size == 0) {
                return;
            }
            class_640 class_640Var = (class_640) arrayList.get(this.lp.nextInt(size));
            int i = 0;
            while (this.AC.u() && Objects.equals(class_640Var.method_2966().getName(), Bh.field_1724.method_7334().getName())) {
                if (i > 50) {
                    return;
                }
                i++;
                class_640Var = (class_640) arrayList.get(this.lp.nextInt(size));
            }
            Bh.method_1562().method_45730("tell " + class_640Var.method_2966().getName() + " " + this.AD.ab() + strUd);
        }
    }

    private native String ud(int LENGTH);

    @Override // a.a.a.b.a.b
    public void bt() {
        if (this.eH.u()) {
            bl();
        }
    }

    public C0059s() {
        super((String) ue((char) (-921436157)), a.a.a.b.a.h.eG);
        this.AC = bA(new a.a.a.b.a.b.b.d((String) ue((char) (-1858600956)), false));
        this.AD = bx(new a.a.a.b.a.b.b.h((String) ue((char) 421789701), (String) ue((char) (-1217396735))));
        this.lp = new Random();
        this.AE = bz(new a.a.a.b.a.b.b.f((String) ue((char) (-57212922)), 3.0d, 0.0d, 20.0d, 1.0d));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) ue((char) 2147155975), 5.0d, 0.0d, 60.0d, 0.1d).X((String) ue((char) 899481608)));
        this.AF = bA(new a.a.a.b.a.b.b.d((String) ue((char) 1625030665), false));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) ue((char) (-960757750)), true));
        this.O = new C0031b();
        aU((String) ue((char) (-1644101621)));
    }

    static {
        ___.___(213, C0059s.class);
        ____.___213_40(C0059s.class);
    }

    private static native Object ue(char c);
}
