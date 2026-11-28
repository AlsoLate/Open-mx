package a.a.a.b.a.a.b;

import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_3414;
import net.minecraft.class_742;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/q.class */
public class C0057q extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.d zX;
    private final a.a.a.b.a.b.b.d zW;
    private final Set zY;
    private final Set zZ;
    private final a.a.a.b.a.b.b.f pd;
    private final a.a.a.b.a.b.b.d zS;
    private final a.a.a.b.a.b.b.d zR;
    private final a.a.a.b.a.b.b.a zU;
    public static C0057q zN;
    private final a.a.a.b.a.b.b.f ew;
    private final a.a.a.b.a.b.b.i zO;
    private final a.a.a.b.a.b.b.h zT;
    private final a.a.a.b.a.b.b.f zQ;
    private final a.a.a.b.a.b.b.f zP;
    private final a.a.a.b.a.b.b.d zV;
    public static boolean $skidonion$510839626;

    private native boolean iS(class_1657 player);

    static {
        ___.___(199, C0057q.class);
        ____.___199_10(C0057q.class);
    }

    private native void tw(class_3414 event, float volume, float pitch);

    private native void tv();

    private native void tu(class_1657 player);

    @Override // a.a.a.b.a.b
    public void am() {
        class_1657 class_1657Var;
        if (bG() || Bh.field_1687 == null) {
            return;
        }
        this.zZ.clear();
        double dO = this.ew.O();
        double d = dO * dO;
        for (class_1657 class_1657Var2 : Bh.field_1687.method_18112()) {
            if ((class_1657Var2 instanceof class_742) && (class_1657Var = (class_742) class_1657Var2) != Bh.field_1724 && class_1657Var.method_5805() && !class_1657Var.method_7325() && (!this.zV.u() || !Addon.p.au(class_1657Var))) {
                if (!this.zW.u() || !iS(class_1657Var)) {
                    if (Bh.field_1724.method_5858(class_1657Var) <= d) {
                        UUID uuidMethod_5667 = class_1657Var.method_5667();
                        this.zZ.add(uuidMethod_5667);
                        if (!this.zY.contains(uuidMethod_5667)) {
                            this.zY.add(uuidMethod_5667);
                            tu(class_1657Var);
                        }
                    }
                }
            }
        }
        this.zY.retainAll(this.zZ);
    }

    public C0057q() {
        super((String) tx((char) (-36044800)), a.a.a.b.a.h.eG);
        this.zO = bB(new a.a.a.b.a.b.b.i((String) tx((char) (-819068927)), Q.ns)).l((String) tx((char) (-1634402302)));
        this.zP = bz(new a.a.a.b.a.b.b.f((String) tx((char) (-642842621)), 2.0d, 0.0d, 10.0d, 0.1d)).l((String) tx((char) 1433337860));
        this.zQ = bz(new a.a.a.b.a.b.b.f((String) tx((char) (-347078651)), 3.0d, 1.0d, 10.0d, 1.0d)).l((String) tx((char) (-1184956410)));
        this.pd = bz(new a.a.a.b.a.b.b.f((String) tx((char) 1613824007), 1.0d, 0.5d, 2.0d, 0.05d)).l((String) tx((char) (-87621624)));
        this.zR = bA(new a.a.a.b.a.b.b.d((String) tx((char) 1430847497), true)).l((String) tx((char) 1167196170));
        this.zS = bA(new a.a.a.b.a.b.b.d((String) tx((char) (-415105013)), true)).l((String) tx((char) 2037579788));
        this.zT = bx(new a.a.a.b.a.b.b.h((String) tx((char) 891486221), (String) tx((char) 1779630094))).l((String) tx((char) 764870671));
        this.zU = by(new a.a.a.b.a.b.b.a((String) tx((char) 2052849680), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 165, 0))).l((String) tx((char) (-515571695)));
        this.zV = bA(new a.a.a.b.a.b.b.d((String) tx((char) 247922706), true)).l((String) tx((char) 1959460883));
        this.zW = bA(new a.a.a.b.a.b.b.d((String) tx((char) 1420623892), false)).l((String) tx((char) 319291413));
        this.ew = bz(new a.a.a.b.a.b.b.f((String) tx((char) 1505230870), 64.0d, 1.0d, 256.0d, 1.0d)).X((String) tx((char) 1583022103)).l((String) tx((char) 1069678616));
        this.zX = bA(new a.a.a.b.a.b.b.d((String) tx((char) (-1292369895)), true, () -> {
            return this.zO.aq(Q.ns) || this.zO.aq(Q.nu) || this.zO.aq(Q.nv);
        })).l((String) tx((char) (-968032230)));
        this.zY = new HashSet();
        this.zZ = new HashSet();
        aU((String) tx((char) 588251163));
        zN = this;
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.zY.clear();
        this.zZ.clear();
    }

    private native String tt();

    @Override // a.a.a.b.a.b
    public void z() {
        this.zY.clear();
        this.zZ.clear();
    }

    private static native Object tx(char c);
}
