package a.a.a.b.a.a.g;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.b.a.C0031b;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2708;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.g.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/g/e.class */
public class C0090e extends a.a.a.b.a.b {
    private final C0031b bo;
    private final a.a.a.b.a.b.b.d bl;
    private final a.a.a.b.a.b.b.d bm;
    private final a.a.a.b.a.b.b.d bk;
    private final a.a.a.b.a.b.b.f bn;
    private final a.a.a.b.a.b.b.i j;
    public static boolean $skidonion$231125671;

    static {
        ___.___(34, C0090e.class);
        ____.___34_10(C0090e.class);
    }

    public C0090e() {
        super((String) aR((char) 225443840), a.a.a.b.a.h.eI);
        this.j = bB(new a.a.a.b.a.b.b.i((String) aR((char) (-1062928383)), EnumC0103r.dN));
        this.bk = bA(new a.a.a.b.a.b.b.d((String) aR((char) 2085748738), false, () -> {
            return this.j.aq(EnumC0103r.dM);
        })).l((String) aR((char) (-591527933)));
        this.bl = bA(new a.a.a.b.a.b.b.d((String) aR((char) 518979588), false, () -> {
            return this.j.aq(EnumC0103r.dM);
        })).l((String) aR((char) 815792133));
        this.bm = bA(new a.a.a.b.a.b.b.d((String) aR((char) (-2040332282)), false, () -> {
            return this.j.aq(EnumC0103r.dM);
        })).l((String) aR((char) 1783824391));
        this.bn = bz(new a.a.a.b.a.b.b.f((String) aR((char) 1248526344), 0.0d, 100.0d, 5000.0d, 1.0d, () -> {
            return this.j.aq(EnumC0103r.dM) && this.bm.u();
        })).l((String) aR((char) 570753033));
        this.bo = new C0031b();
        aU((String) aR((char) (-2028797942)));
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.bo.a();
    }

    @Override // a.a.a.b.a.b
    public void am() {
        switch (((EnumC0103r) this.j.al()).ordinal()) {
            case 0:
            case 2:
                bl();
                aM();
                break;
            case 1:
                if (!this.bm.u()) {
                    bl();
                    aM();
                    break;
                } else if (this.bo.e(this.bn.O())) {
                    class_2338 class_2338VarMethod_10084 = a.a.a.a.b.d.b.zt(Bh.field_1724, true).method_10084();
                    if (a.a.a.a.b.i.f.py(class_2338VarMethod_10084.method_10084()) != class_2246.field_10124) {
                        int i = 0;
                        for (class_2350 class_2350Var : class_2350.field_11041) {
                            if (a.a.a.a.b.i.f.py(class_2338VarMethod_10084.method_10093(class_2350Var)) != class_2246.field_10124) {
                                i++;
                            }
                            if (a.a.a.a.b.i.f.py(class_2338VarMethod_10084.method_10093(class_2350Var).method_10084()) != class_2246.field_10124) {
                                i++;
                            }
                        }
                        if (i >= 5) {
                            aM();
                        }
                        break;
                    }
                }
                break;
        }
    }

    @a.a.a.a.a.b.b
    private void t(C0006c event) {
        if (event.o() instanceof class_2708) {
            this.bo.a();
        }
    }

    public native void aM();

    private static native Object aR(char c);
}
