package a.a.a.b.a.a.b;

import a.a.a.a.b.a.C0031b;
import dev.mx.addon.Addon;
import java.awt.Color;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1495;
import net.minecraft.class_1713;
import net.minecraft.class_1743;
import net.minecraft.class_1747;
import net.minecraft.class_1802;
import net.minecraft.class_1829;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2480;
import net.minecraft.class_2851;
import net.minecraft.class_4587;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: renamed from: a.a.a.b.a.a.b.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/l.class */
public class C0052l extends a.a.a.b.a.b {
    int oY;
    class_1495 oV;
    private final a.a.a.b.a.b.b.f bA;
    Set oT;
    Queue oS;
    C0031b oO;
    final int oM = 330;
    private final a.a.a.b.a.b.b.f oK;
    class_2338 oQ;
    class_1495 oX;
    Set oU;
    class_1495 oW;
    C0031b bO;
    private final a.a.a.b.a.b.b.f oL;
    class_238 oR;
    C0031b oN;
    u oP;
    private final a.a.a.b.a.b.b.f ew;
    public static boolean $skidonion$1875858665;

    @Override // a.a.a.b.a.b
    public void v() {
        if (bG()) {
            bl();
            return;
        }
        this.oQ = Bh.field_1724.method_24515();
        this.oR = new class_238(-this.ew.Q(), -1.5d, -this.ew.Q(), this.ew.Q(), 1.5d, this.ew.Q()).method_996(this.oQ);
        this.oU.addAll(Bh.field_1687.method_18023(class_1299.field_6067, this.oR, (v0) -> {
            return v0.method_6727();
        }));
        this.oS.addAll(this.oU);
        this.oP = u.hX;
    }

    private native boolean ni(class_1495 donkey);

