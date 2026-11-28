package a.a.a.b.a.a.d;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.a.O;
import a.a.a.a.a.a.U;
import a.a.a.a.a.a.ae;
import java.awt.Color;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_1972;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2672;
import net.minecraft.class_2680;
import net.minecraft.class_2814;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2837;
import net.minecraft.class_2841;
import net.minecraft.class_3610;
import net.minecraft.class_419;
import net.minecraft.class_434;
import net.minecraft.class_6880;
import net.minecraft.class_8590;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/p.class */
public class p extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d Ck;
    private final a.a.a.b.a.b.b.d Cl;
    public final a.a.a.b.a.b.b.f BY;
    private final a.a.a.b.a.b.b.a Co;
    public static int BS;
    final Set Cc;
    final Set Ca;
    final Set Ce;
    private final a.a.a.b.a.b.b.d Cm;
    public static int BU;
    private final a.a.a.b.a.b.b.a Cq;
    private final a.a.a.b.a.b.b.a Cp;
    private final a.a.a.b.a.b.b.d Cf;
    private static final Set BR = null;
    private static final class_2350[] BO = null;
    private final a.a.a.b.a.b.b.d Cn;
    private final a.a.a.b.a.b.b.a Cr;
    private final a.a.a.b.a.b.b.d Cj;
    public static int BW;
    public static int BV;
    private static final Set BQ = null;
    private int Cu;
    private final a.a.a.b.a.b.b.d Ch;
    private static final ExecutorService BN = null;
    public static int BT;
    final Set Cb;
    private final a.a.a.b.a.b.b.d Ci;
    public int Ct;
    final Set Cd;
    private final a.a.a.b.a.b.b.d Cg;
    private final a.a.a.b.a.b.b.a Cs;
    public final a.a.a.b.a.b.b.f BZ;
    private static final Set BP = null;
    public final a.a.a.b.a.b.b.i BX;
    public static boolean $skidonion$1591882490;

    private native void uQ(Set chunkSet, class_2338 cameraPos, double renderDistanceBlocks);

    static {
        ___.___(avcodec.AV_CODEC_ID_GDV, p.class);
        ____.___230_30(p.class);
    }

    @a.a.a.a.a.b.b
    private void uL(O event) {
        if (event.X instanceof class_419) {
            uJ();
            if (this.Cm.u()) {
                uK();
            }
        }
        if (event.X instanceof class_434) {
            uJ();
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (Bh.field_1724.method_6032() == 0.0f) {
            uJ();
        }
        if (this.BX.al() == C.pp && this.Cl.u()) {
            if (this.Cu < 6) {
                this.Cu++;
            }
            if (this.Cu == 5) {
                bm((String) uU((char) 161284096));
            }
        } else {
            this.Cu = 0;
        }
        if (this.Cn.u()) {
            uP();
        }
    }

    @a.a.a.a.a.b.b
    private void uM(ae event) {
        uJ();
        if (this.Cm.u()) {
            uK();
        }
    }

    @a.a.a.a.a.b.b
    private void uO(C0006c event) {
        boolean z;
        if (event.o() instanceof class_8590) {
            return;
        }
        class_2637 class_2637VarO = event.o();
        if (class_2637VarO instanceof class_2637) {
            class_2637 class_2637Var = class_2637VarO;
            if (this.Ck.u()) {
                class_2637Var.method_30621((pos, state) -> {
                    class_1923 class_1923Var = new class_1923(pos);
                    if (state.method_26227().method_15769() || state.method_26227().method_15771()) {
                        return;
                    }
                    for (class_2350 class_2350Var : BO) {
                        try {
                            if (Bh.field_1687.method_8320(pos.method_10093(class_2350Var)).method_26227().method_15771() && !this.Cd.contains(class_1923Var) && !this.Cc.contains(class_1923Var) && !this.Ca.contains(class_1923Var) && !this.Cb.contains(class_1923Var)) {
                                this.Ce.remove(class_1923Var);
                                this.Ca.add(class_1923Var);
                                return;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
                return;
            }
        }
        class_2626 class_2626VarO = event.o();
        if (class_2626VarO instanceof class_2626) {
            class_2626 class_2626Var = class_2626VarO;
            class_1923 class_1923Var = new class_1923(class_2626Var.method_11309());
            if (this.Cl.u()) {
                try {
                    if (!this.Cd.contains(class_1923Var) && !this.Cc.contains(class_1923Var) && !this.Ce.contains(class_1923Var) && !this.Cb.contains(class_1923Var) && !this.Ca.contains(class_1923Var)) {
                        this.Ce.add(class_1923Var);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (class_2626Var.method_11308().method_26227().method_15769() || class_2626Var.method_11308().method_26227().method_15771() || !this.Ck.u()) {
                return;
            }
            for (class_2350 class_2350Var : BO) {
                try {
                    if (Bh.field_1687.method_8320(class_2626Var.method_11309().method_10093(class_2350Var)).method_26227().method_15771() && !this.Cd.contains(class_1923Var) && !this.Cc.contains(class_1923Var) && !this.Ca.contains(class_1923Var) && !this.Cb.contains(class_1923Var)) {
                        this.Ce.remove(class_1923Var);
                        this.Ca.add(class_1923Var);
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return;
        }
        class_2672 class_2672VarO = event.o();
        if (class_2672VarO instanceof class_2672) {
            class_2672 class_2672Var = class_2672VarO;
            if (Bh.field_1687 != null) {
                class_1923 class_1923Var2 = new class_1923(class_2672Var.method_11523(), class_2672Var.method_11524());
                if (Bh.field_1687.method_2935().method_12246(class_2672Var.method_11523(), class_2672Var.method_11524()) == null) {
                    class_2818 class_2818Var = new class_2818(Bh.field_1687, class_1923Var2);
                    try {
                        CompletableFuture.runAsync(() -> {
                            class_2818Var.method_12224(class_2672Var.method_38598().method_38586(), new class_2487(), class_2672Var.method_38598().method_38587(class_2672Var.method_11523(), class_2672Var.method_11524()));
                        }, BN).join();
                    } catch (CompletionException e3) {
                        e3.printStackTrace();
                    }
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = false;
                    boolean z5 = false;
                    boolean z6 = false;
                    boolean z7 = false;
                    class_2826[] class_2826VarArrMethod_12006 = class_2818Var.method_12006();
                    if (this.Ch.u() && Bh.field_1687.method_27983() == class_1937.field_25179) {
                        for (int i = 0; i < 17; i++) {
                            class_2826 class_2826Var = class_2826VarArrMethod_12006[i];
                            if (class_2826Var != null && !class_2826Var.method_38292()) {
                                for (int i2 = 0; i2 < 16; i2++) {
                                    for (int i3 = 0; i3 < 16; i3++) {
                                        for (int i4 = 0; i4 < 16; i4++) {
                                            if (!z5 && BP.contains(class_2826Var.method_12254(i2, i3, i4).method_26204())) {
                                                z5 = true;
                                            }
                                            if (!z6 && BQ.contains(class_2826Var.method_12254(i2, i3, i4).method_26204())) {
                                                z6 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (z5 && !z6) {
                            z3 = true;
                        }
                    }
                    if (this.Ci.u() && Bh.field_1687.method_27983() == class_1937.field_25180) {
                        for (int i5 = 0; i5 < 8; i5++) {
                            class_2826 class_2826Var2 = class_2826VarArrMethod_12006[i5];
                            if (class_2826Var2 != null && !class_2826Var2.method_38292()) {
                                for (int i6 = 0; i6 < 16; i6++) {
                                    for (int i7 = 0; i7 < 16; i7++) {
                                        for (int i8 = 0; i8 < 16; i8++) {
                                            if (!z7 && BR.contains(class_2826Var2.method_12254(i6, i7, i8).method_26204())) {
                                                z7 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (!z3 && !z7) {
                            z3 = true;
                        }
                    }
                    if (this.Cj.u() && Bh.field_1687.method_27983() == class_1937.field_25181) {
                        class_2841 class_2841VarMethod_38294 = class_2818Var.method_38259(0).method_38294();
                        if (class_2841VarMethod_38294 instanceof class_2841) {
                            class_2837 class_2837VarComp_119 = class_2841VarMethod_38294.field_34560.comp_119();
                            for (int i9 = 0; i9 < class_2837VarComp_119.method_12197(); i9++) {
                                if (((class_6880) class_2837VarComp_119.method_12288(i9)).method_40230().get() == class_1972.field_9411) {
                                    z3 = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (this.Cf.u()) {
                        boolean z8 = true;
                        boolean z9 = false;
                        int i10 = 0;
                        int i11 = 0;
                        int i12 = 0;
                        for (int i13 = 0; i13 < 8; i13++) {
                            try {
                                class_2826 class_2826Var3 = class_2826VarArrMethod_12006[i13];
                                if (class_2826Var3 != null) {
                                    int i14 = 0;
                                    int i15 = 0;
                                    if (!class_2826Var3.method_38292()) {
                                        class_2841 class_2841VarMethod_12265 = class_2826Var3.method_12265();
                                        class_2837 class_2837VarComp_1110 = class_2841VarMethod_12265.field_34560.comp_119();
                                        int iMethod_12197 = class_2837VarComp_1110.method_12197();
                                        if (class_2837VarComp_1110 instanceof class_2814) {
                                            HashSet hashSet = new HashSet();
                                            for (int i16 = 0; i16 < 16; i16++) {
                                                for (int i17 = 0; i17 < 16; i17++) {
                                                    for (int i18 = 0; i18 < 16; i18++) {
                                                        hashSet.add((class_2680) class_2841VarMethod_12265.method_12321(i16, i17, i18));
                                                    }
                                                }
                                            }
                                            int size = hashSet.size();
                                            if (size <= 1) {
                                                size = iMethod_12197;
                                            }
                                            if (size < iMethod_12197) {
                                                i14 = 2;
                                                i11++;
                                            }
                                        }
                                        for (int i19 = 0; i19 < iMethod_12197; i19++) {
                                            class_2680 class_2680Var = (class_2680) class_2837VarComp_1110.method_12288(i19);
                                            if (i19 == 0 && i10 == 0 && class_2680Var.method_26204() == class_2246.field_10124 && Bh.field_1687.method_27983() != class_1937.field_25181) {
                                                z9 = true;
                                            }
                                            if (i19 == 0 && class_2680Var.method_26204() == class_2246.field_10124 && Bh.field_1687.method_27983() != class_1937.field_25180 && Bh.field_1687.method_27983() != class_1937.field_25181) {
                                                i14++;
                                            }
                                            if (i19 == 1 && ((class_2680Var.method_26204() == class_2246.field_10382 || class_2680Var.method_26204() == class_2246.field_10340 || class_2680Var.method_26204() == class_2246.field_10219 || class_2680Var.method_26204() == class_2246.field_10491) && Bh.field_1687.method_27983() != class_1937.field_25180 && Bh.field_1687.method_27983() != class_1937.field_25181)) {
                                                i14++;
                                            }
                                            if (i19 == 2 && ((class_2680Var.method_26204() == class_2246.field_10491 || class_2680Var.method_26204() == class_2246.field_10566 || class_2680Var.method_26204() == class_2246.field_27879) && Bh.field_1687.method_27983() != class_1937.field_25180 && Bh.field_1687.method_27983() != class_1937.field_25181)) {
                                                i14++;
                                            }
                                            if (i10 == 4 && class_2680Var.method_26204() == class_2246.field_9987 && Bh.field_1687.method_27983() != class_1937.field_25180 && Bh.field_1687.method_27983() != class_1937.field_25181 && !z4 && this.Cg.u()) {
                                                z4 = true;
                                            }
                                            if (class_2680Var.method_26204() == class_2246.field_10124 && (Bh.field_1687.method_27983() == class_1937.field_25180 || Bh.field_1687.method_27983() == class_1937.field_25181)) {
                                                i15++;
                                            }
                                        }
                                        if (i15 >= 2) {
                                            i12++;
                                        }
                                        if (i14 >= 2) {
                                            i11++;
                                        }
                                    }
                                    if (Bh.field_1687.method_27983() == class_1937.field_25181) {
                                        class_2841 class_2841VarMethod_38295 = class_2826Var3.method_38294();
                                        if (class_2841VarMethod_38295 instanceof class_2841) {
                                            class_2837 class_2837VarComp_1111 = class_2841VarMethod_38295.field_34560.comp_119();
                                            for (int i20 = 0; i20 < class_2837VarComp_1111.method_12197(); i20++) {
                                                if (i20 == 0 && ((class_6880) class_2837VarComp_1111.method_12288(i20)).method_40230().get() == class_1972.field_9451) {
                                                    z2 = true;
                                                }
                                                if (!z2 && i20 == 0 && ((class_6880) class_2837VarComp_1111.method_12288(i20)).method_40230().get() != class_1972.field_9411) {
                                                    z2 = false;
                                                }
                                            }
                                        }
                                    }
                                    if (!class_2826Var3.method_38292()) {
                                        i10++;
                                    }
                                }
                            } catch (Exception e4) {
                                if (this.Cg.u() && ((Bh.field_1687.method_27983() == class_1937.field_25180 || Bh.field_1687.method_27983() == class_1937.field_25181) && (((double) i12) / ((double) i10)) * 100.0d >= 25.0d)) {
                                    z4 = true;
                                }
                                if (Bh.field_1687.method_27983() != class_1937.field_25180 && Bh.field_1687.method_27983() != class_1937.field_25181 && (((double) i11) / ((double) i10)) * 100.0d >= 65.0d) {
                                    z2 = true;
                                }
                            }
                        }
                        if (i10 > 0) {
                            if (this.Cg.u() && (Bh.field_1687.method_27983() == class_1937.field_25180 || Bh.field_1687.method_27983() == class_1937.field_25181)) {
                                if ((((double) i12) / ((double) i10)) * 100.0d >= 25.0d) {
                                    z4 = true;
                                }
                            } else if (Bh.field_1687.method_27983() != class_1937.field_25180 && Bh.field_1687.method_27983() != class_1937.field_25181 && (((double) i11) / ((double) i10)) * 100.0d >= 65.0d) {
                                z2 = true;
                            }
                        }
                        if (z9) {
                            z2 = true;
                        }
                        if (Bh.field_1687.method_27983() == class_1937.field_25181) {
                            z = z2;
                        } else {
                            z = !z3;
                            z8 = z;
                        }
                        if (z2 && !z4 && z8) {
                            try {
                                if (!this.Cd.contains(class_1923Var2) && !this.Cc.contains(class_1923Var2) && !this.Ce.contains(class_1923Var2) && !this.Cb.contains(class_1923Var2) && !this.Ca.contains(class_1923Var2)) {
                                    this.Ca.add(class_1923Var2);
                                    return;
                                }
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        } else if (!z2 && !z4 && z3) {
                            try {
                                if (!this.Cd.contains(class_1923Var2) && !this.Cc.contains(class_1923Var2) && !this.Cb.contains(class_1923Var2) && !this.Ce.contains(class_1923Var2) && !this.Ca.contains(class_1923Var2)) {
                                    this.Cd.add(class_1923Var2);
                                    return;
                                }
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                        } else if (z4) {
                            try {
                                if (!this.Cd.contains(class_1923Var2) && !this.Cc.contains(class_1923Var2) && !this.Cb.contains(class_1923Var2) && !this.Ce.contains(class_1923Var2) && !this.Ca.contains(class_1923Var2)) {
                                    this.Cc.add(class_1923Var2);
                                    return;
                                }
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                        } else if (!z2) {
                            try {
                                if (!this.Cd.contains(class_1923Var2) && !this.Cc.contains(class_1923Var2) && !this.Ce.contains(class_1923Var2) && !this.Cb.contains(class_1923Var2) && !this.Ca.contains(class_1923Var2)) {
                                    this.Cb.add(class_1923Var2);
                                    return;
                                }
                            } catch (Exception e8) {
                                e8.printStackTrace();
                            }
                        }
                    }
                    if (this.Ck.u()) {
                        for (int i21 = 0; i21 < 16; i21++) {
                            for (int iMethod_31607 = Bh.field_1687.method_31607(); iMethod_31607 < Bh.field_1687.method_31600(); iMethod_31607++) {
                                for (int i22 = 0; i22 < 16; i22++) {
                                    class_3610 class_3610VarMethod_12234 = class_2818Var.method_12234(i21, iMethod_31607, i22);
                                    try {
                                        if (!this.Cd.contains(class_1923Var2) && !this.Cc.contains(class_1923Var2) && !this.Cb.contains(class_1923Var2) && !this.Ce.contains(class_1923Var2) && !this.Ca.contains(class_1923Var2) && !class_3610VarMethod_12234.method_15769() && !class_3610VarMethod_12234.method_15771()) {
                                            this.Cb.add(class_1923Var2);
                                            return;
                                        }
                                    } catch (Exception e9) {
                                        e9.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public p() {
        super((String) uU((char) (-642711551)), a.a.a.b.a.h.eK);
        this.BX = bB(new a.a.a.b.a.b.b.i((String) uU((char) (-1133314046)), C.pp));
        this.BY = bz(new a.a.a.b.a.b.b.f((String) uU((char) (-1338638333)), 128, 6, 1024));
        this.BZ = bz(new a.a.a.b.a.b.b.f((String) uU((char) (-1329922044)), 0, -112, 319));
        this.Ca = Collections.synchronizedSet(new HashSet());
        this.Cb = Collections.synchronizedSet(new HashSet());
        this.Cc = Collections.synchronizedSet(new HashSet());
        this.Cd = Collections.synchronizedSet(new HashSet());
        this.Ce = Collections.synchronizedSet(new HashSet());
        this.Cf = bA(new a.a.a.b.a.b.b.d((String) uU((char) 565313541), true));
        this.Cg = bA(new a.a.a.b.a.b.b.d((String) uU((char) (-1673789434)), true));
        this.Ch = bA(new a.a.a.b.a.b.b.d((String) uU((char) 1302790151), true));
        this.Ci = bA(new a.a.a.b.a.b.b.d((String) uU((char) (-1702035448)), true));
        this.Cj = bA(new a.a.a.b.a.b.b.d((String) uU((char) 1726545929), true));
        this.Ck = bA(new a.a.a.b.a.b.b.d((String) uU((char) 1931870218), false));
        this.Cl = bA(new a.a.a.b.a.b.b.d((String) uU((char) (-1150353397)), false));
        this.Cm = bA(new a.a.a.b.a.b.b.d((String) uU((char) (-1503854580)), true));
        this.Cn = bA(new a.a.a.b.a.b.b.d((String) uU((char) 1164705805), false));
        this.Co = by(new a.a.a.b.a.b.b.a((String) uU((char) 1379598350), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 95)));
        this.Cp = by(new a.a.a.b.a.b.b.a((String) uU((char) 1397358607), new Color(0, 0, avcodec.AV_CODEC_ID_SGA_VIDEO, 75)));
        this.Cq = by(new a.a.a.b.a.b.b.a((String) uU((char) 636682256), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 40)));
        this.Cr = by(new a.a.a.b.a.b.b.a((String) uU((char) (-377946106)), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 40)));
        this.Cs = by(new a.a.a.b.a.b.b.a((String) uU((char) 541327377), new Color(190, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 40)));
        this.Ct = 0;
        this.Cu = 0;
        aU((String) uU((char) (-667353070)));
    }

    private static /* synthetic */ boolean uR(class_2338 cameraPos, double renderDistanceBlocks, class_1923 chunkPos) {
        return !cameraPos.method_19771(chunkPos.method_8323(), renderDistanceBlocks);
    }

    private native void uJ();

    @a.a.a.a.a.b.b
    private void uN(C0010g event) {
        synchronized (this.Ca) {
            for (class_1923 class_1923Var : this.Ca) {
                if (class_1923Var != null && Bh.method_1560().method_24515().method_19771(class_1923Var.method_8323(), this.BY.O() * 16.0d)) {
                    event.c(new class_238(new class_243(class_1923Var.method_8323().method_10263(), ((double) class_1923Var.method_8323().method_10264()) + this.BZ.O(), class_1923Var.method_8323().method_10260()), new class_243(class_1923Var.method_8323().method_10263() + 16, ((double) class_1923Var.method_8323().method_10264()) + this.BZ.O(), class_1923Var.method_8323().method_10260() + 16)), this.Co.a());
                }
            }
        }
        synchronized (this.Ce) {
            for (class_1923 class_1923Var2 : this.Ce) {
                if (class_1923Var2 != null && Bh.method_1560().method_24515().method_19771(class_1923Var2.method_8323(), this.BY.O() * 16.0d)) {
                    if (this.BX.al() == C.pr && this.Cl.u()) {
                        event.c(new class_238(new class_243(class_1923Var2.method_8323().method_10263(), ((double) class_1923Var2.method_8323().method_10264()) + this.BZ.O(), class_1923Var2.method_8323().method_10260()), new class_243(class_1923Var2.method_8323().method_10263() + 16, ((double) class_1923Var2.method_8323().method_10264()) + this.BZ.O(), class_1923Var2.method_8323().method_10260() + 16)), this.Cp.a());
                    } else if (this.BX.al() == C.pp && this.Cl.u()) {
                        event.c(new class_238(new class_243(class_1923Var2.method_8323().method_10263(), ((double) class_1923Var2.method_8323().method_10264()) + this.BZ.O(), class_1923Var2.method_8323().method_10260()), new class_243(class_1923Var2.method_8323().method_10263() + 16, ((double) class_1923Var2.method_8323().method_10264()) + this.BZ.O(), class_1923Var2.method_8323().method_10260() + 16)), this.Co.a());
                    } else if (this.BX.al() == C.pq && this.Cl.u()) {
                        event.c(new class_238(new class_243(class_1923Var2.method_8323().method_10263(), ((double) class_1923Var2.method_8323().method_10264()) + this.BZ.O(), class_1923Var2.method_8323().method_10260()), new class_243(class_1923Var2.method_8323().method_10263() + 16, ((double) class_1923Var2.method_8323().method_10264()) + this.BZ.O(), class_1923Var2.method_8323().method_10260() + 16)), this.Cq.a());
                    } else if ((this.BX.al() == C.pr) | (this.BX.al() == C.pp) | (this.BX.al() == C.pq)) {
                        event.c(new class_238(new class_243(class_1923Var2.method_8323().method_10263(), ((double) class_1923Var2.method_8323().method_10264()) + this.BZ.O(), class_1923Var2.method_8323().method_10260()), new class_243(class_1923Var2.method_8323().method_10263() + 16, ((double) class_1923Var2.method_8323().method_10264()) + this.BZ.O(), class_1923Var2.method_8323().method_10260() + 16)), this.Cq.a());
                    }
                }
            }
        }
        synchronized (this.Cb) {
            for (class_1923 class_1923Var3 : this.Cb) {
                if (class_1923Var3 != null && Bh.method_1560().method_24515().method_19771(class_1923Var3.method_8323(), this.BY.O() * 16.0d)) {
                    event.c(new class_238(new class_243(class_1923Var3.method_8323().method_10263(), ((double) class_1923Var3.method_8323().method_10264()) + this.BZ.O(), class_1923Var3.method_8323().method_10260()), new class_243(class_1923Var3.method_8323().method_10263() + 16, ((double) class_1923Var3.method_8323().method_10264()) + this.BZ.O(), class_1923Var3.method_8323().method_10260() + 16)), this.Cq.a());
                }
            }
        }
        synchronized (this.Cc) {
            for (class_1923 class_1923Var4 : this.Cc) {
                if (class_1923Var4 != null && Bh.method_1560().method_24515().method_19771(class_1923Var4.method_8323(), this.BY.O() * 16.0d)) {
                    event.c(new class_238(new class_243(class_1923Var4.method_8323().method_10263(), ((double) class_1923Var4.method_8323().method_10264()) + this.BZ.O(), class_1923Var4.method_8323().method_10260()), new class_243(class_1923Var4.method_8323().method_10263() + 16, ((double) class_1923Var4.method_8323().method_10264()) + this.BZ.O(), class_1923Var4.method_8323().method_10260() + 16)), this.Cr.a());
                }
            }
        }
        synchronized (this.Cd) {
            for (class_1923 class_1923Var5 : this.Cd) {
                if (class_1923Var5 != null && Bh.method_1560().method_24515().method_19771(class_1923Var5.method_8323(), this.BY.O() * 16.0d)) {
                    event.c(new class_238(new class_243(class_1923Var5.method_8323().method_10263(), ((double) class_1923Var5.method_8323().method_10264()) + this.BZ.O(), class_1923Var5.method_8323().method_10260()), new class_243(class_1923Var5.method_8323().method_10263() + 16, ((double) class_1923Var5.method_8323().method_10264()) + this.BZ.O(), class_1923Var5.method_8323().method_10260() + 16)), this.Cs.a());
                }
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void z() {
        this.Ct = 0;
    }

    private native void uK();

    private native void uP();

    private static native Object uU(char c);
}
