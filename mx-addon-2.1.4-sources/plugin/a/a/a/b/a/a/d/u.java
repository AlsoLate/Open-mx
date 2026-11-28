package a.a.a.b.a.a.d;

import a.a.a.a.a.a.M;
import a.a.a.a.a.a.S;
import a.a.a.a.a.a.U;
import a.a.a.a.b.a.C0031b;
import com.google.common.collect.Maps;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.gj;
import java.awt.Color;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3417;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import org.bytedeco.ffmpeg.global.avcodec;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/d/u.class */
public class u extends a.a.a.b.a.b {
    private final a.a.a.b.a.b.b.a wJ;
    private final a.a.a.b.a.b.b.d Jx;
    private final a.a.a.b.a.b.b.a Jt;
    private final a.a.a.b.a.b.b.d HQ;
    private final C0031b O;
    public static u Js;
    private final a.a.a.b.a.b.b.a Ju;
    private final a.a.a.b.a.b.b.f Jw;
    private final a.a.a.b.a.b.b.f bA;
    private final a.a.a.b.a.b.b.a vw;
    private final a.a.a.b.a.b.b.a iq;
    private final Map Jz;
    private final Map Jy;
    private final a.a.a.b.a.b.b.d Jv;
    private static final CopyOnWriteArrayList JA = null;
    private final a.a.a.b.a.b.b.f fB;
    public static boolean $skidonion$637392896;

    static {
        ___.___(296, u.class);
        ____.___296_00(u.class);
    }