    @Override // a.a.a.b.a.b
    public void am() {
        if (this.bO.e(ng())) {
            this.bO.a();
            switch (this.oP.ordinal()) {
                case 0:
                    this.oN.a();
                    this.oP = u.hY;
                    break;
                case 1:
                    if (this.oU.size() < 2) {
                        a.a.a.c.a.G.bm((String) nl((char) 1556021248));
                        bl();
                    } else if (this.oS.size() < 2) {
                        this.oP = u.ij;
                    } else {
                        this.oV = (class_1495) this.oS.poll();
                        this.oW = (class_1495) this.oS.poll();
                        this.oP = u.hZ;
                    }
                    break;
                case 2:
                    int iPv = a.a.a.a.b.d.c.pv(class_1802.field_8367);
                    if (iPv == -1) {
                        a.a.a.c.a.G.bm((String) nl((char) 672137217));
                        bl();
                    } else {
                        if (Bh.field_1724.method_6047().method_7909() != class_1802.field_8367) {
                            a.a.a.a.b.d.c.zU(iPv);
                        }
                        this.oP = u.ia;
                    }
                    break;
                case 3:
                    if (!ni(this.oV)) {
                        this.oP = u.hY;
                    } else if (Bh.field_1724.method_6047().method_7909() != class_1802.field_8367) {
                        this.oP = u.hZ;
                    } else if (Bh.field_1724.method_5739(this.oV) > 3.0f) {
                        a.a.a.a.b.h.f.mC(this.oV.method_24515());
                    } else {
                        nj(this.oV);
                        this.oT.add(this.oV);
                        this.oV = null;
                        this.oP = u.ib;
                    }
                    break;
                case 4:
                    if (!ni(this.oW)) {
                        this.oP = u.hY;
                    } else if (Bh.field_1724.method_6047().method_7909() != class_1802.field_8367) {
                        this.oP = u.hZ;
                    } else if (Bh.field_1724.method_5739(this.oW) > 3.0f) {
                        a.a.a.a.b.h.f.mC(this.oW.method_24515());
                    } else {
                        nj(this.oW);
                        this.oT.add(this.oW);
                        this.oW = null;
                        this.oO.a();
                        this.oP = u.ic;
                    }
                    break;
                case 5:
                    if (this.oO.d(this.oL.O())) {
                        this.oP = u.hY;
                    }
                    List listMethod_18023 = Bh.field_1687.method_18023(class_1299.field_6067, this.oR, (v0) -> {
                        return v0.method_6109();
                    });
                    if (!listMethod_18023.isEmpty()) {
                        this.oX = (class_1495) listMethod_18023.getFirst();
                        this.oY = 0;
                        this.oP = u.id;
                        break;
                    }
                    break;
                case 6:
                    if (this.oX.method_29504()) {
                        this.oP = u.hY;
                        this.oX = null;
                    } else if (Bh.field_1724.method_6047().method_7909() != class_1802.field_8367) {
                        this.oP = u.hZ;
                    } else if (Bh.field_1724.method_5739(this.oX) > 3.0f) {
                        a.a.a.a.b.h.f.mC(this.oX.method_24515());
                    } else {
                        if (this.oY < 32) {
                            nj(this.oX);
                            this.oY++;
                        }
                        if (!this.oX.method_6109()) {
                            this.oP = u.ie;
                        }
                    }
                    break;
                case 7:
                    if (!Bh.field_1724.method_3144()) {
                        int iPv2 = a.a.a.a.b.d.c.pv(class_1802.field_8162);
                        if (iPv2 == -1) {
                            a.a.a.a.b.d.c.zU(0);
                            a.a.a.a.b.d.c.zY(a.a.a.a.b.d.e.If(0));
                        } else {
                            a.a.a.a.b.d.c.zU(iPv2);
                        }
                        nj(this.oX);
                    }
                    if (this.oX.method_6727()) {
                        if (Bh.field_1724.method_5765()) {
                            Bh.method_1562().method_52787(new class_2851(0.0f, 0.0f, false, true));
                            Bh.field_1724.method_29239();
                        }
                        this.oP = u.f1if;
                        break;
                    }
                    break;
                case 8:
                    int iPv3 = a.a.a.a.b.d.c.pv(class_1802.field_8106);
                    if (iPv3 == -1) {
                        a.a.a.c.a.G.bm((String) nl((char) 1950416898));
                        bl();
                    } else {
                        if (Bh.field_1724.method_6047().method_7909() != class_1802.field_8106) {
                            a.a.a.a.b.d.c.zU(iPv3);
                        }
                        nj(this.oX);
                        this.oP = u.ig;
                    }
                    break;
                case 9:
                    if (Bh.field_1724.method_5765()) {
                        Bh.field_1724.method_3132();
                        this.oY = 0;
                        this.oP = u.ih;
                    } else {
                        int iPv4 = a.a.a.a.b.d.c.pv(class_1802.field_8162);
                        if (iPv4 == -1) {
                            a.a.a.a.b.d.c.zU(0);
                            a.a.a.a.b.d.c.zY(a.a.a.a.b.d.e.If(0));
                        } else {
                            a.a.a.a.b.d.c.zU(iPv4);
                        }
                        nj(this.oX);
                    }
                    break;
                case 10:
                    if (this.oY > 15) {
                        Bh.method_1562().method_52787(new class_2851(0.0f, 0.0f, false, true));
                        Bh.field_1724.method_29239();
                        this.oP = u.ii;
                    } else {
                        for (int i = 0; i < 36; i++) {
                            class_1747 class_1747VarMethod_7909 = a.a.a.a.b.d.c.Aa(i).method_7909();
                            if ((class_1747VarMethod_7909 instanceof class_1747) && (class_1747VarMethod_7909.method_7711() instanceof class_2480)) {
                                Bh.field_1761.method_2906(Bh.field_1724.field_7512.field_7763, a.a.a.a.b.d.e.If(i), 0, class_1713.field_7794, Bh.field_1724);
                                this.oY++;
                            }
                            break;
                        }
                        this.oY = 999;
                    }
                    break;
                case 11:
                    if (this.oX.method_29504()) {
                        this.oX = null;
                        this.oP = u.hY;
                    } else {
                        int iAd = a.a.a.a.b.d.c.Ad(x -> {
                            return (x.method_7909() instanceof class_1743) || (x.method_7909() instanceof class_1829);
                        });
                        if (iAd == -1) {
                            a.a.a.c.a.G.bm((String) nl((char) 184418307));
                            bl();
                        } else {
                            if (!(Bh.field_1724.method_6047().method_7909() instanceof class_1743) && !(Bh.field_1724.method_6047().method_7909() instanceof class_1829)) {
                                a.a.a.a.b.d.c.zU(iAd);
                            }
                            a.a.a.a.b.h.f.mC(this.oX.method_24515());
                            Addon.m.Co(this.oX.method_19538());
                            Bh.field_1761.method_2918(Bh.field_1724, this.oX);
                        }
                    }
                    break;
                case 12:
                    if (this.oN.d(330.0d)) {
                        this.oS.addAll(this.oT);
                        this.oT.clear();
                        this.oP = u.hY;
                        break;
                    }
                    break;
            }
        }
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        Color color = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 0, 90);
        Color color2 = new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 90);
        Color color3 = new Color(0, avcodec.AV_CODEC_ID_SGA_VIDEO, 0, 90);
        Iterator it = this.oS.iterator();
        while (it.hasNext()) {
            a.a.a.a.b.b.o.Dq(matrixStack, ((class_1297) it.next()).method_5829(), color, color.darker());
        }
        Iterator it2 = this.oT.iterator();
        while (it2.hasNext()) {
            a.a.a.a.b.b.o.Dq(matrixStack, ((class_1297) it2.next()).method_5829(), color2, color2.darker());
        }
        if (this.oX != null) {
            a.a.a.a.b.b.o.Dq(matrixStack, this.oX.method_5829(), color3, color3.darker());
        }
    }

    static {
        ___.___(128, C0052l.class);
        ____.___128_50(C0052l.class);
    }

    private native void nj(class_1495 donkey);

    @Override // a.a.a.b.a.b
    public void z() {
        this.oT.clear();
        this.oS.clear();
        this.oU.clear();
        this.oV = null;
        this.oW = null;
        this.oX = null;
        a.a.a.a.b.h.f.mE();
    }

    private native boolean nh();

    native int ng();

    @Override // a.a.a.b.a.b
    public String ak() {
        if (this.oP != null) {
            return this.oP.name() + (this.oP == u.ij ? String.format((String) nl((char) 534380548), Long.valueOf(330 - (this.oN.b() / 1000))) : (String) nl((char) (-367394811)));
        }
        return (String) nl((char) (-1180106747));
    }

    public C0052l() {
        super((String) nl((char) (-1782906874)), a.a.a.b.a.h.eG);
        this.ew = bz(new a.a.a.b.a.b.b.f((String) nl((char) (-1862598649)), 5, 1, 8)).l((String) nl((char) 1818034184));
        this.bA = bz(new a.a.a.b.a.b.b.f((String) nl((char) 1148059657), 100, 0, 1000).X((String) nl((char) 814809098))).l((String) nl((char) 232914955));
        this.oK = bz(new a.a.a.b.a.b.b.f((String) nl((char) 1232011276), 700, 0, 3000)).X((String) nl((char) (-1717698550))).l((String) nl((char) 716046349));
        this.oL = bz(new a.a.a.b.a.b.b.f((String) nl((char) (-1626603506)), 15, 0, 30)).X((String) nl((char) (-1062535153))).l((String) nl((char) 848494608));
        this.oM = 330;
        this.bO = new C0031b();
        this.oN = new C0031b();
        this.oO = new C0031b();
        this.oS = new LinkedList();
        this.oT = new HashSet();
        this.oU = new HashSet();
        aU((String) nl((char) (-1485570031)));
    }

    private static native Object nl(char c);
}
