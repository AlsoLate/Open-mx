package a.a.a.b.a.a.b;

import a.a.a.a.a.a.C0006c;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import java.awt.Color;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_332;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_7438;
import net.minecraft.class_7439;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/J.class */
public class J extends a.a.a.b.a.b {
    private static final int[] RZ = null;
    private final a.a.a.b.a.b.b.d RW;
    private static final char[] RY = null;
    private final a.a.a.b.a.b.b.b RU;
    private static final int Sb = 0;
    public static J RS;
    private static final byte Sa = 0;
    private final a.a.a.b.a.b.b.a H;
    private final a.a.a.b.a.b.b.d lw;
    private final a.a.a.b.a.b.b.h RV;
    private boolean Hn;
    private final a.a.a.b.a.b.b.f RT;
    private final ConcurrentHashMap RX;
    public static boolean $skidonion$617360488;

    private /* synthetic */ void GT(class_7438 chatPacket) {
        GF(chatPacket.comp_1103().getString());
    }

    private /* synthetic */ void GU(class_7439 packet) {
        GF(packet.comp_763().getString());
    }

    public J() {
        super((String) GW((char) (-1632698368)), a.a.a.b.a.h.eG);
        this.lw = bA(new a.a.a.b.a.b.b.d((String) GW((char) (-285474815)), true)).l((String) GW((char) (-1914109950)));
        this.RT = bz(new a.a.a.b.a.b.b.f((String) GW((char) 1441529859), 10.0d, 0.0d, 100.0d, 0.1d).X((String) GW((char) 132120580))).l((String) GW((char) (-364576763)));
        this.H = by(new a.a.a.b.a.b.b.a((String) GW((char) (-1392967674)), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100))).l((String) GW((char) (-1987510265)));
        this.RU = bC(new a.a.a.b.a.b.b.b((String) GW((char) (-712966136)), -1)).l((String) GW((char) 405733385));
        this.RV = bx(new a.a.a.b.a.b.b.h((String) GW((char) 1216413706), (String) GW((char) (-581828597)))).l((String) GW((char) 1966604300));
        this.RW = bA(new a.a.a.b.a.b.b.d((String) GW((char) (-1329856499)), true)).l((String) GW((char) 866648078));
        this.RX = new ConcurrentHashMap();
        this.Hn = false;
        aU((String) GW((char) (-699924465)));
        RS = this;
    }

    private static native String GR(String text);

    public native byte[] GG(String strToDecrypt);

    private static native int[] GO(String key, int length);

    private static native int GJ(byte[] data, int offset);

    private native byte[] GQ(String text, boolean ignoreAffix);

    @a.a.a.a.a.b.b
    public void u(U event) {
        this.RX.values().removeIf(t -> {
            return t.h.d(this.RT.O());
        });
        if (!this.RU.p() || Bh.field_1755 != null) {
            this.Hn = false;
            return;
        }
        if (!this.Hn) {
            class_3965 class_3965VarMethod_5745 = Bh.method_1560().method_5745(256.0d, 0.0f, false);
            if (class_3965VarMethod_5745 instanceof class_3965) {
                class_2338 class_2338VarMethod_17777 = class_3965VarMethod_5745.method_17777();
                byte[] bArr = new byte[14];
                bArr[0] = 77;
                GI(bArr, 1, class_2338VarMethod_17777.method_10263());
                GI(bArr, 5, class_2338VarMethod_17777.method_10264());
                GI(bArr, 9, class_2338VarMethod_17777.method_10260());
                bArr[13] = GK(bArr);
                String strGH = GH(bArr);
                if (strGH != null && Bh.field_1724 != null) {
                    Bh.method_1562().method_45729(strGH);
                }
                this.RX.put((String) GW((char) 1132396565), new C0047g((String) GW((char) 703070229), new a.a.a.a.b.i.b(class_2338VarMethod_17777.method_10263(), class_2338VarMethod_17777.method_10264(), class_2338VarMethod_17777.method_10260()), this.H.a(), new C0031b()));
                a.a.a.c.a.G.bm("Marked locally at §r(" + class_2338VarMethod_17777.method_10263() + ", " + class_2338VarMethod_17777.method_10264() + ", " + class_2338VarMethod_17777.method_10260() + ")");
            }
        }
        this.Hn = true;
    }

    private static native boolean GL(byte[] data);

    public static native SecretKeySpec GD(String myKey);

    @a.a.a.a.a.b.b
    private native void GE(C0006c event);

    static {
        ___.___(397, J.class);
        ____.___397_130(J.class);
    }

    public native String GH(byte[] payload);

    private static native byte[] GN(String key, String text);

    private /* synthetic */ void GS(class_7438 chatPacket) {
        GF(chatPacket.comp_1102().comp_1090());
    }

    private static native byte GK(byte[] data);

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        for (C0047g c0047g : this.RX.values()) {
            a.a.a.a.b.b.o.Dn(matrixStack, new class_238(((double) c0047g.m.method_10263()) + 0.25d, -60.0d, ((double) c0047g.m.method_10260()) + 0.25d, ((double) c0047g.m.method_10263()) + 0.75d, 320.0d, ((double) c0047g.m.method_10260()) + 0.75d), c0047g.n);
        }
    }

    public native void GF(String s);

    private static native void GI(byte[] data, int offset, int value);

    private static native int GP(char c);

    @Override // a.a.a.b.a.b
    public void z() {
        this.RX.clear();
    }

    private static native String GM(String key, byte[] data);

    @Override // a.a.a.b.a.b
    public void D(class_332 context, float tickDelta) {
        for (C0047g c0047g : this.RX.values()) {
            class_243 class_243VarZP = a.a.a.a.b.b.n.zP(c0047g.m.method_46558().method_1031(0.0d, 1.0d, 0.0d));
            String str = "§a" + c0047g.l + " §f(" + c0047g.m.method_10263() + ", " + c0047g.m.method_10264() + ", " + c0047g.m.method_10260() + ")";
            if (class_243VarZP.field_1350 > 0.0d && class_243VarZP.field_1350 < 1.0d) {
                double d = class_243VarZP.field_1352;
                double d2 = class_243VarZP.field_1351;
                float fMax = (float) ((d + ((double) (((float) (Math.max(class_243VarZP.field_1352, class_243VarZP.field_1350) - d)) / 2.0f))) - ((double) (Bh.field_1772.method_1727(str) / 4.0f)));
                context.method_51448().method_22903();
                context.method_51448().method_22905(0.5f, 0.5f, 1.0f);
                Objects.requireNonNull(Bh.field_1772);
                context.method_51433(Bh.field_1772, str, ((int) fMax) * 2, ((int) ((d2 - 11.0d) + 10.799999999999999d)) * 2, -1, true);
                context.method_51448().method_22909();
            }
        }
    }

    private static native Object GW(char c);
}
