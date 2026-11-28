package a.a.a.b.a.a.f;

import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.a.U;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1429;
import net.minecraft.class_1511;
import net.minecraft.class_1621;
import net.minecraft.class_1646;
import net.minecraft.class_1657;
import net.minecraft.class_3989;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.f.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/m.class */
public class C0079m extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d uc;
    private final a.a.a.b.a.b.b.d tY;
    public final a.a.a.b.a.b.b.d tQ;
    public int ue;
    private final a.a.a.b.a.b.b.d ub;
    public final a.a.a.b.a.b.b.a iq;
    public final a.a.a.b.a.b.b.f tM;
    public final a.a.a.b.a.b.b.a ud;
    public final a.a.a.b.a.b.b.a tO;
    public final a.a.a.b.a.b.b.f aY;
    public final a.a.a.b.a.b.b.a tJ;
    public final a.a.a.b.a.b.b.d tH;
    private final a.a.a.b.a.b.b.d ua;
    public final a.a.a.b.a.b.b.a tK;
    public final a.a.a.b.a.b.b.f tV;
    public final a.a.a.b.a.b.b.a tL;
    public final a.a.a.b.a.b.b.f tT;
    public final a.a.a.b.a.b.b.d tR;
    public final a.a.a.b.a.b.b.a tN;
    public final a.a.a.b.a.b.b.d tI;
    public final a.a.a.b.a.b.b.f sz;
    public final a.a.a.b.a.b.b.d tG;
    public static C0079m tE;
    public final a.a.a.b.a.b.b.f tU;
    public final a.a.a.b.a.b.b.d tP;
    public final a.a.a.b.a.b.b.d tF;
    public final a.a.a.b.a.b.b.f tS;
    public final a.a.a.b.a.b.b.d tW;
    private final a.a.a.b.a.b.b.d tX;
    private final a.a.a.b.a.b.b.d tZ;
    public static boolean $skidonion$205967126;

    static {
        ___.___(162, C0079m.class);
        ____.___162_10(C0079m.class);
    }

    @a.a.a.a.a.b.b(c = Integer.MIN_VALUE)
    public void or(C0010g event) {
        if (this.ud.f) {
            Color colorA = this.ud.a();
            RenderSystem.setShaderColor(colorA.getRed() / 255.0f, colorA.getGreen() / 255.0f, colorA.getBlue() / 255.0f, colorA.getAlpha() / 255.0f);
        }
    }

    public C0079m() {
        super((String) pC((char) 941555712), a.a.a.b.a.h.eH);
        this.tF = bA(new a.a.a.b.a.b.b.d((String) pC((char) 67043329), true).B());
        String str = (String) pC((char) (-895025150));
        a.a.a.b.a.b.b.d dVar = this.tF;
        Objects.requireNonNull(dVar);
        this.tG = bA(new a.a.a.b.a.b.b.d(str, false, dVar::y).B());
        this.tH = bA(new a.a.a.b.a.b.b.d((String) pC((char) 844300291), false, () -> {
            return this.tF.y() && this.tG.y();
        }));
        this.tI = bA(new a.a.a.b.a.b.b.d((String) pC((char) 1760493572), true, () -> {
            return this.tF.y() && this.tG.y();
        }));
        this.iq = by(new a.a.a.b.a.b.b.a((String) pC((char) (-334233595)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100), () -> {
            return this.tF.y() && this.tG.y();
        }).f(false));
        this.tJ = by(new a.a.a.b.a.b.b.a((String) pC((char) 936116230), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100), () -> {
            return this.tF.y() && this.tG.y();
        }).f(false));
        String str2 = (String) pC((char) (-1791950841));
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO);
        a.a.a.b.a.b.b.d dVar2 = this.tF;
        Objects.requireNonNull(dVar2);
        this.tK = by(new a.a.a.b.a.b.b.a(str2, color, dVar2::y).f(true));
        String str3 = (String) pC((char) (-1359937528));
        Color color2 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100);
        a.a.a.b.a.b.b.d dVar3 = this.tF;
        Objects.requireNonNull(dVar3);
        this.tL = by(new a.a.a.b.a.b.b.a(str3, color2, dVar3::y).f(false));
        String str4 = (String) pC((char) (-1797455863));
        a.a.a.b.a.b.b.d dVar4 = this.tF;
        Objects.requireNonNull(dVar4);
        this.tM = bz(new a.a.a.b.a.b.b.f(str4, 1.0d, 0.0d, 2.0d, 0.1d, dVar4::y));
        String str5 = (String) pC((char) (-1038614518));
        Color color3 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO);
        a.a.a.b.a.b.b.d dVar5 = this.tF;
        Objects.requireNonNull(dVar5);
        this.tN = by(new a.a.a.b.a.b.b.a(str5, color3, dVar5::y).f(true));
        String str6 = (String) pC((char) (-1965621237));
        Color color4 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO);
        a.a.a.b.a.b.b.d dVar6 = this.tF;
        Objects.requireNonNull(dVar6);
        this.tO = by(new a.a.a.b.a.b.b.a(str6, color4, dVar6::y).f(true));
        String str7 = (String) pC((char) (-216989684));
        a.a.a.b.a.b.b.d dVar7 = this.tF;
        Objects.requireNonNull(dVar7);
        this.tP = bA(new a.a.a.b.a.b.b.d(str7, true, dVar7::y));
        String str8 = (String) pC((char) (-226623475));
        a.a.a.b.a.b.b.d dVar8 = this.tF;
        Objects.requireNonNull(dVar8);
        this.tQ = bA(new a.a.a.b.a.b.b.d(str8, true, dVar8::y));
        String str9 = (String) pC((char) 251527182);
        a.a.a.b.a.b.b.d dVar9 = this.tF;
        Objects.requireNonNull(dVar9);
        this.tR = bA(new a.a.a.b.a.b.b.d(str9, false, dVar9::y));
        String str10 = (String) pC((char) 596508687);
        a.a.a.b.a.b.b.d dVar10 = this.tF;
        Objects.requireNonNull(dVar10);
        this.aY = bz(new a.a.a.b.a.b.b.f(str10, 1.0d, 0.0d, 3.0d, 0.01d, dVar10::y));
        String str11 = (String) pC((char) 166854672);
        a.a.a.b.a.b.b.d dVar11 = this.tF;
        Objects.requireNonNull(dVar11);
        this.tS = bz(new a.a.a.b.a.b.b.f(str11, 1.0d, 0.0d, 3.0d, 0.01d, dVar11::y));
        String str12 = (String) pC((char) (-678625263));
        a.a.a.b.a.b.b.d dVar12 = this.tF;
        Objects.requireNonNull(dVar12);
        this.tT = bz(new a.a.a.b.a.b.b.f(str12, 1.0d, 0.0d, 3.0d, 0.01d, dVar12::y));
        String str13 = (String) pC((char) 1075773458);
        a.a.a.b.a.b.b.d dVar13 = this.tF;
        Objects.requireNonNull(dVar13);
        this.tU = bz(new a.a.a.b.a.b.b.f(str13, 1.0d, 0.0d, 3.0d, 0.01d, dVar13::y));
        String str14 = (String) pC((char) 283639827);
        a.a.a.b.a.b.b.d dVar14 = this.tF;
        Objects.requireNonNull(dVar14);
        this.tV = bz(new a.a.a.b.a.b.b.f(str14, 0.0d, -1.0d, 1.0d, 0.01d, dVar14::y));
        this.sz = bz(new a.a.a.b.a.b.b.f((String) pC((char) 212860948), 1.0d, 0.0d, 3.0d, 0.1d, () -> {
            return this.tF.y() && this.tG.y();
        }));
        this.tW = bA(new a.a.a.b.a.b.b.d((String) pC((char) (-214237163)), false).B());
        String str15 = (String) pC((char) 1285292054);
        a.a.a.b.a.b.b.d dVar15 = this.tW;
        Objects.requireNonNull(dVar15);
        this.tX = bA(new a.a.a.b.a.b.b.d(str15, true, dVar15::y));
        String str16 = (String) pC((char) 1731461143);
        a.a.a.b.a.b.b.d dVar16 = this.tW;
        Objects.requireNonNull(dVar16);
        this.tY = bA(new a.a.a.b.a.b.b.d(str16, true, dVar16::y));
        String str17 = (String) pC((char) 506331160);
        a.a.a.b.a.b.b.d dVar17 = this.tW;
        Objects.requireNonNull(dVar17);
        this.tZ = bA(new a.a.a.b.a.b.b.d(str17, true, dVar17::y));
        String str18 = (String) pC((char) (-1403650023));
        a.a.a.b.a.b.b.d dVar18 = this.tW;
        Objects.requireNonNull(dVar18);
        this.ua = bA(new a.a.a.b.a.b.b.d(str18, true, dVar18::y));
        String str19 = (String) pC((char) 467271706);
        a.a.a.b.a.b.b.d dVar19 = this.tW;
        Objects.requireNonNull(dVar19);
        this.ub = bA(new a.a.a.b.a.b.b.d(str19, true, dVar19::y));
        String str20 = (String) pC((char) 1599012891);
        a.a.a.b.a.b.b.d dVar20 = this.tW;
        Objects.requireNonNull(dVar20);
        this.uc = bA(new a.a.a.b.a.b.b.d(str20, true, dVar20::y));
        this.ud = by(new a.a.a.b.a.b.b.a((String) pC((char) 188219420), -1).f(true));
        aU((String) pC((char) 759300125));
        tE = this;
    }

    public boolean pA() {
        return bb() && this.tF.u();
    }

    public boolean pB(class_1297 entity) {
        if (entity instanceof class_1511) {
            return this.tX.u();
        }
        if (entity instanceof class_1621) {
            return this.uc.u();
        }
        if (entity instanceof class_1657) {
            return this.tY.u();
        }
        if ((entity instanceof class_1646) || (entity instanceof class_3989)) {
            return this.ub.u();
        }
        if (entity instanceof class_1429) {
            return this.ua.u();
        }
        if (entity instanceof class_1308) {
            return this.tZ.u();
        }
        return false;
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        this.ue++;
    }

    private static native Object pC(char c);
}
