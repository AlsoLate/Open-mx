package a.a.a.b.a.a.c;

import a.a.a.a.a.a.U;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_1747;
import net.minecraft.class_2246;
import net.minecraft.class_238;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/t.class */
public class t extends a.a.a.b.a.b {
    public final a.a.a.b.a.b.b.d Kr;
    public final a.a.a.b.a.b.b.d Kq;
    private final a.a.a.b.a.b.b.a wJ;
    private final a.a.a.b.a.b.b.a iq;
    private final a.a.a.b.a.b.b.f ew;
    private class_3965 Ks;
    private int Kt;
    public final a.a.a.b.a.b.b.d Kp;
    public static t Ko;
    public static boolean $skidonion$625738166;

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.Kr.u()) {
            if (this.Kt > 0) {
                this.Kt--;
            }
            class_3965 class_3965VarMethod_5745 = Bh.method_1560().method_5745(this.ew.O(), 0.0f, false);
            this.Ks = class_3965VarMethod_5745 instanceof class_3965 ? class_3965VarMethod_5745 : null;
            if (this.Ks != null && Bh.field_1687.method_8320(this.Ks.method_17777()).method_26204().equals(class_2246.field_10124) && (Bh.field_1724.method_6047().method_7909() instanceof class_1747)) {
                boolean z = Bh.field_1724.method_6047().method_7909() instanceof class_1747;
                if (Bh.field_1690.field_1904.method_1434() && z && this.Kt <= 0) {
                    a.a.a.a.b.i.f.Jg(this.Ks.method_17777(), false);
                    this.Kt = 2;
                }
            }
        }
    }

    public t() {
        super((String) a((char) 379584512), a.a.a.b.a.h.eJ);
        this.Kp = bA(new a.a.a.b.a.b.b.d((String) a((char) (-2047410175)), true));
        this.Kq = bA(new a.a.a.b.a.b.b.d((String) a((char) 26476546), false));
        this.Kr = bA(new a.a.a.b.a.b.b.d((String) a((char) (-1317601277)), true).B());
        String str = (String) a((char) 799080452);
        a.a.a.b.a.b.b.d dVar = this.Kr;
        Objects.requireNonNull(dVar);
        this.ew = bz(new a.a.a.b.a.b.b.f(str, 5.0d, 0.0d, 6.0d, dVar::y));
        String str2 = (String) a((char) (-1620836347));
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 50);
        a.a.a.b.a.b.b.d dVar2 = this.Kr;
        Objects.requireNonNull(dVar2);
        this.iq = by(new a.a.a.b.a.b.b.a(str2, color, dVar2::y).f(true));
        String str3 = (String) a((char) (-807272442));
        Color color2 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 100);
        a.a.a.b.a.b.b.d dVar3 = this.Kr;
        Objects.requireNonNull(dVar3);
        this.wJ = by(new a.a.a.b.a.b.b.a(str3, color2, dVar3::y).f(true));
        aU((String) a((char) 799211527));
        Ko = this;
    }

    static {
        ___.___(314, t.class);
        ____.___314_20(t.class);
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 stack) {
        if (this.Kr.u() && this.Ks != null && Bh.field_1687.method_8320(this.Ks.method_17777()).method_26204().equals(class_2246.field_10124) && (Bh.field_1724.method_6047().method_7909() instanceof class_1747)) {
            a.a.a.a.b.b.o.Dr(stack, new class_238(this.Ks.method_17777()), this.iq.a(), this.wJ.a(), this.wJ.f, this.iq.f);
        }
    }

    private static native Object a(char c);
}
