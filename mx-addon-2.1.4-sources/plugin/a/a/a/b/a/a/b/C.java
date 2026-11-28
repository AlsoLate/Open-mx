package a.a.a.b.a.a.b;

import a.a.a.a.a.a.U;
import a.a.a.c.a.C0183f;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.mx.addon.Addon;
import dev.mx.addon.asm.accessors.nb;
import java.awt.Color;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2371;
import net.minecraft.class_2480;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_308;
import net.minecraft.class_332;
import net.minecraft.class_742;
import net.minecraft.class_9279;
import net.minecraft.class_9323;
import net.minecraft.class_9334;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Unique;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/b/a/a/b/C.class */
public class C extends a.a.a.b.a.b {
    private final HashMap Mp;
    private final a.a.a.b.a.b.b.f Ms;
    private final a.a.a.b.a.b.b.f rZ;
    private final a.a.a.b.a.b.b.f Mr;
    private final a.a.a.b.a.b.b.f sa;
    private final a.a.a.b.a.b.b.d Mq;
    public final a.a.a.b.a.b.b.d Mn;
    private static final class_1799[] Mk = new class_1799[27];
    public static C Ml;
    public final a.a.a.b.a.b.b.d Mo;
    private static int Mm;

    @Override // a.a.a.b.a.b
    public void D(class_332 drawContext, float tickDelta) {
        if (this.Mq.u()) {
            Mm = 0;
            this.Mp.values().removeIf(shulker -> {
                return shulker.a(drawContext);
            });
        }
    }

    public C() {
        super("ShulkerViewer", a.a.a.b.a.h.eG);
        this.Mn = bA(new a.a.a.b.a.b.b.d("ToolTips", true));
        this.Mo = bA(new a.a.a.b.a.b.b.d("Icon", true));
        this.Mp = new HashMap();
        this.Mq = bA(new a.a.a.b.a.b.b.d("Peek", false).B());
        a.a.a.b.a.b.b.d dVar = this.Mq;
        Objects.requireNonNull(dVar);
        this.Mr = bz(new a.a.a.b.a.b.b.f("RenderTime", 10.0d, 0.0d, 100.0d, 0.1d, dVar::y).X("s"));
        a.a.a.b.a.b.b.d dVar2 = this.Mq;
        Objects.requireNonNull(dVar2);
        this.rZ = bz(new a.a.a.b.a.b.b.f("X", 0, 0, 1500, dVar2::y));
        a.a.a.b.a.b.b.d dVar3 = this.Mq;
        Objects.requireNonNull(dVar3);
        this.sa = bz(new a.a.a.b.a.b.b.f("Y", 120, 0, 1000, dVar3::y));
        a.a.a.b.a.b.b.d dVar4 = this.Mq;
        Objects.requireNonNull(dVar4);
        this.Ms = bz(new a.a.a.b.a.b.b.f("Space", 78.0d, 0.0d, 200.0d, 1.0d, dVar4::y));
        aU("潜影盒查看");
        Ml = this;
    }

    @a.a.a.a.a.b.b
    public void u(U event) {
        if (this.Mq.u()) {
            for (class_742 class_742Var : Addon.x.tm()) {
                class_1799 class_1799VarMethod_6047 = class_742Var.method_6047();
                class_1747 class_1747VarMethod_7909 = class_1799VarMethod_6047.method_7909();
                if (!(class_1747VarMethod_7909 instanceof class_1747) || !(class_1747VarMethod_7909.method_7711() instanceof class_2480)) {
                    class_1799VarMethod_6047 = class_742Var.method_6079();
                }
                class_1747 class_1747VarMethod_79010 = class_1799VarMethod_6047.method_7909();
                if ((class_1747VarMethod_79010 instanceof class_1747) && (class_1747VarMethod_79010.method_7711() instanceof class_2480)) {
                    this.Mp.put(class_742Var.method_7334().getId(), new S(this, class_1799VarMethod_6047, class_742Var.method_7334().getName()));
                }
            }
        }
    }

