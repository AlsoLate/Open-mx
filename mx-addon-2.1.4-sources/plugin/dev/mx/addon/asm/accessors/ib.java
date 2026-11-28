package dev.mx.addon.asm.accessors;

import a.a.a.a.a.a.C0017n;
import a.a.a.a.a.a.C0025v;
import a.a.a.a.a.a.S;
import a.a.a.b.a.a.a.i;
import a.a.a.b.a.a.a.y;
import a.a.a.b.a.a.b.u;
import a.a.a.c.a.C;
import a.a.a.c.a.w;
import dev.mx.addon.asm.mixins.bq;
import dev.mx.addon.asm.mixins.gb;
import dev.mx.addon.asm.mixins.ho;
import dev.mx.addon.asm.mixins.np;
import dev.mx.addon.asm.mixins.xb;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1927;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/ib.class */
@Mixin({class_1927.class})
public interface ib {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/accessors/ib$aL.class */
    public abstract class aL extends u.w implements C0017n.InterfaceC0001n, C0025v.b, bq.hm {
        public static long gM = -4319347070060652052L;
        public static float gN = 0.5598623f;
        public short gL = 15846;
        public String gJ = "And they sent a messenger unto Joseph, saying, Thy father did command before he died, saying, So shall ye say unto Joseph, Forgive, I pray thee now, the trespass of thy brethren, and their sin; for they did unto thee evil: and now, we pray thee, forgive the trespass of the servants of the God of thy father. And Joseph wept when they spake unto him.";
        public int gK = 923277480;

        /* JADX INFO: Access modifiers changed from: package-private */
        protected aL() {
        }

        public abstract char gG(char c, double d, long j, char c2);

        public static float gH(boolean z, boolean z2, double d, double d2, boolean z3) {
            np.D.hQ(y.A.ej, (byte) -26, ho.d.gU, -626037593, (byte) 77);
            sx.v.gh = "And the sons of Simeon; Jemuel, and Jamin, and Ohad, and Jachin, and Zohar, and Shaul the son of a Canaanitish woman.";
            return i.q.jN;
        }

        public static char gI(double d, String str) {
            gb.v.bL(0.57559055f, C.m.lo);
            w.ac.x((byte) -12, 1266883333623278127L, C.m.lo, xb.P.jp);
            return S.K.mm;
        }
    }

    @Accessor("x")
    @Mutable
    void setX(double d);

    @Accessor("y")
    @Mutable
    void setY(double d);

    @Accessor("z")
    @Mutable
    void setZ(double d);

    @Accessor("power")
    @Mutable
    void setPower(float f);

    @Accessor("entity")
    @Mutable
    void setEntity(class_1297 class_1297Var);

    @Accessor("world")
    @Mutable
    class_1937 getWorld();

    @Accessor("world")
    @Mutable
    void setWorld(class_1937 class_1937Var);

    @Accessor("damageSource")
    @Mutable
    class_1282 getDamageSource();
}
