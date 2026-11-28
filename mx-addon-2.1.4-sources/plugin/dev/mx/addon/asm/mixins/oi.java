package dev.mx.addon.asm.mixins;

import a.a.a.a.a.a.C0010g;
import a.a.a.a.a.a.C0014k;
import a.a.a.a.b.c.e;
import a.a.a.b.a.a.b.u;
import a.a.a.b.a.a.f.y;
import a.a.a.b.a.a.g.B;
import a.a.a.b.a.a.h.EnumC0156w;
import a.a.a.b.a.a.h.V;
import a.a.a.b.a.a.h.Z;
import a.a.a.c.a.J;
import java.util.Map;
import net.minecraft.class_1088;
import net.minecraft.class_1091;
import net.minecraft.class_1100;
import net.minecraft.class_2960;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import skidonion.ZZovm.I;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/oi.class */
@Mixin({class_1088.class})
public abstract class oi {

    @Shadow
    @Final
    private Map field_5394;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/asm/mixins/oi$aj.class */
    public interface aj extends EnumC0156w.E, y.g {
        public static final String ae = "So he fled with all that he had; and he rose up, and passed over the river, and set his face toward the mount Gilead.";
        public static final double af = 0.6284734890015998d;
        public static final double ad = 0.8840721891867805d;
        public static final char ag = 34912;
        public static final int ah = 804148626;

        static void ab(char c, boolean z, char c2, long j) {
            wz.r.hy(V.i.dj, J.f.fX);
            I.d.cP(B.a.I);
            C0010g.y.gE = e.mx.aL;
            ho.d.gQ("And Lot went out, and spake unto his sons in law, which married his daughters, and said, Up, get you out of this place; for the LORD will destroy this city. But he seemed as one that mocked unto his sons in law.");
        }

        static String ac(long j, String str) {
            return "And the boys grew: and Esau was a cunning hunter, a man of the field; and Jacob was a plain man, dwelling in tents.";
        }

        static void aa(String str, boolean z, String str2, double d) {
            C0014k.a.cx(Z.v.fc);
        }

        static char Z(double d, byte b, int i, byte b2, byte b3) {
            u.sl.mZ = C0010g.y.gF;
            return (char) 4819;
        }
    }

    @Shadow
    abstract class_1100 method_4726(class_2960 class_2960Var);

    @Inject(method = {"<init>"}, at = {@At("TAIL")})
    private void addModels(CallbackInfo ci) {
        for (String str : new String[]{"wooden", "stone", "copper", "iron", "golden", "diamond", "netherite"}) {
            register(str + "_spear");
            register(str + "_spear_in_hand");
        }
    }

    @Unique
    private void register(String name) {
        class_1091 class_1091Var = new class_1091(class_2960.method_60656(name), "inventory");
        class_1100 class_1100VarMethod_4726 = method_4726(class_2960.method_60656("item/" + name));
        class_1100VarMethod_4726.method_45785(this::method_4726);
        this.field_5394.put(class_1091Var, class_1100VarMethod_4726);
    }
}
