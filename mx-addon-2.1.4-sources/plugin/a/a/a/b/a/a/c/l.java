package a.a.a.b.a.a.c;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import a.a.a.a.b.a.I;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Objects;
import net.minecraft.class_2708;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/c/l.class */
public class l extends a.a.a.b.a.b {
    boolean Be;
    private final C0031b az;
    public static l AQ;
    private final a.a.a.b.a.b.b.i wO;
    private final a.a.a.b.a.b.b.a Ba;
    final DecimalFormat dT;
    public final a.a.a.b.a.b.b.f AS;
    long Bd;
    private final a.a.a.b.a.b.b.d AY;
    private final C0031b O;
    public final a.a.a.b.a.b.b.b AR;
    private final a.a.a.b.a.b.b.d AT;
    private final I Bc;
    private final a.a.a.b.a.b.b.f sa;
    private final a.a.a.b.a.b.b.d AX;
    private final a.a.a.b.a.b.b.f AU;
    private final a.a.a.b.a.b.b.f AW;
    private final a.a.a.b.a.b.b.f AV;
    public final a.a.a.b.a.b.b.f hd;
    private final a.a.a.b.a.b.b.a Bb;
    private final a.a.a.b.a.b.b.d AZ;
    public static boolean $skidonion$2129686908;

    @Override // a.a.a.b.a.b
    public void v() {
        Addon.s.b();
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (this.AT.u()) {
            this.O.g(Math.min(Math.max(0L, this.O.b()), this.AV.Q()));
            if (!a.a.a.a.b.d.a.V() || a.a.a.a.b.d.b.zn()) {
                if (this.Be) {
                    Addon.s.b();
                    if (this.AY.u()) {
                        this.O.a();
                    } else {
                        this.O.g(Math.max(this.Bd - this.az.b(), 0L));
                    }
                    this.Be = false;
                }
                this.Bc.d(this.O.b());
                this.Bc.a();
            } else {
                if (!this.Be) {
                    if (this.O.e(this.AW.O())) {
                        this.az.a();
                        this.Bd = this.O.b();
                    } else {
                        this.Bd = 0L;
                    }
                    this.Be = true;
                }
                this.O.a();
                if (this.az.h(this.Bd)) {
                    Addon.s.b();
                } else if (this.AX.u()) {
                    Addon.s.a((float) Math.max(Addon.s.e(), ((double) Addon.s.e()) + ((1.0d - this.Bc.g((a.a.a.a.b.a.t) this.wO.al())) * ((double) (this.AU.P() - 1.0f)) * (this.Bd / this.AV.O()))));
                } else {
                    Addon.s.a(this.AU.P());
                }
            }
            if (this.AZ.u()) {
                double dMax = this.Be ? Math.max(this.Bd - this.az.b(), 0L) : this.O.b();
                boolean z = (this.Be && dMax > 0.0d) || dMax >= ((double) this.AW.Q());
                String str = this.dT.format((dMax / this.AV.O()) * 100.0d) + "%";
                class_327 class_327Var = Bh.field_1772;
                int iMethod_4486 = (Bh.method_22683().method_4486() / 2) - (Bh.field_1772.method_1727(str) / 2);
                int iMethod_4502 = Bh.method_22683().method_4502() / 2;
                Objects.requireNonNull(Bh.field_1772);
                drawContext.method_51433(class_327Var, str, iMethod_4486, (iMethod_4502 + 9) - this.sa.Q(), z ? this.Ba.a().getRGB() : this.Bb.a().getRGB(), true);
            }
        }
    }

    @a.a.a.a.a.b.b
    public void kM(C0006c event) {
        if (event.o() instanceof class_2708) {
            this.Bd = 0L;
        }
    }