    public static void BR(class_332 context, int mouseX, int mouseY, class_1799 stack) {
        BU(stack, Mk);
        BS(context, mouseX, mouseY);
    }

    @Unique
    private static void BS(class_332 context, int mouseX, int mouseY) {
        RenderSystem.disableDepthTest();
        GL11.glClear(256);
        int i = mouseX + 8;
        int i2 = mouseY - 82;
        a.a.a.a.b.b.c.dI(context.method_51448(), i, i2, 176.0f, 67.0f, new Color(0, 0, 0, 120));
        class_308.method_24211();
        int i3 = 0;
        int i4 = 0;
        for (class_1799 class_1799Var : Mk) {
            context.method_51427(class_1799Var, i + 8 + (i4 * 18), i2 + 7 + (i3 * 18));
            context.method_51431(Bh.field_1772, class_1799Var, i + 8 + (i4 * 18), i2 + 7 + (i3 * 18));
            i4++;
            if (i4 >= 9) {
                i4 = 0;
                i3++;
            }
        }
        class_308.method_24210();
        RenderSystem.enableDepthTest();
    }

    public static boolean BT(class_1799 itemStack) {
        nb nbVar = (nb) itemStack.method_57824(class_9334.field_49622);
        if (nbVar != null && !nbVar.getStacks().isEmpty()) {
            return true;
        }
        class_2487 class_2487VarMethod_57463 = ((class_9279) itemStack.method_57825(class_9334.field_49611, class_9279.field_49302)).method_57463();
        return class_2487VarMethod_57463 != null && class_2487VarMethod_57463.method_10573("Items", 9);
    }

    public static boolean BV(class_1799 itemStack, class_1799[] contents, boolean pause) {
        if (!BT(itemStack) && itemStack.method_7909() != class_1802.field_8466) {
            return false;
        }
        BU(itemStack, contents);
        if (pause) {
            C0183f.hr = new a.a.a.b.c.h(itemStack, contents);
            return true;
        }
        Bh.method_1507(new a.a.a.b.c.h(itemStack, contents));
        return true;
    }

    public static void BU(class_1799 itemStack, class_1799[] items) {
        if (itemStack.method_7909() == class_1802.field_8466) {
            for (int i = 0; i < Addon.g.hs.size(); i++) {
                items[i] = (class_1799) Addon.g.hs.get(i);
            }
            return;
        }
        Arrays.fill(items, class_1799.field_8037);
        class_9323 class_9323VarMethod_57353 = itemStack.method_57353();
        if (class_9323VarMethod_57353.method_57832(class_9334.field_49622)) {
            class_2371 stacks = ((nb) class_9323VarMethod_57353.method_57829(class_9334.field_49622)).getStacks();
            for (int i2 = 0; i2 < stacks.size(); i2++) {
                if (i2 >= 0 && i2 < items.length) {
                    items[i2] = (class_1799) stacks.get(i2);
                }
            }
            return;
        }
        if (class_9323VarMethod_57353.method_57832(class_9334.field_49611)) {
            class_9279 class_9279Var = (class_9279) class_9323VarMethod_57353.method_57829(class_9334.field_49611);
            if (class_9279Var.method_57450("Items")) {
                class_2499 class_2499VarMethod_10580 = class_9279Var.method_57463().method_10580("Items");
                for (int i3 = 0; i3 < class_2499VarMethod_10580.size(); i3++) {
                    byte bMethod_10571 = class_2499VarMethod_10580.method_10602(i3).method_10571("Slot");
                    if (bMethod_10571 >= 0 && bMethod_10571 < items.length) {
                        items[bMethod_10571] = class_1799.method_57359(Bh.field_1724.method_56673(), class_2499VarMethod_10580.method_10602(i3));
                    }
                }
            }
        }
    }
}
