package a.a.a.a.b.b;

import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.R;
import a.a.a.b.a.a.c.q;
import a.a.a.b.a.a.c.r;
import a.a.a.b.a.a.f.C0074h;
import a.a.a.b.a.a.f.C0078l;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.a.a.h.U;
import a.a.a.b.a.a.h.Z;
import a.a.a.b.a.a.h.aN;
import a.a.a.b.a.a.h.aO;
import a.a.a.c.a.w;
import com.google.common.collect.ImmutableList;
import dev.mx.addon.asm.accessors.gp;
import dev.mx.addon.asm.mixins.hh;
import dev.mx.addon.asm.mixins.wz;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_5819;
import net.minecraft.class_777;
import net.minecraft.class_806;
import net.minecraft.class_809;
import org.jetbrains.annotations.Nullable;
import skidonion.ZZovm.AbstractC0198c;
import skidonion.ZZovm.I;
import skidonion.ZZovm.___;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/h.class */
public class h implements class_1087 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private class_1087 f44a;
    private final List b = new ArrayList();

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/b/b/h$K.class */
    public abstract class K implements I.d, a.a.a.a.b.h.e.H {
        public static float kW = 0.15717268f;
        public static int kX = 2027145287;
        public static double kY = 0.5945178260139494d;
        public byte kV = -38;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected K() {
        }

        public static String kU() {
            C0017n.InterfaceC0001n.U(-547969275, 332274218, EnumC0138e.h.am);
            C0078l.aD.dZ(AbstractC0198c.InterfaceC0003c.cd, 8683426991526877299L, C0017n.InterfaceC0001n.X, hh.a.jh, q.c.nZ);
            return C0074h.aV.ey;
        }

        public static int kT() {
            Z.v.eY(gp.kp.is, -4849965196174951714L, "And Canaan begat Sidon his first born, and Heth, And the Jebusite, and the Amorite, and the Girgasite, And the Hivite, and the Arkite, and the Sinite, And the Arvadite, and the Zemarite, and the Hamathite: and afterward were the families of the Canaanites spread abroad.", 0.21199176637986716d);
            C0078l.aD.dZ(r.i.fk, 7234791515060216452L, (char) 6433, w.ac.z, aO.s.es);
            q.c.nY = U.f.kc;
            r.i.fl = C0078l.aD.ec;
            return -2038207159;
        }

        public static long kS(String str, long j, double d, float f) {
            R.t.dF(a.a.a.b.a.a.e.a.f.bx, "And the children of Heth answered Abraham, saying unto him, Hear us, my lord: thou art a mighty prince among us: in the choice of our sepulchres bury thy dead; none of us shall withhold from thee his sepulchre, but that thou mayest bury thy dead.", (byte) 73);
            wz.r.hx(a.a.a.b.a.a.g.R.g.br, (short) 756, "And Adam said, This is now bone of my bones, and flesh of my flesh: she shall be called Woman, because she was taken out of Man.", (short) 25590, aN.d.nl);
            return C0010g.y.gE;
        }
    }

    public List method_4707(@Nullable class_2680 state, @Nullable class_2350 face, class_5819 random) {
        if (face != null) {
            return b(face) ? this.f44a.method_4707(state, face, random) : ImmutableList.of();
        }
        this.b.clear();
        for (class_777 class_777Var : this.f44a.method_4707(state, (class_2350) null, random)) {
            if (b(class_777Var.method_3358())) {
                this.b.add(class_777Var);
            }
        }
        return this.b;
    }

    public class_1058 method_4711() {
        return this.f44a.method_4711();
    }

    public class_806 method_4710() {
        return this.f44a.method_4710();
    }

    public boolean method_4708() {
        return this.f44a.method_4708();
    }

    public boolean method_24304() {
        return this.f44a.method_24304();
    }

    static {
        ___.___(155, h.class);
        ____.___155_50(h.class);
    }

    public class_809 method_4709() {
        return this.f44a.method_4709();
    }

    public boolean method_4712() {
        return this.f44a.method_4712();
    }

    public boolean method_4713() {
        return this.f44a.method_4713();
    }

    public void a(class_1087 model) {
        this.f44a = model;
    }

    private boolean b(class_2350 direction) {
        return direction == class_2350.field_11035;
    }
}
