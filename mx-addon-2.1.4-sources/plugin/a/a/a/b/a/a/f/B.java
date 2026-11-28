package a.a.a.b.a.a.f;

import a.a.a.a.a.a.U;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/f/B.class */
public class B extends a.a.a.b.a.b {
    final List Oa;
    private final a.a.a.b.a.b.b.a NW;
    final List NZ;
    private final a.a.a.b.a.b.b.a NU;
    final int[] Oc;
    public static B NR;
    final List Ob;
    private final a.a.a.b.a.b.b.a NT;
    private final a.a.a.b.a.b.b.f fB;
    private final a.a.a.b.a.b.b.a NV;
    private final a.a.a.b.a.b.b.a NY;
    private final a.a.a.b.a.b.b.f NS;
    private final a.a.a.b.a.b.b.a NX;
    public static boolean $skidonion$1566461089;

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        DA(matrixStack, this.NZ, this.NT, this.NU);
        DA(matrixStack, this.Ob, this.NX, this.NY);
        DA(matrixStack, this.Oa, this.NV, this.NW);
    }

    private void DA(class_4587 matrixStack, List list, a.a.a.b.a.b.b.a fill, a.a.a.b.a.b.b.a box) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            class_2338 class_2338Var = (class_2338) it.next();
            class_238 class_238Var = new class_238(class_2338Var.method_10263(), class_2338Var.method_10264(), class_2338Var.method_10260(), class_2338Var.method_10263() + 1, class_2338Var.method_10264(), class_2338Var.method_10260() + 1);
            if (fill.f) {
                a.a.a.a.b.b.o.Dn(matrixStack, class_238Var, fill.a());
            }
            if (box.f) {
                a.a.a.a.b.b.o.Do(matrixStack, class_238Var, box.a());
            }
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        this.NZ.clear();
        this.Oa.clear();
        this.Ob.clear();
        int[] iArr = this.Oc;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            int[] iArr2 = this.Oc;
            int length2 = iArr2.length;
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = iArr2[i3];
                class_2338 class_2338VarMethod_10069 = Bh.field_1724.method_24515().method_10069(i2, 0, i4);
                if (Bh.field_1724.method_19538().method_1022(class_2338VarMethod_10069.method_61082()) <= ((i2 == 0 || i4 == 0) ? this.fB.O() + 0.8d : this.NS.O() + 1.0d)) {
                    class_2680 class_2680VarMethod_8320 = Bh.field_1687.method_8320(class_2338VarMethod_10069);
                    class_2338 class_2338VarMethod_10074 = class_2338VarMethod_10069.method_10074();
                    if (class_2680VarMethod_8320.method_26204() == class_2246.field_9987) {
                        if (Bh.field_1687.method_8320(class_2338VarMethod_10074).method_26204() == class_2246.field_9987) {
                            this.NZ.add(class_2338VarMethod_10069);
                        } else {
                            this.Ob.add(class_2338VarMethod_10069);
                        }
                    } else if (class_2680VarMethod_8320.method_26234(Bh.field_1687, class_2338VarMethod_10069)) {
                        if (Bh.field_1687.method_8320(class_2338VarMethod_10074).method_26204() == class_2246.field_9987) {
                            this.Oa.add(class_2338VarMethod_10069);
                        } else {
                            this.Ob.add(class_2338VarMethod_10069);
                        }
                    }
                }
            }
        }
    }

    public B() {
        super((String) DB((char) (-1662713856)), a.a.a.b.a.h.eH);
        this.fB = bz(new a.a.a.b.a.b.b.f((String) DB((char) (-973078527)), 0.1d, 0.0d, 1.0d, 0.1d));
        this.NS = bz(new a.a.a.b.a.b.b.f((String) DB((char) (-1657274366)), 0.2d, 0.0d, 1.0d, 0.1d));
        this.NT = by(new a.a.a.b.a.b.b.a((String) DB((char) (-1602748413)), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 50)).f(true));
        this.NU = by(new a.a.a.b.a.b.b.a((String) DB((char) 251920388), new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 100)).f(true));
        this.NV = by(new a.a.a.b.a.b.b.a((String) DB((char) 314769413), new Color(244, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 50)).f(true));
        this.NW = by(new a.a.a.b.a.b.b.a((String) DB((char) 1724645382), new Color(244, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 100)).f(true));
        this.NX = by(new a.a.a.b.a.b.b.a((String) DB((char) 1169686535), new Color(148, 0, 0, 50)).f(true));
        this.NY = by(new a.a.a.b.a.b.b.a((String) DB((char) 258277384), new Color(148, 0, 0, 100)).f(true));
        this.NZ = new ArrayList();
        this.Oa = new ArrayList();
        this.Ob = new ArrayList();
        this.Oc = new int[]{1, 0, -1};
        aU((String) DB((char) 428277769));
        NR = this;
    }

    static {
        ___.___(345, B.class);
        ____.___345_40(B.class);
    }

    private static native Object DB(char c);
}
