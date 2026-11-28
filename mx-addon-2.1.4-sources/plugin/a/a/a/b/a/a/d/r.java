package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.Q;
import a.a.a.a.a.a.U;
import com.mojang.authlib.GameProfile;
import dev.mx.addon.asm.accessors.nq;
import java.awt.Color;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2664;
import net.minecraft.class_2708;
import net.minecraft.class_2743;
import net.minecraft.class_2793;
import net.minecraft.class_2797;
import net.minecraft.class_2799;
import net.minecraft.class_2805;
import net.minecraft.class_2813;
import net.minecraft.class_2824;
import net.minecraft.class_2827;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2859;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_745;
import net.minecraft.class_7472;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/r.class */
public class r extends a.a.a.b.a.b {
    private boolean Gc;
    private final a.a.a.b.a.b.b.a H;
    private class_243 Gd;
    private final a.a.a.b.a.b.b.d FY;
    public final a.a.a.b.a.b.b.d FW;
    private float Ge;
    private final a.a.a.b.a.b.b.f sa;

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    public final a.a.a.b.a.b.b.d f82io;
    private final a.a.a.b.a.b.b.d FX;
    private float Gf;
    public static r FS;
    private final a.a.a.b.a.b.b.d Ga;
    private final a.a.a.b.a.b.b.d hc;
    final CopyOnWriteArrayList FU;
    public final a.a.a.b.a.b.b.d AZ;
    private final a.a.a.b.a.b.b.f pr;
    final a.a.a.b.a.b.b.b Gb;
    public static class_745 FT;
    private final a.a.a.b.a.b.b.f FZ;
    public final a.a.a.b.a.b.b.d FV;
    public static boolean $skidonion$111545943;

    @Override // a.a.a.b.a.b
    public void v() {
        this.FU.clear();
        if (bG()) {
            bl();
            return;
        }
        this.Gd = Bh.field_1724.method_19538();
        this.Ge = Bh.field_1724.method_36454();
        this.Gf = Bh.field_1724.method_36455();
        if (this.f82io.u()) {
            FT = new class_745(Bh.field_1687, new GameProfile(UUID.fromString((String) xR((char) 798556160)), Bh.field_1724.method_5477().getString()));
            FT.method_5719(Bh.field_1724);
            FT.field_6283 = Bh.field_1724.field_6283;
            FT.field_6241 = Bh.field_1724.field_6241;
            FT.method_31548().method_7377(Bh.field_1724.method_31548());
            Bh.field_1687.method_53875(FT);
        }
    }

    private native void xQ();

    @Override // a.a.a.b.a.b
    public String ak() {
        return String.valueOf(this.FU.size());
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (Bh.field_1724.method_29504()) {
            this.FU.clear();
            bl();
            return;
        }
        if (this.Gb.p()) {
            xQ();
            return;
        }
        if (this.FY.u() && this.FU.size() > this.FZ.O()) {
            xQ();
            return;
        }
        if (!this.Ga.u() || this.FU.size() <= this.pr.O() * 10.0d) {
            return;
        }
        this.Gc = true;
        Iterator it = this.FU.iterator();
        while (it.hasNext()) {
            Bh.method_1562().method_52787((class_2596) it.next());
        }
        this.FU.clear();
        if (FT != null) {
            FT.method_5719(Bh.field_1724);
            FT.method_5847(Bh.field_1724.field_6241);
            FT.method_5636(Bh.field_1724.field_6283);
        }
        this.Gc = false;
    }

    @a.a.a.a.a.b.b
    public void gW(Q event) {
        if (this.Gc) {
            return;
        }
        class_2596 class_2596VarO = event.o();
        if ((class_2596VarO instanceof class_2797) || (class_2596VarO instanceof class_2805) || (class_2596VarO instanceof class_7472) || (class_2596VarO instanceof class_2793) || (class_2596VarO instanceof class_2827) || (class_2596VarO instanceof class_2859) || (class_2596VarO instanceof class_2799) || (class_2596VarO instanceof class_2813)) {
            return;
        }
        if ((this.FX.u() || !((event.o() instanceof class_2846) || (event.o() instanceof class_2848) || (event.o() instanceof class_2879) || (event.o() instanceof class_2824) || (event.o() instanceof class_2885) || (event.o() instanceof class_2886))) && !(event.o() instanceof class_2828)) {
            return;
        }
        event.p();
        this.FU.add(event.o());
    }

