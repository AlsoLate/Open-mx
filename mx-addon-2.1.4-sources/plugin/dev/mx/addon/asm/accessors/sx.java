package dev.mx.addon.asm.accessors;

import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.b.c;
import a.a.a.a.b.a.C;
import a.a.a.a.b.b.m;
import a.a.a.a.b.h.g;
import a.a.a.b.a.a.c.x;
import a.a.a.b.a.a.g.R;
import a.a.a.b.a.a.g.Y;
import a.a.a.b.a.a.h.EnumC0138e;
import a.a.a.b.a.a.h.EnumC0156w;
import a.a.a.c.a.J;
import dev.mx.addon.asm.mixins.ci;
import dev.mx.addon.asm.mixins.ho;
import dev.mx.addon.asm.mixins.qq;
import java.util.List;
import net.minecraft.class_279;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import skidonion.ZZovm.D;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/sx.class */
@Mixin({class_279.class})
public interface sx {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/sx$v.class */
    public abstract class v {
        public static String gh = "Therefore shall a man leave his father and his mother, and shall cleave unto his wife: and they shall be one flesh.";
        public static int gg = -594627814;
        public static String gi = "And God remembered Noah, and every living thing, and all the cattle that was with him in the ark: and God made a wind to pass over the earth, and the waters asswaged; The fountains also of the deep and the windows of heaven were stopped, and the rain from heaven was restrained; And the waters returned from off the earth continually: and after the end of the hundred and fifty days the waters were abated.";
        public float ge = 0.6210122f;
        public boolean gf = true;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected v() {
        }

        public abstract float fZ();

        public static double gd(String str) {
            return 0.33170326781525283d;
        }

        public static float gb() {
            return EnumC0138e.h.an;
        }

        public static double gc(double d, float f, byte b, long j, byte b2) {
            EnumC0138e.a.fF(93814771, (byte) -12, -1499550527, J.f.fX, (byte) -126);
            C.N.iF = -1681051326;
            new g.y().nM(gs.A.cL, x.a.oe, C0010g.y.gB);
            EnumC0156w.E.k(a.a.a.c.a.C.o.gp, (short) -12796, c.P.mS);
            return D.c.kp;
        }

        public static void ga(short s, byte b, char c, double d) {
            ci.g.mD(1268913201, (byte) 92, R.g.bp, m.G.ku, (char) 37752);
            gp.kp.is = (char) 16740;
            qq.K.fx(Y.g.lg);
            ho.d.gV = 320839697;
        }
    }

    @Accessor
    List getPasses();
}