    static {
        ___.___(222, l.class);
        ____.___222_50(l.class);
    }

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.AT.u()) {
            return this.dT.format(Math.min(((this.Be ? Math.max(this.Bd - this.az.b(), 0L) : this.O.b()) / this.AV.O()) * 100.0d, 100.0d)) + "%";
        }
        return null;
    }

    @Override // a.a.a.b.a.b
    public void z() {
        Addon.s.b();
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        Addon.s.c();
    }

    public l() {
        super((String) a((char) 810942464), a.a.a.b.a.h.eJ);
        this.hd = bz(new a.a.a.b.a.b.b.f((String) a((char) 1429143553), 1.0d, 0.1d, 5.0d, 0.01d));
        this.AR = bC(new a.a.a.b.a.b.b.b((String) a((char) 2028666882), -1));
        this.AS = bz(new a.a.a.b.a.b.b.f((String) a((char) 269877251), 1.0d, 0.1d, 10.0d, 0.01d));
        this.dT = new DecimalFormat((String) a((char) (-1721630716)));
        this.AT = bA(new a.a.a.b.a.b.b.d((String) a((char) (-851509243)), true).B());
        String str = (String) a((char) 1847394310);
        a.a.a.b.a.b.b.d dVar = this.AT;
        Objects.requireNonNull(dVar);
        this.AU = bz(new a.a.a.b.a.b.b.f(str, 2.0d, 1.0d, 10.0d, 0.1d, dVar::y));
        String str2 = (String) a((char) (-413532153));
        a.a.a.b.a.b.b.d dVar2 = this.AT;
        Objects.requireNonNull(dVar2);
        this.AV = bz(new a.a.a.b.a.b.b.f(str2, 2000.0d, 1.0d, 10000.0d, 50.0d, dVar2::y).X((String) a((char) (-1504182264))));
        String str3 = (String) a((char) 1308033033);
        a.a.a.b.a.b.b.d dVar3 = this.AT;
        Objects.requireNonNull(dVar3);
        this.AW = bz(new a.a.a.b.a.b.b.f(str3, 500.0d, 1.0d, 10000.0d, 50.0d, dVar3::y).X((String) a((char) 286457864)));
        String str4 = (String) a((char) 1184563210);
        a.a.a.b.a.b.b.d dVar4 = this.AT;
        Objects.requireNonNull(dVar4);
        this.AX = bA(new a.a.a.b.a.b.b.d(str4, true, dVar4::y).B());
        this.wO = bB(new a.a.a.b.a.b.b.i((String) a((char) 839188491), a.a.a.a.b.a.t.gR, () -> {
            return this.AX.y() && this.AT.y();
        }));
        String str5 = (String) a((char) 151257100);
        a.a.a.b.a.b.b.d dVar5 = this.AT;
        Objects.requireNonNull(dVar5);
        this.AY = bA(new a.a.a.b.a.b.b.d(str5, true, dVar5::y));
        String str6 = (String) a((char) 1418264589);
        a.a.a.b.a.b.b.d dVar6 = this.AT;
        Objects.requireNonNull(dVar6);
        this.AZ = bA(new a.a.a.b.a.b.b.d(str6, true, dVar6::y).B());
        this.Ba = by(new a.a.a.b.a.b.b.a((String) a((char) (-1550516210)), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, 0), () -> {
            return this.AZ.y() && this.AT.y();
        }));
        this.Bb = by(new a.a.a.b.a.b.b.a((String) a((char) (-13172721)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0), () -> {
            return this.AZ.y() && this.AT.y();
        }));
        this.sa = bz(new a.a.a.b.a.b.b.f((String) a((char) 1747845136), 0.0d, -200.0d, 200.0d, 1.0d, () -> {
            return this.AZ.y() && this.AT.y();
        }));
        this.O = new C0031b();
        this.az = new C0031b();
        this.Bc = new I(500L);
        this.Bd = 0L;
        this.Be = false;
        aU((String) a((char) (-1394212847)));
        AQ = this;
    }

    private static native Object a(char c);
}