    @a.a.a.a.a.b.b
    public void mG(M event) {
        if (this.Jx.u()) {
            this.Jy.remove(event.b().method_7334().getId());
            this.Jz.remove(event.b().method_7334().getId());
        }
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.Jv.u()) {
            JA.removeIf((v0) -> {
                return v0.g();
            });
        }
        if (this.Jx.u() && this.O.d(this.bA.O())) {
            this.O.a();
            for (class_742 class_742Var : Addon.x.tm()) {
                if (class_742Var != null && !class_742Var.equals(Bh.field_1724)) {
                    a.a.a.a.b.j.a aVar = (a.a.a.a.b.j.a) this.Jy.get(class_742Var.method_7334().getId());
                    if (aVar != null && a.a.a.a.b.i.f.Ji(aVar.method_23317(), aVar.method_23321(), class_742Var.method_23317(), class_742Var.method_23321()) >= this.fB.O()) {
                        if (this.HQ.u()) {
                            bm("§f" + class_742Var.method_5477().getString() + " §rTeleported to §f" + class_742Var.method_31477() + ", " + class_742Var.method_31478() + ", " + class_742Var.method_31479() + ".");
                        }
                        this.Jz.put(class_742Var.method_7334().getId(), new a.a.a.a.b.b.m(aVar));
                    }
                    this.Jy.put(class_742Var.method_7334().getId(), new a.a.a.a.b.j.a(class_742Var));
                }
            }
        }
    }

    @a.a.a.a.a.b.b
    public void zi(S event) {
        if (!bG() && this.Jv.u() && event.ad.method_4775() == class_3417.field_14890.method_14833()) {
            JA.add(new f(new class_243(event.ad.method_4784(), event.ad.method_4779(), event.ad.method_4778()), new C0031b()));
        }
    }

    public u() {
        super((String) zj((char) (-1462566912)), a.a.a.b.a.h.eK);
        this.HQ = bA(new a.a.a.b.a.b.b.d((String) zj((char) (-1734672383)), true));
        this.wJ = by(new a.a.a.b.a.b.b.a((String) zj((char) 1684799490), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.iq = by(new a.a.a.b.a.b.b.a((String) zj((char) 951123971), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.vw = by(new a.a.a.b.a.b.b.a((String) zj((char) 2026438660), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO)).f(true));
        this.Jt = by(new a.a.a.b.a.b.b.a((String) zj((char) 178454533), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.Ju = by(new a.a.a.b.a.b.b.a((String) zj((char) 860946438), new Color(avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, avcodec.AV_CODEC_ID_SGA_VIDEO, 100)).f(true));
        this.Jv = bA(new a.a.a.b.a.b.b.d((String) zj((char) 834600967), false).B());
        String str = (String) zj((char) (-242941944));
        a.a.a.b.a.b.b.d dVar = this.Jv;
        Objects.requireNonNull(dVar);
        this.Jw = bz(new a.a.a.b.a.b.b.f(str, 10.0d, 0.0d, 50.0d, 1.0d, dVar::y).X((String) zj((char) 1561919497)));
        this.Jx = bA(new a.a.a.b.a.b.b.d((String) zj((char) (-898367478)), false).B());
        String str2 = (String) zj((char) 1096155147);
        a.a.a.b.a.b.b.d dVar2 = this.Jx;
        Objects.requireNonNull(dVar2);
        this.bA = bz(new a.a.a.b.a.b.b.f(str2, 1.0d, 0.0d, 10.0d, 0.01d, dVar2::y).X((String) zj((char) 1656881161)));
        String str3 = (String) zj((char) 1596325900);
        a.a.a.b.a.b.b.d dVar3 = this.Jx;
        Objects.requireNonNull(dVar3);
        this.fB = bz(new a.a.a.b.a.b.b.f(str3, 20.0d, 0.0d, 100.0d, 0.01d, dVar3::y).X((String) zj((char) 1870725133)));
        this.Jy = Maps.newConcurrentMap();
        this.Jz = Maps.newConcurrentMap();
        this.O = new C0031b();
        aU((String) zj((char) 587071502));
        Js = this;
    }

    @Override // a.a.a.b.a.b
    public void v() {
        this.Jy.clear();
        this.Jz.clear();
    }

    @Override // a.a.a.b.a.b
    public void bs() {
        this.Jy.clear();
        this.Jz.clear();
    }

    @Override // a.a.a.b.a.b
    public void M(class_4587 matrixStack) {
        if (this.Jx.u()) {
            for (a.a.a.a.b.b.m mVar : this.Jz.values()) {
                gj gjVar = mVar.f48a;
                class_238 class_238VarMethod_30757 = gjVar.getDimensions().method_30757(gjVar.method_19538());
                if (this.wJ.f) {
                    a.a.a.a.b.b.o.Do(matrixStack, class_238VarMethod_30757, this.wJ.a());
                }
                if (this.iq.f) {
                    a.a.a.a.b.b.o.Dn(matrixStack, class_238VarMethod_30757, this.iq.a());
                }
                if (this.Jt.f || this.Ju.f) {
                    mVar.b(matrixStack, this.Jt, this.Ju, 1.0f);
                }
                if (this.vw.f) {
                    a.a.a.a.b.b.o.Di(gjVar.method_5477().getString() + " Teleported", new class_243(gjVar.method_23317(), gjVar.getDimensions().method_30757(gjVar.method_19538()).field_1325 + 0.5d, gjVar.method_23321()), this.vw.a());
                }
            }
        }
        if (this.Jv.u()) {
            Iterator it = JA.iterator();
            while (it.hasNext()) {
                class_243 class_243Var = ((f) it.next()).g;
                class_238 class_238Var = new class_238(class_243Var.method_10216() - 0.3d, class_243Var.method_10214(), class_243Var.method_10215() - 0.3d, class_243Var.method_10216() + 0.3d, class_243Var.method_10214() + 1.85d, class_243Var.method_10215() + 0.3d);
                if (this.wJ.f) {
                    a.a.a.a.b.b.o.Do(matrixStack, class_238Var, this.wJ.a());
                }
                if (this.iq.f) {
                    a.a.a.a.b.b.o.Dn(matrixStack, class_238Var, this.iq.a());
                }
                if (this.vw.f) {
                    a.a.a.a.b.b.o.Di((String) zj((char) (-1166671865)), new class_243(class_238Var.method_1005().method_10216(), class_238Var.field_1325 + 0.5d, class_238Var.method_1005().method_10215()), this.vw.a());
                }
            }
        }
    }

    private static native Object zj(char c);
}
