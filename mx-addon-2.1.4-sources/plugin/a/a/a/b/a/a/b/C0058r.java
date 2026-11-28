package a.a.a.b.a.a.b;

import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1528;
import net.minecraft.class_1792;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2596;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/r.class */
public class C0058r extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d eH;
    private final a.a.a.b.a.b.b.a Al;
    private final C0031b eY;
    private class_2338 xO;
    private final a.a.a.b.a.b.b.d cH;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.f Ag;
    private final a.a.a.b.a.b.b.f Ai;
    private final a.a.a.b.a.b.b.d Ae;

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    private final a.a.a.b.a.b.b.d f78io;
    private final a.a.a.b.a.b.b.d af;
    private final a.a.a.b.a.b.b.d Af;
    private final a.a.a.b.a.b.b.a nJ;
    private class_2350 An;
    private final a.a.a.b.a.b.b.f Ak;
    private final a.a.a.b.a.b.b.f Ah;
    private final C0031b Aq;
    private final Map Ar;
    private final a.a.a.b.a.b.b.d Aj;
    private final C0031b Ap;
    private EnumC0046f Am;
    private int Ao;
    private final a.a.a.b.a.b.b.f ed;
    public static C0058r Ad;
    public static boolean $skidonion$1719084164;

    private static /* synthetic */ boolean tW(class_1528 e) {
        return e != null && e.method_5805();
    }

    private native boolean tU(class_2338 pos);

    private static /* synthetic */ boolean tX(class_1297 e) {
        return (e == null || !e.method_5805() || e == Bh.field_1724) ? false : true;
    }

    private native class_2338 tP();

    private native boolean tM(class_1792 item);

    private static /* synthetic */ class_2596 tY(class_3965 result, int id) {
        return new class_2885(class_1268.field_5808, result, id);
    }

    @a.a.a.a.a.b.b
    public void or(C0010g event) {
        if (!this.f78io.u() || this.xO == null) {
            return;
        }
        class_4587 class_4587Var = event.b;
        class_2350 class_2350Var = this.An;
        class_2350 class_2350VarMethod_10153 = class_2350Var.method_10153();
        for (class_2338 class_2338Var : new class_2338[]{this.xO, this.xO.method_10084(), this.xO.method_10084().method_10093(class_2350Var), this.xO.method_10084().method_10093(class_2350VarMethod_10153), this.xO.method_10086(2), this.xO.method_10086(2).method_10093(class_2350Var), this.xO.method_10086(2).method_10093(class_2350VarMethod_10153)}) {
            a.a.a.a.b.b.o.Dr(class_4587Var, new class_238(class_2338Var), this.Al.a(), this.nJ.a(), true, true);
        }
    }

    private native void tK();

    private native boolean tN(class_1792 item);

    static {
        ___.___(202, C0058r.class);
        ____.___202_90(C0058r.class);
    }

    public C0058r() {
        super((String) tZ((char) 143523840), a.a.a.b.a.h.eG);
        this.Ae = bA(new a.a.a.b.a.b.b.d((String) tZ((char) (-1559953407)), true).l((String) tZ((char) (-818610174))));
        this.Af = bA(new a.a.a.b.a.b.b.d((String) tZ((char) (-316669949)), true).l((String) tZ((char) 1014104068)));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) tZ((char) (-1189478395)), 6.0d, 2.0d, 10.0d, 0.1d).l((String) tZ((char) (-1055850490))));
        this.Ag = bz(new a.a.a.b.a.b.b.f((String) tZ((char) 2053505031), 2.0d, 0.0d, 8.0d, 0.5d).l((String) tZ((char) 1621950472)));
        this.ed = bz(new a.a.a.b.a.b.b.f((String) tZ((char) (-1474428919)), 1.0d, 0.0d, 20.0d, 1.0d).X((String) tZ((char) 402653194)).l((String) tZ((char) 1003945995)));
        this.Ah = bz(new a.a.a.b.a.b.b.f((String) tZ((char) (-1880358900)), 5.0d, 0.0d, 60.0d, 0.5d).X((String) tZ((char) (-649723891))).l((String) tZ((char) (-869138418))));
        this.Ai = bz(new a.a.a.b.a.b.b.f((String) tZ((char) (-1559232497)), 5.0d, 1.0d, 16.0d, 0.1d).l((String) tZ((char) (-1846280176))));
        this.af = bA(new a.a.a.b.a.b.b.d((String) tZ((char) 1308819473), true).l((String) tZ((char) (-444399598))));
        this.cH = bA(new a.a.a.b.a.b.b.d((String) tZ((char) 1356333075), true).l((String) tZ((char) 1786183700)));
        this.Aj = bA(new a.a.a.b.a.b.b.d((String) tZ((char) 494862357), false).B()).l((String) tZ((char) (-1094385642)));
        String str = (String) tZ((char) 1313472535);
        a.a.a.b.a.b.b.d dVar = this.Aj;
        Objects.requireNonNull(dVar);
        this.Ak = bz(new a.a.a.b.a.b.b.f(str, 3.0d, 1.0d, 20.0d, 1.0d, dVar::y)).l((String) tZ((char) (-1060241384)));
        this.eH = bA(new a.a.a.b.a.b.b.d((String) tZ((char) 1884291097), true).l((String) tZ((char) 1476329498)));
        this.f78io = bA(new a.a.a.b.a.b.b.d((String) tZ((char) 160104475), true).l((String) tZ((char) 1994588188)));
        String str2 = (String) tZ((char) (-548863971));
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, avcodec.AV_CODEC_ID_SGA_VIDEO, 60);
        a.a.a.b.a.b.b.d dVar2 = this.f78io;
        Objects.requireNonNull(dVar2);
        this.Al = by(new a.a.a.b.a.b.b.a(str2, color, dVar2::u)).l((String) tZ((char) (-2080702434)));
        String str3 = (String) tZ((char) 188219423);
        Color color2 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, avcodec.AV_CODEC_ID_SGA_VIDEO, 200);
        a.a.a.b.a.b.b.d dVar3 = this.f78io;
        Objects.requireNonNull(dVar3);
        this.nJ = by(new a.a.a.b.a.b.b.a(str3, color2, dVar3::u)).l((String) tZ((char) 1552678944));
        this.Am = EnumC0046f.aC;
        this.xO = null;
        this.An = class_2350.field_11043;
        this.Ao = -1;
        this.eY = new C0031b();
        this.Ap = new C0031b();
        this.Aq = new C0031b();
        this.Ar = new HashMap();
        aU((String) tZ((char) (-2107113439)));
        Ad = this;
    }

    private native boolean tR(class_2338 pos);

    private native void tO(int oldSlot);

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (Bh.field_1724 == null || Bh.field_1687 == null) {
            return;
        }
        if (!this.Af.u() || !tV()) {
            tK();
        } else {
            if (!this.eH.u() || this.Ae.u()) {
                return;
            }
            bl();
        }
    }

    private native void tT();

    private native boolean tS(class_2338 pos);

    private native boolean tV();

    @Override // a.a.a.b.a.b
    public void v() {
        this.Am = EnumC0046f.aC;
        this.xO = null;
        this.An = class_2350.field_11043;
    }

    private native boolean tQ(class_2338 base, class_2350 h);

    private native boolean tL(class_2338 support, class_2350 side, class_1792 item, class_2338 target);

    private static native Object tZ(char c);
}
