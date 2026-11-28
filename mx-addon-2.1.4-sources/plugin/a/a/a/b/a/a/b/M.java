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

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/M.class */
public class M extends a.a.a.b.a.b {
    private boolean Hn;
    private static final int[] Tu = null;
    private final ConcurrentHashMap RX;
    public static M Tt;
    private final a.a.a.b.a.b.b.d RW;
    private final a.a.a.b.a.b.b.d lw;
    private final a.a.a.b.a.b.b.f RT;
    private final a.a.a.b.a.b.b.a H;
    private final a.a.a.b.a.b.b.h RV;
    private final a.a.a.b.a.b.b.b RU;
    public static boolean $skidonion$441920363;

    private /* synthetic */ void GT(class_7438 chatPacket) {
        GF(chatPacket.comp_1103().getString());
    }

    private static native int GP(char c);

    private /* synthetic */ void GU(class_7439 packet) {
        GF(packet.comp_763().getString());
    }

    private native boolean gP(String str);

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        for (t tVar : this.RX.values()) {
            a.a.a.a.b.b.o.Dn(matrixStack, new class_238(((double) tVar.m.method_10263()) + 0.25d, -60.0d, ((double) tVar.m.method_10260()) + 0.25d, ((double) tVar.m.method_10263()) + 0.75d, 320.0d, ((double) tVar.m.method_10260()) + 0.75d), tVar.n);
        }
    }

    private static native boolean HM(String text, int start, int end);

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
                String strHK = HK("EnemyHere {" + class_2338VarMethod_17777.method_10263() + "," + class_2338VarMethod_17777.method_10264() + "," + class_2338VarMethod_17777.method_10260() + "}");
                if (strHK != null && Bh.field_1724 != null) {
                    Bh.method_1562().method_45729(strHK);
                }
                this.RX.put((String) HO((char) 1727070209), new t((String) HO((char) 230752257), new a.a.a.a.b.i.b(class_2338VarMethod_17777.method_10263(), class_2338VarMethod_17777.method_10264(), class_2338VarMethod_17777.method_10260()), this.H.a(), new C0031b()));
                a.a.a.c.a.G.bm("Marked locally at §r(" + class_2338VarMethod_17777.method_10263() + ", " + class_2338VarMethod_17777.method_10264() + ", " + class_2338VarMethod_17777.method_10260() + ")");
            }
        }
        this.Hn = true;
    }

    @a.a.a.a.a.b.b
    private native void GE(C0006c event);

    static {
        ___.___(424, M.class);
        ____.___424_90(M.class);
    }

    public M() {
        super((String) HO((char) 328204290), a.a.a.b.a.h.eG);
        this.lw = bA(new a.a.a.b.a.b.b.d((String) HO((char) (-2056716285)), true)).l((String) HO((char) 1048838148));
        this.RT = bz(new a.a.a.b.a.b.b.f((String) HO((char) (-1516503035)), 10.0d, 0.0d, 100.0d, 0.1d).X((String) HO((char) 1988493318))).l((String) HO((char) 1327759367));
        this.H = by(new a.a.a.b.a.b.b.a((String) HO((char) 26673160), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100))).l((String) HO((char) (-1682374647)));
        this.RU = bC(new a.a.a.b.a.b.b.b((String) HO((char) 297140234), -1)).l((String) HO((char) 643891211));
        this.RV = bx(new a.a.a.b.a.b.b.h((String) HO((char) (-1493041140)), (String) HO((char) 799604749))).l((String) HO((char) (-43450354)));
        this.RW = bA(new a.a.a.b.a.b.b.d((String) HO((char) 2049245199), true)).l((String) HO((char) 255262736));
        this.RX = new ConcurrentHashMap();
        this.Hn = false;
        aU((String) HO((char) (-2112094191)));
        Tt = this;
    }

    public native String HK(String strToEncrypt);

    public native void GF(String s);

    @Override // a.a.a.b.a.b
    public void z() {
        this.RX.clear();
    }

    private static native String GR(String text);

    private native String HL(String text, boolean ignoreAffix);

    private /* synthetic */ void GS(class_7438 chatPacket) {
        GF(chatPacket.comp_1102().comp_1090());
    }

    public static native SecretKeySpec GD(String myKey);

    public native String HJ(String strToDecrypt);

    @Override // a.a.a.b.a.b
    public void D(class_332 context, float tickDelta) {
        for (t tVar : this.RX.values()) {
            class_243 class_243VarZP = a.a.a.a.b.b.n.zP(tVar.m.method_46558().method_1031(0.0d, 1.0d, 0.0d));
            String str = "§a" + tVar.l + " §f(" + tVar.m.method_10263() + ", " + tVar.m.method_10264() + ", " + tVar.m.method_10260() + ")";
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

    private static native Object HO(char c);
}
