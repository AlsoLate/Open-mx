package a.a.a.b.a.a.i;

import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.ab;
import a.a.a.a.b.a.C0031b;
import net.minecraft.class_1511;
import net.minecraft.class_2885;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/i/G.class */
public class G extends a.a.a.b.a.b {
    private M Mh;
    private final C0031b hz;
    public static boolean $skidonion$58083038;

    static {
        ___.___(326, G.class);
        ____.___326_00(G.class);
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.Mh = M.mj;
    }

    @a.a.a.a.a.b.b
    private void oA(ab event) {
        if (event.o() instanceof class_2885) {
            this.hz.a();
        }
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        return this.Mh == null ? (String) BN((char) 1844051968) : this.Mh.name();
    }

    @a.a.a.a.a.b.b
    private void BM(C0017n event) {
        if (event.h() instanceof class_1511) {
            a.a.a.c.a.G.bm(String.format((String) BN((char) 910491649), Long.valueOf(this.hz.b())));
        }
    }

    public G() {
        super((String) BN((char) 292290562), a.a.a.b.a.h.eM);
        this.hz = new C0031b();
        aU((String) BN((char) (-1896546301)));
    }

    private static native Object BN(char c);
}