    static {
        ___.___(avcodec.AV_CODEC_ID_PHOTOCD, r.class);
        ____.___250_50(r.class);
    }

    @Override // a.a.a.b.a.b
    public void z() {
        if (bG()) {
            this.FU.clear();
            bl();
            return;
        }
        if (FT != null) {
            FT.method_5768();
            FT.method_31745(class_1297.class_5529.field_26998);
            FT.method_36209();
            FT = null;
        }
        Iterator it = this.FU.iterator();
        while (it.hasNext()) {
            Bh.method_1562().method_52787((class_2596) it.next());
        }
    }

    @Override // a.a.a.b.a.b
    public void bs() {
        if (bb()) {
            this.FU.clear();
            bl();
        }
    }

    @a.a.a.a.a.b.b
    public void fF(C0006c event) {
        if (this.FW.u() && (event.o() instanceof class_2708)) {
            xQ();
        }
    }

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (this.AZ.u()) {
            String str = "Blinking.. (" + this.FU.size() + ")";
            class_327 class_327Var = Bh.field_1772;
            int iMethod_4486 = (Bh.method_22683().method_4486() / 2) - (Bh.field_1772.method_1727(str) / 2);
            int iMethod_4502 = Bh.method_22683().method_4502() / 2;
            Objects.requireNonNull(Bh.field_1772);
            drawContext.method_51433(class_327Var, str, iMethod_4486, (iMethod_4502 + 9) - this.sa.Q(), this.H.a().getRGB(), true);
        }
    }

    @a.a.a.a.a.b.b
    public void kM(C0006c event) {
        if (bG() || !this.hc.u()) {
            return;
        }
        nq nqVarO = event.o();
        if (nqVarO instanceof class_2664) {
            nq nqVar = (class_2664) nqVarO;
            nqVar.setVelocityX(0.0f);
            nqVar.setVelocityY(0.0f);
            nqVar.setVelocityZ(0.0f);
            return;
        }
        class_2743 class_2743VarO = event.o();
        if ((class_2743VarO instanceof class_2743) && class_2743VarO.method_11818() == Bh.field_1724.method_5628()) {
            event.p();
        }
    }

    public r() {
        super((String) xR((char) 1528102913), a.a.a.b.a.h.eK);
        this.FU = new CopyOnWriteArrayList();
        this.f82io = bA(new a.a.a.b.a.b.b.d((String) xR((char) 360906754), true));
        this.FV = bA(new a.a.a.b.a.b.b.d((String) xR((char) (-798949373)), true));
        this.FW = bA(new a.a.a.b.a.b.b.d((String) xR((char) 275578884), true));
        this.FX = bA(new a.a.a.b.a.b.b.d((String) xR((char) (-223412219)), true));
        this.hc = bA(new a.a.a.b.a.b.b.d((String) xR((char) (-1706754042)), false));
        this.FY = bA(new a.a.a.b.a.b.b.d((String) xR((char) 657391623), false));
        String str = (String) xR((char) 730857480);
        a.a.a.b.a.b.b.d dVar = this.FY;
        Objects.requireNonNull(dVar);
        this.FZ = bz(new a.a.a.b.a.b.b.f(str, 60.0d, 0.0d, 200.0d, dVar::u));
        this.Ga = bA(new a.a.a.b.a.b.b.d((String) xR((char) 1759051785), false));
        String str2 = (String) xR((char) 1454112778);
        a.a.a.b.a.b.b.d dVar2 = this.Ga;
        Objects.requireNonNull(dVar2);
        this.pr = bz(new a.a.a.b.a.b.b.f(str2, 1.0d, 0.0d, 10.0d, dVar2::u));
        this.AZ = bA(new a.a.a.b.a.b.b.d((String) xR((char) (-1244266485)), true).B());
        String str3 = (String) xR((char) (-205127668));
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO);
        a.a.a.b.a.b.b.d dVar3 = this.AZ;
        Objects.requireNonNull(dVar3);
        this.H = by(new a.a.a.b.a.b.b.a(str3, color, dVar3::y));
        String str4 = (String) xR((char) 1908867085);
        a.a.a.b.a.b.b.d dVar4 = this.AZ;
        Objects.requireNonNull(dVar4);
        this.sa = bz(new a.a.a.b.a.b.b.f(str4, 0, -200, 200, dVar4::y));
        this.Gb = bC(new a.a.a.b.a.b.b.b((String) xR((char) 134217742), -1));
        aU((String) xR((char) 770441231));
        FS = this;
    }

    private static native Object xR(char c);
}
